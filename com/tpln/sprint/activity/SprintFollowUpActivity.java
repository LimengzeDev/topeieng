package com.tpln.sprint.activity;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.LexiconProvider;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.core.utils.timing.TimingObserver;
import com.tpln.exam.listening.main.ListeningMainViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.sprint.bean.SprintShowListBean;
import com.tpln.sprint.bean.SprintTvClickBean;
import com.tpln.sprint.bean.SprintUpdateReturnBean;
import com.tpln.sprint.databinding.SprintFollowUpActivityLayoutBinding;
import com.tpln.sprint.databinding.SprintItemFollowUpBinding;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.xsengine.interfaces.TPXsEngineListener;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010F\u001a\u00020GH\u0002J\b\u0010H\u001a\u00020IH\u0016J\b\u0010J\u001a\u00020GH\u0002J\b\u0010K\u001a\u00020GH\u0002J\u0018\u0010L\u001a\u00020G2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u0007H\u0002J\b\u0010P\u001a\u00020\u0007H\u0016J\u0018\u0010Q\u001a\u00020G2\u0006\u0010M\u001a\u00020N2\u0006\u0010R\u001a\u000206H\u0002J\b\u0010S\u001a\u00020GH\u0016J\b\u0010T\u001a\u00020GH\u0017J\b\u0010U\u001a\u00020GH\u0016J\b\u0010V\u001a\u00020GH\u0016J\b\u0010W\u001a\u00020\u0014H\u0016J\b\u0010X\u001a\u00020GH\u0002J\u0010\u0010Y\u001a\u00020G2\u0006\u0010Z\u001a\u00020\u0014H\u0002J\b\u0010[\u001a\u00020GH\u0002J\b\u0010\\\u001a\u00020\u0014H\u0002J\b\u0010]\u001a\u00020\tH\u0016J\b\u0010^\u001a\u00020GH\u0014J\u001a\u0010_\u001a\u00020\u00142\u0006\u0010`\u001a\u00020\u00072\b\u0010a\u001a\u0004\u0018\u00010bH\u0016J\b\u0010c\u001a\u00020GH\u0014J\u0010\u0010d\u001a\u00020G2\u0006\u0010e\u001a\u00020\u0007H\u0002J\b\u0010f\u001a\u00020GH\u0002J\b\u0010g\u001a\u00020GH\u0016J\b\u0010h\u001a\u00020GH\u0002J\b\u0010i\u001a\u00020GH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0018j\b\u0012\u0004\u0012\u00020\u0014`\u0019X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001f\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010(\u001a\u00020)8BX\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u001e\u00103\u001a\u0012\u0012\u0004\u0012\u0002040\u0018j\b\u0012\u0004\u0012\u000204`\u0019X\u000e¢\u0006\u0002\n\u0000R\"\u00105\u001a\u0016\u0012\u0004\u0012\u000206\u0018\u00010\u0018j\n\u0012\u0004\u0012\u000206\u0018\u0001`\u0019X\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u0012\u0010:\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R'\u0010;\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020=0<8BX\u0002¢\u0006\f\n\u0004\b@\u0010-\u001a\u0004\b>\u0010?R\u000e\u0010A\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010CX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010D\u001a\u0004\u0018\u00010EX\u000e¢\u0006\u0002\n\u0000¨\u0006j"}, d2 = {"Lcom/tpln/sprint/activity/SprintFollowUpActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/SprintFollowUpActivityLayoutBinding;", "()V", "XSText", "", "currentParagraph", "", "currentReadFailTime", "", "currentReadTime", "currentSentence", "examPaperId", "homekeyBroadcastReceiver", "Landroid/content/BroadcastReceiver;", "getHomekeyBroadcastReceiver", "()Landroid/content/BroadcastReceiver;", "setHomekeyBroadcastReceiver", "(Landroid/content/BroadcastReceiver;)V", "isHaveTitle", "", "isNeedFinish", "isNeedUpdate", "isPass", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "isPassString", "isReadAloudModel", "isShowHintDialog", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "ldsqData", "lexiconProvider", "Lcom/tpln/core/router/provider/LexiconProvider;", "lexiconText", "mIsRecord", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "mTPXsEngineListener", "Lcom/tpln/xsengine/interfaces/TPXsEngineListener;", "mainViewModel", "Lcom/tpln/sprint/viewmodel/SprintMainViewModel;", "getMainViewModel", "()Lcom/tpln/sprint/viewmodel/SprintMainViewModel;", "mainViewModel$delegate", "Lkotlin/Lazy;", "mediaPlayer", "Landroid/media/MediaPlayer;", "notPassNum", "playBtnStatus", "readFailNum", "readList", "Lcom/tpln/sprint/bean/SprintTvClickBean;", "readShowList", "Lcom/tpln/sprint/bean/SprintShowListBean;", "screenHeight", "scrollY", "serverName", "sprintCourseId", "sprintFollowUpAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/sprint/databinding/SprintItemFollowUpBinding;", "getSprintFollowUpAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "sprintFollowUpAdapter$delegate", "startTime", "timingObserver", "Lcom/tpln/core/utils/timing/TimingObserver;", "typeFace", "Landroid/graphics/Typeface;", "backDialogShow", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "ctrlPlayBtnStatus", "getCurrentParagraph", "getCurrentReadSentence", "tvContent", "Landroid/widget/TextView;", "position", "getLayoutId", "getReadFailSentence", "sprintShowListBean", "initArgus", "initData", "initObserve", "initView", "isKeepScreenOn", "isNeedScroll", "isReadPass", "readPass", "isShowPrompt", "isTfYs", "keepScreenOnSpaceTime", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onPause", "playAudio", "index", "playBeep", "resumeRemoteData", "startEvaluation", "stopXsEngineOutResult", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "i冲刺跟读界面", path = "/sprint/followup")
/* compiled from: SprintFollowUpActivity.kt */
public final class SprintFollowUpActivity extends UiStateActivity<SprintFollowUpActivityLayoutBinding> {
    @NotNull
    private String XSText;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private int currentParagraph;
    private long currentReadFailTime;
    private long currentReadTime;
    private int currentSentence;
    @NotNull
    private String examPaperId;
    @Nullable
    private BroadcastReceiver homekeyBroadcastReceiver;
    private boolean isHaveTitle;
    private boolean isNeedFinish;
    private boolean isNeedUpdate;
    @NotNull
    private ArrayList<Boolean> isPass;
    @NotNull
    private String isPassString;
    private int isReadAloudModel;
    private boolean isShowHintDialog;
    @Nullable
    private LinearLayoutManager layoutManager;
    @NotNull
    @Autowired(name = "SPRINT_DATA")
    @JvmField
    public String ldsqData;
    @Nullable
    private LexiconProvider lexiconProvider;
    @NotNull
    private String lexiconText;
    private boolean mIsRecord;
    @Nullable
    private final StatisticService mStatisticService;
    @NotNull
    private final TPXsEngineListener mTPXsEngineListener;
    @NotNull
    private final Lazy mainViewModel$delegate;
    @Nullable
    private MediaPlayer mediaPlayer;
    private int notPassNum;
    private int playBtnStatus;
    private int readFailNum;
    @NotNull
    private ArrayList<SprintTvClickBean> readList;
    @Nullable
    private ArrayList<SprintShowListBean> readShowList;
    private int screenHeight;
    private int scrollY;
    @NotNull
    private final String serverName;
    @NotNull
    @Autowired(name = "SPRINTCOURSEID")
    @JvmField
    public String sprintCourseId;
    @NotNull
    private final Lazy sprintFollowUpAdapter$delegate;
    private long startTime;
    @Nullable
    private TimingObserver timingObserver;
    @Nullable
    private Typeface typeFace;

