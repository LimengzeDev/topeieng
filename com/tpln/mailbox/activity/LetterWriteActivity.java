package com.tpln.mailbox.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Handler;
import android.view.View;
import android.view.View.OnClickListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mailbox.databinding.LetterActivityWriteBinding;
import com.tpln.mailbox.fragment.LetterRecordingFragment;
import com.tpln.mailbox.fragment.SendContactsFragment;
import com.tpln.mailbox.model.ContactBean;
import com.tpln.mailbox.model.OssAuthModel;
import com.tpln.mailbox.provider.PluginSkipProvider;
import com.tpln.mailbox.utils.SaveDraftDebounce;
import com.tpln.mailbox.utils.SoftKeyboardObserver;
import com.tpln.mailbox.view.RichTextEditor.OnRichTextEditor;
import com.tpln.mailbox.viewmodel.MailBoxViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result.Error;
import com.tpln.network.entity.Result.Success;
import com.tpln.view.widget.note.SynObserver.OnSynController;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000·\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001&\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010G\u001a\u00020HH\u0016J\b\u0010I\u001a\u00020JH\u0002J\u0010\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020\u0012H\u0002J\b\u0010M\u001a\u00020\bH\u0016J\u0006\u0010N\u001a\u00020JJ\b\u0010O\u001a\u00020JH\u0016J\b\u0010P\u001a\u00020JH\u0016J\b\u0010Q\u001a\u00020JH\u0016J\u0010\u0010R\u001a\u00020J2\u0006\u0010S\u001a\u00020\bH\u0003J\"\u0010T\u001a\u00020J2\u0006\u0010U\u001a\u00020\b2\u0006\u0010V\u001a\u00020\b2\b\u0010W\u001a\u0004\u0018\u00010XH\u0014J\b\u0010Y\u001a\u00020JH\u0014J\b\u0010Z\u001a\u00020JH\u0014J\b\u0010[\u001a\u00020JH\u0014J\u0010\u0010\\\u001a\u00020J2\u0006\u0010]\u001a\u00020\bH\u0002J\b\u0010^\u001a\u00020JH\u0002J\u0010\u0010_\u001a\u00020J2\u0006\u0010`\u001a\u00020aH\u0002J\b\u0010b\u001a\u00020JH\u0002J\u0018\u0010c\u001a\u00020J2\u0006\u0010d\u001a\u00020\u000b2\u0006\u0010e\u001a\u00020\bH\u0002J\u0006\u0010f\u001a\u00020JJ\b\u0010g\u001a\u00020JH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0011\u0010\u0013R\u000e\u0010\u0015\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\t0\u001bj\b\u0012\u0004\u0012\u00020\t`\u001cX\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u001d\u001a\u0004\u0018\u00010\t8BX\u0002¢\u0006\f\n\u0004\b \u0010\u0010\u001a\u0004\b\u001e\u0010\u001fR\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u00020&X\u0004¢\u0006\u0004\n\u0002\u0010'R\u000e\u0010(\u001a\u00020)X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0004¢\u0006\u0002\n\u0000R\u0011\u0010,\u001a\u00020-¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u001b\u00100\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b2\u0010\u0010\u001a\u0004\b1\u0010\u000eR\u001d\u00103\u001a\u0004\u0018\u0001048DX\u0002¢\u0006\f\n\u0004\b7\u0010\u0010\u001a\u0004\b5\u00106R\u000e\u00108\u001a\u000209X\u0004¢\u0006\u0002\n\u0000R\u001c\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0012\u0010>\u001a\u00060?j\u0002`@X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010A\u001a\u00060?j\u0002`@X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010B\u001a\u00020C8BX\u0002¢\u0006\f\n\u0004\bF\u0010\u0010\u001a\u0004\bD\u0010E¨\u0006h"}, d2 = {"Lcom/tpln/mailbox/activity/LetterWriteActivity;", "Lcom/tpln/mailbox/activity/BaseLetterBoxActivity;", "Lcom/tpln/mailbox/databinding/LetterActivityWriteBinding;", "()V", "SAVE_DRAFT_DELAY_MS", "", "cacheMap", "", "", "Lcom/tpln/mailbox/model/ContactBean;", "dataStr", "", "gType", "getGType", "()I", "gType$delegate", "Lkotlin/Lazy;", "isEdit", "", "()Z", "isEdit$delegate", "isLetterList", "isPreviewImage", "isSelectContacts", "keyboardHeightProvider", "Lcom/tpln/mailbox/utils/SoftKeyboardObserver;", "listContacts", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "mGetParentListModel", "getMGetParentListModel", "()Lcom/tpln/mailbox/model/ContactBean;", "mGetParentListModel$delegate", "mLetterRecordingFragment", "Lcom/tpln/mailbox/fragment/LetterRecordingFragment;", "mOnClickListener", "Landroid/view/View$OnClickListener;", "mOnSoftKeyboardChangeListener", "com/tpln/mailbox/activity/LetterWriteActivity$mOnSoftKeyboardChangeListener$1", "Lcom/tpln/mailbox/activity/LetterWriteActivity$mOnSoftKeyboardChangeListener$1;", "mOnSynController", "Lcom/tpln/view/widget/note/SynObserver$OnSynController;", "mOnTextWatcher", "Lcom/tpln/mailbox/view/RichTextEditor$OnRichTextEditor;", "mSynHandler", "Landroid/os/Handler;", "getMSynHandler", "()Landroid/os/Handler;", "pageType", "getPageType", "pageType$delegate", "pluginProvider", "Lcom/tpln/mailbox/provider/PluginSkipProvider;", "getPluginProvider", "()Lcom/tpln/mailbox/provider/PluginSkipProvider;", "pluginProvider$delegate", "saveDraftDebounce", "Lcom/tpln/mailbox/utils/SaveDraftDebounce;", "selectMap", "sendContactsFragment", "Lcom/tpln/mailbox/fragment/SendContactsFragment;", "softHeight", "strAddresseeID", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "strAddresseeType", "viewModel", "Lcom/tpln/mailbox/viewmodel/MailBoxViewModel;", "getViewModel", "()Lcom/tpln/mailbox/viewmodel/MailBoxViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "closeGame", "", "deviationBottom", "isShow", "getLayoutId", "init", "initData", "initObserve", "initView", "loadContacts", "size", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onDestroy", "onPause", "onPostResume", "requestGold", "kind", "requestInsert", "requestUpload", "ossAuthModel", "Lcom/tpln/mailbox/model/OssAuthModel;", "saveDraftIfNecessary", "showGoldDialog", "msg", "goldNum", "showRecodingFragment", "showSendContacts", "mailbox_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "写信,写日有所思，编辑日有所思", path = "/letterbox/mail_write")
/* compiled from: LetterWriteActivity.kt */
public class LetterWriteActivity extends BaseLetterBoxActivity<LetterActivityWriteBinding> {
    private final long SAVE_DRAFT_DELAY_MS;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private Map<Integer, ContactBean> cacheMap;
    @Nullable
    private String dataStr;
    @NotNull
    private final Lazy gType$delegate;
    @NotNull
    private final Lazy isEdit$delegate;
    private boolean isLetterList;
    private boolean isPreviewImage;
    private boolean isSelectContacts;
    @Nullable
    private SoftKeyboardObserver keyboardHeightProvider;
    @NotNull
    private ArrayList<ContactBean> listContacts;
    @NotNull
    private final Lazy mGetParentListModel$delegate;
    @Nullable
    private LetterRecordingFragment mLetterRecordingFragment;
    @NotNull
    private final OnClickListener mOnClickListener;
    @NotNull
    private final LetterWriteActivity$mOnSoftKeyboardChangeListener$1 mOnSoftKeyboardChangeListener;
    @NotNull
    private final OnSynController mOnSynController;
    @NotNull
    private final OnRichTextEditor mOnTextWatcher;
    @NotNull
    private final Handler mSynHandler;
    @NotNull
    private final Lazy pageType$delegate;
    @NotNull
    private final Lazy pluginProvider$delegate;
    @NotNull
    private final SaveDraftDebounce saveDraftDebounce;
    @NotNull
    private Map<Integer, ContactBean> selectMap;
    @Nullable
    private SendContactsFragment sendContactsFragment;
    private int softHeight;
    @NotNull
    private StringBuilder strAddresseeID;
    @NotNull
    private StringBuilder strAddresseeType;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(LetterWriteActivity letterWriteActivity, Success success) {
    }

    public static final /* synthetic */ void access$deviationBottom(LetterWriteActivity letterWriteActivity, boolean z) {
    }

    public static final /* synthetic */ void access$loadContacts(LetterWriteActivity letterWriteActivity, int i) {
    }

    public static final /* synthetic */ void access$requestInsert(LetterWriteActivity letterWriteActivity) {
    }

    public static final /* synthetic */ void access$setDataStr$p(LetterWriteActivity letterWriteActivity, String str) {
    }

    public static final /* synthetic */ void access$setLetterList$p(LetterWriteActivity letterWriteActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setPreviewImage$p(LetterWriteActivity letterWriteActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setSelectContacts$p(LetterWriteActivity letterWriteActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setSelectMap$p(LetterWriteActivity letterWriteActivity, Map map) {
    }

    public static final /* synthetic */ void access$setSoftHeight$p(LetterWriteActivity letterWriteActivity, int i) {
    }

    public static final /* synthetic */ void access$showGoldDialog(LetterWriteActivity letterWriteActivity, String str, int i) {
    }

    public static final /* synthetic */ void access$showSendContacts(LetterWriteActivity letterWriteActivity) {
    }

    public static /* synthetic */ void b(LetterWriteActivity letterWriteActivity) {
    }

    public static /* synthetic */ void c(LetterWriteActivity letterWriteActivity, Success success) {
    }

    private final void closeGame() {
    }

    /* renamed from: closeGame$lambda-10 */
    private static final void m384closeGame$lambda-10(LetterWriteActivity letterWriteActivity) {
    }

    public static /* synthetic */ void d(LetterWriteActivity letterWriteActivity, Pair pair) {
    }

    private final void deviationBottom(boolean z) {
    }

    public static /* synthetic */ void e(LetterWriteActivity letterWriteActivity, Error error) {
    }

    public static /* synthetic */ void f(LetterWriteActivity letterWriteActivity) {
    }

    public static /* synthetic */ void g(LetterWriteActivity letterWriteActivity) {
    }

    private final int getGType() {
        return 0;
    }

    private final ContactBean getMGetParentListModel() {
        return null;
    }

    private final int getPageType() {
        return 0;
    }

    private final MailBoxViewModel getViewModel() {
        return null;
    }

    public static /* synthetic */ void h(LetterWriteActivity letterWriteActivity, Success success) {
    }

    public static /* synthetic */ void i(LetterWriteActivity letterWriteActivity) {
    }

    /* renamed from: init$lambda-0 */
    private static final void m385init$lambda-0(LetterWriteActivity letterWriteActivity) {
    }

    /* renamed from: init$lambda-1 */
    private static final void m386init$lambda-1(LetterWriteActivity letterWriteActivity) {
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m387initObserve$lambda-2(LetterWriteActivity letterWriteActivity, Success success) {
    }

    /* renamed from: initObserve$lambda-4 */
    private static final void m388initObserve$lambda-4(LetterWriteActivity letterWriteActivity, Success success) {
    }

    /* renamed from: initObserve$lambda-5 */
    private static final void m389initObserve$lambda-5(LetterWriteActivity letterWriteActivity, Pair pair) {
    }

    /* renamed from: initObserve$lambda-6 */
    private static final void m390initObserve$lambda-6(LetterWriteActivity letterWriteActivity, Success success) {
    }

    /* renamed from: initObserve$lambda-7 */
    private static final void m391initObserve$lambda-7(LetterWriteActivity letterWriteActivity, Error error) {
    }

    private final boolean isEdit() {
        return false;
    }

    @SuppressLint({"SetTextI18n"})
    private final void loadContacts(int i) {
    }

    private final void requestGold(int i) {
    }

    private final void requestInsert() {
    }

    private final void requestUpload(OssAuthModel ossAuthModel) {
    }

    /* renamed from: saveDraftDebounce$lambda-11 */
    private static final void m392saveDraftDebounce$lambda-11(LetterWriteActivity letterWriteActivity) {
    }

    private final void saveDraftIfNecessary() {
    }

    private final void showGoldDialog(String str, int i) {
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
    private final void showSendContacts() {
        /*
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.mailbox.activity.LetterWriteActivity.showSendContacts():void");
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

    public int getLayoutId() {
        return 0;
    }

    @NotNull
    public final Handler getMSynHandler() {
        return null;
    }

    @Nullable
    protected final PluginSkipProvider getPluginProvider() {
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
    public final void init() {
        /*
        r35 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.mailbox.activity.LetterWriteActivity.init():void");
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
    }

    protected void onDestroy() {
    }

    protected void onPause() {
    }

    protected void onPostResume() {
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
    public final void showRecodingFragment() {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.mailbox.activity.LetterWriteActivity.showRecodingFragment():void");
    }
}