package com.rakshak.ui.adapters;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u000e\u000fB\u0005\u00a2\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0016\u00a8\u0006\u0010"}, d2 = {"Lcom/rakshak/ui/adapters/CallLogAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/rakshak/database/entities/CallLogEntry;", "Lcom/rakshak/ui/adapters/CallLogAdapter$CallLogViewHolder;", "()V", "onBindViewHolder", "", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "CallLogViewHolder", "Companion", "app_debug"})
public final class CallLogAdapter extends androidx.recyclerview.widget.ListAdapter<com.rakshak.database.entities.CallLogEntry, com.rakshak.ui.adapters.CallLogAdapter.CallLogViewHolder> {
    @org.jetbrains.annotations.NotNull()
    private static final androidx.recyclerview.widget.DiffUtil.ItemCallback<com.rakshak.database.entities.CallLogEntry> DIFF = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.text.SimpleDateFormat DATE_FMT = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.rakshak.ui.adapters.CallLogAdapter.Companion Companion = null;
    
    public CallLogAdapter() {
        super(null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.rakshak.ui.adapters.CallLogAdapter.CallLogViewHolder onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    com.rakshak.ui.adapters.CallLogAdapter.CallLogViewHolder holder, int position) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0015\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e\u00a8\u0006\u0017"}, d2 = {"Lcom/rakshak/ui/adapters/CallLogAdapter$CallLogViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/rakshak/ui/adapters/CallLogAdapter;Landroid/view/View;)V", "cardCorrelation", "Landroidx/cardview/widget/CardView;", "getCardCorrelation", "()Landroidx/cardview/widget/CardView;", "cardRiskBadge", "getCardRiskBadge", "tvCallNumber", "Landroid/widget/TextView;", "getTvCallNumber", "()Landroid/widget/TextView;", "tvCallTime", "getTvCallTime", "tvCorrelation", "getTvCorrelation", "tvRiskScore", "getTvRiskScore", "tvSignals", "getTvSignals", "app_debug"})
    public final class CallLogViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final android.widget.TextView tvCallNumber = null;
        @org.jetbrains.annotations.NotNull()
        private final android.widget.TextView tvRiskScore = null;
        @org.jetbrains.annotations.NotNull()
        private final androidx.cardview.widget.CardView cardRiskBadge = null;
        @org.jetbrains.annotations.NotNull()
        private final android.widget.TextView tvSignals = null;
        @org.jetbrains.annotations.NotNull()
        private final androidx.cardview.widget.CardView cardCorrelation = null;
        @org.jetbrains.annotations.NotNull()
        private final android.widget.TextView tvCorrelation = null;
        @org.jetbrains.annotations.NotNull()
        private final android.widget.TextView tvCallTime = null;
        
        public CallLogViewHolder(@org.jetbrains.annotations.NotNull()
        android.view.View itemView) {
            super(null);
        }
        
        @org.jetbrains.annotations.NotNull()
        public final android.widget.TextView getTvCallNumber() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final android.widget.TextView getTvRiskScore() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final androidx.cardview.widget.CardView getCardRiskBadge() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final android.widget.TextView getTvSignals() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final androidx.cardview.widget.CardView getCardCorrelation() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final android.widget.TextView getTvCorrelation() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final android.widget.TextView getTvCallTime() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2 = {"Lcom/rakshak/ui/adapters/CallLogAdapter$Companion;", "", "()V", "DATE_FMT", "Ljava/text/SimpleDateFormat;", "DIFF", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/rakshak/database/entities/CallLogEntry;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}