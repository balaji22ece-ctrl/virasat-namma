package com.virasatnamma.data.repository;

/**
 * Repository for Heritage Sites
 * Implements MVVM pattern for data management
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J(\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000f0\u0012J\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000f0\u0012J\u000e\u0010\u0016\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0002\u0010\u0018J\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001a\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u00020\u001dH\u0086@\u00a2\u0006\u0002\u0010\u0018J\u001a\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000f0\u00122\u0006\u0010\u001f\u001a\u00020\nJ\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0018J\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0018J\u000e\u0010#\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0018J\u0016\u0010$\u001a\u00020%2\u0006\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010&\u001a\u00020\b2\u0006\u0010\'\u001a\u00020!H\u0086@\u00a2\u0006\u0002\u0010(J\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\u0006\u0010*\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010+\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u001bJ\f\u0010,\u001a\u00020\u0015*\u00020\u0010H\u0002J\f\u0010-\u001a\u00020\u0013*\u00020!H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006."}, d2 = {"Lcom/virasatnamma/data/repository/HeritageRepository;", "", "siteDao", "Lcom/virasatnamma/data/local/SiteDao;", "checkInDao", "Lcom/virasatnamma/data/local/CheckInDao;", "(Lcom/virasatnamma/data/local/SiteDao;Lcom/virasatnamma/data/local/CheckInDao;)V", "addCheckIn", "", "siteId", "", "siteName", "siteImageUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateSampleSites", "", "Lcom/virasatnamma/data/local/SiteEntity;", "getAllCheckIns", "Lkotlinx/coroutines/flow/Flow;", "Lcom/virasatnamma/data/local/VisitRecord;", "getAllSites", "Lcom/virasatnamma/data/local/HeritageLocation;", "getDigitalPassport", "Lcom/virasatnamma/data/local/DigitalPassport;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSiteById", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSiteCount", "", "getSitesByCategory", "category", "getUnsyncedCheckIns", "Lcom/virasatnamma/data/local/CheckInEntity;", "getVisitedSiteIds", "initializeSampleData", "isVisited", "", "markCheckInSynced", "checkIn", "(Lcom/virasatnamma/data/local/CheckInEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchSites", "query", "updateSiteVisitCount", "toHeritageLocation", "toVisitRecord", "app_debug"})
public final class HeritageRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.virasatnamma.data.local.SiteDao siteDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.virasatnamma.data.local.CheckInDao checkInDao = null;
    
    public HeritageRepository(@org.jetbrains.annotations.NotNull()
    com.virasatnamma.data.local.SiteDao siteDao, @org.jetbrains.annotations.NotNull()
    com.virasatnamma.data.local.CheckInDao checkInDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.virasatnamma.data.local.HeritageLocation>> getAllSites() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getSiteById(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.virasatnamma.data.local.HeritageLocation> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object searchSites(@org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.virasatnamma.data.local.HeritageLocation>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.virasatnamma.data.local.HeritageLocation>> getSitesByCategory(@org.jetbrains.annotations.NotNull()
    java.lang.String category) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object initializeSampleData(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addCheckIn(@org.jetbrains.annotations.NotNull()
    java.lang.String siteId, @org.jetbrains.annotations.NotNull()
    java.lang.String siteName, @org.jetbrains.annotations.NotNull()
    java.lang.String siteImageUrl, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.virasatnamma.data.local.VisitRecord>> getAllCheckIns() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object isVisited(@org.jetbrains.annotations.NotNull()
    java.lang.String siteId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getVisitedSiteIds(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getDigitalPassport(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.virasatnamma.data.local.DigitalPassport> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getSiteCount(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateSiteVisitCount(@org.jetbrains.annotations.NotNull()
    java.lang.String siteId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getUnsyncedCheckIns(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.virasatnamma.data.local.CheckInEntity>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object markCheckInSynced(@org.jetbrains.annotations.NotNull()
    com.virasatnamma.data.local.CheckInEntity checkIn, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final com.virasatnamma.data.local.HeritageLocation toHeritageLocation(com.virasatnamma.data.local.SiteEntity $this$toHeritageLocation) {
        return null;
    }
    
    private final com.virasatnamma.data.local.VisitRecord toVisitRecord(com.virasatnamma.data.local.CheckInEntity $this$toVisitRecord) {
        return null;
    }
    
    private final java.util.List<com.virasatnamma.data.local.SiteEntity> generateSampleSites() {
        return null;
    }
}