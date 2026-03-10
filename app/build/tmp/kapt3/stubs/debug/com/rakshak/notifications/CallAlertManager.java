package com.rakshak.notifications;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\tH\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u001e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0013J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lcom/rakshak/notifications/CallAlertManager;", "", "()V", "CALL_CHANNEL_ID", "", "CALL_VIBRATION_HIGH", "", "CALL_VIBRATION_WARN", "NOTIF_ID_BASE", "", "buildRiskBar", "score", "createCallNotificationChannel", "", "context", "Landroid/content/Context;", "showCallAlert", "incomingNumber", "result", "Lcom/rakshak/analyzer/CallRiskAnalyzer$CallAnalysisResult;", "triggerCallVibration", "isHighRisk", "", "app_debug"})
public final class CallAlertManager {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CALL_CHANNEL_ID = "rakshak_call_alerts";
    private static final int NOTIF_ID_BASE = 3000;
    @org.jetbrains.annotations.NotNull()
    private static final long[] CALL_VIBRATION_HIGH = {0L, 500L, 200L, 500L, 200L, 500L, 200L, 1000L};
    @org.jetbrains.annotations.NotNull()
    private static final long[] CALL_VIBRATION_WARN = {0L, 400L, 200L, 400L};
    @org.jetbrains.annotations.NotNull()
    public static final com.rakshak.notifications.CallAlertManager INSTANCE = null;
    
    private CallAlertManager() {
        super();
    }
    
    public final void createCallNotificationChannel(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    public final void showCallAlert(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String incomingNumber, @org.jetbrains.annotations.NotNull()
    com.rakshak.analyzer.CallRiskAnalyzer.CallAnalysisResult result) {
    }
    
    private final java.lang.String buildRiskBar(int score) {
        return null;
    }
    
    private final void triggerCallVibration(android.content.Context context, boolean isHighRisk) {
    }
}