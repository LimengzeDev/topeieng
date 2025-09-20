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
import com.tpln.readbook.fragment.ReadBookIntegratedFragment;
import com.tpln.readbook.model.PassScoreAndErrorTimesBean;
import com.tpln.readbook.model.ReadBookModel;
import com.tpln.sprint.bean.RepeatInfo;
import com.tpln.sprint.bean.SprintUpdateReturnBean;
import com.tpln.sprint.databinding.SprintIntegratedFollowUpActivityLayoutBinding;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010G\u001a\u00020HH\u0002J\b\u0010I\u001a\u00020JH\u0016J\b\u0010K\u001a\u00020HH\u0002J\u0018\u0010L\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00172\u0006\u0010?\u001a\u00020\u000bH\u0002J\u0006\u0010M\u001a\u00020\u000bJ\b\u0010N\u001a\u00020\u000bH\u0016J\b\u0010O\u001a\u00020HH\u0016J\b\u0010P\u001a\u00020HH\u0002J\b\u0010Q\u001a\u00020HH\u0017J\b\u0010R\u001a\u00020HH\u0002J\b\u0010S\u001a\u00020HH\u0016J\u001c\u0010T\u001a\u00020H2\b\b\u0002\u0010U\u001a\u00020\u00132\b\b\u0002\u0010V\u001a\u00020\u001cH\u0002J\b\u0010W\u001a\u00020HH\u0002J\b\u0010X\u001a\u00020HH\u0002J\b\u0010Y\u001a\u00020HH\u0016J\b\u0010Z\u001a\u00020\u0013H\u0016J\b\u0010[\u001a\u00020\bH\u0016J\b\u0010\\\u001a\u00020HH\u0014J\u001a\u0010]\u001a\u00020\u00132\u0006\u0010^\u001a\u00020\u000b2\b\u0010_\u001a\u0004\u0018\u00010`H\u0016J\b\u0010a\u001a\u00020HH\u0014J\b\u0010b\u001a\u00020HH\u0002J\b\u0010c\u001a\u00020HH\u0002J\u0010\u0010d\u001a\u00020H2\u0006\u0010e\u001a\u00020\u0013H\u0002J\b\u0010f\u001a\u00020HH\u0002J\b\u0010g\u001a\u00020HH\u0016J\u0010\u0010h\u001a\u00020H2\u0006\u0010i\u001a\u00020\u000bH\u0002J\b\u0010j\u001a\u00020HH\u0002R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010&\u001a\u00020'8BX\u0002¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b(\u0010)R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u000e¢\u0006\u0002\n\u0000R\"\u0010-\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010.j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`/X\u000e¢\u0006\u0002\n\u0000R\u001c\u00100\u001a\u0004\u0018\u000101X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00106\u001a\u0004\u0018\u000107X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0014\u0010<\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010>\u001a\u00020\u001c8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010?\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u000e\u0010D\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010FX\u000e¢\u0006\u0002\n\u0000¨\u0006k"}, d2 = {"Lcom/tpln/sprint/activity/SprintIntegratedFollowUpActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/SprintIntegratedFollowUpActivityLayoutBinding;", "()V", "bookList", "", "Lcom/tpln/readbook/model/ReadBookModel;", "currentReadFailTime", "", "currentReadTime", "currentSentence", "", "homekeyBroadcastReceiver", "Landroid/content/BroadcastReceiver;", "getHomekeyBroadcastReceiver", "()Landroid/content/BroadcastReceiver;", "setHomekeyBroadcastReceiver", "(Landroid/content/BroadcastReceiver;)V", "isErrorModel", "", "isNeedFinish", "isNeedUpdate", "isPassList", "", "isReadAloudModel", "isShowTransient", "jumpPassNum", "ldsqData", "", "mIsRecord", "mScreenStatusListener", "Lcom/tpln/core/utils/ScreenStatusListener;", "getMScreenStatusListener", "()Lcom/tpln/core/utils/ScreenStatusListener;", "mScreenStatusListener$delegate", "Lkotlin/Lazy;", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "mainViewModel", "Lcom/tpln/sprint/viewmodel/SprintMainViewModel;", "getMainViewModel", "()Lcom/tpln/sprint/viewmodel/SprintMainViewModel;", "mainViewModel$delegate", "mediaPlayer", "Landroid/media/MediaPlayer;", "mparagraphNoList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "readBookFragment", "Lcom/tpln/readbook/fragment/ReadBookIntegratedFragment;", "getReadBookFragment", "()Lcom/tpln/readbook/fragment/ReadBookIntegratedFragment;", "setReadBookFragment", "(Lcom/tpln/readbook/fragment/ReadBookIntegratedFragment;)V", "readingInfo", "Lcom/tpln/readbook/model/PassScoreAndErrorTimesBean;", "getReadingInfo", "()Lcom/tpln/readbook/model/PassScoreAndErrorTimesBean;", "setReadingInfo", "(Lcom/tpln/readbook/model/PassScoreAndErrorTimesBean;)V", "spprintIntegratedConfiguration", "Lcom/tpln/sprint/bean/RepeatInfo;", "sprintCourseId", "sprintDataType", "getSprintDataType", "()I", "setSprintDataType", "(I)V", "startTime", "timingObserver", "Lcom/tpln/core/utils/timing/TimingObserver;", "backDialogShow", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "checkIsReadIndex", "getBookReadDate", "getCurrentSentenceIndex", "getLayoutId", "initArgus", "initCurrentIndex", "initData", "initFragment", "initObserve", "initPassData", "isFist", "isPassString", "initShowPrompt", "initTitleDes", "initView", "isKeepScreenOn", "keepScreenOnSpaceTime", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onPause", "playAudio", "playClick", "playNextSentence", "readPass", "removeLdbus", "resumeRemoteData", "setPlayStatus", "playBtnStatus", "stopXsEngineOutResult", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "i突破整合后的跟读界面", path = "/sprint/integratedfollowup")
/* compiled from: SprintIntegratedFollowUpActivity.kt */
public final class SprintIntegratedFollowUpActivity extends UiStateActivity<SprintIntegratedFollowUpActivityLayoutBinding> {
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
    private int isReadAloudModel;
    private boolean isShowTransient;
    private int jumpPassNum;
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
    @Nullable
    private ArrayList<Integer> mparagraphNoList;
    @Nullable
    private ReadBookIntegratedFragment readBookFragment;
    @Nullable
    private PassScoreAndErrorTimesBean readingInfo;
    @Autowired(name = "sprint_integrated_follow_up_repeat_configuration_key")
    @Nullable
    @JvmField
    public RepeatInfo spprintIntegratedConfiguration;
    @NotNull
    @Autowired(name = "SPRINTCOURSEID")
    @JvmField
    public String sprintCourseId;
    private int sprintDataType;
    private long startTime;
    @Nullable
    private TimingObserver timingObserver;

