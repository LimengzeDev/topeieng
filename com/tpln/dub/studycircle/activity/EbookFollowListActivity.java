package com.tpln.dub.studycircle.activity;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.dub.BaseDubActivity;
import com.tpln.dub.databinding.DubActivityEbookFollowListBinding;
import com.tpln.dub.studycircle.adapter.FollowListAdapter;
import com.tpln.dub.studycircle.model.EbookGuanzhuModel;
import com.tpln.dub.studycircle.viewmode.StudyCircleViewMode;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u001c\u001a\u00020\u000eH\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0006H\u0016J \u0010 \u001a\u00020\u000e2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00180!j\b\u0012\u0004\u0012\u00020\u0018`\"H\u0002J\b\u0010#\u001a\u00020\u000eH\u0016J\b\u0010$\u001a\u00020\u000eH\u0016J\b\u0010%\u001a\u00020\u000eH\u0002J\b\u0010&\u001a\u00020\u000eH\u0016J\b\u0010'\u001a\u00020\u000eH\u0016J\b\u0010(\u001a\u00020\u000eH\u0002J\u0010\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\u001bH\u0016J\b\u0010-\u001a\u00020\u000eH\u0002J\b\u0010.\u001a\u00020\u000eH\u0002J\b\u0010/\u001a\u00020\u000eH\u0002J\u0010\u00100\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u0006H\u0002J\u0010\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u0018H\u0002J\u0012\u00104\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000e8BX\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0006XD¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/tpln/dub/studycircle/activity/EbookFollowListActivity;", "Lcom/tpln/dub/BaseDubActivity;", "Lcom/tpln/dub/databinding/DubActivityEbookFollowListBinding;", "Landroid/view/View$OnClickListener;", "()V", "currentPageNum", "", "currentTotal", "Ljava/lang/Integer;", "currentTv", "Landroid/widget/TextView;", "followListAdapter", "Lcom/tpln/dub/studycircle/adapter/FollowListAdapter;", "list", "", "getList", "()Lkotlin/Unit;", "mViewModel", "Lcom/tpln/dub/studycircle/viewmode/StudyCircleViewMode;", "getMViewModel", "()Lcom/tpln/dub/studycircle/viewmode/StudyCircleViewMode;", "mViewModel$delegate", "Lkotlin/Lazy;", "model", "Lcom/tpln/dub/studycircle/model/EbookGuanzhuModel;", "pageSize", "strAttentionId", "", "assignViews", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initAdapter", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "initArgus", "initData", "initListData", "initObserve", "initView", "loadMore", "onClick", "v", "Landroid/view/View;", "setTag", "showData", "showEmpty", "showError", "showTotalNum", "total", "toDetail", "item", "toGuanzhu", "dub_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "EBook关注列表", path = "/dub/circle/ebookfollowlist")
/* compiled from: EbookFollowListActivity.kt */
public final class EbookFollowListActivity extends BaseDubActivity<DubActivityEbookFollowListBinding> implements OnClickListener {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private int currentPageNum;
    @Nullable
    private Integer currentTotal;
    @Nullable
    private TextView currentTv;
    @Nullable
    private FollowListAdapter followListAdapter;
    @NotNull
    private final Lazy mViewModel$delegate;
    @Nullable
    private EbookGuanzhuModel model;
    private final int pageSize;
    @Nullable
    private String strAttentionId;

    public static /* synthetic */ void a(EbookFollowListActivity ebookFollowListActivity, Result result) {
    }

    public static final /* synthetic */ void access$loadMore(EbookFollowListActivity ebookFollowListActivity) {
    }

    public static final /* synthetic */ void access$setCurrentTv$p(EbookFollowListActivity ebookFollowListActivity, TextView textView) {
    }

    public static final /* synthetic */ void access$toGuanzhu(EbookFollowListActivity ebookFollowListActivity, EbookGuanzhuModel ebookGuanzhuModel) {
    }

    private final void assignViews() {
    }

    @SensorsDataInstrumented
    /* renamed from: assignViews$lambda-2$lambda-1 */
    private static final void m168assignViews$lambda-2$lambda-1(EbookFollowListActivity ebookFollowListActivity, AdapterView adapterView, View view, int i, long j) {
    }

    public static /* synthetic */ void b(EbookFollowListActivity ebookFollowListActivity, AdapterView adapterView, View view, int i, long j) {
    }

    public static /* synthetic */ void c(EbookFollowListActivity ebookFollowListActivity, Result result) {
    }

    private final Unit getList() {
        return null;
    }

    private final StudyCircleViewMode getMViewModel() {
        return null;
    }

    private final void initAdapter(ArrayList<EbookGuanzhuModel> arrayList) {
    }

    private final void initListData() {
    }

    /* renamed from: initObserve$lambda-7 */
    private static final void m169initObserve$lambda-7(EbookFollowListActivity ebookFollowListActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-8 */
    private static final void m170initObserve$lambda-8(EbookFollowListActivity ebookFollowListActivity, Result result) {
    }

    private final void loadMore() {
    }

    private final void showData() {
    }

    private final void showEmpty() {
    }

    private final void showError() {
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
    private final void showTotalNum(int r14) {
        /*
        r13 = this;
        return;	 Catch:{ Exception -> 0x00c7 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.studycircle.activity.EbookFollowListActivity.showTotalNum(int):void");
    }

    private final void toDetail(EbookGuanzhuModel ebookGuanzhuModel) {
    }

    private final void toGuanzhu(EbookGuanzhuModel ebookGuanzhuModel) {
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

    @SensorsDataInstrumented
    public void onClick(@NotNull View view) {
    }

    @NotNull
    public String setTag() {
        return null;
    }
}