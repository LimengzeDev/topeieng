package com.tpln.exam.word.activity;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.exam.databinding.ActivityWordLoadingBinding;
import com.tpln.exam.word.dialog.MilestoneTestDialog;
import com.tpln.exam.word.main.WordMainViewModel;
import com.tpln.exam.word.receiver.MTimeChangeReceiver;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\tH\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016J\b\u0010\u0018\u001a\u00020\u0013H\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\b\u0010\u001a\u001a\u00020\u0013H\u0016J\b\u0010\u001b\u001a\u00020\u0013H\u0016J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0013H\u0014J\b\u0010 \u001a\u00020\u0013H\u0014J\b\u0010!\u001a\u00020\u0013H\u0014J\u0012\u0010\"\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010$H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006%"}, d2 = {"Lcom/tpln/exam/word/activity/WordLoadingActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/exam/databinding/ActivityWordLoadingBinding;", "()V", "mOnGlobalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "mTimeChangeReceiver", "Lcom/tpln/exam/word/receiver/MTimeChangeReceiver;", "nextLink", "", "unit", "viewModel", "Lcom/tpln/exam/word/main/WordMainViewModel;", "getViewModel", "()Lcom/tpln/exam/word/main/WordMainViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "generateDensity", "", "getLayoutId", "getResources", "Landroid/content/res/Resources;", "initArgus", "initData", "initObserve", "initView", "onBackPressed", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "onPause", "onResume", "setFullScreenWithOutNav", "context", "Landroid/app/Activity;", "exam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "i突破单词训练加载页", path = "/exam/Word_Training_Loading")
/* compiled from: WordLoadingActivity.kt */
public final class WordLoadingActivity extends UiStateActivity<ActivityWordLoadingBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final OnGlobalLayoutListener mOnGlobalLayoutListener;
    @Nullable
    private MTimeChangeReceiver mTimeChangeReceiver;
    private int nextLink;
    private int unit;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(MilestoneTestDialog milestoneTestDialog) {
    }

    public static /* synthetic */ void b(WordLoadingActivity wordLoadingActivity) {
    }

    public static /* synthetic */ void c(MilestoneTestDialog milestoneTestDialog) {
    }

    private final void generateDensity() {
    }

    private final WordMainViewModel getViewModel() {
        return null;
    }

    /* renamed from: mOnGlobalLayoutListener$lambda-4 */
    private static final void m297mOnGlobalLayoutListener$lambda-4(WordLoadingActivity wordLoadingActivity) {
    }

    /* renamed from: onResume$lambda-2 */
    private static final void m298onResume$lambda-2(MilestoneTestDialog milestoneTestDialog) {
    }

    /* renamed from: onResume$lambda-3 */
    private static final void m299onResume$lambda-3(MilestoneTestDialog milestoneTestDialog) {
    }

    private final void setFullScreenWithOutNav(Activity activity) {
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
        r5 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.WordLoadingActivity.onResume():void");
    }
}