package com.readapp.its.activity;

import android.annotation.SuppressLint;
import android.media.AudioManager;
import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnClickListener;
import com.readapp.its.fragment.MediaSetFragment;
import com.readapp.its.helper.upload.UploadParams;
import com.readapp.its.model.ItsGetAuthMode;
import com.readapp.its.model.PaperAction;
import com.readapp.its.receiver.EngBroadcastReceiver;
import com.readapp.its.viewmodel.ItsViewModel;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.refactor.databinding.ActivityExamDetailBinding;
import com.tpln.view.dialog.LoadingDialog;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*  JADX ERROR: IndexOutOfBoundsException in pass: ClassModifier
    java.lang.IndexOutOfBoundsException: Index: 0
    	at java.util.Collections$EmptyList.get(Collections.java:4511)
    	at jadx.core.dex.nodes.InsnNode.getArg(Unknown Source:2)
    	at jadx.core.dex.visitors.ClassModifier.removeBridgeMethod(Unknown Source:30)
    	at jadx.core.dex.visitors.ClassModifier.removeSyntheticMethods(Unknown Source:18)
    	at jadx.core.dex.visitors.ClassModifier.visit(Unknown Source:88)
    	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:0)
    	at jadx.core.ProcessClass.process(Unknown Source:54)
    	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
    	at jadx.core.ProcessClass.process(Unknown Source:68)
    	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
    	at jadx.api.JavaClass.decompile(Unknown Source:19)
    */
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u0017H\u0002J\b\u0010:\u001a\u00020;H\u0016J\b\u0010<\u001a\u000208H\u0002J\b\u0010=\u001a\u000208H\u0002J\b\u0010>\u001a\u000208H\u0002J\u0010\u0010?\u001a\u0002082\u0006\u0010@\u001a\u00020-H\u0002J\b\u0010A\u001a\u000208H\u0002J\u0010\u0010B\u001a\u0002082\u0006\u0010@\u001a\u00020-H\u0002J\u0010\u0010C\u001a\u0002082\u0006\u0010@\u001a\u00020-H\u0002J\b\u0010D\u001a\u000208H\u0002J\b\u0010E\u001a\u000208H\u0002J\u0010\u0010F\u001a\u0002082\u0006\u0010@\u001a\u00020-H\u0002J\u0010\u0010G\u001a\u0002082\u0006\u0010@\u001a\u00020-H\u0002J\u0010\u0010H\u001a\u0002082\u0006\u0010@\u001a\u00020-H\u0002J\u0010\u0010I\u001a\u0002082\u0006\u0010@\u001a\u00020-H\u0002J\b\u0010J\u001a\u000208H\u0002J\u0006\u0010K\u001a\u00020\u0005J\b\u0010L\u001a\u00020\u0005H\u0016J\b\u0010M\u001a\u000208H\u0002J\b\u0010N\u001a\u000208H\u0002J\b\u0010O\u001a\u000208H\u0016J\b\u0010P\u001a\u000208H\u0016J\b\u0010Q\u001a\u000208H\u0016J\b\u0010R\u001a\u000208H\u0016J\b\u0010S\u001a\u00020\u0017H\u0016J\u0010\u0010T\u001a\u0002082\u0006\u0010U\u001a\u00020VH\u0003J\u0016\u0010W\u001a\u0002082\f\u0010X\u001a\b\u0012\u0004\u0012\u00020-0 H\u0002J\u0010\u0010Y\u001a\u0002082\u0006\u0010U\u001a\u00020VH\u0002J\b\u0010Z\u001a\u000208H\u0014J\u001a\u0010[\u001a\u00020\u00172\u0006\u0010\\\u001a\u00020\u00052\b\u0010]\u001a\u0004\u0018\u00010^H\u0016J\b\u0010_\u001a\u000208H\u0014J\b\u0010`\u001a\u000208H\u0014J\b\u0010a\u001a\u000208H\u0002J\u0006\u0010b\u001a\u000208J\b\u0010c\u001a\u000208H\u0002J\u0010\u0010d\u001a\u0002082\u0006\u0010e\u001a\u00020\u0015H\u0002J\b\u0010f\u001a\u000208H\u0002J\b\u0010g\u001a\u000208H\u0002J\u0014\u0010h\u001a\u0002082\n\u0010i\u001a\u0006\u0012\u0002\b\u00030jH\u0003J\b\u0010k\u001a\u000208H\u0002J\u0010\u0010l\u001a\u0002082\u0006\u0010m\u001a\u00020!H\u0002J\b\u0010n\u001a\u000208H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005XD¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005XD¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005XD¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u000e\u0010\f\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010$\u001a\u00020%8BX\u0002¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\b&\u0010'R\u000e\u0010)\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020-0,X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006o"}, d2 = {"Lcom/readapp/its/activity/ItsExamDetailActivityKt;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/refactor/databinding/ActivityExamDetailBinding;", "()V", "ACTION_TYPE_CURRENT", "", "getACTION_TYPE_CURRENT", "()I", "ACTION_TYPE_NEXT", "getACTION_TYPE_NEXT", "ACTION_TYPE_PREVIOUS", "getACTION_TYPE_PREVIOUS", "NET_RECORD", "TYPE_DO_EXAM_NO", "TYPE_DO_EXAM_RESULT", "TYPE_DO_EXAM_YES", "actionType", "audioManager", "Landroid/media/AudioManager;", "doExamType", "hearSpeakID", "", "isReordAnim", "", "isUploadFinish", "itsModel", "Lcom/readapp/its/viewmodel/ItsViewModel;", "getItsModel", "()Lcom/readapp/its/viewmodel/ItsViewModel;", "itsModel$delegate", "Lkotlin/Lazy;", "listUpload", "", "Lcom/readapp/its/helper/upload/UploadParams;", "listener", "Landroid/view/View$OnClickListener;", "loadingDialog", "Lcom/tpln/view/dialog/LoadingDialog;", "getLoadingDialog", "()Lcom/tpln/view/dialog/LoadingDialog;", "loadingDialog$delegate", "mCurrentWhat", "mIsResetTest", "mapCache", "", "Lcom/readapp/its/model/PaperAction;", "mediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "mediaSetFragment", "Lcom/readapp/its/fragment/MediaSetFragment;", "pageType", "position", "receiver", "Lcom/readapp/its/receiver/EngBroadcastReceiver;", "recordPosition", "answerResult", "", "isUpload", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "checkPermissions", "doContinue", "doUploadResult", "excuteAudio", "paperAction", "excuteScript", "excuteVideo", "excuteWait", "excuteWeb", "executePaperAction", "executePratise", "executeRecord", "executeRecordInt", "executeRecordStart", "exit", "getDuration", "getLayoutId", "hideMediaSet", "init", "initArgus", "initData", "initObserve", "initView", "isShowProtection", "kongzhi", "v", "Landroid/view/View;", "loadAll", "msg", "mediaPlayController", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onPause", "onResume", "registerTransactionObserver", "release", "requestupload", "showBackDialog", "content", "showMediaSet", "showNetErrorDialog", "synActionCountTimer", "arrayList", "Ljava/util/ArrayList;", "synActionCountTimerFinish", "synActionRecordFinish", "uploadParams", "unRegisterTransactionObserver", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: ItsExamDetailActivityKt.kt */
public final class ItsExamDetailActivityKt extends UiStateActivity<ActivityExamDetailBinding> {
    private final int ACTION_TYPE_CURRENT;
    private final int ACTION_TYPE_NEXT;
    private final int ACTION_TYPE_PREVIOUS;
    private final int NET_RECORD;
    private final int TYPE_DO_EXAM_NO;
    private final int TYPE_DO_EXAM_RESULT;
    private final int TYPE_DO_EXAM_YES;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private int actionType;
    @Nullable
    private AudioManager audioManager;
    private int doExamType;
    @Nullable
    private String hearSpeakID;
    private boolean isReordAnim;
    private boolean isUploadFinish;
    @NotNull
    private final Lazy itsModel$delegate;
    @NotNull
    private final List<UploadParams> listUpload;
    @NotNull
    private final OnClickListener listener;
    @NotNull
    private final Lazy loadingDialog$delegate;
    private int mCurrentWhat;
    private boolean mIsResetTest;
    @NotNull
    private Map<Integer, PaperAction> mapCache;
    @Nullable
    private MediaPlayerUtil mediaPlayerUtil;
    @Nullable
    private MediaSetFragment mediaSetFragment;
    private int pageType;
    private int position;
    @Nullable
    private EngBroadcastReceiver receiver;
    private int recordPosition;

    public static /* synthetic */ void a(ItsExamDetailActivityKt itsExamDetailActivityKt, ItsGetAuthMode itsGetAuthMode) {
    }

    public static final /* synthetic */ void access$answerResult(ItsExamDetailActivityKt itsExamDetailActivityKt, boolean z) {
    }

    public static final /* synthetic */ void access$doContinue(ItsExamDetailActivityKt itsExamDetailActivityKt) {
    }

    public static final /* synthetic */ void access$requestupload(ItsExamDetailActivityKt itsExamDetailActivityKt) {
    }

    public static final /* synthetic */ void access$setReordAnim$p(ItsExamDetailActivityKt itsExamDetailActivityKt, boolean z) {
    }

    public static final /* synthetic */ void access$setUploadFinish$p(ItsExamDetailActivityKt itsExamDetailActivityKt, boolean z) {
    }

    public static final /* synthetic */ void access$showNetErrorDialog(ItsExamDetailActivityKt itsExamDetailActivityKt) {
    }

    public static final /* synthetic */ void access$synActionCountTimer(ItsExamDetailActivityKt itsExamDetailActivityKt, ArrayList arrayList) {
    }

    public static final /* synthetic */ void access$synActionCountTimerFinish(ItsExamDetailActivityKt itsExamDetailActivityKt) {
    }

    public static final /* synthetic */ void access$synActionRecordFinish(ItsExamDetailActivityKt itsExamDetailActivityKt, UploadParams uploadParams) {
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
    private final void answerResult(boolean r9) throws java.lang.Exception {
        /*
        r8 = this;
        return;	 Catch:{ Exception -> 0x00ee }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.readapp.its.activity.ItsExamDetailActivityKt.answerResult(boolean):void");
    }

    public static /* synthetic */ String b(String str) {
        return;
    }

    public static /* synthetic */ void c(ItsExamDetailActivityKt itsExamDetailActivityKt, View view) {
    }

    private final void checkPermissions() {
    }

    public static /* synthetic */ void d(ActivityExamDetailBinding activityExamDetailBinding, PaperAction paperAction, ItsExamDetailActivityKt itsExamDetailActivityKt) {
    }

    private final void doContinue() throws Exception {
    }

    private final void doUploadResult() {
    }

    public static /* synthetic */ void e(ItsExamDetailActivityKt itsExamDetailActivityKt, List list) {
    }

    private final void excuteAudio(PaperAction paperAction) {
    }

    /* renamed from: excuteAudio$lambda-24$lambda-23 */
    private static final void m0excuteAudio$lambda-24$lambda-23(ItsExamDetailActivityKt itsExamDetailActivityKt, PaperAction paperAction) {
    }

    private final void excuteScript() {
    }

    private final void excuteVideo(PaperAction paperAction) {
    }

    /* renamed from: excuteVideo$lambda-21$lambda-20 */
    private static final void m1excuteVideo$lambda-21$lambda-20(ActivityExamDetailBinding activityExamDetailBinding) {
    }

    private final void excuteWait(PaperAction paperAction) {
    }

    private final void excuteWeb() {
    }

    private final void executePaperAction() {
    }

    private final void executePratise(PaperAction paperAction) {
    }

    private final void executeRecord(PaperAction paperAction) {
    }

    /* renamed from: executeRecord$lambda-28$lambda-27 */
    private static final void m2executeRecord$lambda-28$lambda-27(ActivityExamDetailBinding activityExamDetailBinding, PaperAction paperAction, ItsExamDetailActivityKt itsExamDetailActivityKt) {
    }

    private final void executeRecordInt(PaperAction paperAction) {
    }

    private final void executeRecordStart(PaperAction paperAction) {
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
    private final void exit() {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.readapp.its.activity.ItsExamDetailActivityKt.exit():void");
    }

    public static /* synthetic */ void f(ItsExamDetailActivityKt itsExamDetailActivityKt, PaperAction paperAction) {
    }

    public static /* synthetic */ void g(ActivityExamDetailBinding activityExamDetailBinding) {
    }

    private final ItsViewModel getItsModel() {
        return null;
    }

    private final LoadingDialog getLoadingDialog() {
        return null;
    }

    public static /* synthetic */ void h(ActivityExamDetailBinding activityExamDetailBinding, PaperAction paperAction, ItsExamDetailActivityKt itsExamDetailActivityKt) {
    }

    private final void hideMediaSet() {
    }

    public static /* synthetic */ void i(ItsExamDetailActivityKt itsExamDetailActivityKt) {
    }

    private final void init() {
    }

    /* renamed from: init$lambda-1 */
    private static final void m3init$lambda-1(ItsExamDetailActivityKt itsExamDetailActivityKt) {
    }

    /* renamed from: init$lambda-1$lambda-0 */
    private static final void m4init$lambda-1$lambda-0(ItsExamDetailActivityKt itsExamDetailActivityKt, List list) {
    }

    /* renamed from: initObserve$lambda-31 */
    private static final void m5initObserve$lambda-31(ItsExamDetailActivityKt itsExamDetailActivityKt, ItsGetAuthMode itsGetAuthMode) {
    }

    /* renamed from: initView$lambda-5$lambda-4$lambda-3 */
    private static final void m6initView$lambda-5$lambda-4$lambda-3(ActivityExamDetailBinding activityExamDetailBinding, PaperAction paperAction, ItsExamDetailActivityKt itsExamDetailActivityKt) {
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
    @android.annotation.SuppressLint({"SetTextI18n"})
    private final void kongzhi(android.view.View r13) {
        /*
        r12 = this;
        return;	 Catch:{ Exception -> 0x015e }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.readapp.its.activity.ItsExamDetailActivityKt.kongzhi(android.view.View):void");
    }

    /* renamed from: kongzhi$lambda-10$lambda-9 */
    private static final void m7kongzhi$lambda-10$lambda-9(String str) {
    }

    @SensorsDataInstrumented
    /* renamed from: listener$lambda-8 */
    private static final void m8listener$lambda-8(ItsExamDetailActivityKt itsExamDetailActivityKt, View view) {
    }

    private final void loadAll(List<PaperAction> list) {
    }

    private final void mediaPlayController(View view) {
    }

    private final void registerTransactionObserver() {
    }

    private final void requestupload() {
    }

    private final void showBackDialog(String str) {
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
    private final void showMediaSet() {
        /*
        r8 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.readapp.its.activity.ItsExamDetailActivityKt.showMediaSet():void");
    }

    private final void showNetErrorDialog() {
    }

    @SuppressLint({"SetTextI18n"})
    private final void synActionCountTimer(ArrayList<?> arrayList) {
    }

    private final void synActionCountTimerFinish() {
    }

    private final void synActionRecordFinish(UploadParams uploadParams) {
    }

    private final void unRegisterTransactionObserver() {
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

    public final int getACTION_TYPE_CURRENT() {
        return 0;
    }

    public final int getACTION_TYPE_NEXT() {
        return 0;
    }

    public final int getACTION_TYPE_PREVIOUS() {
        return 0;
    }

    public final int getDuration() {
        return 0;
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
    public void initView() {
        /*
        r11 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.readapp.its.activity.ItsExamDetailActivityKt.initView():void");
    }

    public boolean isShowProtection() {
        return false;
    }

    protected void onDestroy() {
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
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
    protected void onPause() {
        /*
        r7 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.readapp.its.activity.ItsExamDetailActivityKt.onPause():void");
    }

    protected void onResume() {
    }

    public final void release() {
    }
}