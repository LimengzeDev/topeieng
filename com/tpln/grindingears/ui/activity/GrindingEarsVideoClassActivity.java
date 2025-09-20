package com.tpln.grindingears.ui.activity;

import android.view.View;
import com.tpln.grindingears.bean.GEStudentConfigModel;
import com.tpln.grindingears.bean.GEVideoInfo;
import com.tpln.grindingears.bean.VideoSelectKindDateModel;
import com.tpln.grindingears.databinding.ActivityGrindingEarsVideoClassBinding;
import com.tpln.grindingears.databinding.ItemGrindingEarsVideoCategoryBinding;
import com.tpln.grindingears.ui.fragment.FilmLabelManagerFragment;
import com.tpln.grindingears.viewmodel.GEVideoClassViewModel;
import com.tpln.mvvm.activity.PageSourceActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*  JADX ERROR: IndexOutOfBoundsException in pass: ClassModifier
    java.lang.IndexOutOfBoundsException: Index: 0
    	at java.util.Collections$EmptyList.get(Collections.java:4511)
    	at jadx.core.dex.nodes.InsnNode.getArg(Unknown Source:2)
    	at jadx.core.dex.visitors.ClassModifier.removeBridgeMethod(Unknown Source:30)
    	at jadx.core.dex.visitors.ClassModifier.removeSyntheticMethods(Unknown Source:18)
    	at jadx.core.dex.visitors.ClassModifier.visit(Unknown Source:88)
    	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:0)
    	at jadx.core.ProcessClass.process(Unknown Source:54)
    	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
    	at jadx.core.ProcessClass.process(Unknown Source:68)
    	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
    	at jadx.api.JavaClass.decompile(Unknown Source:19)
    */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010!\u001a\u00020\u001dH\u0016J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\nH\u0016J\b\u0010%\u001a\u00020\nH\u0016J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020'H\u0016J\b\u0010)\u001a\u00020'H\u0002J\b\u0010*\u001a\u00020'H\u0002J\b\u0010+\u001a\u00020'H\u0016J\b\u0010,\u001a\u00020\bH\u0016J\b\u0010-\u001a\u00020\bH\u0016J\b\u0010.\u001a\u00020'H\u0016J\b\u0010/\u001a\u00020'H\u0014J\b\u00100\u001a\u00020'H\u0016J\b\u00101\u001a\u00020'H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R'\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f8FX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0012\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018X.¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b \u0010\u0011\u001a\u0004\b\u001e\u0010\u001f¨\u00062"}, d2 = {"Lcom/tpln/grindingears/ui/activity/GrindingEarsVideoClassActivity;", "Lcom/tpln/mvvm/activity/PageSourceActivity;", "Lcom/tpln/grindingears/databinding/ActivityGrindingEarsVideoClassBinding;", "Lcom/tpln/grindingears/bean/GEVideoInfo;", "()V", "filmLabelManagerFragment", "Lcom/tpln/grindingears/ui/fragment/FilmLabelManagerFragment;", "isInit", "", "mCurrentPage", "", "madapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/grindingears/databinding/ItemGrindingEarsVideoCategoryBinding;", "getMadapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "madapter$delegate", "Lkotlin/Lazy;", "pageType", "videoCategoryId", "", "videoCategoryName", "", "videoList", "Ljava/util/ArrayList;", "videoSelectKindDateModels", "", "Lcom/tpln/grindingears/bean/VideoSelectKindDateModel;", "viewModel", "Lcom/tpln/grindingears/viewmodel/GEVideoClassViewModel;", "getViewModel", "()Lcom/tpln/grindingears/viewmodel/GEVideoClassViewModel;", "viewModel$delegate", "bindVm", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "getDialogLoadingIcon", "getLayoutId", "initData", "", "initObserve", "initTab", "initVideoList", "initView", "isShowEmptyWithNoData", "isShowProtection", "onBackPressed", "onResume", "resumeRemoteData", "showLabel", "grindingears_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: GrindingEarsVideoClassActivity.kt */
public final class GrindingEarsVideoClassActivity extends PageSourceActivity<ActivityGrindingEarsVideoClassBinding, GEVideoInfo> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private FilmLabelManagerFragment filmLabelManagerFragment;
    private boolean isInit;
    private int mCurrentPage;
    @NotNull
    private final Lazy madapter$delegate;
    private int pageType;
    private long videoCategoryId;
    @NotNull
    private String videoCategoryName;
    private ArrayList<GEVideoInfo> videoList;
    @NotNull
    private List<VideoSelectKindDateModel> videoSelectKindDateModels;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(GrindingEarsVideoClassActivity grindingEarsVideoClassActivity, List list) {
    }

    public static final /* synthetic */ void access$initTab(GrindingEarsVideoClassActivity grindingEarsVideoClassActivity) {
    }

    public static final /* synthetic */ void access$showLabel(GrindingEarsVideoClassActivity grindingEarsVideoClassActivity) {
    }

    public static /* synthetic */ String b(String str) {
        return;
    }

    public static /* synthetic */ void c(GrindingEarsVideoClassActivity grindingEarsVideoClassActivity, GEStudentConfigModel gEStudentConfigModel) {
    }

    public static /* synthetic */ void d(GrindingEarsVideoClassActivity grindingEarsVideoClassActivity, String str) {
    }

    private final GEVideoClassViewModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-0 */
    private static final void m327initObserve$lambda-0(GrindingEarsVideoClassActivity grindingEarsVideoClassActivity, List list) {
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m328initObserve$lambda-1(GrindingEarsVideoClassActivity grindingEarsVideoClassActivity, String str) {
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m329initObserve$lambda-2(String str) {
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m330initObserve$lambda-3(GrindingEarsVideoClassActivity grindingEarsVideoClassActivity, GEStudentConfigModel gEStudentConfigModel) {
    }

    private final void initTab() {
    }

    private final void initVideoList() {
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
    private final void showLabel() {
        /*
        r6 = this;
        return;	 Catch:{ Exception -> 0x008e }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.grindingears.ui.activity.GrindingEarsVideoClassActivity.showLabel():void");
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    public BaseViewModel bindVm() {
        return null;
    }

    public /* bridge */ /* synthetic */ BaseViewModel bindVm() {
        return null;
    }

    @NotNull
    public XRecyclerView bindXRecyclerView() {
        return null;
    }

    public int getDialogLoadingIcon() {
        return 0;
    }

    public int getLayoutId() {
        return 0;
    }

    @NotNull
    public final BaseRVSimpleAdapter<GEVideoInfo, ItemGrindingEarsVideoCategoryBinding> getMadapter() {
        return null;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public boolean isShowEmptyWithNoData() {
        return false;
    }

    public boolean isShowProtection() {
        return true;
    }

    public void onBackPressed() {
    }

    protected void onResume() {
    }

    public void resumeRemoteData() {
    }
}