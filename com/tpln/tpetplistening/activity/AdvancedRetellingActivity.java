package com.tpln.tpetplistening.activity;

import android.os.Handler;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.bookview.fragment.BookViewFragment;
import com.tpln.core.utils.timing.TimingObserver;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.tpetplistening.databinding.ActivityAdvancedRetellingLayoutBinding;
import com.tpln.tpetplistening.viewModel.CommonListenData;
import com.tpln.tpetplistening.viewModel.ETPListenReadViewModel;
import com.tpln.tpetplistening.viewModel.Recommend;
import com.tpln.tpetplistening.viewModel.SettlementModel;
import com.tpln.view.dialog.BaseLoadingDialog;
import com.tpln.xsengine.interfaces.TPXsEngineListener;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b!*\u0001\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010+\u001a\u00020,H\u0003J\b\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020,H\u0002J\u0006\u00100\u001a\u00020,J\u0010\u00101\u001a\u00020,2\u0006\u00102\u001a\u00020\u0007H\u0002J\u0010\u00103\u001a\u00020,2\u0006\u00104\u001a\u000205H\u0002J\b\u00106\u001a\u00020\u0007H\u0016J\u0010\u00107\u001a\u00020,2\u0006\u00104\u001a\u000205H\u0002J\u0012\u00108\u001a\u00020,2\b\u00104\u001a\u0004\u0018\u000105H\u0002J\b\u00109\u001a\u00020,H\u0002J\b\u0010:\u001a\u00020,H\u0002J\b\u0010;\u001a\u00020,H\u0016J\b\u0010<\u001a\u00020,H\u0016J\b\u0010=\u001a\u00020,H\u0016J\b\u0010>\u001a\u00020,H\u0002J\b\u0010?\u001a\u00020,H\u0002J\b\u0010@\u001a\u00020,H\u0016J\b\u0010A\u001a\u00020,H\u0014J\b\u0010B\u001a\u00020,H\u0014J\b\u0010C\u001a\u00020,H\u0014J(\u0010D\u001a\u00020,2\u0006\u0010E\u001a\u00020\u001a2\u0006\u0010F\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020\u00072\u0006\u0010H\u001a\u00020\u0007H\u0002J\b\u0010I\u001a\u00020,H\u0003J\b\u0010J\u001a\u00020,H\u0002J\u0010\u0010K\u001a\u00020,2\u0006\u0010L\u001a\u00020\u0005H\u0002J\b\u0010M\u001a\u00020,H\u0002J\u0010\u0010N\u001a\u00020,2\u0006\u0010O\u001a\u00020\u001aH\u0002J\u0010\u0010P\u001a\u00020,2\u0006\u0010Q\u001a\u00020\u0005H\u0002J\b\u0010R\u001a\u00020,H\u0002J\b\u0010S\u001a\u00020,H\u0002J\b\u0010T\u001a\u00020\u000eH\u0002J\b\u0010U\u001a\u00020,H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000bX\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lcom/tpln/tpetplistening/activity/AdvancedRetellingActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/tpetplistening/databinding/ActivityAdvancedRetellingLayoutBinding;", "()V", "LISTEN_COUNTDOWN_TIME_KEY", "", "bookListSize", "", "bookViewFragment", "Lcom/tpln/bookview/fragment/BookViewFragment;", "bookViewListener", "com/tpln/tpetplistening/activity/AdvancedRetellingActivity$bookViewListener$1", "Lcom/tpln/tpetplistening/activity/AdvancedRetellingActivity$bookViewListener$1;", "clickStop", "", "failNum", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "isPlayJumpSentence", "isSettlement", "isTimePause", "loadingDialog", "Lcom/tpln/view/dialog/BaseLoadingDialog;", "mPauseTime", "", "mTPXsEngineListener", "Lcom/tpln/xsengine/interfaces/TPXsEngineListener;", "mTimeLimit", "moveDownOrderPosition", "readFailNum", "readPassScore", "startRecordTime", "startTime", "startTimer", "startXSNum", "textTime", "timingObserver", "Lcom/tpln/core/utils/timing/TimingObserver;", "viewModel", "Lcom/tpln/tpetplistening/viewModel/ETPListenReadViewModel;", "wordTranslateIsShow", "addTimerObserver", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "clickPlayBtn", "clickStopBtn", "dialogClickBack", "type", "getBookBranchType", "recommend", "Lcom/tpln/tpetplistening/viewModel/Recommend;", "getLayoutId", "getQuickestData", "getRecommendData", "getSettlementTimer", "goneIvVoice", "initData", "initObserve", "initView", "initXsEngine", "jumpCurrentSentence", "onBackPressed", "onDestroy", "onPause", "onResume", "saveReadLog", "validTime", "readPass", "currentSentence", "readSentenceNumCompleted", "setProgress", "setTitleContent", "showLoadDialog", "string", "showReadFailHint", "startTiming", "timeLimit", "startXS", "content", "stopTiming", "stopXsEngineOutResult", "timingRunning", "updateFavoriteStatus", "etplistening_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "高级复述", path = "/ETPListen/advanced_retelling")
/* compiled from: AdvancedRetellingActivity.kt */
public final class AdvancedRetellingActivity extends UiStateActivity<ActivityAdvancedRetellingLayoutBinding> {
    @NotNull
    private String LISTEN_COUNTDOWN_TIME_KEY;
    private int bookListSize;
    @Nullable
    private BookViewFragment bookViewFragment;
    @NotNull
    private final AdvancedRetellingActivity$bookViewListener$1 bookViewListener;
    private boolean clickStop;
    private int failNum;
    @NotNull
    private final Handler handler;
    private boolean isPlayJumpSentence;
    private int isSettlement;
    private boolean isTimePause;
    @Nullable
    private BaseLoadingDialog loadingDialog;
    private long mPauseTime;
    @NotNull
    private final TPXsEngineListener mTPXsEngineListener;
    private long mTimeLimit;
    private int moveDownOrderPosition;
    private int readFailNum;
    private int readPassScore;
    private long startRecordTime;
    private long startTime;
    private boolean startTimer;
    private int startXSNum;
    private long textTime;
    @NotNull
    private TimingObserver timingObserver;
    @NotNull
    private final ETPListenReadViewModel viewModel;
    private boolean wordTranslateIsShow;

