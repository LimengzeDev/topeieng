package com.tope365.readapp.maincomponent.ui.activity.personal;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommonnet.retrofit.newModel.GrammarPassbookDetailModel.RecordsBean;
import com.tpln.mvvm.activity.PageSourceActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.refactor.databinding.ActivityFlashCardDetailBinding;
import com.tpln.refactor.databinding.ItemFlashCardDetailAdapterBinding;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001c\u001a\u00020\u001aH\u0016R'\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00068BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/tope365/readapp/maincomponent/ui/activity/personal/FlashCardDetailActivity;", "Lcom/tpln/mvvm/activity/PageSourceActivity;", "Lcom/tpln/refactor/databinding/ActivityFlashCardDetailBinding;", "Lcom/readapp/basecommonnet/retrofit/newModel/GrammarPassbookDetailModel$RecordsBean;", "()V", "adapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/refactor/databinding/ItemFlashCardDetailAdapterBinding;", "getAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "mViewModel", "Lcom/tope365/readapp/maincomponent/ui/activity/personal/FlashCardDetailViewModel;", "getMViewModel", "()Lcom/tope365/readapp/maincomponent/ui/activity/personal/FlashCardDetailViewModel;", "mViewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "getEmptyImage", "", "getEmptyText", "getLayoutId", "initObserve", "", "initView", "resumeRemoteData", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "闪卡存折详情", path = "/maincomponent/flash_card_detail")
/* compiled from: FlashCardDetailActivity.kt */
public final class FlashCardDetailActivity extends PageSourceActivity<ActivityFlashCardDetailBinding, RecordsBean> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy adapter$delegate;
    @NotNull
    private final Lazy mViewModel$delegate;

    private final BaseRVSimpleAdapter<RecordsBean, ItemFlashCardDetailAdapterBinding> getAdapter() {
        return null;
    }

    private final FlashCardDetailViewModel getMViewModel() {
        return null;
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

    public int getEmptyImage() {
        return 0;
    }

    public int getEmptyText() {
        return 0;
    }

    public int getLayoutId() {
        return 0;
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public void resumeRemoteData() {
    }
}