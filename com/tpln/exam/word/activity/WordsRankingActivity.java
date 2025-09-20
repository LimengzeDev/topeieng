package com.tpln.exam.word.activity;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import com.tpln.exam.databinding.ActivityWordsRankingBinding;
import com.tpln.exam.word.dialog.MilestoneTestDialog;
import com.tpln.exam.word.viewmodel.StudyWordsViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0011H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0016J\b\u0010\u001b\u001a\u00020\u0011H\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0014J\b\u0010\u001d\u001a\u00020\u0011H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8FX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/tpln/exam/word/activity/WordsRankingActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/exam/databinding/ActivityWordsRankingBinding;", "()V", "mOnGlobalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "sizeConfig", "", "viewModel", "Lcom/tpln/exam/word/viewmodel/StudyWordsViewModel;", "getViewModel", "()Lcom/tpln/exam/word/viewmodel/StudyWordsViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "generateDensity", "", "getLayoutId", "", "getResources", "Landroid/content/res/Resources;", "getScreenSize", "context", "Landroid/content/Context;", "initData", "initObserve", "initView", "onPause", "onResume", "exam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: WordsRankingActivity.kt */
public final class WordsRankingActivity extends UiStateActivity<ActivityWordsRankingBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final OnGlobalLayoutListener mOnGlobalLayoutListener;
    @NotNull
    private int[] sizeConfig;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(MilestoneTestDialog milestoneTestDialog) {
    }

    public static /* synthetic */ void b(WordsRankingActivity wordsRankingActivity) {
    }

    public static /* synthetic */ void c(WordsRankingActivity wordsRankingActivity, Result result) {
    }

    public static /* synthetic */ void d(MilestoneTestDialog milestoneTestDialog) {
    }

    private final void generateDensity() {
    }

    private final int[] getScreenSize(Context context) {
        return null;
    }

    /* renamed from: initObserve$lambda-1$lambda-0 */
    private static final void m300initObserve$lambda-1$lambda-0(WordsRankingActivity wordsRankingActivity, Result result) {
    }

    /* renamed from: mOnGlobalLayoutListener$lambda-5 */
    private static final void m301mOnGlobalLayoutListener$lambda-5(WordsRankingActivity wordsRankingActivity) {
    }

    /* renamed from: onResume$lambda-3 */
    private static final void m299onResume$lambda-3(MilestoneTestDialog milestoneTestDialog) {
    }

    /* renamed from: onResume$lambda-4 */
    private static final void m302onResume$lambda-4(MilestoneTestDialog milestoneTestDialog) {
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

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.WordsRankingActivity.onResume():void");
    }
}