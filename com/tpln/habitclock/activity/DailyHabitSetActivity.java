package com.tpln.habitclock.activity;

import androidx.lifecycle.MutableLiveData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.android.deskclock.provider.Ringtone;
import com.tpln.crossprocess.ClockProvider;
import com.tpln.habitclock.bean.HabitClockBean;
import com.tpln.habitclock.bean.HabitFrequencyModel;
import com.tpln.habitclock.bean.HabitSetVOS;
import com.tpln.habitclock.bean.Later;
import com.tpln.habitclock.bean.Target;
import com.tpln.habitclock.databinding.ActivityDailyHabitSetBinding;
import com.tpln.habitclock.viewmodel.HabitClockViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "日常习惯设置", path = "/habitclock/alarm_daily")
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u0000 S2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001SB\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010<\u001a\u00020=J\b\u0010>\u001a\u00020=H\u0016J\n\u0010?\u001a\u0004\u0018\u00010@H\u0016J\u0010\u0010A\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020\u0006H\u0002J\b\u0010C\u001a\u00020DH\u0016J\b\u0010E\u001a\u00020=H\u0016J\b\u0010F\u001a\u00020=H\u0016J\b\u0010G\u001a\u00020=H\u0016J\b\u0010H\u001a\u00020=H\u0014J\b\u0010I\u001a\u00020=H\u0002J\b\u0010J\u001a\u00020=H\u0002J\u0006\u0010K\u001a\u00020=J\u0006\u0010L\u001a\u00020=J\u0006\u0010M\u001a\u00020=J\u0006\u0010N\u001a\u00020=J\u0006\u0010O\u001a\u00020=J\b\u0010P\u001a\u00020=H\u0002J\u0006\u0010Q\u001a\u00020=J\u0006\u0010R\u001a\u00020=R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\nj\b\u0012\u0004\u0012\u00020\u001a`\fX\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\nj\b\u0012\u0004\u0012\u00020\u000e`\fX\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u00020\u001dX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 R\u001f\u0010!\u001a\u0010\u0012\f\u0012\n #*\u0004\u0018\u00010\"0\"0\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\bR\u0016\u0010%\u001a\n #*\u0004\u0018\u00010&0&X\u000e¢\u0006\u0002\n\u0000R\u001f\u0010'\u001a\u0010\u0012\f\u0012\n #*\u0004\u0018\u00010\u000e0\u000e0\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\bR\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\bR\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\bR\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\bR\u001e\u00101\u001a\u0012\u0012\u0004\u0012\u00020/0\nj\b\u0012\u0004\u0012\u00020/`\fX\u0004¢\u0006\u0002\n\u0000R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\bR\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\bR\u001b\u00106\u001a\u0002078FX\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b8\u00109¨\u0006T"}, d2 = {"Lcom/tpln/habitclock/activity/DailyHabitSetActivity;", "Lcom/tpln/habitclock/activity/HabitClockBaseActivity;", "Lcom/tpln/habitclock/databinding/ActivityDailyHabitSetBinding;", "()V", "frequency", "Landroidx/lifecycle/MutableLiveData;", "", "getFrequency", "()Landroidx/lifecycle/MutableLiveData;", "frequencyModels", "Ljava/util/ArrayList;", "Lcom/tpln/habitclock/bean/HabitFrequencyModel;", "Lkotlin/collections/ArrayList;", "habit", "Lcom/tpln/habitclock/bean/HabitClockBean;", "getHabit", "()Lcom/tpln/habitclock/bean/HabitClockBean;", "setHabit", "(Lcom/tpln/habitclock/bean/HabitClockBean;)V", "habitId", "", "getHabitId", "()J", "setHabitId", "(J)V", "habitNames", "Lcom/tpln/habitclock/bean/HabitSetVOS;", "habits", "isFirst", "", "()Z", "setFirst", "(Z)V", "later", "Lcom/tpln/habitclock/bean/Later;", "kotlin.jvm.PlatformType", "getLater", "mProvider", "Lcom/tpln/crossprocess/ClockProvider;", "name", "getName", "relative", "getRelative", "ringtone", "Lcom/android/deskclock/provider/Ringtone;", "getRingtone", "target", "Lcom/tpln/habitclock/bean/Target;", "getTarget", "targets", "time", "getTime", "tips", "getTips", "viewModel", "Lcom/tpln/habitclock/viewmodel/HabitClockViewModel;", "getViewModel", "()Lcom/tpln/habitclock/viewmodel/HabitClockViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "addAlarm", "", "bindAction", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "compileExChar", "str", "getLayoutId", "", "initData", "initObserve", "initView", "onResume", "restoreComplete", "showConfirmDialog", "showFrequencyDialog", "showHabitNameDialog", "showLaterDialog", "showRelativeHabit", "showRingtoneDialog", "showSuccessDialog", "showTargetDialog", "showTimePicker", "Companion", "habitclock_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: DailyHabitSetActivity.kt */
public final class DailyHabitSetActivity extends HabitClockBaseActivity<ActivityDailyHabitSetBinding> {
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    @NotNull
    public static final String HABIT_ID = "habit_id";
    @NotNull
    private final MutableLiveData<String> frequency;
    @NotNull
    private final ArrayList<HabitFrequencyModel> frequencyModels;
    @Nullable
    private HabitClockBean habit;
    private long habitId;
    @NotNull
    private final ArrayList<HabitSetVOS> habitNames;
    @NotNull
    private final ArrayList<HabitClockBean> habits;
    private boolean isFirst;
    @NotNull
    private final MutableLiveData<Later> later;
    private ClockProvider mProvider;
    @NotNull
    private final MutableLiveData<HabitClockBean> name;
    @NotNull
    private final MutableLiveData<HabitClockBean> relative;
    @NotNull
    private final MutableLiveData<Ringtone> ringtone;
    @NotNull
    private final MutableLiveData<Target> target;
    @NotNull
    private final ArrayList<Target> targets;
    @NotNull
    private final MutableLiveData<String> time;
    @NotNull
    private final MutableLiveData<String> tips;
    @NotNull
    private final Lazy viewModel$delegate;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/tpln/habitclock/activity/DailyHabitSetActivity$Companion;", "", "()V", "HABIT_ID", "", "habitclock_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: DailyHabitSetActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public static /* synthetic */ void a(DailyHabitSetActivity dailyHabitSetActivity, Result result) {
    }

