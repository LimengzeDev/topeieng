package com.tpln.grindingears.ui.activity;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.utils.ScreenStatusListener;
import com.tpln.core.utils.net.NetChangeWatcher;
import com.tpln.grindingears.bean.GEStudentConfigModel;
import com.tpln.grindingears.bean.GEVideoDetail;
import com.tpln.grindingears.bean.GEVideoInfo;
import com.tpln.grindingears.bean.GeBaseListDataModel;
import com.tpln.grindingears.databinding.ActivityGrindingEarsVideoPlayBinding;
import com.tpln.grindingears.task.IMedTask;
import com.tpln.grindingears.task.TaskInfo;
import com.tpln.grindingears.ui.fragment.MedHorizontalFragment;
import com.tpln.grindingears.utils.VideoTimer;
import com.tpln.grindingears.viewmodel.GEVideoPlayViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.player.ali.utils.AliyunScreenMode;
import com.tpln.view.dialog.DialogEnCommonInput;
import com.tpln.view.dialog.EnCommonTipsDialog;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010V\u001a\u00020WH\u0016J\b\u0010X\u001a\u00020QH\u0016J\b\u0010Y\u001a\u00020WH\u0002J\u0010\u0010Z\u001a\u00020\u001f2\u0006\u0010[\u001a\u00020\u0010H\u0002J\u0010\u0010\\\u001a\u00020W2\u0006\u0010]\u001a\u00020\u0015H\u0002J\u0018\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020\f2\u0006\u0010]\u001a\u00020\u0015H\u0003J\b\u0010a\u001a\u00020WH\u0002J\b\u0010b\u001a\u00020WH\u0002J\b\u0010c\u001a\u00020WH\u0002J\b\u0010d\u001a\u00020\fH\u0016J\b\u0010e\u001a\u00020\fH\u0016J\u0012\u0010f\u001a\u00020W2\b\u0010g\u001a\u0004\u0018\u00010hH\u0002J\b\u0010i\u001a\u00020WH\u0002J\b\u0010j\u001a\u00020WH\u0002J\b\u0010k\u001a\u00020WH\u0016J\b\u0010l\u001a\u00020WH\u0016J\u0018\u0010m\u001a\u00020W2\u0006\u0010n\u001a\u00020o2\u0006\u00107\u001a\u000208H\u0002J\b\u0010p\u001a\u00020WH\u0002J\b\u0010q\u001a\u00020WH\u0016J\u0006\u0010r\u001a\u00020sJ\b\u0010t\u001a\u00020\u001fH\u0002J\b\u0010u\u001a\u00020\u001fH\u0016J\b\u0010v\u001a\u00020\u001fH\u0016J\u0018\u0010w\u001a\u00020W2\u0006\u0010`\u001a\u00020\f2\u0006\u0010]\u001a\u00020\u0015H\u0002J\b\u0010x\u001a\u00020WH\u0002J\b\u0010y\u001a\u00020WH\u0016J\u0012\u0010z\u001a\u00020W2\b\u0010g\u001a\u0004\u0018\u00010hH\u0014J\b\u0010{\u001a\u00020WH\u0015J\u001a\u0010|\u001a\u00020\u001f2\u0006\u0010}\u001a\u00020\f2\b\u0010~\u001a\u0004\u0018\u00010H\u0016J\t\u0010\u0001\u001a\u00020WH\u0014J\t\u0010\u0001\u001a\u00020WH\u0015J\t\u0010\u0001\u001a\u00020WH\u0014J\t\u0010\u0001\u001a\u00020WH\u0002J\t\u0010\u0001\u001a\u00020WH\u0002J\t\u0010\u0001\u001a\u00020WH\u0002J1\u0010\u0001\u001a\u00020W2\u0007\u0010\u0001\u001a\u00020\f2\u0007\u0010\u0001\u001a\u00020\u001f2\t\b\u0002\u0010\u0001\u001a\u00020\u00152\t\b\u0002\u0010\u0001\u001a\u00020\fH\u0002J\u0012\u0010\u0001\u001a\u00020W2\u0007\u0010\u0001\u001a\u00020\u001fH\u0002J1\u0010\u0001\u001a\u00020W2\u0007\u0010\u0001\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010I\u001a\u00020\f2\r\u0010\u0001\u001a\b\u0012\u0004\u0012\u0002080KH\u0002J\t\u0010\u0001\u001a\u00020WH\u0002J\t\u0010\u0001\u001a\u00020WH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\fXD¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010XD¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u0010XD¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0015X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0015X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u001fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0015X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0015X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0004¢\u0006\u0002\n\u0000R\u001a\u0010-\u001a\u00020.X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u000e\u00103\u001a\u000204X\u0004¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000108X\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010:X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010;\u001a\u0004\u0018\u00010<X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u000e\u0010A\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020FX\u0004¢\u0006\u0002\n\u0000R\u001a\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0HX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R \u0010J\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u0002080K0HX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0015X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0015X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010P\u001a\u00020Q8BX\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bR\u0010S¨\u0006\u0001"}, d2 = {"Lcom/tpln/grindingears/ui/activity/GrindingEarsVideoPlayActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/grindingears/databinding/ActivityGrindingEarsVideoPlayBinding;", "Lme/jessyan/autosize/internal/CancelAdapt;", "()V", "BRIGHTNESS_ADJ_URI", "Landroid/net/Uri;", "BRIGHTNESS_MODE_URI", "BRIGHTNESS_URI", "BrightnessObserver", "Landroid/database/ContentObserver;", "MIN_CLICK_DELAY_TIME", "", "getMIN_CLICK_DELAY_TIME", "()I", "PLANNER_ACTION_FINISH_ORDERLY_TASK", "", "TAG", "getTAG", "()Ljava/lang/String;", "audioId", "", "audioLocked", "currentMode", "Lcom/tpln/player/ali/utils/AliyunScreenMode;", "currentUserId", "filmID", "filmKind", "horType", "introduction", "isFirstLoad", "", "isGroupClick", "isInit", "isLoop", "isOpenShiTing", "isPageComplete", "isPlanner", "isRegistered", "isScreenOff", "lastAudioId", "lastClickTime", "mCurrentPage", "mHandleTimer", "Lcom/tpln/grindingears/utils/VideoTimer;", "mNetChangeWatcher", "Lcom/tpln/core/utils/net/NetChangeWatcher;", "getMNetChangeWatcher", "()Lcom/tpln/core/utils/net/NetChangeWatcher;", "setMNetChangeWatcher", "(Lcom/tpln/core/utils/net/NetChangeWatcher;)V", "mPlannerReceiver", "Landroid/content/BroadcastReceiver;", "medHorizontalFragment", "Lcom/tpln/grindingears/ui/fragment/MedHorizontalFragment;", "medInfo", "Lcom/tpln/grindingears/bean/GEVideoInfo;", "medTask", "Lcom/tpln/grindingears/task/IMedTask;", "netwifiDialog", "Lcom/tpln/view/dialog/EnCommonTipsDialog;", "getNetwifiDialog", "()Lcom/tpln/view/dialog/EnCommonTipsDialog;", "setNetwifiDialog", "(Lcom/tpln/view/dialog/EnCommonTipsDialog;)V", "pageSize", "pageType", "playPage", "playSelection", "screenStatusListener", "Lcom/tpln/core/utils/ScreenStatusListener;", "selectGroupMap", "", "selectPosition", "serialDetailMap", "", "timeRequestType", "totalPage", "totalRows", "videoDuration", "viewModel", "Lcom/tpln/grindingears/viewmodel/GEVideoPlayViewModel;", "getViewModel", "()Lcom/tpln/grindingears/viewmodel/GEVideoPlayViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindAction", "", "bindVm", "closeVideoTipQuest", "containsChinese", "input", "convertFragmentListWithTotalRows", "size", "convertRadioButtonWithPageIndex", "Landroid/widget/RadioButton;", "i", "dillPlayerScreen", "dissWifiDialog", "excuteSelectVideo", "getDialogLoadingIcon", "getLayoutId", "handlerBundleRestore", "savedInstanceState", "Landroid/os/Bundle;", "handoffVideo", "inisetOnPlayModeClickListener", "initData", "initObserve", "initTaskImpl", "taskInfo", "Lcom/tpln/grindingears/task/TaskInfo;", "initVideoPlay", "initView", "initWifiDilagConfig", "Lcom/tpln/view/dialog/DialogEnCommonInput;", "isMainPlaner", "isShowEmptyButton", "isShowProtection", "layoutGroup", "loadPage", "onBackPressed", "onCreate", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onPause", "onResume", "onStop", "openShiTing", "registPlannerReceiver", "registerOberver", "sendMedPlaySecondTime", "finalTimeCount", "isFinishOnce", "currentTime", "stuLearningTimes", "setFavorite", "isSelect", "showFragment", "index", "datas", "stopVideo", "unregisterOberver", "grindingears_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "视频详情", path = "/GrindingEars/detail")
/* compiled from: GrindingEarsVideoPlayActivity.kt */
public final class GrindingEarsVideoPlayActivity extends UiStateActivity<ActivityGrindingEarsVideoPlayBinding> implements CancelAdapt {
    @NotNull
    private final Uri BRIGHTNESS_ADJ_URI;
    @NotNull
    private final Uri BRIGHTNESS_MODE_URI;
    @NotNull
    private final Uri BRIGHTNESS_URI;
    @Nullable
    private final ContentObserver BrightnessObserver;
    private final int MIN_CLICK_DELAY_TIME;
    @NotNull
    private final String PLANNER_ACTION_FINISH_ORDERLY_TASK;
    @NotNull
    private final String TAG;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private long audioId;
    private int audioLocked;
    @Nullable
    private AliyunScreenMode currentMode;
    @Nullable
    private String currentUserId;
    private long filmID;
    private long filmKind;
    private int horType;
    @Nullable
    private String introduction;
    private boolean isFirstLoad;
    private boolean isGroupClick;
    private boolean isInit;
    private boolean isLoop;
    private boolean isOpenShiTing;
    private boolean isPageComplete;
    private boolean isPlanner;
    private boolean isRegistered;
    private boolean isScreenOff;
    private long lastAudioId;
    private long lastClickTime;
    private int mCurrentPage;
    @NotNull
    private final VideoTimer mHandleTimer;
    @NotNull
    private NetChangeWatcher mNetChangeWatcher;
    @NotNull
    private final BroadcastReceiver mPlannerReceiver;
    @Nullable
    private MedHorizontalFragment medHorizontalFragment;
    @Nullable
    private GEVideoInfo medInfo;
    @Nullable
    private IMedTask medTask;
    @Nullable
    private EnCommonTipsDialog netwifiDialog;
    private final int pageSize;
    private int pageType;
    private int playPage;
    private int playSelection;
    @NotNull
    private final ScreenStatusListener screenStatusListener;
    @NotNull
    private Map<Integer, Integer> selectGroupMap;
    private int selectPosition;
    @NotNull
    private Map<Integer, List<GEVideoInfo>> serialDetailMap;
    private int timeRequestType;
    private int totalPage;
    private long totalRows;
    private long videoDuration;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity) {
    }

    public static final /* synthetic */ void access$closeVideoTipQuest(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity) {
    }

    public static final /* synthetic */ void access$dillPlayerScreen(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity) {
    }

    public static final /* synthetic */ void access$dissWifiDialog(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity) {
    }

    public static final /* synthetic */ void access$handoffVideo(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity) {
    }

    public static final /* synthetic */ void access$loadPage(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity) {
    }

    public static final /* synthetic */ void access$sendMedPlaySecondTime(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, int i, boolean z, long j, int i2) {
    }

    public static final /* synthetic */ void access$setCurrentMode$p(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, AliyunScreenMode aliyunScreenMode) {
    }

    public static final /* synthetic */ void access$setFilmID$p(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, long j) {
    }

    public static final /* synthetic */ void access$setLastClickTime$p(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, long j) {
    }

    public static final /* synthetic */ void access$setLoop$p(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMCurrentPage$p(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, int i) {
    }

    public static final /* synthetic */ void access$setPageComplete$p(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setScreenOff$p(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setSelectPosition$p(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, int i) {
    }

    public static final /* synthetic */ void access$setTimeRequestType$p(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, int i) {
    }

    public static final /* synthetic */ void access$stopVideo(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity) {
    }

    public static /* synthetic */ void b(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, GEStudentConfigModel gEStudentConfigModel) {
    }

    public static /* synthetic */ void c(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity) {
    }

    private final void closeVideoTipQuest() {
    }

    private final boolean containsChinese(String str) {
        return false;
    }

    private final void convertFragmentListWithTotalRows(long j) {
    }

    @SensorsDataInstrumented
    /* renamed from: convertFragmentListWithTotalRows$lambda-14 */
    private static final void m333convertFragmentListWithTotalRows$lambda-14(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, RadioGroup radioGroup, int i) {
    }

    @SuppressLint({"SetTextI18n", "ResourceType"})
    private final RadioButton convertRadioButtonWithPageIndex(int i, long j) {
        return null;
    }

    public static /* synthetic */ void d(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, String str) {
    }

    private final void dillPlayerScreen() {
    }

    private final void dissWifiDialog() {
    }

    public static /* synthetic */ void e(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, RadioGroup radioGroup, int i) {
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
    private final void excuteSelectVideo() {
        /*
        r10 = this;
        return;	 Catch:{ Exception -> 0x00a4 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.grindingears.ui.activity.GrindingEarsVideoPlayActivity.excuteSelectVideo():void");
    }

    public static /* synthetic */ void f(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, GEVideoDetail gEVideoDetail) {
    }

    public static /* synthetic */ void g(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, GeBaseListDataModel geBaseListDataModel) {
    }

    private final GEVideoPlayViewModel getViewModel() {
        return null;
    }

    public static /* synthetic */ void h(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, GEStudentConfigModel gEStudentConfigModel) {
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
    private final void handlerBundleRestore(android.os.Bundle r4) {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.grindingears.ui.activity.GrindingEarsVideoPlayActivity.handlerBundleRestore(android.os.Bundle):void");
    }

    private final void handoffVideo() {
    }

    public static /* synthetic */ void i(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, GEVideoDetail gEVideoDetail) {
    }

    private final void inisetOnPlayModeClickListener() {
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m334initObserve$lambda-1(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, String str) {
    }

    /* renamed from: initObserve$lambda-12 */
    private static final void m335initObserve$lambda-12(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, GeBaseListDataModel geBaseListDataModel) {
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m336initObserve$lambda-2(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, GEStudentConfigModel gEStudentConfigModel) {
    }

    /* renamed from: initObserve$lambda-4 */
    private static final void m337initObserve$lambda-4(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, GEStudentConfigModel gEStudentConfigModel) {
    }

    /* renamed from: initObserve$lambda-5 */
    private static final void m338initObserve$lambda-5(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, String str) {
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
    /* renamed from: initObserve$lambda-8 */
    private static final void m339initObserve$lambda-8(com.tpln.grindingears.ui.activity.GrindingEarsVideoPlayActivity r11, com.tpln.grindingears.bean.GEVideoDetail r12) {
        /*
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.grindingears.ui.activity.GrindingEarsVideoPlayActivity.initObserve$lambda-8(com.tpln.grindingears.ui.activity.GrindingEarsVideoPlayActivity, com.tpln.grindingears.bean.GEVideoDetail):void");
    }

    /* renamed from: initObserve$lambda-9 */
    private static final void m340initObserve$lambda-9(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, GEVideoDetail gEVideoDetail) {
    }

    private final void initTaskImpl(TaskInfo taskInfo, GEVideoInfo gEVideoInfo) {
    }

    private final void initVideoPlay() {
    }

    /* renamed from: initVideoPlay$lambda-17 */
    private static final void m341initVideoPlay$lambda-17(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity) {
    }

    /* renamed from: initVideoPlay$lambda-19 */
    private static final void m342initVideoPlay$lambda-19(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity) {
    }

    private final boolean isMainPlaner() {
        return false;
    }

    public static /* synthetic */ void j(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity) {
    }

    public static /* synthetic */ void k(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, String str) {
    }

    private final void layoutGroup(int i, long j) {
    }

    private final void loadPage() {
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
    private final void openShiTing() {
        /*
        r6 = this;
        return;	 Catch:{ Exception -> 0x0043 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.grindingears.ui.activity.GrindingEarsVideoPlayActivity.openShiTing():void");
    }

    /* renamed from: openShiTing$lambda-0 */
    private static final void m343openShiTing$lambda-0(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity) {
    }

    private final void registPlannerReceiver() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:2:0x0001 in {1, 3} preds:[]
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.computeDominators(Unknown Source:184)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:0)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private final void registerOberver() {
        /*
        r4 = this;
        return;	 Catch:{ all -> 0x002a }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.grindingears.ui.activity.GrindingEarsVideoPlayActivity.registerOberver():void");
    }

    private final void sendMedPlaySecondTime(int i, boolean z, long j, int i2) {
    }

    static /* synthetic */ void sendMedPlaySecondTime$default(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, int i, boolean z, long j, int i2, int i3, Object obj) {
    }

    private final void setFavorite(boolean z) {
    }

    private final void showFragment(int i, int i2, int i3, List<GEVideoInfo> list) {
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
    private final void stopVideo() {
        /*
        r1 = this;
        return;	 Catch:{ Exception -> 0x000c }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.grindingears.ui.activity.GrindingEarsVideoPlayActivity.stopVideo():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:2:0x0001 in {1, 3} preds:[]
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.computeDominators(Unknown Source:184)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:0)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private final void unregisterOberver() {
        /*
        r2 = this;
        return;	 Catch:{ all -> 0x0014 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.grindingears.ui.activity.GrindingEarsVideoPlayActivity.unregisterOberver():void");
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    public void bindAction() {
    }

    public BaseViewModel bindVm() {
        return null;
    }

    public int getDialogLoadingIcon() {
        return 0;
    }

    public int getLayoutId() {
        return 0;
    }

    public final int getMIN_CLICK_DELAY_TIME() {
        return 0;
    }

    @NotNull
    public final NetChangeWatcher getMNetChangeWatcher() {
        return null;
    }

    @Nullable
    public final EnCommonTipsDialog getNetwifiDialog() {
        return null;
    }

    @NotNull
    public final String getTAG() {
        return null;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    @NotNull
    public final DialogEnCommonInput initWifiDilagConfig() {
        return null;
    }

    public boolean isShowEmptyButton() {
        return true;
    }

    public boolean isShowProtection() {
        return true;
    }

    public void onBackPressed() {
    }

    protected void onCreate(@Nullable Bundle bundle) {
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
    @android.annotation.SuppressLint({"MissingSuperCall"})
    protected void onDestroy() {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.grindingears.ui.activity.GrindingEarsVideoPlayActivity.onDestroy():void");
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    protected void onPause() {
    }

    @SuppressLint({"MissingSuperCall"})
    protected void onResume() {
    }

    protected void onStop() {
    }

    public final void setMNetChangeWatcher(@NotNull NetChangeWatcher netChangeWatcher) {
    }

    public final void setNetwifiDialog(@Nullable EnCommonTipsDialog enCommonTipsDialog) {
    }
}