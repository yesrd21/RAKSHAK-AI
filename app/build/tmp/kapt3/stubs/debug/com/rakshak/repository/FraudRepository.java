package com.rakshak.repository;

/**
 * FraudRepository
 *
 * Single source of truth for all data operations.
 * ViewModels interact ONLY through this repository.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0002\u0010\u0018J\u000e\u0010\u0019\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010\u0018J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0015J\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@\u00a2\u0006\u0002\u0010\u001fJ\u001e\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0086@\u00a2\u0006\u0002\u0010$R\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"}, d2 = {"Lcom/rakshak/repository/FraudRepository;", "", "fraudReportDao", "Lcom/rakshak/database/dao/FraudReportDao;", "scanStatsDao", "Lcom/rakshak/database/dao/ScanStatsDao;", "(Lcom/rakshak/database/dao/FraudReportDao;Lcom/rakshak/database/dao/ScanStatsDao;)V", "allReports", "Landroidx/lifecycle/LiveData;", "", "Lcom/rakshak/database/entities/FraudReport;", "getAllReports", "()Landroidx/lifecycle/LiveData;", "recentReports", "getRecentReports", "scanStats", "Lcom/rakshak/database/entities/ScanStats;", "getScanStats", "deleteReport", "", "report", "(Lcom/rakshak/database/entities/FraudReport;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTotalReportCount", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initStats", "insertReport", "", "searchReports", "query", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateStatsForScan", "isHighRisk", "", "isSuspicious", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class FraudRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.rakshak.database.dao.FraudReportDao fraudReportDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.rakshak.database.dao.ScanStatsDao scanStatsDao = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.rakshak.database.entities.FraudReport>> allReports = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.rakshak.database.entities.FraudReport>> recentReports = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.rakshak.database.entities.ScanStats> scanStats = null;
    
    public FraudRepository(@org.jetbrains.annotations.NotNull()
    com.rakshak.database.dao.FraudReportDao fraudReportDao, @org.jetbrains.annotations.NotNull()
    com.rakshak.database.dao.ScanStatsDao scanStatsDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.rakshak.database.entities.FraudReport>> getAllReports() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.rakshak.database.entities.FraudReport>> getRecentReports() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertReport(@org.jetbrains.annotations.NotNull()
    com.rakshak.database.entities.FraudReport report, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object searchReports(@org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.rakshak.database.entities.FraudReport>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getTotalReportCount(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteReport(@org.jetbrains.annotations.NotNull()
    com.rakshak.database.entities.FraudReport report, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.rakshak.database.entities.ScanStats> getScanStats() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object initStats(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateStatsForScan(boolean isHighRisk, boolean isSuspicious, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}