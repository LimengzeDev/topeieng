package com.tpln.dub.book.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ServiceConnection;
import android.view.View;
import android.view.View.OnClickListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.dub.BaseDubPubActivity;
import com.tpln.dub.book.model.DubAuthModel;
import com.tpln.dub.book.model.DubIpeiyinGoldModel;
import com.tpln.dub.book.model.TotalStatisticsInfo;
import com.tpln.dub.book.viewmode.DubBookViewMode;
import com.tpln.dub.databinding.DubActivityBookPreviewBinding;
import com.tpln.dub.utils.PlayStoryMP3Service.MyBinder;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u00108\u001a\u00020\u0011H\u0003J\b\u00109\u001a\u00020:H\u0016J\u0010\u0010;\u001a\u00020\u00112\u0006\u0010<\u001a\u00020\u000fH\u0002J\b\u0010=\u001a\u00020\u000fH\u0016J\b\u0010>\u001a\u00020\u0011H\u0017J\b\u0010?\u001a\u00020\u0011H\u0016J\b\u0010@\u001a\u00020\u0011H\u0016J\b\u0010A\u001a\u00020\u0011H\u0016J\b\u0010B\u001a\u00020\u0011H\u0003J\b\u0010C\u001a\u00020\u0019H\u0016J\b\u0010\u001e\u001a\u00020\u0011H\u0003J\b\u0010D\u001a\u00020\u0017H\u0016J\b\u0010E\u001a\u00020\u0011H\u0016J\u0012\u0010F\u001a\u00020\u00112\b\u0010G\u001a\u0004\u0018\u00010HH\u0016J\b\u0010I\u001a\u00020\u0011H\u0014J\b\u0010J\u001a\u00020\u0011H\u0014J\b\u0010K\u001a\u00020\u0011H\u0002J\u0010\u0010L\u001a\u00020\u00112\u0006\u0010M\u001a\u00020NH\u0002J\u0012\u0010O\u001a\u00020\u00112\b\u0010P\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010Q\u001a\u00020\u0011H\u0002J\u0012\u0010R\u001a\u00020\u00112\b\u0010S\u001a\u0004\u0018\u00010TH\u0002J\b\u0010U\u001a\u00020\u0011H\u0002J\b\u0010V\u001a\u00020\u0011H\u0002J\u0010\u0010W\u001a\u00020\u00112\u0006\u0010X\u001a\u00020\u000fH\u0002J\b\u0010Y\u001a\u00020\u0011H\u0002J\u0010\u0010Z\u001a\u00020\u00112\u0006\u0010[\u001a\u00020\u0006H\u0002J\b\u0010\\\u001a\u00020\u0011H\u0002R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fXD¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00118BX\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118BX\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0019X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0019X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0019X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0019X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010!\u001a\u00020\"8BX\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b#\u0010$R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0019X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010+\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\b\"\u0004\b-\u0010\nR\u0010\u0010.\u001a\u0004\u0018\u00010/X\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u001e\u00101\u001a\u0012\u0012\u0004\u0012\u00020\u000602j\b\u0012\u0004\u0012\u00020\u0006`3X\u0004¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/tpln/dub/book/activity/BookPreViewActivity;", "Lcom/tpln/dub/BaseDubPubActivity;", "Lcom/tpln/dub/databinding/DubActivityBookPreviewBinding;", "Landroid/view/View$OnClickListener;", "()V", "bookID", "", "getBookID", "()Ljava/lang/String;", "setBookID", "(Ljava/lang/String;)V", "bookName", "connection", "Landroid/content/ServiceConnection;", "currentPosition", "", "gold", "", "getGold", "()Lkotlin/Unit;", "hTMLPath", "getHTMLPath", "initTime", "", "isBack", "", "isBackPlaying", "isClick", "isLoadError", "isPlaying", "isPrepared", "mActivity", "Landroid/app/Activity;", "mViewModel", "Lcom/tpln/dub/book/viewmode/DubBookViewMode;", "getMViewModel", "()Lcom/tpln/dub/book/viewmode/DubBookViewMode;", "mViewModel$delegate", "Lkotlin/Lazy;", "myBinder", "Lcom/tpln/dub/utils/PlayStoryMP3Service$MyBinder;", "needUnbind", "playProgress", "playUrl", "getPlayUrl", "setPlayUrl", "simpleDateFormat", "Ljava/text/SimpleDateFormat;", "studentEbookId", "textList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "totalStatisticsInfo", "Lcom/tpln/dub/book/model/TotalStatisticsInfo;", "totalTime", "userId", "assignViews", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "finshUpLoad", "RESULT", "getLayoutId", "initArgus", "initData", "initObserve", "initView", "initWebViewSettigns", "isKeepScreenOn", "keepScreenOnSpaceTime", "onBackPressed", "onClick", "v", "Landroid/view/View;", "onDestroy", "onPause", "play", "putEbookFile", "data", "Lcom/tpln/dub/book/model/DubAuthModel;", "putReadStatus", "json", "showExitDialog", "showGoldDialog", "model", "Lcom/tpln/dub/book/model/DubIpeiyinGoldModel;", "showWeb", "showWebError", "toNext", "result", "uploadAuth", "uploadResult", "mp3ObjectKey", "uploadStudyStatus", "dub_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "配音组件书籍配音预览", path = "/dub/book/preview")
/* compiled from: BookPreViewActivity.kt */
public final class BookPreViewActivity extends BaseDubPubActivity<DubActivityBookPreviewBinding> implements OnClickListener {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private String bookID;
    @Nullable
    private String bookName;
    @NotNull
    private final ServiceConnection connection;
    private final int currentPosition;
    private long initTime;
    private boolean isBack;
    private boolean isBackPlaying;
    private boolean isClick;
    private boolean isLoadError;
    private boolean isPlaying;
    private boolean isPrepared;
    @Nullable
    private Activity mActivity;
    @NotNull
    private final Lazy mViewModel$delegate;
    @Nullable
    private MyBinder myBinder;
    private boolean needUnbind;
    @Nullable
    private String playProgress;
    @Nullable
    private String playUrl;
    @Nullable
    private SimpleDateFormat simpleDateFormat;
    @Nullable
    private String studentEbookId;
    @NotNull
    private final ArrayList<String> textList;
    @Nullable
    private TotalStatisticsInfo totalStatisticsInfo;
    private int totalTime;
    @Nullable
    private String userId;

