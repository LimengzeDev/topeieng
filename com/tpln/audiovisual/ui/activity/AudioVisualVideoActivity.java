package com.tpln.audiovisual.ui.activity;

import android.animation.AnimatorSet;
import android.app.Dialog;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliyun.player.IPlayer.OnCompletionListener;
import com.aliyun.player.IPlayer.OnSeekCompleteListener;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.readapp.audiovisual.ui.video.QIMNewAliyunVodPlayerView;
import com.tpln.audiovisual.GameVideoCacheMode;
import com.tpln.audiovisual.databinding.ActivityAudioVisualVideoV4Binding;
import com.tpln.audiovisual.model.AudioVisualGameEntryStepModel;
import com.tpln.audiovisual.ui.databases.InitiationRecord;
import com.tpln.audiovisual.viewmodel.AudioVisualGameViewModel;
import com.tpln.core.router.provider.SmartGoHomeService;
import com.tpln.core.utils.ScreenStatusListener;
import com.tpln.core.utils.net.NetChangeWatcher;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.player.ali.widget.AliyunVodPlayerView.OnPlayStateBtnClickListener;
import com.tpln.view.dialog.EnCommonTipsDialog;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Metadata;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\b¨\u0001©\u0001ª\u0001«\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\\\u001a\u00020]H\u0002J\b\u0010^\u001a\u00020_H\u0016J\b\u0010`\u001a\u00020]H\u0002J\b\u0010a\u001a\u00020]H\u0002J\b\u0010b\u001a\u00020]H\u0002J\u0010\u0010c\u001a\u00020]2\u0006\u0010d\u001a\u00020\u001dH\u0002J\b\u0010e\u001a\u00020]H\u0016J\b\u0010f\u001a\u00020]H\u0002J\u0010\u0010g\u001a\u00020]2\u0006\u0010h\u001a\u00020iH\u0002J\b\u0010j\u001a\u00020\u0006H\u0016J\b\u0010k\u001a\u00020]H\u0002J\b\u0010l\u001a\u00020]H\u0002J\b\u0010m\u001a\u00020]H\u0002J\b\u0010n\u001a\u00020]H\u0002J\b\u0010o\u001a\u00020]H\u0016J\u001a\u0010p\u001a\u00020]2\b\u0010q\u001a\u0004\u0018\u00010(2\u0006\u0010r\u001a\u00020\u0006H\u0002J\b\u0010s\u001a\u00020]H\u0002J\b\u0010t\u001a\u00020]H\u0016J\u0010\u0010u\u001a\u00020]2\u0006\u0010v\u001a\u00020[H\u0002J\u0018\u0010w\u001a\u00020]2\u0006\u0010x\u001a\u00020(2\u0006\u0010a\u001a\u00020\u001dH\u0002J\b\u0010y\u001a\u00020]H\u0016J\b\u0010z\u001a\u00020\u001dH\u0016J\b\u0010{\u001a\u00020\u000bH\u0016J\u0012\u0010|\u001a\u00020]2\b\u0010}\u001a\u0004\u0018\u00010~H\u0014J\b\u0010\u001a\u00020]H\u0014J\u001e\u0010\u0001\u001a\u00020\u001d2\u0007\u0010\u0001\u001a\u00020\u00062\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0016J\u0015\u0010\u0001\u001a\u00020]2\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0014J\t\u0010\u0001\u001a\u00020]H\u0014J\t\u0010\u0001\u001a\u00020]H\u0014J\t\u0010\u0001\u001a\u00020]H\u0014J\t\u0010\u0001\u001a\u00020]H\u0014J\u0010\u0010\u0001\u001a\u00020]2\u0007\u0010\u0001\u001a\u00020\u0012J\u0013\u0010\u0001\u001a\u00030\u00012\t\u0010\u0001\u001a\u0004\u0018\u00010\u0012J\u0012\u0010\u0001\u001a\u00020]2\u0007\u0010\u0001\u001a\u00020\u0012H\u0002J\t\u0010\u0001\u001a\u00020]H\u0002J\t\u0010\u0001\u001a\u00020]H\u0002J\u0012\u0010\u0001\u001a\u00020]2\u0007\u0010\u0001\u001a\u00020\u0012H\u0002J\u0012\u0010\u0001\u001a\u00020]2\u0007\u0010\u0001\u001a\u00020\u000bH\u0016J\u0007\u0010\u0001\u001a\u00020]J\u0007\u0010\u0001\u001a\u00020]J\t\u0010\u0001\u001a\u00020]H\u0002J\t\u0010\u0001\u001a\u00020]H\u0002J\t\u0010\u0001\u001a\u00020]H\u0002J\t\u0010\u0001\u001a\u00020]H\u0002J\u0012\u0010\u0001\u001a\u00020]2\u0007\u0010\u0001\u001a\u00020\u0012H\u0002J\t\u0010\u0001\u001a\u00020]H\u0002J\u0007\u0010 \u0001\u001a\u00020]J\u0007\u0010¡\u0001\u001a\u00020]J\t\u0010¢\u0001\u001a\u00020]H\u0002J\t\u0010£\u0001\u001a\u00020]H\u0002J\t\u0010¤\u0001\u001a\u00020]H\u0002J\t\u0010¥\u0001\u001a\u00020]H\u0002J\t\u0010¦\u0001\u001a\u00020]H\u0002J\t\u0010§\u0001\u001a\u00020]H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006XD¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006XD¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006XD¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bXD¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006XD¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001dX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020!X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u001dX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u001dX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u001dX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u001dX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020!X\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u00010#X\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u00010%X\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u000e¢\u0006\u0002\n\u0000R\u001c\u00107\u001a\u0004\u0018\u000108X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u001dX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010BX\u000e¢\u0006\u0002\n\u0000R\u001d\u0010C\u001a\u0004\u0018\u00010D8BX\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bE\u0010FR\u0014\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000b0JX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u001dX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010R\u001a\u00020S8BX\u0002¢\u0006\f\n\u0004\bV\u0010H\u001a\u0004\bT\u0010UR\u0014\u0010W\u001a\b\u0018\u00010XR\u00020\u0000X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Z\u001a\u0004\u0018\u00010[X\u000e¢\u0006\u0002\n\u0000¨\u0006¬\u0001"}, d2 = {"Lcom/tpln/audiovisual/ui/activity/AudioVisualVideoActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/audiovisual/databinding/ActivityAudioVisualVideoV4Binding;", "Lme/jessyan/autosize/internal/CancelAdapt;", "()V", "COUNT_DOWN_TYPE1", "", "COUNT_DOWN_TYPE1_TIME_DEFAULT", "COUNT_UP_TYPE2", "PLUS_EFFECTIVE_TIME", "TIMER_DELAY", "", "handler", "Landroid/os/Handler;", "mAge", "mAudioPlayer", "Landroid/media/MediaPlayer;", "mAudioSource", "", "mBtnContinue", "Landroid/widget/TextView;", "mBtnKnown", "mBtnSexAnimatorSet", "Landroid/animation/AnimatorSet;", "mCacheMode", "Lcom/tpln/audiovisual/GameVideoCacheMode;", "mClKnown", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mClickPauseBtn", "", "mCurrentDialogStatus", "mCurrentPass", "mEffectiveTime", "Ljava/util/concurrent/atomic/AtomicInteger;", "mEffectiveTimer", "Ljava/util/Timer;", "mEffectiveTimerTask", "Ljava/util/TimerTask;", "mFlagFinishedVideoPart", "mGameEntryStepData", "Lcom/tpln/audiovisual/model/AudioVisualGameEntryStepModel;", "mInValidTime", "mIsCompletion", "mIsDeductionAllowed", "mIsFavorite", "mIsPrepared", "mIsScreenOff", "mLastClick", "mLeaveTime", "mLeaveTimeCount", "mLeaveTimer", "mLeaveTimerTask", "mLeftTime", "mNetChangeWatcher", "Lcom/tpln/core/utils/net/NetChangeWatcher;", "mNetWifiDialog", "Lcom/tpln/view/dialog/EnCommonTipsDialog;", "getMNetWifiDialog", "()Lcom/tpln/view/dialog/EnCommonTipsDialog;", "setMNetWifiDialog", "(Lcom/tpln/view/dialog/EnCommonTipsDialog;)V", "mNoClickDialog", "Landroid/app/Dialog;", "mPageIsVisible", "mPrePageOrientation", "mScreenStatusController", "Lcom/tpln/core/utils/ScreenStatusListener;", "mSmartService", "Lcom/tpln/core/router/provider/SmartGoHomeService;", "getMSmartService", "()Lcom/tpln/core/router/provider/SmartGoHomeService;", "mSmartService$delegate", "Lkotlin/Lazy;", "mStartedVideo", "", "mTotalLoadingViewInValidTime", "mTotalLoadingViewInValidTimeEnd", "mTotalLoadingViewInValidTimeStart", "mTvCountDown", "mTvCountUp", "mVideoPaused", "mVideoUrl", "mViewModel", "Lcom/tpln/audiovisual/viewmodel/AudioVisualGameViewModel;", "getMViewModel", "()Lcom/tpln/audiovisual/viewmodel/AudioVisualGameViewModel;", "mViewModel$delegate", "myRunnable", "Lcom/tpln/audiovisual/ui/activity/AudioVisualVideoActivity$MyRunnable;", "onResumeTimes", "qimVideoAliyun", "Lcom/tope365/readapp/audiovisual/ui/video/QIMNewAliyunVodPlayerView;", "backVideo", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "checkGuide", "clickNext", "clickSendDelayed", "completeOnce", "isSuccess", "finish", "firstPrepared", "floatAnim", "view", "Landroid/view/View;", "getLayoutId", "hideBottomUIMenu", "hideGuide", "hideKeyDown", "initAndPlayVideo", "initData", "initIntentData", "audioVisualGameEntryStepModel", "prePageOrientation", "initNoClickDialog", "initObserve", "initPlayerViewListener", "player", "initStepData", "entryStepData", "initView", "isKeepScreenOn", "keepScreenOnSpaceTime", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onNewIntent", "intent", "Landroid/content/Intent;", "onPause", "onRestart", "onResume", "onStop", "onVideoCompletion", "type", "params", "Lcom/tpln/audiovisual/ui/databases/InitiationRecord;", "paramType", "playNotification", "path", "registerScreen", "releaseGuideAudio", "saveRecord", "sensorsLeave", "duration", "setData", "setListener", "showExitDialog", "showGuide", "showNetErrorDialog", "showNoClick", "showTipDialog", "alertText", "skipPrePageOrientationFinish", "startEffectiveTimer", "startTimer", "stopEffectiveTimer", "stopTimer", "unregisterScreen", "updateEffectiveTime", "updateInvalidTimeWhenLoading", "updateTotalLoadingViewInvalidTime", "MyPlayStateBtnClickListener", "MyRunnable", "MySeekCompleteListener", "VideoPlayerCompletionListener", "audiovisual_englishDebug"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: AudioVisualVideoActivity.kt */
public final class AudioVisualVideoActivity extends UiStateActivity<ActivityAudioVisualVideoV4Binding> implements CancelAdapt {
    private final int COUNT_DOWN_TYPE1;
    private final int COUNT_DOWN_TYPE1_TIME_DEFAULT;
    private final int COUNT_UP_TYPE2;
    private final int PLUS_EFFECTIVE_TIME;
    private final long TIMER_DELAY;
    @NotNull
    private final Handler handler;
    private final int mAge;
    @Nullable
    private MediaPlayer mAudioPlayer;
    @NotNull
    private String mAudioSource;
    @Nullable
    private TextView mBtnContinue;
    @Nullable
    private TextView mBtnKnown;
    @Nullable
    private AnimatorSet mBtnSexAnimatorSet;
    @NotNull
    private final GameVideoCacheMode mCacheMode;
    @Nullable
    private ConstraintLayout mClKnown;
    private boolean mClickPauseBtn;
    private int mCurrentDialogStatus;
    private int mCurrentPass;
    @NotNull
    private final AtomicInteger mEffectiveTime;
    @Nullable
    private Timer mEffectiveTimer;
    @Nullable
    private TimerTask mEffectiveTimerTask;
    private volatile boolean mFlagFinishedVideoPart;
    private AudioVisualGameEntryStepModel mGameEntryStepData;
    @NotNull
    private final AtomicInteger mInValidTime;
    private volatile boolean mIsCompletion;
    private boolean mIsDeductionAllowed;
    private int mIsFavorite;
    private volatile boolean mIsPrepared;
    private volatile boolean mIsScreenOff;
    private long mLastClick;
    @NotNull
    private final AtomicInteger mLeaveTime;
    private int mLeaveTimeCount;
    @Nullable
    private Timer mLeaveTimer;
    @Nullable
    private TimerTask mLeaveTimerTask;
    private int mLeftTime;
    @Nullable
    private NetChangeWatcher mNetChangeWatcher;
    @Nullable
    private EnCommonTipsDialog mNetWifiDialog;
    @Nullable
    private Dialog mNoClickDialog;
    private volatile boolean mPageIsVisible;
    private int mPrePageOrientation;
    @Nullable
    private ScreenStatusListener mScreenStatusController;
    @NotNull
    private final Lazy mSmartService$delegate;
    @NotNull
    private final List<Long> mStartedVideo;
    private long mTotalLoadingViewInValidTime;
    private long mTotalLoadingViewInValidTimeEnd;
    private long mTotalLoadingViewInValidTimeStart;
    @Nullable
    private TextView mTvCountDown;
    @Nullable
    private TextView mTvCountUp;
    private volatile boolean mVideoPaused;
    @NotNull
    private String mVideoUrl;
    @NotNull
    private final Lazy mViewModel$delegate;
    @Nullable
    private MyRunnable myRunnable;
    private int onResumeTimes;
    @Nullable
    private QIMNewAliyunVodPlayerView qimVideoAliyun;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tpln/audiovisual/ui/activity/AudioVisualVideoActivity$MyPlayStateBtnClickListener;", "Lcom/tpln/player/ali/widget/AliyunVodPlayerView$OnPlayStateBtnClickListener;", "(Lcom/tpln/audiovisual/ui/activity/AudioVisualVideoActivity;)V", "onPlayBtnClick", "", "playerState", "", "audiovisual_englishDebug"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: AudioVisualVideoActivity.kt */
    private final class MyPlayStateBtnClickListener implements OnPlayStateBtnClickListener {
        final /* synthetic */ AudioVisualVideoActivity this$0;

        public MyPlayStateBtnClickListener(AudioVisualVideoActivity audioVisualVideoActivity) {
        }

        public void onPlayBtnClick(int i) {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/tpln/audiovisual/ui/activity/AudioVisualVideoActivity$MyRunnable;", "Ljava/lang/Runnable;", "(Lcom/tpln/audiovisual/ui/activity/AudioVisualVideoActivity;)V", "run", "", "audiovisual_englishDebug"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: AudioVisualVideoActivity.kt */
    private final class MyRunnable implements Runnable {
        final /* synthetic */ AudioVisualVideoActivity this$0;

        public MyRunnable(AudioVisualVideoActivity audioVisualVideoActivity) {
        }

        public void run() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/tpln/audiovisual/ui/activity/AudioVisualVideoActivity$MySeekCompleteListener;", "Lcom/aliyun/player/IPlayer$OnSeekCompleteListener;", "(Lcom/tpln/audiovisual/ui/activity/AudioVisualVideoActivity;)V", "onSeekComplete", "", "audiovisual_englishDebug"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: AudioVisualVideoActivity.kt */
    private final class MySeekCompleteListener implements OnSeekCompleteListener {
        final /* synthetic */ AudioVisualVideoActivity this$0;

        public MySeekCompleteListener(AudioVisualVideoActivity audioVisualVideoActivity) {
        }

        public void onSeekComplete() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/tpln/audiovisual/ui/activity/AudioVisualVideoActivity$VideoPlayerCompletionListener;", "Lcom/aliyun/player/IPlayer$OnCompletionListener;", "(Lcom/tpln/audiovisual/ui/activity/AudioVisualVideoActivity;)V", "onCompletion", "", "audiovisual_englishDebug"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: AudioVisualVideoActivity.kt */
    private final class VideoPlayerCompletionListener implements OnCompletionListener {
        final /* synthetic */ AudioVisualVideoActivity this$0;

        public VideoPlayerCompletionListener(AudioVisualVideoActivity audioVisualVideoActivity) {
        }

        public void onCompletion() {
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: AudioVisualVideoActivity.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GameVideoCacheMode.values().length];
            iArr[GameVideoCacheMode.CACHE_STATUS_NORMAL.ordinal()] = 1;
            iArr[GameVideoCacheMode.CACHE_STATUS_LOCAL.ordinal()] = 2;
            iArr[GameVideoCacheMode.CACHE_STATUS_VIDEO_CACHE.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void a(View view) {
    }

    public static final /* synthetic */ void access$backVideo(AudioVisualVideoActivity audioVisualVideoActivity) {
    }

    public static final /* synthetic */ void access$clickNext(AudioVisualVideoActivity audioVisualVideoActivity) {
    }

    public static final /* synthetic */ void access$clickSendDelayed(AudioVisualVideoActivity audioVisualVideoActivity) {
    }

    public static final /* synthetic */ void access$completeOnce(AudioVisualVideoActivity audioVisualVideoActivity, boolean z) {
    }

    public static final /* synthetic */ void access$firstPrepared(AudioVisualVideoActivity audioVisualVideoActivity) {
    }

    public static final /* synthetic */ void access$hideBottomUIMenu(AudioVisualVideoActivity audioVisualVideoActivity) {
    }

    public static final /* synthetic */ void access$hideKeyDown(AudioVisualVideoActivity audioVisualVideoActivity) {
    }

    public static final /* synthetic */ void access$releaseGuideAudio(AudioVisualVideoActivity audioVisualVideoActivity) {
    }

    public static final /* synthetic */ void access$setMClickPauseBtn$p(AudioVisualVideoActivity audioVisualVideoActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMCurrentDialogStatus$p(AudioVisualVideoActivity audioVisualVideoActivity, int i) {
    }

    public static final /* synthetic */ void access$setMFlagFinishedVideoPart$p(AudioVisualVideoActivity audioVisualVideoActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMIsCompletion$p(AudioVisualVideoActivity audioVisualVideoActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMIsScreenOff$p(AudioVisualVideoActivity audioVisualVideoActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMLeaveTimeCount$p(AudioVisualVideoActivity audioVisualVideoActivity, int i) {
    }

    public static final /* synthetic */ void access$setMLeftTime$p(AudioVisualVideoActivity audioVisualVideoActivity, int i) {
    }

    public static final /* synthetic */ void access$setMVideoPaused$p(AudioVisualVideoActivity audioVisualVideoActivity, boolean z) {
    }

    public static final /* synthetic */ void access$showExitDialog(AudioVisualVideoActivity audioVisualVideoActivity) {
    }

    public static final /* synthetic */ void access$showNoClick(AudioVisualVideoActivity audioVisualVideoActivity) {
    }

    public static final /* synthetic */ void access$showTipDialog(AudioVisualVideoActivity audioVisualVideoActivity, String str) {
    }

    public static final /* synthetic */ void access$stopEffectiveTimer(AudioVisualVideoActivity audioVisualVideoActivity) {
    }

    public static final /* synthetic */ void access$stopTimer(AudioVisualVideoActivity audioVisualVideoActivity) {
    }

    public static final /* synthetic */ void access$updateEffectiveTime(AudioVisualVideoActivity audioVisualVideoActivity) {
    }

    public static final /* synthetic */ void access$updateInvalidTimeWhenLoading(AudioVisualVideoActivity audioVisualVideoActivity) {
    }

    public static final /* synthetic */ void access$updateTotalLoadingViewInvalidTime(AudioVisualVideoActivity audioVisualVideoActivity) {
    }

    public static /* synthetic */ void b(AudioVisualVideoActivity audioVisualVideoActivity) {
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
    private final void backVideo() {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x0036 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.audiovisual.ui.activity.AudioVisualVideoActivity.backVideo():void");
    }

    public static /* synthetic */ void c(AudioVisualVideoActivity audioVisualVideoActivity, Result result) {
    }

    private final void checkGuide() {
    }

    /* renamed from: checkGuide$lambda-10$lambda-9 */
    private static final void m60checkGuide$lambda-10$lambda-9(AudioVisualVideoActivity audioVisualVideoActivity) {
    }

    private final void clickNext() {
    }

    private final void clickSendDelayed() {
    }

    private final void completeOnce(boolean z) {
    }

    public static /* synthetic */ void d(AudioVisualVideoActivity audioVisualVideoActivity) {
    }

    public static /* synthetic */ void f(AudioVisualVideoActivity audioVisualVideoActivity, Result result) {
    }

    private final void firstPrepared() {
    }

    private final void floatAnim(View view) {
    }

    private final SmartGoHomeService getMSmartService() {
        return null;
    }

    private final AudioVisualGameViewModel getMViewModel() {
        return null;
    }

    public static /* synthetic */ void h(AudioVisualVideoActivity audioVisualVideoActivity, Result result) {
    }

    private final void hideBottomUIMenu() {
    }

    private final void hideGuide() {
    }

    private final void hideKeyDown() {
    }

    public static /* synthetic */ void i(AudioVisualVideoActivity audioVisualVideoActivity, MediaPlayer mediaPlayer) {
    }

    private final void initAndPlayVideo() {
    }

    private final void initIntentData(AudioVisualGameEntryStepModel audioVisualGameEntryStepModel, int i) {
    }

    private final void initNoClickDialog() {
    }

    /* renamed from: initObserve$lambda-18 */
    private static final void m61initObserve$lambda-18(AudioVisualVideoActivity audioVisualVideoActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-19 */
    private static final void m62initObserve$lambda-19(AudioVisualVideoActivity audioVisualVideoActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-21 */
    private static final void m63initObserve$lambda-21(AudioVisualVideoActivity audioVisualVideoActivity, Result result) {
    }

    private final void initPlayerViewListener(QIMNewAliyunVodPlayerView qIMNewAliyunVodPlayerView) {
    }

    /* renamed from: initPlayerViewListener$lambda-5 */
    private static final void m64initPlayerViewListener$lambda-5() {
    }

    /* renamed from: initPlayerViewListener$lambda-6 */
    private static final void m65initPlayerViewListener$lambda-6(AudioVisualVideoActivity audioVisualVideoActivity, QIMNewAliyunVodPlayerView qIMNewAliyunVodPlayerView, boolean z) {
    }

    /* renamed from: initPlayerViewListener$lambda-7 */
    private static final void m66initPlayerViewListener$lambda-7(AudioVisualVideoActivity audioVisualVideoActivity) {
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
    private final void initStepData(com.tpln.audiovisual.model.AudioVisualGameEntryStepModel r14, boolean r15) {
        /*
        r13 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.audiovisual.ui.activity.AudioVisualVideoActivity.initStepData(com.tpln.audiovisual.model.AudioVisualGameEntryStepModel, boolean):void");
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-1 */
    private static final void m67initView$lambda-1(View view) {
    }

    /* renamed from: initView$lambda-2 */
    private static final boolean m68initView$lambda-2(View view, MotionEvent motionEvent) {
        return false;
    }

    public static /* synthetic */ void j(AudioVisualVideoActivity audioVisualVideoActivity, QIMNewAliyunVodPlayerView qIMNewAliyunVodPlayerView, boolean z) {
    }

    public static /* synthetic */ void k(AudioVisualVideoActivity audioVisualVideoActivity) {
    }

    public static /* synthetic */ void l() {
    }

    public static /* synthetic */ void m(AudioVisualVideoActivity audioVisualVideoActivity, MediaPlayer mediaPlayer) {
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
    private final void playNotification(java.lang.String r8) {
        /*
        r7 = this;
        return;	 Catch:{ Exception -> 0x0075 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.audiovisual.ui.activity.AudioVisualVideoActivity.playNotification(java.lang.String):void");
    }

    /* renamed from: playNotification$lambda-12 */
    private static final void m69playNotification$lambda-12(AudioVisualVideoActivity audioVisualVideoActivity, MediaPlayer mediaPlayer) {
    }

    /* renamed from: playNotification$lambda-14 */
    private static final void m70playNotification$lambda-14(AudioVisualVideoActivity audioVisualVideoActivity, MediaPlayer mediaPlayer) {
    }

    /* renamed from: playNotification$lambda-16 */
    private static final boolean m71playNotification$lambda-16(AudioVisualVideoActivity audioVisualVideoActivity, MediaPlayer mediaPlayer, int i, int i2) {
        return false;
    }

    private final void registerScreen() {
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
    private final void releaseGuideAudio() {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.audiovisual.ui.activity.AudioVisualVideoActivity.releaseGuideAudio():void");
    }

    private final void saveRecord(String str) {
    }

    private final void showExitDialog() {
    }

    private final void showGuide() {
    }

    /* renamed from: showGuide$lambda-11 */
    private static final void m72showGuide$lambda-11(AudioVisualVideoActivity audioVisualVideoActivity) {
    }

    private final void showNetErrorDialog() {
    }

    private final void showNoClick() {
    }

    private final void showTipDialog(String str) {
    }

    private final void skipPrePageOrientationFinish() {
    }

    private final void stopEffectiveTimer() {
    }

    private final void stopTimer() {
    }

    private final void unregisterScreen() {
    }

    private final void updateEffectiveTime() {
    }

    private final void updateInvalidTimeWhenLoading() {
    }

    private final void updateTotalLoadingViewInvalidTime() {
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public void finish() {
    }

    public int getLayoutId() {
        return 0;
    }

    @Nullable
    public final EnCommonTipsDialog getMNetWifiDialog() {
        return null;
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

    protected void onCreate(@Nullable Bundle bundle) {
    }

    protected void onDestroy() {
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    protected void onNewIntent(@Nullable Intent intent) {
    }

    protected void onPause() {
    }

    protected void onRestart() {
    }

    protected void onResume() {
    }

    protected void onStop() {
    }

    public final void onVideoCompletion(@NotNull String str) {
    }

    @NotNull
    public final InitiationRecord params(@Nullable String str) {
        return null;
    }

    public void sensorsLeave(long j) {
    }

    public final void setData() {
    }

    public final void setListener() {
    }

    public final void setMNetWifiDialog(@Nullable EnCommonTipsDialog enCommonTipsDialog) {
    }

    public final void startEffectiveTimer() {
    }

    public final void startTimer() {
    }
}