package com.virasatnamma.navigation;

/**
 * Navigation Routes
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0007\b\t\nB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0004\u000b\f\r\u000e\u00a8\u0006\u000f"}, d2 = {"Lcom/virasatnamma/navigation/NavRoute;", "", "route", "", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "Home", "Passport", "Scanner", "SiteDetails", "Lcom/virasatnamma/navigation/NavRoute$Home;", "Lcom/virasatnamma/navigation/NavRoute$Passport;", "Lcom/virasatnamma/navigation/NavRoute$Scanner;", "Lcom/virasatnamma/navigation/NavRoute$SiteDetails;", "app_debug"})
public abstract class NavRoute {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String route = null;
    
    private NavRoute(java.lang.String route) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getRoute() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/virasatnamma/navigation/NavRoute$Home;", "Lcom/virasatnamma/navigation/NavRoute;", "()V", "app_debug"})
    public static final class Home extends com.virasatnamma.navigation.NavRoute {
        @org.jetbrains.annotations.NotNull()
        public static final com.virasatnamma.navigation.NavRoute.Home INSTANCE = null;
        
        private Home() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/virasatnamma/navigation/NavRoute$Passport;", "Lcom/virasatnamma/navigation/NavRoute;", "()V", "app_debug"})
    public static final class Passport extends com.virasatnamma.navigation.NavRoute {
        @org.jetbrains.annotations.NotNull()
        public static final com.virasatnamma.navigation.NavRoute.Passport INSTANCE = null;
        
        private Passport() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/virasatnamma/navigation/NavRoute$Scanner;", "Lcom/virasatnamma/navigation/NavRoute;", "()V", "app_debug"})
    public static final class Scanner extends com.virasatnamma.navigation.NavRoute {
        @org.jetbrains.annotations.NotNull()
        public static final com.virasatnamma.navigation.NavRoute.Scanner INSTANCE = null;
        
        private Scanner() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/virasatnamma/navigation/NavRoute$SiteDetails;", "Lcom/virasatnamma/navigation/NavRoute;", "()V", "createRoute", "", "siteId", "app_debug"})
    public static final class SiteDetails extends com.virasatnamma.navigation.NavRoute {
        @org.jetbrains.annotations.NotNull()
        public static final com.virasatnamma.navigation.NavRoute.SiteDetails INSTANCE = null;
        
        private SiteDetails() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String createRoute(@org.jetbrains.annotations.NotNull()
        java.lang.String siteId) {
            return null;
        }
    }
}