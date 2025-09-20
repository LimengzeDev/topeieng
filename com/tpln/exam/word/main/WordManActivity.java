package com.tpln.exam.word.main;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.exam.databinding.ActivityWordMainBinding;
import com.tpln.exam.word.dialog.MilestoneTestDialog;
import com.tpln.exam.word.dialog.WordLearnSetDialog;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0016\u001a\u00020\u000bH\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u0018H\u0016J\b\u0010!\u001a\u00020\u0018H\u0016J\b\u0010\"\u001a\u00020\u0018H\u0016J\b\u0010#\u001a\u00020\u0018H\u0016J\u0010\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020\u0018H\u0014J\b\u0010(\u001a\u00020\u0018H\u0014J\b\u0010)\u001a\u00020\u0018H\u0014J\b\u0010*\u001a\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006+"}, d2 = {"Lcom/tpln/exam/word/main/WordManActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/exam/databinding/ActivityWordMainBinding;", "()V", "mOnGlobalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "mainWeak", "Ljava/lang/ref/WeakReference;", "sizeConfig", "", "viewModel", "Lcom/tpln/exam/word/main/WordMainViewModel;", "getViewModel", "()Lcom/tpln/exam/word/main/WordMainViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "wordLearnSetDialog", "Lcom/tpln/exam/word/dialog/WordLearnSetDialog;", "getWordLearnSetDialog", "()Lcom/tpln/exam/word/dialog/WordLearnSetDialog;", "setWordLearnSetDialog", "(Lcom/tpln/exam/word/dialog/WordLearnSetDialog;)V", "bindVm", "generateDensity", "", "getLayoutId", "", "getResources", "Landroid/content/res/Resources;", "getScreenSize", "context", "Landroid/content/Context;", "initData", "initObserve", "initView", "onBackPressed", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "onPause", "onResume", "showWordGuide", "exam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "单词首页", path = "/exam/word_main")
/* compiled from: WordManActivity.kt */
public final class WordManActivity extends UiStateActivity<ActivityWordMainBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final OnGlobalLayoutListener mOnGlobalLayoutListener;
    @Nullable
    private final WeakReference<WordManActivity> mainWeak;
    @NotNull
    private int[] sizeConfig;
    @NotNull
    private final Lazy viewModel$delegate;
    @Nullable
    private WordLearnSetDialog wordLearnSetDialog;

    public static /* synthetic */ void a(MilestoneTestDialog milestoneTestDialog) {
    }

    public static /* synthetic */ void b(WordManActivity wordManActivity, Result result) {
    }

    public static /* synthetic */ void c(WordManActivity wordManActivity, Result result) {
    }

    public static /* synthetic */ void d(WordManActivity wordManActivity, Integer num) {
    }

    public static /* synthetic */ void e(WordManActivity wordManActivity) {
    }

    public static /* synthetic */ void f(MilestoneTestDialog milestoneTestDialog) {
    }

    public static /* synthetic */ void g(WordManActivity wordManActivity, Result result) {
    }

    private final void generateDensity() {
    }

    private final int[] getScreenSize(Context context) {
        return null;
    }

    private final WordMainViewModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m307initObserve$lambda-3(WordManActivity wordManActivity, Integer num) {
    }

    /* renamed from: initObserve$lambda-5 */
    private static final void m308initObserve$lambda-5(WordManActivity wordManActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-7 */
    private static final void m309initObserve$lambda-7(WordManActivity wordManActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-9$lambda-8 */
    private static final void m310initObserve$lambda-9$lambda-8(WordManActivity wordManActivity, Result result) {
    }

    /* renamed from: mOnGlobalLayoutListener$lambda-10 */
    private static final void m311mOnGlobalLayoutListener$lambda-10(WordManActivity wordManActivity) {
    }

    /* renamed from: onResume$lambda-0 */
    private static final void m312onResume$lambda-0(MilestoneTestDialog milestoneTestDialog) {
    }

    /* renamed from: onResume$lambda-1 */
    private static final void m313onResume$lambda-1(MilestoneTestDialog milestoneTestDialog) {
    }

    private final void showWordGuide() {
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

    @Nullable
    public final WordLearnSetDialog getWordLearnSetDialog() {
        return null;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public void onBackPressed() {
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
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
        r8 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.main.WordManActivity.onResume():void");
    }

    public final void setWordLearnSetDialog(@Nullable WordLearnSetDialog wordLearnSetDialog) {
    }
}