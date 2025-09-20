package com.tpln.smartpush.ui;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.mvvm.fragment.UiStateFragment;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.smartpush.databinding.FragmentPushBinding;
import com.tpln.smartpush.ui.bean.PushResultBean;
import com.tpln.smartpush.ui.provider.LoadFragmentService;
import com.tpln.smartpush.ui.provider.RequestService;
import com.tpln.smartpush.ui.viewmodel.PushViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0006\u0010\"\u001a\u00020#J\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020#H\u0016J\b\u0010'\u001a\u00020#H\u0016J\b\u0010(\u001a\u00020#H\u0016J\b\u0010)\u001a\u00020#H\u0016J\u0017\u0010*\u001a\u00020#2\b\u0010+\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0002\u0010,J\u0019\u0010-\u001a\u00020#2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0002\u0010,J\u0010\u0010/\u001a\u00020#2\u0006\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u00020#H\u0016J\b\u00103\u001a\u00020#H\u0016J\u0006\u00104\u001a\u00020#J\u0006\u00105\u001a\u00020#J\u0006\u00106\u001a\u00020#J\u0006\u00107\u001a\u00020#J\u0012\u00108\u001a\u0004\u0018\u00010\u00152\u0006\u0010+\u001a\u00020%H\u0002J\u000e\u00109\u001a\u00020#2\u0006\u0010:\u001a\u00020\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d¨\u0006;"}, d2 = {"Lcom/tpln/smartpush/ui/SmartPushFragment;", "Lcom/tpln/mvvm/fragment/UiStateFragment;", "Lcom/tpln/smartpush/databinding/FragmentPushBinding;", "()V", "bean", "Lcom/tpln/smartpush/ui/bean/PushResultBean;", "getBean", "()Lcom/tpln/smartpush/ui/bean/PushResultBean;", "setBean", "(Lcom/tpln/smartpush/ui/bean/PushResultBean;)V", "initTime", "", "lazyLoad", "", "rService", "Lcom/tpln/smartpush/ui/provider/RequestService;", "sService", "Lcom/tpln/core/router/provider/StatisticService;", "service", "Lcom/tpln/smartpush/ui/provider/LoadFragmentService;", "sonFragment", "Landroidx/fragment/app/Fragment;", "getSonFragment", "()Landroidx/fragment/app/Fragment;", "setSonFragment", "(Landroidx/fragment/app/Fragment;)V", "viewModel", "Lcom/tpln/smartpush/ui/viewmodel/PushViewModel;", "getViewModel", "()Lcom/tpln/smartpush/ui/viewmodel/PushViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "countPlusOne", "", "getLayoutId", "", "initArgus", "initData", "initObserve", "initView", "loadRecommendPage", "flag", "(Ljava/lang/Integer;)V", "loadRecommendType", "clickJump", "onAttach", "context", "Landroid/content/Context;", "onResume", "onStop", "reloadData", "resetLazyLoad", "showJumpDialog", "switchAudioVisualList", "switchPage", "updateJumpBtnStatus", "isShow", "smartPush_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: SmartPushFragment.kt */
public final class SmartPushFragment extends UiStateFragment<FragmentPushBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private PushResultBean bean;
    private long initTime;
    private boolean lazyLoad;
    @Autowired
    @Nullable
    @JvmField
    public RequestService rService;
    @Autowired
    @Nullable
    @JvmField
    public StatisticService sService;
    @Autowired
    @Nullable
    @JvmField
    public LoadFragmentService service;
    @Nullable
    private Fragment sonFragment;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(PushViewModel pushViewModel, SmartPushFragment smartPushFragment, Result result) {
    }

    public static final /* synthetic */ void access$loadRecommendType(SmartPushFragment smartPushFragment, Integer num) {
    }

    private final PushViewModel getViewModel() {
        return null;
    }

    private final void loadRecommendPage(Integer num) {
    }

    private final void loadRecommendType(Integer num) {
    }

    static /* synthetic */ void loadRecommendType$default(SmartPushFragment smartPushFragment, Integer num, int i, Object obj) {
    }

    /* renamed from: onAttach$lambda-3$lambda-2 */
    private static final void m454onAttach$lambda-3$lambda-2(PushViewModel pushViewModel, SmartPushFragment smartPushFragment, Result result) {
    }

    private final Fragment switchPage(int i) {
        return null;
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    public final void countPlusOne() {
    }

    @Nullable
    public final PushResultBean getBean() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @Nullable
    public final Fragment getSonFragment() {
        return null;
    }

    public void initArgus() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public void onAttach(@NotNull Context context) {
    }

    public /* synthetic */ void onDestroyView() {
    }

    public void onResume() {
    }

    public void onStop() {
    }

    public final void reloadData() {
    }

    public final void resetLazyLoad() {
    }

    public final void setBean(@Nullable PushResultBean pushResultBean) {
    }

    public final void setSonFragment(@Nullable Fragment fragment) {
    }

    public final void showJumpDialog() {
    }

    public final void switchAudioVisualList() {
    }

    public final void updateJumpBtnStatus(boolean z) {
    }
}