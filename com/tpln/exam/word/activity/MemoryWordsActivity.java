package com.tpln.exam.word.activity;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.animation.Animation;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.core.utils.timing.TimingObserver;
import com.tpln.exam.databinding.ActivityMemoryWordsBinding;
import com.tpln.exam.listening.callback.ScreenObserver;
import com.tpln.exam.listening.callback.ScreenStateListener;
import com.tpln.exam.word.bean.StudyWord;
import com.tpln.exam.word.bean.WordsEntity;
import com.tpln.exam.word.callback.OnItemClickCallback;
import com.tpln.exam.word.dialog.MilestoneTestDialog;
import com.tpln.exam.word.dialog.WordsCommonDialog;
import com.tpln.exam.word.viewmodel.StudyWordsViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010@\u001a\u00020AH\u0002J\b\u0010B\u001a\u00020AH\u0002J\b\u0010C\u001a\u00020AH\u0002J\b\u0010D\u001a\u00020AH\u0002J\n\u0010E\u001a\u0004\u0018\u00010FH\u0016J\b\u0010G\u001a\u00020AH\u0002J\b\u0010H\u001a\u00020AH\u0002J\b\u0010I\u001a\u00020\tH\u0016J\b\u0010J\u001a\u00020KH\u0016J\u0010\u0010L\u001a\u0002012\u0006\u0010M\u001a\u00020NH\u0002J\b\u0010O\u001a\u00020AH\u0016J\b\u0010P\u001a\u00020AH\u0016J\b\u0010Q\u001a\u00020AH\u0016J\b\u0010R\u001a\u00020AH\u0016J\b\u0010S\u001a\u00020\u000eH\u0016J\b\u0010T\u001a\u00020\u000eH\u0016J\b\u0010U\u001a\u00020\u0013H\u0016J\b\u0010V\u001a\u00020AH\u0016J\u0010\u0010W\u001a\u00020A2\u0006\u0010X\u001a\u00020YH\u0016J\b\u0010Z\u001a\u00020AH\u0014J&\u0010[\u001a\u00020A2\u0006\u0010\\\u001a\u00020\t2\u0006\u0010]\u001a\u00020^2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\"0`H\u0016J\b\u0010a\u001a\u00020AH\u0014J\b\u0010b\u001a\u00020AH\u0014J\b\u0010c\u001a\u00020AH\u0016J\b\u0010d\u001a\u00020AH\u0016J\b\u0010e\u001a\u00020AH\u0016J\b\u0010f\u001a\u00020AH\u0002J\u000e\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020jJ\b\u0010k\u001a\u00020AH\u0002J\u0010\u0010l\u001a\u00020A2\u0006\u0010\u0011\u001a\u00020\tH\u0002J\b\u0010m\u001a\u00020AH\u0002J\b\u0010n\u001a\u00020AH\u0002J\b\u0010o\u001a\u00020\u000eH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010(\u001a\n **\u0004\u0018\u00010)0)X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u001b\u00108\u001a\u0002098FX\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b:\u0010;R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u000e¢\u0006\u0002\n\u0000¨\u0006p"}, d2 = {"Lcom/tpln/exam/word/activity/MemoryWordsActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/exam/databinding/ActivityMemoryWordsBinding;", "Lcom/tpln/exam/word/callback/OnItemClickCallback;", "Lcom/tpln/exam/listening/callback/ScreenStateListener;", "()V", "EXAM_WORD_COUNTDOWN_TIME_KEY", "", "addUpTime", "", "backgroundMediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "canClickTime", "canSubmit", "", "currentPosition", "currentTime", "detectionCountDown", "dialogShowTime", "", "dialogUseTime", "exitDialog", "Lcom/tpln/exam/word/dialog/WordsCommonDialog;", "intentFeedbackStartTime", "intentFeedbackUseTime", "isAuto", "isHaveNewWord", "isIntentFeedback", "isOnPause", "isPlayMusic", "isPlayingMusic", "isTimePause", "list", "", "Lcom/tpln/exam/word/bean/StudyWord;", "mOnGlobalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "mPauseTime", "mScreenObserver", "Lcom/tpln/exam/listening/callback/ScreenObserver;", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "kotlin.jvm.PlatformType", "mTimeLimit", "mediaPlayerUtil", "screenStartTime", "screenUseTime", "showDialog", "sizeConfig", "", "startTime", "studyWordsData", "studyWordsTime", "timingObserver", "Lcom/tpln/core/utils/timing/TimingObserver;", "toStudy", "viewModel", "Lcom/tpln/exam/word/viewmodel/StudyWordsViewModel;", "getViewModel", "()Lcom/tpln/exam/word/viewmodel/StudyWordsViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "wordsEntity", "Lcom/tpln/exam/word/bean/WordsEntity;", "addTimerObserver", "", "backPresse", "backgroundMusic", "backplayCompleted", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "dealData", "generateDensity", "getLayoutId", "getResources", "Landroid/content/res/Resources;", "getScreenSize", "context", "Landroid/content/Context;", "initArgus", "initData", "initObserve", "initView", "isKeepScreenOn", "isShowProtection", "keepScreenOnSpaceTime", "onBackPressed", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "onItemClick", "position", "itemAdapter", "Lcom/tpln/exam/word/adapter/WordItemAdapter;", "studyWords", "", "onPause", "onResume", "onScreenOff", "onScreenOn", "onUserPresent", "openBackAssetMusic", "shakeAnimation", "Landroid/view/animation/Animation;", "counts", "", "startCheckActivity", "startCountDownTimer", "startTiming", "stopTiming", "timingRunning", "exam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "单词记忆环节", path = "/exam/MemoryWordsActivity")
/* compiled from: MemoryWordsActivity.kt */
public final class MemoryWordsActivity extends UiStateActivity<ActivityMemoryWordsBinding> implements OnItemClickCallback, ScreenStateListener {
    @NotNull
    private String EXAM_WORD_COUNTDOWN_TIME_KEY;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private int addUpTime;
    @NotNull
    private MediaPlayerUtil backgroundMediaPlayerUtil;
    private int canClickTime;
    private boolean canSubmit;
    private int currentPosition;
    @NotNull
    private String currentTime;
    private int detectionCountDown;
    private long dialogShowTime;
    private long dialogUseTime;
    @Nullable
    private WordsCommonDialog exitDialog;
    private long intentFeedbackStartTime;
    private long intentFeedbackUseTime;
    private boolean isAuto;
    private boolean isHaveNewWord;
    private boolean isIntentFeedback;
    private boolean isOnPause;
    private boolean isPlayMusic;
    private boolean isPlayingMusic;
    private boolean isTimePause;
    @NotNull
    private List<StudyWord> list;
    @NotNull
    private final OnGlobalLayoutListener mOnGlobalLayoutListener;
    private long mPauseTime;
    @Nullable
    private ScreenObserver mScreenObserver;
    private final StatisticService mStatisticService;
    private long mTimeLimit;
    @NotNull
    private MediaPlayerUtil mediaPlayerUtil;
    private long screenStartTime;
    private long screenUseTime;
    private boolean showDialog;
    @NotNull
    private int[] sizeConfig;
    private long startTime;
    @Nullable
    private String studyWordsData;
    private long studyWordsTime;
    @NotNull
    private TimingObserver timingObserver;
    private boolean toStudy;
    @NotNull
    private final Lazy viewModel$delegate;
    @Nullable
    private WordsEntity wordsEntity;

