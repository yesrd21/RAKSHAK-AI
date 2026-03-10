package com.rakshak.database.dao;

/**
 * Data Access Object for ScanStats table.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\'J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u00a7@\u00a2\u0006\u0002\u0010\u0006J&\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0004H\u00a7@\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0004H\u00a7@\u00a2\u0006\u0002\u0010\u0010\u00a8\u0006\u0012"}, d2 = {"Lcom/rakshak/database/dao/ScanStatsDao;", "", "getStats", "Landroidx/lifecycle/LiveData;", "Lcom/rakshak/database/entities/ScanStats;", "getStatsSync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "incrementStats", "", "highRisk", "", "suspicious", "safe", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertStats", "stats", "(Lcom/rakshak/database/entities/ScanStats;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateStats", "app_debug"})
@androidx.room.Dao()
public abstract interface ScanStatsDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertStats(@org.jetbrains.annotations.NotNull()
    com.rakshak.database.entities.ScanStats stats, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateStats(@org.jetbrains.annotations.NotNull()
    com.rakshak.database.entities.ScanStats stats, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM scan_stats WHERE id = 1")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<com.rakshak.database.entities.ScanStats> getStats();
    
    @androidx.room.Query(value = "SELECT * FROM scan_stats WHERE id = 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getStatsSync(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.rakshak.database.entities.ScanStats> $completion);
    
    @androidx.room.Query(value = "\n        UPDATE scan_stats \n        SET totalScanned = totalScanned + 1,\n            highRiskCount = highRiskCount + :highRisk,\n            suspiciousCount = suspiciousCount + :suspicious,\n            safeCount = safeCount + :safe\n        WHERE id = 1\n    ")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object incrementStats(int highRisk, int suspicious, int safe, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}