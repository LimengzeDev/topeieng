package com.tope365.readapp.maincomponent.ui.activity;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.res.Configuration;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.Window;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.widget.BaseDialog;
import com.readapp.basecommon.widget.DialogInterface;
import com.readapp.basecommon.widget.webview.MyWebChromeClient;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.componentservice.login.LoginService;
import com.tpln.webview.TPWebView;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002:\u0001=B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\"H\u0016J\b\u0010$\u001a\u00020\"H\u0016J\b\u0010%\u001a\u00020\"H\u0003J\b\u0010&\u001a\u00020\"H\u0016J\u0010\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020\"H\u0014J\u0018\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020/H\u0016J\u0010\u00100\u001a\u00020\"2\u0006\u00101\u001a\u000202H\u0016J\b\u00103\u001a\u00020\"H\u0014J\b\u00104\u001a\u00020\"H\u0014J\b\u00105\u001a\u00020\"H\u0014J\b\u00106\u001a\u00020\"H\u0003J\b\u00107\u001a\u00020\"H\u0016J\b\u00108\u001a\u00020\"H\u0002J\b\u00109\u001a\u00020,H\u0016J\b\u0010:\u001a\u00020\u0007H\u0016J\b\u0010;\u001a\u00020\u0005H\u0016J\b\u0010<\u001a\u00020\"H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u00020\u0019X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/tope365/readapp/maincomponent/ui/activity/HighGrammarGameActivity;", "Lcom/tope365/mvc/activity/BaseMvcActivity;", "Landroid/view/View$OnClickListener;", "()V", "GAME_STATUS", "", "TAG", "", "kotlin.jvm.PlatformType", "loginService", "Lcom/tope365/readapp/componentservice/login/LoginService;", "mGameUrl", "mHandler", "Landroid/os/Handler;", "mModuleCode", "mName", "mPbLoading", "Landroid/widget/ProgressBar;", "mPlannerReceiver", "Landroid/content/BroadcastReceiver;", "mServiceId", "mVersion", "mWebView", "Lcom/tpln/webview/TPWebView;", "mWebViewClient", "Landroid/webkit/WebViewClient;", "getMWebViewClient", "()Landroid/webkit/WebViewClient;", "mZipUrl", "netTypeChangeDialog", "Lcom/readapp/basecommon/widget/BaseDialog;", "source", "stepId", "connectErrorDialog", "", "initBefore", "initView", "initWebView", "initdata", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "onKeyDown", "", "keyCode", "event", "Landroid/view/KeyEvent;", "onOptionsMenuClosed", "menu", "Landroid/view/Menu;", "onResume", "onStop", "onUserLeaveHint", "portraitScreen", "reflash", "registPlannerReceiver", "setHasWL", "setTag", "setXMLView", "showExitDialog", "ProgressWebChromeClient", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "语法训练游戏界面", path = "/maincomponent/grammargameplay")
/* compiled from: HighGrammarGameActivity.kt */
public class HighGrammarGameActivity extends BaseMvcActivity implements OnClickListener {
    private int GAME_STATUS;
    private final String TAG;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Autowired(name = "/loginservice/login")
    @Nullable
    @JvmField
    public LoginService loginService;
    @NotNull
    private String mGameUrl;
    @NotNull
    private final Handler mHandler;
    @Nullable
    private String mModuleCode;
    @Nullable
    private String mName;
    @Nullable
    private ProgressBar mPbLoading;
    @NotNull
    private final BroadcastReceiver mPlannerReceiver;
    @NotNull
    private String mServiceId;
    @Nullable
    private String mVersion;
    @Nullable
    private TPWebView mWebView;
    @NotNull
    private final WebViewClient mWebViewClient;
    @Nullable
    private String mZipUrl;
    @Nullable
    private BaseDialog netTypeChangeDialog;
    @Nullable
    private String source;
    @Nullable
    private String stepId;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0016¨\u0006\u000e"}, d2 = {"Lcom/tope365/readapp/maincomponent/ui/activity/HighGrammarGameActivity$ProgressWebChromeClient;", "Lcom/readapp/basecommon/widget/webview/MyWebChromeClient;", "(Lcom/tope365/readapp/maincomponent/ui/activity/HighGrammarGameActivity;)V", "onConsoleMessage", "", "message", "", "lineNumber", "", "sourceID", "onProgressChanged", "view", "Landroid/webkit/WebView;", "newProgress", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: HighGrammarGameActivity.kt */
    private final class ProgressWebChromeClient extends MyWebChromeClient {
        final /* synthetic */ HighGrammarGameActivity this$0;

