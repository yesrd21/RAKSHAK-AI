package com.rakshak.receiver;

/**
 * FraudSequenceStore
 *
 * Cross-signal behavioral sequence detection engine.
 *
 * The key insight: real scams use DIFFERENT numbers for calls vs SMS.
 *  Call from +91-98765-43210  →  OTP from VK-SBIOTP
 *  Call from unknown          →  phishing link from AD-HDFCBK
 *
 * Old approach (same-number only) misses these entirely.
 * This engine detects by TIME PROXIMITY + CONTENT TYPE, not sender match.
 *
 * ══════════════════════════════════════════════════════════════
 * Three patterns detected:
 *
 * Pattern 1 — SMS → Call  (scammer warned "expect our call")
 *   Suspicious SMS arrives, then a call comes within 10 min
 *   Bonus score: +20
 *
 * Pattern 2 — Call → OTP SMS  (classic "I'll send you a verification code")
 *   Unknown call, then OTP SMS within 3 min
 *   Bonus score: +30
 *
 * Pattern 3 — Call → Phishing Link SMS  ("download the KYC form I send")
 *   Unknown call, then link/URL SMS within 3 min
 *   Bonus score: +25
 *
 * Pattern 4 — Multi-Actor  (3+ distinct actors in 5 min)
 *   Coordinated gang activity
 *   Bonus score: +20 (applied as extra signal)
 * ══════════════════════════════════════════════════════════════
 *
 * All data is in-memory only — never persisted, clears on restart.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0004%&\'(B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0010H\u0002J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000bJ\u0006\u0010\u0019\u001a\u00020\u001aJ \u0010\u001b\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001eJ\b\u0010\u001f\u001a\u00020 H\u0002J\u001e\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u001aR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006)"}, d2 = {"Lcom/rakshak/receiver/FraudSequenceStore;", "", "()V", "CALL_BEFORE_ANY_WINDOW_MS", "", "CALL_BEFORE_LINK_WINDOW_MS", "CALL_BEFORE_OTP_WINDOW_MS", "MULTI_ACTOR_WINDOW_MS", "SMS_BEFORE_CALL_WINDOW_MS", "STORE_RETENTION_MS", "TAG", "", "recentCalls", "", "Lcom/rakshak/receiver/FraudSequenceStore$RecentCallEvent;", "recentSmsList", "Lcom/rakshak/receiver/FraudSequenceStore$RecentSmsEvent;", "buildSmsAfterCallMatch", "Lcom/rakshak/receiver/FraudSequenceStore$SequenceMatch;", "call", "sms", "checkPatternAfterCall", "classifySms", "Lcom/rakshak/receiver/FraudSequenceStore$SmsType;", "body", "detectMultiActorPattern", "", "onSmsReceived", "sender", "riskScore", "", "pruneAll", "", "recordCall", "callerNumber", "isUnknown", "isHidden", "RecentCallEvent", "RecentSmsEvent", "SequenceMatch", "SmsType", "app_debug"})
public final class FraudSequenceStore {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "FraudSequenceStore";
    private static final long CALL_BEFORE_OTP_WINDOW_MS = 180000L;
    private static final long CALL_BEFORE_LINK_WINDOW_MS = 180000L;
    private static final long CALL_BEFORE_ANY_WINDOW_MS = 300000L;
    private static final long SMS_BEFORE_CALL_WINDOW_MS = 600000L;
    private static final long MULTI_ACTOR_WINDOW_MS = 300000L;
    private static final long STORE_RETENTION_MS = 900000L;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<com.rakshak.receiver.FraudSequenceStore.RecentCallEvent> recentCalls = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<com.rakshak.receiver.FraudSequenceStore.RecentSmsEvent> recentSmsList = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.rakshak.receiver.FraudSequenceStore INSTANCE = null;
    
    private FraudSequenceStore() {
        super();
    }
    
    /**
     * Must be called for EVERY incoming call (not just suspicious ones)
     * so we can later detect Call → SMS sequences.
     * isUnknown = number is blank, "Unknown", or not in contacts.
     */
    public final void recordCall(@org.jetbrains.annotations.NotNull()
    java.lang.String callerNumber, boolean isUnknown, boolean isHidden) {
    }
    
    /**
     * Called by SmsReceiver for every SMS.
     * Returns a SequenceMatch if this SMS COMPLETES a fraud sequence
     * (i.e. an unknown call came first), else null.
     *
     * Detects Pattern 2 (Call → OTP) and Pattern 3 (Call → Link).
     */
    @org.jetbrains.annotations.Nullable()
    public final com.rakshak.receiver.FraudSequenceStore.SequenceMatch onSmsReceived(@org.jetbrains.annotations.NotNull()
    java.lang.String sender, @org.jetbrains.annotations.NotNull()
    java.lang.String body, int riskScore) {
        return null;
    }
    
    /**
     * Called by CallReceiver AFTER a call is recorded.
     * Checks if a suspicious SMS arrived before this call (Pattern 1: SMS → Call).
     * Returns SequenceMatch if detected, else null.
     */
    @org.jetbrains.annotations.Nullable()
    public final com.rakshak.receiver.FraudSequenceStore.SequenceMatch checkPatternAfterCall() {
        return null;
    }
    
    /**
     * True if 3+ distinct actors (callers + SMS senders) in last 5 minutes.
     */
    public final boolean detectMultiActorPattern() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.rakshak.receiver.FraudSequenceStore.SmsType classifySms(@org.jetbrains.annotations.NotNull()
    java.lang.String body) {
        return null;
    }
    
    private final com.rakshak.receiver.FraudSequenceStore.SequenceMatch buildSmsAfterCallMatch(com.rakshak.receiver.FraudSequenceStore.RecentCallEvent call, com.rakshak.receiver.FraudSequenceStore.RecentSmsEvent sms) {
        return null;
    }
    
    private final void pruneAll() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\bH\u00c6\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019"}, d2 = {"Lcom/rakshak/receiver/FraudSequenceStore$RecentCallEvent;", "", "callerNumber", "", "isUnknown", "", "isHidden", "timestamp", "", "(Ljava/lang/String;ZZJ)V", "getCallerNumber", "()Ljava/lang/String;", "()Z", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
    public static final class RecentCallEvent {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String callerNumber = null;
        private final boolean isUnknown = false;
        private final boolean isHidden = false;
        private final long timestamp = 0L;
        
        public RecentCallEvent(@org.jetbrains.annotations.NotNull()
        java.lang.String callerNumber, boolean isUnknown, boolean isHidden, long timestamp) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getCallerNumber() {
            return null;
        }
        
        public final boolean isUnknown() {
            return false;
        }
        
        public final boolean isHidden() {
            return false;
        }
        
        public final long getTimestamp() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        public final boolean component2() {
            return false;
        }
        
        public final boolean component3() {
            return false;
        }
        
        public final long component4() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rakshak.receiver.FraudSequenceStore.RecentCallEvent copy(@org.jetbrains.annotations.NotNull()
        java.lang.String callerNumber, boolean isUnknown, boolean isHidden, long timestamp) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\nH\u00c6\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u0007H\u00d6\u0001J\t\u0010\u001f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006 "}, d2 = {"Lcom/rakshak/receiver/FraudSequenceStore$RecentSmsEvent;", "", "sender", "", "smsType", "Lcom/rakshak/receiver/FraudSequenceStore$SmsType;", "riskScore", "", "bodySnippet", "timestamp", "", "(Ljava/lang/String;Lcom/rakshak/receiver/FraudSequenceStore$SmsType;ILjava/lang/String;J)V", "getBodySnippet", "()Ljava/lang/String;", "getRiskScore", "()I", "getSender", "getSmsType", "()Lcom/rakshak/receiver/FraudSequenceStore$SmsType;", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
    public static final class RecentSmsEvent {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String sender = null;
        @org.jetbrains.annotations.NotNull()
        private final com.rakshak.receiver.FraudSequenceStore.SmsType smsType = null;
        private final int riskScore = 0;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String bodySnippet = null;
        private final long timestamp = 0L;
        
        public RecentSmsEvent(@org.jetbrains.annotations.NotNull()
        java.lang.String sender, @org.jetbrains.annotations.NotNull()
        com.rakshak.receiver.FraudSequenceStore.SmsType smsType, int riskScore, @org.jetbrains.annotations.NotNull()
        java.lang.String bodySnippet, long timestamp) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getSender() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rakshak.receiver.FraudSequenceStore.SmsType getSmsType() {
            return null;
        }
        
        public final int getRiskScore() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getBodySnippet() {
            return null;
        }
        
        public final long getTimestamp() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rakshak.receiver.FraudSequenceStore.SmsType component2() {
            return null;
        }
        
        public final int component3() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component4() {
            return null;
        }
        
        public final long component5() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rakshak.receiver.FraudSequenceStore.RecentSmsEvent copy(@org.jetbrains.annotations.NotNull()
        java.lang.String sender, @org.jetbrains.annotations.NotNull()
        com.rakshak.receiver.FraudSequenceStore.SmsType smsType, int riskScore, @org.jetbrains.annotations.NotNull()
        java.lang.String bodySnippet, long timestamp) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\t\u0010 \u001a\u00020\u000bH\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u000eH\u00c6\u0003JS\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eH\u00c6\u0001J\u0013\u0010$\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010&\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\'\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b\u00a8\u0006("}, d2 = {"Lcom/rakshak/receiver/FraudSequenceStore$SequenceMatch;", "", "patternName", "", "bonusScore", "", "callEvent", "Lcom/rakshak/receiver/FraudSequenceStore$RecentCallEvent;", "smsEvent", "Lcom/rakshak/receiver/FraudSequenceStore$RecentSmsEvent;", "gapSeconds", "", "description", "isMultiActor", "", "(Ljava/lang/String;ILcom/rakshak/receiver/FraudSequenceStore$RecentCallEvent;Lcom/rakshak/receiver/FraudSequenceStore$RecentSmsEvent;JLjava/lang/String;Z)V", "getBonusScore", "()I", "getCallEvent", "()Lcom/rakshak/receiver/FraudSequenceStore$RecentCallEvent;", "getDescription", "()Ljava/lang/String;", "getGapSeconds", "()J", "()Z", "getPatternName", "getSmsEvent", "()Lcom/rakshak/receiver/FraudSequenceStore$RecentSmsEvent;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_debug"})
    public static final class SequenceMatch {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String patternName = null;
        private final int bonusScore = 0;
        @org.jetbrains.annotations.Nullable()
        private final com.rakshak.receiver.FraudSequenceStore.RecentCallEvent callEvent = null;
        @org.jetbrains.annotations.Nullable()
        private final com.rakshak.receiver.FraudSequenceStore.RecentSmsEvent smsEvent = null;
        private final long gapSeconds = 0L;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String description = null;
        private final boolean isMultiActor = false;
        
        public SequenceMatch(@org.jetbrains.annotations.NotNull()
        java.lang.String patternName, int bonusScore, @org.jetbrains.annotations.Nullable()
        com.rakshak.receiver.FraudSequenceStore.RecentCallEvent callEvent, @org.jetbrains.annotations.Nullable()
        com.rakshak.receiver.FraudSequenceStore.RecentSmsEvent smsEvent, long gapSeconds, @org.jetbrains.annotations.NotNull()
        java.lang.String description, boolean isMultiActor) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getPatternName() {
            return null;
        }
        
        public final int getBonusScore() {
            return 0;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.rakshak.receiver.FraudSequenceStore.RecentCallEvent getCallEvent() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.rakshak.receiver.FraudSequenceStore.RecentSmsEvent getSmsEvent() {
            return null;
        }
        
        public final long getGapSeconds() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getDescription() {
            return null;
        }
        
        public final boolean isMultiActor() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        public final int component2() {
            return 0;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.rakshak.receiver.FraudSequenceStore.RecentCallEvent component3() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.rakshak.receiver.FraudSequenceStore.RecentSmsEvent component4() {
            return null;
        }
        
        public final long component5() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component6() {
            return null;
        }
        
        public final boolean component7() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rakshak.receiver.FraudSequenceStore.SequenceMatch copy(@org.jetbrains.annotations.NotNull()
        java.lang.String patternName, int bonusScore, @org.jetbrains.annotations.Nullable()
        com.rakshak.receiver.FraudSequenceStore.RecentCallEvent callEvent, @org.jetbrains.annotations.Nullable()
        com.rakshak.receiver.FraudSequenceStore.RecentSmsEvent smsEvent, long gapSeconds, @org.jetbrains.annotations.NotNull()
        java.lang.String description, boolean isMultiActor) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/rakshak/receiver/FraudSequenceStore$SmsType;", "", "(Ljava/lang/String;I)V", "OTP", "PHISHING_LINK", "SUSPICIOUS_OTHER", "SAFE", "app_debug"})
    public static enum SmsType {
        /*public static final*/ OTP /* = new OTP() */,
        /*public static final*/ PHISHING_LINK /* = new PHISHING_LINK() */,
        /*public static final*/ SUSPICIOUS_OTHER /* = new SUSPICIOUS_OTHER() */,
        /*public static final*/ SAFE /* = new SAFE() */;
        
        SmsType() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.rakshak.receiver.FraudSequenceStore.SmsType> getEntries() {
            return null;
        }
    }
}