package com.tpln.gold.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.PathMeasure;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.gold.api.AnimationAction;
import com.tpln.gold.api.AnimationActionImpl;
import com.tpln.gold.databinding.ActivityStealGoldBinding;
import com.tpln.gold.databinding.ItemStealGoldBinding;
import com.tpln.gold.model.ListBean;
import com.tpln.gold.model.StealAnswerModel;
import com.tpln.gold.viewmodel.GoldViewModel;
import com.tpln.gold.viewmodel.PageStealGoldViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0003J\b\u0010*\u001a\u00020'H\u0002J\b\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020.H\u0016J\u0016\u0010/\u001a\u0002002\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000302H\u0016J\b\u00103\u001a\u00020\u0010H\u0016J\b\u00104\u001a\u00020'H\u0002J\b\u00105\u001a\u00020'H\u0016J\b\u00106\u001a\u00020'H\u0016J\b\u00107\u001a\u00020'H\u0016J\b\u00108\u001a\u00020'H\u0002J\b\u00109\u001a\u00020'H\u0003J\b\u0010:\u001a\u00020'H\u0002J9\u0010;\u001a\u00020'2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u00102\u0006\u0010D\u001a\u00020\u0010H\u0001J\u0010\u0010E\u001a\u00020'2\u0006\u0010<\u001a\u00020\u000eH\u0002J\u0010\u0010F\u001a\u00020'2\u0006\u0010G\u001a\u00020HH\u0002R'\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u00078BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0016\u001a\u00020\u0017X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010!\u001a\u00020\"8BX\u0002¢\u0006\f\n\u0004\b%\u0010\f\u001a\u0004\b#\u0010$¨\u0006I"}, d2 = {"Lcom/tpln/gold/activity/StealGoldActivity;", "Lcom/tpln/gold/activity/PageCustomActivity;", "Lcom/tpln/gold/databinding/ActivityStealGoldBinding;", "Lcom/tpln/gold/model/ListBean;", "Lcom/tpln/gold/api/AnimationAction;", "()V", "adapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/gold/databinding/ItemStealGoldBinding;", "getAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "currentIv", "Landroid/widget/ImageView;", "currentStealPosition", "", "goldModel", "Lcom/tpln/gold/viewmodel/GoldViewModel;", "getGoldModel", "()Lcom/tpln/gold/viewmodel/GoldViewModel;", "goldModel$delegate", "mCurrentPosition", "", "mLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getMLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "mLayoutManager$delegate", "mPathMeasure", "Landroid/graphics/PathMeasure;", "mStealGoldNum", "", "viewModel", "Lcom/tpln/gold/viewmodel/PageStealGoldViewModel;", "getViewModel", "()Lcom/tpln/gold/viewmodel/PageStealGoldViewModel;", "viewModel$delegate", "analyzeStealData", "", "data", "Lcom/tpln/gold/model/StealAnswerModel;", "assignViews", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "checkLoadMore", "", "list", "", "getLayoutId", "hideStateView", "initData", "initObserve", "initView", "questionInfo", "refreshStealGoldNum", "reset", "startAnimation", "startView", "Landroid/view/View;", "handView", "target", "Landroid/widget/TextView;", "activity", "Landroid/app/Activity;", "currentValue", "toValue", "startHandClickAnimation", "toSteal", "studentID", "", "goldcoin_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "偷金币", path = "/goldcomponent/stealgold")
/* compiled from: StealGoldActivity.kt */
public final class StealGoldActivity extends PageCustomActivity<ActivityStealGoldBinding, ListBean> implements AnimationAction {
    private final /* synthetic */ AnimationActionImpl $$delegate_0;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy adapter$delegate;
    @Nullable
    private ImageView currentIv;
    private int currentStealPosition;
    @NotNull
    private final Lazy goldModel$delegate;
    @NotNull
    private final float[] mCurrentPosition;
    @NotNull
    private final Lazy mLayoutManager$delegate;
    @Nullable
    private PathMeasure mPathMeasure;
    private volatile long mStealGoldNum;
    @NotNull
    private final Lazy viewModel$delegate;

    public static final /* synthetic */ void access$analyzeStealData(StealGoldActivity stealGoldActivity, StealAnswerModel stealAnswerModel) {
    }

    public static final /* synthetic */ void access$hideStateView(StealGoldActivity stealGoldActivity) {
    }

    public static final /* synthetic */ void access$questionInfo(StealGoldActivity stealGoldActivity) {
    }

    public static final /* synthetic */ void access$refreshStealGoldNum(StealGoldActivity stealGoldActivity) {
    }

    public static final /* synthetic */ void access$reset(StealGoldActivity stealGoldActivity) {
    }

    public static final /* synthetic */ void access$setCurrentIv$p(StealGoldActivity stealGoldActivity, ImageView imageView) {
    }

    public static final /* synthetic */ void access$setCurrentStealPosition$p(StealGoldActivity stealGoldActivity, int i) {
    }

    public static final /* synthetic */ void access$setMStealGoldNum$p(StealGoldActivity stealGoldActivity, long j) {
    }

    public static final /* synthetic */ void access$toSteal(StealGoldActivity stealGoldActivity, String str) {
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
    @android.annotation.SuppressLint({"SetTextI18n"})
    private final void analyzeStealData(com.tpln.gold.model.StealAnswerModel r13) {
        /*
        r12 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.gold.activity.StealGoldActivity.analyzeStealData(com.tpln.gold.model.StealAnswerModel):void");
    }

    private final void assignViews() {
    }

    private final BaseRVSimpleAdapter<ListBean, ItemStealGoldBinding> getAdapter() {
        return null;
    }

    private final GoldViewModel getGoldModel() {
        return null;
    }

    private final LinearLayoutManager getMLayoutManager() {
        return null;
    }

    private final PageStealGoldViewModel getViewModel() {
        return null;
    }

    private final void hideStateView() {
    }

    private final void questionInfo() {
    }

    @SuppressLint({"SetTextI18n"})
    private final void refreshStealGoldNum() {
    }

    private final void reset() {
    }

    private final void startHandClickAnimation(ImageView imageView) {
    }

    private final void toSteal(String str) {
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

    @NotNull
    public XRecyclerView bindXRecyclerView() {
        return null;
    }

    public boolean checkLoadMore(@NotNull List<ListBean> list) {
        return false;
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

    public void startAnimation(@NotNull View view, @NotNull View view2, @NotNull TextView textView, @NotNull Activity activity, int i, int i2) {
    }
}