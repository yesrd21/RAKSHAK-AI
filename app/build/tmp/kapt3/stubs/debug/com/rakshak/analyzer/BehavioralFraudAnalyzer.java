package com.rakshak.analyzer;

/**
 * BehavioralFraudAnalyzer
 *
 * 10-rule fraud intelligence engine. Detects:
 *
 * Rule 1  — Fear / threat language             +20
 * Rule 2  — Urgency / time pressure            +20
 * Rule 3  — Authority impersonation            +15
 * Rule 4  — OTP / credential harvesting        +15
 * Rule 5  — Suspicious shortened URL           +25
 * Rule 6  — Regular URL present                +15
 * Rule 7  — KYC / document scam                +20  ← NEW
 * Rule 8  — Prize / lottery / reward scam      +20  ← NEW
 * Rule 9  — Job / investment scam              +15  ← NEW
 * Rule 10 — Impersonation of delivery/courier  +15  ← NEW
 * Sender trust penalty                          +5
 * Community reports (Firestore)           +5 to +25
 * Sequence bonus (cross-signal)          +15 to +30  ← NEW
 *
 * All existing rules and scoring are PRESERVED unchanged.
 * New rules only add on top.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J6\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005J8\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u000e\u0010!\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0015R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2 = {"Lcom/rakshak/analyzer/BehavioralFraudAnalyzer;", "", "()V", "AUTHORITY_PATTERNS", "", "", "DELIVERY_PATTERNS", "FEAR_PATTERNS", "JOB_INVESTMENT_PATTERNS", "KYC_PATTERNS", "OTP_PATTERNS", "PRIZE_PATTERNS", "SUSPICIOUS_DOMAINS", "URGENCY_PATTERNS", "URL_PATTERN", "Lkotlin/text/Regex;", "analyze", "Lcom/rakshak/analyzer/AnalysisResult;", "message", "sender", "communityReportCount", "", "sequenceBonus", "sequencePatternName", "buildSummary", "level", "Lcom/rakshak/analyzer/RiskLevel;", "patterns", "score", "reportCount", "sequencePattern", "classifySender", "Lcom/rakshak/analyzer/SenderTrust;", "communityScore", "app_debug"})
public final class BehavioralFraudAnalyzer {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> FEAR_PATTERNS = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> URGENCY_PATTERNS = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> AUTHORITY_PATTERNS = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> OTP_PATTERNS = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> KYC_PATTERNS = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> PRIZE_PATTERNS = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> JOB_INVESTMENT_PATTERNS = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> DELIVERY_PATTERNS = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex URL_PATTERN = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> SUSPICIOUS_DOMAINS = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.rakshak.analyzer.BehavioralFraudAnalyzer INSTANCE = null;
    
    private BehavioralFraudAnalyzer() {
        super();
    }
    
    public final int communityScore(int reportCount) {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.rakshak.analyzer.AnalysisResult analyze(@org.jetbrains.annotations.NotNull()
    java.lang.String message, @org.jetbrains.annotations.NotNull()
    java.lang.String sender, int communityReportCount, int sequenceBonus, @org.jetbrains.annotations.Nullable()
    java.lang.String sequencePatternName) {
        return null;
    }
    
    private final com.rakshak.analyzer.SenderTrust classifySender(java.lang.String sender) {
        return null;
    }
    
    private final java.lang.String buildSummary(com.rakshak.analyzer.RiskLevel level, java.util.List<java.lang.String> patterns, int score, int reportCount, java.lang.String sequencePattern) {
        return null;
    }
}