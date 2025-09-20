package com.tpln.dub.studycircle.activity;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.dub.BaseDubActivity;
import com.tpln.dub.databinding.DubActivityEbookMainBinding;
import com.tpln.dub.match.bean.DubAchievementInfo;
import com.tpln.dub.studycircle.adapter.MainFragmentAdapter;
import com.tpln.dub.studycircle.model.EbookListCountModel;
import com.tpln.dub.studycircle.viewmode.StudyCircleViewMode;
import com.tpln.dub.widget.DeleteOrPublishDialog;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\"\u001a\u00020#H\u0002J\u0012\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010&H\u0002J\u0012\u0010'\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010(H\u0002J\b\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020#H\u0002J\u0010\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0-H\u0002J\b\u0010/\u001a\u00020\u0006H\u0016J\b\u00100\u001a\u00020#H\u0016J\b\u00101\u001a\u00020#H\u0016J\b\u00102\u001a\u00020#H\u0016J\b\u00103\u001a\u00020\u0010H\u0016J\b\u00104\u001a\u00020#H\u0016J\u0010\u00105\u001a\u00020#2\u0006\u00106\u001a\u000207H\u0016J\b\u00108\u001a\u00020#H\u0014J\b\u00109\u001a\u00020#H\u0014J\b\u0010:\u001a\u00020.H\u0016J\b\u0010;\u001a\u00020#H\u0002J\b\u0010<\u001a\u00020#H\u0002J\b\u0010=\u001a\u00020#H\u0002J\u0006\u0010>\u001a\u00020#J\u0010\u0010?\u001a\u00020#2\u0006\u0010@\u001a\u00020\u0006H\u0003R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u000e¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/tpln/dub/studycircle/activity/EbookMainActivity;", "Lcom/tpln/dub/BaseDubActivity;", "Lcom/tpln/dub/databinding/DubActivityEbookMainBinding;", "Landroid/view/View$OnClickListener;", "()V", "currentPosition", "", "dialog", "Lcom/tpln/dub/widget/DeleteOrPublishDialog;", "getDialog", "()Lcom/tpln/dub/widget/DeleteOrPublishDialog;", "fragments", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "Lkotlin/collections/ArrayList;", "isFirst", "", "mContainer", "Landroid/widget/LinearLayout;", "mDialog", "mEbookListCountModel", "Lcom/tpln/dub/studycircle/model/EbookListCountModel;", "getMEbookListCountModel", "()Lcom/tpln/dub/studycircle/model/EbookListCountModel;", "setMEbookListCountModel", "(Lcom/tpln/dub/studycircle/model/EbookListCountModel;)V", "mViewModel", "Lcom/tpln/dub/studycircle/viewmode/StudyCircleViewMode;", "getMViewModel", "()Lcom/tpln/dub/studycircle/viewmode/StudyCircleViewMode;", "mViewModel$delegate", "Lkotlin/Lazy;", "mainFragmentAdapter", "Lcom/tpln/dub/studycircle/adapter/MainFragmentAdapter;", "assignViews", "", "bindAchiInfo", "data", "Lcom/tpln/dub/match/bean/DubAchievementInfo;", "bindData", "Lcom/tpln/dub/studycircle/model/EbookTitleModel;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindWorkCount", "getFragmentTitles", "", "", "getLayoutId", "initData", "initObserve", "initView", "isShowProtection", "onBackPressed", "onClick", "v", "Landroid/view/View;", "onDestroy", "onResume", "setTag", "showData", "showError", "showNone", "updateAllCount", "updateTabStyle", "selected", "dub_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "i配音个人配音主页", path = "/dub/circle/ebookmain")
/* compiled from: EbookMainActivity.kt */
public final class EbookMainActivity extends BaseDubActivity<DubActivityEbookMainBinding> implements OnClickListener {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private int currentPosition;
    @NotNull
    private final ArrayList<Fragment> fragments;
    private boolean isFirst;
    @Nullable
    private LinearLayout mContainer;
    @Nullable
    private DeleteOrPublishDialog mDialog;
    @Nullable
    private EbookListCountModel mEbookListCountModel;
    @NotNull
    private final Lazy mViewModel$delegate;
    @Nullable
    private MainFragmentAdapter mainFragmentAdapter;

    public static /* synthetic */ void a(EbookMainActivity ebookMainActivity, Result result) {
    }

    public static final /* synthetic */ void access$bindWorkCount(EbookMainActivity ebookMainActivity) {
    }

    public static final /* synthetic */ void access$setCurrentPosition$p(EbookMainActivity ebookMainActivity, int i) {
    }

    public static final /* synthetic */ void access$updateTabStyle(EbookMainActivity ebookMainActivity, int i) {
    }

    private final void assignViews() {
    }

    public static /* synthetic */ void b(EbookMainActivity ebookMainActivity, Result result) {
    }

    private final void bindAchiInfo(DubAchievementInfo dubAchievementInfo) {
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
    private final void bindData(com.tpln.dub.studycircle.model.EbookTitleModel r18) {
        /*
        r17 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.studycircle.activity.EbookMainActivity.bindData(com.tpln.dub.studycircle.model.EbookTitleModel):void");
    }

    private final void bindWorkCount() {
    }

    public static /* synthetic */ void c(EbookMainActivity ebookMainActivity, Result result) {
    }

    private final List<String> getFragmentTitles() {
        return null;
    }

    private final StudyCircleViewMode getMViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-17 */
    private static final void m172initObserve$lambda-17(EbookMainActivity ebookMainActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-18 */
    private static final void m173initObserve$lambda-18(EbookMainActivity ebookMainActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-19 */
    private static final void m174initObserve$lambda-19(EbookMainActivity ebookMainActivity, Result result) {
    }

    private final void showData() {
    }

    private final void showError() {
    }

    private final void showNone() {
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    private final void updateTabStyle(int i) {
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

    @Nullable
    public final DeleteOrPublishDialog getDialog() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @Nullable
    public final EbookListCountModel getMEbookListCountModel() {
        return null;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public boolean isShowProtection() {
        return true;
    }

    public void onBackPressed() {
    }

    @SensorsDataInstrumented
    public void onClick(@NotNull View view) {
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
    protected void onResume() {
        /*
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.studycircle.activity.EbookMainActivity.onResume():void");
    }

    public final void setMEbookListCountModel(@Nullable EbookListCountModel ebookListCountModel) {
    }

    @NotNull
    public String setTag() {
        return null;
    }

    public final void updateAllCount() {
    }
}