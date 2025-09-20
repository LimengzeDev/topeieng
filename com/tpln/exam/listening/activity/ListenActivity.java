package com.tpln.exam.listening.activity;

import android.annotation.SuppressLint;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.router.provider.EngineResultCallback;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.exam.databinding.ActivityListenBinding;
import com.tpln.exam.listening.bean.ListenEntity;
import com.tpln.exam.listening.bean.Mp3Bean;
import com.tpln.exam.listening.dialog.TipsOneBtnDialog;
import com.tpln.exam.listening.dialog.TipsTwoBtnDialog;
import com.tpln.exam.listening.utils.CountTimeUtil;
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

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010I\u001a\u0004\u0018\u00010JH\u0016J\b\u0010K\u001a\u00020LH\u0002J\b\u0010M\u001a\u00020\u0011H\u0016J\b\u0010N\u001a\u00020LH\u0016J\b\u0010O\u001a\u00020LH\u0017J\b\u0010P\u001a\u00020LH\u0016J\b\u0010Q\u001a\u00020\u000fH\u0016J\b\u0010R\u001a\u00020\u000fH\u0016J\b\u0010S\u001a\u00020\u0005H\u0016J\b\u0010T\u001a\u00020LH\u0002J\b\u0010U\u001a\u00020LH\u0016J\b\u0010V\u001a\u00020LH\u0002J\b\u0010W\u001a\u00020LH\u0014J\b\u0010X\u001a\u00020LH\u0014J-\u0010Y\u001a\u00020L2\u0006\u0010Z\u001a\u00020\u00112\u000e\u0010[\u001a\n\u0012\u0006\b\u0001\u0012\u00020!0\\2\u0006\u0010]\u001a\u00020^H\u0016¢\u0006\u0002\u0010_J\b\u0010`\u001a\u00020LH\u0014J\b\u0010a\u001a\u00020LH\u0003J\u0010\u0010b\u001a\u00020\u000f2\u0006\u0010c\u001a\u00020\u000fH\u0002J\b\u0010d\u001a\u00020LH\u0002J\b\u0010e\u001a\u00020LH\u0002R\u0014\u0010\u0004\u001a\u00020\u0005XD¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0007\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020!X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010+\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010.\u001a\u00020\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001b\"\u0004\b0\u0010\u001dR\u0012\u00101\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0004\n\u0002\u00102R\u0010\u00103\u001a\u0004\u0018\u00010-X\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020!X\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020!X\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020!X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010@\u001a\u0004\u0018\u00010AX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020!X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010C\u001a\u00020D8BX\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bE\u0010F¨\u0006f"}, d2 = {"Lcom/tpln/exam/listening/activity/ListenActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/exam/databinding/ActivityListenBinding;", "()V", "LISTEN_DURATIONL", "", "getLISTEN_DURATIONL", "()J", "callback", "Lcom/tpln/core/router/provider/EngineResultCallback;", "getCallback", "()Lcom/tpln/core/router/provider/EngineResultCallback;", "setCallback", "(Lcom/tpln/core/router/provider/EngineResultCallback;)V", "canBack", "", "currentIndex", "", "errorDialog", "Lcom/tpln/exam/listening/dialog/TipsTwoBtnDialog;", "exitDialog", "lastClickTime", "getLastClickTime", "setLastClickTime", "(J)V", "lastPlayStatus", "getLastPlayStatus", "()Z", "setLastPlayStatus", "(Z)V", "listenEntity", "Lcom/tpln/exam/listening/bean/ListenEntity;", "listenProgressId", "", "listenReadPassScoreVue", "listeningId", "listeningTimesVue", "mCountTimer", "Lcom/tpln/exam/listening/utils/CountTimeUtil;", "mListenTime", "maxTime", "mediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "mp3List", "", "Lcom/tpln/exam/listening/bean/Mp3Bean;", "needPause", "getNeedPause", "setNeedPause", "playStatu", "Ljava/lang/Integer;", "playingBean", "provinceId", "resourcesType", "retellPassScoreVue", "retellTimesVue", "seniorRetellPassScoreVue", "seniorRetellTimesVue", "skipDialog", "skipDialogFromISprint", "Lcom/tpln/exam/listening/dialog/TipsOneBtnDialog;", "startDuration", "startValidTime", "studentId", "textToSeechModel", "Lcom/tpln/exam/listening/utils/tts/SystemTextToSeechModel;", "totalNum", "viewModel", "Lcom/tpln/exam/listening/viewmodel/ListeningViewmodel;", "getViewModel", "()Lcom/tpln/exam/listening/viewmodel/ListeningViewmodel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "changeImg", "", "getLayoutId", "initData", "initObserve", "initView", "isKeepScreenOn", "isShowRetryButton", "keepScreenOnSpaceTime", "needPauseMp3", "onBackPressed", "onCompleted", "onDestroy", "onPause", "onRequestPermissionsResult", "requestCode", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onResume", "play", "preparePlayNext", "next", "startOrPause", "uploadListenData", "exam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "聆听页,目前只有i突破用，应试听力没有", path = "/exam/listen")
/* compiled from: ListenActivity.kt */
public final class ListenActivity extends UiStateActivity<ActivityListenBinding> {
    private final long LISTEN_DURATIONL;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private EngineResultCallback callback;
    private boolean canBack;
    private int currentIndex;
    @Nullable
    private TipsTwoBtnDialog errorDialog;
    @Nullable
    private TipsTwoBtnDialog exitDialog;
    private long lastClickTime;
    private boolean lastPlayStatus;
    @Nullable
    private ListenEntity listenEntity;
    @NotNull
    private String listenProgressId;
    private int listenReadPassScoreVue;
    @NotNull
    private String listeningId;
    private int listeningTimesVue;
    @NotNull
    private final CountTimeUtil mCountTimer;
    private long mListenTime;
    private long maxTime;
    @NotNull
    private MediaPlayerUtil mediaPlayerUtil;
    @Nullable
    private List<Mp3Bean> mp3List;
    private boolean needPause;
    @Nullable
    private Integer playStatu;
    @Nullable
    private Mp3Bean playingBean;
    @NotNull
    private String provinceId;
    @NotNull
    private String resourcesType;
    private int retellPassScoreVue;
    private int retellTimesVue;
    private int seniorRetellPassScoreVue;
    private int seniorRetellTimesVue;
    @Nullable
    private TipsTwoBtnDialog skipDialog;
    @Nullable
    private TipsOneBtnDialog skipDialogFromISprint;
    private long startDuration;
    private long startValidTime;
    @NotNull
    private String studentId;
    @Nullable
    private SystemTextToSeechModel textToSeechModel;
    @NotNull
    private String totalNum;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(ListenActivity listenActivity, View view) {
    }

    public static final /* synthetic */ void access$changeImg(ListenActivity listenActivity) {
    }

    public static final /* synthetic */ void access$needPauseMp3(ListenActivity listenActivity) {
    }

    public static final /* synthetic */ void access$onCompleted(ListenActivity listenActivity) {
    }

    public static final /* synthetic */ void access$play(ListenActivity listenActivity) {
    }

    public static final /* synthetic */ void access$setCanBack$p(ListenActivity listenActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setCurrentIndex$p(ListenActivity listenActivity, int i) {
    }

    public static final /* synthetic */ void access$setErrorDialog$p(ListenActivity listenActivity, TipsTwoBtnDialog tipsTwoBtnDialog) {
    }

    public static final /* synthetic */ void access$setMListenTime$p(ListenActivity listenActivity, long j) {
    }

    public static final /* synthetic */ void access$setMp3List$p(ListenActivity listenActivity, List list) {
    }

    public static final /* synthetic */ void access$setPlayStatu$p(ListenActivity listenActivity, Integer num) {
    }

    public static final /* synthetic */ void access$startOrPause(ListenActivity listenActivity) {
    }

    public static final /* synthetic */ void access$uploadListenData(ListenActivity listenActivity) {
    }

    public static /* synthetic */ void b(ListenActivity listenActivity, Result result) {
    }

    public static /* synthetic */ void c(ListenActivity listenActivity, Result result) {
    }

    private final void changeImg() {
    }

    public static /* synthetic */ void d(ListenActivity listenActivity, Result result) {
    }

    private final ListeningViewmodel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m252initObserve$lambda-1(ListenActivity listenActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m253initObserve$lambda-2(ListenActivity listenActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-4 */
    private static final void m254initObserve$lambda-4(ListenActivity listenActivity, Result result) {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-5 */
    private static final void m255initView$lambda-5(ListenActivity listenActivity, View view) {
    }

    private final void needPauseMp3() {
    }

    private final void onCompleted() {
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
        r11 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.exam.listening.activity.ListenActivity.play():void");
    }

    private final boolean preparePlayNext(boolean z) {
        return false;
    }

    private final void startOrPause() {
    }

    private final void uploadListenData() {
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

    @Nullable
    public final EngineResultCallback getCallback() {
        return null;
    }

    public final long getLISTEN_DURATIONL() {
        return 0;
    }

    public final long getLastClickTime() {
        return 0;
    }

    public final boolean getLastPlayStatus() {
        return false;
    }

    public int getLayoutId() {
        return 0;
    }

    public final boolean getNeedPause() {
        return false;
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

    public final void setCallback(@Nullable EngineResultCallback engineResultCallback) {
    }

    public final void setLastClickTime(long j) {
    }

    public final void setLastPlayStatus(boolean z) {
    }

    public final void setNeedPause(boolean z) {
    }
}