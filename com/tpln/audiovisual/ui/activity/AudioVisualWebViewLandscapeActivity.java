package com.tpln.audiovisual.ui.activity;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.WebView;
import com.tpln.audiovisual.ui.dialog.VolumeDialog;
import com.tpln.audiovisual.ui.utils.VolumeChangeUtil;
import com.tpln.core.router.provider.BookAssistProvider;
import com.tpln.core.router.provider.EyeProtectionProvider;
import com.tpln.core.utils.net.NetChangeWatcher;
import com.tpln.mvvm.activity.StateBarLessActivity;
import com.tpln.webview.HomeKeyReceiver;
import com.tpln.webview.TPWebView;
import com.tpln.webview.builder.GameStatus;
import com.tpln.webview.builder.WebSetting;
import com.tpln.webview.builder.WebType;
import com.tpln.webview.databinding.ActivityWebviewShowBinding;
import com.tpln.webview.listener.ExtraWebViewListener;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u000e\u00100\u001a\u0002012\u0006\u00102\u001a\u000203J\u0012\u00100\u001a\u0002012\b\u00104\u001a\u0004\u0018\u00010\u0015H\u0016J\u001c\u00100\u001a\u0002012\b\u00104\u001a\u0004\u0018\u00010\u00152\b\u00105\u001a\u0004\u0018\u00010\u0015H\u0016J\u0014\u00106\u001a\u0004\u0018\u00010\u00152\b\u00104\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u00107\u001a\u000201H\u0017J\b\u00108\u001a\u000201H\u0016J\b\u00109\u001a\u000201H\u0002J\b\u0010:\u001a\u000201H\u0016J\b\u0010;\u001a\u000201H\u0002J\b\u0010<\u001a\u00020\u0012H\u0016J\b\u0010=\u001a\u00020\u0012H\u0016J\b\u0010>\u001a\u00020?H\u0016J\b\u0010@\u001a\u000201H\u0016J\b\u0010A\u001a\u000201H\u0016J\b\u0010B\u001a\u000201H\u0016J\b\u0010C\u001a\u000201H\u0002J\b\u0010D\u001a\u000201H\u0016J\u0006\u0010E\u001a\u000201J\u0010\u0010\n\u001a\u0002012\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010F\u001a\u0002012\b\u0010G\u001a\u0004\u0018\u00010HH\u0014J\b\u0010I\u001a\u000201H\u0014J\u001a\u0010J\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\u00122\b\u0010L\u001a\u0004\u0018\u00010MH\u0016J\u0010\u0010N\u001a\u0002012\u0006\u0010O\u001a\u00020\u0015H\u0016J\u0012\u0010P\u001a\u0002012\b\u0010Q\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010R\u001a\u0002012\b\u0010Q\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010S\u001a\u0002012\b\u0010Q\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010T\u001a\u000201H\u0014J\b\u0010U\u001a\u000201H\u0014J\b\u0010V\u001a\u000201H\u0014J\b\u0010W\u001a\u000201H\u0014J\u0010\u0010X\u001a\u0002012\u0006\u0010Y\u001a\u00020\u000bH\u0016J\b\u0010Z\u001a\u000201H\u0002J\b\u0010[\u001a\u000201H\u0002J\b\u0010\\\u001a\u000201H\u0002J\b\u0010]\u001a\u000201H\u0016J\b\u0010^\u001a\u000201H\u0002J\u0010\u0010_\u001a\u0002012\u0006\u0010`\u001a\u00020\u000bH\u0016J\u001c\u0010a\u001a\u00020\u000b2\b\u0010b\u001a\u0004\u0018\u00010c2\b\u0010Q\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010d\u001a\u000201H\u0002J\b\u0010e\u001a\u000201H\u0002J \u0010f\u001a\u0002012\u0006\u0010g\u001a\u00020\u00152\u0006\u0010h\u001a\u00020\u00122\u0006\u0010i\u001a\u00020\u0015H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R*\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0014j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015`\u0016X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u001aX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010*\u001a\u00020+8BX\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b,\u0010-¨\u0006j"}, d2 = {"Lcom/tpln/audiovisual/ui/activity/AudioVisualWebViewLandscapeActivity;", "Lcom/tpln/mvvm/activity/StateBarLessActivity;", "Lcom/tpln/webview/databinding/ActivityWebviewShowBinding;", "Lme/jessyan/autosize/internal/CancelAdapt;", "Lcom/tpln/webview/listener/ExtraWebViewListener;", "()V", "bookAssist", "Lcom/tpln/core/router/provider/BookAssistProvider;", "eyeProtection", "Lcom/tpln/core/router/provider/EyeProtectionProvider;", "isCanClose", "", "isClose", "isInitOk", "isShowErrorUrl", "mEbookUploadInfoJob", "Lkotlinx/coroutines/Job;", "mGameStatus", "", "mHeaders", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "mHomeKeyReceiver", "Lcom/tpln/webview/HomeKeyReceiver;", "mNextPageReceiver", "Landroid/content/BroadcastReceiver;", "mPlannerReceiver", "mVolumeChangeUtil", "Lcom/tpln/audiovisual/ui/utils/VolumeChangeUtil;", "mVolumeDialog", "Lcom/tpln/audiovisual/ui/dialog/VolumeDialog;", "mWebSetting", "Lcom/tpln/webview/builder/WebSetting;", "mWebType", "Lcom/tpln/webview/builder/WebType;", "mbackEnable", "netChangeWatcher", "Lcom/tpln/core/utils/net/NetChangeWatcher;", "receiver", "scope", "Lkotlinx/coroutines/CoroutineScope;", "tpWebView", "Lcom/tpln/webview/TPWebView;", "getTpWebView", "()Lcom/tpln/webview/TPWebView;", "tpWebView$delegate", "Lkotlin/Lazy;", "callJSMethod", "", "gameStatus", "Lcom/tpln/webview/builder/GameStatus;", "method", "params", "callJSMethodForValue", "closeWin", "connectError", "ebookBack", "finish", "finishSkipOrientation", "getGameStatus", "getLayoutId", "getStaySeconds", "", "initArgus", "initData", "initObserve", "initSysHomeListener", "initView", "initVolumeListener", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onOpenRace", "gameUrl", "onPageLoadErrorPage", "url", "onPageLoadFinished", "onPageStarted", "onPause", "onResume", "onStart", "onStop", "onWindowFocusChanged", "hasFocus", "registPlannerReceiver", "registPluginLoadReceiver", "registerNextPageReceiver", "returnAchievement", "sendEbookUploadInfoBroadcast", "setBackEnable", "enable", "shouldOverrideUrlLoading", "webView", "Landroid/webkit/WebView;", "showExitDialog", "showGameExitDialog", "showTranslateDialog", "paramBookId", "paramTranslateType", "paramContent", "audiovisual_englishDebug"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: AudioVisualWebViewLandscapeActivity.kt */
public class AudioVisualWebViewLandscapeActivity extends StateBarLessActivity<ActivityWebviewShowBinding> implements CancelAdapt, ExtraWebViewListener {
    @Nullable
    private BookAssistProvider bookAssist;
    @Nullable
    private EyeProtectionProvider eyeProtection;
    private boolean isCanClose;
    private boolean isClose;
    private boolean isInitOk;
    private boolean isShowErrorUrl;
    @Nullable
    private Job mEbookUploadInfoJob;
    private int mGameStatus;
    @NotNull
    private HashMap<String, String> mHeaders;
    @Nullable
    private HomeKeyReceiver mHomeKeyReceiver;
    @NotNull
    private final BroadcastReceiver mNextPageReceiver;
    @NotNull
    private final BroadcastReceiver mPlannerReceiver;
    @Nullable
    private VolumeChangeUtil mVolumeChangeUtil;
    @Nullable
    private VolumeDialog mVolumeDialog;
    @Nullable
    private WebSetting mWebSetting;
    @NotNull
    private WebType mWebType;
    private boolean mbackEnable;
    @NotNull
    private final NetChangeWatcher netChangeWatcher;
    @NotNull
    private final BroadcastReceiver receiver;
    @NotNull
    private final CoroutineScope scope;
    @NotNull
    private final Lazy tpWebView$delegate;

