package com.tpln.evaluation.activities;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.view.View;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.evaluation.adapter.EvaluationSentenceAdapter;
import com.tpln.evaluation.databinding.ActivityEvaluationSentenceBinding;
import com.tpln.evaluation.output.ReviewsSentencesOutput;
import com.tpln.evaluation.output.SentenceQuestionOutput;
import com.tpln.evaluation.output.UploadExitResult;
import com.tpln.evaluation.view.StageLevelDialogFragment.EveryLevelBean;
import com.tpln.evaluation.viewmodels.EvaluationViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.xsengine.interfaces.TPXsEngineAllListener;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020%H\u0002J\u0010\u0010+\u001a\u00020'2\u0006\u0010,\u001a\u00020\u0016H\u0002J\b\u0010-\u001a\u00020'H\u0016J\u0010\u0010.\u001a\u00020'2\u0006\u0010/\u001a\u00020\u0012H\u0002J\b\u00100\u001a\u00020\u0016H\u0016J\b\u00101\u001a\u00020\"H\u0002J\b\u00102\u001a\u00020\u0016H\u0002J\b\u00103\u001a\u00020'H\u0016J\b\u00104\u001a\u00020'H\u0016J\b\u00105\u001a\u00020'H\u0002J&\u00106\u001a\u00020'2\b\b\u0002\u00107\u001a\u00020\u00052\b\u00108\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u00109\u001a\u00020\u0016H\u0002J\b\u0010:\u001a\u00020'H\u0016J$\u0010;\u001a\u00020'2\b\b\u0002\u00107\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010<\u001a\u00020\u0016J\b\u0010=\u001a\u00020'H\u0016J\b\u0010>\u001a\u00020\u0005H\u0016J\b\u0010?\u001a\u00020'H\u0016J\b\u0010@\u001a\u00020'H\u0002J\b\u0010A\u001a\u00020'H\u0016J\b\u0010B\u001a\u00020'H\u0016J\b\u0010C\u001a\u00020'H\u0002J\b\u0010D\u001a\u00020'H\u0002J\u0010\u0010E\u001a\u00020'2\u0006\u0010,\u001a\u00020\u0016H\u0002J\b\u0010F\u001a\u00020'H\u0016J\b\u0010G\u001a\u00020'H\u0002J\u0010\u0010H\u001a\u00020'2\u0006\u0010I\u001a\u00020\u0005H\u0002J\u001c\u0010J\u001a\u00020'2\b\b\u0002\u00107\u001a\u00020\u00052\b\b\u0002\u0010<\u001a\u00020\u0016H\u0002J\b\u0010K\u001a\u00020'H\u0016J\b\u0010L\u001a\u00020'H\u0003J\b\u0010M\u001a\u00020'H\u0002J\u001c\u0010N\u001a\u00020'2\b\b\u0002\u00107\u001a\u00020\u00052\b\b\u0002\u0010<\u001a\u00020\u0016H\u0002J\u0010\u0010O\u001a\u00020'2\u0006\u0010P\u001a\u00020\u0005H\u0016J\b\u0010Q\u001a\u00020'H\u0002J\b\u0010R\u001a\u00020\u0005H\u0002J\u0012\u0010S\u001a\u00020'2\b\u0010T\u001a\u0004\u0018\u00010UH\u0016J\b\u0010V\u001a\u00020'H\u0002J\b\u0010W\u001a\u00020'H\u0002J\b\u0010X\u001a\u00020'H\u0002J\b\u0010Y\u001a\u00020'H\u0002J\b\u0010Z\u001a\u00020'H\u0002J\u0006\u0010[\u001a\u00020'J\u000f\u0010\\\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0002\u0010]R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010!\u001a\u00020\"X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u000e¢\u0006\u0002\n\u0000¨\u0006^"}, d2 = {"Lcom/tpln/evaluation/activities/EvaluationSentencesActivity;", "Lcom/tpln/evaluation/activities/EvaluationBaseActivity;", "Lcom/tpln/evaluation/databinding/ActivityEvaluationSentenceBinding;", "()V", "isCanEvaluation", "", "isFinishEvaluation", "isLevelRepeat", "isMediaPlayerError", "isNotigyMediaPlayer", "isPlayVolumeAnim", "isRepeatEvaluation", "isXsEngineError", "mAdapter", "Lcom/tpln/evaluation/adapter/EvaluationSentenceAdapter;", "mCurrentData", "Lcom/tpln/evaluation/output/ReviewsSentencesOutput;", "mData", "Lcom/tpln/evaluation/output/SentenceQuestionOutput;", "mExitResult", "Lcom/tpln/evaluation/output/UploadExitResult;", "mLastVolume", "", "mMediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "mTPXsEngineAllListener", "Lcom/tpln/xsengine/interfaces/TPXsEngineAllListener;", "mViewModel", "Lcom/tpln/evaluation/viewmodels/EvaluationViewModel;", "getMViewModel", "()Lcom/tpln/evaluation/viewmodels/EvaluationViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "result", "", "wordScoreModelList", "", "Lcom/tpln/evaluation/view/StageLevelDialogFragment$EveryLevelBean;", "backSureClick", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "calculateTotalSentences", "changeVolume", "volume", "doNext", "eSentencesResult", "data", "getLayoutId", "getPromptPlayUrl", "getScoreSdd", "initArgus", "initData", "initMediaPlayer", "initMockData", "isPlay", "saveBean", "currentPos", "initObserve", "initRealData", "currentIndex", "initView", "isKeepScreenOn", "leaveActivity", "onClickStartXs", "onScreenOff", "pauseStatue", "playNotify", "playSentence", "playVolumeAnim", "reEvaluation", "reEvaluationOpen", "repeatOrReviewSentence", "isRepeat", "resetQuestion", "resumeStatue", "setAdapterData", "showAudioPrompt", "showNextQuestion", "showNoNet", "isShowDialog", "showRealEvaluationStartDialog", "showWithFragment", "start", "intent", "Landroid/content/Intent;", "startDialog", "startVolumeAnimation", "startXs", "stopVolumeAnimation", "stopXs", "toGuideOrMain", "userVersionString", "()Ljava/lang/Integer;", "evaluation_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: EvaluationSentencesActivity.kt */
public final class EvaluationSentencesActivity extends EvaluationBaseActivity<ActivityEvaluationSentenceBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private boolean isCanEvaluation;
    private boolean isFinishEvaluation;
    private boolean isLevelRepeat;
    private boolean isMediaPlayerError;
    private boolean isNotigyMediaPlayer;
    private boolean isPlayVolumeAnim;
    private boolean isRepeatEvaluation;
    private boolean isXsEngineError;
    @Nullable
    private EvaluationSentenceAdapter mAdapter;
    @Nullable
    private ReviewsSentencesOutput mCurrentData;
    @Nullable
    private SentenceQuestionOutput mData;
    @Nullable
    private UploadExitResult mExitResult;
    private int mLastVolume;
    @Nullable
    private MediaPlayerUtil mMediaPlayerUtil;
    @NotNull
    private final TPXsEngineAllListener mTPXsEngineAllListener;
    @NotNull
    private final Lazy mViewModel$delegate;
    @NotNull
    private String result;
    @NotNull
    private List<EveryLevelBean> wordScoreModelList;

    public static /* synthetic */ void a(EvaluationSentencesActivity evaluationSentencesActivity, String str) {
    }

    public static final /* synthetic */ void access$changeVolume(EvaluationSentencesActivity evaluationSentencesActivity, int i) {
    }

    public static final /* synthetic */ void access$initMockData(EvaluationSentencesActivity evaluationSentencesActivity, boolean z, SentenceQuestionOutput sentenceQuestionOutput, int i) {
    }

    public static final /* synthetic */ void access$onClickStartXs(EvaluationSentencesActivity evaluationSentencesActivity) {
    }

    public static final /* synthetic */ void access$playVolumeAnim(EvaluationSentencesActivity evaluationSentencesActivity, int i) {
    }

    public static final /* synthetic */ void access$reEvaluationOpen(EvaluationSentencesActivity evaluationSentencesActivity) {
    }

    public static final /* synthetic */ void access$setCanEvaluation$p(EvaluationSentencesActivity evaluationSentencesActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMExitResult$p(EvaluationSentencesActivity evaluationSentencesActivity, UploadExitResult uploadExitResult) {
    }

    public static final /* synthetic */ void access$setMLastVolume$p(EvaluationSentencesActivity evaluationSentencesActivity, int i) {
    }

    public static final /* synthetic */ void access$setMediaPlayerError$p(EvaluationSentencesActivity evaluationSentencesActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setRepeatEvaluation$p(EvaluationSentencesActivity evaluationSentencesActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setXsEngineError$p(EvaluationSentencesActivity evaluationSentencesActivity, boolean z) {
    }

    public static final /* synthetic */ void access$showAudioPrompt(EvaluationSentencesActivity evaluationSentencesActivity) {
    }

    public static final /* synthetic */ void access$startVolumeAnimation(EvaluationSentencesActivity evaluationSentencesActivity) {
    }

    public static final /* synthetic */ void access$startXs(EvaluationSentencesActivity evaluationSentencesActivity) {
    }

    public static final /* synthetic */ void access$stopVolumeAnimation(EvaluationSentencesActivity evaluationSentencesActivity) {
    }

    public static /* synthetic */ void b(EvaluationSentencesActivity evaluationSentencesActivity, SentenceQuestionOutput sentenceQuestionOutput) {
    }

    private final EveryLevelBean calculateTotalSentences() {
        return null;
    }

    private final void changeVolume(int i) {
    }

    private final void eSentencesResult(SentenceQuestionOutput sentenceQuestionOutput) {
    }

    private final EvaluationViewModel getMViewModel() {
        return null;
    }

    private final String getPromptPlayUrl() {
        return null;
    }

    private final int getScoreSdd() {
        return 0;
    }

    private final void initMediaPlayer() {
    }

    private final void initMockData(boolean z, SentenceQuestionOutput sentenceQuestionOutput, int i) {
    }

    static /* synthetic */ void initMockData$default(EvaluationSentencesActivity evaluationSentencesActivity, boolean z, SentenceQuestionOutput sentenceQuestionOutput, int i, int i2, Object obj) {
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m246initObserve$lambda-2(EvaluationSentencesActivity evaluationSentencesActivity, String str) {
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m247initObserve$lambda-3(EvaluationSentencesActivity evaluationSentencesActivity, SentenceQuestionOutput sentenceQuestionOutput) {
    }

    public static /* synthetic */ void initRealData$default(EvaluationSentencesActivity evaluationSentencesActivity, boolean z, SentenceQuestionOutput sentenceQuestionOutput, int i, int i2, Object obj) {
    }

    private final void onClickStartXs() {
    }

    private final void playNotify() {
    }

    private final void playSentence() {
    }

    private final void playVolumeAnim(int i) {
    }

    private final void reEvaluationOpen() {
    }

    private final void repeatOrReviewSentence(boolean z) {
    }

    private final void resetQuestion(boolean z, int i) {
    }

    static /* synthetic */ void resetQuestion$default(EvaluationSentencesActivity evaluationSentencesActivity, boolean z, int i, int i2, Object obj) {
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void setAdapterData() {
    }

    private final void showAudioPrompt() {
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
    private final void showNextQuestion(boolean r9, int r10) {
        /*
        r8 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.evaluation.activities.EvaluationSentencesActivity.showNextQuestion(boolean, int):void");
    }

    static /* synthetic */ void showNextQuestion$default(EvaluationSentencesActivity evaluationSentencesActivity, boolean z, int i, int i2, Object obj) {
    }

    private final void showRealEvaluationStartDialog() {
    }

    private final boolean showWithFragment() {
        return false;
    }

    private final void startDialog() {
    }

    private final void startVolumeAnimation() {
    }

    private final void startXs() {
    }

    private final void stopVolumeAnimation() {
    }

    private final void stopXs() {
    }

    private final Integer userVersionString() {
        return null;
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    public void backSureClick() {
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public void doNext() {
    }

    public int getLayoutId() {
        return 0;
    }

    public void initArgus() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public final void initRealData(boolean z, @Nullable SentenceQuestionOutput sentenceQuestionOutput, int i) {
    }

    public void initView() {
    }

    public boolean isKeepScreenOn() {
        return true;
    }

    public void leaveActivity() {
    }

    public void onScreenOff() {
    }

    public void pauseStatue() {
    }

    public void reEvaluation() {
    }

    public void resumeStatue() {
    }

    public void showNoNet(boolean z) {
    }

    public void start(@Nullable Intent intent) {
    }

    public final void toGuideOrMain() {
    }
}