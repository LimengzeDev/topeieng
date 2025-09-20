package com.tpln.habitclock.activity;

import androidx.lifecycle.MutableLiveData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.habitclock.adapter.RecordGroupAdapter;
import com.tpln.habitclock.databinding.ActivityRecordListBinding;
import com.tpln.habitclock.viewmodel.HabitClockViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\fH\u0016J\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001a\u001a\u00020\u0018H\u0016J\b\u0010\u001b\u001a\u00020\u0018H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0006\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/tpln/habitclock/activity/RecordListActivity;", "Lcom/tpln/habitclock/activity/HabitClockBaseActivity;", "Lcom/tpln/habitclock/databinding/ActivityRecordListBinding;", "()V", "adapter", "Lcom/tpln/habitclock/adapter/RecordGroupAdapter;", "isEmpty", "Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", "()Landroidx/lifecycle/MutableLiveData;", "mCurrentPage", "", "mMaxPage", "viewModel", "Lcom/tpln/habitclock/viewmodel/HabitClockViewModel;", "getViewModel", "()Lcom/tpln/habitclock/viewmodel/HabitClockViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "getPageDat", "", "initData", "initObserve", "initView", "habitclock_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "打卡日志", path = "/habitclock/reword")
/* compiled from: RecordListActivity.kt */
public final class RecordListActivity extends HabitClockBaseActivity<ActivityRecordListBinding> {
    @NotNull
    private final RecordGroupAdapter adapter;
    @NotNull
    private final MutableLiveData<Boolean> isEmpty;
    private int mCurrentPage;
    private int mMaxPage;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(RecordListActivity recordListActivity, Result result) {
    }

    private final HabitClockViewModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-4 */
    private static final void m371initObserve$lambda-4(RecordListActivity recordListActivity, Result result) {
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public final void getPageDat() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    @NotNull
    public final MutableLiveData<Boolean> isEmpty() {
        return null;
    }
}