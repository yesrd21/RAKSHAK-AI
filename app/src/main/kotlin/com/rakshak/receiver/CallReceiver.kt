package com.rakshak.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.TelephonyManager
import android.util.Log
import com.rakshak.analyzer.CallRiskAnalyzer
import com.rakshak.analyzer.RiskLevel
import com.rakshak.database.RakshakDatabase
import com.rakshak.database.entities.CallLogEntry
import com.rakshak.notifications.CallAlertManager
import com.rakshak.repository.FirestoreRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * CallReceiver
 *
 * Flow:
 *  1. Incoming call RINGING state detected
 *  2. Record call in FraudSequenceStore (for Call→SMS sequence detection)
 *  3. Firestore community lookup (fail-safe)
 *  4. CallRiskAnalyzer scores: country + hidden + SMS-correlation +
 *     behavioral-sequence (different-number, NEW) + community
 *  5. If suspicious/high-risk → notification + persist to call log
 *
 * Privacy:
 *  ✅ Only reads caller ID — never records audio
 *  ✅ No call content stored anywhere
 */
class CallReceiver : BroadcastReceiver() {

    companion object {
        private const val TAG = "CallReceiver"
    }

    private val firestoreRepo = FirestoreRepository()

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != TelephonyManager.ACTION_PHONE_STATE_CHANGED) return

        val state = intent.getStringExtra(TelephonyManager.EXTRA_STATE) ?: return
        if (state != TelephonyManager.EXTRA_STATE_RINGING) return

        @Suppress("DEPRECATION")
        val incomingNumber = intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER)
            ?: "Unknown"

        Log.d(TAG, "Incoming call from: $incomingNumber")

        CoroutineScope(Dispatchers.IO).launch {
            processCall(context, incomingNumber)
        }
    }

    private suspend fun processCall(context: Context, incomingNumber: String) {
        val isHidden  = incomingNumber.isBlank() ||
                incomingNumber == "Unknown" ||
                incomingNumber == "Private" ||
                incomingNumber == "Withheld" ||
                incomingNumber == "-1"

        // Step 1: Record this call in FraudSequenceStore
        // isUnknown = hidden OR number unavailable → treat as unknown caller
        FraudSequenceStore.recordCall(
            callerNumber = incomingNumber,
            isUnknown    = isHidden,
            isHidden     = isHidden
        )

        // Step 2: Firestore community lookup (fail-safe)
        val communityCount = firestoreRepo.getReportCountForSender(incomingNumber)
        Log.d(TAG, "Community count for $incomingNumber: $communityCount")

        // Step 3: Full analysis
        // CallRiskAnalyzer internally calls FraudSequenceStore.checkPatternAfterCall()
        val result = CallRiskAnalyzer.analyze(incomingNumber, communityCount)

        Log.d(TAG, "Call risk: ${result.riskScore} " +
            "(community=${result.communityScore} seq=${result.sequenceMatch?.patternName}) " +
            "→ ${result.riskLevel.label}")

        // Step 4: Alert + persist if suspicious/high-risk
        if (result.riskLevel != RiskLevel.SAFE) {
            CallAlertManager.showCallAlert(context, incomingNumber, result)

            val db = RakshakDatabase.getDatabase(context)
            db.callLogDao().insertCallLog(
                CallLogEntry(
                    callerNumber       = if (result.isHidden) "Hidden/Private Number" else incomingNumber,
                    riskScore          = result.riskScore,
                    riskLevel          = result.riskLevel.label,
                    signals            = result.detectedSignals.joinToString("|"),
                    isCorrelated       = result.correlatedSms != null || result.sequenceMatch != null,
                    correlatedSmsScore = result.correlatedSms?.riskScore
                        ?: result.sequenceMatch?.smsEvent?.riskScore ?: 0
                )
            )
        }
    }
}
