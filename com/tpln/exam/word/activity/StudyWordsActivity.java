package com.tpln.exam.word.activity;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.SmartGoHomeService;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.exam.databinding.ActivityStudyWordsBinding;
import com.tpln.exam.listening.callback.ScreenObserver;
import com.tpln.exam.listening.callback.ScreenStateListener;
import com.tpln.exam.listening.dialog.DownloadFailDialog;
import com.tpln.exam.listening.widget.WordsTimerDialog;
import com.tpln.exam.word.adapter.WordItemAdapter;
import com.tpln.exam.word.bean.StudyWord;
import com.tpln.exam.word.bean.WordsEntity;
import com.tpln.exam.word.callback.OnDialogDismiss;
import com.tpln.exam.word.callback.OnItemClickCallback;
import com.tpln.exam.word.dialog.MilestoneTestDialog;
import com.tpln.exam.word.dialog.WordsCommonDialog;
import com.tpln.exam.word.viewmodel.StudyWordsViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.view.dialog.LoadingDialog;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005B\u0005¢\u0006\u0002\u0010\u0006J\b\u0010A\u001a\u00020BH\u0002J\b\u0010C\u001a\u00020BH\u0002J\b\u0010D\u001a\u00020EH\u0016J\b\u0010F\u001a\u00020BH\u0002J\b\u0010G\u001a\u00020\bH\u0016J\b\u0010H\u001a\u00020\bH\u0016J\b\u0010I\u001a\u00020JH\u0016J\u0010\u0010K\u001a\u0002002\u0006\u0010L\u001a\u00020MH\u0002J\b\u0010N\u001a\u00020BH\u0002J\b\u0010O\u001a\u00020BH\u0016J\b\u0010P\u001a\u00020BH\u0016J\b\u0010Q\u001a\u00020BH\u0016J\b\u0010R\u001a\u00020BH\u0016J\b\u0010S\u001a\u00020\u0017H\u0016J\b\u0010T\u001a\u00020\u0017H\u0016J\b\u0010U\u001a\u00020\rH\u0016J\b\u0010V\u001a\u00020BH\u0016J\b\u0010W\u001a\u00020BH\u0002J\u0010\u0010X\u001a\u00020B2\u0006\u0010Y\u001a\u00020ZH\u0016J\b\u0010[\u001a\u00020BH\u0014J\b\u0010\\\u001a\u00020BH\u0016J&\u0010]\u001a\u00020B2\u0006\u0010^\u001a\u00020\b2\u0006\u0010_\u001a\u00020`2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020605H\u0016J\b\u0010b\u001a\u00020BH\u0014J\b\u0010c\u001a\u00020BH\u0014J\b\u0010d\u001a\u00020BH\u0016J\b\u0010e\u001a\u00020BH\u0016J\b\u0010f\u001a\u00020BH\u0014J\b\u0010g\u001a\u00020BH\u0016J\b\u0010h\u001a\u00020BH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010\"\u001a\u00020#X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010&\u001a\n (*\u0004\u0018\u00010'0'X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u000e¢\u0006\u0002\n\u0000R\u0016\u00101\u001a\n (*\u0004\u0018\u00010202X\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u0016\u00104\u001a\n\u0012\u0004\u0012\u000206\u0018\u000105X\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000108X\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010:\u001a\u00020;8FX\u0002¢\u0006\f\n\u0004\b>\u0010!\u001a\u0004\b<\u0010=R\u0010\u0010?\u001a\u0004\u0018\u00010@X\u000e¢\u0006\u0002\n\u0000¨\u0006i"}, d2 = {"Lcom/tpln/exam/word/activity/StudyWordsActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/exam/databinding/ActivityStudyWordsBinding;", "Lcom/tpln/exam/word/callback/OnItemClickCallback;", "Lcom/tpln/exam/word/callback/OnDialogDismiss;", "Lcom/tpln/exam/listening/callback/ScreenStateListener;", "()V", "controls", "", "currentPosition", "currentTime", "", "dialogShowTime", "", "dialogUseTime", "difficult", "errorDialog", "Lcom/tpln/exam/listening/dialog/DownloadFailDialog;", "exitDialog", "Lcom/tpln/exam/word/dialog/WordsCommonDialog;", "intentFeedbackStartTime", "intentFeedbackUseTime", "isDownloadFinish", "", "isIntentFeedback", "isOnStop", "isPlayedMusic", "lastOne", "loadingDialog", "Lcom/tpln/view/dialog/LoadingDialog;", "getLoadingDialog", "()Lcom/tpln/view/dialog/LoadingDialog;", "loadingDialog$delegate", "Lkotlin/Lazy;", "mOnGlobalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "mScreenObserver", "Lcom/tpln/exam/listening/callback/ScreenObserver;", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "kotlin.jvm.PlatformType", "mediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "playPosition", "screenStartTime", "screenUseTime", "showDialog", "sizeConfig", "", "smartService", "Lcom/tpln/core/router/provider/SmartGoHomeService;", "startTime", "studyWordDtos", "", "Lcom/tpln/exam/word/bean/StudyWord;", "timerDialog", "Lcom/tpln/exam/listening/widget/WordsTimerDialog;", "translateDialogShowing", "viewModel", "Lcom/tpln/exam/word/viewmodel/StudyWordsViewModel;", "getViewModel", "()Lcom/tpln/exam/word/viewmodel/StudyWordsViewModel;", "viewModel$delegate", "wordsEntity", "Lcom/tpln/exam/word/bean/WordsEntity;", "backFinish", "", "backPresse", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "generateDensity", "getDialogLoadingIcon", "getLayoutId", "getResources", "Landroid/content/res/Resources;", "getScreenSize", "context", "Landroid/content/Context;", "goOnMusic", "initArgus", "initData", "initObserve", "initView", "isKeepScreenOn", "isShowProtection", "keepScreenOnSpaceTime", "onBackPressed", "onCompleteListener", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "onDismiss", "onItemClick", "position", "itemAdapter", "Lcom/tpln/exam/word/adapter/WordItemAdapter;", "studyWords", "onPause", "onResume", "onScreenOff", "onScreenOn", "onStop", "onUserPresent", "playMp3AndChangeView", "exam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "单词学习环节", path = "/exam/StudyWordsActivity")
/* compiled from: StudyWordsActivity.kt */
public final class StudyWordsActivity extends UiStateActivity<ActivityStudyWordsBinding> implements OnItemClickCallback, OnDialogDismiss, ScreenStateListener {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private int controls;
    private int currentPosition;
    @NotNull
    private String currentTime;
    private long dialogShowTime;
    private long dialogUseTime;
    private int difficult;
    @Nullable
    private DownloadFailDialog errorDialog;
    @Nullable
    private WordsCommonDialog exitDialog;
    private long intentFeedbackStartTime;
    private long intentFeedbackUseTime;
    private boolean isDownloadFinish;
    private boolean isIntentFeedback;
    private boolean isOnStop;
    private boolean isPlayedMusic;
    private int lastOne;
    @NotNull
    private final Lazy loadingDialog$delegate;
    @NotNull
    private final OnGlobalLayoutListener mOnGlobalLayoutListener;
    @Nullable
    private ScreenObserver mScreenObserver;
    private final StatisticService mStatisticService;
    @NotNull
    private MediaPlayerUtil mediaPlayerUtil;
    private int playPosition;
    private long screenStartTime;
    private long screenUseTime;
    private boolean showDialog;
    @NotNull
    private int[] sizeConfig;
    private final SmartGoHomeService smartService;
    private long startTime;
    @Nullable
    private List<StudyWord> studyWordDtos;
    @Nullable
    private WordsTimerDialog timerDialog;
    private boolean translateDialogShowing;
    @NotNull
    private final Lazy viewModel$delegate;
    @Nullable
    private WordsEntity wordsEntity;

    public static /* synthetic */ void a(MilestoneTestDialog milestoneTestDialog) {
    }

    public static final /* synthetic */ void access$backFinish(StudyWordsActivity studyWordsActivity) {
    }

    public static final /* synthetic */ void access$backPresse(StudyWordsActivity studyWordsActivity) {
    }

    public static final /* synthetic */ void access$onCompleteListener(StudyWordsActivity studyWordsActivity) {
    }

    public static final /* synthetic */ void access$playMp3AndChangeView(StudyWordsActivity studyWordsActivity) {
    }

    public static final /* synthetic */ void access$setDialogShowTime$p(StudyWordsActivity studyWordsActivity, long j) {
    }

    public static final /* synthetic */ void access$setDialogUseTime$p(StudyWordsActivity studyWordsActivity, long j) {
    }

    public static final /* synthetic */ void access$setDownloadFinish$p(StudyWordsActivity studyWordsActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setErrorDialog$p(StudyWordsActivity studyWordsActivity, DownloadFailDialog downloadFailDialog) {
    }

    public static final /* synthetic */ void access$setIntentFeedback$p(StudyWordsActivity studyWordsActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setIntentFeedbackStartTime$p(StudyWordsActivity studyWordsActivity, long j) {
    }

    public static final /* synthetic */ void access$setPlayPosition$p(StudyWordsActivity studyWordsActivity, int i) {
    }

    public static final /* synthetic */ void access$setPlayedMusic$p(StudyWordsActivity studyWordsActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setShowDialog$p(StudyWordsActivity studyWordsActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setTimerDialog$p(StudyWordsActivity studyWordsActivity, WordsTimerDialog wordsTimerDialog) {
    }

    public static final /* synthetic */ void access$setTranslateDialogShowing$p(StudyWordsActivity studyWordsActivity, boolean z) {
    }

    public static /* synthetic */ void b(MilestoneTestDialog milestoneTestDialog) {
    }

    private final void backFinish() {
    }

    private final void backPresse() {
    }

    public static /* synthetic */ void c(StudyWordsActivity studyWordsActivity) {
    }

    public static /* synthetic */ void d(StudyWordsActivity studyWordsActivity) {
    }

    public static /* synthetic */ void e(StudyWordsActivity studyWordsActivity, StudyWordsViewModel studyWordsViewModel, Result result) {
    }

    public static /* synthetic */ void f(StudyWordsActivity studyWordsActivity, Result result) {
    }

    private final void generateDensity() {
    }

    private final LoadingDialog getLoadingDialog() {
        return null;
    }

    private final int[] getScreenSize(Context context) {
        return null;
    }

    private final void goOnMusic() {
    }

    /* renamed from: initObserve$lambda-4$lambda-2 */
    private static final void m280initObserve$lambda-4$lambda-2(StudyWordsActivity studyWordsActivity, StudyWordsViewModel studyWordsViewModel, Result result) {
    }

    /* renamed from: initObserve$lambda-4$lambda-2$lambda-1 */
    private static final void m281initObserve$lambda-4$lambda-2$lambda-1(StudyWordsActivity studyWordsActivity) {
    }

    /* renamed from: initObserve$lambda-4$lambda-3 */
    private static final void m282initObserve$lambda-4$lambda-3(StudyWordsActivity studyWordsActivity, Result result) {
    }

    /* renamed from: mOnGlobalLayoutListener$lambda-10 */
    private static final void m283mOnGlobalLayoutListener$lambda-10(StudyWordsActivity studyWordsActivity) {
    }

    private final void onCompleteListener() {
    }

    /* renamed from: onResume$lambda-7 */
    private static final void m284onResume$lambda-7(MilestoneTestDialog milestoneTestDialog) {
    }

    /* renamed from: onResume$lambda-8 */
    private static final void m285onResume$lambda-8(MilestoneTestDialog milestoneTestDialog) {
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
    private final void playMp3AndChangeView() {
        /*
        r8 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.StudyWordsActivity.playMp3AndChangeView():void");
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public int getDialogLoadingIcon() {
        return 0;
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

    public void onDismiss() {
    }

    public void onItemClick(int i, @NotNull WordItemAdapter wordItemAdapter, @NotNull List<StudyWord> list) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.StudyWordsActivity.onResume():void");
    }

    public void onScreenOff() {
    }

    public void onScreenOn() {
    }

    protected void onStop() {
    }

    public void onUserPresent() {
    }
}