package com.tpln.sprint.activity;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.LexiconProvider;
import com.tpln.core.utils.ScreenStatusListener;
import com.tpln.core.utils.timing.TimingObserver;
import com.tpln.exam.listening.main.ListeningMainViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.sprint.bean.CompList;
import com.tpln.sprint.bean.CurrentStageBean;
import com.tpln.sprint.bean.FunctionList;
import com.tpln.sprint.bean.GrammarInfo;
import com.tpln.sprint.bean.GrammarStatusBean;
import com.tpln.sprint.bean.SprintSelectStageBean;
import com.tpln.sprint.bean.SprintTextbookInfo;
import com.tpln.sprint.bean.SprintUpdateReturnBean;
import com.tpln.sprint.bean.SprintnQuestionFeaturesListEntity;
import com.tpln.sprint.bean.StudentLevelBean;
import com.tpln.sprint.bean.TodayPushErrorInfo;
import com.tpln.sprint.bean.WordSetBean;
import com.tpln.sprint.databinding.SprintItupoItemGrammarBinding;
import com.tpln.sprint.databinding.SprintItupoItemReadWritingBinding;
import com.tpln.sprint.databinding.SprintItupoItemTrainingBinding;
import com.tpln.sprint.databinding.SprintMainActivityLayoutBinding;
import com.tpln.sprint.view.dialog.SprintGrammarGameInfoDialog;
import com.tpln.sprint.view.dialog.SprintLevelSelectionSchoolActivityDialog;
import com.tpln.sprint.view.dialog.SprintMainSelectErrDialog;
import com.tpln.sprint.view.dialog.SprintMainSelectTextBookDialog;
import com.tpln.sprint.view.dialog.SprintQuestionIntroduceDialog;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.dialog.LoadingDialog;
import com.tpln.webview.listener.WebViewListener;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010]\u001a\u00020^H\u0002J\b\u0010_\u001a\u00020^H\u0002J\b\u0010`\u001a\u00020aH\u0016J\u0012\u0010b\u001a\u00020^2\b\u0010c\u001a\u0004\u0018\u00010\u0006H\u0016J\u001c\u0010b\u001a\u00020^2\b\u0010c\u001a\u0004\u0018\u00010\u00062\b\u0010d\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010e\u001a\u00020^H\u0016J\b\u0010f\u001a\u00020\u000bH\u0016J\u0018\u0010g\u001a\u00020^2\u0006\u0010h\u001a\u00020i2\u0006\u0010j\u001a\u00020\bH\u0003J\u001a\u0010k\u001a\u0004\u0018\u00010l2\u0006\u0010m\u001a\u00020\b2\u0006\u0010n\u001a\u00020\u000bH\u0002J\b\u0010o\u001a\u00020$H\u0002J \u0010p\u001a\u00020^2\u0006\u0010q\u001a\u00020\u00062\u0006\u0010r\u001a\u00020\u000b2\u0006\u0010s\u001a\u00020\u000bH\u0002J\b\u0010t\u001a\u00020^H\u0016J\b\u0010u\u001a\u00020^H\u0016J\u0016\u0010v\u001a\u00020^2\f\u0010w\u001a\b\u0012\u0004\u0012\u0002080xH\u0002J\u001c\u0010y\u001a\u00020^2\b\b\u0002\u0010z\u001a\u00020\u00062\b\b\u0002\u0010{\u001a\u00020\bH\u0002J\b\u0010|\u001a\u00020^H\u0016J\u0010\u0010}\u001a\u00020^2\u0006\u0010h\u001a\u00020iH\u0002J\b\u0010~\u001a\u00020^H\u0016J\u0010\u0010\u001a\u00020^2\u0006\u0010\u001a\u00020\bH\u0016J\u0018\u0010\u0001\u001a\u00020^2\r\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020N0xH\u0002J\t\u0010\u0001\u001a\u00020^H\u0014J\u001e\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020\u000b2\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0016J\u0014\u0010\u0001\u001a\u00020^2\t\u0010\u0001\u001a\u0004\u0018\u00010\u0006H\u0016J\u0014\u0010\u0001\u001a\u00020^2\t\u0010\u0001\u001a\u0004\u0018\u00010\u0006H\u0016J\u0014\u0010\u0001\u001a\u00020^2\t\u0010\u0001\u001a\u0004\u0018\u00010\u0006H\u0016J\t\u0010\u0001\u001a\u00020^H\u0014J\t\u0010\u0001\u001a\u00020^H\u0014J\u0012\u0010\u0001\u001a\u00020^2\u0007\u0010\u0001\u001a\u00020\u000bH\u0002J!\u0010\u0001\u001a\u00020^2\u0016\u0010\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0001H\u0002J \u0010\u0001\u001a\u00020\b2\n\u0010\u0001\u001a\u0005\u0018\u00010\u00012\t\u0010\u0001\u001a\u0004\u0018\u00010\u0006H\u0016J\u001a\u0010\u0001\u001a\u00020^2\t\u0010\u0001\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0003\u0010\u0001J\u001d\u0010\u0001\u001a\u00020^2\u0007\u0010\u0001\u001a\u00020$2\t\u0010\u0001\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0001\u001a\u00020^2\u0007\u0010\u0001\u001a\u00020LH\u0002J\t\u0010\u0001\u001a\u00020^H\u0002J\t\u0010\u0001\u001a\u00020^H\u0002J\t\u0010\u0001\u001a\u00020^H\u0002J\t\u0010\u0001\u001a\u00020\bH\u0002J\u0012\u0010 \u0001\u001a\u00020^2\t\u0010\u0001\u001a\u0004\u0018\u00010\u0006J\u0017\u0010¡\u0001\u001a\u00020^*\u00030¢\u00012\u0007\u0010£\u0001\u001a\u00020\bH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010\"\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020$X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010*\u001a\u00020+8BX\u0002¢\u0006\f\n\u0004\b.\u0010!\u001a\u0004\b,\u0010-R\u000e\u0010/\u001a\u00020$X\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R'\u00106\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u000209078BX\u0002¢\u0006\f\n\u0004\b<\u0010!\u001a\u0004\b:\u0010;R\u000e\u0010=\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010BX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010DX\u000e¢\u0006\u0002\n\u0000R'\u0010E\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020G078BX\u0002¢\u0006\f\n\u0004\bI\u0010!\u001a\u0004\bH\u0010;R\u000e\u0010J\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010LX\u000e¢\u0006\u0002\n\u0000R'\u0010M\u001a\u000e\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020O078BX\u0002¢\u0006\f\n\u0004\bQ\u0010!\u001a\u0004\bP\u0010;R\u000e\u0010R\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020TX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020$X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020$X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Z\u001a\u0004\u0018\u00010[X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000¨\u0006¤\u0001"}, d2 = {"Lcom/tpln/sprint/activity/SprintMainSchoolActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/SprintMainActivityLayoutBinding;", "Lcom/tpln/webview/listener/WebViewListener;", "()V", "SPRINT_COUNTDOWN_TIME_KEY", "", "canCuse", "", "closeTypesInfo", "compListSize", "", "currentStage", "currentUnitWordDataLearnAll", "dialogSpringGoalCount", "firstSettingWord", "grammarGameInfoDialog", "Lcom/tpln/sprint/view/dialog/SprintGrammarGameInfoDialog;", "highTarget", "indexAddresUrl", "isListOpenProduceInfo", "isOpenRealQuestion", "isOwnTextBook", "isSprintTrainingHintShowed", "isTimePause", "level", "lexiconProvider", "Lcom/tpln/core/router/provider/LexiconProvider;", "loadingDialog", "Lcom/tpln/view/dialog/LoadingDialog;", "getLoadingDialog", "()Lcom/tpln/view/dialog/LoadingDialog;", "loadingDialog$delegate", "Lkotlin/Lazy;", "lowTarget", "mPauseTime", "", "mTimeLimit", "mainSchoolDialog", "Lcom/tpln/sprint/view/dialog/SprintMainSelectTextBookDialog;", "mainSchoolErrDialog", "Lcom/tpln/sprint/view/dialog/SprintMainSelectErrDialog;", "mainViewModel", "Lcom/tpln/sprint/viewmodel/SprintMainViewModel;", "getMainViewModel", "()Lcom/tpln/sprint/viewmodel/SprintMainViewModel;", "mainViewModel$delegate", "minFinishSize", "mscreenStatusListener", "Lcom/tpln/core/utils/ScreenStatusListener;", "mselectUnit", "nextLink", "readWritingListSize", "reminder", "rlSprintMainFragmentGrammarAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/sprint/bean/GrammarStatusBean;", "Lcom/tpln/sprint/databinding/SprintItupoItemGrammarBinding;", "getRlSprintMainFragmentGrammarAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "rlSprintMainFragmentGrammarAdapter$delegate", "showLevelDialog", "showSettingWord", "springGoalCount", "sprintIncrementTarget", "sprintLevelSelectionDialog", "Lcom/tpln/sprint/view/dialog/SprintLevelSelectionSchoolActivityDialog;", "sprintQuestionIntroduceDialog", "Lcom/tpln/sprint/view/dialog/SprintQuestionIntroduceDialog;", "sprintReadWritingAdapter", "Lcom/tpln/sprint/bean/FunctionList;", "Lcom/tpln/sprint/databinding/SprintItupoItemReadWritingBinding;", "getSprintReadWritingAdapter", "sprintReadWritingAdapter$delegate", "sprintSection", "sprintSelectStageBean", "Lcom/tpln/sprint/bean/SprintSelectStageBean;", "sprintTrainingAdapter", "Lcom/tpln/sprint/bean/CompList;", "Lcom/tpln/sprint/databinding/SprintItupoItemTrainingBinding;", "getSprintTrainingAdapter", "sprintTrainingAdapter$delegate", "tagName", "timingObserver", "Lcom/tpln/core/utils/timing/TimingObserver;", "todayPushErrorInfoFinishSize", "todayPushErrorInfoStatus", "todayPushErrorInfoTotal", "userTypeString", "wordCtrlListen", "wordSetBean", "Lcom/tpln/sprint/bean/WordSetBean;", "writeCtrlListen", "addTimerObserver", "", "back", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "callJSMethod", "method", "params", "closeWin", "getLayoutId", "getMainUiData", "currentStageBean", "Lcom/tpln/sprint/bean/CurrentStageBean;", "isEdit", "getReadWritingStatus", "Landroid/graphics/drawable/Drawable;", "isOpen", "status", "getTimeOfTheDay", "goCatalogueList", "name", "id", "type", "initArgus", "initData", "initGrammarStatus", "grammarStatusBean", "", "initMainIsShow", "munitModelMark", "isUseusParameters", "initObserve", "initReadWrite", "initView", "isCanClose", "loadTrainingData", "compList", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onPageLoadErrorPage", "url", "onPageLoadFinished", "onPageStarted", "onPause", "onResume", "openWordMilestoneDetails", "selectType", "setLinkFinishStatus", "modelStatus", "", "shouldOverrideUrlLoading", "webView", "Landroid/webkit/WebView;", "showDialogRenewal", "code", "(Ljava/lang/Long;)V", "showError", "message", "showLevelSelectionDialog", "msprintSelectStageBean", "startCountDownTimer", "startTiming", "stopTiming", "timingRunning", "toastSchool", "visibleIf", "Landroid/view/View;", "condition", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "i突破内部主页", path = "/sprint/mainaschoolctivity")
/* compiled from: SprintMainSchoolActivity.kt */
public final class SprintMainSchoolActivity extends UiStateActivity<SprintMainActivityLayoutBinding> implements WebViewListener {
    @NotNull
    private String SPRINT_COUNTDOWN_TIME_KEY;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private boolean canCuse;
    @NotNull
    private String closeTypesInfo;
    private int compListSize;
    private int currentStage;
    private boolean currentUnitWordDataLearnAll;
    @NotNull
    private String dialogSpringGoalCount;
    private boolean firstSettingWord;
    @Nullable
    private SprintGrammarGameInfoDialog grammarGameInfoDialog;
    private int highTarget;
    @NotNull
    private String indexAddresUrl;
    private boolean isListOpenProduceInfo;
    private boolean isOpenRealQuestion;
    private boolean isOwnTextBook;
    private boolean isSprintTrainingHintShowed;
    private boolean isTimePause;
    private int level;
    @Nullable
    private LexiconProvider lexiconProvider;
    @NotNull
    private final Lazy loadingDialog$delegate;
    private int lowTarget;
    private long mPauseTime;
    private long mTimeLimit;
    @Nullable
    private SprintMainSelectTextBookDialog mainSchoolDialog;
    @Nullable
    private SprintMainSelectErrDialog mainSchoolErrDialog;
    @NotNull
    private final Lazy mainViewModel$delegate;
    private long minFinishSize;
    @Nullable
    private ScreenStatusListener mscreenStatusListener;
    private int mselectUnit;
    private int nextLink;
    private int readWritingListSize;
    private int reminder;
    @NotNull
    private final Lazy rlSprintMainFragmentGrammarAdapter$delegate;
    private boolean showLevelDialog;
    private boolean showSettingWord;
    @NotNull
    private String springGoalCount;
    @NotNull
    private String sprintIncrementTarget;
    @Nullable
    private SprintLevelSelectionSchoolActivityDialog sprintLevelSelectionDialog;
    @Nullable
    private SprintQuestionIntroduceDialog sprintQuestionIntroduceDialog;
    @NotNull
    private final Lazy sprintReadWritingAdapter$delegate;
    private int sprintSection;
    @Nullable
    private SprintSelectStageBean sprintSelectStageBean;
    @NotNull
    private final Lazy sprintTrainingAdapter$delegate;
    @NotNull
    private String tagName;
    @NotNull
    private TimingObserver timingObserver;
    private long todayPushErrorInfoFinishSize;
    private int todayPushErrorInfoStatus;
    private long todayPushErrorInfoTotal;
    @NotNull
    private String userTypeString;
    private boolean wordCtrlListen;
    @Nullable
    private WordSetBean wordSetBean;
    private boolean writeCtrlListen;

    public static /* synthetic */ void a(SprintMainSchoolActivity sprintMainSchoolActivity, TodayPushErrorInfo todayPushErrorInfo) {
    }

    public static final /* synthetic */ void access$back(SprintMainSchoolActivity sprintMainSchoolActivity) {
    }

    public static final /* synthetic */ void access$goCatalogueList(SprintMainSchoolActivity sprintMainSchoolActivity, String str, int i, int i2) {
    }

    public static final /* synthetic */ void access$openWordMilestoneDetails(SprintMainSchoolActivity sprintMainSchoolActivity, int i) {
    }

    public static final /* synthetic */ void access$setCloseTypesInfo$p(SprintMainSchoolActivity sprintMainSchoolActivity, String str) {
    }

    public static final /* synthetic */ void access$setFirstSettingWord$p(SprintMainSchoolActivity sprintMainSchoolActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMPauseTime$p(SprintMainSchoolActivity sprintMainSchoolActivity, long j) {
    }

    public static final /* synthetic */ void access$setMTimeLimit$p(SprintMainSchoolActivity sprintMainSchoolActivity, long j) {
    }

    public static final /* synthetic */ void access$setMscreenStatusListener$p(SprintMainSchoolActivity sprintMainSchoolActivity, ScreenStatusListener screenStatusListener) {
    }

    public static final /* synthetic */ void access$setOwnTextBook$p(SprintMainSchoolActivity sprintMainSchoolActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setShowLevelDialog$p(SprintMainSchoolActivity sprintMainSchoolActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setShowSettingWord$p(SprintMainSchoolActivity sprintMainSchoolActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setSprintLevelSelectionDialog$p(SprintMainSchoolActivity sprintMainSchoolActivity, SprintLevelSelectionSchoolActivityDialog sprintLevelSelectionSchoolActivityDialog) {
    }

    public static final /* synthetic */ void access$setSprintSelectStageBean$p(SprintMainSchoolActivity sprintMainSchoolActivity, SprintSelectStageBean sprintSelectStageBean) {
    }

    public static final /* synthetic */ void access$setSprintTrainingHintShowed$p(SprintMainSchoolActivity sprintMainSchoolActivity, boolean z) {
    }

    public static final /* synthetic */ void access$showDialogRenewal(SprintMainSchoolActivity sprintMainSchoolActivity, Long l) {
    }

    public static final /* synthetic */ void access$startCountDownTimer(SprintMainSchoolActivity sprintMainSchoolActivity) {
    }

    public static final /* synthetic */ void access$stopTiming(SprintMainSchoolActivity sprintMainSchoolActivity) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:2:0x0001 in {1, 3} preds:[]
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.computeDominators(Unknown Source:184)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:0)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private final void addTimerObserver() {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x000c }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.SprintMainSchoolActivity.addTimerObserver():void");
    }

    public static /* synthetic */ void b(SprintMainSchoolActivity sprintMainSchoolActivity, Object obj) {
    }

    private final void back() {
    }

    public static /* synthetic */ void c(SprintMainSchoolActivity sprintMainSchoolActivity, SprintTextbookInfo sprintTextbookInfo) {
    }

    public static /* synthetic */ void d(SprintMainSchoolActivity sprintMainSchoolActivity, String str) {
    }

    public static /* synthetic */ void e(SprintMainSchoolActivity sprintMainSchoolActivity, WordSetBean wordSetBean) {
    }

    public static /* synthetic */ void f(SprintMainSchoolActivity sprintMainSchoolActivity, Object obj) {
    }

    public static /* synthetic */ void g(SprintUpdateReturnBean sprintUpdateReturnBean) {
    }

    private final LoadingDialog getLoadingDialog() {
        return null;
    }

    @SuppressLint({"SetTextI18n"})
    private final void getMainUiData(CurrentStageBean currentStageBean, boolean z) {
    }

    private final ListeningMainViewModel getMainViewModel() {
        return null;
    }

    private final Drawable getReadWritingStatus(boolean z, int i) {
        return null;
    }

    private final BaseRVSimpleAdapter<GrammarStatusBean, SprintItupoItemGrammarBinding> getRlSprintMainFragmentGrammarAdapter() {
        return null;
    }

    private final BaseRVSimpleAdapter<FunctionList, SprintItupoItemReadWritingBinding> getSprintReadWritingAdapter() {
        return null;
    }

    private final BaseRVSimpleAdapter<CompList, SprintItupoItemTrainingBinding> getSprintTrainingAdapter() {
        return null;
    }

    private final long getTimeOfTheDay() {
        return 0;
    }

    private final void goCatalogueList(String str, int i, int i2) {
    }

    public static /* synthetic */ void h(SprintMainSchoolActivity sprintMainSchoolActivity, GrammarInfo grammarInfo) {
    }

    public static /* synthetic */ void i(SprintMainSchoolActivity sprintMainSchoolActivity, CurrentStageBean currentStageBean) {
    }

    private final void initGrammarStatus(List<GrammarStatusBean> list) {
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
    private final void initMainIsShow(java.lang.String r12, boolean r13) {
        /*
        r11 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.SprintMainSchoolActivity.initMainIsShow(java.lang.String, boolean):void");
    }

    static /* synthetic */ void initMainIsShow$default(SprintMainSchoolActivity sprintMainSchoolActivity, String str, boolean z, int i, Object obj) {
    }

    /* renamed from: initObserve$lambda-0 */
    private static final void m534initObserve$lambda-0(SprintMainSchoolActivity sprintMainSchoolActivity, TodayPushErrorInfo todayPushErrorInfo) {
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m535initObserve$lambda-1(SprintMainSchoolActivity sprintMainSchoolActivity, WordSetBean wordSetBean) {
    }

    /* renamed from: initObserve$lambda-10 */
    private static final void m536initObserve$lambda-10(SprintMainSchoolActivity sprintMainSchoolActivity, CurrentStageBean currentStageBean) {
    }

    /* renamed from: initObserve$lambda-11 */
    private static final void m537initObserve$lambda-11(SprintMainSchoolActivity sprintMainSchoolActivity, CurrentStageBean currentStageBean) {
    }

    /* renamed from: initObserve$lambda-14 */
    private static final void m538initObserve$lambda-14(SprintMainSchoolActivity sprintMainSchoolActivity, SprintSelectStageBean sprintSelectStageBean) {
    }

    /* renamed from: initObserve$lambda-15 */
    private static final void m539initObserve$lambda-15(SprintMainSchoolActivity sprintMainSchoolActivity, String str) {
    }

    /* renamed from: initObserve$lambda-16 */
    private static final void m540initObserve$lambda-16(SprintMainSchoolActivity sprintMainSchoolActivity, CurrentStageBean currentStageBean) {
    }

    /* renamed from: initObserve$lambda-18 */
    private static final void m541initObserve$lambda-18(SprintMainSchoolActivity sprintMainSchoolActivity, SprintSelectStageBean sprintSelectStageBean) {
    }

    /* renamed from: initObserve$lambda-19 */
    private static final void m542initObserve$lambda-19(SprintUpdateReturnBean sprintUpdateReturnBean) {
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m543initObserve$lambda-2(SprintMainSchoolActivity sprintMainSchoolActivity, Object obj) {
    }

    /* renamed from: initObserve$lambda-22 */
    private static final void m544initObserve$lambda-22(SprintMainSchoolActivity sprintMainSchoolActivity, WordSetBean wordSetBean) {
    }

    /* renamed from: initObserve$lambda-24 */
    private static final void m545initObserve$lambda-24(SprintMainSchoolActivity sprintMainSchoolActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-25 */
    private static final void m546initObserve$lambda-25(SprintMainSchoolActivity sprintMainSchoolActivity, StudentLevelBean studentLevelBean) {
    }

    /* renamed from: initObserve$lambda-26 */
    private static final void m547initObserve$lambda-26(SprintMainSchoolActivity sprintMainSchoolActivity, List list) {
    }

    /* renamed from: initObserve$lambda-28 */
    private static final void m548initObserve$lambda-28(SprintMainSchoolActivity sprintMainSchoolActivity, SprintnQuestionFeaturesListEntity sprintnQuestionFeaturesListEntity) {
    }

    /* renamed from: initObserve$lambda-29 */
    private static final void m549initObserve$lambda-29(Object obj) {
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m550initObserve$lambda-3(SprintMainSchoolActivity sprintMainSchoolActivity, Object obj) {
    }

    /* renamed from: initObserve$lambda-30 */
    private static final void m551initObserve$lambda-30(SprintMainSchoolActivity sprintMainSchoolActivity, List list) {
    }

    /* renamed from: initObserve$lambda-32 */
    private static final void m552initObserve$lambda-32(SprintMainSchoolActivity sprintMainSchoolActivity, GrammarInfo grammarInfo) {
    }

    /* renamed from: initObserve$lambda-6 */
    private static final void m553initObserve$lambda-6(SprintMainSchoolActivity sprintMainSchoolActivity, SprintTextbookInfo sprintTextbookInfo) {
    }

    /* renamed from: initObserve$lambda-7 */
    private static final void m554initObserve$lambda-7(SprintMainSchoolActivity sprintMainSchoolActivity, String str) {
    }

    /* renamed from: initObserve$lambda-8 */
    private static final void m555initObserve$lambda-8(SprintMainSchoolActivity sprintMainSchoolActivity, String str) {
    }

    /* renamed from: initObserve$lambda-9 */
    private static final void m556initObserve$lambda-9(SprintMainSchoolActivity sprintMainSchoolActivity, String str) {
    }

    private final void initReadWrite(CurrentStageBean currentStageBean) {
    }

    public static /* synthetic */ void j(SprintMainSchoolActivity sprintMainSchoolActivity, CurrentStageBean currentStageBean) {
    }

    public static /* synthetic */ void k(Object obj) {
    }

    public static /* synthetic */ void l(SprintMainSchoolActivity sprintMainSchoolActivity, WordSetBean wordSetBean) {
    }

    private final void loadTrainingData(List<CompList> list) {
    }

    public static /* synthetic */ void m(SprintMainSchoolActivity sprintMainSchoolActivity, SprintSelectStageBean sprintSelectStageBean) {
    }

    public static /* synthetic */ void n(SprintMainSchoolActivity sprintMainSchoolActivity, SprintSelectStageBean sprintSelectStageBean) {
    }

    public static /* synthetic */ void o(SprintMainSchoolActivity sprintMainSchoolActivity, List list) {
    }

    private final void openWordMilestoneDetails(int i) {
    }

    public static /* synthetic */ void p(SprintMainSchoolActivity sprintMainSchoolActivity, String str) {
    }

    public static /* synthetic */ void q(SprintMainSchoolActivity sprintMainSchoolActivity, CurrentStageBean currentStageBean) {
    }

    public static /* synthetic */ void r(SprintMainSchoolActivity sprintMainSchoolActivity, StudentLevelBean studentLevelBean) {
    }

    public static /* synthetic */ void s(SprintMainSchoolActivity sprintMainSchoolActivity, String str) {
    }

    private final void setLinkFinishStatus(Map<String, Integer> map) {
    }

    private final void showDialogRenewal(Long l) {
    }

    private final void showLevelSelectionDialog(SprintSelectStageBean sprintSelectStageBean) {
    }

    private final void startCountDownTimer() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:2:0x0001 in {1, 3} preds:[]
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.computeDominators(Unknown Source:184)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:0)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private final void startTiming() {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x0010 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.SprintMainSchoolActivity.startTiming():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:2:0x0001 in {1, 3} preds:[]
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.computeDominators(Unknown Source:184)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:0)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private final void stopTiming() {
        /*
        r2 = this;
        return;	 Catch:{ Exception -> 0x0019 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.SprintMainSchoolActivity.stopTiming():void");
    }

    public static /* synthetic */ void t(SprintMainSchoolActivity sprintMainSchoolActivity, List list) {
    }

    private final boolean timingRunning() {
        return false;
    }

    public static /* synthetic */ void u(SprintMainSchoolActivity sprintMainSchoolActivity, String str) {
    }

    public static /* synthetic */ void v(SprintMainSchoolActivity sprintMainSchoolActivity, SprintnQuestionFeaturesListEntity sprintnQuestionFeaturesListEntity) {
    }

    private final void visibleIf(View view, boolean z) {
    }

    public static /* synthetic */ void w(SprintMainSchoolActivity sprintMainSchoolActivity, Result result) {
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

    public void callJSMethod(@Nullable String str) {
    }

    public void callJSMethod(@Nullable String str, @Nullable String str2) {
    }

    public void closeWin() {
    }

    public int getLayoutId() {
        return 0;
    }

    public void initArgus() {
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
    public void initData() {
        /*
        r2 = this;
        return;	 Catch:{ Exception -> 0x000c }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.SprintMainSchoolActivity.initData():void");
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public void isCanClose(boolean z) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:2:0x0001 in {1, 3} preds:[]
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.computeDominators(Unknown Source:184)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:0)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    protected void onDestroy() {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x0025 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.SprintMainSchoolActivity.onDestroy():void");
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    public void onPageLoadErrorPage(@Nullable String str) {
    }

    public void onPageLoadFinished(@Nullable String str) {
    }

    public void onPageStarted(@Nullable String str) {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable String str) {
        return false;
    }

    public void showError(long j, @Nullable String str) {
    }

    public final void toastSchool(@Nullable String str) {
    }
}