package com.tpln.dub.video.activity;

import android.view.View;
import android.view.View.OnClickListener;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.dub.BaseDubPubActivity;
import com.tpln.dub.databinding.DubActivityVideoRankBinding;
import com.tpln.dub.studycircle.model.SpokenIpeiyinRankModel;
import com.tpln.dub.video.adapter.SpokenAttentionListAdapter;
import com.tpln.dub.video.adapter.SpokenIpeiyinRankAdapter;
import com.tpln.dub.video.model.SpokenIpeiyinRankData;
import com.tpln.dub.video.viewmode.VideoViewMode;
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

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010;\u001a\u00020\u0019H\u0002J$\u0010<\u001a\u00020\u00192\u001a\u0010=\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u0010H\u0002J \u0010>\u001a\u00020\u00192\u0016\u0010=\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010H\u0002J\b\u0010?\u001a\u00020@H\u0016J\b\u0010A\u001a\u00020\u0006H\u0016J\b\u0010B\u001a\u00020\u0019H\u0016J\b\u0010C\u001a\u00020\u0019H\u0016J\b\u0010D\u001a\u00020\u0019H\u0016J\b\u0010E\u001a\u00020\u0019H\u0002J\b\u0010F\u001a\u00020\u0019H\u0016J\u0010\u0010G\u001a\u00020\f2\b\u0010H\u001a\u0004\u0018\u00010IJ\b\u0010J\u001a\u00020\u0019H\u0002J\b\u0010K\u001a\u00020\u0019H\u0016J\u0010\u0010L\u001a\u00020\u00192\u0006\u0010M\u001a\u00020IH\u0016J\b\u0010N\u001a\u00020\u0019H\u0014J\b\u0010O\u001a\u00020\u0019H\u0014J\b\u0010P\u001a\u00020\u0019H\u0014J\b\u0010Q\u001a\u00020\u0019H\u0002J\u0010\u0010R\u001a\u00020\u00192\u0006\u0010S\u001a\u00020\fH\u0002J\u0006\u0010T\u001a\u00020\u0019J\u0006\u0010U\u001a\u00020\u0019J\u0018\u0010V\u001a\u00020\u00192\u0006\u0010S\u001a\u00020\f2\u0006\u0010W\u001a\u00020\fH\u0002J\u0010\u0010X\u001a\u00020\u00192\u0006\u0010S\u001a\u00020\fH\u0002J&\u0010Y\u001a\u00020\u00192\u0006\u0010Z\u001a\u00020\u00122\u0006\u0010[\u001a\u00020\u00122\u0006\u0010\\\u001a\u00020\u00122\u0006\u0010]\u001a\u00020\u0006R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\"\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u00020\u00198BX\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010%\u001a\u00020&8BX\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b'\u0010(R\u0010\u0010+\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\u00020\u00198BX\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u001bR\u000e\u0010/\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u000e¢\u0006\u0002\n\u0000R\u0016\u00103\u001a\n\u0012\u0004\u0012\u000205\u0018\u000104X\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000107X\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000¨\u0006^"}, d2 = {"Lcom/tpln/dub/video/activity/VideoRankActivity;", "Lcom/tpln/dub/BaseDubPubActivity;", "Lcom/tpln/dub/databinding/DubActivityVideoRankBinding;", "Landroid/view/View$OnClickListener;", "()V", "attentionCurrentPage", "", "getAttentionCurrentPage", "()I", "setAttentionCurrentPage", "(I)V", "attentionHaveData", "", "attentionListData", "Ljava/util/ArrayList;", "Lcom/tpln/dub/studycircle/model/SpokenIpeiyinRankModel;", "Lkotlin/collections/ArrayList;", "bookID", "", "bookName", "bookPath", "bookVersion", "coverUrl", "downloadPath", "guanzhu", "", "getGuanzhu", "()Lkotlin/Unit;", "initTime", "", "isFirst", "isSlidingToLeft", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "listZanIndex", "mOnScrollListener", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "mViewModel", "Lcom/tpln/dub/video/viewmode/VideoViewMode;", "getMViewModel", "()Lcom/tpln/dub/video/viewmode/VideoViewMode;", "mViewModel$delegate", "Lkotlin/Lazy;", "oralName", "pwd", "rank", "getRank", "rankTotalNum", "score", "spokenAttentionListAdapter", "Lcom/tpln/dub/video/adapter/SpokenAttentionListAdapter;", "spokenIpeiyinActivity", "Ljava/lang/ref/WeakReference;", "Landroidx/fragment/app/FragmentActivity;", "spokenIpeiyinRankAdapter", "Lcom/tpln/dub/video/adapter/SpokenIpeiyinRankAdapter;", "spokenIpeiyinRankResponseData", "Lcom/tpln/dub/video/model/SpokenIpeiyinRankData;", "wordNum", "assignViews", "bindAttention", "data", "bindRankAdapter", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initArgus", "initData", "initObserve", "initVideo", "initView", "isVisibleLocal", "target", "Landroid/view/View;", "loadData", "onBackPressed", "onClick", "v", "onDestroy", "onPause", "onResume", "preData", "showAttention", "isShow", "showError", "showNone", "showRank", "isSuccess", "showVideo", "zan", "studentEbookID", "isThumbUp", "studentID", "itemIndex", "dub_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "i配音视频配音主页", path = "/dub/video/rank")
/* compiled from: VideoRankActivity.kt */
public final class VideoRankActivity extends BaseDubPubActivity<DubActivityVideoRankBinding> implements OnClickListener {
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
    private String bookVersion;
    @Nullable
    private String coverUrl;
    @Nullable
    private String downloadPath;
    private long initTime;
    private boolean isFirst;
    private boolean isSlidingToLeft;
    @Nullable
    private LinearLayoutManager layoutManager;
    private int listZanIndex;
    @NotNull
    private final OnScrollListener mOnScrollListener;
    @NotNull
    private final Lazy mViewModel$delegate;
    @Nullable
    private String oralName;
    @Nullable
    private String pwd;
    private int rankTotalNum;
    private int score;
    @Nullable
    private SpokenAttentionListAdapter spokenAttentionListAdapter;
    @Nullable
    private WeakReference<FragmentActivity> spokenIpeiyinActivity;
    @Nullable
    private SpokenIpeiyinRankAdapter spokenIpeiyinRankAdapter;
    @Nullable
    private SpokenIpeiyinRankData spokenIpeiyinRankResponseData;
    @Nullable
    private String wordNum;

