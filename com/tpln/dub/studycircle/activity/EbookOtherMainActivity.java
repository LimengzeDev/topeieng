package com.tpln.dub.studycircle.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.dub.BaseDubActivity;
import com.tpln.dub.databinding.DubActivityEbookOtherMainBinding;
import com.tpln.dub.match.bean.DubAchievementInfo;
import com.tpln.dub.studycircle.adapter.OtherMainFragmentAdapter;
import com.tpln.dub.studycircle.model.EbookListCountModel;
import com.tpln.dub.studycircle.viewmode.StudyCircleViewMode;
import com.tpln.dub.widget.DeleteOrPublishDialog;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010'\u001a\u00020\fH\u0002J\u0012\u0010(\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010)H\u0002J\u0012\u0010*\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010+H\u0002J\b\u0010,\u001a\u00020-H\u0016J\u0012\u0010.\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u000100H\u0002J\b\u00101\u001a\u00020\fH\u0002J\b\u00102\u001a\u00020\u0006H\u0016J\b\u00103\u001a\u00020\fH\u0016J\b\u00104\u001a\u00020\fH\u0016J\b\u00105\u001a\u00020\fH\u0016J\b\u00106\u001a\u00020\fH\u0016J\b\u00107\u001a\u00020\fH\u0016J\u0010\u00108\u001a\u00020\f2\u0006\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u00020\fH\u0014J\u0012\u0010<\u001a\u00020\f2\b\u0010=\u001a\u0004\u0018\u00010>H\u0014J\b\u0010?\u001a\u00020\fH\u0014J\b\u0010@\u001a\u00020\u0018H\u0016J\b\u0010A\u001a\u00020\fH\u0002J\b\u0010B\u001a\u00020\fH\u0002J\b\u0010C\u001a\u00020\fH\u0002J\b\u0010D\u001a\u00020\fH\u0002J\u0010\u0010E\u001a\u00020\f2\u0006\u0010F\u001a\u00020\u0006H\u0003R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8BX\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u0016X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0018X\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/tpln/dub/studycircle/activity/EbookOtherMainActivity;", "Lcom/tpln/dub/BaseDubActivity;", "Lcom/tpln/dub/databinding/DubActivityEbookOtherMainBinding;", "Landroid/view/View$OnClickListener;", "()V", "currentPosition", "", "getCurrentPosition", "()I", "setCurrentPosition", "(I)V", "data", "", "getData", "()Lkotlin/Unit;", "dialog", "Lcom/tpln/dub/widget/DeleteOrPublishDialog;", "getDialog", "()Lcom/tpln/dub/widget/DeleteOrPublishDialog;", "fragments", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "Lkotlin/collections/ArrayList;", "isAttention", "", "isFirst", "", "mContainer", "Landroid/widget/LinearLayout;", "mDialog", "mViewModel", "Lcom/tpln/dub/studycircle/viewmode/StudyCircleViewMode;", "getMViewModel", "()Lcom/tpln/dub/studycircle/viewmode/StudyCircleViewMode;", "mViewModel$delegate", "Lkotlin/Lazy;", "otherMainFragmentAdapter", "Lcom/tpln/dub/studycircle/adapter/OtherMainFragmentAdapter;", "strAttentionId", "assignViews", "bindAchiInfo", "Lcom/tpln/dub/match/bean/DubAchievementInfo;", "bindData", "Lcom/tpln/dub/studycircle/model/EbookTitleModel;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindWorkCount", "model", "Lcom/tpln/dub/studycircle/model/EbookListCountModel;", "getGuanzhu", "getLayoutId", "initArgus", "initData", "initObserve", "initView", "onBackPressed", "onClick", "v", "Landroid/view/View;", "onDestroy", "onNewIntent", "intent", "Landroid/content/Intent;", "onResume", "setTag", "showData", "showError", "showNone", "updateAllCount", "updateTabStyle", "selected", "dub_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "i配音他人配音主页", path = "/dub/circle/ebookothermain")
/* compiled from: EbookOtherMainActivity.kt */
public final class EbookOtherMainActivity extends BaseDubActivity<DubActivityEbookOtherMainBinding> implements OnClickListener {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private int currentPosition;
    @NotNull
    private final ArrayList<Fragment> fragments;
    @Nullable
    private String isAttention;
    private boolean isFirst;
    @Nullable
    private LinearLayout mContainer;
    @Nullable
    private DeleteOrPublishDialog mDialog;
    @NotNull
    private final Lazy mViewModel$delegate;
    @Nullable
    private OtherMainFragmentAdapter otherMainFragmentAdapter;
    @NotNull
    private String strAttentionId;

    public static /* synthetic */ void a(EbookOtherMainActivity ebookOtherMainActivity, Result result) {
    }

    public static final /* synthetic */ void access$updateTabStyle(EbookOtherMainActivity ebookOtherMainActivity, int i) {
    }

    private final void assignViews() {
    }

    public static /* synthetic */ void b(EbookOtherMainActivity ebookOtherMainActivity, Result result) {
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
    private final void bindData(com.tpln.dub.studycircle.model.EbookTitleModel r17) {
        /*
        r16 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.studycircle.activity.EbookOtherMainActivity.bindData(com.tpln.dub.studycircle.model.EbookTitleModel):void");
    }

    private final void bindWorkCount(EbookListCountModel ebookListCountModel) {
    }

    public static /* synthetic */ void c(EbookOtherMainActivity ebookOtherMainActivity, Result result) {
    }

    public static /* synthetic */ void d(EbookOtherMainActivity ebookOtherMainActivity, Result result) {
    }

    public static /* synthetic */ void e(EbookOtherMainActivity ebookOtherMainActivity, Result result) {
    }

    private final Unit getData() {
        return null;
    }

    private final void getGuanzhu() {
    }

    private final StudyCircleViewMode getMViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-15 */
    private static final void m175initObserve$lambda-15(EbookOtherMainActivity ebookOtherMainActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-16 */
    private static final void m176initObserve$lambda-16(EbookOtherMainActivity ebookOtherMainActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-17 */
    private static final void m177initObserve$lambda-17(EbookOtherMainActivity ebookOtherMainActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-18 */
    private static final void m178initObserve$lambda-18(EbookOtherMainActivity ebookOtherMainActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-19 */
    private static final void m179initObserve$lambda-19(EbookOtherMainActivity ebookOtherMainActivity, Result result) {
    }

    private final void showData() {
    }

    private final void showError() {
    }

    private final void showNone() {
    }

    private final void updateAllCount() {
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

    public final int getCurrentPosition() {
        return 0;
    }

    @Nullable
    public final DeleteOrPublishDialog getDialog() {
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

    public void onBackPressed() {
    }

    @SensorsDataInstrumented
    public void onClick(@NotNull View view) {
    }

    protected void onDestroy() {
    }

    protected void onNewIntent(@Nullable Intent intent) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.studycircle.activity.EbookOtherMainActivity.onResume():void");
    }

    public final void setCurrentPosition(int i) {
    }

    @NotNull
    public String setTag() {
        return null;
    }
}