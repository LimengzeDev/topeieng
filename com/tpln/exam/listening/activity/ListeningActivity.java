package com.tpln.exam.listening.activity;

import android.annotation.SuppressLint;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.EngineResultCallback;
import com.tpln.core.router.provider.IXsProvider;
import com.tpln.core.router.provider.LexiconProvider;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.core.utils.timing.TimingObserver;
import com.tpln.exam.databinding.ActivityListeningBinding;
import com.tpln.exam.listening.bean.ListenEntity;
import com.tpln.exam.listening.bean.Mp3Bean;
import com.tpln.exam.listening.callback.ScreenObserver;
import com.tpln.exam.listening.callback.ScreenStateListener;
import com.tpln.exam.listening.dialog.SearchWordDialog;
import com.tpln.exam.listening.dialog.TipsOneBtnDialog;
import com.tpln.exam.listening.dialog.TipsTwoBtnDialog;
import com.tpln.exam.listening.utils.ListenProgress;
import com.tpln.exam.listening.utils.ListenProgressCacheUtil;
import com.tpln.exam.listening.utils.TranslateSelectUtils;
import com.tpln.exam.listening.utils.tts.SystemTextToSeechModel;
import com.tpln.exam.listening.viewmodel.ListeningViewmodel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0017\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010j\u001a\u00020kH\u0002J\b\u0010l\u001a\u00020kH\u0002J\n\u0010m\u001a\u0004\u0018\u00010nH\u0016J\b\u0010o\u001a\u00020kH\u0002J\u0006\u0010p\u001a\u00020kJ\u0018\u0010q\u001a\u00020k2\u0006\u0010r\u001a\u00020*2\u0006\u0010s\u001a\u00020*H\u0002J\b\u0010t\u001a\u00020\u0006H\u0016J\b\u0010u\u001a\u00020kH\u0016J\b\u0010v\u001a\u00020kH\u0017J\b\u0010w\u001a\u00020kH\u0016J\b\u0010x\u001a\u00020\u000fH\u0016J\b\u0010y\u001a\u00020\u000fH\u0016J\b\u0010z\u001a\u00020\u0014H\u0016J\b\u0010{\u001a\u00020kH\u0016J\b\u0010|\u001a\u00020kH\u0002J\b\u0010}\u001a\u00020kH\u0014J\b\u0010~\u001a\u00020kH\u0014J\b\u0010\u001a\u00020kH\u0002J4\u0010\u0001\u001a\u00020k2\u0007\u0010\u0001\u001a\u00020\u00062\u0010\u0010\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020*0\u00012\b\u0010\u0001\u001a\u00030\u0001H\u0016¢\u0006\u0003\u0010\u0001J\t\u0010\u0001\u001a\u00020kH\u0014J\t\u0010\u0001\u001a\u00020kH\u0016J\t\u0010\u0001\u001a\u00020kH\u0016J\t\u0010\u0001\u001a\u00020kH\u0014J\t\u0010\u0001\u001a\u00020kH\u0016J\t\u0010\u0001\u001a\u00020kH\u0003J\u0012\u0010\u0001\u001a\u00020k2\u0007\u0010\u0001\u001a\u00020\u000fH\u0002J\t\u0010\u0001\u001a\u00020kH\u0002J\t\u0010\u0001\u001a\u00020kH\u0002J\t\u0010\u0001\u001a\u00020kH\u0002J\t\u0010\u0001\u001a\u00020kH\u0002J\t\u0010\u0001\u001a\u00020kH\u0002J\t\u0010\u0001\u001a\u00020kH\u0002J\u0012\u0010\u0001\u001a\u00020k2\u0007\u0010\u0001\u001a\u00020*H\u0002J\t\u0010\u0001\u001a\u00020kH\u0002J\t\u0010\u0001\u001a\u00020\u000fH\u0002J\u001f\u0010\u0001\u001a\u00020k2\t\b\u0002\u0010\u0001\u001a\u00020\u00062\t\b\u0002\u0010\u0001\u001a\u00020\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010$\u001a\n &*\u0004\u0018\u00010%0%X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020*X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010,\u001a\u00020-8BX\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b.\u0010/R\u0010\u00102\u001a\u0004\u0018\u000103X\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020*X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010;\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010<X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010?\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0004\n\u0002\u0010@R\u0010\u0010A\u001a\u0004\u0018\u00010=X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020*X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020*X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020*X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010FX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020*X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020*X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010LX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020*X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010[\u001a\u0004\u0018\u00010\\X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020^X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020*X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020*X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020cX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010d\u001a\u00020e8BX\u0002¢\u0006\f\n\u0004\bh\u00101\u001a\u0004\bf\u0010gR\u000e\u0010i\u001a\u00020*X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0001"}, d2 = {"Lcom/tpln/exam/listening/activity/ListeningActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/exam/databinding/ActivityListeningBinding;", "Lcom/tpln/exam/listening/callback/ScreenStateListener;", "()V", "advancedRetell", "", "baseScore", "callback", "Lcom/tpln/core/router/provider/EngineResultCallback;", "getCallback", "()Lcom/tpln/core/router/provider/EngineResultCallback;", "setCallback", "(Lcom/tpln/core/router/provider/EngineResultCallback;)V", "canBack", "", "currentIndex", "currentReadMode", "defaultPass", "endDuration", "", "endValidTime", "endtTotalDuration", "errorDialog", "Lcom/tpln/exam/listening/dialog/TipsTwoBtnDialog;", "exitDialog", "iXsProvider", "Lcom/tpln/core/router/provider/IXsProvider;", "getIXsProvider", "()Lcom/tpln/core/router/provider/IXsProvider;", "setIXsProvider", "(Lcom/tpln/core/router/provider/IXsProvider;)V", "invalidTime", "isScreenOn", "isSkipDone", "isTimePause", "lexiconProvider", "Lcom/tpln/core/router/provider/LexiconProvider;", "kotlin.jvm.PlatformType", "listenEntity", "Lcom/tpln/exam/listening/bean/ListenEntity;", "listenProgressId", "", "listeningId", "mCacheUtil", "Lcom/tpln/exam/listening/utils/ListenProgressCacheUtil;", "getMCacheUtil", "()Lcom/tpln/exam/listening/utils/ListenProgressCacheUtil;", "mCacheUtil$delegate", "Lkotlin/Lazy;", "mOldCache", "Lcom/tpln/exam/listening/utils/ListenProgress;", "mScreenObserver", "Lcom/tpln/exam/listening/callback/ScreenObserver;", "mTimeLimit", "maxTime", "mediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "moduleProgress", "mp3List", "", "Lcom/tpln/exam/listening/bean/Mp3Bean;", "passCnt", "playStatu", "Ljava/lang/Integer;", "playingBean", "provinceId", "readSecond", "resourcesType", "searchDialog", "Lcom/tpln/exam/listening/dialog/SearchWordDialog;", "searchcontent", "seniorSentenceNum", "serverName", "skipDialog", "skipDialogFromISprint", "Lcom/tpln/exam/listening/dialog/TipsOneBtnDialog;", "sprintListenTotalTime", "sprintReadModeTime1", "sprintReadModeTime2", "sprintReadModeTime3", "sprintScore1", "sprintScore2", "sprintScore3", "sprintTimes1", "sprintTimes2", "sprintTimes3", "startDuration", "startTotalDuration", "startValidTime", "studentId", "textToSeechModel", "Lcom/tpln/exam/listening/utils/tts/SystemTextToSeechModel;", "timingObserver", "Lcom/tpln/core/utils/timing/TimingObserver;", "totalNum", "totalSecond", "totalValidTime", "translateSelectUtils", "Lcom/tpln/exam/listening/utils/TranslateSelectUtils;", "viewModel", "Lcom/tpln/exam/listening/viewmodel/ListeningViewmodel;", "getViewModel", "()Lcom/tpln/exam/listening/viewmodel/ListeningViewmodel;", "viewModel$delegate", "xsContent", "addTimerObserver", "", "back", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "changeImgs", "checkPassCount", "downloadListeningMp3", "downloadPath", "unZipPwd", "getLayoutId", "initData", "initObserve", "initView", "isKeepScreenOn", "isShowRetryButton", "keepScreenOnSpaceTime", "onBackPressed", "onCompleted", "onDestroy", "onPause", "onPrepared", "onRequestPermissionsResult", "requestCode", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onResume", "onScreenOff", "onScreenOn", "onStop", "onUserPresent", "play", "preparePlayNext", "isNext", "releaseXsEngine", "saveCache", "saveRetellType", "showSkipDialog", "showSkipDialogFromISprint", "startTiming", "startXsEngine", "content", "stopTiming", "timingRunning", "xsOnResult", "score", "newScore", "exam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "听力跟读页", path = "/exam/listeningRepeat")
/* compiled from: ListeningActivity.kt */
public final class ListeningActivity extends UiStateActivity<ActivityListeningBinding> implements ScreenStateListener {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private int advancedRetell;
    private int baseScore;
    @Nullable
    private EngineResultCallback callback;
    private boolean canBack;
    private int currentIndex;
    private int currentReadMode;
    private boolean defaultPass;
    private long endDuration;
    private long endValidTime;
    private long endtTotalDuration;
    @Nullable
    private TipsTwoBtnDialog errorDialog;
    @Nullable
    private TipsTwoBtnDialog exitDialog;
    @Nullable
    private IXsProvider iXsProvider;
    private long invalidTime;
    private boolean isScreenOn;
    private boolean isSkipDone;
    private boolean isTimePause;
    private LexiconProvider lexiconProvider;
    @Nullable
    private ListenEntity listenEntity;
    @NotNull
    private String listenProgressId;
    @NotNull
    private String listeningId;
    @NotNull
    private final Lazy mCacheUtil$delegate;
    @Nullable
    private ListenProgress mOldCache;
    @Nullable
    private ScreenObserver mScreenObserver;
    private long mTimeLimit;
    private long maxTime;
    @NotNull
    private MediaPlayerUtil mediaPlayerUtil;
    @NotNull
    private String moduleProgress;
    @Nullable
    private List<Mp3Bean> mp3List;
    private int passCnt;
    @Nullable
    private Integer playStatu;
    @Nullable
    private Mp3Bean playingBean;
    @NotNull
    private String provinceId;
    @NotNull
    private String readSecond;
    @NotNull
    private String resourcesType;
    @Nullable
    private SearchWordDialog searchDialog;
    @NotNull
    private String searchcontent;
    private int seniorSentenceNum;
    @NotNull
    private String serverName;
    @Nullable
    private TipsTwoBtnDialog skipDialog;
    @Nullable
    private TipsOneBtnDialog skipDialogFromISprint;
    private long sprintListenTotalTime;
    private long sprintReadModeTime1;
    private long sprintReadModeTime2;
    private long sprintReadModeTime3;
    private int sprintScore1;
    private int sprintScore2;
    private int sprintScore3;
    private int sprintTimes1;
    private int sprintTimes2;
    private int sprintTimes3;
    private long startDuration;
    private long startTotalDuration;
    private long startValidTime;
    @NotNull
    private String studentId;
    @Nullable
    private SystemTextToSeechModel textToSeechModel;
    @NotNull
    private TimingObserver timingObserver;
    @NotNull
    private String totalNum;
    @NotNull
    private String totalSecond;
    private long totalValidTime;
    @NotNull
    private TranslateSelectUtils translateSelectUtils;
    @NotNull
    private final Lazy viewModel$delegate;
    @NotNull
    private String xsContent;