    public static final /* synthetic */ void access$finish$s1195765450(AudioVisualWebViewLandscapeActivity audioVisualWebViewLandscapeActivity) {
    }

    public static final /* synthetic */ void access$finishSkipOrientation(AudioVisualWebViewLandscapeActivity audioVisualWebViewLandscapeActivity) {
    }

    public static final /* synthetic */ void access$sendEbookUploadInfoBroadcast(AudioVisualWebViewLandscapeActivity audioVisualWebViewLandscapeActivity) {
    }

    public static final /* synthetic */ void access$setMHomeKeyReceiver$p(AudioVisualWebViewLandscapeActivity audioVisualWebViewLandscapeActivity, HomeKeyReceiver homeKeyReceiver) {
    }

    private final void ebookBack() {
    }

    private final void finishSkipOrientation() {
    }

    private final TPWebView getTpWebView() {
        return null;
    }

    private final void initSysHomeListener() {
    }

    private final void registPlannerReceiver() {
    }

    private final void registPluginLoadReceiver() {
    }

    private final void registerNextPageReceiver() {
    }

    private final void sendEbookUploadInfoBroadcast() {
    }

    private final void showExitDialog() {
    }

    private final void showGameExitDialog() {
    }

    public final void callJSMethod(@NotNull GameStatus gameStatus) {
    }

    public void callJSMethod(@Nullable String str) {
    }

    public void callJSMethod(@Nullable String str, @Nullable String str2) {
    }

    @Nullable
    public String callJSMethodForValue(@Nullable String str) {
        return null;
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public void closeWin() {
    }

    public void connectError() {
    }

    public void finish() {
    }

    public int getGameStatus() {
        return 0;
    }

    public int getLayoutId() {
        return 0;
    }

    public long getStaySeconds() {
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

    public final void initVolumeListener() {
    }

    public void isCanClose(boolean z) {
    }

    protected void onCreate(@Nullable Bundle bundle) {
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
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.audiovisual.ui.activity.AudioVisualWebViewLandscapeActivity.onDestroy():void");
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    public void onOpenRace(@NotNull String str) {
    }

    public void onPageLoadErrorPage(@Nullable String str) {
    }

    public void onPageLoadFinished(@Nullable String str) {
    }

    public void onPageStarted(@Nullable String str) {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    protected void onStart() {
    }

    protected void onStop() {
    }

    public void onWindowFocusChanged(boolean z) {
    }

    public void returnAchievement() {
    }

    public void setBackEnable(boolean z) {
    }

    public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable String str) {
        return false;
    }

    public void showTranslateDialog(@NotNull String str, int i, @NotNull String str2) {
    }
}