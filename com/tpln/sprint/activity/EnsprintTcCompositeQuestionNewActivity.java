package com.tpln.sprint.activity;

import android.annotation.SuppressLint;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.LexiconProvider;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.question.callback.OnFinishQuestionCallback;
import com.tpln.question.entity.QuestionEntity;
import com.tpln.question.entity.StuAnswer;
import com.tpln.sprint.bean.SprintITAnswerErrorNewBean;
import com.tpln.sprint.bean.SprintITAnswerNewBean;
import com.tpln.sprint.bean.SprintITResultNewBean;
import com.tpln.sprint.bean.SprintShowAnswerCouresBean;
import com.tpln.sprint.databinding.EnsprintActivityCompsiteQuestionNewBinding;
import com.tpln.sprint.view.SprintBottomButtonView.ButtonFunctionType;
import com.tpln.sprint.viewmodel.SprintQuestionViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref.BooleanRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "新冲刺综合训练答题", path = "/sprint/tcnewcompsoiteQuestion")
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001^B\u0005¢\u0006\u0002\u0010\u0004J\b\u00108\u001a\u00020 H\u0002J\b\u00109\u001a\u00020:H\u0016J\u001a\u0010;\u001a\u00020 2\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010<\u001a\u00020=H\u0002J\u0010\u0010>\u001a\u00020 2\u0006\u0010?\u001a\u00020,H\u0002J\b\u0010@\u001a\u00020\u0006H\u0016J\b\u0010A\u001a\u00020/H\u0002J\b\u0010B\u001a\u00020 H\u0016J\b\u0010C\u001a\u00020 H\u0016J\b\u0010D\u001a\u00020 H\u0017J\u0012\u0010E\u001a\u00020 2\b\b\u0002\u0010F\u001a\u00020\u0012H\u0002J\b\u0010G\u001a\u00020 H\u0002J\b\u0010H\u001a\u00020 H\u0002J\b\u0010I\u001a\u00020 H\u0016J\b\u0010J\u001a\u00020\u0012H\u0002J\b\u0010K\u001a\u00020\u0012H\u0002J\u0010\u0010L\u001a\u00020 2\u0006\u0010M\u001a\u00020NH\u0016J\b\u0010O\u001a\u00020 H\u0014J\u0006\u0010P\u001a\u00020 J\u001a\u0010Q\u001a\u00020\u00122\u0006\u0010R\u001a\u00020\u00062\b\u0010S\u001a\u0004\u0018\u00010TH\u0016J\b\u0010U\u001a\u00020 H\u0014J\b\u0010V\u001a\u00020 H\u0014J\b\u0010W\u001a\u00020 H\u0014J\b\u0010X\u001a\u00020 H\u0014J\u0012\u0010Y\u001a\u00020\u00122\b\u0010S\u001a\u0004\u0018\u00010ZH\u0016J\u0006\u0010[\u001a\u00020 J\u0006\u0010\\\u001a\u00020 J\b\u0010]\u001a\u00020 H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0016j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\u0017X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\nX\u000e¢\u0006\u0002\n\u0000R&\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020/X\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020/X\u000e¢\u0006\u0002\n\u0000R\u001b\u00102\u001a\u0002038BX\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b4\u00105¨\u0006_"}, d2 = {"Lcom/tpln/sprint/activity/EnsprintTcCompositeQuestionNewActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/EnsprintActivityCompsiteQuestionNewBinding;", "Lcom/tpln/question/callback/OnFinishQuestionCallback;", "()V", "compCourseStatus", "", "compMasterCourseId", "", "compShowList", "", "Lcom/tpln/sprint/bean/SprintShowAnswerCouresBean;", "currencAnswer", "Lcom/tpln/sprint/bean/SprintITAnswerNewBean;", "dataPath", "defaultSelectIndex", "errorQuestionFinish", "isErrorQuestion", "", "isQuestionOnlyOne", "isShowDialog", "learnList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "lexiconProvider", "Lcom/tpln/core/router/provider/LexiconProvider;", "misAnalysis", "oldAnswerList", "Lcom/tpln/sprint/bean/SprintITAnswerErrorNewBean;", "onClickListener", "Lkotlin/Function1;", "Lcom/tpln/sprint/view/SprintBottomButtonView$ButtonFunctionType;", "", "getOnClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnClickListener", "(Lkotlin/jvm/functions/Function1;)V", "pushRecommendInfoId", "questionData", "Lcom/tpln/question/entity/QuestionEntity;", "questionDataJson", "questionMode", "questionType", "resultBean", "Lcom/tpln/sprint/bean/SprintITResultNewBean;", "studentQuestionErrorInfoId", "time", "", "totalTime", "usedTime", "viewModel", "Lcom/tpln/sprint/viewmodel/SprintQuestionViewModel;", "getViewModel", "()Lcom/tpln/sprint/viewmodel/SprintQuestionViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "back", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "contentBackfilling", "delQuestionItemEntity", "Lcom/tpln/question/entity/QuestionItemEntity;", "dealSubmitResult", "result", "getLayoutId", "getSeentenceQuestionTime", "initArgus", "initData", "initObserve", "initQuestion", "isAnalysis", "initQuestionData", "initUploadData", "initView", "isAllRight", "isErrorQuestionOk", "onAnswerCallback", "answer", "Lcom/tpln/question/entity/StuAnswer;", "onDestroy", "onGlobalLayoutListener", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onPause", "onResume", "onStart", "onStop", "onTouchEvent", "Landroid/view/MotionEvent;", "setStartTime", "stopTimer", "subDate", "AnswerMode", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: EnsprintTcCompositeQuestionNewActivity.kt */
public final class EnsprintTcCompositeQuestionNewActivity extends UiStateActivity<EnsprintActivityCompsiteQuestionNewBinding> implements OnFinishQuestionCallback {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private int compCourseStatus;
    @NotNull
    private String compMasterCourseId;
    @NotNull
    private List<SprintShowAnswerCouresBean> compShowList;
    @NotNull
    private List<SprintITAnswerNewBean> currencAnswer;
    @NotNull
    private String dataPath;
    private int defaultSelectIndex;
    private int errorQuestionFinish;
    private boolean isErrorQuestion;
    private boolean isQuestionOnlyOne;
    private boolean isShowDialog;
    @Nullable
    private ArrayList<String> learnList;
    @Nullable
    private LexiconProvider lexiconProvider;
    private boolean misAnalysis;
    @NotNull
    private List<SprintITAnswerErrorNewBean> oldAnswerList;
    @NotNull
    private Function1<? super ButtonFunctionType, Unit> onClickListener;
    @NotNull
    private String pushRecommendInfoId;
    @Nullable
    private QuestionEntity questionData;
    @NotNull
    private String questionDataJson;
    private int questionMode;
    private int questionType;
    @Nullable
    private SprintITResultNewBean resultBean;
    @NotNull
    private String studentQuestionErrorInfoId;
    private long time;
    private long totalTime;
    private long usedTime;
    @NotNull
    private final Lazy viewModel$delegate;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/tpln/sprint/activity/EnsprintTcCompositeQuestionNewActivity$AnswerMode;", "", "type", "", "(Ljava/lang/String;II)V", "getType", "()I", "VIEW_PARSING", "REDO_MISTAKES", "ANSWER_SUBMIT", "ANSWER_RESULTS", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: EnsprintTcCompositeQuestionNewActivity.kt */
    public enum AnswerMode {
        VIEW_PARSING(2),
        REDO_MISTAKES(3),
        ANSWER_SUBMIT(1),
        ANSWER_RESULTS(4);
        
