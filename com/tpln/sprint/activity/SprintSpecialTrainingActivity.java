package com.tpln.sprint.activity;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.question.callback.OnFinishQuestionCallback;
import com.tpln.question.entity.ExamPaperEntity;
import com.tpln.question.entity.ExplanationItemEntity;
import com.tpln.question.entity.QuestionEntity;
import com.tpln.question.entity.QuestionTrainingEntity;
import com.tpln.question.entity.StuAnswer;
import com.tpln.question.view.drag.DragQuestionView;
import com.tpln.sprint.databinding.SprintSpecialTrainingActivityLayoutBinding;
import com.tpln.view.doublescrolllist.DoubleScrollListItemEntity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\bH\u0002J\b\u0010\u0014\u001a\u00020\u0011H\u0003J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\n\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0016J\b\u0010\u001d\u001a\u00020\u0011H\u0016J\b\u0010\u001e\u001a\u00020\u0011H\u0002J\b\u0010\u001f\u001a\u00020\u0011H\u0016J\b\u0010 \u001a\u00020\bH\u0002J\b\u0010!\u001a\u00020\bH\u0016J\u0014\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0#H\u0002J\b\u0010&\u001a\u00020\u0011H\u0016J\u0012\u0010'\u001a\u00020\u00112\b\u0010(\u001a\u0004\u0018\u00010\u0018H\u0002J\u0010\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\u0011H\u0016J\b\u0010-\u001a\u00020\u0011H\u0016J\b\u0010.\u001a\u00020\u0011H\u0014J\b\u0010/\u001a\u00020\u0011H\u0016J\u0012\u00100\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u000102H\u0016J<\u00103\u001a6\u0012\u0004\u0012\u00020%\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180$0#04j\u001a\u0012\u0004\u0012\u00020%\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180$0#`5H\u0002J\u001c\u00106\u001a\u00020\u00112\b\u00107\u001a\u0004\u0018\u0001082\b\b\u0002\u00109\u001a\u00020\u001bH\u0002J%\u0010:\u001a\u00020\u00112\n\b\u0002\u0010;\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0002\u0010=J\b\u0010>\u001a\u00020\u0011H\u0002J\b\u0010?\u001a\u00020\u0011H\u0002J\b\u0010@\u001a\u00020\u0011H\u0016J\"\u0010A\u001a\u00020\u00112\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010C2\b\b\u0002\u0010D\u001a\u00020\u001bH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/tpln/sprint/activity/SprintSpecialTrainingActivity;", "Lcom/tpln/sprint/activity/SprintSpecialTrainingBaseActivity;", "Lcom/tpln/sprint/databinding/SprintSpecialTrainingActivityLayoutBinding;", "Lcom/tpln/question/callback/OnFinishQuestionCallback;", "()V", "dragview", "Lcom/tpln/question/view/drag/DragQuestionView;", "isAllRight", "", "isFinishAnswer", "isFinishMark", "isMarkRight", "questionTrainingEntity", "Lcom/tpln/question/entity/QuestionTrainingEntity;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "calculateMenuPosition", "", "changeNextQuestion", "isNext", "changeProgressBtnStatus", "getComprehensionExamPaperEntity", "Lcom/tpln/question/entity/ExamPaperEntity;", "getCurrentQuestionData", "Lcom/tpln/question/entity/QuestionEntity;", "getDefaultQuestionData", "getLayoutId", "", "initData", "initObserve", "initQuestionData", "initView", "isSkill", "isUploadTime", "leftChooseMenu", "", "Lcom/tpln/view/doublescrolllist/DoubleScrollListItemEntity;", "", "limitTime", "lookForDetail", "questionEntity", "onAnswerCallback", "answer", "Lcom/tpln/question/entity/StuAnswer;", "onBackClick", "onBackPressed", "onDestroy", "onRightClick", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "rightChooseMenu", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "showMenuContent", "explanation", "Lcom/tpln/question/entity/ExplanationItemEntity;", "type", "showProgressTitle", "segment", "segmentSequence", "(Ljava/lang/String;Ljava/lang/Integer;)V", "submitAnswer", "submitMarkData", "timeOver", "updateQuestionData", "list", "", "offset", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "专项训练", path = "/sprint/specialTraining")
/* compiled from: SprintSpecialTrainingActivity.kt */
public final class SprintSpecialTrainingActivity extends SprintSpecialTrainingBaseActivity<SprintSpecialTrainingActivityLayoutBinding> implements OnFinishQuestionCallback {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private DragQuestionView dragview;
    private boolean isAllRight;
    private boolean isFinishAnswer;
    private boolean isFinishMark;
    private boolean isMarkRight;
    @Nullable
    private QuestionTrainingEntity questionTrainingEntity;

