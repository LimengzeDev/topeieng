package com.tpln.tpetplistening;

import android.annotation.SuppressLint;
import android.app.Activity;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.tpetplistening.databinding.ActivitySelectwordGameBinding;
import com.tpln.tpetplistening.viewModel.CommonListenData;
import com.tpln.tpetplistening.viewModel.ETPListenReadViewModel;
import com.tpln.tpetplistening.viewModel.Recommend;
import com.tpln.tpetplistening.viewModel.SettlementModel;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u001d*\u0001\n\u0018\u0000 M2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001MB\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000eH\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u001cH\u0002J\u0010\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u0005H\u0002J\b\u0010#\u001a\u00020\u001cH\u0002J\b\u0010$\u001a\u00020\u001cH\u0002J\u0010\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020\u001cH\u0002J\b\u0010)\u001a\u00020\u0005H\u0016J\u0010\u0010*\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020'H\u0002J\u0012\u0010+\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00010'H\u0002J\u0012\u0010,\u001a\u00020\u001c2\b\u0010-\u001a\u0004\u0018\u00010\u000eH\u0002J\u0010\u0010.\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\bH\u0002J\b\u00100\u001a\u000201H\u0002J\b\u00102\u001a\u00020\u001cH\u0016J\b\u00103\u001a\u00020\u001cH\u0016J\b\u00104\u001a\u00020\u001cH\u0016J\b\u00105\u001a\u00020\bH\u0002J\b\u00106\u001a\u00020\bH\u0002J\b\u00107\u001a\u00020\u001cH\u0016J\b\u00108\u001a\u00020\u001cH\u0014J\b\u00109\u001a\u00020\u001cH\u0014J\b\u0010:\u001a\u00020\u001cH\u0014J\b\u0010;\u001a\u00020\u001cH\u0002J\u0010\u0010<\u001a\u00020\u001c2\u0006\u0010=\u001a\u00020\bH\u0002J\b\u0010>\u001a\u00020\u001cH\u0002J\b\u0010?\u001a\u00020\u001cH\u0002J\u0010\u0010@\u001a\u00020\u001c2\u0006\u0010A\u001a\u00020\bH\u0002J\u0010\u0010B\u001a\u00020\u001c2\u0006\u0010A\u001a\u00020\bH\u0002J\u0010\u0010C\u001a\u00020\u001c2\u0006\u0010A\u001a\u00020\bH\u0002J\u0010\u0010D\u001a\u00020\u001c2\u0006\u0010E\u001a\u00020\u0005H\u0003J\b\u0010F\u001a\u00020\u001cH\u0002J\b\u0010G\u001a\u00020\u001cH\u0002J\b\u0010H\u001a\u00020\u001cH\u0002J\u0010\u0010I\u001a\u00020\u001c2\u0006\u0010J\u001a\u00020\u000eH\u0003J\u0010\u0010K\u001a\u00020\u001c2\u0006\u0010L\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\nX\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX.¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/tpln/tpetplistening/SelectWordActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/tpetplistening/databinding/ActivitySelectwordGameBinding;", "()V", "isSettlement", "", "mCurrentSentenceWords", "mExitDialogIsShow", "", "mGameEventListener", "com/tpln/tpetplistening/SelectWordActivity$mGameEventListener$1", "Lcom/tpln/tpetplistening/SelectWordActivity$mGameEventListener$1;", "mImagePath", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "mIsAllRight", "mJsonUrl", "mMp3Path", "mSentenceCount", "mSentenceIndex", "mSentenceStr", "mSettingDialogIsShow", "mViewModel", "Lcom/tpln/tpetplistening/viewModel/ETPListenReadViewModel;", "scheduler", "Ljava/util/concurrent/ScheduledExecutorService;", "assembleGameData", "", "questionStr", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "dealGameResources", "dialogClickBack", "type", "downLoadErr", "fullScreen", "getBookBranchType", "recommend", "Lcom/tpln/tpetplistening/viewModel/Recommend;", "getData", "getLayoutId", "getQuickestData", "getRecommendData", "getServiceJson", "jsonUrl", "getSettlement", "readPass", "getUserSelectWordValidTime", "", "initData", "initObserve", "initView", "isActivityFinish", "isAllSentenceFinished", "onBackPressed", "onDestroy", "onPause", "onResume", "resetBottomBarHeight", "setNavigationBarMode", "isBlack", "showBottomPassAnim", "showBottomUnPassAnim", "showFirstResultAnim", "pass", "showSecondResultAnim", "showThirdResultAnim", "showTopNotice", "currentIndex", "showTopPassAnim", "showWrongNotice", "skipSentence", "updateProgress", "progress", "updateSubmitBtStatus", "enable", "Companion", "etplistening_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: SelectWordActivity.kt */
public final class SelectWordActivity extends UiStateActivity<ActivitySelectwordGameBinding> {
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    private int isSettlement;
    private int mCurrentSentenceWords;
    private boolean mExitDialogIsShow;
    @NotNull
    private final SelectWordActivity$mGameEventListener$1 mGameEventListener;
    @NotNull
    private ArrayList<String> mImagePath;
    private boolean mIsAllRight;
    @Nullable
    private String mJsonUrl;
    @Nullable
    private String mMp3Path;
    private int mSentenceCount;
    private int mSentenceIndex;
    @Nullable
    private String mSentenceStr;
    private boolean mSettingDialogIsShow;
    @NotNull
    private final ETPListenReadViewModel mViewModel;
    private ScheduledExecutorService scheduler;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JZ\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0010j\b\u0012\u0004\u0012\u00020\b`\u0011¨\u0006\u0012"}, d2 = {"Lcom/tpln/tpetplistening/SelectWordActivity$Companion;", "", "()V", "startActivity", "", "context", "Landroid/app/Activity;", "jsonUrl", "", "sentenceStr", "sentenceIndex", "", "totalSentence", "mp3Path", "progress", "imagePath", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "etplistening_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: SelectWordActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final void startActivity(@NotNull Activity activity, @Nullable String str, @Nullable String str2, int i, int i2, @NotNull String str3, @NotNull String str4, @NotNull ArrayList<String> arrayList) {
        }
    }

    public static /* synthetic */ void a(ActivitySelectwordGameBinding activitySelectwordGameBinding) {
    }

    public static final /* synthetic */ void access$assembleGameData(SelectWordActivity selectWordActivity, String str) {
    }

    public static final /* synthetic */ void access$dialogClickBack(SelectWordActivity selectWordActivity, int i) {
    }

    public static final /* synthetic */ void access$downLoadErr(SelectWordActivity selectWordActivity) {
    }

    public static final /* synthetic */ void access$getBookBranchType(SelectWordActivity selectWordActivity, Recommend recommend) {
    }

    public static final /* synthetic */ void access$getRecommendData(SelectWordActivity selectWordActivity, Recommend recommend) {
    }

    public static final /* synthetic */ void access$getSettlement(SelectWordActivity selectWordActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMCurrentSentenceWords$p(SelectWordActivity selectWordActivity, int i) {
    }

    public static final /* synthetic */ void access$setMExitDialogIsShow$p(SelectWordActivity selectWordActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMIsAllRight$p(SelectWordActivity selectWordActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMSettingDialogIsShow$p(SelectWordActivity selectWordActivity, boolean z) {
    }

    public static final /* synthetic */ void access$showFirstResultAnim(SelectWordActivity selectWordActivity, boolean z) {
    }

    public static final /* synthetic */ void access$showSecondResultAnim(SelectWordActivity selectWordActivity, boolean z) {
    }

    public static final /* synthetic */ void access$showThirdResultAnim(SelectWordActivity selectWordActivity, boolean z) {
    }

    public static final /* synthetic */ void access$showTopNotice(SelectWordActivity selectWordActivity, int i) {
    }

    public static final /* synthetic */ void access$showWrongNotice(SelectWordActivity selectWordActivity) {
    }

    public static final /* synthetic */ void access$skipSentence(SelectWordActivity selectWordActivity) {
    }

    public static final /* synthetic */ void access$updateSubmitBtStatus(SelectWordActivity selectWordActivity, boolean z) {
    }

    private final void assembleGameData(String str) {
    }

    public static /* synthetic */ void b(ActivitySelectwordGameBinding activitySelectwordGameBinding) {
    }

    public static /* synthetic */ void c(SelectWordActivity selectWordActivity, CommonListenData commonListenData) {
    }

    public static /* synthetic */ void d(SelectWordActivity selectWordActivity, ActivitySelectwordGameBinding activitySelectwordGameBinding) {
    }

    private final void dealGameResources() {
    }

    private final void dialogClickBack(int i) {
    }

    private final void downLoadErr() {
    }

    public static /* synthetic */ void e(SelectWordActivity selectWordActivity) {
    }

    public static /* synthetic */ void f(SelectWordActivity selectWordActivity, SettlementModel settlementModel) {
    }

    private final void fullScreen() {
    }

    public static /* synthetic */ void g(ActivitySelectwordGameBinding activitySelectwordGameBinding) {
    }

    private final void getBookBranchType(Recommend recommend) {
    }

    private final void getData() {
    }

    private final void getQuickestData(Recommend recommend) {
    }

    private final void getRecommendData(Recommend recommend) {
    }

    private final void getServiceJson(String str) {
    }

    private final void getSettlement(boolean z) {
    }

    private final long getUserSelectWordValidTime() {
        return 0;
    }

    public static /* synthetic */ void h(SelectWordActivity selectWordActivity, ActivitySelectwordGameBinding activitySelectwordGameBinding) {
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m599initObserve$lambda-2(SelectWordActivity selectWordActivity, SettlementModel settlementModel) {
    }

    /* renamed from: initObserve$lambda-4 */
    private static final void m600initObserve$lambda-4(SelectWordActivity selectWordActivity, CommonListenData commonListenData) {
    }

    private final boolean isActivityFinish() {
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:3:0x0002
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
    private final boolean isAllSentenceFinished() {
        /*
        r8 = this;
        r0 = 0;
        return r0;	 Catch:{ Exception -> 0x0038 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.tpetplistening.SelectWordActivity.isAllSentenceFinished():boolean");
    }

    private final void resetBottomBarHeight() {
    }

    /* renamed from: resetBottomBarHeight$lambda-1 */
    private static final void m601resetBottomBarHeight$lambda-1(SelectWordActivity selectWordActivity) {
    }

    private final void setNavigationBarMode(boolean z) {
    }

    private final void showBottomPassAnim() {
    }

    /* renamed from: showBottomPassAnim$lambda-18$lambda-17 */
    private static final void m602showBottomPassAnim$lambda-18$lambda-17(SelectWordActivity selectWordActivity, ActivitySelectwordGameBinding activitySelectwordGameBinding) {
    }

    /* renamed from: showBottomPassAnim$lambda-18$lambda-17$lambda-16 */
    private static final void m603showBottomPassAnim$lambda-18$lambda-17$lambda-16(ActivitySelectwordGameBinding activitySelectwordGameBinding) {
    }

    private final void showBottomUnPassAnim() {
    }

    /* renamed from: showBottomUnPassAnim$lambda-21$lambda-20 */
    private static final void m604showBottomUnPassAnim$lambda-21$lambda-20(SelectWordActivity selectWordActivity, ActivitySelectwordGameBinding activitySelectwordGameBinding) {
    }

    /* renamed from: showBottomUnPassAnim$lambda-21$lambda-20$lambda-19 */
    private static final void m605showBottomUnPassAnim$lambda-21$lambda-20$lambda-19(ActivitySelectwordGameBinding activitySelectwordGameBinding) {
    }

    private final void showFirstResultAnim(boolean z) {
    }

    private final void showSecondResultAnim(boolean z) {
    }

    private final void showThirdResultAnim(boolean z) {
    }

    @SuppressLint({"Recycle"})
    private final void showTopNotice(int i) {
    }

    private final void showTopPassAnim() {
    }

    /* renamed from: showTopPassAnim$lambda-15$lambda-14 */
    private static final void m606showTopPassAnim$lambda-15$lambda-14(ActivitySelectwordGameBinding activitySelectwordGameBinding) {
    }

    private final void showWrongNotice() {
    }

    private final void skipSentence() {
    }

    @SuppressLint({"SetTextI18n"})
    private final void updateProgress(String str) {
    }

    private final void updateSubmitBtStatus(boolean z) {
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

    public void onBackPressed() {
    }

    protected void onDestroy() {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }
}