    public static final /* synthetic */ void access$dismissPubLoading(BookPreViewActivity bookPreViewActivity) {
    }

    public static final /* synthetic */ void access$finshUpLoad(BookPreViewActivity bookPreViewActivity, int i) {
    }

    public static final /* synthetic */ void access$isPrepared(BookPreViewActivity bookPreViewActivity) {
    }

    public static final /* synthetic */ void access$play(BookPreViewActivity bookPreViewActivity) {
    }

    public static final /* synthetic */ void access$putEbookFile(BookPreViewActivity bookPreViewActivity, DubAuthModel dubAuthModel) {
    }

    public static final /* synthetic */ void access$setBack$p(BookPreViewActivity bookPreViewActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setBackPlaying$p(BookPreViewActivity bookPreViewActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMyBinder$p(BookPreViewActivity bookPreViewActivity, MyBinder myBinder) {
    }

    public static final /* synthetic */ void access$setPlaying$p(BookPreViewActivity bookPreViewActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setPrepared$p(BookPreViewActivity bookPreViewActivity, boolean z) {
    }

    public static final /* synthetic */ void access$showExitDialog(BookPreViewActivity bookPreViewActivity) {
    }

    public static final /* synthetic */ void access$showGoldDialog(BookPreViewActivity bookPreViewActivity, DubIpeiyinGoldModel dubIpeiyinGoldModel) {
    }

    public static final /* synthetic */ void access$showWeb(BookPreViewActivity bookPreViewActivity) {
    }

    public static final /* synthetic */ void access$showWebError(BookPreViewActivity bookPreViewActivity) {
    }

    public static final /* synthetic */ void access$toNext(BookPreViewActivity bookPreViewActivity, int i) {
    }

    public static final /* synthetic */ void access$uploadResult(BookPreViewActivity bookPreViewActivity, String str) {
    }

    public static final /* synthetic */ void access$uploadStudyStatus(BookPreViewActivity bookPreViewActivity) {
    }

    @SuppressLint({"SetTextI18n", "SetJavaScriptEnabled"})
    private final void assignViews() {
    }

    @SensorsDataInstrumented
    /* renamed from: assignViews$lambda-3$lambda-0 */
    private static final void m118assignViews$lambda-3$lambda-0(BookPreViewActivity bookPreViewActivity, View view) {
    }

    @SensorsDataInstrumented
    /* renamed from: assignViews$lambda-3$lambda-2 */
    private static final void m119assignViews$lambda-3$lambda-2(BookPreViewActivity bookPreViewActivity, View view) {
    }

    /* renamed from: assignViews$lambda-3$lambda-2$lambda-1 */
    private static final void m120assignViews$lambda-3$lambda-2$lambda-1(BookPreViewActivity bookPreViewActivity) {
    }

    public static /* synthetic */ void b(BookPreViewActivity bookPreViewActivity, Result result) {
    }

    public static /* synthetic */ void c(BookPreViewActivity bookPreViewActivity, View view) {
    }

    public static /* synthetic */ void d(BookPreViewActivity bookPreViewActivity, Result result) {
    }

    public static /* synthetic */ void e(BookPreViewActivity bookPreViewActivity, Result result) {
    }

    public static /* synthetic */ void f() {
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
    private final void finshUpLoad(int r4) {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x0014 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.book.activity.BookPreViewActivity.finshUpLoad(int):void");
    }

    public static /* synthetic */ void g(BookPreViewActivity bookPreViewActivity) {
    }

    private final Unit getGold() {
        return null;
    }

    private final Unit getHTMLPath() {
        return null;
    }

    private final DubBookViewMode getMViewModel() {
        return null;
    }

    public static /* synthetic */ void h(BookPreViewActivity bookPreViewActivity, View view) {
    }

    public static /* synthetic */ void i(BookPreViewActivity bookPreViewActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-14 */
    private static final void m121initObserve$lambda-14(BookPreViewActivity bookPreViewActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-15 */
    private static final void m122initObserve$lambda-15(BookPreViewActivity bookPreViewActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-16 */
    private static final void m123initObserve$lambda-16(BookPreViewActivity bookPreViewActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-19 */
    private static final void m124initObserve$lambda-19(BookPreViewActivity bookPreViewActivity, Result result) {
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private final void initWebViewSettigns() {
    }

    /* renamed from: initWebViewSettigns$lambda-5$lambda-4 */
    private static final boolean m125initWebViewSettigns$lambda-5$lambda-4(View view) {
        return true;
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
    private final void isPrepared() {
        /*
        r8 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.book.activity.BookPreViewActivity.isPrepared():void");
    }

    private final void play() {
    }

    private final void putEbookFile(DubAuthModel dubAuthModel) {
    }

    private final void putReadStatus(String str) {
    }

    private final void showExitDialog() {
    }

    private final void showGoldDialog(DubIpeiyinGoldModel dubIpeiyinGoldModel) {
    }

    private final void showWeb() {
    }

    private final void showWebError() {
    }

    private final void toNext(int i) {
    }

    private final void uploadAuth() {
    }

    private final void uploadResult(String str) {
    }

    private final void uploadStudyStatus() {
    }

    /* renamed from: uploadStudyStatus$lambda-9 */
    private static final void m126uploadStudyStatus$lambda-9() {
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
    public final String getBookID() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @Nullable
    public final String getPlayUrl() {
        return null;
    }

    @SuppressLint({"SimpleDateFormat"})
    public void initArgus() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public boolean isKeepScreenOn() {
        return true;
    }

    public long keepScreenOnSpaceTime() {
        return 0;
    }

    public void onBackPressed() {
    }

    @SensorsDataInstrumented
    public void onClick(@Nullable View view) {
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
    protected void onDestroy() {
        /*
        r10 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.book.activity.BookPreViewActivity.onDestroy():void");
    }

    protected void onPause() {
    }

    public final void setBookID(@Nullable String str) {
    }

    public final void setPlayUrl(@Nullable String str) {
    }
}