    public static /* synthetic */ void a(ListeningActivity listeningActivity, Result result) {
    }

    public static final /* synthetic */ void access$changeImgs(ListeningActivity listeningActivity) {
    }

    public static final /* synthetic */ void access$onCompleted(ListeningActivity listeningActivity) {
    }

    public static final /* synthetic */ void access$onPrepared(ListeningActivity listeningActivity) {
    }

    public static final /* synthetic */ void access$play(ListeningActivity listeningActivity) {
    }

    public static final /* synthetic */ void access$preparePlayNext(ListeningActivity listeningActivity, boolean z) {
    }

    public static final /* synthetic */ void access$saveCache(ListeningActivity listeningActivity) {
    }

    public static final /* synthetic */ void access$saveRetellType(ListeningActivity listeningActivity) {
    }

    public static final /* synthetic */ void access$setAdvancedRetell$p(ListeningActivity listeningActivity, int i) {
    }

    public static final /* synthetic */ void access$setCanBack$p(ListeningActivity listeningActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setCurrentIndex$p(ListeningActivity listeningActivity, int i) {
    }

    public static final /* synthetic */ void access$setCurrentReadMode$p(ListeningActivity listeningActivity, int i) {
    }

    public static final /* synthetic */ void access$setEndDuration$p(ListeningActivity listeningActivity, long j) {
    }

    public static final /* synthetic */ void access$setEndtTotalDuration$p(ListeningActivity listeningActivity, long j) {
    }

    public static final /* synthetic */ void access$setErrorDialog$p(ListeningActivity listeningActivity, TipsTwoBtnDialog tipsTwoBtnDialog) {
    }

    public static final /* synthetic */ void access$setInvalidTime$p(ListeningActivity listeningActivity, long j) {
    }

    public static final /* synthetic */ void access$setMOldCache$p(ListeningActivity listeningActivity, ListenProgress listenProgress) {
    }

    public static final /* synthetic */ void access$setMTimeLimit$p(ListeningActivity listeningActivity, long j) {
    }

    public static final /* synthetic */ void access$setMp3List$p(ListeningActivity listeningActivity, List list) {
    }

    public static final /* synthetic */ void access$setPassCnt$p(ListeningActivity listeningActivity, int i) {
    }

    public static final /* synthetic */ void access$setPlayStatu$p(ListeningActivity listeningActivity, Integer num) {
    }

    public static final /* synthetic */ void access$setReadSecond$p(ListeningActivity listeningActivity, String str) {
    }

    public static final /* synthetic */ void access$setSearchDialog$p(ListeningActivity listeningActivity, SearchWordDialog searchWordDialog) {
    }

    public static final /* synthetic */ void access$setSearchcontent$p(ListeningActivity listeningActivity, String str) {
    }

    public static final /* synthetic */ void access$setSeniorSentenceNum$p(ListeningActivity listeningActivity, int i) {
    }

    public static final /* synthetic */ void access$setSkipDone$p(ListeningActivity listeningActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setSprintListenTotalTime$p(ListeningActivity listeningActivity, long j) {
    }

    public static final /* synthetic */ void access$setSprintReadModeTime1$p(ListeningActivity listeningActivity, long j) {
    }

    public static final /* synthetic */ void access$setSprintReadModeTime2$p(ListeningActivity listeningActivity, long j) {
    }

    public static final /* synthetic */ void access$setSprintReadModeTime3$p(ListeningActivity listeningActivity, long j) {
    }

    public static final /* synthetic */ void access$setStartDuration$p(ListeningActivity listeningActivity, long j) {
    }

    public static final /* synthetic */ void access$setStartTotalDuration$p(ListeningActivity listeningActivity, long j) {
    }

    public static final /* synthetic */ void access$setTotalSecond$p(ListeningActivity listeningActivity, String str) {
    }

    public static final /* synthetic */ void access$showSkipDialog(ListeningActivity listeningActivity) {
    }

    public static final /* synthetic */ void access$showSkipDialogFromISprint(ListeningActivity listeningActivity) {
    }

    public static final /* synthetic */ void access$startTiming(ListeningActivity listeningActivity) {
    }

    public static final /* synthetic */ void access$stopTiming(ListeningActivity listeningActivity) {
    }

    public static final /* synthetic */ void access$xsOnResult(ListeningActivity listeningActivity, int i, int i2) {
    }

    private final void addTimerObserver() {
    }

    public static /* synthetic */ void b(ListeningActivity listeningActivity, Result result) {
    }

    private final void back() {
    }

    public static /* synthetic */ void c(ListeningActivity listeningActivity, Result result) {
    }

    private final void changeImgs() {
    }

    public static /* synthetic */ void d(ListeningActivity listeningActivity, Result result) {
    }

    private final void downloadListeningMp3(String str, String str2) {
    }

    private final ListenProgressCacheUtil getMCacheUtil() {
        return null;
    }

    private final ListeningViewmodel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m256initObserve$lambda-1(ListeningActivity listeningActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m257initObserve$lambda-3(ListeningActivity listeningActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-4 */
    private static final void m258initObserve$lambda-4(ListeningActivity listeningActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-6 */
    private static final void m259initObserve$lambda-6(ListeningActivity listeningActivity, Result result) {
    }

    private final void onCompleted() {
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
    @android.annotation.SuppressLint({"SetTextI18n"})
    private final void play() {
        /*
        r13 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.listening.activity.ListeningActivity.play():void");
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
    private final boolean preparePlayNext(boolean r7) {
        /*
        r6 = this;
        return;	 Catch:{ Exception -> 0x016a }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.listening.activity.ListeningActivity.preparePlayNext(boolean):boolean");
    }

    private final void releaseXsEngine() {
    }

    private final void saveCache() {
    }

    private final void saveRetellType() {
    }

    private final void showSkipDialog() {
    }

    private final void showSkipDialogFromISprint() {
    }

    private final void startTiming() {
    }

    private final void startXsEngine(String str) {
    }

    private final void stopTiming() {
    }

    private final boolean timingRunning() {
        return false;
    }

    private final void xsOnResult(int i, int i2) {
    }

    static /* synthetic */ void xsOnResult$default(ListeningActivity listeningActivity, int i, int i2, int i3, Object obj) {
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

    public final void checkPassCount() {
    }

    @Nullable
    public final EngineResultCallback getCallback() {
        return null;
    }

    @Nullable
    public final IXsProvider getIXsProvider() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public void initData() {
    }

    @SuppressLint({"SetTextI18n"})
    public void initObserve() {
    }

    public void initView() {
    }

    public boolean isKeepScreenOn() {
        return true;
    }

    public boolean isShowRetryButton() {
        return true;
    }

    public long keepScreenOnSpaceTime() {
        return 0;
    }

    public void onBackPressed() {
    }

    protected void onDestroy() {
    }

    protected void onPause() {
    }

    public void onRequestPermissionsResult(int i, @NotNull String[] strArr, @NotNull int[] iArr) {
    }

    protected void onResume() {
    }

    public void onScreenOff() {
    }

    public void onScreenOn() {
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
    protected void onStop() {
        /*
        r11 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.listening.activity.ListeningActivity.onStop():void");
    }

    public void onUserPresent() {
    }

    public final void setCallback(@Nullable EngineResultCallback engineResultCallback) {
    }

    public final void setIXsProvider(@Nullable IXsProvider iXsProvider) {
    }
}