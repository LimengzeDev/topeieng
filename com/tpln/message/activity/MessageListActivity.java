package com.tpln.message.activity;

import android.text.SpannableStringBuilder;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.message.databinding.MsgActivityMessageDetailBinding;
import com.tpln.message.databinding.MsgItemMessageListDataBinding;
import com.tpln.message.model.MainMesssageData;
import com.tpln.message.viewmodel.MsgViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020%H\u0002J(\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001aH\u0002J\u0010\u0010,\u001a\u00020%2\u0006\u0010-\u001a\u00020\u001aH\u0002J\b\u0010.\u001a\u00020\u001aH\u0016J\b\u0010/\u001a\u00020%H\u0016J\b\u00100\u001a\u00020%H\u0016J\b\u00101\u001a\u00020%H\u0016J\u001a\u00102\u001a\u00020%2\b\u00103\u001a\u0004\u0018\u00010\u00032\u0006\u0010-\u001a\u00020\u001aH\u0002J\b\u00104\u001a\u00020%H\u0002R'\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00068BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00148BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u000b\u001a\u0004\b\u001d\u0010\u001e¨\u00065"}, d2 = {"Lcom/tpln/message/activity/MessageListActivity;", "Lcom/tpln/message/activity/PageMessageActivity;", "Lcom/tpln/message/databinding/MsgActivityMessageDetailBinding;", "Lcom/tpln/message/model/MainMesssageData;", "()V", "adapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/message/databinding/MsgItemMessageListDataBinding;", "getAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "mLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getMLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "mLayoutManager$delegate", "mTitle", "", "messageArray", "", "getMessageArray", "()[Ljava/lang/String;", "messageArray$delegate", "messageReceiveID", "messageType", "", "viewModel", "Lcom/tpln/message/viewmodel/MsgViewModel;", "getViewModel", "()Lcom/tpln/message/viewmodel/MsgViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "blankDataDisplay", "", "conversionColor", "Landroid/text/SpannableStringBuilder;", "text1", "text2", "color1", "color2", "doSomeThingWithPosition", "position", "getLayoutId", "initData", "initObserve", "initView", "itemClick", "messageData", "requestMaskRead", "enmessage_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: MessageListActivity.kt */
public final class MessageListActivity extends PageMessageActivity<MsgActivityMessageDetailBinding, MainMesssageData> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy adapter$delegate;
    @NotNull
    private final Lazy mLayoutManager$delegate;
    @Nullable
    private String mTitle;
    @NotNull
    private final Lazy messageArray$delegate;
    @Nullable
    private String messageReceiveID;
    private int messageType;
    @NotNull
    private final Lazy viewModel$delegate;

    public static final /* synthetic */ void access$blankDataDisplay(MessageListActivity messageListActivity) {
    }

    public static final /* synthetic */ void access$itemClick(MessageListActivity messageListActivity, MainMesssageData mainMesssageData, int i) {
    }

    public static /* synthetic */ void b(MessageListActivity messageListActivity, View view) {
    }

    private final void blankDataDisplay() {
    }

    private final SpannableStringBuilder conversionColor(String str, String str2, int i, int i2) {
        return null;
    }

    private final void doSomeThingWithPosition(int i) {
    }

    private final BaseRVSimpleAdapter<MainMesssageData, MsgItemMessageListDataBinding> getAdapter() {
        return null;
    }

    private final LinearLayoutManager getMLayoutManager() {
        return null;
    }

    private final String[] getMessageArray() {
        return null;
    }

    private final MsgViewModel getViewModel() {
        return null;
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-3 */
    private static final void m404initView$lambda-3(MessageListActivity messageListActivity, View view) {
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
    private final void itemClick(com.tpln.message.model.MainMesssageData r6, int r7) {
        /*
        r5 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.message.activity.MessageListActivity.itemClick(com.tpln.message.model.MainMesssageData, int):void");
    }

    private final void requestMaskRead() {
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

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }
}