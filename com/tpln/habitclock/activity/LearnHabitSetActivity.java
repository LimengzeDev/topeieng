package com.tpln.habitclock.activity;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.android.deskclock.provider.Ringtone;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.crossprocess.ClockProvider;
import com.tpln.habitclock.adapter.LearnHabitAdapter;
import com.tpln.habitclock.bean.DefaultHabitModel;
import com.tpln.habitclock.bean.HabitClockAllDataBean;
import com.tpln.habitclock.bean.HabitClockBean;
import com.tpln.habitclock.bean.Later;
import com.tpln.habitclock.bean.ListDefaultHabitTimeModel;
import com.tpln.habitclock.databinding.ActivityLearnHabitSetBinding;
import com.tpln.habitclock.viewmodel.HabitClockViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "学习习惯设置", path = "/habitclock/alarm_learning")
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 92\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00019B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020\u0007H\u0016J\b\u0010+\u001a\u00020'H\u0016J\b\u0010,\u001a\u00020'H\u0016J\b\u0010-\u001a\u00020'H\u0016J\b\u0010.\u001a\u00020'H\u0014J\b\u0010/\u001a\u00020'H\u0002J\u0006\u00100\u001a\u00020'J\u0006\u00101\u001a\u00020'J\b\u00102\u001a\u00020'H\u0002J\u0016\u00103\u001a\u00020'2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207J\u0006\u00108\u001a\u00020'R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0015\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u00160\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000eR\u0016\u0010\u0019\u001a\n \u0017*\u0004\u0018\u00010\u001a0\u001aX\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000eR\u001b\u0010 \u001a\u00020!8FX\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\"\u0010#¨\u0006:"}, d2 = {"Lcom/tpln/habitclock/activity/LearnHabitSetActivity;", "Lcom/tpln/habitclock/activity/HabitClockBaseActivity;", "Lcom/tpln/habitclock/databinding/ActivityLearnHabitSetBinding;", "()V", "adapter", "Lcom/tpln/habitclock/adapter/LearnHabitAdapter;", "customPosition", "", "defaultHabitModel", "Lcom/tpln/habitclock/bean/DefaultHabitModel;", "endTime", "Landroidx/lifecycle/MutableLiveData;", "", "getEndTime", "()Landroidx/lifecycle/MutableLiveData;", "habit", "Lcom/tpln/habitclock/bean/HabitClockBean;", "getHabit", "()Lcom/tpln/habitclock/bean/HabitClockBean;", "setHabit", "(Lcom/tpln/habitclock/bean/HabitClockBean;)V", "later", "Lcom/tpln/habitclock/bean/Later;", "kotlin.jvm.PlatformType", "getLater", "mProvider", "Lcom/tpln/crossprocess/ClockProvider;", "ringtone", "Lcom/android/deskclock/provider/Ringtone;", "getRingtone", "startTime", "getStartTime", "viewModel", "Lcom/tpln/habitclock/viewmodel/HabitClockViewModel;", "getViewModel", "()Lcom/tpln/habitclock/viewmodel/HabitClockViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindAction", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initData", "initObserve", "initView", "onResume", "restoreComplete", "showLaterDialog", "showRingtoneDialog", "showSuccessDialog", "showTimePicker", "title", "", "isStart", "", "uploadAlarm", "Companion", "habitclock_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: LearnHabitSetActivity.kt */
public final class LearnHabitSetActivity extends HabitClockBaseActivity<ActivityLearnHabitSetBinding> {
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    @NotNull
    public static final String EXTRA_HABIT = "habit";
    @NotNull
    private LearnHabitAdapter adapter;
    private int customPosition;
    @Nullable
    private DefaultHabitModel defaultHabitModel;
    @NotNull
    private final MutableLiveData<String> endTime;
    @Nullable
    private HabitClockBean habit;
    @NotNull
    private final MutableLiveData<Later> later;
    private ClockProvider mProvider;
    @NotNull
    private final MutableLiveData<Ringtone> ringtone;
    @NotNull
    private final MutableLiveData<String> startTime;
    @NotNull
    private final Lazy viewModel$delegate;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/tpln/habitclock/activity/LearnHabitSetActivity$Companion;", "", "()V", "EXTRA_HABIT", "", "habitclock_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: LearnHabitSetActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public static /* synthetic */ void a(LearnHabitSetActivity learnHabitSetActivity, Result result) {
    }

    public static final /* synthetic */ void access$setCustomPosition$p(LearnHabitSetActivity learnHabitSetActivity, int i) {
    }

    public static final /* synthetic */ void access$setDefaultHabitModel$p(LearnHabitSetActivity learnHabitSetActivity, DefaultHabitModel defaultHabitModel) {
    }

    public static /* synthetic */ void b(LearnHabitSetActivity learnHabitSetActivity, View view) {
    }

    public static /* synthetic */ void c(LearnHabitSetActivity learnHabitSetActivity, ListDefaultHabitTimeModel listDefaultHabitTimeModel) {
    }

    public static /* synthetic */ void d(LearnHabitSetActivity learnHabitSetActivity, Result result) {
    }

    public static /* synthetic */ void e(LearnHabitSetActivity learnHabitSetActivity, HabitClockAllDataBean habitClockAllDataBean) {
    }

    public static /* synthetic */ void f(LearnHabitSetActivity learnHabitSetActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-11 */
    private static final void m363initObserve$lambda-11(LearnHabitSetActivity learnHabitSetActivity, HabitClockAllDataBean habitClockAllDataBean) {
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m364initObserve$lambda-3(LearnHabitSetActivity learnHabitSetActivity, ListDefaultHabitTimeModel listDefaultHabitTimeModel) {
    }

    /* renamed from: initObserve$lambda-7 */
    private static final void m365initObserve$lambda-7(LearnHabitSetActivity learnHabitSetActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-8 */
    private static final void m366initObserve$lambda-8(LearnHabitSetActivity learnHabitSetActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-9 */
    private static final void m367initObserve$lambda-9(LearnHabitSetActivity learnHabitSetActivity, Result result) {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-16$lambda-15$lambda-13 */
    private static final void m368initView$lambda-16$lambda-15$lambda-13(LearnHabitSetActivity learnHabitSetActivity, View view) {
    }

    private final void restoreComplete() {
    }

    private final void showSuccessDialog() {
    }

    public void bindAction() {
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    @NotNull
    public final MutableLiveData<String> getEndTime() {
        return null;
    }

    @Nullable
    public final HabitClockBean getHabit() {
        return null;
    }

    @NotNull
    public final MutableLiveData<Later> getLater() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @NotNull
    public final MutableLiveData<Ringtone> getRingtone() {
        return null;
    }

    @NotNull
    public final MutableLiveData<String> getStartTime() {
        return null;
    }

    @NotNull
    public final HabitClockViewModel getViewModel() {
        return null;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    protected void onResume() {
    }

    public final void setHabit(@Nullable HabitClockBean habitClockBean) {
    }

    public final void showLaterDialog() {
    }

    public final void showRingtoneDialog() {
    }

    public final void showTimePicker(@NotNull CharSequence charSequence, boolean z) {
    }

    public final void uploadAlarm() {
    }
}