    public static /* synthetic */ void a(AdvancedRetellingActivity advancedRetellingActivity) {
    }

    public static final /* synthetic */ void access$clickPlayBtn(AdvancedRetellingActivity advancedRetellingActivity) {
    }

    public static final /* synthetic */ void access$dialogClickBack(AdvancedRetellingActivity advancedRetellingActivity, int i) {
    }

    public static final /* synthetic */ void access$getBookBranchType(AdvancedRetellingActivity advancedRetellingActivity, Recommend recommend) {
    }

    public static final /* synthetic */ void access$getRecommendData(AdvancedRetellingActivity advancedRetellingActivity, Recommend recommend) {
    }

    public static final /* synthetic */ void access$getSettlementTimer(AdvancedRetellingActivity advancedRetellingActivity) {
    }

    public static final /* synthetic */ void access$goneIvVoice(AdvancedRetellingActivity advancedRetellingActivity) {
    }

    public static final /* synthetic */ void access$initXsEngine(AdvancedRetellingActivity advancedRetellingActivity) {
    }

    public static final /* synthetic */ void access$jumpCurrentSentence(AdvancedRetellingActivity advancedRetellingActivity) {
    }

    public static final /* synthetic */ void access$saveReadLog(AdvancedRetellingActivity advancedRetellingActivity, long j, boolean z, int i, int i2) {
    }

    public static final /* synthetic */ void access$setBookListSize$p(AdvancedRetellingActivity advancedRetellingActivity, int i) {
    }

    public static final /* synthetic */ void access$setFailNum$p(AdvancedRetellingActivity advancedRetellingActivity, int i) {
    }

    public static final /* synthetic */ void access$setMPauseTime$p(AdvancedRetellingActivity advancedRetellingActivity, long j) {
    }

    public static final /* synthetic */ void access$setMTimeLimit$p(AdvancedRetellingActivity advancedRetellingActivity, long j) {
    }

    public static final /* synthetic */ void access$setMoveDownOrderPosition$p(AdvancedRetellingActivity advancedRetellingActivity, int i) {
    }

