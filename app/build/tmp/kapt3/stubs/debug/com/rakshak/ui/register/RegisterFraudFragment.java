package com.rakshak.ui.register;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u000fH\u0002J$\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u000fH\u0016J\u001a\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001e\u001a\u00020\u000fH\u0002J\b\u0010\u001f\u001a\u00020\u000fH\u0002J\b\u0010 \u001a\u00020\u000fH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b\u00a8\u0006!"}, d2 = {"Lcom/rakshak/ui/register/RegisterFraudFragment;", "Landroidx/fragment/app/Fragment;", "()V", "_binding", "Lcom/rakshak/databinding/FragmentRegisterFraudBinding;", "binding", "getBinding", "()Lcom/rakshak/databinding/FragmentRegisterFraudBinding;", "viewModel", "Lcom/rakshak/viewmodel/RegisterFraudViewModel;", "getViewModel", "()Lcom/rakshak/viewmodel/RegisterFraudViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "clearForm", "", "getSelectedSourceType", "", "observeSubmitStatus", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onViewCreated", "view", "setupCategoryDropdown", "setupSourceTypeToggle", "setupSubmitButton", "app_debug"})
public final class RegisterFraudFragment extends androidx.fragment.app.Fragment {
    @org.jetbrains.annotations.Nullable()
    private com.rakshak.databinding.FragmentRegisterFraudBinding _binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    
    public RegisterFraudFragment() {
        super();
    }
    
    private final com.rakshak.databinding.FragmentRegisterFraudBinding getBinding() {
        return null;
    }
    
    private final com.rakshak.viewmodel.RegisterFraudViewModel getViewModel() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull()
    android.view.LayoutInflater inflater, @org.jetbrains.annotations.Nullable()
    android.view.ViewGroup container, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
        return null;
    }
    
    @java.lang.Override()
    public void onViewCreated(@org.jetbrains.annotations.NotNull()
    android.view.View view, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupCategoryDropdown() {
    }
    
    /**
     * When user selects Call — hide SMS message field, show call description field.
     * When user selects Email — hide phone field, show email + message fields.
     * When user selects SMS — show all original fields.
     */
    private final void setupSourceTypeToggle() {
    }
    
    private final java.lang.String getSelectedSourceType() {
        return null;
    }
    
    private final void setupSubmitButton() {
    }
    
    private final void observeSubmitStatus() {
    }
    
    private final void clearForm() {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
}