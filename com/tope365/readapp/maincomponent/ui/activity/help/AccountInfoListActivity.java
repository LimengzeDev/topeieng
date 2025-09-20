package com.tope365.readapp.maincomponent.ui.activity.help;

import android.content.Intent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tope365.readapp.maincomponent.model.bean.ProductTypePower;
import com.tpln.mvvm.activity.PageSourceActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.refactor.databinding.ActivityAccountListInfoBinding;
import com.tpln.refactor.databinding.ItemAccountListInfoBinding;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J0\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\rH\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\rH\u0016J\u001a\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010!H\u0002J\b\u0010\"\u001a\u00020\u0014H\u0016J\b\u0010#\u001a\u00020\u0014H\u0016J\b\u0010$\u001a\u00020\u0014H\u0016J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020!J\b\u0010)\u001a\u00020\u0014H\u0016J\b\u0010*\u001a\u00020\u0014H\u0016J(\u0010+\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\rH\u0002J\u0012\u0010/\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u000101H\u0016R'\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00068BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0010\u0010\u0011¨\u00062"}, d2 = {"Lcom/tope365/readapp/maincomponent/ui/activity/help/AccountInfoListActivity;", "Lcom/tpln/mvvm/activity/PageSourceActivity;", "Lcom/tpln/refactor/databinding/ActivityAccountListInfoBinding;", "Lcom/tope365/readapp/maincomponent/model/bean/ProductTypePower;", "()V", "mAccountInfoResultAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/refactor/databinding/ItemAccountListInfoBinding;", "getMAccountInfoResultAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "mAccountInfoResultAdapter$delegate", "Lkotlin/Lazy;", "variableId", "", "viewModel", "Lcom/tope365/readapp/maincomponent/ui/activity/help/AccountInfoListViewModel;", "getViewModel", "()Lcom/tope365/readapp/maincomponent/ui/activity/help/AccountInfoListViewModel;", "viewModel$delegate", "addModuleInfo", "", "binding", "productTypePower", "validColorResId", "soonToExpireColorResId", "expiredColorResId", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "getLayoutId", "handleDescription", "description", "", "initData", "initObserve", "initView", "isValidDate", "", "dateStr", "format", "resumeRemoteData", "sensorsExposure", "setAccountState", "stateTextResId", "stateBackgroundResId", "textColorResId", "start", "intent", "Landroid/content/Intent;", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "账户信息", path = "/maincomponent/accountinfo_new")
/* compiled from: AccountInfoListActivity.kt */
public final class AccountInfoListActivity extends PageSourceActivity<ActivityAccountListInfoBinding, ProductTypePower> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy mAccountInfoResultAdapter$delegate;
    private final int variableId;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(AccountInfoListActivity accountInfoListActivity, Result result) {
    }

    public static final /* synthetic */ void access$addModuleInfo(AccountInfoListActivity accountInfoListActivity, ItemAccountListInfoBinding itemAccountListInfoBinding, ProductTypePower productTypePower, int i, int i2, int i3) {
    }

    public static final /* synthetic */ void access$handleDescription(AccountInfoListActivity accountInfoListActivity, ItemAccountListInfoBinding itemAccountListInfoBinding, String str) {
    }

    public static final /* synthetic */ void access$setAccountState(AccountInfoListActivity accountInfoListActivity, ItemAccountListInfoBinding itemAccountListInfoBinding, int i, int i2, int i3) {
    }

    private final void addModuleInfo(ItemAccountListInfoBinding itemAccountListInfoBinding, ProductTypePower productTypePower, int i, int i2, int i3) {
    }

    private final BaseRVSimpleAdapter<ProductTypePower, ItemAccountListInfoBinding> getMAccountInfoResultAdapter() {
        return null;
    }

    private final AccountInfoListViewModel getViewModel() {
        return null;
    }

    private final void handleDescription(ItemAccountListInfoBinding itemAccountListInfoBinding, String str) {
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m51initObserve$lambda-1(AccountInfoListActivity accountInfoListActivity, Result result) {
    }

    private final void setAccountState(ItemAccountListInfoBinding itemAccountListInfoBinding, int i, int i2, int i3) {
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

    @NotNull
    public XRecyclerView bindXRecyclerView() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0002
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
    public final boolean isValidDate(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull java.lang.String r6) {
        /*
        r4 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.help.AccountInfoListActivity.isValidDate(java.lang.String, java.lang.String):boolean");
    }

    public void resumeRemoteData() {
    }

    public void sensorsExposure() {
    }

    public void start(@Nullable Intent intent) {
    }
}