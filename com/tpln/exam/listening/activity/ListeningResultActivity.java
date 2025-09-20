package com.tpln.exam.listening.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.SmartGoHomeService;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.exam.databinding.ActivityListeningAnswerBinding;
import com.tpln.exam.listening.bean.Answer;
import com.tpln.exam.listening.bean.NextCourse;
import com.tpln.exam.listening.dialog.TipsTwoBtnDialog;
import com.tpln.exam.listening.viewmodel.ListeningAnswerViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020%H\u0002J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020%H\u0002J\b\u0010*\u001a\u00020%H\u0016J\b\u0010+\u001a\u00020%H\u0016J\b\u0010,\u001a\u00020%H\u0016J\b\u0010-\u001a\u00020%H\u0016J\b\u0010.\u001a\u00020%H\u0014J\b\u0010/\u001a\u00020%H\u0014R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u0012*\u0004\u0018\u00010\u00180\u0018X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8FX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001f¨\u00060"}, d2 = {"Lcom/tpln/exam/listening/activity/ListeningResultActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/exam/databinding/ActivityListeningAnswerBinding;", "()V", "answers", "", "Lcom/tpln/exam/listening/bean/Answer;", "errorDialog", "Lcom/tpln/exam/listening/dialog/TipsTwoBtnDialog;", "ivContinue", "Landroid/widget/ImageView;", "ivGoHome", "ivRecommendContinue", "jumpType", "", "listeningId", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "kotlin.jvm.PlatformType", "nextCourse", "Lcom/tpln/exam/listening/bean/NextCourse;", "resourcesType", "resultPram", "smartService", "Lcom/tpln/core/router/provider/SmartGoHomeService;", "tvAccuracyRate", "Landroid/widget/TextView;", "tvUseTime", "viewModel", "Lcom/tpln/exam/listening/viewmodel/ListeningAnswerViewModel;", "getViewModel", "()Lcom/tpln/exam/listening/viewmodel/ListeningAnswerViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "clickContinue", "", "clickGoHome", "getLayoutId", "", "goWhere", "initArgus", "initData", "initObserve", "initView", "onPause", "onResume", "exam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "听力结果页面", path = "/exam/listeningResult")
/* compiled from: ListeningResultActivity.kt */
public final class ListeningResultActivity extends UiStateActivity<ActivityListeningAnswerBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private List<Answer> answers;
    @Nullable
    private TipsTwoBtnDialog errorDialog;
    @Nullable
    private ImageView ivContinue;
    @Nullable
    private ImageView ivGoHome;
    @Nullable
    private ImageView ivRecommendContinue;
    @Nullable
    private String jumpType;
    @Nullable
    private String listeningId;
    private final StatisticService mStatisticService;
    @Nullable
    private NextCourse nextCourse;
    @Nullable
    private String resourcesType;
    @Nullable
    private String resultPram;
    private final SmartGoHomeService smartService;
    @Nullable
    private TextView tvAccuracyRate;
    @Nullable
    private TextView tvUseTime;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(ListeningResultActivity listeningResultActivity, Result result) {
    }

    public static final /* synthetic */ void access$clickContinue(ListeningResultActivity listeningResultActivity) {
    }

    public static final /* synthetic */ void access$clickGoHome(ListeningResultActivity listeningResultActivity) {
    }

    public static final /* synthetic */ void access$goWhere(ListeningResultActivity listeningResultActivity) {
    }

    public static final /* synthetic */ void access$setErrorDialog$p(ListeningResultActivity listeningResultActivity, TipsTwoBtnDialog tipsTwoBtnDialog) {
    }

    public static /* synthetic */ void b(ListeningResultActivity listeningResultActivity, Result result) {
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
    private final void clickContinue() {
        /*
        r6 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.listening.activity.ListeningResultActivity.clickContinue():void");
    }

    private final void clickGoHome() {
    }

    private final void goWhere() {
    }

    /* renamed from: initObserve$lambda-4$lambda-2 */
    private static final void m265initObserve$lambda-4$lambda-2(ListeningResultActivity listeningResultActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-4$lambda-3 */
    private static final void m266initObserve$lambda-4$lambda-3(ListeningResultActivity listeningResultActivity, Result result) {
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
    public final ListeningAnswerViewModel getViewModel() {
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

    protected void onPause() {
    }

    protected void onResume() {
    }
}