    public static /* synthetic */ void a(SprintFollowUpActivity sprintFollowUpActivity) {
    }

    public static final /* synthetic */ void access$backDialogShow(SprintFollowUpActivity sprintFollowUpActivity) {
    }

    public static final /* synthetic */ void access$ctrlPlayBtnStatus(SprintFollowUpActivity sprintFollowUpActivity) {
    }

    public static final /* synthetic */ void access$getCurrentReadSentence(SprintFollowUpActivity sprintFollowUpActivity, TextView textView, int i) {
    }

    public static final /* synthetic */ void access$getReadFailSentence(SprintFollowUpActivity sprintFollowUpActivity, TextView textView, SprintShowListBean sprintShowListBean) {
    }

    public static final /* synthetic */ void access$isReadPass(SprintFollowUpActivity sprintFollowUpActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setCurrentReadFailTime$p(SprintFollowUpActivity sprintFollowUpActivity, long j) {
    }

    public static final /* synthetic */ void access$setCurrentReadTime$p(SprintFollowUpActivity sprintFollowUpActivity, long j) {
    }

    public static final /* synthetic */ void access$setMIsRecord$p(SprintFollowUpActivity sprintFollowUpActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setNeedFinish$p(SprintFollowUpActivity sprintFollowUpActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setNeedUpdate$p(SprintFollowUpActivity sprintFollowUpActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setPlayBtnStatus$p(SprintFollowUpActivity sprintFollowUpActivity, int i) {
    }

    public static final /* synthetic */ void access$setReadFailNum$p(SprintFollowUpActivity sprintFollowUpActivity, int i) {
    }

    public static /* synthetic */ void b(SprintFollowUpActivity sprintFollowUpActivity, MediaPlayer mediaPlayer) {
    }

    private final void backDialogShow() {
    }

    public static /* synthetic */ void c(SprintFollowUpActivity sprintFollowUpActivity, MediaPlayer mediaPlayer) {
    }

    private final void ctrlPlayBtnStatus() {
    }

    /* renamed from: ctrlPlayBtnStatus$lambda-17$lambda-13 */
    private static final void m506ctrlPlayBtnStatus$lambda-17$lambda-13(SprintFollowUpActivityLayoutBinding sprintFollowUpActivityLayoutBinding) {
    }

    /* renamed from: ctrlPlayBtnStatus$lambda-17$lambda-14 */
    private static final void m507ctrlPlayBtnStatus$lambda-17$lambda-14(SprintFollowUpActivity sprintFollowUpActivity) {
    }

    /* renamed from: ctrlPlayBtnStatus$lambda-17$lambda-16 */
    private static final void m508ctrlPlayBtnStatus$lambda-17$lambda-16(SprintFollowUpActivity sprintFollowUpActivity, SprintFollowUpActivityLayoutBinding sprintFollowUpActivityLayoutBinding) {
    }

    /* renamed from: ctrlPlayBtnStatus$lambda-17$lambda-16$lambda-15 */
    private static final void m509ctrlPlayBtnStatus$lambda-17$lambda-16$lambda-15(SprintFollowUpActivityLayoutBinding sprintFollowUpActivityLayoutBinding) {
    }

    public static /* synthetic */ void d(SprintFollowUpActivity sprintFollowUpActivity, View view, int i, int i2, int i3, int i4) {
    }

    public static /* synthetic */ void e(SprintFollowUpActivity sprintFollowUpActivity, MediaPlayer mediaPlayer, MediaPlayer mediaPlayer2) {
    }

    public static /* synthetic */ void f(SprintFollowUpActivityLayoutBinding sprintFollowUpActivityLayoutBinding) {
    }

    public static /* synthetic */ void g(SprintFollowUpActivity sprintFollowUpActivity, SprintFollowUpActivityLayoutBinding sprintFollowUpActivityLayoutBinding) {
    }

    private final void getCurrentParagraph() {
    }

    private final void getCurrentReadSentence(TextView textView, int i) {
    }

    private final ListeningMainViewModel getMainViewModel() {
        return null;
    }

    private final void getReadFailSentence(TextView textView, SprintShowListBean sprintShowListBean) {
    }

    private final BaseRVSimpleAdapter<SprintShowListBean, SprintItemFollowUpBinding> getSprintFollowUpAdapter() {
        return null;
    }

    public static /* synthetic */ void i(SprintFollowUpActivityLayoutBinding sprintFollowUpActivityLayoutBinding) {
    }

    /* renamed from: initData$lambda-6$lambda-5$lambda-4$lambda-3 */
    private static final void m510initData$lambda-6$lambda-5$lambda-4$lambda-3(SprintFollowUpActivity sprintFollowUpActivity, View view, int i, int i2, int i3, int i4) {
    }

    /* renamed from: initObserve$lambda-10 */
    private static final void m511initObserve$lambda-10(SprintFollowUpActivity sprintFollowUpActivity, SprintUpdateReturnBean sprintUpdateReturnBean) {
    }

    private final void isNeedScroll() {
    }

    private final void isReadPass(boolean z) {
    }

    private final void isShowPrompt() {
    }

    private final boolean isTfYs() {
        return false;
    }

    public static /* synthetic */ void k(MediaPlayer mediaPlayer, MediaPlayer mediaPlayer2) {
    }

    public static /* synthetic */ void l(SprintFollowUpActivity sprintFollowUpActivity) {
    }

    public static /* synthetic */ void m(SprintFollowUpActivity sprintFollowUpActivity, SprintUpdateReturnBean sprintUpdateReturnBean) {
    }

    private final void playAudio(int i) {
    }

    /* renamed from: playAudio$lambda-26$lambda-22 */
    private static final void m512playAudio$lambda-26$lambda-22(SprintFollowUpActivity sprintFollowUpActivity) {
    }

    /* renamed from: playAudio$lambda-26$lambda-23 */
    private static final void m513playAudio$lambda-26$lambda-23(SprintFollowUpActivity sprintFollowUpActivity, MediaPlayer mediaPlayer, MediaPlayer mediaPlayer2) {
    }

    /* renamed from: playAudio$lambda-26$lambda-24 */
    private static final void m514playAudio$lambda-26$lambda-24(SprintFollowUpActivity sprintFollowUpActivity, MediaPlayer mediaPlayer) {
    }

    /* renamed from: playAudio$lambda-26$lambda-25 */
    private static final boolean m515playAudio$lambda-26$lambda-25(SprintFollowUpActivity sprintFollowUpActivity, MediaPlayer mediaPlayer, int i, int i2) {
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
    private final void playBeep() {
        /*
        r8 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.SprintFollowUpActivity.playBeep():void");
    }

    /* renamed from: playBeep$lambda-37$lambda-34 */
    private static final void m516playBeep$lambda-37$lambda-34(MediaPlayer mediaPlayer, MediaPlayer mediaPlayer2) {
    }

    /* renamed from: playBeep$lambda-37$lambda-35 */
    private static final void m517playBeep$lambda-37$lambda-35(SprintFollowUpActivity sprintFollowUpActivity, MediaPlayer mediaPlayer) {
    }

    /* renamed from: playBeep$lambda-37$lambda-36 */
    private static final boolean m518playBeep$lambda-37$lambda-36(SprintFollowUpActivity sprintFollowUpActivity, MediaPlayer mediaPlayer, int i, int i2) {
        return false;
    }

    private final void startEvaluation() {
    }

    private final void stopXsEngineOutResult() {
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

    @Nullable
    public final BroadcastReceiver getHomekeyBroadcastReceiver() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public void initArgus() {
    }

    @RequiresApi(23)
    @SuppressLint({"SetTextI18n"})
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

    protected void onDestroy() {
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    protected void onPause() {
    }

    public void resumeRemoteData() {
    }

    public final void setHomekeyBroadcastReceiver(@Nullable BroadcastReceiver broadcastReceiver) {
    }
}