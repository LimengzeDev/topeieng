package com.tpln.tpetplistening.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.question.view.conjunction.OptionOrderItem;
import com.tpln.tpetplistening.adapter.CharacterMotherAdapter;
import com.tpln.tpetplistening.adapter.TopTagFlowLayoutAdapter;
import com.tpln.tpetplistening.databinding.ActivityWordCompoundsLayoutBinding;
import com.tpln.tpetplistening.viewModel.CommonListenData;
import com.tpln.tpetplistening.viewModel.ETPListenReadViewModel;
import com.tpln.tpetplistening.viewModel.Recommend;
import com.tpln.tpetplistening.viewModel.SettlementModel;
import com.tpln.tpetplistening.viewModel.WordItem;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b*\u0018\u0000 b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001bB\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0011H\u0002J\b\u0010,\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020*H\u0002J\u0010\u0010/\u001a\u00020*2\u0006\u00100\u001a\u00020\u0005H\u0002J\b\u00101\u001a\u00020*H\u0002J\u0018\u00102\u001a\u00020*2\u000e\u00103\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010'H\u0002J\u0010\u00105\u001a\u00020*2\u0006\u00106\u001a\u00020\u0005H\u0002J\u0010\u00107\u001a\u00020*2\u0006\u00108\u001a\u000209H\u0002J\b\u0010:\u001a\u00020*H\u0002J\b\u0010;\u001a\u00020\u0005H\u0016J\u0010\u0010<\u001a\u00020*2\u0006\u00108\u001a\u000209H\u0002J\u0012\u0010=\u001a\u00020*2\b\u00108\u001a\u0004\u0018\u000109H\u0002J\u0012\u0010>\u001a\u00020*2\b\u0010?\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010@\u001a\u00020*2\u0006\u0010A\u001a\u00020\u0007H\u0002J\b\u0010B\u001a\u00020\nH\u0002J\b\u0010C\u001a\u00020*H\u0016J\b\u0010D\u001a\u00020*H\u0016J\b\u0010E\u001a\u00020*H\u0017J\b\u0010F\u001a\u00020\u0007H\u0002J\b\u0010G\u001a\u00020\u0007H\u0002J\b\u0010H\u001a\u00020\u0007H\u0002J\b\u0010I\u001a\u00020*H\u0016J\b\u0010J\u001a\u00020*H\u0014J\b\u0010K\u001a\u00020*H\u0014J\b\u0010L\u001a\u00020*H\u0014J\b\u0010M\u001a\u00020*H\u0002J\u0010\u0010N\u001a\u00020*2\u0006\u0010O\u001a\u00020\u0007H\u0002J\b\u0010P\u001a\u00020*H\u0002J\b\u0010Q\u001a\u00020*H\u0002J\b\u0010R\u001a\u00020*H\u0002J\u0010\u0010S\u001a\u00020*2\u0006\u0010T\u001a\u00020\u0007H\u0002J\u0010\u0010U\u001a\u00020*2\u0006\u0010T\u001a\u00020\u0007H\u0002J\u0010\u0010V\u001a\u00020*2\u0006\u0010T\u001a\u00020\u0007H\u0002J\u0010\u0010W\u001a\u00020*2\u0006\u0010X\u001a\u00020\u0005H\u0003J\b\u0010Y\u001a\u00020*H\u0002J\b\u0010Z\u001a\u00020*H\u0002J\b\u0010[\u001a\u00020*H\u0002J\b\u0010\\\u001a\u00020*H\u0002J\u0010\u0010]\u001a\u00020*2\u0006\u0010^\u001a\u00020\u0011H\u0002J\b\u0010_\u001a\u00020*H\u0002J\u0010\u0010`\u001a\u00020*2\u0006\u0010a\u001a\u00020\u0011H\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'X\u0004¢\u0006\u0002\n\u0000¨\u0006c"}, d2 = {"Lcom/tpln/tpetplistening/activity/WordCompoundsActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/tpetplistening/databinding/ActivityWordCompoundsLayoutBinding;", "()V", "defaultSelectIndex", "", "isAllRight", "", "isSettlement", "lockTime", "", "mAdapterTop", "Lcom/tpln/tpetplistening/adapter/TopTagFlowLayoutAdapter;", "mCurrentSentenceWords", "mExitDialogIsShow", "mImagePath", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "mJsonUrl", "mMp3Path", "mSentenceCount", "mSentenceIndex", "mSentenceStr", "mViewModel", "Lcom/tpln/tpetplistening/viewModel/ETPListenReadViewModel;", "mediaIsDelay", "mediaIsPlaying", "mediaPlayer", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "scheduler", "Ljava/util/concurrent/ScheduledExecutorService;", "settlementNum", "startTime", "totalLockDuration", "totalTime", "wordSpellingAdapter", "Lcom/tpln/tpetplistening/adapter/CharacterMotherAdapter;", "wordSpellingList", "", "Lcom/tpln/tpetplistening/viewModel/WordItem;", "assembleGameData", "", "questionStr", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "dealGameResources", "dialogClickBack", "type", "downLoadErr", "fillTopData", "optionOrderList", "Lcom/tpln/question/view/conjunction/OptionOrderItem;", "findNextNeedAnswerItem", "lastPosition", "getBookBranchType", "recommend", "Lcom/tpln/tpetplistening/viewModel/Recommend;", "getData", "getLayoutId", "getQuickestData", "getRecommendData", "getServiceJson", "jsonUrl", "getSettlement", "readPass", "getUserSelectWordValidTime", "initData", "initObserve", "initView", "isActivityFinish", "isAllSentenceFinished", "isScreenLocked", "onBackPressed", "onDestroy", "onPause", "onResume", "pauseAudio", "playAudio", "rePlay", "retryPlayMp3", "showBottomPassAnim", "showBottomUnPassAnim", "showFirstResultAnim", "pass", "showSecondResultAnim", "showThirdResultAnim", "showTopNotice", "currentIndex", "showTopPassAnim", "showUserAnswer", "showWrongNotice", "skipSentence", "updateDeleteBtnStyle", "text", "updatePlayStatus", "updateProgress", "progress", "Companion", "etplistening_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: WordCompoundsActivity.kt */
public final class WordCompoundsActivity extends UiStateActivity<ActivityWordCompoundsLayoutBinding> {
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    private int defaultSelectIndex;
    private boolean isAllRight;
    private int isSettlement;
    private long lockTime;
    @Nullable
    private TopTagFlowLayoutAdapter mAdapterTop;
    private int mCurrentSentenceWords;
    private boolean mExitDialogIsShow;
    @NotNull
    private ArrayList<String> mImagePath;
    @Nullable
    private String mJsonUrl;
    @Nullable
    private String mMp3Path;
    private int mSentenceCount;
    private int mSentenceIndex;
    @Nullable
    private String mSentenceStr;
    @NotNull
    private final ETPListenReadViewModel mViewModel;
    private boolean mediaIsDelay;
    private boolean mediaIsPlaying;
    @Nullable
    private MediaPlayerUtil mediaPlayer;
    private ScheduledExecutorService scheduler;
    private int settlementNum;
    private long startTime;
    private long totalLockDuration;
    private long totalTime;
    @Nullable
    private CharacterMotherAdapter wordSpellingAdapter;
    @NotNull
    private final List<WordItem> wordSpellingList;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JZ\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0010j\b\u0012\u0004\u0012\u00020\b`\u0011¨\u0006\u0012"}, d2 = {"Lcom/tpln/tpetplistening/activity/WordCompoundsActivity$Companion;", "", "()V", "startActivity", "", "context", "Landroid/app/Activity;", "jsonUrl", "", "sentenceStr", "sentenceIndex", "", "totalSentence", "mp3Path", "progress", "imagePath", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "etplistening_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: WordCompoundsActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final void startActivity(@NotNull Activity activity, @Nullable String str, @Nullable String str2, int i, int i2, @NotNull String str3, @NotNull String str4, @NotNull ArrayList<String> arrayList) {
        }
    }

    public static /* synthetic */ void a(ActivityWordCompoundsLayoutBinding activityWordCompoundsLayoutBinding) {
    }

    public static final /* synthetic */ void access$assembleGameData(WordCompoundsActivity wordCompoundsActivity, String str) {
    }

    public static final /* synthetic */ void access$dialogClickBack(WordCompoundsActivity wordCompoundsActivity, int i) {
    }

    public static final /* synthetic */ void access$downLoadErr(WordCompoundsActivity wordCompoundsActivity) {
    }

    public static final /* synthetic */ void access$fillTopData(WordCompoundsActivity wordCompoundsActivity, List list) {
    }

    public static final /* synthetic */ void access$findNextNeedAnswerItem(WordCompoundsActivity wordCompoundsActivity, int i) {
    }

    public static final /* synthetic */ void access$getBookBranchType(WordCompoundsActivity wordCompoundsActivity, Recommend recommend) {
    }

    public static final /* synthetic */ void access$getRecommendData(WordCompoundsActivity wordCompoundsActivity, Recommend recommend) {
    }

    public static final /* synthetic */ void access$getSettlement(WordCompoundsActivity wordCompoundsActivity, boolean z) {
    }

    public static final /* synthetic */ void access$pauseAudio(WordCompoundsActivity wordCompoundsActivity) {
    }

    public static final /* synthetic */ void access$playAudio(WordCompoundsActivity wordCompoundsActivity, boolean z) {
    }

    public static final /* synthetic */ void access$retryPlayMp3(WordCompoundsActivity wordCompoundsActivity) {
    }

    public static final /* synthetic */ void access$setLockTime$p(WordCompoundsActivity wordCompoundsActivity, long j) {
    }

    public static final /* synthetic */ void access$setMCurrentSentenceWords$p(WordCompoundsActivity wordCompoundsActivity, int i) {
    }

    public static final /* synthetic */ void access$setMExitDialogIsShow$p(WordCompoundsActivity wordCompoundsActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMediaIsDelay$p(WordCompoundsActivity wordCompoundsActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMediaIsPlaying$p(WordCompoundsActivity wordCompoundsActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setStartTime$p(WordCompoundsActivity wordCompoundsActivity, long j) {
    }

    public static final /* synthetic */ void access$setTotalLockDuration$p(WordCompoundsActivity wordCompoundsActivity, long j) {
    }

    public static final /* synthetic */ void access$setTotalTime$p(WordCompoundsActivity wordCompoundsActivity, long j) {
    }

    public static final /* synthetic */ void access$skipSentence(WordCompoundsActivity wordCompoundsActivity) {
    }

    public static final /* synthetic */ void access$updateDeleteBtnStyle(WordCompoundsActivity wordCompoundsActivity, String str) {
    }

    private final void assembleGameData(String str) {
    }

    public static /* synthetic */ void b(WordCompoundsActivity wordCompoundsActivity, SettlementModel settlementModel) {
    }

    public static /* synthetic */ void c(WordCompoundsActivity wordCompoundsActivity, ActivityWordCompoundsLayoutBinding activityWordCompoundsLayoutBinding) {
    }

    public static /* synthetic */ void d(WordCompoundsActivity wordCompoundsActivity, CommonListenData commonListenData) {
    }

    private final void dealGameResources() {
    }

    private final void dialogClickBack(int i) {
    }

    private final void downLoadErr() {
    }

    public static /* synthetic */ void e(ActivityWordCompoundsLayoutBinding activityWordCompoundsLayoutBinding) {
    }

    public static /* synthetic */ void f(WordCompoundsActivity wordCompoundsActivity) {
    }

    private final void fillTopData(List<OptionOrderItem> list) {
    }

    /* renamed from: fillTopData$lambda-30 */
    private static final void m636fillTopData$lambda-30(WordCompoundsActivity wordCompoundsActivity) {
    }

    private final void findNextNeedAnswerItem(int i) {
    }

    public static /* synthetic */ void g(WordCompoundsActivity wordCompoundsActivity, ActivityWordCompoundsLayoutBinding activityWordCompoundsLayoutBinding) {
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

    public static /* synthetic */ void h(WordCompoundsActivity wordCompoundsActivity) {
    }

    public static /* synthetic */ void i(ActivityWordCompoundsLayoutBinding activityWordCompoundsLayoutBinding, WordCompoundsActivity wordCompoundsActivity) {
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m637initObserve$lambda-1(WordCompoundsActivity wordCompoundsActivity, SettlementModel settlementModel) {
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m638initObserve$lambda-3(WordCompoundsActivity wordCompoundsActivity, CommonListenData commonListenData) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.tpetplistening.activity.WordCompoundsActivity.isAllSentenceFinished():boolean");
    }

    private final boolean isScreenLocked() {
        return false;
    }

    private final void pauseAudio() {
    }

    private final void playAudio(boolean z) {
    }

    private final void retryPlayMp3() {
    }

    /* renamed from: retryPlayMp3$lambda-23 */
    private static final void m639retryPlayMp3$lambda-23(WordCompoundsActivity wordCompoundsActivity) {
    }

    private final void showBottomPassAnim() {
    }

    /* renamed from: showBottomPassAnim$lambda-17$lambda-16 */
    private static final void m640showBottomPassAnim$lambda-17$lambda-16(WordCompoundsActivity wordCompoundsActivity, ActivityWordCompoundsLayoutBinding activityWordCompoundsLayoutBinding) {
    }

    /* renamed from: showBottomPassAnim$lambda-17$lambda-16$lambda-15 */
    private static final void m641showBottomPassAnim$lambda-17$lambda-16$lambda-15(ActivityWordCompoundsLayoutBinding activityWordCompoundsLayoutBinding) {
    }

    private final void showBottomUnPassAnim() {
    }

    /* renamed from: showBottomUnPassAnim$lambda-21$lambda-20 */
    private static final void m642showBottomUnPassAnim$lambda-21$lambda-20(WordCompoundsActivity wordCompoundsActivity, ActivityWordCompoundsLayoutBinding activityWordCompoundsLayoutBinding) {
    }

    /* renamed from: showBottomUnPassAnim$lambda-21$lambda-20$lambda-19 */
    private static final void m643showBottomUnPassAnim$lambda-21$lambda-20$lambda-19(ActivityWordCompoundsLayoutBinding activityWordCompoundsLayoutBinding, WordCompoundsActivity wordCompoundsActivity) {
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

    /* renamed from: showTopPassAnim$lambda-14$lambda-13 */
    private static final void m644showTopPassAnim$lambda-14$lambda-13(ActivityWordCompoundsLayoutBinding activityWordCompoundsLayoutBinding) {
    }

    private final void showUserAnswer() {
    }

    private final void showWrongNotice() {
    }

    private final void skipSentence() {
    }

    private final void updateDeleteBtnStyle(String str) {
    }

    private final void updatePlayStatus() {
    }

    @SuppressLint({"SetTextI18n"})
    private final void updateProgress(String str) {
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

    @SuppressLint({"NotifyDataSetChanged"})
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