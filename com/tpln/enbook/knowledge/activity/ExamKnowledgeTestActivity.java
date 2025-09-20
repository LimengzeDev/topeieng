package com.tpln.enbook.knowledge.activity;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.enbook.databinding.EnbookActivityExamTestBinding;
import com.tpln.enbook.knowledge.adapter.ExamTestAdapter2;
import com.tpln.enbook.knowledge.adapter.ExamTestFragmentAdapter;
import com.tpln.enbook.knowledge.bean.ExamTestModel1;
import com.tpln.enbook.knowledge.bean.ExamTestModel1.ExerciseListBean;
import com.tpln.enbook.knowledge.dialog.SentenceHintDialog;
import com.tpln.enbook.knowledge.fragment.ExamTestTabFragment;
import com.tpln.enbook.knowledge.helper.DefaultItemTouchHelper;
import com.tpln.enbook.readBook.EnBookViewModel;
import com.tpln.enbook.readBook.dialog.DialogInterface;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"SimpleDateFormat", "SetTextI18n"})
@Route(name = "知识详情习题", path = "/enbook/examknowledgetest")
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b*\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010;\u001a\u00020\u0005H\u0002J\u0010\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0010H\u0002J\u0010\u0010?\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0010H\u0002J\n\u0010@\u001a\u0004\u0018\u00010AH\u0016J\u0006\u0010B\u001a\u00020=J\b\u0010C\u001a\u00020\u000bH\u0016J\b\u0010D\u001a\u00020\u000bH\u0003J\u0010\u0010E\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0010H\u0002J\u0010\u0010F\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0010H\u0002J\b\u0010G\u001a\u00020=H\u0016J\u0010\u0010H\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0010H\u0002J\u0010\u0010I\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0010H\u0002J\b\u0010J\u001a\u00020=H\u0016J\b\u0010K\u001a\u00020=H\u0016J\u0012\u0010L\u001a\u0004\u0018\u00010\u001b2\u0006\u0010M\u001a\u00020\u000bH\u0002J\u0012\u0010N\u001a\u0004\u0018\u00010\u001b2\u0006\u0010M\u001a\u00020\u000bH\u0002J\b\u0010O\u001a\u00020=H\u0016J\b\u0010P\u001a\u00020=H\u0014J\b\u0010Q\u001a\u00020=H\u0014J\b\u0010R\u001a\u00020=H\u0014J\b\u0010S\u001a\u00020=H\u0002J\b\u0010T\u001a\u00020=H\u0003J\u0010\u0010U\u001a\u00020=2\u0006\u0010V\u001a\u00020\u0005H\u0002J\u0016\u0010W\u001a\u00020=2\u0006\u0010X\u001a\u00020\u00052\u0006\u0010Y\u001a\u00020\u001eJ\u0016\u0010Z\u001a\u00020=2\u0006\u0010X\u001a\u00020\u00052\u0006\u0010Y\u001a\u00020\u001eJ\b\u0010[\u001a\u00020=H\u0002J\b\u0010\\\u001a\u00020=H\u0002J\u0010\u0010]\u001a\u00020=2\u0006\u0010V\u001a\u00020\u0005H\u0002J\b\u0010^\u001a\u00020=H\u0002J2\u0010_\u001a\u00020=2\u0006\u0010`\u001a\u00020\u000b2\u0006\u0010a\u001a\u00020\u000b2\u0006\u0010b\u001a\u00020\u000b2\u0006\u0010c\u001a\u00020\u001e2\b\u0010d\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010e\u001a\u00020=H\u0002J\b\u00103\u001a\u00020=H\u0002J\b\u0010f\u001a\u00020=H\u0002J\b\u0010g\u001a\u00020=H\u0002J(\u0010h\u001a\u00020=2\u0006\u0010i\u001a\u00020\u001b2\u0006\u0010M\u001a\u00020\u000b2\u0006\u0010j\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\nX\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u000e¢\u0006\u0002\n\u0000R\u001e\u0010'\u001a\u0012\u0012\u0004\u0012\u00020(0\u0015j\b\u0012\u0004\u0012\u00020(`\u0017X\u000e¢\u0006\u0002\n\u0000R\u001e\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0015j\b\u0012\u0004\u0012\u00020\u000b`\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006k"}, d2 = {"Lcom/tpln/enbook/knowledge/activity/ExamKnowledgeTestActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/enbook/databinding/EnbookActivityExamTestBinding;", "()V", "TAG", "", "bookBranch", "bookID", "bookLevel", "choiseList", "", "", "examKind", "examTestAdapter2", "Lcom/tpln/enbook/knowledge/adapter/ExamTestAdapter2;", "examTestModel1", "Lcom/tpln/enbook/knowledge/bean/ExamTestModel1;", "exerciseKind", "exerciseList", "Lcom/tpln/enbook/knowledge/bean/ExamTestModel1$ExerciseListBean;", "fragments", "Ljava/util/ArrayList;", "Lcom/tpln/enbook/knowledge/fragment/ExamTestTabFragment;", "Lkotlin/collections/ArrayList;", "handler_wl", "Landroid/os/Handler;", "headerView", "Landroid/view/View;", "isOptional", "isShowAnalyze", "", "itemTouchHelper", "Lcom/tpln/enbook/knowledge/helper/DefaultItemTouchHelper;", "mSentenceHintDialog", "Lcom/tpln/enbook/knowledge/dialog/SentenceHintDialog;", "mViewModel", "Lcom/tpln/enbook/readBook/EnBookViewModel;", "personalFragmentAdapter", "Lcom/tpln/enbook/knowledge/adapter/ExamTestFragmentAdapter;", "questionIDs", "", "rightAnswers", "rightNum", "sdf", "Ljava/text/SimpleDateFormat;", "studentTaskBookID", "studentTaskID", "task", "Ljava/util/TimerTask;", "testID", "time", "timeCast", "timer", "Ljava/util/Timer;", "totalCastTime", "totalTime", "tvTestContentAnalyze", "Landroid/widget/TextView;", "tvTestCountText", "AnalyzeAnswer", "bindData", "", "model", "bindKnowledgeData", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "firstInit", "getLayoutId", "getStatusBarHeight", "initAdapter1", "initAdapter2", "initData", "initHeader", "initKnowledgeHeader", "initObserve", "initView", "makePaixuTabView", "position", "makeTabView", "onBackPressed", "onDestroy", "onPause", "onResume", "requestMeasure", "showAnalyzeResult", "showData", "test", "showDialogOne", "typeName", "isDismissDialog", "showDialogTwo", "showError", "showExitDialog", "showKnowledgeData", "showNone", "showResultDialog", "goldNum", "rightRate", "passCondition", "nextPart", "nextPartName", "stopTimer", "toGetTestInfo", "toUpdate", "updateTabView", "view", "choiseID", "enbook_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: ExamKnowledgeTestActivity.kt */
public final class ExamKnowledgeTestActivity extends UiStateActivity<EnbookActivityExamTestBinding> {
    @NotNull
    private final String TAG;
    @Nullable
    private String bookBranch;
    @Nullable
    private String bookID;
    @Nullable
    private String bookLevel;
    @NotNull
    private final List<Integer> choiseList;
    private int examKind;
    @Nullable
    private ExamTestAdapter2 examTestAdapter2;
    @Nullable
    private ExamTestModel1 examTestModel1;
    private int exerciseKind;
    @NotNull
    private List<ExerciseListBean> exerciseList;
    @NotNull
    private ArrayList<ExamTestTabFragment> fragments;
    @NotNull
    private Handler handler_wl;
    @Nullable
    private View headerView;
    private int isOptional;
    private boolean isShowAnalyze;
    @Nullable
    private DefaultItemTouchHelper itemTouchHelper;
    @Nullable
    private SentenceHintDialog mSentenceHintDialog;
    @Nullable
    private EnBookViewModel mViewModel;
    @Nullable
    private ExamTestFragmentAdapter personalFragmentAdapter;
    @NotNull
    private ArrayList<Long> questionIDs;
    @NotNull
    private ArrayList<Integer> rightAnswers;
    private int rightNum;
    @Nullable
    private SimpleDateFormat sdf;
    @Nullable
    private String studentTaskBookID;
    @Nullable
    private String studentTaskID;
    @Nullable
    private TimerTask task;
    @Nullable
    private String testID;
    private int time;
    @Nullable
    private String timeCast;
    @Nullable
    private Timer timer;
    private int totalCastTime;
    private int totalTime;
    @Nullable
    private TextView tvTestContentAnalyze;
    @Nullable
    private String tvTestCountText;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0002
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
    private final java.util.List AnalyzeAnswer() {
        /*
        r12 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.knowledge.activity.ExamKnowledgeTestActivity.AnalyzeAnswer():java.util.List");
    }

    public static /* synthetic */ void a(ExamKnowledgeTestActivity examKnowledgeTestActivity) {
    }

    public static final /* synthetic */ void access$setSdf$p(ExamKnowledgeTestActivity examKnowledgeTestActivity, SimpleDateFormat simpleDateFormat) {
    }

    public static final /* synthetic */ void access$setTime$p(ExamKnowledgeTestActivity examKnowledgeTestActivity, int i) {
    }

    public static final /* synthetic */ void access$showAnalyzeResult(ExamKnowledgeTestActivity examKnowledgeTestActivity) {
    }

    public static final /* synthetic */ void access$showExitDialog(ExamKnowledgeTestActivity examKnowledgeTestActivity) {
    }

    public static final /* synthetic */ void access$timeCast(ExamKnowledgeTestActivity examKnowledgeTestActivity) {
    }

    public static final /* synthetic */ void access$toUpdate(ExamKnowledgeTestActivity examKnowledgeTestActivity) {
    }

    public static final /* synthetic */ void access$updateTabView(ExamKnowledgeTestActivity examKnowledgeTestActivity, View view, int i, int i2, boolean z) {
    }

    public static /* synthetic */ void b(ExamKnowledgeTestActivity examKnowledgeTestActivity, Object obj, DialogInterface dialogInterface) {
    }

    private final void bindData(ExamTestModel1 examTestModel1) {
    }

    private final void bindKnowledgeData(ExamTestModel1 examTestModel1) {
    }

    public static /* synthetic */ void c(ExamKnowledgeTestActivity examKnowledgeTestActivity, Result result) {
    }

    public static /* synthetic */ void d(Object obj, DialogInterface dialogInterface) {
    }

    public static /* synthetic */ void e(ExamKnowledgeTestActivity examKnowledgeTestActivity, Result result) {
    }

    public static /* synthetic */ void f(Object obj, DialogInterface dialogInterface) {
    }

    public static /* synthetic */ void g(ExamKnowledgeTestActivity examKnowledgeTestActivity) {
    }

    @SuppressLint({"InternalInsetResource"})
    private final int getStatusBarHeight() {
        return 0;
    }

    public static /* synthetic */ void h(ExamKnowledgeTestActivity examKnowledgeTestActivity, Object obj, DialogInterface dialogInterface) {
    }

    private final void initAdapter1(ExamTestModel1 examTestModel1) {
    }

    private final void initAdapter2(ExamTestModel1 examTestModel1) {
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
    private final void initHeader(com.tpln.enbook.knowledge.bean.ExamTestModel1 r23) {
        /*
        r22 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.knowledge.activity.ExamKnowledgeTestActivity.initHeader(com.tpln.enbook.knowledge.bean.ExamTestModel1):void");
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
    private final void initKnowledgeHeader(com.tpln.enbook.knowledge.bean.ExamTestModel1 r22) {
        /*
        r21 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.knowledge.activity.ExamKnowledgeTestActivity.initKnowledgeHeader(com.tpln.enbook.knowledge.bean.ExamTestModel1):void");
    }

    /* renamed from: initObserve$lambda-5 */
    private static final void m219initObserve$lambda-5(ExamKnowledgeTestActivity examKnowledgeTestActivity, Result result) {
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
    /* renamed from: initObserve$lambda-7 */
    private static final void m220initObserve$lambda-7(com.tpln.enbook.knowledge.activity.ExamKnowledgeTestActivity r9, com.tpln.network.entity.Result r10) {
        /*
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.knowledge.activity.ExamKnowledgeTestActivity.initObserve$lambda-7(com.tpln.enbook.knowledge.activity.ExamKnowledgeTestActivity, com.tpln.network.entity.Result):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:3:0x0002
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
    private final android.view.View makePaixuTabView(int r7) {
        /*
        r6 = this;
        r0 = 0;
        return r0;	 Catch:{ Exception -> 0x0013 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.knowledge.activity.ExamKnowledgeTestActivity.makePaixuTabView(int):android.view.View");
    }

    private final View makeTabView(int i) {
        return null;
    }

    private final void requestMeasure() {
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void showAnalyzeResult() {
    }

    /* renamed from: showAnalyzeResult$lambda-20 */
    private static final void m221showAnalyzeResult$lambda-20(ExamKnowledgeTestActivity examKnowledgeTestActivity) {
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
    /* renamed from: showAnalyzeResult$lambda-20$lambda-19 */
    private static final void m222showAnalyzeResult$lambda-20$lambda-19(com.tpln.enbook.knowledge.activity.ExamKnowledgeTestActivity r2) {
        /*
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.knowledge.activity.ExamKnowledgeTestActivity.showAnalyzeResult$lambda-20$lambda-19(com.tpln.enbook.knowledge.activity.ExamKnowledgeTestActivity):void");
    }

    private final void showData(String str) {
    }

    private final void showError() {
    }

    private final void showExitDialog() {
    }

    /* renamed from: showExitDialog$lambda-24 */
    private static final void m223showExitDialog$lambda-24(Object obj, DialogInterface dialogInterface) {
    }

    /* renamed from: showExitDialog$lambda-25 */
    private static final void m224showExitDialog$lambda-25(ExamKnowledgeTestActivity examKnowledgeTestActivity, Object obj, DialogInterface dialogInterface) {
    }

    /* renamed from: showExitDialog$lambda-26 */
    private static final void m225showExitDialog$lambda-26(Object obj, DialogInterface dialogInterface) {
    }

    /* renamed from: showExitDialog$lambda-27 */
    private static final void m226showExitDialog$lambda-27(ExamKnowledgeTestActivity examKnowledgeTestActivity, Object obj, DialogInterface dialogInterface) {
    }

    private final void showKnowledgeData(String str) {
    }

    private final void showNone() {
    }

    private final void showResultDialog(int i, int i2, int i3, boolean z, String str) {
    }

    private final void stopTimer() {
    }

    private final void timeCast() {
    }

    private final void toGetTestInfo() {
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
    private final void toUpdate() {
        /*
        r7 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.knowledge.activity.ExamKnowledgeTestActivity.toUpdate():void");
    }

    private final void updateTabView(View view, int i, int i2, boolean z) {
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    public final void firstInit() {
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

    public void onBackPressed() {
    }

    protected void onDestroy() {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    public final void showDialogOne(@NotNull String str, boolean z) {
    }

    public final void showDialogTwo(@NotNull String str, boolean z) {
    }
}