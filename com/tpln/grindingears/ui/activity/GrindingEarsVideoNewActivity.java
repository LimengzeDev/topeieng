package com.tpln.grindingears.ui.activity;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.grindingears.bean.GEStudentConfigModel;
import com.tpln.grindingears.bean.GEVideoInfo;
import com.tpln.grindingears.bean.VideoSelectLevelModel;
import com.tpln.grindingears.databinding.ActivityGrindingEarsVideoClassBinding;
import com.tpln.grindingears.databinding.ItemGrindingEarsVideoCategoryBinding;
import com.tpln.grindingears.ui.fragment.FilmLabelManagerNewFragment;
import com.tpln.grindingears.viewmodel.GEVideoClassViewNewModel;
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

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010 \u001a\u00020\u001cH\u0016J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\u0011H\u0016J\b\u0010$\u001a\u00020\u0011H\u0016J\b\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020&H\u0016J\b\u0010(\u001a\u00020&H\u0002J\b\u0010)\u001a\u00020&H\u0002J\b\u0010*\u001a\u00020&H\u0016J\b\u0010+\u001a\u00020\bH\u0016J\b\u0010,\u001a\u00020\bH\u0016J\b\u0010-\u001a\u00020&H\u0016J\b\u0010.\u001a\u00020&H\u0014J\b\u0010/\u001a\u00020&H\u0014J\b\u00100\u001a\u00020&H\u0016J\b\u00101\u001a\u00020&H\u0002J\u0010\u00102\u001a\u00020&2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R'\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n8FX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0016j\b\u0012\u0004\u0012\u00020\u0003`\u0017X.¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u000f\u001a\u0004\b\u001d\u0010\u001e¨\u00063"}, d2 = {"Lcom/tpln/grindingears/ui/activity/GrindingEarsVideoNewActivity;", "Lcom/tpln/mvvm/activity/PageSourceActivity;", "Lcom/tpln/grindingears/databinding/ActivityGrindingEarsVideoClassBinding;", "Lcom/tpln/grindingears/bean/GEVideoInfo;", "()V", "filmLabelManagerFragment", "Lcom/tpln/grindingears/ui/fragment/FilmLabelManagerNewFragment;", "isInit", "", "madapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/grindingears/databinding/ItemGrindingEarsVideoCategoryBinding;", "getMadapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "madapter$delegate", "Lkotlin/Lazy;", "pageType", "", "videoCategoryId", "videoCategoryName", "", "videoList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "videoSelectKindDateModels", "", "Lcom/tpln/grindingears/bean/VideoSelectLevelModel;", "viewModel", "Lcom/tpln/grindingears/viewmodel/GEVideoClassViewNewModel;", "getViewModel", "()Lcom/tpln/grindingears/viewmodel/GEVideoClassViewNewModel;", "viewModel$delegate", "bindVm", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "getDialogLoadingIcon", "getLayoutId", "initData", "", "initObserve", "initTab", "initVideoList", "initView", "isShowEmptyWithNoData", "isShowProtection", "onBackPressed", "onDestroy", "onResume", "resumeRemoteData", "showLabel", "showVideoClassLogo", "grindingears_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "视频分类列表", path = "/GrindingEars/sort_list")
/* compiled from: GrindingEarsVideoNewActivity.kt */
public final class GrindingEarsVideoNewActivity extends PageSourceActivity<ActivityGrindingEarsVideoClassBinding, GEVideoInfo> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private FilmLabelManagerNewFragment filmLabelManagerFragment;
    private boolean isInit;
    @NotNull
    private final Lazy madapter$delegate;
    private int pageType;
    private int videoCategoryId;
    @NotNull
    private String videoCategoryName;
    private ArrayList<GEVideoInfo> videoList;
    @NotNull
    private List<VideoSelectLevelModel> videoSelectKindDateModels;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(GrindingEarsVideoNewActivity grindingEarsVideoNewActivity, List list) {
    }

    public static final /* synthetic */ void access$initTab(GrindingEarsVideoNewActivity grindingEarsVideoNewActivity) {
    }

    public static final /* synthetic */ void access$showLabel(GrindingEarsVideoNewActivity grindingEarsVideoNewActivity) {
    }

    public static /* synthetic */ void b(GrindingEarsVideoNewActivity grindingEarsVideoNewActivity, GEStudentConfigModel gEStudentConfigModel) {
    }

    private final GEVideoClassViewNewModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-0 */
    private static final void m331initObserve$lambda-0(GrindingEarsVideoNewActivity grindingEarsVideoNewActivity, List list) {
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m332initObserve$lambda-1(GrindingEarsVideoNewActivity grindingEarsVideoNewActivity, GEStudentConfigModel gEStudentConfigModel) {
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
    private final void initTab() {
        /*
        r11 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.grindingears.ui.activity.GrindingEarsVideoNewActivity.initTab():void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.grindingears.ui.activity.GrindingEarsVideoNewActivity.showLabel():void");
    }

    private final void showVideoClassLogo(int i) {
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

    protected void onDestroy() {
    }

    protected void onResume() {
    }

    public void resumeRemoteData() {
    }
}