    public static final /* synthetic */ void access$setPlayJumpSentence$p(AdvancedRetellingActivity advancedRetellingActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setProgress(AdvancedRetellingActivity advancedRetellingActivity) {
    }

    public static final /* synthetic */ void access$setReadFailNum$p(AdvancedRetellingActivity advancedRetellingActivity, int i) {
    }

    public static final /* synthetic */ void access$setReadPassScore$p(AdvancedRetellingActivity advancedRetellingActivity, int i) {
    }

    public static final /* synthetic */ void access$setSettlement$p(AdvancedRetellingActivity advancedRetellingActivity, int i) {
    }

    public static final /* synthetic */ void access$setStartRecordTime$p(AdvancedRetellingActivity advancedRetellingActivity, long j) {
    }

    public static final /* synthetic */ void access$setStartTime$p(AdvancedRetellingActivity advancedRetellingActivity, long j) {
    }

    public static final /* synthetic */ void access$setStartXSNum$p(AdvancedRetellingActivity advancedRetellingActivity, int i) {
    }

    public static final /* synthetic */ void access$setTitleContent(AdvancedRetellingActivity advancedRetellingActivity) {
    }

    public static final /* synthetic */ void access$setWordTranslateIsShow$p(AdvancedRetellingActivity advancedRetellingActivity, boolean z) {
    }

    public static final /* synthetic */ void access$showLoadDialog(AdvancedRetellingActivity advancedRetellingActivity, String str) {
    }

    public static final /* synthetic */ void access$showReadFailHint(AdvancedRetellingActivity advancedRetellingActivity) {
    }

    public static final /* synthetic */ void access$startTiming(AdvancedRetellingActivity advancedRetellingActivity, long j) {
    }

    public static final /* synthetic */ void access$startXS(AdvancedRetellingActivity advancedRetellingActivity, String str) {
    }

    public static final /* synthetic */ void access$stopTiming(AdvancedRetellingActivity advancedRetellingActivity) {
    }

    public static final /* synthetic */ void access$updateFavoriteStatus(AdvancedRetellingActivity advancedRetellingActivity) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:2:0x0001 in {1, 3} preds:[]
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.computeDominators(Unknown Source:184)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:0)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    @android.annotation.SuppressLint({"SetTextI18n"})
    private final void addTimerObserver() {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x000c }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.tpetplistening.activity.AdvancedRetellingActivity.addTimerObserver():void");
    }

    public static /* synthetic */ void b(AdvancedRetellingActivity advancedRetellingActivity) {
    }

    public static /* synthetic */ void c(AdvancedRetellingActivity advancedRetellingActivity) {
    }

    private final void clickPlayBtn() {
    }

    /* renamed from: clickPlayBtn$lambda-12 */
    private static final void m608clickPlayBtn$lambda-12(AdvancedRetellingActivity advancedRetellingActivity) {
    }

    /* renamed from: clickStopBtn$lambda-13 */
    private static final void m609clickStopBtn$lambda-13(AdvancedRetellingActivity advancedRetellingActivity) {
    }

    public static /* synthetic */ void d(AdvancedRetellingActivity advancedRetellingActivity, SettlementModel settlementModel) {
    }

    private final void dialogClickBack(int i) {
    }

    public static /* synthetic */ void e(AdvancedRetellingActivity advancedRetellingActivity) {
    }

    public static /* synthetic */ void f(AdvancedRetellingActivity advancedRetellingActivity, CommonListenData commonListenData) {
    }

    private final void getBookBranchType(Recommend recommend) {
    }

    private final void getQuickestData(Recommend recommend) {
    }

    private final void getRecommendData(Recommend recommend) {
    }

    private final void getSettlementTimer() {
    }

    private final void goneIvVoice() {
    }

    /* renamed from: initObserve$lambda-4 */
    private static final void m610initObserve$lambda-4(AdvancedRetellingActivity advancedRetellingActivity, SettlementModel settlementModel) {
    }

    /* renamed from: initObserve$lambda-6 */
    private static final void m611initObserve$lambda-6(AdvancedRetellingActivity advancedRetellingActivity, CommonListenData commonListenData) {
    }

    private final void initXsEngine() {
    }

    private final void jumpCurrentSentence() {
    }

    private final void saveReadLog(long j, boolean z, int i, int i2) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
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
    @android.annotation.SuppressLint({"SetTextI18n"})
    private final void setProgress() {
        /*
        r9 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.tpetplistening.activity.AdvancedRetellingActivity.setProgress():void");
    }

    private final void setTitleContent() {
    }

    /* renamed from: setTitleContent$lambda-16 */
    private static final void m612setTitleContent$lambda-16(AdvancedRetellingActivity advancedRetellingActivity) {
    }

    private final void showLoadDialog(String str) {
    }

    private final void showReadFailHint() {
    }

    /* renamed from: showReadFailHint$lambda-15 */
    private static final void m613showReadFailHint$lambda-15(AdvancedRetellingActivity advancedRetellingActivity) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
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
    private final void startTiming(long r3) {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.tpetplistening.activity.AdvancedRetellingActivity.startTiming(long):void");
    }

    private final void startXS(String str) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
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
    private final void stopTiming() {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.tpetplistening.activity.AdvancedRetellingActivity.stopTiming():void");
    }

    private final void stopXsEngineOutResult() {
    }

    private final boolean timingRunning() {
        return false;
    }

    private final void updateFavoriteStatus() {
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public final void clickStopBtn() {
    }

    @NotNull
    public final Handler getHandler() {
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