    public static /* synthetic */ void a(SprintIntegratedFollowUpActivityLayoutBinding sprintIntegratedFollowUpActivityLayoutBinding, SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity) {
    }

    public static final /* synthetic */ void access$backDialogShow(SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity) {
    }

    public static final /* synthetic */ void access$playClick(SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity) {
    }

    public static final /* synthetic */ void access$setCurrentReadFailTime$p(SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity, long j) {
    }

    public static final /* synthetic */ void access$setCurrentReadTime$p(SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity, long j) {
    }

    public static final /* synthetic */ void access$setErrorModel$p(SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMIsRecord$p(SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMediaPlayer$p(SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity, MediaPlayer mediaPlayer) {
    }

    public static final /* synthetic */ void access$setNeedFinish$p(SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setNeedUpdate$p(SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setPlayStatus(SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity, int i) {
    }

    public static final /* synthetic */ void access$setShowTransient$p(SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setStartTime$p(SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity, long j) {
    }

    public static /* synthetic */ void b(SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity, SprintIntegratedFollowUpActivityLayoutBinding sprintIntegratedFollowUpActivityLayoutBinding) {
    }

    private final void backDialogShow() {
    }

    public static /* synthetic */ void c(SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity, SprintUpdateReturnBean sprintUpdateReturnBean) {
    }

    private final void checkIsReadIndex() {
    }

    private final List<ReadBookModel> getBookReadDate(int i) {
        return null;
    }

    private final ScreenStatusListener getMScreenStatusListener() {
        return null;
    }

    private final ListeningMainViewModel getMainViewModel() {
        return null;
    }

    private final void initCurrentIndex() {
    }

    private final void initFragment() {
    }

    /* renamed from: initObserve$lambda-11 */
    private static final void m519initObserve$lambda-11(SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity, SprintUpdateReturnBean sprintUpdateReturnBean) {
    }

    private final void initPassData(boolean z, String str) {
    }

    static /* synthetic */ void initPassData$default(SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity, boolean z, String str, int i, Object obj) {
    }

    private final void initShowPrompt() {
    }

    /* renamed from: initShowPrompt$lambda-14$lambda-13 */
    private static final void m520initShowPrompt$lambda-14$lambda-13(SprintIntegratedFollowUpActivityLayoutBinding sprintIntegratedFollowUpActivityLayoutBinding, SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity) {
    }

    private final void initTitleDes() {
    }

    private final void playAudio() {
    }

    private final void playClick() {
    }

    private final void playNextSentence(boolean z) {
    }

    private final void removeLdbus() {
    }

    private final void setPlayStatus(int i) {
    }

    /* renamed from: setPlayStatus$lambda-16$lambda-15 */
    private static final void m521setPlayStatus$lambda-16$lambda-15(SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity, SprintIntegratedFollowUpActivityLayoutBinding sprintIntegratedFollowUpActivityLayoutBinding) {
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

    @Nullable
    public final PassScoreAndErrorTimesBean getReadingInfo() {
        return null;
    }

    public final int getSprintDataType() {
        return 0;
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
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.SprintIntegratedFollowUpActivity.initArgus():void");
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

    public final void setReadBookFragment(@Nullable ReadBookIntegratedFragment readBookIntegratedFragment) {
    }

    public final void setReadingInfo(@Nullable PassScoreAndErrorTimesBean passScoreAndErrorTimesBean) {
    }

    public final void setSprintDataType(int i) {
    }
}