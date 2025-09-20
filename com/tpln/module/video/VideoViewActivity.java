package com.tpln.module.video;

import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;
import android.view.animation.Animation;
import android.view.animation.Animation.AnimationListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.mvvm.activity.StateLessActivity;
import com.tpln.refactor.databinding.VvMainBinding;
import com.tpln.view.widget.video.FullScreenVideoView;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "一般类型的视频播放页面", path = "/video/play_general")
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 I2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002HIB\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0010H\u0002J\u0010\u0010*\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010\nJ\u0010\u0010,\u001a\u00020%2\u0006\u0010-\u001a\u00020.H\u0003J\u0010\u0010/\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0010H\u0002J\b\u00100\u001a\u00020\u001fH\u0016J\u0006\u00101\u001a\u00020\u001fJ\u0006\u00102\u001a\u00020\u001fJ\u0010\u00103\u001a\u00020(2\u0006\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u00020(H\u0002J\b\u00107\u001a\u00020(H\u0016J\b\u00108\u001a\u00020(H\u0016J\b\u00109\u001a\u00020(H\u0016J\b\u0010:\u001a\u00020(H\u0016J\u0010\u0010;\u001a\u00020(2\u0006\u0010<\u001a\u00020\nH\u0016J\u0010\u0010=\u001a\u00020(2\u0006\u0010>\u001a\u00020?H\u0016J\b\u0010@\u001a\u00020(H\u0014J\b\u0010A\u001a\u00020(H\u0014J\b\u0010B\u001a\u00020(H\u0014J\b\u0010C\u001a\u00020(H\u0003J\u0010\u0010D\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010\nJ\b\u0010E\u001a\u00020(H\u0002J\b\u0010F\u001a\u00020(H\u0002J\u0010\u0010G\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fXD¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001fX\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/tpln/module/video/VideoViewActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/refactor/databinding/VvMainBinding;", "Landroid/view/View$OnClickListener;", "()V", "hideRunnable", "Ljava/lang/Runnable;", "isClick", "", "mBottomView", "Landroid/view/View;", "mDurationTime", "Landroid/widget/TextView;", "mFinishView", "Landroid/widget/RelativeLayout;", "mLastMotionX", "", "mLastMotionY", "mPlay", "Landroid/widget/ImageView;", "mPlayTime", "mSeekBar", "Landroid/widget/SeekBar;", "mSeekBarChangeListener", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "mTopView", "mTouchListener", "Landroid/view/View$OnTouchListener;", "mVideo", "Lcom/tpln/view/widget/video/FullScreenVideoView;", "orginalLight", "", "playTime", "startX", "startY", "threshold", "videoUrl", "", "width", "backward", "", "delataX", "close", "view", "formatTime", "time", "", "forward", "getLayoutId", "getVideoCurrentPosition", "getVideoDuration", "handlerMessage", "msg", "Landroid/os/Message;", "hideLayout", "initArgus", "initData", "initObserve", "initView", "onClick", "v", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "onPause", "onResume", "playVideo", "replay", "resetStatus", "showOrHide", "start", "AnimationImp", "Companion", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: VideoViewActivity.kt */
public final class VideoViewActivity extends StateLessActivity<VvMainBinding> implements OnClickListener {
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    private static final int HIDE_TIME = 3000;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Runnable hideRunnable;
    private boolean isClick;
    @Nullable
    private View mBottomView;
    @Nullable
    private TextView mDurationTime;
    @Nullable
    private RelativeLayout mFinishView;
    private float mLastMotionX;
    private float mLastMotionY;
    @Nullable
    private ImageView mPlay;
    @Nullable
    private TextView mPlayTime;
    @Nullable
    private SeekBar mSeekBar;
    @NotNull
    private final OnSeekBarChangeListener mSeekBarChangeListener;
    @Nullable
    private View mTopView;
    @NotNull
    @SuppressLint({"ClickableViewAccessibility"})
    private final OnTouchListener mTouchListener;
    @Nullable
    private FullScreenVideoView mVideo;
    private int orginalLight;
    private final int playTime;
    private int startX;
    private int startY;
    private int threshold;
    @NotNull
    private String videoUrl;
    private int width;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"Lcom/tpln/module/video/VideoViewActivity$AnimationImp;", "Landroid/view/animation/Animation$AnimationListener;", "(Lcom/tpln/module/video/VideoViewActivity;)V", "onAnimationEnd", "", "animation", "Landroid/view/animation/Animation;", "onAnimationRepeat", "onAnimationStart", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: VideoViewActivity.kt */
    private class AnimationImp implements AnimationListener {
        final /* synthetic */ VideoViewActivity this$0;

        public AnimationImp(VideoViewActivity videoViewActivity) {
        }

        public void onAnimationEnd(@NotNull Animation animation) {
        }

        public void onAnimationRepeat(@NotNull Animation animation) {
        }

        public void onAnimationStart(@NotNull Animation animation) {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/tpln/module/video/VideoViewActivity$Companion;", "", "()V", "HIDE_TIME", "", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: VideoViewActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public static /* synthetic */ void a(VideoViewActivity videoViewActivity) {
    }

    public static final /* synthetic */ void access$resetStatus(VideoViewActivity videoViewActivity) {
    }

    public static /* synthetic */ void b(VideoViewActivity videoViewActivity, MediaPlayer mediaPlayer) {
    }

    private final void backward(float f) {
    }

    public static /* synthetic */ void c(VideoViewActivity videoViewActivity, MediaPlayer mediaPlayer) {
    }

    public static /* synthetic */ void d(VideoViewActivity videoViewActivity) {
    }

    @SuppressLint({"SimpleDateFormat"})
    private final String formatTime(long j) {
        return null;
    }

    private final void forward(float f) {
    }

    private final void hideLayout() {
    }

    /* renamed from: hideRunnable$lambda-2 */
    private static final void m432hideRunnable$lambda-2(VideoViewActivity videoViewActivity) {
    }

    /* renamed from: mTouchListener$lambda-3 */
    private static final boolean m433mTouchListener$lambda-3(VideoViewActivity videoViewActivity, View view, MotionEvent motionEvent) {
        return false;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void playVideo() {
    }

    /* renamed from: playVideo$lambda-0 */
    private static final void m434playVideo$lambda-0(VideoViewActivity videoViewActivity, MediaPlayer mediaPlayer) {
    }

    /* renamed from: playVideo$lambda-1 */
    private static final void m435playVideo$lambda-1(VideoViewActivity videoViewActivity, MediaPlayer mediaPlayer) {
    }

    private final void resetStatus() {
    }

    /* renamed from: resetStatus$lambda-4 */
    private static final void m436resetStatus$lambda-4(VideoViewActivity videoViewActivity) {
    }

    private final void showOrHide() {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    public final void close(@Nullable View view) {
    }

    public int getLayoutId() {
        return 0;
    }

    public final int getVideoCurrentPosition() {
        return 0;
    }

    public final int getVideoDuration() {
        return 0;
    }

    public void handlerMessage(@NotNull Message message) {
    }

    public void initArgus() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    @SensorsDataInstrumented
    public void onClick(@NotNull View view) {
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
    }

    protected void onDestroy() {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    public final void replay(@Nullable View view) {
    }

    public final void start(@Nullable View view) {
    }
}