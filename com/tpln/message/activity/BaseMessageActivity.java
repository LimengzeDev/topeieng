package com.tpln.message.activity;

import android.view.View;
import android.view.View.OnClickListener;
import androidx.databinding.ViewDataBinding;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.message.fragment.EmptyFragment;
import com.tpln.message.fragment.NetErrorFragment;
import com.tpln.mvvm.activity.UiStateActivity;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0014J\b\u0010\u0019\u001a\u00020\u0017H\u0014J\b\u0010\u001a\u001a\u00020\u0017H\u0014J6\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010!\u001a\u00020\u001d2\b\b\u0002\u0010\"\u001a\u00020\u001dH\u0004J\"\u0010#\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/tpln/message/activity/BaseMessageActivity;", "T", "Landroidx/databinding/ViewDataBinding;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "()V", "mEmptyFragment", "Lcom/tpln/message/fragment/EmptyFragment;", "getMEmptyFragment", "()Lcom/tpln/message/fragment/EmptyFragment;", "mEmptyFragment$delegate", "Lkotlin/Lazy;", "mNetErrorFragment", "Lcom/tpln/message/fragment/NetErrorFragment;", "getMNetErrorFragment", "()Lcom/tpln/message/fragment/NetErrorFragment;", "mNetErrorFragment$delegate", "parentOnClickListener", "Landroid/view/View$OnClickListener;", "getParentOnClickListener", "()Landroid/view/View$OnClickListener;", "setParentOnClickListener", "(Landroid/view/View$OnClickListener;)V", "hide", "", "onDestroy", "onPause", "onResume", "showEmpty", "res", "", "bgColor", "emptyDesc", "", "emptyType", "emptyRes", "showNetError", "enmessage_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: BaseMessageActivity.kt */
public abstract class BaseMessageActivity<T extends ViewDataBinding> extends UiStateActivity<T> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy mEmptyFragment$delegate;
    @NotNull
    private final Lazy mNetErrorFragment$delegate;
    @NotNull
    private OnClickListener parentOnClickListener;

    public static /* synthetic */ void a(BaseMessageActivity baseMessageActivity, View view) {
    }

    private final EmptyFragment getMEmptyFragment() {
        return null;
    }

    private final NetErrorFragment getMNetErrorFragment() {
        return null;
    }

    @SensorsDataInstrumented
    /* renamed from: parentOnClickListener$lambda-0 */
    private static final void m399parentOnClickListener$lambda-0(BaseMessageActivity baseMessageActivity, View view) {
    }

    public static /* synthetic */ void showEmpty$default(BaseMessageActivity baseMessageActivity, int i, int i2, String str, int i3, int i4, int i5, Object obj) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @NotNull
    protected final OnClickListener getParentOnClickListener() {
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public void hide() {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x0047 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.message.activity.BaseMessageActivity.hide():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    protected void onDestroy() {
        /*
        r1 = this;
        return;	 Catch:{ Exception -> 0x0007 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.message.activity.BaseMessageActivity.onDestroy():void");
    }

    protected void onPause() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    protected void onResume() {
        /*
        r1 = this;
        return;	 Catch:{ Exception -> 0x0004 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.message.activity.BaseMessageActivity.onResume():void");
    }

    protected final void setParentOnClickListener(@NotNull OnClickListener onClickListener) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    protected final void showEmpty(int r3, int r4, @org.jetbrains.annotations.Nullable java.lang.String r5, int r6, int r7) {
        /*
        r2 = this;
        return;	 Catch:{ Exception -> 0x0044 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.message.activity.BaseMessageActivity.showEmpty(int, int, java.lang.String, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public synchronized void showNetError(int r3, int r4, @org.jetbrains.annotations.Nullable android.view.View.OnClickListener r5) {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.message.activity.BaseMessageActivity.showNetError(int, int, android.view.View$OnClickListener):void");
    }
}