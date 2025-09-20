package com.tpln.tpetplistening.activity;

import com.tpln.bookview.fragment.BookViewFragment;
import com.tpln.core.utils.timing.TimingObserver;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.tpetplistening.adapter.ListenImageListDataAdapter;
import com.tpln.tpetplistening.adapter.ListenProgressAdapter;
import com.tpln.tpetplistening.bean.ETPListenProgressBean;
import com.tpln.tpetplistening.databinding.ActivityListenEtplisteningBinding;
import com.tpln.tpetplistening.viewModel.ETPListenReadViewModel;
import com.tpln.tpetplistening.viewModel.Recommend;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012*\u0001\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u00107\u001a\u000208H\u0002J\b\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u000208H\u0002J\b\u0010<\u001a\u00020\u0018H\u0016J\u0012\u0010=\u001a\u0002082\b\u0010>\u001a\u0004\u0018\u00010?H\u0002J\b\u0010@\u001a\u000208H\u0016J\b\u0010A\u001a\u000208H\u0016J\b\u0010B\u001a\u000208H\u0016J\b\u0010C\u001a\u000208H\u0016J\b\u0010D\u001a\u000208H\u0014J\b\u0010E\u001a\u000208H\u0014J\b\u0010F\u001a\u000208H\u0014J\b\u0010G\u001a\u000208H\u0002J\u0010\u0010H\u001a\u0002082\u0006\u0010I\u001a\u00020\u0012H\u0002J\b\u0010J\u001a\u000208H\u0002J\b\u0010K\u001a\u000208H\u0002J\b\u0010L\u001a\u00020\u0012H\u0002J\b\u0010M\u001a\u000208H\u0002J\b\u0010N\u001a\u000208H\u0002J\u0010\u0010O\u001a\u0002082\u0006\u0010P\u001a\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000RJ\u0010\u0006\u001a>\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b\u0018\u00010\u0007j&\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\n\u0018\u0001`\tX\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00020\u0005`\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0013\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0015\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00020\u0005`\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00020\u0005`\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020)X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020)X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u000e¢\u0006\u0002\n\u0000R\u001e\u0010.\u001a\u0012\u0012\u0004\u0012\u00020/0\u0007j\b\u0012\u0004\u0012\u00020/`\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X.¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0004¢\u0006\u0002\n\u0000¨\u0006Q"}, d2 = {"Lcom/tpln/tpetplistening/activity/ListenActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/tpetplistening/databinding/ActivityListenEtplisteningBinding;", "()V", "LISTEN_COUNTDOWN_TIME_KEY", "", "bookContentList", "Ljava/util/ArrayList;", "Ljava/util/HashMap;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/HashMap;", "bookList", "bookViewFragment", "Lcom/tpln/bookview/fragment/BookViewFragment;", "bookViewListener", "com/tpln/tpetplistening/activity/ListenActivity$bookViewListener$1", "Lcom/tpln/tpetplistening/activity/ListenActivity$bookViewListener$1;", "completeOnce", "", "displayContentList", "", "", "imageAllList", "imageIndex", "", "imageList", "imageListAdapter", "Lcom/tpln/tpetplistening/adapter/ListenImageListDataAdapter;", "imageListSize", "imgPath", "imgPosition", "indexInList", "initSentenceIndex", "isLoop", "isPlaying", "isShowText", "isTimePause", "itemWidth", "lastImgPath", "listIndex", "mCountTime", "", "mPauseTime", "mp3Duration", "progressAdapter", "Lcom/tpln/tpetplistening/adapter/ListenProgressAdapter;", "progressList", "Lcom/tpln/tpetplistening/bean/ETPListenProgressBean;", "scheduler", "Ljava/util/concurrent/ScheduledExecutorService;", "startTimer", "timingObserver", "Lcom/tpln/core/utils/timing/TimingObserver;", "viewModel", "Lcom/tpln/tpetplistening/viewModel/ETPListenReadViewModel;", "addTimerObserver", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getImageListData", "getLayoutId", "getRecommendData", "recommend", "Lcom/tpln/tpetplistening/viewModel/Recommend;", "initData", "initObserve", "initView", "onBackPressed", "onDestroy", "onPause", "onResume", "setProgressRecyclerView", "setStartReading", "playStatus", "startTiming", "stopTiming", "timingRunning", "toAdvancedRetellingActivity", "updateFavoriteStatus", "updateProgressPosition", "showImgPosition", "etplistening_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: ListenActivity.kt */
public final class ListenActivity extends UiStateActivity<ActivityListenEtplisteningBinding> {
    @NotNull
    private final String LISTEN_COUNTDOWN_TIME_KEY;
    @Nullable
    private ArrayList<HashMap<String, String>> bookContentList;
    @NotNull
    private ArrayList<String> bookList;
    @Nullable
    private BookViewFragment bookViewFragment;
    @NotNull
    private final ListenActivity$bookViewListener$1 bookViewListener;
    private boolean completeOnce;
    @Nullable
    private List<Map<String, String>> displayContentList;
    @NotNull
    private ArrayList<String> imageAllList;
    private int imageIndex;
    @NotNull
    private ArrayList<String> imageList;
    @Nullable
    private ListenImageListDataAdapter imageListAdapter;
    private int imageListSize;
    @NotNull
    private String imgPath;
    private int imgPosition;
    private int indexInList;
    private int initSentenceIndex;
    private boolean isLoop;
    private boolean isPlaying;
    private boolean isShowText;
    private boolean isTimePause;
    private int itemWidth;
    @NotNull
    private String lastImgPath;
    private int listIndex;
    private long mCountTime;
    private long mPauseTime;
    private long mp3Duration;
    @Nullable
    private ListenProgressAdapter progressAdapter;
    @NotNull
    private ArrayList<ETPListenProgressBean> progressList;
    private ScheduledExecutorService scheduler;
    private boolean startTimer;
    @NotNull
    private TimingObserver timingObserver;
    @NotNull
    private final ETPListenReadViewModel viewModel;

    public static /* synthetic */ void a(ActivityListenEtplisteningBinding activityListenEtplisteningBinding) {
    }

    public static final /* synthetic */ void access$getRecommendData(ListenActivity listenActivity, Recommend recommend) {
    }

    public static final /* synthetic */ void access$setCompleteOnce$p(ListenActivity listenActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setImageIndex$p(ListenActivity listenActivity, int i) {
    }

    public static final /* synthetic */ void access$setImageListSize$p(ListenActivity listenActivity, int i) {
    }

    public static final /* synthetic */ void access$setImgPath$p(ListenActivity listenActivity, String str) {
    }

    public static final /* synthetic */ void access$setImgPosition$p(ListenActivity listenActivity, int i) {
    }

    public static final /* synthetic */ void access$setIndexInList$p(ListenActivity listenActivity, int i) {
    }

    public static final /* synthetic */ void access$setListIndex$p(ListenActivity listenActivity, int i) {
    }

    public static final /* synthetic */ void access$setLoop$p(ListenActivity listenActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMCountTime$p(ListenActivity listenActivity, long j) {
    }

    public static final /* synthetic */ void access$setMPauseTime$p(ListenActivity listenActivity, long j) {
    }

    public static final /* synthetic */ void access$setShowText$p(ListenActivity listenActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setStartReading(ListenActivity listenActivity, boolean z) {
    }

    public static final /* synthetic */ void access$toAdvancedRetellingActivity(ListenActivity listenActivity) {
    }

    public static final /* synthetic */ void access$updateFavoriteStatus(ListenActivity listenActivity) {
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
    private final void addTimerObserver() {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x000d }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.tpetplistening.activity.ListenActivity.addTimerObserver():void");
    }

    public static /* synthetic */ void b(ListenActivity listenActivity) {
    }

    public static /* synthetic */ void c(ListenActivity listenActivity) {
    }

    public static /* synthetic */ void d(ListenActivity listenActivity, ActivityListenEtplisteningBinding activityListenEtplisteningBinding) {
    }

    public static /* synthetic */ void e(ListenActivity listenActivity) {
    }

    public static /* synthetic */ void f(ListenActivity listenActivity) {
    }

    private final void getImageListData() {
    }

    /* renamed from: getImageListData$lambda-8 */
    private static final void m625getImageListData$lambda-8(ListenActivity listenActivity) {
    }

    /* renamed from: getImageListData$lambda-8$lambda-7 */
    private static final void m626getImageListData$lambda-8$lambda-7(ListenActivity listenActivity) {
    }

    /* renamed from: getImageListData$lambda-8$lambda-7$lambda-6 */
    private static final void m627getImageListData$lambda-8$lambda-7$lambda-6(ListenActivity listenActivity) {
    }

    private final void getRecommendData(Recommend recommend) {
    }

    /* renamed from: initData$lambda-5$lambda-3 */
    private static final void m628initData$lambda-5$lambda-3(ListenActivity listenActivity, ActivityListenEtplisteningBinding activityListenEtplisteningBinding) {
    }

    /* renamed from: initData$lambda-5$lambda-3$lambda-2 */
    private static final void m629initData$lambda-5$lambda-3$lambda-2(ActivityListenEtplisteningBinding activityListenEtplisteningBinding) {
    }

    private final void setProgressRecyclerView() {
    }

    /* renamed from: setProgressRecyclerView$lambda-10 */
    private static final void m630setProgressRecyclerView$lambda-10(ListenActivity listenActivity) {
    }

    private final void setStartReading(boolean z) {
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
    private final void startTiming() {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.tpetplistening.activity.ListenActivity.startTiming():void");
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
    private final void stopTiming() {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.tpetplistening.activity.ListenActivity.stopTiming():void");
    }

    private final boolean timingRunning() {
        return false;
    }

    private final void toAdvancedRetellingActivity() {
    }

    private final void updateFavoriteStatus() {
    }

    private final void updateProgressPosition(int i) {
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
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
    public void initData() {
        /*
        r9 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.tpetplistening.activity.ListenActivity.initData():void");
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public void onBackPressed() {
    }

    protected void onDestroy() {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }
}