package com.tpln.netty.activity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0002J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u000bH\u0014J\b\u0010\u0010\u001a\u00020\u000bH\u0014J\b\u0010\u0011\u001a\u00020\u000bH\u0003R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/tpln/netty/activity/LogActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "dataList", "", "", "lastTime", "", "logList", "Landroidx/recyclerview/widget/RecyclerView;", "initRecyclerView", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onResume", "registLogObs", "TextListAdapter", "netty_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: LogActivity.kt */
public final class LogActivity extends AppCompatActivity {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final List<String> dataList;
    private long lastTime;
    private RecyclerView logList;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0011B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\bH\u0017J\u001c\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/tpln/netty/activity/LogActivity$TextListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tpln/netty/activity/LogActivity$TextListAdapter$TextViewHolder;", "dataList", "", "", "(Ljava/util/List;)V", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "TextViewHolder", "netty_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: LogActivity.kt */
    public static final class TextListAdapter extends Adapter<TextViewHolder> {
        @NotNull
        private final List<String> dataList;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tpln/netty/activity/LogActivity$TextListAdapter$TextViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tpln/netty/activity/LogActivity$TextListAdapter;Landroid/view/View;)V", "textPosition", "Landroid/widget/TextView;", "getTextPosition", "()Landroid/widget/TextView;", "textView", "getTextView", "netty_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        /* compiled from: LogActivity.kt */
        public final class TextViewHolder extends ViewHolder {
            @NotNull
            private final TextView textPosition;
            @NotNull
            private final TextView textView;
            final /* synthetic */ TextListAdapter this$0;

            public TextViewHolder(@NotNull TextListAdapter textListAdapter, View view) {
            }

            @NotNull
            public final TextView getTextPosition() {
                return null;
            }

            @NotNull
            public final TextView getTextView() {
                return null;
            }
        }

        public TextListAdapter(@NotNull List<String> list) {
        }

        public int getItemCount() {
            return 0;
        }

        @SuppressLint({"SetTextI18n"})
        public void onBindViewHolder(@NotNull TextViewHolder textViewHolder, int i) {
        }

        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return null;
        }
    }

    private final void initRecyclerView() {
    }

    @SuppressLint({"NotifyDataSetChanged", "ClickableViewAccessibility"})
    private final void registLogObs() {
    }

    /* renamed from: registLogObs$lambda-0 */
    private static final boolean m439registLogObs$lambda-0(LogActivity logActivity, View view, MotionEvent motionEvent) {
        return false;
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    protected void onCreate(@Nullable Bundle bundle) {
    }

    protected void onDestroy() {
    }

    protected void onResume() {
    }
}