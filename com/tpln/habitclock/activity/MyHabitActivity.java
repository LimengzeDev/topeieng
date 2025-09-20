package com.tpln.habitclock.activity;

import androidx.lifecycle.MutableLiveData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.CalendarView.OnCalendarSelectListener;
import com.tpln.habitclock.adapter.MyHabitAdapter;
import com.tpln.habitclock.bean.HabitClockBean;
import com.tpln.habitclock.databinding.ActivityMyHabitBinding;
import com.tpln.habitclock.viewmodel.HabitClockViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\"H\u0016J0\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\"H\u0002J\b\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020*H\u0016J\b\u0010,\u001a\u00020*H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001f\u0010\f\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u000e0\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X.¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001c¨\u0006-"}, d2 = {"Lcom/tpln/habitclock/activity/MyHabitActivity;", "Lcom/tpln/habitclock/activity/HabitClockBaseActivity;", "Lcom/tpln/habitclock/databinding/ActivityMyHabitBinding;", "()V", "adapter", "Lcom/tpln/habitclock/adapter/MyHabitAdapter;", "format", "", "getFormat", "()Ljava/lang/String;", "setFormat", "(Ljava/lang/String;)V", "isEmpty", "Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", "()Landroidx/lifecycle/MutableLiveData;", "isExpand", "mData", "Ljava/util/ArrayList;", "Lcom/tpln/habitclock/bean/HabitClockBean;", "mOnCalendarSelectListener", "Lcom/haibin/calendarview/CalendarView$OnCalendarSelectListener;", "schemeCalendar", "Lcom/haibin/calendarview/Calendar;", "viewModel", "Lcom/tpln/habitclock/viewmodel/HabitClockViewModel;", "getViewModel", "()Lcom/tpln/habitclock/viewmodel/HabitClockViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "getSchemeCalendar", "year", "month", "day", "color", "textColor", "initData", "", "initObserve", "initView", "habitclock_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "我的习惯", path = "/habitclock/my_habit")
/* compiled from: MyHabitActivity.kt */
public final class MyHabitActivity extends HabitClockBaseActivity<ActivityMyHabitBinding> {
    @NotNull
    private final MyHabitAdapter adapter;
    @NotNull
    private String format;
    @NotNull
    private final MutableLiveData<Boolean> isEmpty;
    private boolean isExpand;
    @NotNull
    private final ArrayList<HabitClockBean> mData;
    @NotNull
    private final OnCalendarSelectListener mOnCalendarSelectListener;
    private Calendar schemeCalendar;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(MyHabitActivity myHabitActivity, Result result) {
    }

    public static final /* synthetic */ void access$setExpand$p(MyHabitActivity myHabitActivity, boolean z) {
    }

    public static /* synthetic */ void b(MyHabitActivity myHabitActivity, Result result) {
    }

    private final Calendar getSchemeCalendar(int i, int i2, int i3, int i4, int i5) {
        return null;
    }

    private final HabitClockViewModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-10 */
    private static final void m369initObserve$lambda-10(MyHabitActivity myHabitActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-5 */
    private static final void m370initObserve$lambda-5(MyHabitActivity myHabitActivity, Result result) {
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    @NotNull
    public final String getFormat() {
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

    @NotNull
    public final MutableLiveData<Boolean> isEmpty() {
        return null;
    }

    public final void setFormat(@NotNull String str) {
    }
}