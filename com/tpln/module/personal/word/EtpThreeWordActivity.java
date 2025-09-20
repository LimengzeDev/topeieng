package com.tpln.module.personal.word;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.utils.tts.TextToSpeechProxy;
import com.tpln.module.personal.word.entry.Classify;
import com.tpln.module.personal.word.entry.Word;
import com.tpln.mvvm.activity.PageSourceActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.refactor.databinding.ActivityFavoriteWordListDetailBinding;
import com.tpln.refactor.databinding.ItemEtpThreeClassifyBinding;
import com.tpln.refactor.databinding.ItemWordEtpThreeBinding;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J:\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0\u00062$\u0010$\u001a \u0012\u0004\u0012\u00020\"\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0\u0006\u0012\u0004\u0012\u00020&0%H\u0002J\b\u0010'\u001a\u00020\u0012H\u0016J\b\u0010(\u001a\u00020&H\u0002J\b\u0010)\u001a\u00020&H\u0016J\b\u0010*\u001a\u00020&H\u0016J\b\u0010+\u001a\u00020&H\u0016J\b\u0010,\u001a\u00020&H\u0016J\b\u0010-\u001a\u00020&H\u0014J\u0016\u0010.\u001a\u00020&2\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0012R'\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00068BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001a\u0010\u001b¨\u00061"}, d2 = {"Lcom/tpln/module/personal/word/EtpThreeWordActivity;", "Lcom/tpln/mvvm/activity/PageSourceActivity;", "Lcom/tpln/refactor/databinding/ActivityFavoriteWordListDetailBinding;", "Lcom/tpln/module/personal/word/entry/Classify;", "()V", "adapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/refactor/databinding/ItemEtpThreeClassifyBinding;", "getAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "mLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getMLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "mLayoutManager$delegate", "module", "", "textToSpeechProxy", "Lcom/tpln/core/utils/tts/TextToSpeechProxy;", "getTextToSpeechProxy", "()Lcom/tpln/core/utils/tts/TextToSpeechProxy;", "textToSpeechProxy$delegate", "viewModel", "Lcom/tpln/module/personal/word/EtpThreePageViewModel;", "getViewModel", "()Lcom/tpln/module/personal/word/EtpThreePageViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "buildAdapter", "Lcom/tpln/module/personal/word/entry/Word;", "Lcom/tpln/refactor/databinding/ItemWordEtpThreeBinding;", "onDelete", "Lkotlin/Function2;", "", "getLayoutId", "hideStateView", "initArgus", "initData", "initObserve", "initView", "onDestroy", "removeItem", "items", "position", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "etp3单词详情", path = "/mainmoudlehome/favorite_word_detail_list")
/* compiled from: EtpThreeWordActivity.kt */
public final class EtpThreeWordActivity extends PageSourceActivity<ActivityFavoriteWordListDetailBinding, Classify> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy adapter$delegate;
    @NotNull
    private final Lazy mLayoutManager$delegate;
    private int module;
    @NotNull
    private final Lazy textToSpeechProxy$delegate;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(EtpThreeWordActivity etpThreeWordActivity, Result result) {
    }

    private final BaseRVSimpleAdapter<Word, ItemWordEtpThreeBinding> buildAdapter(Function2<? super Word, ? super BaseRVSimpleAdapter<Word, ItemWordEtpThreeBinding>, Unit> function2) {
        return null;
    }

    private final BaseRVSimpleAdapter<Classify, ItemEtpThreeClassifyBinding> getAdapter() {
        return null;
    }

    private final LinearLayoutManager getMLayoutManager() {
        return null;
    }

    private final TextToSpeechProxy getTextToSpeechProxy() {
        return null;
    }

    private final EtpThreePageViewModel getViewModel() {
        return null;
    }

    private final void hideStateView() {
    }

    /* renamed from: initObserve$lambda-0 */
    private static final void m426initObserve$lambda-0(EtpThreeWordActivity etpThreeWordActivity, Result result) {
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
        return;	 Catch:{ Error -> 0x0008 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.module.personal.word.EtpThreeWordActivity.onDestroy():void");
    }

    public final void removeItem(@NotNull Classify classify, int i) {
    }
}