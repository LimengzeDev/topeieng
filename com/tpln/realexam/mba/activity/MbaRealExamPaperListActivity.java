package com.tpln.realexam.mba.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import android.widget.ImageView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.realexam.databinding.TpRealexamMbaActivityAnswerDetailLayoutBinding;
import com.tpln.realexam.mba.adapter.MbaRealExamPaperListAdapter;
import com.tpln.realexam.mba.viewmodel.MbaRealExamAnswerSheetViewModel;
import com.tpln.realexam.viewmodel.RealExamHistoryViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\n\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u001eH\u0002J\u0012\u0010\"\u001a\u00020\u001e2\b\b\u0002\u0010#\u001a\u00020\u000fH\u0002J\b\u0010$\u001a\u00020\u001eH\u0002J\b\u0010%\u001a\u00020\u0014H\u0016J\b\u0010&\u001a\u00020\u0014H\u0002J\r\u0010'\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010(J\b\u0010)\u001a\u00020\u001eH\u0016J\b\u0010*\u001a\u00020\u001eH\u0016J\b\u0010+\u001a\u00020\u001eH\u0016J\b\u0010,\u001a\u00020\u001eH\u0016J\b\u0010-\u001a\u00020\u001eH\u0002J\u0010\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020\u0005H\u0002J\b\u00100\u001a\u00020\u001eH\u0016J\u0012\u00101\u001a\u00020\u001e2\b\u00102\u001a\u0004\u0018\u000103H\u0014J\b\u00104\u001a\u00020\u001eH\u0014J\u0012\u00105\u001a\u00020\u001e2\b\u00106\u001a\u0004\u0018\u000107H\u0014J\b\u00108\u001a\u00020\u001eH\u0014J\b\u00109\u001a\u00020\u001eH\u0014J\u0018\u0010:\u001a\u00020\u001e2\u0006\u0010;\u001a\u0002032\u0006\u0010<\u001a\u00020=H\u0016J\b\u0010>\u001a\u00020\u001eH\u0002J\b\u0010?\u001a\u00020\u001eH\u0002J\u0010\u0010@\u001a\u00020\u001e2\u0006\u0010A\u001a\u00020\u0014H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001a\u0010\u001b¨\u0006B"}, d2 = {"Lcom/tpln/realexam/mba/activity/MbaRealExamPaperListActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/realexam/databinding/TpRealexamMbaActivityAnswerDetailLayoutBinding;", "()V", "collectionIv", "Landroid/widget/ImageView;", "examPaperId", "", "historyViewModel", "Lcom/tpln/realexam/viewmodel/RealExamHistoryViewModel;", "getHistoryViewModel", "()Lcom/tpln/realexam/viewmodel/RealExamHistoryViewModel;", "historyViewModel$delegate", "Lkotlin/Lazy;", "isAnalysis", "", "mAdapter", "Lcom/tpln/realexam/mba/adapter/MbaRealExamPaperListAdapter;", "mLeaveTime", "mResumeCount", "", "submitStatus", "toPageIndex", "totalTime", "viewModel", "Lcom/tpln/realexam/mba/viewmodel/MbaRealExamAnswerSheetViewModel;", "getViewModel", "()Lcom/tpln/realexam/mba/viewmodel/MbaRealExamAnswerSheetViewModel;", "viewModel$delegate", "autoToNext", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "changeTitleBarState", "changeTitleNum", "isFirstLoad", "exitAnswer", "getLayoutId", "getParentPosition", "getStatusColor", "()Ljava/lang/Integer;", "initArgus", "initData", "initObserve", "initView", "initViewPager", "markQuestion", "iv", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onNewIntent", "intent", "Landroid/content/Intent;", "onPause", "onResume", "onSaveInstanceState", "outState", "outPersistentState", "Landroid/os/PersistableBundle;", "postAllTabMarkChange", "setTabViewIsMark", "toPosition", "pageNum", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "MBA答题详情页", path = "/mbarealexam/answerdetail")
/* compiled from: MbaRealExamPaperListActivity.kt */
public final class MbaRealExamPaperListActivity extends UiStateActivity<TpRealexamMbaActivityAnswerDetailLayoutBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private ImageView collectionIv;
    private long examPaperId;
    @NotNull
    private final Lazy historyViewModel$delegate;
    private boolean isAnalysis;
    private MbaRealExamPaperListAdapter mAdapter;
    private long mLeaveTime;
    private int mResumeCount;
    private int submitStatus;
    private int toPageIndex;
    private int totalTime;
    @NotNull
    private final Lazy viewModel$delegate;

    public static final /* synthetic */ void access$autoToNext(MbaRealExamPaperListActivity mbaRealExamPaperListActivity) {
    }

    public static final /* synthetic */ void access$exitAnswer(MbaRealExamPaperListActivity mbaRealExamPaperListActivity) {
    }

    public static final /* synthetic */ void access$initViewPager(MbaRealExamPaperListActivity mbaRealExamPaperListActivity) {
    }

    public static final /* synthetic */ void access$markQuestion(MbaRealExamPaperListActivity mbaRealExamPaperListActivity, ImageView imageView) {
    }

    public static final /* synthetic */ void access$setSubmitStatus$p(MbaRealExamPaperListActivity mbaRealExamPaperListActivity, int i) {
    }

    public static final /* synthetic */ void access$setTabViewIsMark(MbaRealExamPaperListActivity mbaRealExamPaperListActivity) {
    }

    public static final /* synthetic */ void access$toPosition(MbaRealExamPaperListActivity mbaRealExamPaperListActivity, int i) {
    }

    private final void autoToNext() {
    }

    private final void changeTitleBarState() {
    }

    private final void changeTitleNum(boolean z) {
    }

    static /* synthetic */ void changeTitleNum$default(MbaRealExamPaperListActivity mbaRealExamPaperListActivity, boolean z, int i, Object obj) {
    }

    private final void exitAnswer() {
    }

    private final RealExamHistoryViewModel getHistoryViewModel() {
        return null;
    }

    private final int getParentPosition() {
        return 0;
    }

    private final MbaRealExamAnswerSheetViewModel getViewModel() {
        return null;
    }

    private final void initViewPager() {
    }

    private final void markQuestion(ImageView imageView) {
    }

    private final void postAllTabMarkChange() {
    }

    private final void setTabViewIsMark() {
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
    private final void toPosition(int r8) {
        /*
        r7 = this;
        return;	 Catch:{ Exception -> 0x0052 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.realexam.mba.activity.MbaRealExamPaperListActivity.toPosition(int):void");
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
    public Integer getStatusColor() {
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
}