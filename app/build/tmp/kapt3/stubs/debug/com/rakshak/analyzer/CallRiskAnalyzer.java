package com.rakshak.analyzer;

/**
 * CallRiskAnalyzer
 *
 * Privacy-safe call analysis — NEVER records or listens to call audio.
 * Only analyses the incoming caller ID (number/string).
 *
 * Five independent signals:
 * 1. Country code risk          — international / known scam-origin codes
 * 2. Hidden/private number      — no caller ID shown
 * 3. SMS–Call correlation       — same-number match (existing)
 * 4. Behavioral sequence        — different-number sequence (NEW: Pattern 1 SMS→Call)
 * 5. Community report count     — Firestore reports for this number
 *
 * Scoring:
 *  Hidden number                     +25
 *  Known high-risk country code      +30
 *  Other international (non-India)   +20
 *  Same-sender SMS correlation       +40
 *  Different-number sequence bonus   +15–30  ← NEW
 *  Community  1–4  reports           +10
 *  Community  5–9  reports           +20
 *  Community 10–19 reports           +30
 *  Community 20–49 reports           +35
 *  Community 50+   reports           +40
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bJB\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u000bH\u0002J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0002J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2 = {"Lcom/rakshak/analyzer/CallRiskAnalyzer;", "", "()V", "HIGH_RISK_COUNTRY_CODES", "", "", "INDIA_CODE", "analyze", "Lcom/rakshak/analyzer/CallRiskAnalyzer$CallAnalysisResult;", "incomingNumber", "communityReportCount", "", "buildSummary", "level", "Lcom/rakshak/analyzer/RiskLevel;", "signals", "", "score", "correlatedSms", "Lcom/rakshak/receiver/CallCorrelationStore$SmsEvent;", "seqMatch", "Lcom/rakshak/receiver/FraudSequenceStore$SequenceMatch;", "communityCount", "communityScore", "reportCount", "normaliseNumber", "number", "CallAnalysisResult", "app_debug"})
public final class CallRiskAnalyzer {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Map<java.lang.String, java.lang.String> HIGH_RISK_COUNTRY_CODES = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String INDIA_CODE = "+91";
    @org.jetbrains.annotations.NotNull()
    public static final com.rakshak.analyzer.CallRiskAnalyzer INSTANCE = null;
    
    private CallRiskAnalyzer() {
        super();
    }
    
    private final int communityScore(int reportCount) {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.rakshak.analyzer.CallRiskAnalyzer.CallAnalysisResult analyze(@org.jetbrains.annotations.NotNull()
    java.lang.String incomingNumber, int communityReportCount) {
        return null;
    }
    
    private final java.lang.String normaliseNumber(java.lang.String number) {
        return null;
    }
    
    private final java.lang.String buildSummary(com.rakshak.analyzer.RiskLevel level, java.util.List<java.lang.String> signals, int score, com.rakshak.receiver.CallCorrelationStore.SmsEvent correlatedSms, com.rakshak.receiver.FraudSequenceStore.SequenceMatch seqMatch, int communityCount) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0012\u0012\u0006\u0010\u0013\u001a\u00020\n\u00a2\u0006\u0002\u0010\u0014J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\u0012H\u00c6\u0003J\t\u0010\'\u001a\u00020\nH\u00c6\u0003J\t\u0010(\u001a\u00020\u0005H\u00c6\u0003J\t\u0010)\u001a\u00020\u0007H\u00c6\u0003J\t\u0010*\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\u0083\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\b\b\u0002\u0010\u0013\u001a\u00020\nH\u00c6\u0001J\u0013\u00101\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00103\u001a\u00020\u0003H\u00d6\u0001J\t\u00104\u001a\u00020\nH\u00d6\u0001R\u0011\u0010\u000f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0010\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0013\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001b\u00a8\u00065"}, d2 = {"Lcom/rakshak/analyzer/CallRiskAnalyzer$CallAnalysisResult;", "", "riskScore", "", "riskLevel", "Lcom/rakshak/analyzer/RiskLevel;", "isInternational", "", "isHidden", "countryDescription", "", "correlatedSms", "Lcom/rakshak/receiver/CallCorrelationStore$SmsEvent;", "sequenceMatch", "Lcom/rakshak/receiver/FraudSequenceStore$SequenceMatch;", "communityReportCount", "communityScore", "detectedSignals", "", "summary", "(ILcom/rakshak/analyzer/RiskLevel;ZZLjava/lang/String;Lcom/rakshak/receiver/CallCorrelationStore$SmsEvent;Lcom/rakshak/receiver/FraudSequenceStore$SequenceMatch;IILjava/util/List;Ljava/lang/String;)V", "getCommunityReportCount", "()I", "getCommunityScore", "getCorrelatedSms", "()Lcom/rakshak/receiver/CallCorrelationStore$SmsEvent;", "getCountryDescription", "()Ljava/lang/String;", "getDetectedSignals", "()Ljava/util/List;", "()Z", "getRiskLevel", "()Lcom/rakshak/analyzer/RiskLevel;", "getRiskScore", "getSequenceMatch", "()Lcom/rakshak/receiver/FraudSequenceStore$SequenceMatch;", "getSummary", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_debug"})
    public static final class CallAnalysisResult {
        private final int riskScore = 0;
        @org.jetbrains.annotations.NotNull()
        private final com.rakshak.analyzer.RiskLevel riskLevel = null;
        private final boolean isInternational = false;
        private final boolean isHidden = false;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String countryDescription = null;
        @org.jetbrains.annotations.Nullable()
        private final com.rakshak.receiver.CallCorrelationStore.SmsEvent correlatedSms = null;
        @org.jetbrains.annotations.Nullable()
        private final com.rakshak.receiver.FraudSequenceStore.SequenceMatch sequenceMatch = null;
        private final int communityReportCount = 0;
        private final int communityScore = 0;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<java.lang.String> detectedSignals = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String summary = null;
        
        public CallAnalysisResult(int riskScore, @org.jetbrains.annotations.NotNull()
        com.rakshak.analyzer.RiskLevel riskLevel, boolean isInternational, boolean isHidden, @org.jetbrains.annotations.Nullable()
        java.lang.String countryDescription, @org.jetbrains.annotations.Nullable()
        com.rakshak.receiver.CallCorrelationStore.SmsEvent correlatedSms, @org.jetbrains.annotations.Nullable()
        com.rakshak.receiver.FraudSequenceStore.SequenceMatch sequenceMatch, int communityReportCount, int communityScore, @org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.String> detectedSignals, @org.jetbrains.annotations.NotNull()
        java.lang.String summary) {
            super();
        }
        
        public final int getRiskScore() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rakshak.analyzer.RiskLevel getRiskLevel() {
            return null;
        }
        
        public final boolean isInternational() {
            return false;
        }
        
        public final boolean isHidden() {
            return false;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getCountryDescription() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.rakshak.receiver.CallCorrelationStore.SmsEvent getCorrelatedSms() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.rakshak.receiver.FraudSequenceStore.SequenceMatch getSequenceMatch() {
            return null;
        }
        
        public final int getCommunityReportCount() {
            return 0;
        }
        
        public final int getCommunityScore() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.String> getDetectedSignals() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getSummary() {
            return null;
        }
        
        public final int component1() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.String> component10() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component11() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rakshak.analyzer.RiskLevel component2() {
            return null;
        }
        
        public final boolean component3() {
            return false;
        }
        
        public final boolean component4() {
            return false;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component5() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.rakshak.receiver.CallCorrelationStore.SmsEvent component6() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.rakshak.receiver.FraudSequenceStore.SequenceMatch component7() {
            return null;
        }
        
        public final int component8() {
            return 0;
        }
        
        public final int component9() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rakshak.analyzer.CallRiskAnalyzer.CallAnalysisResult copy(int riskScore, @org.jetbrains.annotations.NotNull()
        com.rakshak.analyzer.RiskLevel riskLevel, boolean isInternational, boolean isHidden, @org.jetbrains.annotations.Nullable()
        java.lang.String countryDescription, @org.jetbrains.annotations.Nullable()
        com.rakshak.receiver.CallCorrelationStore.SmsEvent correlatedSms, @org.jetbrains.annotations.Nullable()
        com.rakshak.receiver.FraudSequenceStore.SequenceMatch sequenceMatch, int communityReportCount, int communityScore, @org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.String> detectedSignals, @org.jetbrains.annotations.NotNull()
        java.lang.String summary) {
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
}