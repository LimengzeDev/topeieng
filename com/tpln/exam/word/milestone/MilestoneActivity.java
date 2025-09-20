package com.tpln.exam.word.milestone;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import com.tpln.exam.databinding.ActivityMilestoneBinding;
import com.tpln.exam.databinding.ExamItemWordRecordBinding;
import com.tpln.exam.word.bean.InThirtyDay;
import com.tpln.exam.word.bean.StudyWordBean;
import com.tpln.exam.word.dialog.MilestoneTestDialog;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0019\u001a\u00020\u0015H\u0016J\b\u0010\u001a\u001a\u00020\u000fH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0016J\b\u0010 \u001a\u00020\u001eH\u0016J\b\u0010!\u001a\u00020\u001eH\u0014J\b\u0010\"\u001a\u00020\u001eH\u0014J\b\u0010#\u001a\u00020\u001eH\u0014R'\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/tpln/exam/word/milestone/MilestoneActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/exam/databinding/ActivityMilestoneBinding;", "()V", "mBaseAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/exam/word/bean/InThirtyDay;", "Lcom/tpln/exam/databinding/ExamItemWordRecordBinding;", "getMBaseAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "mBaseAdapter$delegate", "Lkotlin/Lazy;", "mOnGlobalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "type", "", "getType", "()I", "setType", "(I)V", "viewModel", "Lcom/tpln/exam/word/milestone/MilestoneViewModel;", "getViewModel", "()Lcom/tpln/exam/word/milestone/MilestoneViewModel;", "viewModel$delegate", "bindVm", "getLayoutId", "getResources", "Landroid/content/res/Resources;", "initData", "", "initObserve", "initView", "onDestroy", "onPause", "onResume", "exam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: MilestoneActivity.kt */
public final class MilestoneActivity extends UiStateActivity<ActivityMilestoneBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy mBaseAdapter$delegate;
    @NotNull
    private final OnGlobalLayoutListener mOnGlobalLayoutListener;
    private int type;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(MilestoneActivity milestoneActivity, Result result) {
    }

    public static /* synthetic */ void b(MilestoneActivity milestoneActivity, StudyWordBean studyWordBean) {
    }

    public static /* synthetic */ void c(MilestoneTestDialog milestoneTestDialog) {
    }

    public static /* synthetic */ void d(MilestoneTestDialog milestoneTestDialog) {
    }

    public static /* synthetic */ void e(MilestoneActivity milestoneActivity) {
    }

    public static /* synthetic */ void f(MilestoneActivity milestoneActivity, Result result) {
    }

    private final BaseRVSimpleAdapter<InThirtyDay, ExamItemWordRecordBinding> getMBaseAdapter() {
        return null;
    }

    private final MilestoneViewModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m314initObserve$lambda-1(MilestoneActivity milestoneActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m315initObserve$lambda-2(MilestoneActivity milestoneActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m316initObserve$lambda-3(MilestoneActivity milestoneActivity, StudyWordBean studyWordBean) {
    }

    /* renamed from: mOnGlobalLayoutListener$lambda-6 */
    private static final void m317mOnGlobalLayoutListener$lambda-6(MilestoneActivity milestoneActivity) {
    }

    /* renamed from: onResume$lambda-4 */
    private static final void m302onResume$lambda-4(MilestoneTestDialog milestoneTestDialog) {
    }

    /* renamed from: onResume$lambda-5 */
    private static final void m318onResume$lambda-5(MilestoneTestDialog milestoneTestDialog) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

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

    public final int getType() {
        return 0;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    protected void onDestroy() {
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
        r5 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.milestone.MilestoneActivity.onResume():void");
    }

    public final void setType(int i) {
    }
}