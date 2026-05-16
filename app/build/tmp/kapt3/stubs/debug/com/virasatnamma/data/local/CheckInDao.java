package com.virasatnamma.data.local;

/**
 * Room DAO for Check-ins (Visits)
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u0014\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b0\nH\'J\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0013\u001a\u00020\u0014H\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\b\u00a8\u0006\u0017"}, d2 = {"Lcom/virasatnamma/data/local/CheckInDao;", "", "clearAllCheckIns", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCheckIn", "checkIn", "Lcom/virasatnamma/data/local/CheckInEntity;", "(Lcom/virasatnamma/data/local/CheckInEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllCheckIns", "Lkotlinx/coroutines/flow/Flow;", "", "getCheckInsForSite", "siteId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLatestCheckInForSite", "getUnsyncedCheckIns", "getVisitedSiteIds", "getVisitedSitesCount", "", "insertCheckIn", "updateCheckIn", "app_debug"})
@androidx.room.Dao()
public abstract interface CheckInDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertCheckIn(@org.jetbrains.annotations.NotNull()
    com.virasatnamma.data.local.CheckInEntity checkIn, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM check_ins ORDER BY timestamp DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.virasatnamma.data.local.CheckInEntity>> getAllCheckIns();
    
    @androidx.room.Query(value = "SELECT * FROM check_ins WHERE siteId = :siteId ORDER BY timestamp DESC LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getLatestCheckInForSite(@org.jetbrains.annotations.NotNull()
    java.lang.String siteId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.virasatnamma.data.local.CheckInEntity> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM check_ins WHERE siteId = :siteId ORDER BY timestamp DESC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCheckInsForSite(@org.jetbrains.annotations.NotNull()
    java.lang.String siteId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.virasatnamma.data.local.CheckInEntity>> $completion);
    
    @androidx.room.Query(value = "SELECT DISTINCT siteId FROM check_ins")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getVisitedSiteIds(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(DISTINCT siteId) FROM check_ins")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getVisitedSitesCount(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM check_ins WHERE synced = 0")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUnsyncedCheckIns(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.virasatnamma.data.local.CheckInEntity>> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateCheckIn(@org.jetbrains.annotations.NotNull()
    com.virasatnamma.data.local.CheckInEntity checkIn, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteCheckIn(@org.jetbrains.annotations.NotNull()
    com.virasatnamma.data.local.CheckInEntity checkIn, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM check_ins")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object clearAllCheckIns(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}