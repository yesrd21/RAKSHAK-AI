package com.rakshak.receiver;

/**
 * CallCorrelationStore
 *
 * In-memory store that tracks the last high-risk/suspicious SMS received
 * per sender, so that when a call arrives we can check if it falls within
 * the 10-minute correlation window.
 *
 * No persistent storage — intentionally ephemeral (cleared on app restart).
 * No call content is recorded; only sender + timestamp are kept.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007J\u000e\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/rakshak/receiver/CallCorrelationStore;", "", "()V", "CORRELATION_WINDOW_MS", "", "recentSuspiciousSmsList", "", "", "Lcom/rakshak/receiver/CallCorrelationStore$SmsEvent;", "getCorrelatedSms", "incomingNumber", "hasAnyRecentSuspiciousSms", "", "normaliseSender", "sender", "pruneExpired", "", "recordSuspiciousSms", "riskScore", "", "riskLabel", "secondsAgo", "event", "SmsEvent", "app_debug"})
public final class CallCorrelationStore {
    
    /**
     * How long (ms) after a suspicious SMS we still flag a follow-up call.
     */
    public static final long CORRELATION_WINDOW_MS = 600000L;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Map<java.lang.String, com.rakshak.receiver.CallCorrelationStore.SmsEvent> recentSuspiciousSmsList = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.rakshak.receiver.CallCorrelationStore INSTANCE = null;
    
    private CallCorrelationStore() {
        super();
    }
    
    /**
     * Called by SmsReceiver after analysis.
     * Only stores events that are SUSPICIOUS or HIGH_RISK.
     */
    public final void recordSuspiciousSms(@org.jetbrains.annotations.NotNull()
    java.lang.String sender, int riskScore, @org.jetbrains.annotations.NotNull()
    java.lang.String riskLabel) {
    }
    
    /**
     * Called by CallReceiver when an incoming call arrives.
     * Returns the matching SmsEvent if one exists within the correlation window,
     * or null if no recent suspicious SMS from this caller.
     */
    @org.jetbrains.annotations.Nullable()
    public final com.rakshak.receiver.CallCorrelationStore.SmsEvent getCorrelatedSms(@org.jetbrains.annotations.NotNull()
    java.lang.String incomingNumber) {
        return null;
    }
    
    /**
     * Returns ALL active (non-expired) suspicious SMS events — used to
     * check if ANY recent suspicious SMS exists even if sender numbers differ
     * (scammers sometimes use different numbers for SMS vs call).
     */
    public final boolean hasAnyRecentSuspiciousSms() {
        return false;
    }
    
    /**
     * How many seconds ago the SMS arrived (for notification message).
     */
    public final long secondsAgo(@org.jetbrains.annotations.NotNull()
    com.rakshak.receiver.CallCorrelationStore.SmsEvent event) {
        return 0L;
    }
    
    private final java.lang.String normaliseSender(java.lang.String sender) {
        return null;
    }
    
    private final void pruneExpired() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\bH\u00c6\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r\u00a8\u0006\u001b"}, d2 = {"Lcom/rakshak/receiver/CallCorrelationStore$SmsEvent;", "", "sender", "", "riskScore", "", "riskLabel", "receivedAt", "", "(Ljava/lang/String;ILjava/lang/String;J)V", "getReceivedAt", "()J", "getRiskLabel", "()Ljava/lang/String;", "getRiskScore", "()I", "getSender", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
    public static final class SmsEvent {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String sender = null;
        private final int riskScore = 0;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String riskLabel = null;
        private final long receivedAt = 0L;
        
        public SmsEvent(@org.jetbrains.annotations.NotNull()
        java.lang.String sender, int riskScore, @org.jetbrains.annotations.NotNull()
        java.lang.String riskLabel, long receivedAt) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getSender() {
            return null;
        }
        
        public final int getRiskScore() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getRiskLabel() {
            return null;
        }
        
        public final long getReceivedAt() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        public final int component2() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component3() {
            return null;
        }
        
        public final long component4() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.rakshak.receiver.CallCorrelationStore.SmsEvent copy(@org.jetbrains.annotations.NotNull()
        java.lang.String sender, int riskScore, @org.jetbrains.annotations.NotNull()
        java.lang.String riskLabel, long receivedAt) {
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