package com.tpln.sprint.activity;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.media.MediaPlayer;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.RequiresApi;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.core.utils.ScreenStatusListener;
import com.tpln.core.utils.timing.TimingObserver;
import com.tpln.exam.listening.main.ListeningMainViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.readbook.fragment.ReadBookFragment;
import com.tpln.readbook.fragment.ReadBookIntegratedFragment;
import com.tpln.readbook.model.ReadBookModel;
import com.tpln.sprint.bean.SprintUpdateReturnBean;
import com.tpln.sprint.databinding.SprintNewFollowUpActivityLayoutBinding;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010:\u001a\u00020;H\u0002J\b\u0010<\u001a\u00020=H\u0016J\b\u0010>\u001a\u00020;H\u0002J\u0006\u0010?\u001a\u00020\u000bJ\b\u0010@\u001a\u00020\u000bH\u0016J\b\u0010A\u001a\u00020;H\u0016J\b\u0010B\u001a\u00020;H\u0017J\b\u0010C\u001a\u00020;H\u0002J\b\u0010D\u001a\u00020;H\u0002J\b\u0010E\u001a\u00020;H\u0016J\b\u0010F\u001a\u00020;H\u0002J\b\u0010G\u001a\u00020;H\u0016J\b\u0010H\u001a\u00020\u0013H\u0016J\u0010\u0010I\u001a\u00020;2\u0006\u0010J\u001a\u00020\u0013H\u0002J\b\u0010K\u001a\u00020;H\u0002J\b\u0010L\u001a\u00020\bH\u0016J\b\u0010M\u001a\u00020;H\u0014J\u001a\u0010N\u001a\u00020\u00132\u0006\u0010O\u001a\u00020\u000b2\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J\b\u0010R\u001a\u00020;H\u0014J\b\u0010S\u001a\u00020;H\u0002J\b\u0010T\u001a\u00020;H\u0016J\b\u0010U\u001a\u00020;H\u0002R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u00020\u00198\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010&\u001a\u00020'8BX\u0002¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b(\u0010)R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010/\u001a\u0004\u0018\u000100X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u000e\u00105\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0012\u00106\u001a\u00020\u00198\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u000e¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lcom/tpln/sprint/activity/SprintNewFollowUpActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/SprintNewFollowUpActivityLayoutBinding;", "()V", "bookList", "", "Lcom/tpln/readbook/model/ReadBookModel;", "currentReadFailTime", "", "currentReadTime", "currentSentence", "", "homekeyBroadcastReceiver", "Landroid/content/BroadcastReceiver;", "getHomekeyBroadcastReceiver", "()Landroid/content/BroadcastReceiver;", "setHomekeyBroadcastReceiver", "(Landroid/content/BroadcastReceiver;)V", "isErrorModel", "", "isNeedFinish", "isNeedUpdate", "isPassList", "", "isPassString", "", "isReadAloudModel", "isShowTransient", "ldsqData", "mIsRecord", "mScreenStatusListener", "Lcom/tpln/core/utils/ScreenStatusListener;", "getMScreenStatusListener", "()Lcom/tpln/core/utils/ScreenStatusListener;", "mScreenStatusListener$delegate", "Lkotlin/Lazy;", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "mainViewModel", "Lcom/tpln/sprint/viewmodel/SprintMainViewModel;", "getMainViewModel", "()Lcom/tpln/sprint/viewmodel/SprintMainViewModel;", "mainViewModel$delegate", "mediaPlayer", "Landroid/media/MediaPlayer;", "notPassNum", "playBtnStatus", "readBookFragment", "Lcom/tpln/readbook/fragment/ReadBookFragment;", "getReadBookFragment", "()Lcom/tpln/readbook/fragment/ReadBookFragment;", "setReadBookFragment", "(Lcom/tpln/readbook/fragment/ReadBookFragment;)V", "readFailNum", "sprintCourseId", "startTime", "timingObserver", "Lcom/tpln/core/utils/timing/TimingObserver;", "backDialogShow", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "ctrlPlayBtnStatus", "getCurrentSentenceIndex", "getLayoutId", "initArgus", "initData", "initFragment", "initIndex", "initObserve", "initPassData", "initView", "isKeepScreenOn", "isReadPass", "readPass", "isShowPrompt", "keepScreenOnSpaceTime", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onPause", "playAudio", "resumeRemoteData", "stopXsEngineOutResult", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "i突破新跟读界面", path = "/sprint/newfollowup")
/* compiled from: SprintNewFollowUpActivity.kt */
public final class SprintNewFollowUpActivity extends UiStateActivity<SprintNewFollowUpActivityLayoutBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private List<ReadBookModel> bookList;
    private long currentReadFailTime;
    private long currentReadTime;
    private int currentSentence;
    @Nullable
    private BroadcastReceiver homekeyBroadcastReceiver;
    private boolean isErrorModel;
    private boolean isNeedFinish;
    private boolean isNeedUpdate;
    @Nullable
    private List<Integer> isPassList;
    @NotNull
    private String isPassString;
    private int isReadAloudModel;
    private boolean isShowTransient;
    @NotNull
    @Autowired(name = "SPRINT_DATA")
    @JvmField
    public String ldsqData;
    private boolean mIsRecord;
    @NotNull
    private final Lazy mScreenStatusListener$delegate;
    @Nullable
    private final StatisticService mStatisticService;
    @NotNull
    private final Lazy mainViewModel$delegate;
    @Nullable
    private MediaPlayer mediaPlayer;
    private int notPassNum;
    private int playBtnStatus;
    @Nullable
    private ReadBookFragment readBookFragment;
    private int readFailNum;
    @NotNull
    @Autowired(name = "SPRINTCOURSEID")
    @JvmField
    public String sprintCourseId;
    private long startTime;
    @Nullable
    private TimingObserver timingObserver;

    public static /* synthetic */ void a(SprintNewFollowUpActivity sprintNewFollowUpActivity, SprintNewFollowUpActivityLayoutBinding sprintNewFollowUpActivityLayoutBinding) {
    }

    public static final /* synthetic */ void access$backDialogShow(SprintNewFollowUpActivity sprintNewFollowUpActivity) {
    }

    public static final /* synthetic */ void access$ctrlPlayBtnStatus(SprintNewFollowUpActivity sprintNewFollowUpActivity) {
    }

    public static final /* synthetic */ void access$initPassData(SprintNewFollowUpActivity sprintNewFollowUpActivity) {
    }

    public static final /* synthetic */ void access$isReadPass(SprintNewFollowUpActivity sprintNewFollowUpActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setCurrentReadFailTime$p(SprintNewFollowUpActivity sprintNewFollowUpActivity, long j) {
    }

    public static final /* synthetic */ void access$setCurrentReadTime$p(SprintNewFollowUpActivity sprintNewFollowUpActivity, long j) {
    }

    public static final /* synthetic */ void access$setErrorModel$p(SprintNewFollowUpActivity sprintNewFollowUpActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMIsRecord$p(SprintNewFollowUpActivity sprintNewFollowUpActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMediaPlayer$p(SprintNewFollowUpActivity sprintNewFollowUpActivity, MediaPlayer mediaPlayer) {
    }

    public static final /* synthetic */ void access$setNeedFinish$p(SprintNewFollowUpActivity sprintNewFollowUpActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setNeedUpdate$p(SprintNewFollowUpActivity sprintNewFollowUpActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setPlayBtnStatus$p(SprintNewFollowUpActivity sprintNewFollowUpActivity, int i) {
    }

    public static final /* synthetic */ void access$setReadFailNum$p(SprintNewFollowUpActivity sprintNewFollowUpActivity, int i) {
    }

    public static final /* synthetic */ void access$setShowTransient$p(SprintNewFollowUpActivity sprintNewFollowUpActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setStartTime$p(SprintNewFollowUpActivity sprintNewFollowUpActivity, long j) {
    }

    public static /* synthetic */ void b(SprintNewFollowUpActivity sprintNewFollowUpActivity) {
    }

    private final void backDialogShow() {
    }

    public static /* synthetic */ void c(SprintNewFollowUpActivityLayoutBinding sprintNewFollowUpActivityLayoutBinding) {
    }

    private final void ctrlPlayBtnStatus() {
    }

    /* renamed from: ctrlPlayBtnStatus$lambda-18$lambda-15 */
    private static final void m557ctrlPlayBtnStatus$lambda-18$lambda-15(SprintNewFollowUpActivityLayoutBinding sprintNewFollowUpActivityLayoutBinding) {
    }

    /* renamed from: ctrlPlayBtnStatus$lambda-18$lambda-17 */
    private static final void m558ctrlPlayBtnStatus$lambda-18$lambda-17(SprintNewFollowUpActivity sprintNewFollowUpActivity, SprintNewFollowUpActivityLayoutBinding sprintNewFollowUpActivityLayoutBinding) {
    }

    /* renamed from: ctrlPlayBtnStatus$lambda-18$lambda-17$lambda-16 */
    private static final void m559ctrlPlayBtnStatus$lambda-18$lambda-17$lambda-16(SprintNewFollowUpActivityLayoutBinding sprintNewFollowUpActivityLayoutBinding) {
    }

    public static /* synthetic */ void d(SprintNewFollowUpActivity sprintNewFollowUpActivity, SprintUpdateReturnBean sprintUpdateReturnBean) {
    }

    public static /* synthetic */ void e(SprintNewFollowUpActivity sprintNewFollowUpActivity, SprintNewFollowUpActivityLayoutBinding sprintNewFollowUpActivityLayoutBinding) {
    }

    public static /* synthetic */ void f(SprintNewFollowUpActivityLayoutBinding sprintNewFollowUpActivityLayoutBinding) {
    }

    private final ScreenStatusListener getMScreenStatusListener() {
        return null;
    }

    private final ListeningMainViewModel getMainViewModel() {
        return null;
    }

    private final void initFragment() {
    }

    private final void initIndex() {
    }

    /* renamed from: initObserve$lambda-11 */
    private static final void m560initObserve$lambda-11(SprintNewFollowUpActivity sprintNewFollowUpActivity, SprintUpdateReturnBean sprintUpdateReturnBean) {
    }

    private final void initPassData() {
    }

    private final void isReadPass(boolean z) {
    }

    private final void isShowPrompt() {
    }

    /* renamed from: isShowPrompt$lambda-14$lambda-13 */
    private static final void m561isShowPrompt$lambda-14$lambda-13(SprintNewFollowUpActivity sprintNewFollowUpActivity, SprintNewFollowUpActivityLayoutBinding sprintNewFollowUpActivityLayoutBinding) {
    }

    private final void playAudio() {
    }

    /* renamed from: playAudio$lambda-19 */
    private static final void m562playAudio$lambda-19(SprintNewFollowUpActivity sprintNewFollowUpActivity) {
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

    public final int getCurrentSentenceIndex() {
        return 0;
    }

    @Nullable
    public final BroadcastReceiver getHomekeyBroadcastReceiver() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @Nullable
    public final ReadBookIntegratedFragment getReadBookFragment() {
        return null;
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
    public void initArgus() {
        /*
        r8 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.SprintNewFollowUpActivity.initArgus():void");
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

    public final void setReadBookFragment(@Nullable ReadBookFragment readBookFragment) {
    }
}