        public ProgressWebChromeClient(HighGrammarGameActivity highGrammarGameActivity) {
        }

        public void onConsoleMessage(@Nullable String str, int i, @Nullable String str2) {
        }

        public void onProgressChanged(@NotNull WebView webView, int i) {
        }
    }

    public static final /* synthetic */ void access$connectErrorDialog(HighGrammarGameActivity highGrammarGameActivity) {
    }

    public static final /* synthetic */ void access$portraitScreen(HighGrammarGameActivity highGrammarGameActivity) {
    }

    public static final /* synthetic */ void access$setGAME_STATUS$p(HighGrammarGameActivity highGrammarGameActivity, int i) {
    }

    private final void connectErrorDialog() {
    }

    /* renamed from: connectErrorDialog$lambda-10 */
    private static final void m18connectErrorDialog$lambda-10(HighGrammarGameActivity highGrammarGameActivity) {
    }

    /* renamed from: connectErrorDialog$lambda-10$lambda-8 */
    private static final void m19connectErrorDialog$lambda-10$lambda-8(HighGrammarGameActivity highGrammarGameActivity, Object obj, DialogInterface dialogInterface) {
    }

    /* renamed from: connectErrorDialog$lambda-10$lambda-9 */
    private static final void m20connectErrorDialog$lambda-10$lambda-9(HighGrammarGameActivity highGrammarGameActivity, Object obj, DialogInterface dialogInterface) {
    }

    @SuppressLint({"JavascriptInterface", "SetJavaScriptEnabled"})
    private final void initWebView() {
    }

    public static /* synthetic */ void j(HighGrammarGameActivity highGrammarGameActivity, Dialog dialog, Window window, View view) {
    }

    public static /* synthetic */ void k(HighGrammarGameActivity highGrammarGameActivity, Object obj, DialogInterface dialogInterface) {
    }

    public static /* synthetic */ void l(HighGrammarGameActivity highGrammarGameActivity, Dialog dialog, View view) {
    }

    public static /* synthetic */ void m(HighGrammarGameActivity highGrammarGameActivity, Dialog dialog, Window window, View view) {
    }

    public static /* synthetic */ void n(HighGrammarGameActivity highGrammarGameActivity, Object obj, DialogInterface dialogInterface) {
    }

    public static /* synthetic */ void o(HighGrammarGameActivity highGrammarGameActivity) {
    }

    /* renamed from: onConfigurationChanged$lambda-11 */
    private static final void m21onConfigurationChanged$lambda-11(HighGrammarGameActivity highGrammarGameActivity) {
    }

    public static /* synthetic */ void p(HighGrammarGameActivity highGrammarGameActivity) {
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private final void portraitScreen() {
    }

    public static /* synthetic */ void q(HighGrammarGameActivity highGrammarGameActivity) {
    }

    private final void registPlannerReceiver() {
    }

    private final void showExitDialog() {
    }

    /* renamed from: showExitDialog$lambda-7 */
    private static final void m22showExitDialog$lambda-7(HighGrammarGameActivity highGrammarGameActivity) {
    }

    /* renamed from: showExitDialog$lambda-7$lambda-4 */
    private static final void m23showExitDialog$lambda-7$lambda-4(HighGrammarGameActivity highGrammarGameActivity, Dialog dialog, View view) {
    }

    /* renamed from: showExitDialog$lambda-7$lambda-5 */
    private static final void m24showExitDialog$lambda-7$lambda-5(HighGrammarGameActivity highGrammarGameActivity, Dialog dialog, Window window, View view) {
    }

    /* renamed from: showExitDialog$lambda-7$lambda-6 */
    private static final void m25showExitDialog$lambda-7$lambda-6(HighGrammarGameActivity highGrammarGameActivity, Dialog dialog, Window window, View view) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @NotNull
    protected final WebViewClient getMWebViewClient() {
        return null;
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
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
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.HighGrammarGameActivity.onDestroy():void");
    }

    public boolean onKeyDown(int i, @NotNull KeyEvent keyEvent) {
        return false;
    }

    public void onOptionsMenuClosed(@NotNull Menu menu) {
    }

    protected void onResume() {
    }

    protected void onStop() {
    }

    protected void onUserLeaveHint() {
    }

    public void reflash() {
    }

    public boolean setHasWL() {
        return false;
    }

    @NotNull
    public String setTag() {
        return null;
    }

    public int setXMLView() {
        return 0;
    }
}