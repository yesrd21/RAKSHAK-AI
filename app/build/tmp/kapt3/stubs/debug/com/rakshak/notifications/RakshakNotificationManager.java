package com.rakshak.notifications;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\bH\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J*\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/rakshak/notifications/RakshakNotificationManager;", "", "()V", "HIGH_RISK_CHANNEL_ID", "", "HIGH_RISK_VIBRATION", "", "NOTIF_ID_BASE", "", "SUSPICIOUS_CHANNEL_ID", "SUSPICIOUS_VIBRATION", "buildRiskBar", "score", "createNotificationChannels", "", "context", "Landroid/content/Context;", "showFraudAlert", "sender", "result", "Lcom/rakshak/analyzer/AnalysisResult;", "seqMatch", "Lcom/rakshak/receiver/FraudSequenceStore$SequenceMatch;", "triggerAlarmVibration", "app_debug"})
public final class RakshakNotificationManager {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String HIGH_RISK_CHANNEL_ID = "rakshak_high_risk";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String SUSPICIOUS_CHANNEL_ID = "rakshak_suspicious";
    private static final int NOTIF_ID_BASE = 1000;
    @org.jetbrains.annotations.NotNull()
    private static final long[] HIGH_RISK_VIBRATION = {0L, 200L, 100L, 200L, 100L, 600L, 100L, 600L, 100L, 600L, 100L, 200L, 100L, 200L};
    @org.jetbrains.annotations.NotNull()
    private static final long[] SUSPICIOUS_VIBRATION = {0L, 300L, 150L, 300L, 150L, 300L};
    @org.jetbrains.annotations.NotNull()
    public static final com.rakshak.notifications.RakshakNotificationManager INSTANCE = null;
    
    private RakshakNotificationManager() {
        super();
    }
    
    public final void createNotificationChannels(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    public final void showFraudAlert(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String sender, @org.jetbrains.annotations.NotNull()
    com.rakshak.analyzer.AnalysisResult result, @org.jetbrains.annotations.Nullable()
    com.rakshak.receiver.FraudSequenceStore.SequenceMatch seqMatch) {
    }
    
    private final java.lang.String buildRiskBar(int score) {
        return null;
    }
    
    private final void triggerAlarmVibration(android.content.Context context) {
    }
}