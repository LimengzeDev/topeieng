package com.tpln.exam.listening.activity;

import android.os.CountDownTimer;
import android.view.View;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.SmartGoHomeService;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.exam.databinding.ActivityListeningAnswerBinding;
import com.tpln.exam.listening.bean.ListenEntity;
import com.tpln.exam.listening.bean.QuestionJson;
import com.tpln.exam.listening.callback.OnTimeOutCallback;
import com.tpln.exam.listening.callback.ScreenObserver;
import com.tpln.exam.listening.callback.ScreenStateListener;
import com.tpln.exam.listening.dialog.TipsTwoBtnDialog;
import com.tpln.exam.listening.viewmodel.ListeningAnswerViewModel;
import com.tpln.exam.listening.widget.TpTimerView;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010D\u001a\u00020EH\u0002J\n\u0010F\u001a\u0004\u0018\u00010GH\u0016J\b\u0010H\u001a\u00020EH\u0002J\b\u0010I\u001a\u00020\u0010H\u0016J\b\u0010J\u001a\u00020EH\u0016J\b\u0010K\u001a\u00020EH\u0016J\b\u0010L\u001a\u00020EH\u0016J\b\u0010M\u001a\u00020EH\u0016J\b\u0010N\u001a\u00020\u0007H\u0016J\b\u0010O\u001a\u00020\u000bH\u0016J\b\u0010P\u001a\u00020EH\u0016J\b\u0010Q\u001a\u00020EH\u0014J\b\u0010R\u001a\u00020EH\u0014J\b\u0010S\u001a\u00020EH\u0002J\b\u0010T\u001a\u00020EH\u0014J\b\u0010U\u001a\u00020EH\u0016J\b\u0010V\u001a\u00020EH\u0016J\b\u0010W\u001a\u00020EH\u0016J\b\u0010X\u001a\u00020EH\u0016J\b\u0010Y\u001a\u00020EH\u0002J\b\u0010Z\u001a\u00020EH\u0002J\u000e\u0010[\u001a\u00020E2\u0006\u0010\\\u001a\u00020'J\b\u0010]\u001a\u00020EH\u0002J\b\u0010^\u001a\u00020EH\u0002J\b\u00102\u001a\u00020EH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n !*\u0004\u0018\u00010 0 X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010%\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u001cX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010*\u001a\n !*\u0004\u0018\u00010+0+X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u001cX\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u00010-X\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000100X\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u000103X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u000103X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010=\u001a\u00020>8FX\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b?\u0010@R\u000e\u0010C\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/tpln/exam/listening/activity/ListeningAnswerActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/exam/databinding/ActivityListeningAnswerBinding;", "Lcom/tpln/exam/listening/callback/OnTimeOutCallback;", "Lcom/tpln/exam/listening/callback/ScreenStateListener;", "()V", "dialogShow", "", "endCountDownTimer", "Landroid/os/CountDownTimer;", "endSurplusTime", "", "errorDialog", "Lcom/tpln/exam/listening/dialog/TipsTwoBtnDialog;", "exitDialog", "isAdvancedRetell", "", "isPlayed", "isScreenOn", "isShenTiTime", "listenEntity", "Lcom/tpln/exam/listening/bean/ListenEntity;", "getListenEntity", "()Lcom/tpln/exam/listening/bean/ListenEntity;", "setListenEntity", "(Lcom/tpln/exam/listening/bean/ListenEntity;)V", "listenProgress", "listenProgressId", "", "mScreenObserver", "Lcom/tpln/exam/listening/callback/ScreenObserver;", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "kotlin.jvm.PlatformType", "mediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "mp3Path", "questionJsons", "", "Lcom/tpln/exam/listening/bean/QuestionJson;", "remainTime", "resourcesType", "smartService", "Lcom/tpln/core/router/provider/SmartGoHomeService;", "startTask", "Ljava/util/TimerTask;", "startTime", "startTimer", "Ljava/util/Timer;", "studentId", "submitAnswer", "Landroid/widget/TextView;", "task", "timeView", "Lcom/tpln/exam/listening/widget/TpTimerView;", "timer", "titleString", "toastTimer", "totalTime", "tvStartTime", "tvSurplusTime", "viewModel", "Lcom/tpln/exam/listening/viewmodel/ListeningAnswerViewModel;", "getViewModel", "()Lcom/tpln/exam/listening/viewmodel/ListeningAnswerViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "voiceStartTime", "backPresse", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "examiningTime", "getLayoutId", "initArgus", "initData", "initObserve", "initView", "isKeepScreenOn", "keepScreenOnSpaceTime", "onBackPressed", "onDestroy", "onPause", "onPrepared", "onResume", "onScreenOff", "onScreenOn", "onTimeOut", "onUserPresent", "playMp3", "resetTimes", "saveQuestionResult", "choiceOption", "startAndEndTime", "stopAlltimes", "exam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "听力答题页", path = "/exam/listeningAnswer")
/* compiled from: ListeningAnswerActivity.kt */
public final class ListeningAnswerActivity extends UiStateActivity<ActivityListeningAnswerBinding> implements OnTimeOutCallback, ScreenStateListener {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private boolean dialogShow;
    @Nullable
    private CountDownTimer endCountDownTimer;
    private long endSurplusTime;
    @Nullable
    private TipsTwoBtnDialog errorDialog;
    @Nullable
    private TipsTwoBtnDialog exitDialog;
    private int isAdvancedRetell;
    private boolean isPlayed;
    private boolean isScreenOn;
    private boolean isShenTiTime;
    @Nullable
    private ListenEntity listenEntity;
    private int listenProgress;
    @NotNull
    private String listenProgressId;
    @Nullable
    private ScreenObserver mScreenObserver;
    private final StatisticService mStatisticService;
    @NotNull
    private MediaPlayerUtil mediaPlayerUtil;
    @Nullable
    private String mp3Path;
    @Nullable
    private List<QuestionJson> questionJsons;
    private long remainTime;
    @NotNull
    private String resourcesType;
    private final SmartGoHomeService smartService;
    @Nullable
    private TimerTask startTask;
    private long startTime;
    @Nullable
    private Timer startTimer;
    @NotNull
    private String studentId;
    @Nullable
    private TextView submitAnswer;
    @Nullable
    private TimerTask task;
    @Nullable
    private TpTimerView timeView;
    @Nullable
    private Timer timer;
    @Nullable
    private String titleString;
    @Nullable
    private CountDownTimer toastTimer;
    private long totalTime;
    @Nullable
    private TextView tvStartTime;
    @Nullable
    private TextView tvSurplusTime;
    @NotNull
    private final Lazy viewModel$delegate;
    private int voiceStartTime;

    public static /* synthetic */ void a(ListeningAnswerActivity listeningAnswerActivity, Result result) {
    }

    public static final /* synthetic */ void access$backPresse(ListeningAnswerActivity listeningAnswerActivity) {
    }

    public static final /* synthetic */ void access$examiningTime(ListeningAnswerActivity listeningAnswerActivity) {
    }

    public static final /* synthetic */ void access$onPrepared(ListeningAnswerActivity listeningAnswerActivity) {
    }

    public static final /* synthetic */ void access$playMp3(ListeningAnswerActivity listeningAnswerActivity) {
    }

    public static final /* synthetic */ void access$resetTimes(ListeningAnswerActivity listeningAnswerActivity) {
    }

    public static final /* synthetic */ void access$setDialogShow$p(ListeningAnswerActivity listeningAnswerActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setEndSurplusTime$p(ListeningAnswerActivity listeningAnswerActivity, long j) {
    }

    public static final /* synthetic */ void access$setErrorDialog$p(ListeningAnswerActivity listeningAnswerActivity, TipsTwoBtnDialog tipsTwoBtnDialog) {
    }

    public static final /* synthetic */ void access$setMp3Path$p(ListeningAnswerActivity listeningAnswerActivity, String str) {
    }

    public static final /* synthetic */ void access$setPlayed$p(ListeningAnswerActivity listeningAnswerActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setQuestionJsons$p(ListeningAnswerActivity listeningAnswerActivity, List list) {
    }

    public static final /* synthetic */ void access$setShenTiTime$p(ListeningAnswerActivity listeningAnswerActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setVoiceStartTime$p(ListeningAnswerActivity listeningAnswerActivity, int i) {
    }

    public static final /* synthetic */ void access$stopAlltimes(ListeningAnswerActivity listeningAnswerActivity) {
    }

    public static final /* synthetic */ void access$submitAnswer(ListeningAnswerActivity listeningAnswerActivity) {
    }

    private final void backPresse() {
    }

    private final void examiningTime() {
    }

    /* renamed from: initObserve$lambda-2$lambda-1 */
    private static final void m260initObserve$lambda-2$lambda-1(ListeningAnswerActivity listeningAnswerActivity, Result result) {
    }

    private final void onPrepared() {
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
    private final void playMp3() {
        /*
        r6 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.listening.activity.ListeningAnswerActivity.playMp3():void");
    }

    private final void resetTimes() {
    }

    private final void startAndEndTime() {
    }

    private final void stopAlltimes() {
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
    private final void submitAnswer() {
        /*
        r22 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.listening.activity.ListeningAnswerActivity.submitAnswer():void");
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

    @Nullable
    public final ListenEntity getListenEntity() {
        return null;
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

    public boolean isKeepScreenOn() {
        return true;
    }

    public long keepScreenOnSpaceTime() {
        return 0;
    }

    public void onBackPressed() {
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
    protected void onDestroy() {
        /*
        r2 = this;
        return;	 Catch:{ Exception -> 0x003c }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.listening.activity.ListeningAnswerActivity.onDestroy():void");
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    public void onScreenOff() {
    }

    public void onScreenOn() {
    }

    public void onTimeOut() {
    }

    public void onUserPresent() {
    }

    public final void saveQuestionResult(@NotNull QuestionJson questionJson) {
    }

    public final void setListenEntity(@Nullable ListenEntity listenEntity) {
    }
}