    public static final /* synthetic */ void access$showConfirmDialog(DailyHabitSetActivity dailyHabitSetActivity) {
    }

    public static /* synthetic */ void b(DailyHabitSetActivity dailyHabitSetActivity, Result result) {
    }

    public static /* synthetic */ void c(DailyHabitSetActivity dailyHabitSetActivity, Result result) {
    }

    private final boolean compileExChar(String str) {
        return false;
    }

    public static /* synthetic */ void d(DailyHabitSetActivity dailyHabitSetActivity, Result result) {
    }

    public static /* synthetic */ void e(DailyHabitSetActivity dailyHabitSetActivity, Result result) {
    }

    public static /* synthetic */ void f(DailyHabitSetActivity dailyHabitSetActivity, Result result) {
    }

    public static /* synthetic */ void g(DailyHabitSetActivity dailyHabitSetActivity, Result result) {
    }

    public static /* synthetic */ void h(DailyHabitSetActivity dailyHabitSetActivity, Result result) {
    }

    public static /* synthetic */ void i(DailyHabitSetActivity dailyHabitSetActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m346initObserve$lambda-1(DailyHabitSetActivity dailyHabitSetActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-10 */
    private static final void m347initObserve$lambda-10(DailyHabitSetActivity dailyHabitSetActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-12 */
    private static final void m348initObserve$lambda-12(DailyHabitSetActivity dailyHabitSetActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-13 */
    private static final void m349initObserve$lambda-13(DailyHabitSetActivity dailyHabitSetActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-15 */
    private static final void m350initObserve$lambda-15(DailyHabitSetActivity dailyHabitSetActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-20 */
    private static final void m351initObserve$lambda-20(DailyHabitSetActivity dailyHabitSetActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-21 */
    private static final void m352initObserve$lambda-21(DailyHabitSetActivity dailyHabitSetActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-6 */
    private static final void m353initObserve$lambda-6(DailyHabitSetActivity dailyHabitSetActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-8 */
    private static final void m354initObserve$lambda-8(DailyHabitSetActivity dailyHabitSetActivity, Result result) {
    }

    private final void restoreComplete() {
    }

    private final void showConfirmDialog() {
    }

    private final void showSuccessDialog() {
    }

    public final void addAlarm() {
    }

    public void bindAction() {
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    @NotNull
    public final MutableLiveData<String> getFrequency() {
        return null;
    }

    @Nullable
    public final HabitClockBean getHabit() {
        return null;
    }

    public final long getHabitId() {
        return 0;
    }

    @NotNull
    public final MutableLiveData<Later> getLater() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @NotNull
    public final MutableLiveData<HabitClockBean> getName() {
        return null;
    }

    @NotNull
    public final MutableLiveData<HabitClockBean> getRelative() {
        return null;
    }

    @NotNull
    public final MutableLiveData<Ringtone> getRingtone() {
        return null;
    }

    @NotNull
    public final MutableLiveData<Target> getTarget() {
        return null;
    }

    @NotNull
    public final MutableLiveData<String> getTime() {
        return null;
    }

    @NotNull
    public final MutableLiveData<String> getTips() {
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

    public final boolean isFirst() {
        return false;
    }

    protected void onResume() {
    }

    public final void setFirst(boolean z) {
    }

    public final void setHabit(@Nullable HabitClockBean habitClockBean) {
    }

    public final void setHabitId(long j) {
    }

    public final void showFrequencyDialog() {
    }

    public final void showHabitNameDialog() {
    }

    public final void showLaterDialog() {
    }

    public final void showRelativeHabit() {
    }

    public final void showRingtoneDialog() {
    }

    public final void showTargetDialog() {
    }

    public final void showTimePicker() {
    }
}