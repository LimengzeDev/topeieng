package com.tpln.dub.seg.activity;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.dub.BaseDubPubActivity;
import com.tpln.dub.databinding.DubActivityVideoRankBinding;
import com.tpln.dub.seg.mode.FReadParams;
import com.tpln.dub.seg.mode.SegDubResModel;
import com.tpln.dub.seg.util.HomeKeyReceiver;
import com.tpln.dub.seg.viewmode.SegViewMode;
import com.tpln.dub.studycircle.model.SpokenIpeiyinRankModel;
import com.tpln.dub.video.adapter.SpokenAttentionListAdapter;
import com.tpln.dub.video.adapter.SpokenIpeiyinRankAdapter;
import com.tpln.dub.video.model.SpokenIpeiyinRankData;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b)\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010K\u001a\u00020\u001aH\u0002J$\u0010L\u001a\u00020\u001a2\u001a\u0010M\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u0010H\u0002J \u0010N\u001a\u00020\u001a2\u0016\u0010M\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010H\u0002J\b\u0010O\u001a\u00020PH\u0016J\u0006\u0010Q\u001a\u00020\fJ\b\u0010R\u001a\u00020\u001aH\u0002J\u0006\u0010S\u001a\u00020TJ\b\u0010U\u001a\u00020\u0006H\u0016J\b\u0010V\u001a\u00020\fH\u0002J\b\u0010W\u001a\u00020\u001aH\u0016J\b\u0010X\u001a\u00020\u001aH\u0016J\b\u0010Y\u001a\u00020\u001aH\u0016J\b\u0010Z\u001a\u00020\u001aH\u0002J\b\u0010[\u001a\u00020\u001aH\u0016J\b\u0010\\\u001a\u00020\fH\u0016J\u0010\u0010]\u001a\u00020\f2\b\u0010^\u001a\u0004\u0018\u00010(J\b\u0010_\u001a\u00020\u001aH\u0002J\b\u0010`\u001a\u00020 H\u0016J\b\u0010a\u001a\u00020\u001aH\u0002J\u0006\u0010b\u001a\u00020\u001aJ\b\u0010c\u001a\u00020\u001aH\u0016J\u0010\u0010d\u001a\u00020\u001a2\u0006\u0010e\u001a\u00020(H\u0016J\u0012\u0010f\u001a\u00020\u001a2\b\u0010g\u001a\u0004\u0018\u00010TH\u0014J\b\u0010h\u001a\u00020\u001aH\u0014J\b\u0010i\u001a\u00020\u001aH\u0014J\b\u0010j\u001a\u00020\u001aH\u0014J\b\u0010k\u001a\u00020\u001aH\u0003J\b\u0010l\u001a\u00020\u0012H\u0016J\u0010\u0010m\u001a\u00020\u001a2\u0006\u0010n\u001a\u00020\fH\u0002J\u0006\u0010o\u001a\u00020\u001aJ\b\u0010p\u001a\u00020\u001aH\u0002J\b\u0010q\u001a\u00020\u001aH\u0002J\u0006\u0010r\u001a\u00020\u001aJ\u0018\u0010s\u001a\u00020\u001a2\u0006\u0010n\u001a\u00020\f2\u0006\u0010t\u001a\u00020\fH\u0002J\u0010\u0010u\u001a\u00020\u001a2\u0006\u0010n\u001a\u00020\fH\u0002J\b\u0010v\u001a\u00020\u001aH\u0002J\b\u0010w\u001a\u00020\u001aH\u0002J&\u0010x\u001a\u00020\u001a2\u0006\u0010y\u001a\u00020\u00122\u0006\u0010z\u001a\u00020\u00122\u0006\u0010{\u001a\u00020\u00122\u0006\u0010|\u001a\u00020\u0006R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\"\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u00020\u001a8BX\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010,\u001a\u00020-8BX\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b.\u0010/R\u0010\u00102\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0014\u00103\u001a\u00020\u001a8BX\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u001cR\u000e\u00105\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0004¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010:X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010=\u001a\n\u0012\u0004\u0012\u00020?\u0018\u00010>X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010@\u001a\u0004\u0018\u00010AX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010CX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010D\u001a\u00020\u0006XD¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\bR\u001a\u0010F\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\b\"\u0004\bH\u0010\nR\u0010\u0010I\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000¨\u0006}"}, d2 = {"Lcom/tpln/dub/seg/activity/SegDubMainActivity;", "Lcom/tpln/dub/BaseDubPubActivity;", "Lcom/tpln/dub/databinding/DubActivityVideoRankBinding;", "Landroid/view/View$OnClickListener;", "()V", "attentionCurrentPage", "", "getAttentionCurrentPage", "()I", "setAttentionCurrentPage", "(I)V", "attentionHaveData", "", "attentionListData", "Ljava/util/ArrayList;", "Lcom/tpln/dub/studycircle/model/SpokenIpeiyinRankModel;", "Lkotlin/collections/ArrayList;", "bookID", "", "bookName", "bookPath", "coverUrl", "exitType", "fReadParams", "Lcom/tpln/dub/seg/mode/FReadParams;", "guanzhu", "", "getGuanzhu", "()Lkotlin/Unit;", "homeKeyReceiver", "Lcom/tpln/dub/seg/util/HomeKeyReceiver;", "initTime", "", "isFirst", "isInitOk", "isSlidingToLeft", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "listZanIndex", "llEmpty", "Landroid/view/View;", "mLocalFullPath", "mOnScrollListener", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "mViewModel", "Lcom/tpln/dub/seg/viewmode/SegViewMode;", "getMViewModel", "()Lcom/tpln/dub/seg/viewmode/SegViewMode;", "mViewModel$delegate", "Lkotlin/Lazy;", "oralName", "rank", "getRank", "rankTotalNum", "receiver", "Landroid/content/BroadcastReceiver;", "segId", "segResMode", "Lcom/tpln/dub/seg/mode/SegDubResModel;", "spokenAttentionListAdapter", "Lcom/tpln/dub/video/adapter/SpokenAttentionListAdapter;", "spokenIpeiyinActivity", "Ljava/lang/ref/WeakReference;", "Landroidx/fragment/app/FragmentActivity;", "spokenIpeiyinRankAdapter", "Lcom/tpln/dub/video/adapter/SpokenIpeiyinRankAdapter;", "spokenIpeiyinRankResponseData", "Lcom/tpln/dub/video/model/SpokenIpeiyinRankData;", "tryMax", "getTryMax", "tryStartTime", "getTryStartTime", "setTryStartTime", "videoPath", "wordNum", "assignViews", "bindAttention", "data", "bindRankAdapter", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "checkParams", "exitBindTrack", "getJumpParams", "Landroid/os/Bundle;", "getLayoutId", "haveNoRoleSentence", "initArgus", "initData", "initObserve", "initVideo", "initView", "isKeepScreenOn", "isVisibleLocal", "target", "jumpSettlementReading", "keepScreenOnSpaceTime", "loadData", "loadSegRes", "onBackPressed", "onClick", "v", "onCreate", "savedInstanceState", "onDestroy", "onPause", "onResume", "preData", "setTag", "showAttention", "isShow", "showError", "showExitDialog", "showNoRoleAlertDialog", "showNone", "showRank", "isSuccess", "showVideo", "startFollowRead", "startFollowReadForJump", "zan", "studentEbookID", "isThumbUp", "studentID", "itemIndex", "dub_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "i配音片段配音主页", path = "/dubbing/seg/main")
/* compiled from: SegDubMainActivity.kt */
public final class SegDubMainActivity extends BaseDubPubActivity<DubActivityVideoRankBinding> implements OnClickListener {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private int attentionCurrentPage;
    private boolean attentionHaveData;
    @Nullable
    private ArrayList<SpokenIpeiyinRankModel> attentionListData;
    @Nullable
    private String bookID;
    @Nullable
    private String bookName;
    @Nullable
    private String bookPath;
    @Nullable
    private String coverUrl;
    private int exitType;
    @Nullable
    private FReadParams fReadParams;
    @Nullable
    private HomeKeyReceiver homeKeyReceiver;
    private long initTime;
    private boolean isFirst;
    private boolean isInitOk;
    private boolean isSlidingToLeft;
    @Nullable
    private LinearLayoutManager layoutManager;
    private int listZanIndex;
    @Nullable
    private View llEmpty;
    @Nullable
    private String mLocalFullPath;
    @NotNull
    private final OnScrollListener mOnScrollListener;
    @NotNull
    private final Lazy mViewModel$delegate;
    @Nullable
    private String oralName;
    private int rankTotalNum;
    @NotNull
    private final BroadcastReceiver receiver;
    @Nullable
    private String segId;
    @Nullable
    private SegDubResModel segResMode;
    @Nullable
    private SpokenAttentionListAdapter spokenAttentionListAdapter;
    @Nullable
    private WeakReference<FragmentActivity> spokenIpeiyinActivity;
    @Nullable
    private SpokenIpeiyinRankAdapter spokenIpeiyinRankAdapter;
    @Nullable
    private SpokenIpeiyinRankData spokenIpeiyinRankResponseData;
    private final int tryMax;
    private int tryStartTime;
    @Nullable
    private String videoPath;
    @Nullable
    private String wordNum;

    public static /* synthetic */ void a(SegDubMainActivity segDubMainActivity, Result result) {
    }

    public static final /* synthetic */ void access$dismissPubLoading(SegDubMainActivity segDubMainActivity) {
    }

    public static final /* synthetic */ void access$exitBindTrack(SegDubMainActivity segDubMainActivity) {
    }

    public static final /* synthetic */ void access$getGuanzhu(SegDubMainActivity segDubMainActivity) {
    }

    public static final /* synthetic */ void access$jumpSettlementReading(SegDubMainActivity segDubMainActivity) {
    }

    public static final /* synthetic */ void access$loadData(SegDubMainActivity segDubMainActivity) {
    }

    public static final /* synthetic */ void access$setBookPath$p(SegDubMainActivity segDubMainActivity, String str) {
    }

    public static final /* synthetic */ void access$setExitType$p(SegDubMainActivity segDubMainActivity, int i) {
    }

    public static final /* synthetic */ void access$setHomeKeyReceiver$p(SegDubMainActivity segDubMainActivity, HomeKeyReceiver homeKeyReceiver) {
    }

    public static final /* synthetic */ void access$setSlidingToLeft$p(SegDubMainActivity segDubMainActivity, boolean z) {
    }

    public static final /* synthetic */ void access$startFollowRead(SegDubMainActivity segDubMainActivity) {
    }

    public static final /* synthetic */ void access$startFollowReadForJump(SegDubMainActivity segDubMainActivity) {
    }

    private final void assignViews() {
    }

    public static /* synthetic */ void b(SegDubMainActivity segDubMainActivity, Result result) {
    }

    private final void bindAttention(ArrayList<SpokenIpeiyinRankModel> arrayList) {
    }

    private final void bindRankAdapter(ArrayList<SpokenIpeiyinRankModel> arrayList) {
    }

    public static /* synthetic */ void c(SegDubMainActivity segDubMainActivity, Result result) {
    }

    public static /* synthetic */ void d(SegDubMainActivity segDubMainActivity, Result result) {
    }

    public static /* synthetic */ void e(SegDubMainActivity segDubMainActivity, Result result) {
    }

    private final void exitBindTrack() {
    }

    public static /* synthetic */ void f(SegDubMainActivity segDubMainActivity, Result result) {
    }

    public static /* synthetic */ void g(SegDubMainActivity segDubMainActivity, Result result) {
    }

    private final Unit getGuanzhu() {
        return null;
    }

    private final SegViewMode getMViewModel() {
        return null;
    }

    private final Unit getRank() {
        return null;
    }

    private final boolean haveNoRoleSentence() {
        return false;
    }

    /* renamed from: initObserve$lambda-18 */
    private static final void m146initObserve$lambda-18(SegDubMainActivity segDubMainActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-19 */
    private static final void m147initObserve$lambda-19(SegDubMainActivity segDubMainActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-21 */
    private static final void m148initObserve$lambda-21(SegDubMainActivity segDubMainActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-22 */
    private static final void m149initObserve$lambda-22(SegDubMainActivity segDubMainActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-25 */
    private static final void m150initObserve$lambda-25(SegDubMainActivity segDubMainActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-26 */
    private static final void m151initObserve$lambda-26(SegDubMainActivity segDubMainActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-28 */
    private static final void m152initObserve$lambda-28(SegDubMainActivity segDubMainActivity, Result result) {
    }

    private final void initVideo() {
    }

    private final void jumpSettlementReading() {
    }

    private final void loadData() {
    }

    @SuppressLint({"SetTextI18n"})
    private final void preData() {
    }

    private final void showAttention(boolean z) {
    }

    private final void showExitDialog() {
    }

    private final void showNoRoleAlertDialog() {
    }

    private final void showRank(boolean z, boolean z2) {
    }

    private final void showVideo(boolean z) {
    }

    private final void startFollowRead() {
    }

    private final void startFollowReadForJump() {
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

    public final boolean checkParams() {
        return false;
    }

    public final int getAttentionCurrentPage() {
        return 0;
    }

    @NotNull
    public final Bundle getJumpParams() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public final int getTryMax() {
        return 0;
    }

    public final int getTryStartTime() {
        return 0;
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
    public final boolean isVisibleLocal(@org.jetbrains.annotations.Nullable android.view.View r3) {
        /*
        r2 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.seg.activity.SegDubMainActivity.isVisibleLocal(android.view.View):boolean");
    }

    public long keepScreenOnSpaceTime() {
        return 0;
    }

    public final void loadSegRes() {
    }

    public void onBackPressed() {
    }

    @SensorsDataInstrumented
    public void onClick(@NotNull View view) {
    }

    protected void onCreate(@Nullable Bundle bundle) {
    }

    protected void onDestroy() {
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
        r1 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.seg.activity.SegDubMainActivity.onPause():void");
    }

    protected void onResume() {
    }

    public final void setAttentionCurrentPage(int i) {
    }

    @NotNull
    public String setTag() {
        return null;
    }

    public final void setTryStartTime(int i) {
    }

    public final void showError() {
    }

    public final void showNone() {
    }

    public final void zan(@NotNull String str, @NotNull String str2, @NotNull String str3, int i) {
    }
}