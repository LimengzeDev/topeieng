package com.tpln.habitclock.activity;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.crossprocess.ClockProvider;
import com.tpln.habitclock.adapter.HabitCardAdapter;
import com.tpln.habitclock.bean.HabitClockBean;
import com.tpln.habitclock.databinding.ActivityHabitListBinding;
import com.tpln.habitclock.viewmodel.HabitClockViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u0015H\u0016J\b\u0010\u001a\u001a\u00020\u0015H\u0016J\b\u0010\u001b\u001a\u00020\u0015H\u0016J\b\u0010\u001c\u001a\u00020\u0015H\u0016J(\u0010\u001d\u001a\u00020\u00152\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fH\u0002J\u0018\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006&"}, d2 = {"Lcom/tpln/habitclock/activity/HabitListActivity;", "Lcom/tpln/habitclock/activity/HabitClockBaseActivity;", "Lcom/tpln/habitclock/databinding/ActivityHabitListBinding;", "()V", "currentPosition", "", "finishAdapter", "Lcom/tpln/habitclock/adapter/HabitCardAdapter;", "mHabitId", "", "mProvider", "Lcom/tpln/crossprocess/ClockProvider;", "kotlin.jvm.PlatformType", "unFinishAdapter", "viewModel", "Lcom/tpln/habitclock/viewmodel/HabitClockViewModel;", "getViewModel", "()Lcom/tpln/habitclock/viewmodel/HabitClockViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindAction", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initData", "initObserve", "initView", "resumeRemoteData", "setView", "finishedHabits", "", "Lcom/tpln/habitclock/bean/HabitClockBean;", "unFinishedHabits", "showConfirmDialog", "habitName", "", "habitId", "habitclock_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "习惯列表", path = "/habitclock/list")
/* compiled from: HabitListActivity.kt */
public final class HabitListActivity extends HabitClockBaseActivity<ActivityHabitListBinding> {
    private int currentPosition;
    @NotNull
    private final HabitCardAdapter finishAdapter;
    private long mHabitId;
    private final ClockProvider mProvider;
    @NotNull
    private final HabitCardAdapter unFinishAdapter;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(HabitListActivity habitListActivity, Result result) {
    }

    public static final /* synthetic */ void access$setCurrentPosition$p(HabitListActivity habitListActivity, int i) {
    }

    public static final /* synthetic */ void access$setMHabitId$p(HabitListActivity habitListActivity, long j) {
    }

    public static final /* synthetic */ void access$showConfirmDialog(HabitListActivity habitListActivity, String str, long j) {
    }

    public static /* synthetic */ void b(HabitListActivity habitListActivity, Result result) {
    }

    private final HabitClockViewModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-6 */
    private static final void m361initObserve$lambda-6(HabitListActivity habitListActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-7 */
    private static final void m362initObserve$lambda-7(HabitListActivity habitListActivity, Result result) {
    }

    private final void setView(List<HabitClockBean> list, List<HabitClockBean> list2) {
    }

    private final void showConfirmDialog(String str, long j) {
    }

    public void bindAction() {
    }

    @NotNull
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

    public void resumeRemoteData() {
    }
}