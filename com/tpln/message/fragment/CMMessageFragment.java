package com.tpln.message.fragment;

import android.view.View;
import com.tpln.message.databinding.MsgFragmentMessageBinding;
import com.tpln.message.databinding.MsgItemMainMessageBinding;
import com.tpln.message.model.MainMesssage;
import com.tpln.message.provider.MessageService;
import com.tpln.message.viewmodel.MessageViewModel;
import com.tpln.mvvm.fragment.UiStateFragment;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result.Success;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020#H\u0002J\b\u0010$\u001a\u00020#H\u0016J\b\u0010%\u001a\u00020#H\u0016J\b\u0010&\u001a\u00020#H\u0016J\u000e\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020\u001eJ\b\u0010)\u001a\u00020#H\u0016J\b\u0010*\u001a\u00020#H\u0016J\b\u0010+\u001a\u00020#H\u0016J \u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020\u001eH\u0002J\b\u00100\u001a\u00020#H\u0016J6\u00101\u001a\u00020#2\u0006\u00102\u001a\u00020\u001e2\u0006\u00103\u001a\u00020\u001e2\b\u00104\u001a\u0004\u0018\u00010!2\b\b\u0002\u00105\u001a\u00020\u001e2\b\b\u0002\u00106\u001a\u00020\u001eH\u0002R'\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00128BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0018\u0010\u0019¨\u00067"}, d2 = {"Lcom/tpln/message/fragment/CMMessageFragment;", "Lcom/tpln/mvvm/fragment/UiStateFragment;", "Lcom/tpln/message/databinding/MsgFragmentMessageBinding;", "()V", "mAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/message/model/MainMesssage;", "Lcom/tpln/message/databinding/MsgItemMainMessageBinding;", "getMAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "mAdapter$delegate", "Lkotlin/Lazy;", "mEmptyFragment", "Lcom/tpln/message/fragment/EmptyFragment;", "getMEmptyFragment", "()Lcom/tpln/message/fragment/EmptyFragment;", "mEmptyFragment$delegate", "mMessageProvider", "Lcom/tpln/message/provider/MessageService;", "getMMessageProvider", "()Lcom/tpln/message/provider/MessageService;", "mMessageProvider$delegate", "viewModel", "Lcom/tpln/message/viewmodel/MessageViewModel;", "getViewModel", "()Lcom/tpln/message/viewmodel/MessageViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "getMessageResource", "messageTitle", "", "hideEmpty", "", "initData", "initObserve", "initView", "onClickItem", "position", "onDestroyView", "onPause", "onResume", "openInteractiveMessage", "likeMessage", "attentionMessage", "influenceMessage", "resumeRemoteData", "showEmpty", "res", "bgColor", "emptyDesc", "emptyType", "emptyRes", "enmessage_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: CMMessageFragment.kt */
public class CMMessageFragment extends UiStateFragment<MsgFragmentMessageBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy mAdapter$delegate;
    @NotNull
    private final Lazy mEmptyFragment$delegate;
    @NotNull
    private final Lazy mMessageProvider$delegate;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(CMMessageFragment cMMessageFragment, Success success) {
    }

    private final BaseRVSimpleAdapter<MainMesssage, MsgItemMainMessageBinding> getMAdapter() {
        return null;
    }

    private final EmptyFragment getMEmptyFragment() {
        return null;
    }

    private final MessageService getMMessageProvider() {
        return null;
    }

    private final int getMessageResource(String str) {
        return 0;
    }

    private final MessageViewModel getViewModel() {
        return null;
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
    private final void hideEmpty() {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.message.fragment.CMMessageFragment.hideEmpty():void");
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
    /* renamed from: initObserve$lambda-2 */
    private static final void m405initObserve$lambda-2(com.tpln.message.fragment.CMMessageFragment r26, com.tpln.network.entity.Result.Success r27) {
        /*
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.message.fragment.CMMessageFragment.initObserve$lambda-2(com.tpln.message.fragment.CMMessageFragment, com.tpln.network.entity.Result$Success):void");
    }

    private final void openInteractiveMessage(int i, int i2, int i3) {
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
    private final void showEmpty(int r3, int r4, java.lang.String r5, int r6, int r7) {
        /*
        r2 = this;
        return;	 Catch:{ Exception -> 0x0044 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.message.fragment.CMMessageFragment.showEmpty(int, int, java.lang.String, int, int):void");
    }

    static /* synthetic */ void showEmpty$default(CMMessageFragment cMMessageFragment, int i, int i2, String str, int i3, int i4, int i5, Object obj) {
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

    public int getLayoutId() {
        return 0;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public final void onClickItem(int i) {
    }

    public void onDestroyView() {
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
    public void onPause() {
        /*
        r1 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.message.fragment.CMMessageFragment.onPause():void");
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
    public void onResume() {
        /*
        r1 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.message.fragment.CMMessageFragment.onResume():void");
    }

    public void resumeRemoteData() {
    }
}