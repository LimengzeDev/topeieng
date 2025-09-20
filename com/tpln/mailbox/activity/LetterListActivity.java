package com.tpln.mailbox.activity;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.router.provider.SecurityProvider;
import com.tpln.mailbox.adapter.BaseAdapter.OnItemClickListener;
import com.tpln.mailbox.adapter.BaseAdapter.OnItemDeleteClickListener;
import com.tpln.mailbox.adapter.LetterListAdapter;
import com.tpln.mailbox.constant.LetterDataMode;
import com.tpln.mailbox.databinding.LetterActivityListBinding;
import com.tpln.mailbox.fragment.LetterCalendarFragment;
import com.tpln.mailbox.fragment.LetterEmptyFragment;
import com.tpln.mailbox.model.CalendarRequest;
import com.tpln.mailbox.model.ContactBean;
import com.tpln.mailbox.model.DiaryHistoryModel;
import com.tpln.mailbox.viewmodel.MailBoxViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result.Error;
import com.tpln.network.entity.Result.Success;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000­\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001$\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010?\u001a\u00020@H\u0016J\b\u0010A\u001a\u00020\u000bH\u0016J\b\u0010B\u001a\u00020CH\u0016J\u0006\u0010D\u001a\u00020CJ\b\u0010E\u001a\u00020CH\u0016J\b\u0010F\u001a\u00020CH\u0016J\b\u0010G\u001a\u00020CH\u0016J\u001a\u0010H\u001a\u00020C2\u0006\u0010I\u001a\u00020\u000b2\b\u0010J\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010K\u001a\u00020C2\b\u0010L\u001a\u0004\u0018\u00010MH\u0014J\u0018\u0010N\u001a\u00020\u00072\u0006\u0010O\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020QH\u0016J\b\u0010R\u001a\u00020CH\u0014J\b\u0010S\u001a\u00020CH\u0002J\u0010\u0010T\u001a\u00020C2\u0006\u0010U\u001a\u00020VH\u0002J\b\u0010W\u001a\u00020CH\u0002J3\u0010W\u001a\u00020C2\b\u0010X\u001a\u0004\u0018\u00010\u00052\b\u0010Y\u001a\u0004\u0018\u00010\u00072\b\u0010Z\u001a\u0004\u0018\u00010\u00052\u0006\u0010[\u001a\u00020'H\u0002¢\u0006\u0002\u0010\\R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00188BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b \u0010\u0011\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010!\u001a\u00020\"X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u00020$X\u0004¢\u0006\u0004\n\u0002\u0010%R\u000e\u0010&\u001a\u00020'X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020*0,X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u001b\u00100\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b3\u0010\u0011\u001a\u0004\b1\u00102R\u0010\u00104\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u001d\u00105\u001a\u0004\u0018\u0001068BX\u0002¢\u0006\f\n\u0004\b9\u0010\u0011\u001a\u0004\b7\u00108R\u001b\u0010:\u001a\u00020;8BX\u0002¢\u0006\f\n\u0004\b>\u0010\u0011\u001a\u0004\b<\u0010=¨\u0006]"}, d2 = {"Lcom/tpln/mailbox/activity/LetterListActivity;", "Lcom/tpln/mailbox/activity/BaseLetterBoxActivity;", "Lcom/tpln/mailbox/databinding/LetterActivityListBinding;", "()V", "addresseeType", "", "isOver", "", "isSearch", "isUpdate", "lastVisibleItem", "", "letterEmptyFragment", "Lcom/tpln/mailbox/fragment/LetterEmptyFragment;", "getLetterEmptyFragment", "()Lcom/tpln/mailbox/fragment/LetterEmptyFragment;", "letterEmptyFragment$delegate", "Lkotlin/Lazy;", "mAdapter", "Lcom/tpln/mailbox/adapter/LetterListAdapter;", "mCalendarFragment", "Lcom/tpln/mailbox/fragment/LetterCalendarFragment;", "mCurrentPage", "mGetParentListModel", "Lcom/tpln/mailbox/model/ContactBean;", "getMGetParentListModel", "()Lcom/tpln/mailbox/model/ContactBean;", "mGetParentListModel$delegate", "mLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getMLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "mLayoutManager$delegate", "mLetterDataMode", "Lcom/tpln/mailbox/constant/LetterDataMode;", "mOnCalendarSelectListener", "com/tpln/mailbox/activity/LetterListActivity$mOnCalendarSelectListener$1", "Lcom/tpln/mailbox/activity/LetterListActivity$mOnCalendarSelectListener$1;", "mOnClickListener", "Landroid/view/View$OnClickListener;", "mOnItemClickListener", "Lcom/tpln/mailbox/adapter/BaseAdapter$OnItemClickListener;", "Lcom/tpln/mailbox/model/DiaryHistoryModel;", "mOnItemDeleteClickListener", "Lcom/tpln/mailbox/adapter/BaseAdapter$OnItemDeleteClickListener;", "mOnScrollListener", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "mTalkDay", "pageType", "getPageType", "()I", "pageType$delegate", "searchTime", "securityProvider", "Lcom/tpln/core/router/provider/SecurityProvider;", "getSecurityProvider", "()Lcom/tpln/core/router/provider/SecurityProvider;", "securityProvider$delegate", "viewModel", "Lcom/tpln/mailbox/viewmodel/MailBoxViewModel;", "getViewModel", "()Lcom/tpln/mailbox/viewmodel/MailBoxViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "hide", "", "init", "initData", "initObserve", "initView", "loadPage", "currentPage", "talkDay", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onResume", "refreshData", "showCalendarFragment", "mCalendarRequest", "Lcom/tpln/mailbox/model/CalendarRequest;", "showEmpty", "emptyDesc", "showMore", "moreBtnDesc", "moreBtnListener", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "mailbox_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = " 信列表，日有所思列表", path = "/letterbox/mail_list")
/* compiled from: LetterListActivity.kt */
public class LetterListActivity extends BaseLetterBoxActivity<LetterActivityListBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private String addresseeType;
    private boolean isOver;
    private boolean isSearch;
    private boolean isUpdate;
    private int lastVisibleItem;
    @NotNull
    private final Lazy letterEmptyFragment$delegate;
    @Nullable
    private LetterListAdapter mAdapter;
    @Nullable
    private LetterCalendarFragment mCalendarFragment;
    private int mCurrentPage;
    @NotNull
    private final Lazy mGetParentListModel$delegate;
    @NotNull
    private final Lazy mLayoutManager$delegate;
    @NotNull
    private LetterDataMode mLetterDataMode;
    @NotNull
    private final LetterListActivity$mOnCalendarSelectListener$1 mOnCalendarSelectListener;
    @NotNull
    private final OnClickListener mOnClickListener;
    @NotNull
    private final OnItemClickListener<DiaryHistoryModel> mOnItemClickListener;
    @NotNull
    private final OnItemDeleteClickListener<DiaryHistoryModel> mOnItemDeleteClickListener;
    @NotNull
    private final OnScrollListener mOnScrollListener;
    @Nullable
    private String mTalkDay;
    @NotNull
    private final Lazy pageType$delegate;
    @Nullable
    private String searchTime;
    @NotNull
    private final Lazy securityProvider$delegate;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(LetterListActivity letterListActivity, Success success) {
    }

    public static final /* synthetic */ void access$loadPage(LetterListActivity letterListActivity, int i, String str) {
    }

    public static final /* synthetic */ void access$setAddresseeType$p(LetterListActivity letterListActivity, String str) {
    }

    public static final /* synthetic */ void access$setLastVisibleItem$p(LetterListActivity letterListActivity, int i) {
    }

    public static final /* synthetic */ void access$setMCurrentPage$p(LetterListActivity letterListActivity, int i) {
    }

    public static final /* synthetic */ void access$setOver$p(LetterListActivity letterListActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setSearch$p(LetterListActivity letterListActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setSearchTime$p(LetterListActivity letterListActivity, String str) {
    }

    public static /* synthetic */ void b(LetterListActivity letterListActivity, View view) {
    }

    public static /* synthetic */ void c(LetterListActivity letterListActivity, Error error) {
    }

    public static /* synthetic */ void d(LetterListActivity letterListActivity, Error error) {
    }

    public static /* synthetic */ void e(LetterListActivity letterListActivity, Success success) {
    }

    public static /* synthetic */ void f(LetterListActivity letterListActivity, View view) {
    }

    private final LetterEmptyFragment getLetterEmptyFragment() {
        return null;
    }

    private final ContactBean getMGetParentListModel() {
        return null;
    }

    private final LinearLayoutManager getMLayoutManager() {
        return null;
    }

    private final int getPageType() {
        return 0;
    }

    private final SecurityProvider getSecurityProvider() {
        return null;
    }

    private final MailBoxViewModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-0 */
    private static final void m378initObserve$lambda-0(LetterListActivity letterListActivity, Success success) {
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m379initObserve$lambda-1(LetterListActivity letterListActivity, Error error) {
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m380initObserve$lambda-2(LetterListActivity letterListActivity, Success success) {
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m381initObserve$lambda-3(LetterListActivity letterListActivity, Error error) {
    }

    private final void loadPage(int i, String str) {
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
    @com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
    /* renamed from: mOnClickListener$lambda-7 */
    private static final void m382mOnClickListener$lambda-7(com.tpln.mailbox.activity.LetterListActivity r19, android.view.View r20) {
        /*
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.mailbox.activity.LetterListActivity.mOnClickListener$lambda-7(com.tpln.mailbox.activity.LetterListActivity, android.view.View):void");
    }

    private final void refreshData() {
    }

    private final void showCalendarFragment(CalendarRequest calendarRequest) {
    }

    private final void showEmpty() {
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
    private final void showEmpty(java.lang.String r8, java.lang.Boolean r9, java.lang.String r10, android.view.View.OnClickListener r11) {
        /*
        r7 = this;
        return;	 Catch:{ Exception -> 0x0064 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.mailbox.activity.LetterListActivity.showEmpty(java.lang.String, java.lang.Boolean, java.lang.String, android.view.View$OnClickListener):void");
    }

    @SensorsDataInstrumented
    /* renamed from: showEmpty$lambda-5 */
    private static final void m383showEmpty$lambda-5(LetterListActivity letterListActivity, View view) {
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
    public void hide() {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.mailbox.activity.LetterListActivity.hide():void");
    }

    public final void init() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    protected void onCreate(@Nullable Bundle bundle) {
    }

    public boolean onKeyDown(int i, @NotNull KeyEvent keyEvent) {
        return false;
    }

    protected void onResume() {
    }
}