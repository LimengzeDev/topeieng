package com.tpln.realexam.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import android.widget.ImageView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.StateLessActivity;
import com.tpln.question.entity.QuestionSilde;
import com.tpln.realexam.adapter.RealExamPaperListAdapter;
import com.tpln.realexam.booktest.BookTestViewModel;
import com.tpln.realexam.databinding.TpRealexamActivityAnswerDetailLayoutBinding;
import com.tpln.realexam.global.RealExamType;
import com.tpln.realexam.viewmodel.RealExamAnswerSheetViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "答题详情页", path = "/realexam/answerdetail")
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010-\u001a\u00020.H\u0002J\b\u0010/\u001a\u00020.H\u0002J\b\u00100\u001a\u00020.H\u0002J\u0012\u00101\u001a\u00020.2\b\b\u0002\u00102\u001a\u00020\u0005H\u0002J\b\u00103\u001a\u00020.H\u0002J\u0010\u00104\u001a\u00020.2\u0006\u00105\u001a\u00020\rH\u0002J\b\u00106\u001a\u00020.H\u0002J\b\u00107\u001a\u00020\rH\u0016J\b\u00108\u001a\u00020\rH\u0002J\u000f\u00109\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0002\u0010:J\u0006\u0010;\u001a\u00020.J\b\u0010<\u001a\u00020.H\u0016J\b\u0010=\u001a\u00020.H\u0016J\b\u0010>\u001a\u00020.H\u0016J\u0012\u0010?\u001a\u00020.2\b\b\u0002\u0010@\u001a\u00020\u0005H\u0002J\b\u0010A\u001a\u00020.H\u0016J\u0010\u0010B\u001a\u00020.2\u0006\u0010C\u001a\u00020DH\u0002J\b\u0010E\u001a\u00020.H\u0002J\b\u0010F\u001a\u00020.H\u0016J\u0012\u0010G\u001a\u00020.2\b\u0010H\u001a\u0004\u0018\u00010IH\u0014J\b\u0010J\u001a\u00020.H\u0014J\u0012\u0010K\u001a\u00020.2\b\u0010L\u001a\u0004\u0018\u00010MH\u0014J\b\u0010N\u001a\u00020.H\u0014J\u001a\u0010O\u001a\u00020.2\u0006\u0010P\u001a\u00020\r2\b\b\u0002\u0010@\u001a\u00020\u0005H\u0002J\b\u0010Q\u001a\u00020.H\u0014J\u0018\u0010R\u001a\u00020.2\u0006\u0010S\u001a\u00020I2\u0006\u0010T\u001a\u00020UH\u0016J\b\u0010V\u001a\u00020.H\u0014J\b\u0010W\u001a\u00020.H\u0002J\b\u0010X\u001a\u00020.H\u0002J\b\u0010Y\u001a\u00020.H\u0002J\u001a\u0010Z\u001a\u00020.2\u0006\u0010P\u001a\u00020\r2\b\b\u0002\u0010@\u001a\u00020\u0005H\u0002J\b\u0010[\u001a\u00020.H\u0002J\u0016\u0010\\\u001a\u00020.2\u0006\u0010]\u001a\u00020\r2\u0006\u0010^\u001a\u00020\rJ\u0010\u0010_\u001a\u00020.2\u0006\u0010`\u001a\u00020\rH\u0002J\u0010\u0010a\u001a\u00020.2\u0006\u00105\u001a\u00020bH\u0002J\u0010\u0010c\u001a\u00020.2\u0006\u0010d\u001a\u00020bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u0018X\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001e0\u001dX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010(\u001a\u00020)8BX\u0002¢\u0006\f\n\u0004\b,\u0010\u000b\u001a\u0004\b*\u0010+¨\u0006e"}, d2 = {"Lcom/tpln/realexam/activity/RealExamPaperListActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/realexam/databinding/TpRealexamActivityAnswerDetailLayoutBinding;", "()V", "audioIsComplete", "", "bookTestViewModel", "Lcom/tpln/realexam/booktest/BookTestViewModel;", "getBookTestViewModel", "()Lcom/tpln/realexam/booktest/BookTestViewModel;", "bookTestViewModel$delegate", "Lkotlin/Lazy;", "currentPosition", "", "examPaperId", "", "isAnalysis", "isPlayed", "isTouched", "lastClickT", "lastPagePosition", "mAdapter", "Lcom/tpln/realexam/adapter/RealExamPaperListAdapter;", "mCurrentJudgeScope", "", "[Ljava/lang/Integer;", "mDateHasDestroyed", "mLeaveTime", "mQuestionSildeMap", "", "Lcom/tpln/question/entity/QuestionSilde;", "mResumeCount", "mp3FilePath", "", "playIsInit", "studentPaperId", "submitStatus", "timeRemaining", "toPageIndex", "totalTime", "viewModel", "Lcom/tpln/realexam/viewmodel/RealExamAnswerSheetViewModel;", "getViewModel", "()Lcom/tpln/realexam/viewmodel/RealExamAnswerSheetViewModel;", "viewModel$delegate", "activityDestroy", "", "autoToNext", "changeTitleBarState", "changeTitleNum", "isFirstLoad", "complete", "dealAudioProgress", "progress", "exitAnswer", "getLayoutId", "getParentPosition", "getStatusColor", "()Ljava/lang/Integer;", "hidSoftInput", "initArgus", "initData", "initObserve", "initPlayer", "toPlay", "initView", "markQuestion", "iv", "Landroid/widget/ImageView;", "nextPoint", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onNewIntent", "intents", "Landroid/content/Intent;", "onPause", "onPrepareAndContinue", "duration", "onResume", "onSaveInstanceState", "outState", "outPersistentState", "Landroid/os/PersistableBundle;", "onStop", "pause", "play", "postAllTabMarkChange", "seekToDuration", "setTabViewIsMark", "showBookTestNotFinishAllDialog", "unDoNum", "firstUnDOIndex", "toPosition", "pageNum", "updateProgress", "", "updateTime", "time", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: RealExamPaperListActivity.kt */
public final class RealExamPaperListActivity extends StateLessActivity<TpRealexamActivityAnswerDetailLayoutBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private boolean audioIsComplete;
    @NotNull
    private final Lazy bookTestViewModel$delegate;
    private int currentPosition;
    private long examPaperId;
    private boolean isAnalysis;
    private boolean isPlayed;
    private boolean isTouched;
    private long lastClickT;
    private int lastPagePosition;
    @Nullable
    private RealExamPaperListAdapter mAdapter;
    @NotNull
    private final Integer[] mCurrentJudgeScope;
    private boolean mDateHasDestroyed;
    private long mLeaveTime;
    @NotNull
    private final Map<Integer, QuestionSilde> mQuestionSildeMap;
    private int mResumeCount;
    @NotNull
    private String mp3FilePath;
    private boolean playIsInit;
    private long studentPaperId;
    private int submitStatus;
    private int timeRemaining;
    private int toPageIndex;
    private int totalTime;
    @NotNull
    private final Lazy viewModel$delegate;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: RealExamPaperListActivity.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RealExamType.values().length];
            iArr[RealExamType.IELTS.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final /* synthetic */ void access$activityDestroy(RealExamPaperListActivity realExamPaperListActivity) {
    }

    public static final /* synthetic */ void access$autoToNext(RealExamPaperListActivity realExamPaperListActivity) {
    }

    public static final /* synthetic */ void access$complete(RealExamPaperListActivity realExamPaperListActivity) {
    }

    public static final /* synthetic */ void access$dealAudioProgress(RealExamPaperListActivity realExamPaperListActivity, int i) {
    }

    public static final /* synthetic */ void access$exitAnswer(RealExamPaperListActivity realExamPaperListActivity) {
    }

    public static final /* synthetic */ void access$initPlayer(RealExamPaperListActivity realExamPaperListActivity, boolean z) {
    }

    public static final /* synthetic */ void access$markQuestion(RealExamPaperListActivity realExamPaperListActivity, ImageView imageView) {
    }

    public static final /* synthetic */ void access$nextPoint(RealExamPaperListActivity realExamPaperListActivity) {
    }

    public static final /* synthetic */ void access$onPrepareAndContinue(RealExamPaperListActivity realExamPaperListActivity, int i, boolean z) {
    }

    public static final /* synthetic */ void access$pause(RealExamPaperListActivity realExamPaperListActivity) {
    }

    public static final /* synthetic */ void access$play(RealExamPaperListActivity realExamPaperListActivity) {
    }

    public static final /* synthetic */ void access$setAudioIsComplete$p(RealExamPaperListActivity realExamPaperListActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setCurrentPosition$p(RealExamPaperListActivity realExamPaperListActivity, int i) {
    }

    public static final /* synthetic */ void access$setLastPagePosition$p(RealExamPaperListActivity realExamPaperListActivity, int i) {
    }

    public static final /* synthetic */ void access$setMp3FilePath$p(RealExamPaperListActivity realExamPaperListActivity, String str) {
    }

    public static final /* synthetic */ void access$setPlayed$p(RealExamPaperListActivity realExamPaperListActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setStudentPaperId$p(RealExamPaperListActivity realExamPaperListActivity, long j) {
    }

    public static final /* synthetic */ void access$setSubmitStatus$p(RealExamPaperListActivity realExamPaperListActivity, int i) {
    }

    public static final /* synthetic */ void access$setTabViewIsMark(RealExamPaperListActivity realExamPaperListActivity) {
    }

    public static final /* synthetic */ void access$setTouched$p(RealExamPaperListActivity realExamPaperListActivity, boolean z) {
    }

    public static final /* synthetic */ void access$toPosition(RealExamPaperListActivity realExamPaperListActivity, int i) {
    }

    public static final /* synthetic */ void access$updateProgress(RealExamPaperListActivity realExamPaperListActivity, Object obj) {
    }

    public static final /* synthetic */ void access$updateTime(RealExamPaperListActivity realExamPaperListActivity, Object obj) {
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
    private final void activityDestroy() {
        /*
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.realexam.activity.RealExamPaperListActivity.activityDestroy():void");
    }

    private final void autoToNext() {
    }

    private final void changeTitleBarState() {
    }

    private final void changeTitleNum(boolean z) {
    }

    static /* synthetic */ void changeTitleNum$default(RealExamPaperListActivity realExamPaperListActivity, boolean z, int i, Object obj) {
    }

    private final void complete() {
    }

    private final void dealAudioProgress(int i) {
    }

    private final void exitAnswer() {
    }

    private final BookTestViewModel getBookTestViewModel() {
        return null;
    }

    private final int getParentPosition() {
        return 0;
    }

    private final RealExamAnswerSheetViewModel getViewModel() {
        return null;
    }

    private final void initPlayer(boolean z) {
    }

    static /* synthetic */ void initPlayer$default(RealExamPaperListActivity realExamPaperListActivity, boolean z, int i, Object obj) {
    }

    private final void markQuestion(ImageView imageView) {
    }

    private final void nextPoint() {
    }

    private final void onPrepareAndContinue(int i, boolean z) {
    }

    static /* synthetic */ void onPrepareAndContinue$default(RealExamPaperListActivity realExamPaperListActivity, int i, boolean z, int i2, Object obj) {
    }

    private final void pause() {
    }

    private final void play() {
    }

    private final void postAllTabMarkChange() {
    }

    private final void seekToDuration(int i, boolean z) {
    }

    static /* synthetic */ void seekToDuration$default(RealExamPaperListActivity realExamPaperListActivity, int i, boolean z, int i2, Object obj) {
    }

    private final void setTabViewIsMark() {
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
    private final void toPosition(int r5) {
        /*
        r4 = this;
        return;	 Catch:{ Exception -> 0x0069 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.realexam.activity.RealExamPaperListActivity.toPosition(int):void");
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
    private final void updateProgress(java.lang.Object r3) {
        /*
        r2 = this;
        return;	 Catch:{ Exception -> 0x0017 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.realexam.activity.RealExamPaperListActivity.updateProgress(java.lang.Object):void");
    }

    private final void updateTime(Object obj) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @Nullable
    public Integer getStatusColor() {
        return null;
    }

    public final void hidSoftInput() {
    }

    public void initArgus() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public void onBackPressed() {
    }

    protected void onCreate(@Nullable Bundle bundle) {
    }

    protected void onDestroy() {
    }

    protected void onNewIntent(@Nullable Intent intent) {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    public void onSaveInstanceState(@NotNull Bundle bundle, @NotNull PersistableBundle persistableBundle) {
    }

    protected void onStop() {
    }

    public final void showBookTestNotFinishAllDialog(int i, int i2) {
    }
}