package com.tpln.mailbox.activity;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.mailbox.databinding.LetterActivityBoxBinding;
import com.tpln.mailbox.databinding.LetterItemBoxBinding;
import com.tpln.mailbox.fragment.EmptyShowFragment;
import com.tpln.mailbox.model.ContactBean;
import com.tpln.mailbox.viewmodel.MailBoxViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u00020\u001fH\u0016J\b\u0010!\u001a\u00020\u001fH\u0016J\b\u0010\"\u001a\u00020\u001fH\u0016J\b\u0010#\u001a\u00020\u001fH\u0014J\b\u0010$\u001a\u00020\u001fH\u0014J2\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u001d2\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u001dH\u0002J\b\u0010,\u001a\u00020\u001fH\u0002J(\u0010-\u001a\u00020\u001f\"\u0004\b\u0000\u0010.2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u0002H.\u0018\u0001002\b\u00101\u001a\u0004\u0018\u000102H\u0002R'\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u0017\u0010\u0018¨\u00063"}, d2 = {"Lcom/tpln/mailbox/activity/LetterboxActivity;", "Lcom/tpln/mailbox/activity/BaseLetterBoxActivity;", "Lcom/tpln/mailbox/databinding/LetterActivityBoxBinding;", "()V", "mAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/mailbox/model/ContactBean;", "Lcom/tpln/mailbox/databinding/LetterItemBoxBinding;", "getMAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "mAdapter$delegate", "Lkotlin/Lazy;", "mEmptyFragment", "Lcom/tpln/mailbox/fragment/EmptyShowFragment;", "getMEmptyFragment", "()Lcom/tpln/mailbox/fragment/EmptyShowFragment;", "mEmptyFragment$delegate", "mLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "mOnClickListener", "Landroid/view/View$OnClickListener;", "viewModel", "Lcom/tpln/mailbox/viewmodel/MailBoxViewModel;", "getViewModel", "()Lcom/tpln/mailbox/viewmodel/MailBoxViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "init", "", "initData", "initObserve", "initView", "onDestroy", "onResume", "showEmpty", "res", "bgColor", "emptyDesc", "", "emptyType", "emptyRes", "showExitDialog", "startActivity", "T", "c", "Ljava/lang/Class;", "bundle", "Landroid/os/Bundle;", "mailbox_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "信箱", path = "/letterbox/mail/main")
/* compiled from: LetterboxActivity.kt */
public final class LetterboxActivity extends BaseLetterBoxActivity<LetterActivityBoxBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy mAdapter$delegate;
    @NotNull
    private final Lazy mEmptyFragment$delegate;
    @Nullable
    private LinearLayoutManager mLayoutManager;
    @NotNull
    private final OnClickListener mOnClickListener;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(LetterboxActivity letterboxActivity, View view) {
    }

    public static final /* synthetic */ void access$showEmpty(LetterboxActivity letterboxActivity, int i, int i2, String str, int i3, int i4) {
    }

    public static final /* synthetic */ void access$startActivity(LetterboxActivity letterboxActivity, Class cls, Bundle bundle) {
    }

    public static /* synthetic */ void b(LetterboxActivity letterboxActivity, View view) {
    }

    private final BaseRVSimpleAdapter<ContactBean, LetterItemBoxBinding> getMAdapter() {
        return null;
    }

    private final EmptyShowFragment getMEmptyFragment() {
        return null;
    }

    private final MailBoxViewModel getViewModel() {
        return null;
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-1$lambda-0 */
    private static final void m396initView$lambda-1$lambda-0(LetterboxActivity letterboxActivity, View view) {
    }

    @SensorsDataInstrumented
    /* renamed from: mOnClickListener$lambda-2 */
    private static final void m397mOnClickListener$lambda-2(LetterboxActivity letterboxActivity, View view) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private final void showEmpty(int r3, int r4, java.lang.String r5, int r6, int r7) {
        /*
        r2 = this;
        return;	 Catch:{ Exception -> 0x0044 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.mailbox.activity.LetterboxActivity.showEmpty(int, int, java.lang.String, int, int):void");
    }

    private final void showExitDialog() {
    }

    private final <T> void startActivity(Class<T> cls, Bundle bundle) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public final void init() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    protected void onDestroy() {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.mailbox.activity.LetterboxActivity.onDestroy():void");
    }

    protected void onResume() {
    }
}