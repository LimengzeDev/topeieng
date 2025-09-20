package com.tpln.exam.word.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.animation.Animation;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.SmartGoHomeService;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.core.utils.net.NetChangeWatcher;
import com.tpln.core.utils.timing.TimingObserver;
import com.tpln.exam.databinding.ActivityWordCheckBinding;
import com.tpln.exam.word.adapter.WordCheckChineseAdapter;
import com.tpln.exam.word.adapter.WordCheckEnglishAdapter;
import com.tpln.exam.word.bean.StudyWord;
import com.tpln.exam.word.bean.WordBean;
import com.tpln.exam.word.bean.WordCheckBean;
import com.tpln.exam.word.dialog.MilestoneTestDialog;
import com.tpln.exam.word.dialog.WordCountDownDialog;
import com.tpln.exam.word.dialog.WordTipsOneBtnDialog;
import com.tpln.exam.word.dialog.WordsTipsTwoDialog;
import com.tpln.exam.word.viewmodel.WordCheckViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010f\u001a\u00020gH\u0003J\b\u0010h\u001a\u00020gH\u0003J\b\u0010i\u001a\u00020gH\u0002J\b\u0010j\u001a\u00020YH\u0016J\u0010\u0010k\u001a\u00020g2\u0006\u0010l\u001a\u00020mH\u0002J\b\u0010n\u001a\u00020gH\u0002J\b\u0010o\u001a\u00020\u000fH\u0016J\b\u0010p\u001a\u00020qH\u0016J\u0010\u0010r\u001a\u00020I2\u0006\u0010s\u001a\u00020tH\u0002J\b\u0010u\u001a\u00020gH\u0016J\b\u0010v\u001a\u00020gH\u0016J\b\u0010w\u001a\u00020gH\u0016J\b\u0010x\u001a\u00020gH\u0016J\b\u0010y\u001a\u00020\bH\u0016J\b\u0010z\u001a\u00020\bH\u0016J\b\u0010{\u001a\u00020+H\u0016J\b\u0010|\u001a\u00020gH\u0016J\u0010\u0010}\u001a\u00020g2\u0006\u0010~\u001a\u00020H\u0016J\t\u0010\u0001\u001a\u00020gH\u0014J\t\u0010\u0001\u001a\u00020gH\u0014J\t\u0010\u0001\u001a\u00020gH\u0014J\t\u0010\u0001\u001a\u00020gH\u0014J\t\u0010\u0001\u001a\u00020gH\u0002J\t\u0010\u0001\u001a\u00020gH\u0002J\u001d\u0010\u0001\u001a\u00020g2\t\u0010\u0001\u001a\u0004\u0018\u00010\u001c2\u0007\u0010\u0001\u001a\u00020\u000fH\u0002J\u001d\u0010\u0001\u001a\u00020g2\t\u0010\u0001\u001a\u0004\u0018\u00010a2\u0007\u0010\u0001\u001a\u00020\u000fH\u0002J\t\u0010\u0001\u001a\u00020gH\u0002J\t\u0010\u0001\u001a\u00020gH\u0002J\u0012\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u0001J\t\u0010\u0001\u001a\u00020gH\u0002J\t\u0010\u0001\u001a\u00020gH\u0002J\u0012\u0010\u0001\u001a\u00020g2\u0007\u0010\u0001\u001a\u00020+H\u0002J\t\u0010\u0001\u001a\u00020gH\u0002J\t\u0010\u0001\u001a\u00020gH\u0002J\t\u0010\u0001\u001a\u00020\bH\u0002J\t\u0010\u0001\u001a\u00020\bH\u0002J\t\u0010\u0001\u001a\u00020gH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0004¢\u0006\u0002\n\u0000R\u0016\u0010.\u001a\n 0*\u0004\u0018\u00010/0/X\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020+X\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020+X\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020+X\u000e¢\u0006\u0002\n\u0000R\u001a\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020'0\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050;X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010?\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020+X\u000e¢\u0006\u0002\n\u0000R\u0011\u0010A\u001a\u00020B¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u000e\u0010E\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010H\u001a\u00020IX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0016\u0010N\u001a\n 0*\u0004\u0018\u00010O0OX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010S\u001a\b\u0012\u0004\u0012\u00020U0TX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020WX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010X\u001a\u00020Y8FX\u0002¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\bZ\u0010[R\u000e\u0010^\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020+X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010`\u001a\u0004\u0018\u00010aX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010b\u001a\u0004\u0018\u00010cX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010d\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010;X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0001"}, d2 = {"Lcom/tpln/exam/word/activity/WordCheckActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/exam/databinding/ActivityWordCheckBinding;", "()V", "EXAM_WORD_CHECK_COUNTDOWN_TIME_KEY", "", "EXAM_WORD_COUNTDOWN_TIME_KEY", "backPress", "", "backgroundMediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "bindingFlag", "bindingType", "composeFlag", "continuous", "", "correctMap", "", "countDownDialog", "Lcom/tpln/exam/word/dialog/WordCountDownDialog;", "currentTime", "detectionCountDown", "elapsedTime", "errorDialog", "Lcom/tpln/exam/word/dialog/WordTipsOneBtnDialog;", "exitDialog", "Lcom/tpln/exam/word/dialog/WordsTipsTwoDialog;", "explainAdapter", "Lcom/tpln/exam/word/adapter/WordCheckChineseAdapter;", "isAuto", "isTimePause", "leftFlag", "getLeftFlag", "()Z", "setLeftFlag", "(Z)V", "leftSelected", "leftSelectedPositon", "leftWord", "Lcom/tpln/exam/word/bean/WordBean;", "mOnGlobalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "mPauseTime", "", "mPlannerReceiver", "Landroid/content/BroadcastReceiver;", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "kotlin.jvm.PlatformType", "mTimeLimit", "mWordCheckPauseTime", "mWordCheckTimeLimit", "map", "mediaPlayerUrl", "mediaPlayerUtil", "n", "netWatcher", "Lcom/tpln/core/utils/net/NetChangeWatcher;", "playList", "", "readSecond", "rightSelected", "rightSelectedPositon", "rightWord", "score_now", "sdf", "Ljava/text/SimpleDateFormat;", "getSdf", "()Ljava/text/SimpleDateFormat;", "settleFlag", "settleSuccess", "settleTimeOutFlag", "sizeConfig", "", "getSizeConfig", "()[I", "setSizeConfig", "([I)V", "smartService", "Lcom/tpln/core/router/provider/SmartGoHomeService;", "startTimer", "startWordCheckTimer", "stopFlag", "studyWords", "", "Lcom/tpln/exam/word/bean/StudyWord;", "timingObserver", "Lcom/tpln/core/utils/timing/TimingObserver;", "viewModel", "Lcom/tpln/exam/word/viewmodel/WordCheckViewModel;", "getViewModel", "()Lcom/tpln/exam/word/viewmodel/WordCheckViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "voiceFlag", "waitSecond", "wordAdapter", "Lcom/tpln/exam/word/adapter/WordCheckEnglishAdapter;", "wordcheckBean", "Lcom/tpln/exam/word/bean/WordCheckBean;", "words", "wrongTime", "addTimerObserver", "", "addWordCheckTimerObserver", "backplayCompleted", "bindVm", "fullScreenImmersive", "view", "Landroid/view/View;", "generateDensity", "getLayoutId", "getResources", "Landroid/content/res/Resources;", "getScreenSize", "context", "Landroid/content/Context;", "initArgus", "initData", "initObserve", "initView", "isKeepScreenOn", "isShowProtection", "keepScreenOnSpaceTime", "onBackPressed", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "onPause", "onResume", "onStop", "openBackAssetMusic", "registPlannerReceiver", "resetChineseView", "adapter", "position", "resetEnglishView", "resetHideView", "resetWrongView", "shakeAnimation", "Landroid/view/animation/Animation;", "counts", "", "showExitDialog", "startTiming", "startTimingWordCheck", "totalTime", "stopTiming", "stopWordCheckTiming", "timingRunning", "timingWordCheckRunning", "wordSettlement", "exam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "单词检测环节", path = "/exam/WordCheckActivity")
/* compiled from: WordCheckActivity.kt */
public final class WordCheckActivity extends UiStateActivity<ActivityWordCheckBinding> {
    @NotNull
    private final String EXAM_WORD_CHECK_COUNTDOWN_TIME_KEY;
    @NotNull
    private String EXAM_WORD_COUNTDOWN_TIME_KEY;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private boolean backPress;
    @NotNull
    private MediaPlayerUtil backgroundMediaPlayerUtil;
    @Nullable
    private String bindingFlag;
    @Nullable
    private String bindingType;
    private boolean composeFlag;
    private int continuous;
    @NotNull
    private Map<Integer, Integer> correctMap;
    @Nullable
    private WordCountDownDialog countDownDialog;
    @NotNull
    private String currentTime;
    private int detectionCountDown;
    private int elapsedTime;
    @Nullable
    private WordTipsOneBtnDialog errorDialog;
    @Nullable
    private WordsTipsTwoDialog exitDialog;
    @Nullable
    private WordCheckChineseAdapter explainAdapter;
    private boolean isAuto;
    private boolean isTimePause;
    private boolean leftFlag;
    private boolean leftSelected;
    private int leftSelectedPositon;
    @Nullable
    private WordBean leftWord;
    @NotNull
    private final OnGlobalLayoutListener mOnGlobalLayoutListener;
    private long mPauseTime;
    @NotNull
    private final BroadcastReceiver mPlannerReceiver;
    private final StatisticService mStatisticService;
    private long mTimeLimit;
    private long mWordCheckPauseTime;
    private long mWordCheckTimeLimit;
    @NotNull
    private Map<Integer, WordBean> map;
    @NotNull
    private String mediaPlayerUrl;
    @NotNull
    private MediaPlayerUtil mediaPlayerUtil;
    private int n;
    @NotNull
    private NetChangeWatcher netWatcher;
    @NotNull
    private List<String> playList;
    private int readSecond;
    private boolean rightSelected;
    private int rightSelectedPositon;
    @Nullable
    private WordBean rightWord;
    private long score_now;
    @NotNull
    private final SimpleDateFormat sdf;
    private boolean settleFlag;
    private boolean settleSuccess;
    private boolean settleTimeOutFlag;
    @NotNull
    private int[] sizeConfig;
    private final SmartGoHomeService smartService;
    private boolean startTimer;
    private boolean startWordCheckTimer;
    private boolean stopFlag;
    @NotNull
    private List<StudyWord> studyWords;
    @NotNull
    private TimingObserver timingObserver;
    @NotNull
    private final Lazy viewModel$delegate;
    private int voiceFlag;
    private long waitSecond;
    @Nullable
    private WordCheckEnglishAdapter wordAdapter;
    @Nullable
    private WordCheckBean wordcheckBean;
    @Nullable
    private List<WordBean> words;
    private int wrongTime;

