package com.tpln.sprint.activity;

import android.annotation.SuppressLint;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.core.utils.ScreenStatusListener;
import com.tpln.core.utils.timing.TimingObserver;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.question.entity.QuestionEntity;
import com.tpln.question.entity.StuAnswer;
import com.tpln.sprint.bean.SprintUpdateReturnBean;
import com.tpln.sprint.databinding.EnsprintActivityNewLongDifficultSentenceQuestionBinding;
import com.tpln.sprint.view.StarView.StarState;
import com.tpln.sprint.view.dialog.StepGuideStartDialog;
import com.tpln.sprint.viewmodel.SprintLongDifficultSentenceViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010-\u001a\u00020.H\u0003J\n\u0010/\u001a\u0004\u0018\u000100H\u0016J\b\u00101\u001a\u00020.H\u0002J\u0006\u00102\u001a\u00020\u000eJ\b\u00103\u001a\u00020\u001fH\u0016J\b\u00104\u001a\u00020\u001dH\u0002J\b\u00105\u001a\u00020\u0005H\u0002J\u0012\u00106\u001a\u00020.2\b\b\u0002\u00107\u001a\u00020\u000eH\u0002J\b\u00108\u001a\u00020.H\u0016J\b\u00109\u001a\u00020.H\u0016J\b\u0010:\u001a\u00020.H\u0016J\b\u0010;\u001a\u00020.H\u0002J\b\u0010<\u001a\u00020.H\u0017J\b\u0010=\u001a\u00020.H\u0014J\u001a\u0010>\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\u001f2\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J\b\u0010B\u001a\u00020.H\u0014J\b\u0010C\u001a\u00020.H\u0014J\b\u0010D\u001a\u00020.H\u0014J\u0010\u0010E\u001a\u00020.2\u0006\u0010F\u001a\u00020\u000eH\u0002J\u0006\u0010G\u001a\u00020.J\u0006\u0010H\u001a\u00020.J\u0018\u0010I\u001a\u00020.2\u0006\u0010J\u001a\u00020\u001f2\u0006\u0010K\u001a\u00020\u001fH\u0002J\b\u0010L\u001a\u00020.H\u0002J\u0006\u0010M\u001a\u00020.J\b\u0010N\u001a\u00020.H\u0002J \u0010O\u001a\u00020.2\u0006\u0010P\u001a\u00020Q2\u0006\u0010J\u001a\u00020\u001f2\u0006\u0010K\u001a\u00020\u001fH\u0002R\u0014\u0010\u0004\u001a\u00020\u0005XD¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d0\u001cX\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010!\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d0\u001cX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d0\u001cX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010(\u001a\u00020)8BX\u0002¢\u0006\f\n\u0004\b,\u0010\u0018\u001a\u0004\b*\u0010+¨\u0006R"}, d2 = {"Lcom/tpln/sprint/activity/EnsprintNewLongDifficultSentenceQuestionActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/EnsprintActivityNewLongDifficultSentenceQuestionBinding;", "()V", "FIRST_NEW_LONG_SENTENCE_MMKV_KEY", "", "getFIRST_NEW_LONG_SENTENCE_MMKV_KEY", "()Ljava/lang/String;", "entityJson", "errortimingObserver", "Lcom/tpln/core/utils/timing/TimingObserver;", "getErrortimingObserver", "()Lcom/tpln/core/utils/timing/TimingObserver;", "isError", "", "isShowDialog", "isShowTipsDialog", "ldsqData", "Lcom/tpln/question/entity/QuestionEntity;", "mScreenStatusListener", "Lcom/tpln/core/utils/ScreenStatusListener;", "getMScreenStatusListener", "()Lcom/tpln/core/utils/ScreenStatusListener;", "mScreenStatusListener$delegate", "Lkotlin/Lazy;", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "oktimes", "", "", "selectorIndex", "", "selectorMaxIndex", "sprintCourseId", "stepGuideStartDialog", "Lcom/tpln/sprint/view/dialog/StepGuideStartDialog;", "steptimes", "stuAnswer", "Lcom/tpln/question/entity/StuAnswer;", "times", "viewModel", "Lcom/tpln/sprint/viewmodel/SprintLongDifficultSentenceViewModel;", "getViewModel", "()Lcom/tpln/sprint/viewmodel/SprintLongDifficultSentenceViewModel;", "viewModel$delegate", "back", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "dialogGudieTipsDismiss", "getFirstNewLongSentence", "getLayoutId", "getSeentenceQuestionTime", "getStepKey", "goDescriptionPage", "isFistShow", "initArgus", "initData", "initObserve", "initQuestion", "initView", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onRestart", "onResume", "onStart", "setBtnSubmitEnable", "enable", "setFirstNewLongSentence", "setStartTime", "showErrorTips", "submitNumber", "lookSilkBagNumber", "showTipShow", "stopTimer", "submit", "tipShow", "starState", "Lcom/tpln/sprint/view/StarView$StarState;", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "长难句2.0做题", path = "/difficultsentencenew/drill")
/* compiled from: EnsprintNewLongDifficultSentenceQuestionActivity.kt */
public final class EnsprintNewLongDifficultSentenceQuestionActivity extends UiStateActivity<EnsprintActivityNewLongDifficultSentenceQuestionBinding> {
    @NotNull
    private final String FIRST_NEW_LONG_SENTENCE_MMKV_KEY;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    @Autowired(name = "SPRINT_DATA")
    @JvmField
    public String entityJson;
    @NotNull
    private final TimingObserver errortimingObserver;
    private boolean isError;
    private boolean isShowDialog;
    private boolean isShowTipsDialog;
    @Nullable
    private QuestionEntity ldsqData;
    @NotNull
    private final Lazy mScreenStatusListener$delegate;
    @Nullable
    private final StatisticService mStatisticService;
    @NotNull
    private Map<String, Long> oktimes;
    @Autowired(name = "currentIndex")
    @JvmField
    public int selectorIndex;
    @Autowired(name = "currentMaxIndex")
    @JvmField
    public int selectorMaxIndex;
    @NotNull
    @Autowired(name = "SPRINTCOURSEID")
    @JvmField
    public String sprintCourseId;
    @Nullable
    private StepGuideStartDialog stepGuideStartDialog;
    @NotNull
    private Map<String, Long> steptimes;
    @Nullable
    private StuAnswer stuAnswer;
    @NotNull
    private Map<String, Long> times;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(EnsprintNewLongDifficultSentenceQuestionActivity ensprintNewLongDifficultSentenceQuestionActivity, SprintUpdateReturnBean sprintUpdateReturnBean) {
    }

