package com.tpln.module.passbook.med;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.module.passbook.isprint.ISprintDetailViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.refactor.databinding.ActivityMedDetailBinding;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/tpln/module/passbook/med/MedDetailActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/refactor/databinding/ActivityMedDetailBinding;", "()V", "mViewModel", "Lcom/tpln/module/passbook/isprint/ISprintDetailViewModel;", "getMViewModel", "()Lcom/tpln/module/passbook/isprint/ISprintDetailViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "medDetailAdapter", "Lcom/tpln/module/passbook/med/MedDetailAdapter;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initData", "", "initObserve", "initView", "isShowMedDetail", "", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "磨耳朵存折详情", path = "/maincomponent/sharpen_ear_detail")
/* compiled from: MedDetailActivity.kt */
public final class MedDetailActivity extends UiStateActivity<ActivityMedDetailBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy mViewModel$delegate;
    @Nullable
    private MedDetailAdapter medDetailAdapter;

    public static final /* synthetic */ void access$setMedDetailAdapter$p(MedDetailActivity medDetailActivity, MedDetailAdapter medDetailAdapter) {
    }

    private final ISprintDetailViewModel getMViewModel() {
        return null;
    }

    private final boolean isShowMedDetail() {
        return false;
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

    public int getLayoutId() {
        return 0;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }
}