        private final int type;

        private AnswerMode(int i) {
            this.type = i;
        }

        public final int getType() {
            return this.type;
        }
    }

    public static /* synthetic */ void a(EnsprintTcCompositeQuestionNewActivity ensprintTcCompositeQuestionNewActivity, SprintITResultNewBean sprintITResultNewBean) {
    }

    public static final /* synthetic */ void access$back(EnsprintTcCompositeQuestionNewActivity ensprintTcCompositeQuestionNewActivity) {
    }

    public static final /* synthetic */ void access$initUploadData(EnsprintTcCompositeQuestionNewActivity ensprintTcCompositeQuestionNewActivity) {
    }

    public static final /* synthetic */ void access$setQuestionMode$p(EnsprintTcCompositeQuestionNewActivity ensprintTcCompositeQuestionNewActivity, int i) {
    }

    public static final /* synthetic */ void access$setShowDialog$p(EnsprintTcCompositeQuestionNewActivity ensprintTcCompositeQuestionNewActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setTime$p(EnsprintTcCompositeQuestionNewActivity ensprintTcCompositeQuestionNewActivity, long j) {
    }

    public static final /* synthetic */ void access$setTotalTime$p(EnsprintTcCompositeQuestionNewActivity ensprintTcCompositeQuestionNewActivity, long j) {
    }

    public static final /* synthetic */ void access$subDate(EnsprintTcCompositeQuestionNewActivity ensprintTcCompositeQuestionNewActivity) {
    }

    public static /* synthetic */ void b(View view, EnsprintTcCompositeQuestionNewActivity ensprintTcCompositeQuestionNewActivity, BooleanRef booleanRef) {
    }

    private final void back() {
    }

    public static /* synthetic */ void c(EnsprintTcCompositeQuestionNewActivity ensprintTcCompositeQuestionNewActivity, SprintITResultNewBean sprintITResultNewBean) {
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
    private final void contentBackfilling(com.tpln.question.entity.QuestionEntity r18, com.tpln.question.entity.QuestionItemEntity r19) {
        /*
        r17 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.EnsprintTcCompositeQuestionNewActivity.contentBackfilling(com.tpln.question.entity.QuestionEntity, com.tpln.question.entity.QuestionItemEntity):void");
    }

    private final void dealSubmitResult(SprintITResultNewBean sprintITResultNewBean) {
    }

    private final long getSeentenceQuestionTime() {
        return 0;
    }

    private final SprintQuestionViewModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-18 */
    private static final void m496initObserve$lambda-18(EnsprintTcCompositeQuestionNewActivity ensprintTcCompositeQuestionNewActivity, SprintITResultNewBean sprintITResultNewBean) {
    }

    /* renamed from: initObserve$lambda-19 */
    private static final void m497initObserve$lambda-19(EnsprintTcCompositeQuestionNewActivity ensprintTcCompositeQuestionNewActivity, SprintITResultNewBean sprintITResultNewBean) {
    }

    private final void initQuestion(boolean z) {
    }

    static /* synthetic */ void initQuestion$default(EnsprintTcCompositeQuestionNewActivity ensprintTcCompositeQuestionNewActivity, boolean z, int i, Object obj) {
    }

    private final void initQuestionData() {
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
    private final void initUploadData() {
        /*
        r14 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.EnsprintTcCompositeQuestionNewActivity.initUploadData():void");
    }

    private final boolean isAllRight() {
        return false;
    }

    private final boolean isErrorQuestionOk() {
        return false;
    }

    /* renamed from: onGlobalLayoutListener$lambda-0 */
    private static final void m498onGlobalLayoutListener$lambda-0(View view, EnsprintTcCompositeQuestionNewActivity ensprintTcCompositeQuestionNewActivity, BooleanRef booleanRef) {
    }

    private final void subDate() {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @NotNull
    public final Function1<ButtonFunctionType, Unit> getOnClickListener() {
        return null;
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
    public void initArgus() {
        /*
        r6 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.EnsprintTcCompositeQuestionNewActivity.initArgus():void");
    }

    public void initData() {
    }

    @SuppressLint({"StringFormatInvalid"})
    public void initObserve() {
    }

    public void initView() {
    }

    public void onAnswerCallback(@NotNull StuAnswer stuAnswer) {
    }

    protected void onDestroy() {
    }

    public final void onGlobalLayoutListener() {
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    protected void onStart() {
    }

    protected void onStop() {
    }

    public boolean onTouchEvent(@Nullable MotionEvent motionEvent) {
        return false;
    }

    public final void setOnClickListener(@NotNull Function1<? super ButtonFunctionType, Unit> function1) {
    }

    public final void setStartTime() {
    }

    public final void stopTimer() {
    }
}