    public static final /* synthetic */ void access$back(EnsprintNewLongDifficultSentenceQuestionActivity ensprintNewLongDifficultSentenceQuestionActivity) {
    }

    public static final /* synthetic */ void access$dialogGudieTipsDismiss(EnsprintNewLongDifficultSentenceQuestionActivity ensprintNewLongDifficultSentenceQuestionActivity) {
    }

    public static final /* synthetic */ void access$goDescriptionPage(EnsprintNewLongDifficultSentenceQuestionActivity ensprintNewLongDifficultSentenceQuestionActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setBtnSubmitEnable(EnsprintNewLongDifficultSentenceQuestionActivity ensprintNewLongDifficultSentenceQuestionActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setError$p(EnsprintNewLongDifficultSentenceQuestionActivity ensprintNewLongDifficultSentenceQuestionActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setShowDialog$p(EnsprintNewLongDifficultSentenceQuestionActivity ensprintNewLongDifficultSentenceQuestionActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setShowTipsDialog$p(EnsprintNewLongDifficultSentenceQuestionActivity ensprintNewLongDifficultSentenceQuestionActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setStuAnswer$p(EnsprintNewLongDifficultSentenceQuestionActivity ensprintNewLongDifficultSentenceQuestionActivity, StuAnswer stuAnswer) {
    }

    public static final /* synthetic */ void access$showErrorTips(EnsprintNewLongDifficultSentenceQuestionActivity ensprintNewLongDifficultSentenceQuestionActivity, int i, int i2) {
    }

    public static final /* synthetic */ void access$showTipShow(EnsprintNewLongDifficultSentenceQuestionActivity ensprintNewLongDifficultSentenceQuestionActivity) {
    }

    public static final /* synthetic */ void access$submit(EnsprintNewLongDifficultSentenceQuestionActivity ensprintNewLongDifficultSentenceQuestionActivity) {
    }

    @SuppressLint({"SuspiciousIndentation"})
    private final void back() {
    }

    private final void dialogGudieTipsDismiss() {
    }

    private final ScreenStatusListener getMScreenStatusListener() {
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0003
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
    private final long getSeentenceQuestionTime() {
        /*
        r7 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.EnsprintNewLongDifficultSentenceQuestionActivity.getSeentenceQuestionTime():long");
    }

    private final String getStepKey() {
        return null;
    }

    private final SprintLongDifficultSentenceViewModel getViewModel() {
        return null;
    }

    private final void goDescriptionPage(boolean z) {
    }

    static /* synthetic */ void goDescriptionPage$default(EnsprintNewLongDifficultSentenceQuestionActivity ensprintNewLongDifficultSentenceQuestionActivity, boolean z, int i, Object obj) {
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m487initObserve$lambda-1(EnsprintNewLongDifficultSentenceQuestionActivity ensprintNewLongDifficultSentenceQuestionActivity, SprintUpdateReturnBean sprintUpdateReturnBean) {
    }

    private final void initQuestion() {
    }

    /* renamed from: initView$lambda-4$lambda-2 */
    private static final boolean m488initView$lambda-4$lambda-2(EnsprintNewLongDifficultSentenceQuestionActivity ensprintNewLongDifficultSentenceQuestionActivity, View view, MotionEvent motionEvent) {
        return false;
    }

    private final void setBtnSubmitEnable(boolean z) {
    }

    private final void showErrorTips(int i, int i2) {
    }

    private final void showTipShow() {
    }

    private final void submit() {
    }

    private final void tipShow(StarState starState, int i, int i2) {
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

    @NotNull
    public final TimingObserver getErrortimingObserver() {
        return null;
    }

    @NotNull
    public final String getFIRST_NEW_LONG_SENTENCE_MMKV_KEY() {
        return null;
    }

    public final boolean getFirstNewLongSentence() {
        return false;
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

    @SuppressLint({"ClickableViewAccessibility"})
    public void initView() {
    }

    protected void onDestroy() {
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    protected void onRestart() {
    }

    protected void onResume() {
    }

    protected void onStart() {
    }

    public final void setFirstNewLongSentence() {
    }

    public final void setStartTime() {
    }

    public final void stopTimer() {
    }
}