    public static /* synthetic */ void a(WordCheckActivity wordCheckActivity, Result result) {
    }

    public static final /* synthetic */ void access$backplayCompleted(WordCheckActivity wordCheckActivity) {
    }

    public static final /* synthetic */ void access$openBackAssetMusic(WordCheckActivity wordCheckActivity) {
    }

    public static final /* synthetic */ void access$resetChineseView(WordCheckActivity wordCheckActivity, WordCheckChineseAdapter wordCheckChineseAdapter, int i) {
    }

    public static final /* synthetic */ void access$resetEnglishView(WordCheckActivity wordCheckActivity, WordCheckEnglishAdapter wordCheckEnglishAdapter, int i) {
    }

    public static final /* synthetic */ void access$resetHideView(WordCheckActivity wordCheckActivity) {
    }

    public static final /* synthetic */ void access$resetWrongView(WordCheckActivity wordCheckActivity) {
    }

    public static final /* synthetic */ void access$setBackPress$p(WordCheckActivity wordCheckActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setCountDownDialog$p(WordCheckActivity wordCheckActivity, WordCountDownDialog wordCountDownDialog) {
    }

    public static final /* synthetic */ void access$setDetectionCountDown$p(WordCheckActivity wordCheckActivity, int i) {
    }

    public static final /* synthetic */ void access$setElapsedTime$p(WordCheckActivity wordCheckActivity, int i) {
    }

    public static final /* synthetic */ void access$setLeftSelected$p(WordCheckActivity wordCheckActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setLeftSelectedPositon$p(WordCheckActivity wordCheckActivity, int i) {
    }

    public static final /* synthetic */ void access$setLeftWord$p(WordCheckActivity wordCheckActivity, WordBean wordBean) {
    }

    public static final /* synthetic */ void access$setMPauseTime$p(WordCheckActivity wordCheckActivity, long j) {
    }

    public static final /* synthetic */ void access$setMTimeLimit$p(WordCheckActivity wordCheckActivity, long j) {
    }

    public static final /* synthetic */ void access$setMWordCheckPauseTime$p(WordCheckActivity wordCheckActivity, long j) {
    }

    public static final /* synthetic */ void access$setMWordCheckTimeLimit$p(WordCheckActivity wordCheckActivity, long j) {
    }

    public static final /* synthetic */ void access$setMediaPlayerUrl$p(WordCheckActivity wordCheckActivity, String str) {
    }

    public static final /* synthetic */ void access$setRightSelected$p(WordCheckActivity wordCheckActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setRightSelectedPositon$p(WordCheckActivity wordCheckActivity, int i) {
    }

    public static final /* synthetic */ void access$setRightWord$p(WordCheckActivity wordCheckActivity, WordBean wordBean) {
    }

    public static final /* synthetic */ void access$setSettleSuccess$p(WordCheckActivity wordCheckActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setSettleTimeOutFlag$p(WordCheckActivity wordCheckActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setTimePause$p(WordCheckActivity wordCheckActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setVoiceFlag$p(WordCheckActivity wordCheckActivity, int i) {
    }

    public static final /* synthetic */ void access$setWaitSecond$p(WordCheckActivity wordCheckActivity, long j) {
    }

    public static final /* synthetic */ void access$setWords$p(WordCheckActivity wordCheckActivity, List list) {
    }

    public static final /* synthetic */ void access$showExitDialog(WordCheckActivity wordCheckActivity) {
    }

    public static final /* synthetic */ void access$startTiming(WordCheckActivity wordCheckActivity) {
    }

    public static final /* synthetic */ void access$startTimingWordCheck(WordCheckActivity wordCheckActivity, long j) {
    }

    public static final /* synthetic */ void access$stopTiming(WordCheckActivity wordCheckActivity) {
    }

    public static final /* synthetic */ void access$stopWordCheckTiming(WordCheckActivity wordCheckActivity) {
    }

    public static final /* synthetic */ void access$wordSettlement(WordCheckActivity wordCheckActivity) {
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
    @android.annotation.SuppressLint({"SetTextI18n"})
    private final void addTimerObserver() {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x000d }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.WordCheckActivity.addTimerObserver():void");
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
    @android.annotation.SuppressLint({"SetTextI18n"})
    private final void addWordCheckTimerObserver() {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x000d }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.WordCheckActivity.addWordCheckTimerObserver():void");
    }

    public static /* synthetic */ void b(WordCheckActivity wordCheckActivity, Result result) {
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
    private final void backplayCompleted() {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x0035 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.WordCheckActivity.backplayCompleted():void");
    }

    public static /* synthetic */ void c(WordCheckActivity wordCheckActivity, Result result) {
    }

    public static /* synthetic */ void d(WordCheckActivity wordCheckActivity, Long l) {
    }

    public static /* synthetic */ void e(WordCheckActivity wordCheckActivity) {
    }

    public static /* synthetic */ void f(WordCheckActivity wordCheckActivity, Result result) {
    }

    private final void fullScreenImmersive(View view) {
    }

    public static /* synthetic */ void g(MilestoneTestDialog milestoneTestDialog) {
    }

    private final void generateDensity() {
    }

    private final int[] getScreenSize(Context context) {
        return null;
    }

    public static /* synthetic */ void h(WordCheckActivity wordCheckActivity, Result result) {
    }

    public static /* synthetic */ void i(MilestoneTestDialog milestoneTestDialog) {
    }

    /* renamed from: initObserve$lambda-0 */
    private static final void m286initObserve$lambda-0(WordCheckActivity wordCheckActivity, Long l) {
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m287initObserve$lambda-1(WordCheckActivity wordCheckActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m288initObserve$lambda-2(WordCheckActivity wordCheckActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-4 */
    private static final void m289initObserve$lambda-4(WordCheckActivity wordCheckActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-5 */
    private static final void m290initObserve$lambda-5(WordCheckActivity wordCheckActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-7$lambda-6 */
    private static final void m291initObserve$lambda-7$lambda-6(WordCheckActivity wordCheckActivity, Result result) {
    }

    /* renamed from: mOnGlobalLayoutListener$lambda-25 */
    private static final void m292mOnGlobalLayoutListener$lambda-25(WordCheckActivity wordCheckActivity) {
    }

    /* renamed from: onResume$lambda-10 */
    private static final void m293onResume$lambda-10(MilestoneTestDialog milestoneTestDialog) {
    }

    /* renamed from: onResume$lambda-11 */
    private static final void m294onResume$lambda-11(MilestoneTestDialog milestoneTestDialog) {
    }

    private final void openBackAssetMusic() {
    }

    private final void registPlannerReceiver() {
    }

    private final void resetChineseView(WordCheckChineseAdapter wordCheckChineseAdapter, int i) {
    }

    private final void resetEnglishView(WordCheckEnglishAdapter wordCheckEnglishAdapter, int i) {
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
    private final void resetHideView() {
        /*
        r10 = this;
        return;	 Catch:{ Exception -> 0x01f6 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.WordCheckActivity.resetHideView():void");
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
    private final void resetWrongView() {
        /*
        r12 = this;
        return;	 Catch:{ Exception -> 0x00e2 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.WordCheckActivity.resetWrongView():void");
    }

    private final void showExitDialog() {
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
    private final void startTiming() {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.WordCheckActivity.startTiming():void");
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
    private final void startTimingWordCheck(long r3) {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.WordCheckActivity.startTimingWordCheck(long):void");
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
    private final void stopTiming() {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.WordCheckActivity.stopTiming():void");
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
    private final void stopWordCheckTiming() {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.WordCheckActivity.stopWordCheckTiming():void");
    }

    private final boolean timingRunning() {
        return false;
    }

    private final boolean timingWordCheckRunning() {
        return false;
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
    private final void wordSettlement() {
        /*
        r12 = this;
        return;	 Catch:{ Exception -> 0x0056 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.WordCheckActivity.wordSettlement():void");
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

    public final boolean getLeftFlag() {
        return false;
    }

    @NotNull
    public Resources getResources() {
        return null;
    }

    @NotNull
    public final SimpleDateFormat getSdf() {
        return null;
    }

    @NotNull
    public final int[] getSizeConfig() {
        return null;
    }

    @NotNull
    public final WordCheckViewModel getViewModel() {
        return null;
    }

    public void initArgus() {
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
    public void initData() {
        /*
        r10 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.WordCheckActivity.initData():void");
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public boolean isKeepScreenOn() {
        return true;
    }

    public boolean isShowProtection() {
        return false;
    }

    public long keepScreenOnSpaceTime() {
        return 0;
    }

    public void onBackPressed() {
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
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
    protected void onDestroy() {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.WordCheckActivity.onDestroy():void");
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
        r11 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.word.activity.WordCheckActivity.onResume():void");
    }

    protected void onStop() {
    }

    public final void setLeftFlag(boolean z) {
    }

    public final void setSizeConfig(@NotNull int[] iArr) {
    }

    @NotNull
    public final Animation shakeAnimation(float f) {
        return null;
    }
}