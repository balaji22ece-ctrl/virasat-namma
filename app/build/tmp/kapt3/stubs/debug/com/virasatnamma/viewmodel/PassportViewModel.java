package com.virasatnamma.viewmodel;

/**
 * ViewModel for Digital Passport Screen
 * Displays visited sites and check-in history
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0006\u0010\u0017\u001a\u00020\u0016R\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010\u00a8\u0006\u0018"}, d2 = {"Lcom/virasatnamma/viewmodel/PassportViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/virasatnamma/data/repository/HeritageRepository;", "(Lcom/virasatnamma/data/repository/HeritageRepository;)V", "_passportData", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/virasatnamma/data/local/DigitalPassport;", "_uiState", "Lcom/virasatnamma/viewmodel/PassportUiState;", "_visits", "", "Lcom/virasatnamma/data/local/VisitRecord;", "passportData", "Lkotlinx/coroutines/flow/StateFlow;", "getPassportData", "()Lkotlinx/coroutines/flow/StateFlow;", "uiState", "getUiState", "visits", "getVisits", "loadPassportData", "", "refresh", "app_debug"})
public final class PassportViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.virasatnamma.data.repository.HeritageRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.virasatnamma.data.local.DigitalPassport> _passportData = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.virasatnamma.data.local.DigitalPassport> passportData = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.virasatnamma.data.local.VisitRecord>> _visits = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.virasatnamma.data.local.VisitRecord>> visits = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.virasatnamma.viewmodel.PassportUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.virasatnamma.viewmodel.PassportUiState> uiState = null;
    
    public PassportViewModel(@org.jetbrains.annotations.NotNull()
    com.virasatnamma.data.repository.HeritageRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.virasatnamma.data.local.DigitalPassport> getPassportData() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.virasatnamma.data.local.VisitRecord>> getVisits() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.virasatnamma.viewmodel.PassportUiState> getUiState() {
        return null;
    }
    
    private final void loadPassportData() {
    }
    
    public final void refresh() {
    }
}