    public static final /* synthetic */ void access$changeNextQuestion(SprintSpecialTrainingActivity sprintSpecialTrainingActivity, boolean z) {
    }

    public static final /* synthetic */ void access$initQuestionData(SprintSpecialTrainingActivity sprintSpecialTrainingActivity) {
    }

    public static final /* synthetic */ void access$lookForDetail(SprintSpecialTrainingActivity sprintSpecialTrainingActivity, QuestionEntity questionEntity) {
    }

    public static final /* synthetic */ void access$showProgressTitle(SprintSpecialTrainingActivity sprintSpecialTrainingActivity, String str, Integer num) {
    }

    public static final /* synthetic */ void access$submitAnswer(SprintSpecialTrainingActivity sprintSpecialTrainingActivity) {
    }

    public static final /* synthetic */ void access$submitMarkData(SprintSpecialTrainingActivity sprintSpecialTrainingActivity) {
    }

    private final void changeNextQuestion(boolean z) {
    }

    @SuppressLint({"SetTextI18n"})
    private final void changeProgressBtnStatus() {
    }

    private final ExamPaperEntity getComprehensionExamPaperEntity() {
        return null;
    }

    private final QuestionEntity getCurrentQuestionData() {
        return null;
    }

    private final void initQuestionData() {
    }

    private final boolean isSkill() {
        return false;
    }

    private final List<DoubleScrollListItemEntity<String>> leftChooseMenu() {
        return null;
    }

    private final void lookForDetail(QuestionEntity questionEntity) {
    }

    private final HashMap<String, List<DoubleScrollListItemEntity<QuestionEntity>>> rightChooseMenu() {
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
    private final void showMenuContent(com.tpln.question.entity.ExplanationItemEntity r18, int r19) {
        /*
        r17 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.SprintSpecialTrainingActivity.showMenuContent(com.tpln.question.entity.ExplanationItemEntity, int):void");
    }

    static /* synthetic */ void showMenuContent$default(SprintSpecialTrainingActivity sprintSpecialTrainingActivity, ExplanationItemEntity explanationItemEntity, int i, int i2, Object obj) {
    }

    @SuppressLint({"SetTextI18n"})
    private final void showProgressTitle(String str, Integer num) {
    }

    static /* synthetic */ void showProgressTitle$default(SprintSpecialTrainingActivity sprintSpecialTrainingActivity, String str, Integer num, int i, Object obj) {
    }

    private final void submitAnswer() {
    }

    private final void submitMarkData() {
    }

    private final void updateQuestionData(List<ExamPaperEntity> list, int i) {
    }

    static /* synthetic */ void updateQuestionData$default(SprintSpecialTrainingActivity sprintSpecialTrainingActivity, List list, int i, int i2, Object obj) {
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

    public void calculateMenuPosition() {
    }

    @Nullable
    public QuestionEntity getDefaultQuestionData() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public boolean isUploadTime() {
        return false;
    }

    public void limitTime() {
    }

    public void onAnswerCallback(@NotNull StuAnswer stuAnswer) {
    }

    public void onBackClick() {
    }

    public void onBackPressed() {
    }

    protected void onDestroy() {
    }

    public void onRightClick() {
    }

    public boolean onTouchEvent(@Nullable MotionEvent motionEvent) {
        return false;
    }

    public void timeOver() {
    }
}