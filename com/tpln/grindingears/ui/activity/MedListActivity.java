package com.tpln.grindingears.ui.activity;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.grindingears.bean.GEHotTypeItem;
import com.tpln.grindingears.bean.GEVideoInfo;
import com.tpln.grindingears.bean.GeBaseListDataModel;
import com.tpln.grindingears.databinding.ActivityMedListBinding;
import com.tpln.grindingears.viewmodel.GEMainViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0016\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\u0016\u0010\u0017\u001a\u00020\u00112\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0014H\u0002J\b\u0010\u001a\u001a\u00020\u0011H\u0016J\b\u0010\u001b\u001a\u00020\u0011H\u0014J\b\u0010\u001c\u001a\u00020\u0011H\u0014J\b\u0010\u001d\u001a\u00020\u0011H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u001e"}, d2 = {"Lcom/tpln/grindingears/ui/activity/MedListActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/grindingears/databinding/ActivityMedListBinding;", "()V", "mLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "viewModel", "Lcom/tpln/grindingears/viewmodel/GEMainViewModel;", "getViewModel", "()Lcom/tpln/grindingears/viewmodel/GEMainViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "getDialogLoadingIcon", "", "getLayoutId", "initData", "", "initHotVideoClass", "hotVideoList", "", "Lcom/tpln/grindingears/bean/GEHotTypeItem;", "initObserve", "initVideoHistory", "videoList", "Lcom/tpln/grindingears/bean/GEVideoInfo;", "initView", "onDestroy", "onResume", "resumeRemoteData", "grindingears_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "视频列表", path = "/GrindingEars/list")
/* compiled from: MedListActivity.kt */
public final class MedListActivity extends UiStateActivity<ActivityMedListBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private LinearLayoutManager mLayoutManager;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(MedListActivity medListActivity, List list) {
    }

    public static /* synthetic */ void b(MedListActivity medListActivity, GeBaseListDataModel geBaseListDataModel) {
    }

    private final GEMainViewModel getViewModel() {
        return null;
    }

    private final void initHotVideoClass(List<GEHotTypeItem> list) {
    }

    /* renamed from: initObserve$lambda-0 */
    private static final void m344initObserve$lambda-0(MedListActivity medListActivity, GeBaseListDataModel geBaseListDataModel) {
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m345initObserve$lambda-1(MedListActivity medListActivity, List list) {
    }

    private final void initVideoHistory(List<GEVideoInfo> list) {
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

    public int getDialogLoadingIcon() {
        return 0;
    }

    public int getLayoutId() {
        return 0;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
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
    protected void onDestroy() {
        /*
        r1 = this;
        return;	 Catch:{ Exception -> 0x001e }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.grindingears.ui.activity.MedListActivity.onDestroy():void");
    }

    protected void onResume() {
    }

    public void resumeRemoteData() {
    }
}