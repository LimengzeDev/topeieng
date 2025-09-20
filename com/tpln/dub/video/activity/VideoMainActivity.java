package com.tpln.dub.video.activity;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.os.Handler;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.utils.tts.TextToSpeechProxy;
import com.tpln.dub.BaseDubPubActivity;
import com.tpln.dub.book.model.DubStatisticsBean;
import com.tpln.dub.databinding.DubActivityVideoMainBinding;
import com.tpln.dub.video.adapter.SpokenIpeiyinAdapter;
import com.tpln.dub.video.model.SpokenIpeiyinModel.SentenceListBean;
import com.tpln.dub.video.viewmode.VideoViewMode;
import com.tpln.dub.view.CommonDialog;
import com.tpln.dub.view.NoScrollListView.onScrollListener;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.xsengine.interfaces.TPXsEngineListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010V\u001a\u00020WH\u0002J\b\u0010X\u001a\u00020YH\u0016J\u0006\u0010Z\u001a\u00020\u0014J\b\u0010[\u001a\u00020\u0014H\u0002J\b\u0010\\\u001a\u00020WH\u0002J\b\u0010]\u001a\u00020\fH\u0016J\u0010\u0010^\u001a\u00020\f2\u0006\u0010_\u001a\u00020\u0007H\u0002J\u001c\u0010`\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010H\u0018\u00010G2\b\u0010a\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010b\u001a\u00020\f2\u0006\u0010c\u001a\u00020\fH\u0002J\b\u0010d\u001a\u00020WH\u0003J\b\u0010e\u001a\u00020WH\u0002J\b\u0010f\u001a\u00020WH\u0016J\b\u0010g\u001a\u00020WH\u0016J\b\u0010h\u001a\u00020WH\u0002J\b\u0010i\u001a\u00020WH\u0016J\b\u0010j\u001a\u00020WH\u0002J\b\u0010k\u001a\u00020WH\u0016J\b\u0010l\u001a\u00020\u0014H\u0016J\b\u0010m\u001a\u00020\u0011H\u0016J\u0010\u0010n\u001a\u00020W2\u0006\u0010o\u001a\u00020\fH\u0002J\b\u0010p\u001a\u00020WH\u0002J\b\u0010q\u001a\u00020WH\u0002J\"\u0010r\u001a\u00020W2\u0006\u0010s\u001a\u00020\f2\u0006\u0010t\u001a\u00020\f2\b\u0010u\u001a\u0004\u0018\u00010vH\u0014J\b\u0010w\u001a\u00020WH\u0016J\u0010\u0010x\u001a\u00020W2\u0006\u0010y\u001a\u00020zH\u0016J\b\u0010{\u001a\u00020WH\u0014J\u0010\u0010|\u001a\u00020\u00142\u0006\u0010}\u001a\u00020\fH\u0016J\b\u0010~\u001a\u00020WH\u0014J\b\u0010\u001a\u00020WH\u0014J\u0012\u0010\u0001\u001a\u00020W2\u0007\u0010\u0001\u001a\u00020\fH\u0016J\t\u0010\u0001\u001a\u00020WH\u0002J\u0011\u0010\u0001\u001a\u00020W2\u0006\u0010}\u001a\u00020\fH\u0002J\u0011\u0010\u0001\u001a\u00020W2\u0006\u0010}\u001a\u00020\fH\u0002J\t\u0010\u0001\u001a\u00020WH\u0002J&\u0010\u0001\u001a\u00020W2\t\u0010\u0001\u001a\u0004\u0018\u00010\f2\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0002¢\u0006\u0003\u0010\u0001J\t\u0010\u0001\u001a\u00020WH\u0002J\t\u0010\u0001\u001a\u00020WH\u0002J\t\u0010\u0001\u001a\u00020WH\u0002J\t\u0010\u0001\u001a\u00020\u0007H\u0016J\t\u0010\u0001\u001a\u00020WH\u0002J\u0012\u0010\u0001\u001a\u00020W2\u0007\u0010\u0001\u001a\u00020\u0007H\u0002J\t\u0010\u0001\u001a\u00020WH\u0002J\t\u0010\u0001\u001a\u00020WH\u0002J\u0011\u0010\u0001\u001a\u00020W2\u0006\u0010}\u001a\u00020\fH\u0002J\t\u0010\u0001\u001a\u00020WH\u0002J\t\u0010\u0001\u001a\u00020WH\u0002J\t\u0010\u0001\u001a\u00020WH\u0003J\u0012\u0010\u0001\u001a\u00020W2\u0007\u0010\u0001\u001a\u00020\fH\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u0015X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u00020\u00148BX\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u00020\"8\u0002X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010&\u001a\u00020'8BX\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b(\u0010)R\u001c\u0010,\u001a\u0004\u0018\u00010-X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0010\u00102\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u001a\u00105\u001a\u000206X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020>X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020>X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020>X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010D\u001a\u0004\u0018\u00010EX\u000e¢\u0006\u0002\n\u0000R\u0018\u0010F\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010H\u0018\u00010GX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010I\u001a\b\u0012\u0004\u0012\u00020J0GX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010LX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010\u001fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u00010\u001fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010\u001fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\fXD¢\u0006\u0002\n\u0000R\u001e\u0010R\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0013j\b\u0012\u0004\u0012\u00020\f`\u0015X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010S\u001a\u0004\u0018\u00010TX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010U\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0001"}, d2 = {"Lcom/tpln/dub/video/activity/VideoMainActivity;", "Lcom/tpln/dub/BaseDubPubActivity;", "Lcom/tpln/dub/databinding/DubActivityVideoMainBinding;", "Lcom/tpln/dub/view/NoScrollListView$onScrollListener;", "Landroid/view/View$OnClickListener;", "()V", "bookID", "", "bookPath", "bookVersion", "coverUrl", "currentPosition", "", "downloadPath", "idVolume", "", "initTime", "", "isAlreadyMuxList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "isDataPrepared", "isEnginePrepared", "isFirst", "isMerging", "isPlayingBack", "isRunning", "isSeventyPercent", "()Z", "ivRecordHalo", "Landroid/widget/ImageView;", "loopDuration", "mHanler", "Landroid/os/Handler;", "mPosition", "mTPXsEngineListener", "Lcom/tpln/xsengine/interfaces/TPXsEngineListener;", "mViewModel", "Lcom/tpln/dub/video/viewmode/VideoViewMode;", "getMViewModel", "()Lcom/tpln/dub/video/viewmode/VideoViewMode;", "mViewModel$delegate", "Lkotlin/Lazy;", "mergeDialog", "Lcom/tpln/dub/view/CommonDialog;", "getMergeDialog", "()Lcom/tpln/dub/view/CommonDialog;", "setMergeDialog", "(Lcom/tpln/dub/view/CommonDialog;)V", "oralName", "playVideoMode", "pwd", "receiver", "Landroid/content/BroadcastReceiver;", "getReceiver", "()Landroid/content/BroadcastReceiver;", "setReceiver", "(Landroid/content/BroadcastReceiver;)V", "recordAnimation", "Landroid/view/animation/Animation;", "runnablePlayVideoOne", "Ljava/lang/Runnable;", "runnableRecord", "runnableToPlay", "saveResId", "score", "sentenceNum", "spokenIpeiyinAdapter", "Lcom/tpln/dub/video/adapter/SpokenIpeiyinAdapter;", "srtList", "", "Lcom/tpln/dub/video/model/SpokenIpeiyinModel$SentenceListBean;", "staList", "Lcom/tpln/dub/book/model/DubStatisticsBean;", "textToSpeechProxy", "Lcom/tpln/core/utils/tts/TextToSpeechProxy;", "theLastIvPlay", "theLastIvPlayRecord", "theLastIvRecord", "time", "timeDelay", "timeList", "valueAnimRecord", "Lkotlinx/coroutines/Job;", "wordNum", "assignViews", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "canClickWords", "checkIsAllMux", "downloadBook", "getLayoutId", "getSentenceNum", "strWord", "getSrtList", "path", "getTime", "i", "initAdapter", "initAdapterListener", "initArgus", "initData", "initMergeDialog", "initObserve", "initVideo", "initView", "isKeepScreenOn", "keepScreenOnSpaceTime", "listItemScrollMode", "postion", "loadData", "mergeVideo", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "onClick", "v", "Landroid/view/View;", "onDestroy", "onItemClick", "position", "onPause", "onResume", "onScroll", "flag", "pauseVideo", "playVideoLoop", "playVideoNormal", "preData", "progressBarAnim", "duration", "pb", "Landroid/widget/ProgressBar;", "(Ljava/lang/Integer;Landroid/widget/ProgressBar;)V", "reflashItem", "setMuxEnable", "setRunning", "setTag", "showData", "showError", "s", "showExitDialog", "showNone", "startVideo", "stopEngineWithOutResult", "stopPlayBack", "stopScroll", "writeSpokenScoreTime", "dub_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "配音组件视频i配音主页面", path = "/dub/video/main")
/* compiled from: VideoMainActivity.kt */
public final class VideoMainActivity extends BaseDubPubActivity<DubActivityVideoMainBinding> implements onScrollListener, OnClickListener {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private String bookID;
    @Nullable
    private String bookPath;
    @Nullable
    private String bookVersion;
    @Nullable
    private String coverUrl;
    private int currentPosition;
    @Nullable
    private String downloadPath;
    @NotNull
    private final int[] idVolume;
    private long initTime;
    @NotNull
    private final ArrayList<Boolean> isAlreadyMuxList;
    private boolean isDataPrepared;
    private boolean isEnginePrepared;
    private boolean isFirst;
    private boolean isMerging;
    private boolean isPlayingBack;
    private volatile boolean isRunning;
    @Nullable
    private ImageView ivRecordHalo;
    private int loopDuration;
    @NotNull
    @SuppressLint({"HandlerLeak"})
    private final Handler mHanler;
    private int mPosition;
    @NotNull
    private final TPXsEngineListener mTPXsEngineListener;
    @NotNull
    private final Lazy mViewModel$delegate;
    @Nullable
    private CommonDialog mergeDialog;
    @Nullable
    private String oralName;
    private int playVideoMode;
    @Nullable
    private String pwd;
    @NotNull
    private BroadcastReceiver receiver;
    @Nullable
    private Animation recordAnimation;
    @NotNull
    private final Runnable runnablePlayVideoOne;
    @NotNull
    private final Runnable runnableRecord;
    @NotNull
    private final Runnable runnableToPlay;
    @Nullable
    private String saveResId;
    private int score;
    private int sentenceNum;
    @Nullable
    private SpokenIpeiyinAdapter spokenIpeiyinAdapter;
    @Nullable
    private List<SentenceListBean> srtList;
    @NotNull
    private final List<DubStatisticsBean> staList;
    @Nullable
    private TextToSpeechProxy textToSpeechProxy;
    @Nullable
    private ImageView theLastIvPlay;
    @Nullable
    private ImageView theLastIvPlayRecord;
    @Nullable
    private ImageView theLastIvRecord;
    private int time;
    private final int timeDelay;
    @NotNull
    private final ArrayList<Integer> timeList;
    @Nullable
    private Job valueAnimRecord;
    @Nullable
    private String wordNum;

