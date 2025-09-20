package com.tpln.habitclock.activity;

import android.annotation.SuppressLint;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.crossprocess.ClockProvider;
import com.tpln.habitclock.adapter.HabitCardAdapter;
import com.tpln.habitclock.bean.CheckControlModel;
import com.tpln.habitclock.bean.HabitClockAllDataBean;
import com.tpln.habitclock.bean.HabitClockBean;
import com.tpln.habitclock.databinding.ActivityHabitClockBinding;
import com.tpln.habitclock.viewmodel.HabitClockViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "习惯闹钟", path = "/habitclock/home")
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00013B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u0006\u0010\u001f\u001a\u00020\u001eJ\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u001eH\u0002J\b\u0010#\u001a\u00020\u001eH\u0002J\b\u0010$\u001a\u00020%H\u0016J\u0016\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u0010J\b\u0010)\u001a\u00020\u001eH\u0016J\b\u0010*\u001a\u00020\u001eH\u0016J\b\u0010+\u001a\u00020\u001eH\u0016J\b\u0010,\u001a\u00020\u001eH\u0014J\u0010\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\fH\u0002J\b\u0010/\u001a\u00020\u001eH\u0002J\b\u00100\u001a\u00020\u001eH\u0016J\b\u00101\u001a\u00020\u001eH\u0002J\u0010\u00102\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\tH\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007XD¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007XD¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188FX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001a¨\u00064"}, d2 = {"Lcom/tpln/habitclock/activity/HabitClockActivity;", "Lcom/tpln/habitclock/activity/HabitClockBaseActivity;", "Lcom/tpln/habitclock/databinding/ActivityHabitClockBinding;", "()V", "adapter", "Lcom/tpln/habitclock/adapter/HabitCardAdapter;", "currentOpenPkg", "", "englishHabit", "Lcom/tpln/habitclock/bean/HabitClockBean;", "habit", "mCheckControlModel", "Lcom/tpln/habitclock/bean/CheckControlModel;", "mKeyPayNotify", "mKeySendPayNotify", "mPayInfoNeedNotify", "", "mProvider", "Lcom/tpln/crossprocess/ClockProvider;", "kotlin.jvm.PlatformType", "openChinese", "scheduler", "Lio/reactivex/disposables/Disposable;", "viewModel", "Lcom/tpln/habitclock/viewmodel/HabitClockViewModel;", "getViewModel", "()Lcom/tpln/habitclock/viewmodel/HabitClockViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "addDailyHabit", "", "addLearnHabit", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "canUseIChinese", "deposeTime", "getLayoutId", "", "go", "isEnglish", "supportToDeskTop", "initData", "initObserve", "initView", "onResume", "openIChinese", "checkControlModel", "refreshData", "resumeRemoteData", "setDailyVisible", "showClockDialog", "Companion", "habitclock_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: HabitClockActivity.kt */
public final class HabitClockActivity extends HabitClockBaseActivity<ActivityHabitClockBinding> {
    @NotNull
    public static final String BROADCAST_KEY = "com.tope365.readapp.COMING_SOON_BRODCAST";
    @NotNull
    public static final String BROADCAST_KEY_NEW_CHINESE = "com.tope365.readapp.COMING_SOON_BRODCAST_NEWCHINESE";
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    @NotNull
    public static final String KILL_APP_BRODCAST_KEY = "com.tope365.readapp.KILL_APP_BRODCAST";
    @NotNull
    public static final String KILL_APP_BRODCAST_KEY_NEWCHINESE = "com.tope365.readapp.KILL_APP_BRODCAST_NEWCHINESE";
    @NotNull
    public static final String TAG = "HabitClockActivity";
    @NotNull
    private final HabitCardAdapter adapter;
    @NotNull
    private String currentOpenPkg;
    @Nullable
    private HabitClockBean englishHabit;
    @Nullable
    private HabitClockBean habit;
    @Nullable
    private CheckControlModel mCheckControlModel;
    @NotNull
    private final String mKeyPayNotify;
    @NotNull
    private final String mKeySendPayNotify;
    private boolean mPayInfoNeedNotify;
    private ClockProvider mProvider;
    private boolean openChinese;
    @Nullable
    private Disposable scheduler;
    @NotNull
    private final Lazy viewModel$delegate;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/tpln/habitclock/activity/HabitClockActivity$Companion;", "", "()V", "BROADCAST_KEY", "", "BROADCAST_KEY_NEW_CHINESE", "KILL_APP_BRODCAST_KEY", "KILL_APP_BRODCAST_KEY_NEWCHINESE", "TAG", "habitclock_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: HabitClockActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public static /* synthetic */ void a(HabitClockActivity habitClockActivity, HabitClockAllDataBean habitClockAllDataBean) {
    }

    public static final /* synthetic */ void access$addDailyHabit(HabitClockActivity habitClockActivity) {
    }

    public static final /* synthetic */ void access$openIChinese(HabitClockActivity habitClockActivity, CheckControlModel checkControlModel) {
    }

    public static final /* synthetic */ void access$refreshData(HabitClockActivity habitClockActivity) {
    }

    public static final /* synthetic */ void access$setOpenChinese$p(HabitClockActivity habitClockActivity, boolean z) {
    }

    public static final /* synthetic */ void access$showClockDialog(HabitClockActivity habitClockActivity, HabitClockBean habitClockBean) {
    }

    private final void addDailyHabit() {
    }

    public static /* synthetic */ void b(HabitClockActivity habitClockActivity, Result result) {
    }

    public static /* synthetic */ void c(HabitClockActivity habitClockActivity, Result result) {
    }

    private final void canUseIChinese() {
    }

    public static /* synthetic */ void d(CheckControlModel checkControlModel, HabitClockActivity habitClockActivity, Long l) {
    }

    private final void deposeTime() {
    }

    public static /* synthetic */ void e(HabitClockActivity habitClockActivity, Boolean bool) {
    }

    public static /* synthetic */ void f(HabitClockActivity habitClockActivity, Integer num) {
    }

    /* renamed from: initObserve$lambda-10 */
    private static final void m355initObserve$lambda-10(HabitClockActivity habitClockActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-14 */
    private static final void m356initObserve$lambda-14(HabitClockActivity habitClockActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-15 */
    private static final void m357initObserve$lambda-15(HabitClockActivity habitClockActivity, Integer num) {
    }

    /* renamed from: initObserve$lambda-17 */
    private static final void m358initObserve$lambda-17(HabitClockActivity habitClockActivity, Boolean bool) {
    }

    /* renamed from: initObserve$lambda-8 */
    private static final void m359initObserve$lambda-8(HabitClockActivity habitClockActivity, HabitClockAllDataBean habitClockAllDataBean) {
    }

    private final void openIChinese(CheckControlModel checkControlModel) {
    }

    /* renamed from: openIChinese$lambda-20$lambda-19 */
    private static final void m360openIChinese$lambda-20$lambda-19(CheckControlModel checkControlModel, HabitClockActivity habitClockActivity, Long l) {
    }

    private final void refreshData() {
    }

    private final void setDailyVisible() {
    }

    @SuppressLint({"StringFormatInvalid"})
    private final void showClockDialog(HabitClockBean habitClockBean) {
    }

    public final void addLearnHabit() {
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @NotNull
    public final HabitClockViewModel getViewModel() {
        return null;
    }

    public final void go(boolean z, boolean z2) {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    protected void onResume() {
    }

    public void resumeRemoteData() {
    }
}