    public static /* synthetic */ void a(MemoryWordsActivity memoryWordsActivity) {
    }

    public static final /* synthetic */ void access$backPresse(MemoryWordsActivity memoryWordsActivity) {
    }

    public static final /* synthetic */ void access$backgroundMusic(MemoryWordsActivity memoryWordsActivity) {
    }

    public static final /* synthetic */ void access$backplayCompleted(MemoryWordsActivity memoryWordsActivity) {
    }

    public static final /* synthetic */ void access$dealData(MemoryWordsActivity memoryWordsActivity) {
    }

    public static final /* synthetic */ void access$setAddUpTime$p(MemoryWordsActivity memoryWordsActivity, int i) {
    }

    public static final /* synthetic */ void access$setAuto$p(MemoryWordsActivity memoryWordsActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setCanSubmit$p(MemoryWordsActivity memoryWordsActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setDialogShowTime$p(MemoryWordsActivity memoryWordsActivity, long j) {
    }

    public static final /* synthetic */ void access$setDialogUseTime$p(MemoryWordsActivity memoryWordsActivity, long j) {
    }

    public static final /* synthetic */ void access$setIntentFeedback$p(MemoryWordsActivity memoryWordsActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setIntentFeedbackStartTime$p(MemoryWordsActivity memoryWordsActivity, long j) {
    }

    public static final /* synthetic */ void access$setMPauseTime$p(MemoryWordsActivity memoryWordsActivity, long j) {
    }

    public static final /* synthetic */ void access$setMTimeLimit$p(MemoryWordsActivity memoryWordsActivity, long j) {
    }

    public static final /* synthetic */ void access$setPlayMusic$p(MemoryWordsActivity memoryWordsActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setShowDialog$p(MemoryWordsActivity memoryWordsActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setStartTime$p(MemoryWordsActivity memoryWordsActivity, long j) {
    }

    public static final /* synthetic */ void access$setTimePause$p(MemoryWordsActivity memoryWordsActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setToStudy$p(MemoryWordsActivity memoryWordsActivity, boolean z) {
    }

    public static final /* synthetic */ void access$startCheckActivity(MemoryWordsActivity memoryWordsActivity) {
    }

    public static final /* synthetic */ void access$startCountDownTimer(MemoryWordsActivity memoryWordsActivity, int i) {
    }

    public static final /* synthetic */ void access$stopTiming(MemoryWordsActivity memoryWordsActivity) {
    }

    private final void addTimerObserver() {
    }

    public static /* synthetic */ void b(MemoryWordsActivity memoryWordsActivity, Result result) {
    }

    private final void backPresse() {
    }

    private final void backgroundMusic() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0001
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
    private final void backplayCompleted() {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x0035 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.MemoryWordsActivity.backplayCompleted():void");
    }

    public static /* synthetic */ void c(MilestoneTestDialog milestoneTestDialog) {
    }

    public static /* synthetic */ void d(MilestoneTestDialog milestoneTestDialog) {
    }

    private final void dealData() {
    }

    public static /* synthetic */ void e(MemoryWordsActivity memoryWordsActivity, Result result) {
    }

    public static /* synthetic */ void f(MemoryWordsActivity memoryWordsActivity, Result result) {
    }

    private final void generateDensity() {
    }

    private final int[] getScreenSize(Context context) {
        return null;
    }

    /* renamed from: initObserve$lambda-5$lambda-1 */
    private static final void m274initObserve$lambda-5$lambda-1(MemoryWordsActivity memoryWordsActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-5$lambda-2 */
    private static final void m275initObserve$lambda-5$lambda-2(MemoryWordsActivity memoryWordsActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-5$lambda-4 */
    private static final void m276initObserve$lambda-5$lambda-4(MemoryWordsActivity memoryWordsActivity, Result result) {
    }

    /* renamed from: mOnGlobalLayoutListener$lambda-10 */
    private static final void m277mOnGlobalLayoutListener$lambda-10(MemoryWordsActivity memoryWordsActivity) {
    }

    /* renamed from: onResume$lambda-7 */
    private static final void m278onResume$lambda-7(MilestoneTestDialog milestoneTestDialog) {
    }

    /* renamed from: onResume$lambda-8 */
    private static final void m279onResume$lambda-8(MilestoneTestDialog milestoneTestDialog) {
    }

    private final void openBackAssetMusic() {
    }

    private final void startCheckActivity() {
    }

    private final void startCountDownTimer(int i) {
    }

    private final void startTiming() {
    }

    private final void stopTiming() {
    }

    private final boolean timingRunning() {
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

    @NotNull
    public Resources getResources() {
        return null;
    }

    @NotNull
    public final StudyWordsViewModel getViewModel() {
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

    public boolean isKeepScreenOn() {
        return true;
    }

    public boolean isShowProtection() {
        return false;
    }

    public long keepScreenOnSpaceTime() {
        return 0;
    }

    public void onBackPressed() {
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
    }

    protected void onDestroy() {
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
    public void onItemClick(int r12, @org.jetbrains.annotations.NotNull com.tpln.exam.word.adapter.WordItemAdapter r13, @org.jetbrains.annotations.NotNull java.util.List<com.tpln.exam.word.bean.StudyWord> r14) {
        /*
        r11 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.MemoryWordsActivity.onItemClick(int, com.tpln.exam.word.adapter.WordItemAdapter, java.util.List):void");
    }

    protected void onPause() {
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
    protected void onResume() {
        /*
        r6 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.MemoryWordsActivity.onResume():void");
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
    public void onScreenOff() {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.MemoryWordsActivity.onScreenOff():void");
    }

    public void onScreenOn() {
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
    public void onUserPresent() {
        /*
        r6 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.MemoryWordsActivity.onUserPresent():void");
    }

    @NotNull
    public final Animation shakeAnimation(float f) {
        return null;
    }
}