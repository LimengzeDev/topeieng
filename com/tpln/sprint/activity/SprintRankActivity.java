package com.tpln.sprint.activity;

import android.app.Dialog;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.sprint.bean.SprintRankBean;
import com.tpln.sprint.bean.StudentRankVo;
import com.tpln.sprint.databinding.SprintItemRankBinding;
import com.tpln.sprint.databinding.SprintLayoutRankBinding;
import com.tpln.sprint.viewmodel.SprintRankViewModel;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\n\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0010H\u0016J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020!H\u0016J\b\u0010#\u001a\u00020!H\u0016J\b\u0010$\u001a\u00020!H\u0016J\u0010\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u0010H\u0002J\"\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010&\u001a\u00020\u0010H\u0002J\u0012\u0010,\u001a\u00020!2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u0018\u0010/\u001a\u00020!2\u0006\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020\u0010H\u0002J\b\u00102\u001a\u00020!H\u0002R'\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX.¢\u0006\u0002\n\u0000R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0015\u0010\u0012R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0017\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001a\u0010\u001b¨\u00063"}, d2 = {"Lcom/tpln/sprint/activity/SprintRankActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/SprintLayoutRankBinding;", "Landroid/view/View$OnClickListener;", "()V", "adapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/sprint/bean/StudentRankVo;", "Lcom/tpln/sprint/databinding/SprintItemRankBinding;", "getAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "dialog", "Landroid/app/Dialog;", "dp10", "", "getDp10", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "dp39", "getDp39", "dp4", "getDp4", "sprintRankViewModel", "Lcom/tpln/sprint/viewmodel/SprintRankViewModel;", "getSprintRankViewModel", "()Lcom/tpln/sprint/viewmodel/SprintRankViewModel;", "sprintRankViewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initArgus", "", "initData", "initObserve", "initView", "loadMedalImage", "rank", "loadTopThreeImgWithBorder", "ivHead", "Landroid/widget/ImageView;", "headUrl", "", "onClick", "v", "Landroid/view/View;", "setIconCommonSchool", "sprintIvRankingHighschool", "studySection", "sprintShowInstructionsDialog", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "i冲刺排行榜", path = "/sprint/rank")
/* compiled from: SprintRankActivity.kt */
public final class SprintRankActivity extends UiStateActivity<SprintLayoutRankBinding> implements OnClickListener {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy adapter$delegate;
    private Dialog dialog;
    @Nullable
    private final Integer dp10;
    @Nullable
    private final Integer dp39;
    @Nullable
    private final Integer dp4;
    @NotNull
    private final Lazy sprintRankViewModel$delegate;

    public static /* synthetic */ void a(SprintRankActivity sprintRankActivity, SprintRankBean sprintRankBean) {
    }

    public static final /* synthetic */ void access$loadTopThreeImgWithBorder(SprintRankActivity sprintRankActivity, ImageView imageView, String str, int i) {
    }

    public static final /* synthetic */ void access$setIconCommonSchool(SprintRankActivity sprintRankActivity, ImageView imageView, int i) {
    }

    private final BaseRVSimpleAdapter<StudentRankVo, SprintItemRankBinding> getAdapter() {
        return null;
    }

    private final SprintRankViewModel getSprintRankViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m571initObserve$lambda-3(SprintRankActivity sprintRankActivity, SprintRankBean sprintRankBean) {
    }

    private final int loadMedalImage(int i) {
        return 0;
    }

    private final void loadTopThreeImgWithBorder(ImageView imageView, String str, int i) {
    }

    private final void setIconCommonSchool(ImageView imageView, int i) {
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
    private final void sprintShowInstructionsDialog() {
        /*
        r8 = this;
        return;	 Catch:{ Exception -> 0x0074 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.SprintRankActivity.sprintShowInstructionsDialog():void");
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    @Nullable
    public final Integer getDp10() {
        return null;
    }

    @Nullable
    public final Integer getDp39() {
        return null;
    }

    @Nullable
    public final Integer getDp4() {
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
    public void onClick(@Nullable View view) {
    }
}