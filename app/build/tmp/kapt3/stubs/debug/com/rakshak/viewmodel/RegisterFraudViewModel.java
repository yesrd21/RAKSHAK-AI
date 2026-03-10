package com.rakshak.viewmodel;

/**
 * RegisterFraudViewModel
 *
 * Submits fraud reports (SMS, Call, or Email) to Firebase Firestore.
 * Call reports don't require a message — description is optional.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u001bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0013\u001a\u00020\u0014J0\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\fR\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001c"}, d2 = {"Lcom/rakshak/viewmodel/RegisterFraudViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_submitStatus", "Landroidx/lifecycle/MutableLiveData;", "Lcom/rakshak/viewmodel/RegisterFraudViewModel$SubmitStatus;", "firestoreRepo", "Lcom/rakshak/repository/FirestoreRepository;", "fraudCategories", "", "", "getFraudCategories", "()Ljava/util/List;", "submitStatus", "Landroidx/lifecycle/LiveData;", "getSubmitStatus", "()Landroidx/lifecycle/LiveData;", "resetStatus", "", "submitFraudReport", "sourceNumber", "sourceEmail", "messagePattern", "category", "sourceType", "SubmitStatus", "app_debug"})
public final class RegisterFraudViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.rakshak.repository.FirestoreRepository firestoreRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.rakshak.viewmodel.RegisterFraudViewModel.SubmitStatus> _submitStatus = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.rakshak.viewmodel.RegisterFraudViewModel.SubmitStatus> submitStatus = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> fraudCategories = null;
    
    public RegisterFraudViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.rakshak.viewmodel.RegisterFraudViewModel.SubmitStatus> getSubmitStatus() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getFraudCategories() {
        return null;
    }
    
    /**
     * @param sourceType  "sms" | "call" | "email"
     * @param messagePattern  For SMS: message text. For call: optional description.
     */
    public final void submitFraudReport(@org.jetbrains.annotations.NotNull()
    java.lang.String sourceNumber, @org.jetbrains.annotations.NotNull()
    java.lang.String sourceEmail, @org.jetbrains.annotations.NotNull()
    java.lang.String messagePattern, @org.jetbrains.annotations.NotNull()
    java.lang.String category, @org.jetbrains.annotations.NotNull()
    java.lang.String sourceType) {
    }
    
    public final void resetStatus() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b\u00a8\u0006\t"}, d2 = {"Lcom/rakshak/viewmodel/RegisterFraudViewModel$SubmitStatus;", "", "()V", "Error", "Loading", "Success", "Lcom/rakshak/viewmodel/RegisterFraudViewModel$SubmitStatus$Error;", "Lcom/rakshak/viewmodel/RegisterFraudViewModel$SubmitStatus$Loading;", "Lcom/rakshak/viewmodel/RegisterFraudViewModel$SubmitStatus$Success;", "app_debug"})
    public static abstract class SubmitStatus {
        
        private SubmitStatus() {
            super();
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2 = {"Lcom/rakshak/viewmodel/RegisterFraudViewModel$SubmitStatus$Error;", "Lcom/rakshak/viewmodel/RegisterFraudViewModel$SubmitStatus;", "message", "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
        public static final class Error extends com.rakshak.viewmodel.RegisterFraudViewModel.SubmitStatus {
            @org.jetbrains.annotations.NotNull()
            private final java.lang.String message = null;
            
            public Error(@org.jetbrains.annotations.NotNull()
            java.lang.String message) {
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.lang.String getMessage() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.lang.String component1() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final com.rakshak.viewmodel.RegisterFraudViewModel.SubmitStatus.Error copy(@org.jetbrains.annotations.NotNull()
            java.lang.String message) {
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
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/rakshak/viewmodel/RegisterFraudViewModel$SubmitStatus$Loading;", "Lcom/rakshak/viewmodel/RegisterFraudViewModel$SubmitStatus;", "()V", "app_debug"})
        public static final class Loading extends com.rakshak.viewmodel.RegisterFraudViewModel.SubmitStatus {
            @org.jetbrains.annotations.NotNull()
            public static final com.rakshak.viewmodel.RegisterFraudViewModel.SubmitStatus.Loading INSTANCE = null;
            
            private Loading() {
            }
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/rakshak/viewmodel/RegisterFraudViewModel$SubmitStatus$Success;", "Lcom/rakshak/viewmodel/RegisterFraudViewModel$SubmitStatus;", "()V", "app_debug"})
        public static final class Success extends com.rakshak.viewmodel.RegisterFraudViewModel.SubmitStatus {
            @org.jetbrains.annotations.NotNull()
            public static final com.rakshak.viewmodel.RegisterFraudViewModel.SubmitStatus.Success INSTANCE = null;
            
            private Success() {
            }
        }
    }
}