    public static /* synthetic */ void a(VideoRankActivity videoRankActivity, Result result) {
    }

    public static final /* synthetic */ void access$dismissPubLoading(VideoRankActivity videoRankActivity) {
    }

    public static final /* synthetic */ void access$getGuanzhu(VideoRankActivity videoRankActivity) {
    }

    public static final /* synthetic */ void access$loadData(VideoRankActivity videoRankActivity) {
    }

    public static final /* synthetic */ void access$setBookPath$p(VideoRankActivity videoRankActivity, String str) {
    }

    public static final /* synthetic */ void access$setSlidingToLeft$p(VideoRankActivity videoRankActivity, boolean z) {
    }

    private final void assignViews() {
    }

    public static /* synthetic */ void b(VideoRankActivity videoRankActivity, Result result) {
    }

    private final void bindAttention(ArrayList<SpokenIpeiyinRankModel> arrayList) {
    }

    private final void bindRankAdapter(ArrayList<SpokenIpeiyinRankModel> arrayList) {
    }

    public static /* synthetic */ void c(VideoRankActivity videoRankActivity, Result result) {
    }

    private final Unit getGuanzhu() {
        return null;
    }

    private final VideoViewMode getMViewModel() {
        return null;
    }

    private final Unit getRank() {
        return null;
    }

    /* renamed from: initObserve$lambda-12 */
    private static final void m205initObserve$lambda-12(VideoRankActivity videoRankActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-14 */
    private static final void m206initObserve$lambda-14(VideoRankActivity videoRankActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-15 */
    private static final void m207initObserve$lambda-15(VideoRankActivity videoRankActivity, Result result) {
    }

    private final void initVideo() {
    }

    private final void loadData() {
    }

    private final void preData() {
    }

    private final void showAttention(boolean z) {
    }

    private final void showRank(boolean z, boolean z2) {
    }

    private final void showVideo(boolean z) {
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

    public final int getAttentionCurrentPage() {
        return 0;
    }

    public int getLayoutId() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.video.activity.VideoRankActivity.isVisibleLocal(android.view.View):boolean");
    }

    public void onBackPressed() {
    }

    @SensorsDataInstrumented
    public void onClick(@NotNull View view) {
    }

    protected void onDestroy() {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    public final void setAttentionCurrentPage(int i) {
    }

    public final void showError() {
    }

    public final void showNone() {
    }

    public final void zan(@NotNull String str, @NotNull String str2, @NotNull String str3, int i) {
    }
}