    public static /* synthetic */ void a(VideoMainActivity videoMainActivity) {
    }

    public static final /* synthetic */ void access$dismissPubLoading(VideoMainActivity videoMainActivity) {
    }

    public static final /* synthetic */ void access$loadData(VideoMainActivity videoMainActivity) {
    }

    public static final /* synthetic */ void access$mergeVideo(VideoMainActivity videoMainActivity) {
    }

    public static final /* synthetic */ void access$pauseVideo(VideoMainActivity videoMainActivity) {
    }

    public static final /* synthetic */ void access$playVideoNormal(VideoMainActivity videoMainActivity, int i) {
    }

    public static final /* synthetic */ void access$progressBarAnim(VideoMainActivity videoMainActivity, Integer num, ProgressBar progressBar) {
    }

    public static final /* synthetic */ void access$setBookPath$p(VideoMainActivity videoMainActivity, String str) {
    }

    public static final /* synthetic */ void access$setDataPrepared$p(VideoMainActivity videoMainActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setEnginePrepared$p(VideoMainActivity videoMainActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setIvRecordHalo$p(VideoMainActivity videoMainActivity, ImageView imageView) {
    }

    public static final /* synthetic */ void access$setLoopDuration$p(VideoMainActivity videoMainActivity, int i) {
    }

    public static final /* synthetic */ void access$setMerging$p(VideoMainActivity videoMainActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMuxEnable(VideoMainActivity videoMainActivity) {
    }

    public static final /* synthetic */ void access$setPlayVideoMode$p(VideoMainActivity videoMainActivity, int i) {
    }

    public static final /* synthetic */ void access$setPlayingBack$p(VideoMainActivity videoMainActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setRecordAnimation$p(VideoMainActivity videoMainActivity, Animation animation) {
    }

    public static final /* synthetic */ void access$setRunning(VideoMainActivity videoMainActivity) {
    }

    public static final /* synthetic */ void access$setRunning$p(VideoMainActivity videoMainActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setScore$p(VideoMainActivity videoMainActivity, int i) {
    }

    public static final /* synthetic */ void access$setTheLastIvPlay$p(VideoMainActivity videoMainActivity, ImageView imageView) {
    }

    public static final /* synthetic */ void access$setTheLastIvPlayRecord$p(VideoMainActivity videoMainActivity, ImageView imageView) {
    }

    public static final /* synthetic */ void access$setTheLastIvRecord$p(VideoMainActivity videoMainActivity, ImageView imageView) {
    }

    public static final /* synthetic */ void access$showData(VideoMainActivity videoMainActivity) {
    }

    public static final /* synthetic */ void access$showError(VideoMainActivity videoMainActivity, String str) {
    }

    public static final /* synthetic */ void access$showNone(VideoMainActivity videoMainActivity) {
    }

    public static final /* synthetic */ void access$stopEngineWithOutResult(VideoMainActivity videoMainActivity) {
    }

    public static final /* synthetic */ void access$stopPlayBack(VideoMainActivity videoMainActivity) {
    }

    public static final /* synthetic */ void access$writeSpokenScoreTime(VideoMainActivity videoMainActivity, int i) {
    }

    private final void assignViews() {
    }

    public static /* synthetic */ void b(VideoMainActivity videoMainActivity) {
    }

    public static /* synthetic */ void c(DubActivityVideoMainBinding dubActivityVideoMainBinding, int i) {
    }

    private final boolean checkIsAllMux() {
        return false;
    }

    public static /* synthetic */ void d(VideoMainActivity videoMainActivity) {
    }

    private final void downloadBook() {
    }

    private final VideoViewMode getMViewModel() {
        return null;
    }

    private final int getSentenceNum(String str) {
        return 0;
    }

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
    private final java.util.List<com.tpln.dub.video.model.SpokenIpeiyinModel.SentenceListBean> getSrtList(java.lang.String r7) {
        /*
        r6 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.video.activity.VideoMainActivity.getSrtList(java.lang.String):java.util.List<com.tpln.dub.video.model.SpokenIpeiyinModel$SentenceListBean>");
    }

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
    private final int getTime(int r6) {
        /*
        r5 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.video.activity.VideoMainActivity.getTime(int):int");
    }

    @SuppressLint({"InflateParams"})
    private final void initAdapter() {
    }

    private final void initAdapterListener() {
    }

    private final void initMergeDialog() {
    }

    private final void initVideo() {
    }

    private final boolean isSeventyPercent() {
        return false;
    }

    private final void listItemScrollMode(int i) {
    }

    /* renamed from: listItemScrollMode$lambda-32$lambda-31 */
    private static final void m191listItemScrollMode$lambda-32$lambda-31(DubActivityVideoMainBinding dubActivityVideoMainBinding, int i) {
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
    private final void loadData() {
        /*
        r10 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.video.activity.VideoMainActivity.loadData():void");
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
    private final void mergeVideo() {
        /*
        r8 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.video.activity.VideoMainActivity.mergeVideo():void");
    }

    private final void pauseVideo() {
    }

    private final void playVideoLoop(int i) {
    }

    private final void playVideoNormal(int i) {
    }

    private final void preData() {
    }

    private final void progressBarAnim(Integer num, ProgressBar progressBar) {
    }

    private final void reflashItem() {
    }

    /* renamed from: runnablePlayVideoOne$lambda-13 */
    private static final void m192runnablePlayVideoOne$lambda-13(VideoMainActivity videoMainActivity) {
    }

    /* renamed from: runnableRecord$lambda-12 */
    private static final void m193runnableRecord$lambda-12(VideoMainActivity videoMainActivity) {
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
    /* renamed from: runnableToPlay$lambda-14 */
    private static final void m194runnableToPlay$lambda-14(com.tpln.dub.video.activity.VideoMainActivity r3) {
        /*
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.video.activity.VideoMainActivity.runnableToPlay$lambda-14(com.tpln.dub.video.activity.VideoMainActivity):void");
    }

    private final void setMuxEnable() {
    }

    private final void setRunning() {
    }

    private final void showData() {
    }

    private final void showError(String str) {
    }

    private final void showExitDialog() {
    }

    private final void showNone() {
    }

    private final void startVideo(int i) {
    }

    private final void stopEngineWithOutResult() {
    }

    private final void stopPlayBack() {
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
    @android.annotation.SuppressLint({"SoonBlockedPrivateApi"})
    private final void stopScroll() {
        /*
        r7 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.video.activity.VideoMainActivity.stopScroll():void");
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
    private final void writeSpokenScoreTime(int r6) {
        /*
        r5 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.video.activity.VideoMainActivity.writeSpokenScoreTime(int):void");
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

    public final boolean canClickWords() {
        return false;
    }

    public int getLayoutId() {
        return 0;
    }

    @Nullable
    public final CommonDialog getMergeDialog() {
        return null;
    }

    @NotNull
    public final BroadcastReceiver getReceiver() {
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

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
    }

    public void onBackPressed() {
    }

    @SensorsDataInstrumented
    public void onClick(@NotNull View view) {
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
        r11 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.video.activity.VideoMainActivity.onDestroy():void");
    }

    public boolean onItemClick(int i) {
        return false;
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
    protected void onPause() {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.video.activity.VideoMainActivity.onPause():void");
    }

    protected void onResume() {
    }

    public void onScroll(int i) {
    }

    public final void setMergeDialog(@Nullable CommonDialog commonDialog) {
    }

    public final void setReceiver(@NotNull BroadcastReceiver broadcastReceiver) {
    }

    @NotNull
    public String setTag() {
        return null;
    }
}