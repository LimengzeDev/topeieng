package com.tpln.dailystory.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.ServiceConnection;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.dailystory.databinding.ActivityStoryListenWebBinding;
import com.tpln.dailystory.model.StoryInfoModel;
import com.tpln.dailystory.model.StoryZanOrCaiModel;
import com.tpln.dailystory.provider.TransferSkipProvider;
import com.tpln.dailystory.serivce.DownLoadListener;
import com.tpln.dailystory.serivce.PlayStoryMP3Service.MyBinder;
import com.tpln.dailystory.viewmodel.StoryViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.text.SimpleDateFormat;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010)\u001a\u00020*H\u0003J\u0010\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020-H\u0003J\u0010\u0010.\u001a\u00020*2\u0006\u0010,\u001a\u00020-H\u0003J\b\u0010/\u001a\u000200H\u0016J\b\u00101\u001a\u00020\u0007H\u0016J\b\u00102\u001a\u00020*H\u0002J\b\u00103\u001a\u00020*H\u0002J\b\u00104\u001a\u00020*H\u0016J\b\u00105\u001a\u00020*H\u0016J\b\u00106\u001a\u00020*H\u0016J\b\u00107\u001a\u00020*H\u0016J\b\u00108\u001a\u00020*H\u0002J\b\u0010\u0013\u001a\u00020*H\u0002J\"\u00109\u001a\u00020*2\u0006\u0010:\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010<H\u0014J\b\u0010=\u001a\u00020*H\u0016J\b\u0010>\u001a\u00020*H\u0014J\b\u0010?\u001a\u00020*H\u0002J\b\u0010@\u001a\u00020*H\u0002J\u0010\u0010A\u001a\u00020*2\u0006\u0010B\u001a\u00020\u0007H\u0002J\u0010\u0010C\u001a\u00020*2\u0006\u0010B\u001a\u00020\u0007H\u0002J\u0018\u0010D\u001a\u00020*2\u0006\u0010B\u001a\u00020\u00072\u0006\u0010,\u001a\u00020EH\u0002J\b\u0010F\u001a\u00020*H\u0002J\b\u0010G\u001a\u00020*H\u0002J\b\u0010H\u001a\u00020*H\u0002J\b\u0010I\u001a\u00020*H\u0002J\b\u0010J\u001a\u00020*H\u0002J\b\u0010K\u001a\u00020*H\u0002J\b\u0010L\u001a\u00020*H\u0002J\b\u0010M\u001a\u00020*H\u0002J\b\u0010N\u001a\u00020*H\u0002J\b\u0010O\u001a\u00020*H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0018\u00010\u0017R\u00020\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u001f8BX\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u001b\u0010$\u001a\u00020%8BX\u0002¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b&\u0010'¨\u0006P"}, d2 = {"Lcom/tpln/dailystory/activity/ListenStoryWebViewActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/dailystory/databinding/ActivityStoryListenWebBinding;", "()V", "connection", "Landroid/content/ServiceConnection;", "currentPosition", "", "downLoadListener", "Lcom/tpln/dailystory/serivce/DownLoadListener;", "getDownLoadListener", "()Lcom/tpln/dailystory/serivce/DownLoadListener;", "educationOpinionID", "", "isBack", "", "isBackPlaying", "isLoadError", "isPlaying", "isPrepared", "isRead", "isText", "myBinder", "Lcom/tpln/dailystory/serivce/PlayStoryMP3Service$MyBinder;", "Lcom/tpln/dailystory/serivce/PlayStoryMP3Service;", "needUnbind", "nextId", "prevId", "simpleDateFormat", "Ljava/text/SimpleDateFormat;", "transferProvider", "Lcom/tpln/dailystory/provider/TransferSkipProvider;", "getTransferProvider", "()Lcom/tpln/dailystory/provider/TransferSkipProvider;", "transferProvider$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/tpln/dailystory/viewmodel/StoryViewModel;", "getViewModel", "()Lcom/tpln/dailystory/viewmodel/StoryViewModel;", "viewModel$delegate", "assignViews", "", "bindData", "data", "Lcom/tpln/dailystory/model/StoryInfoModel;", "bindTextData", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "getStory", "getStoryWithText", "initArgus", "initData", "initObserve", "initView", "initializeUI", "onActivityResult", "requestCode", "resultCode", "Landroid/content/Intent;", "onBackPressed", "onDestroy", "playStory", "resetPlayer", "selectFavorite", "i", "selectListenOrSee", "selectZanOrCai", "Lcom/tpln/dailystory/model/StoryZanOrCaiModel;", "showError", "showNone", "showWeb", "showWebError", "showWebNone", "toCai", "toFavorite", "toGetNext", "toGetPrev", "toZan", "dailystory_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "每日故事主页", path = "/daily_stories/listen_story_webview")
/* compiled from: ListenStoryWebViewActivity.kt */
public final class ListenStoryWebViewActivity extends UiStateActivity<ActivityStoryListenWebBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final ServiceConnection connection;
    private int currentPosition;
    @NotNull
    private final DownLoadListener downLoadListener;
    @Nullable
    private String educationOpinionID;
    private boolean isBack;
    private boolean isBackPlaying;
    private boolean isLoadError;
    private boolean isPlaying;
    private boolean isPrepared;
    private boolean isRead;
    private int isText;
    @Nullable
    private MyBinder myBinder;
    private boolean needUnbind;
    @Nullable
    private String nextId;
    @Nullable
    private String prevId;
    @Nullable
    private SimpleDateFormat simpleDateFormat;
    @NotNull
    private final Lazy transferProvider$delegate;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(ListenStoryWebViewActivity listenStoryWebViewActivity) {
    }

    public static final /* synthetic */ void access$getStory(ListenStoryWebViewActivity listenStoryWebViewActivity) {
    }

    public static final /* synthetic */ void access$getStoryWithText(ListenStoryWebViewActivity listenStoryWebViewActivity) {
    }

    public static final /* synthetic */ void access$isPrepared(ListenStoryWebViewActivity listenStoryWebViewActivity) {
    }

    public static final /* synthetic */ void access$playStory(ListenStoryWebViewActivity listenStoryWebViewActivity) {
    }

    public static final /* synthetic */ void access$selectListenOrSee(ListenStoryWebViewActivity listenStoryWebViewActivity, int i) {
    }

    public static final /* synthetic */ void access$setBack$p(ListenStoryWebViewActivity listenStoryWebViewActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setBackPlaying$p(ListenStoryWebViewActivity listenStoryWebViewActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setLoadError$p(ListenStoryWebViewActivity listenStoryWebViewActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMyBinder$p(ListenStoryWebViewActivity listenStoryWebViewActivity, MyBinder myBinder) {
    }

    public static final /* synthetic */ void access$setPlaying$p(ListenStoryWebViewActivity listenStoryWebViewActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setPrepared$p(ListenStoryWebViewActivity listenStoryWebViewActivity, boolean z) {
    }

    public static final /* synthetic */ void access$showNone(ListenStoryWebViewActivity listenStoryWebViewActivity) {
    }

    public static final /* synthetic */ void access$showWeb(ListenStoryWebViewActivity listenStoryWebViewActivity) {
    }

    public static final /* synthetic */ void access$showWebError(ListenStoryWebViewActivity listenStoryWebViewActivity) {
    }

    public static final /* synthetic */ void access$showWebNone(ListenStoryWebViewActivity listenStoryWebViewActivity) {
    }

    public static final /* synthetic */ void access$toCai(ListenStoryWebViewActivity listenStoryWebViewActivity) {
    }

    public static final /* synthetic */ void access$toFavorite(ListenStoryWebViewActivity listenStoryWebViewActivity) {
    }

    public static final /* synthetic */ void access$toGetNext(ListenStoryWebViewActivity listenStoryWebViewActivity) {
    }

    public static final /* synthetic */ void access$toGetPrev(ListenStoryWebViewActivity listenStoryWebViewActivity) {
    }

    public static final /* synthetic */ void access$toZan(ListenStoryWebViewActivity listenStoryWebViewActivity) {
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private final void assignViews() {
    }

    /* renamed from: assignViews$lambda-1 */
    private static final boolean m101assignViews$lambda-1(View view) {
        return true;
    }

    public static /* synthetic */ void b(ListenStoryWebViewActivity listenStoryWebViewActivity, Result result) {
    }

    @SuppressLint({"SetTextI18n"})
    private final void bindData(StoryInfoModel storyInfoModel) {
    }

    @SuppressLint({"SetTextI18n"})
    private final void bindTextData(StoryInfoModel storyInfoModel) {
    }

    public static /* synthetic */ void d(ListenStoryWebViewActivity listenStoryWebViewActivity, Result result) {
    }

    public static /* synthetic */ void e(ListenStoryWebViewActivity listenStoryWebViewActivity, Result result) {
    }

    private final void getStory() {
    }

    private final void getStoryWithText() {
    }

    private final TransferSkipProvider getTransferProvider() {
        return null;
    }

    private final StoryViewModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-4 */
    private static final void m102initObserve$lambda-4(ListenStoryWebViewActivity listenStoryWebViewActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-6 */
    private static final void m103initObserve$lambda-6(ListenStoryWebViewActivity listenStoryWebViewActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-8 */
    private static final void m104initObserve$lambda-8(ListenStoryWebViewActivity listenStoryWebViewActivity, Result result) {
    }

    private final void initializeUI() {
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
    private final void isPrepared() {
        /*
        r10 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dailystory.activity.ListenStoryWebViewActivity.isPrepared():void");
    }

    private final void playStory() {
    }

    private final void resetPlayer() {
    }

    private final void selectFavorite(int i) {
    }

    private final void selectListenOrSee(int i) {
    }

    private final void selectZanOrCai(int i, StoryZanOrCaiModel storyZanOrCaiModel) {
    }

    private final void showError() {
    }

    private final void showNone() {
    }

    private final void showWeb() {
    }

    /* renamed from: showWeb$lambda-2 */
    private static final void m105showWeb$lambda-2(ListenStoryWebViewActivity listenStoryWebViewActivity) {
    }

    private final void showWebError() {
    }

    private final void showWebNone() {
    }

    private final void toCai() {
    }

    private final void toFavorite() {
    }

    private final void toGetNext() {
    }

    private final void toGetPrev() {
    }

    private final void toZan() {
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
    public final DownLoadListener getDownLoadListener() {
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

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
    }

    public void onBackPressed() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dailystory.activity.ListenStoryWebViewActivity.onDestroy():void");
    }
}