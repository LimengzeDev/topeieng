package com.tpln.tpetp.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.SmartGoHomeService;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.core.utils.PadType;
import com.tpln.core.utils.net.NetChangeWatcher;
import com.tpln.core.utils.tts.TextToSpeechProxy;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.tpetp.databinding.EtpActivityGameWebBinding;
import com.tpln.tpetp.dict.DictProvider;
import com.tpln.tpetp.provider.ETPWebLoadService;
import com.tpln.tpetp.provider.ETPWebLoadService.onLoginListener;
import com.tpln.tpetp.provider.EtpProvider;
import com.tpln.tpetp.utils.ETPVolumeChangeUtil;
import com.tpln.tpetp.view.ETPDialogInterface;
import com.tpln.tpetp.view.ETPWebChromeClient;
import com.tpln.tpetp.view.EtpBaseDialog;
import com.tpln.tpetp.viewmodel.EtpOneViewModel;
import com.tpln.webview.TPWebView;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "ETP游戏页面", path = "/etp/game")
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u0001\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010b\u001a\u00020cH\u0016J\u0006\u0010d\u001a\u00020eJ\b\u0010f\u001a\u00020eH\u0016J\b\u0010g\u001a\u00020\u0005H\u0016J\b\u0010h\u001a\u00020iH\u0004J\b\u0010j\u001a\u00020eH\u0016J\b\u0010k\u001a\u00020eH\u0016J\b\u0010l\u001a\u00020eH\u0016J\b\u0010m\u001a\u00020eH\u0016J\u0006\u0010n\u001a\u00020eJ\b\u0010o\u001a\u00020\u0018H\u0016J\u0012\u0010p\u001a\u00020e2\b\u0010q\u001a\u0004\u0018\u00010rH\u0014J\b\u0010s\u001a\u00020eH\u0014J\u001a\u0010t\u001a\u00020\u00182\u0006\u0010u\u001a\u00020\u00052\b\u0010v\u001a\u0004\u0018\u00010wH\u0016J\b\u0010x\u001a\u00020eH\u0014J\b\u0010y\u001a\u00020eH\u0014J\b\u0010z\u001a\u00020eH\u0014J\u0010\u0010{\u001a\u00020e2\u0006\u0010|\u001a\u00020\u0018H\u0016J\u0006\u0010}\u001a\u00020eJ\u001b\u0010~\u001a\u00020\u00182\t\u0010\u001a\u0005\u0018\u00010\u00012\u0006\u0010Z\u001a\u00020\bH\u0004J\t\u0010\u0001\u001a\u00020eH\u0002J$\u0010\u0001\u001a\u00020e2\u0007\u0010\u0001\u001a\u00020\u00052\u0007\u0010\u0001\u001a\u00020\u00052\u0007\u0010\u0001\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR\u000e\u0010\u0017\u001a\u00020\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u00020 X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u000e¢\u0006\u0002\n\u0000R\u001d\u0010'\u001a\u0004\u0018\u00010(8BX\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b)\u0010*R\u001d\u0010-\u001a\u0004\u0018\u00010.8BX\u0002¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b/\u00100R\u000e\u00102\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u001a\u00103\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u000b\"\u0004\b5\u0010\rR\u001a\u00106\u001a\u000207X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u000e\u0010<\u001a\u00020=X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u001c\u0010A\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u000b\"\u0004\bC\u0010\rR\u001a\u0010D\u001a\u00020EX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001c\u0010J\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010\u000b\"\u0004\bL\u0010\rR\u0010\u0010M\u001a\u0004\u0018\u00010NX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010O\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u000b\"\u0004\bQ\u0010\rR\u000e\u0010R\u001a\u00020SX\u0004¢\u0006\u0002\n\u0000R\u001b\u0010T\u001a\u00020U8BX\u0002¢\u0006\f\n\u0004\bX\u0010,\u001a\u0004\bV\u0010WR\u000e\u0010Y\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Z\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010[\u001a\u00020\\8FX\u0002¢\u0006\f\n\u0004\b_\u0010,\u001a\u0004\b]\u0010^R\u0010\u0010`\u001a\u0004\u0018\u00010aX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0001"}, d2 = {"Lcom/tpln/tpetp/activity/ETPGameWebViewActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/tpetp/databinding/EtpActivityGameWebBinding;", "()V", "ETP_TYPE_ONE", "", "ETP_TYPE_TWO", "KUrl", "", "chapterId", "getChapterId", "()Ljava/lang/String;", "setChapterId", "(Ljava/lang/String;)V", "classId", "dictProvider", "Lcom/tpln/tpetp/dict/DictProvider;", "etpProvider", "Lcom/tpln/tpetp/provider/EtpProvider;", "etp_type", "friendId", "getFriendId", "setFriendId", "hideNext", "", "isGoToHome", "isScreenOff", "isSecurityShow", "isWifi", "loadService", "Lcom/tpln/tpetp/provider/ETPWebLoadService;", "loginListener", "Lcom/tpln/tpetp/provider/ETPWebLoadService$onLoginListener;", "getLoginListener", "()Lcom/tpln/tpetp/provider/ETPWebLoadService$onLoginListener;", "setLoginListener", "(Lcom/tpln/tpetp/provider/ETPWebLoadService$onLoginListener;)V", "mActivity", "Landroid/app/Activity;", "mSmartGoHomeService", "Lcom/tpln/core/router/provider/SmartGoHomeService;", "getMSmartGoHomeService", "()Lcom/tpln/core/router/provider/SmartGoHomeService;", "mSmartGoHomeService$delegate", "Lkotlin/Lazy;", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "getMStatisticService", "()Lcom/tpln/core/router/provider/StatisticService;", "mStatisticService$delegate", "mTimeOutCount", "mtoken", "getMtoken", "setMtoken", "mwebHandler", "Landroid/os/Handler;", "getMwebHandler", "()Landroid/os/Handler;", "setMwebHandler", "(Landroid/os/Handler;)V", "netChangeWatcher", "Lcom/tpln/core/utils/net/NetChangeWatcher;", "netTypeChangeDialog", "Lcom/tpln/tpetp/view/ETPDialogInterface;", "padType", "playerId", "getPlayerId", "setPlayerId", "runnable", "Ljava/lang/Runnable;", "getRunnable", "()Ljava/lang/Runnable;", "setRunnable", "(Ljava/lang/Runnable;)V", "serviceId", "getServiceId", "setServiceId", "soundDialog", "Lcom/tpln/tpetp/view/EtpBaseDialog;", "source", "getSource", "setSource", "textToSpeechProxy", "Lcom/tpln/core/utils/tts/TextToSpeechProxy;", "tpWebView", "Lcom/tpln/webview/TPWebView;", "getTpWebView", "()Lcom/tpln/webview/TPWebView;", "tpWebView$delegate", "type", "url", "viewModel", "Lcom/tpln/tpetp/viewmodel/EtpOneViewModel;", "getViewModel", "()Lcom/tpln/tpetp/viewmodel/EtpOneViewModel;", "viewModel$delegate", "volumeChangeUtil", "Lcom/tpln/tpetp/utils/ETPVolumeChangeUtil;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "connectErrorDialog", "", "finish", "getLayoutId", "getWebViewClient", "Landroid/webkit/WebViewClient;", "initArgus", "initData", "initObserve", "initView", "initVolumeListener", "isShowProtection", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onPause", "onResume", "onStart", "onWindowFocusChanged", "hasFocus", "reflash", "shouldOverrideUrlLoading", "view", "Landroid/webkit/WebView;", "showExitDialog", "showSoundDialog", "etpType", "stringResEtp2", "stringResDefault", "CommonInteraction", "ProgressWebChromeClient", "etp_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: ETPGameWebViewActivity.kt */
public final class ETPGameWebViewActivity extends UiStateActivity<EtpActivityGameWebBinding> {
    private final int ETP_TYPE_ONE;
    private final int ETP_TYPE_TWO;
    @NotNull
    private String KUrl;
    @Nullable
    private String chapterId;
    @Nullable
    private String classId;
    @Autowired
    @Nullable
    @JvmField
    public DictProvider dictProvider;
    @Autowired
    @Nullable
    @JvmField
    public EtpProvider etpProvider;
    private int etp_type;
    @Nullable
    private String friendId;
    private boolean hideNext;
    private boolean isGoToHome;
    private boolean isScreenOff;
    private boolean isSecurityShow;
    private int isWifi;
    @Autowired
    @Nullable
    @JvmField
    public ETPWebLoadService loadService;
    @NotNull
    private onLoginListener loginListener;
    @Nullable
    private Activity mActivity;
    @NotNull
    private final Lazy mSmartGoHomeService$delegate;
    @NotNull
    private final Lazy mStatisticService$delegate;
    private int mTimeOutCount;
    @NotNull
    private String mtoken;
    @NotNull
    private Handler mwebHandler;
    @NotNull
    private final NetChangeWatcher netChangeWatcher;
    @Nullable
    private ETPDialogInterface netTypeChangeDialog;
    @NotNull
    private final String padType;
    @Nullable
    private String playerId;
    @NotNull
    private Runnable runnable;
    @Nullable
    private String serviceId;
    @Nullable
    private EtpBaseDialog soundDialog;
    @Nullable
    private String source;
    @NotNull
    private final TextToSpeechProxy textToSpeechProxy;
    @NotNull
    private final Lazy tpWebView$delegate;
    private int type;
    @Nullable
    private String url;
    @NotNull
    private final Lazy viewModel$delegate;
    @Nullable
    private ETPVolumeChangeUtil volumeChangeUtil;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\t\n\u0002\b\u0005\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0007J\b\u0010\u000b\u001a\u00020\nH\u0007J\b\u0010\f\u001a\u00020\u0004H\u0007J\n\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0007J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0007J\b\u0010\u000f\u001a\u00020\u0004H\u0007J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0007J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0007J\b\u0010\u0014\u001a\u00020\u0013H\u0007J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0007J\u0010\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0004H\u0007J\b\u0010\u0018\u001a\u00020\u0004H\u0007J\b\u0010\u0019\u001a\u00020\u0004H\u0007J\b\u0010\u001a\u001a\u00020\u001bH\u0007J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0007J\u001c\u0010\u001e\u001a\u00020\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\u00132\b\b\u0002\u0010 \u001a\u00020\u001bH\u0007J\b\u0010!\u001a\u00020\u001bH\u0007J\b\u0010\"\u001a\u00020\nH\u0007J\b\u0010#\u001a\u00020\u001bH\u0007J\b\u0010$\u001a\u00020\u0013H\u0007J\u001c\u0010%\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\u00042\b\u0010'\u001a\u0004\u0018\u00010\u0004H\u0007J\b\u0010(\u001a\u00020\u0013H\u0007J\b\u0010)\u001a\u00020\u001bH\u0007J\b\u0010*\u001a\u00020\u0004H\u0007J\u0010\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u0004H\u0007J\u0010\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u0004H\u0007J\b\u0010/\u001a\u00020\nH\u0007J\u0010\u00100\u001a\u00020\n2\u0006\u00101\u001a\u00020\u0004H\u0007J\b\u00102\u001a\u00020\nH\u0007J*\u00103\u001a\u00020\n2\u0006\u00104\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u00042\b\u00107\u001a\u0004\u0018\u00010\u0004H\u0007J\u0018\u00108\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004H\u0007J\b\u00109\u001a\u00020\u001bH\u0007J\b\u0010:\u001a\u00020\u001bH\u0007J\b\u0010;\u001a\u00020\u0004H\u0007J\u001a\u0010<\u001a\u00020\u00042\u0006\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010\u0004H\u0007J\b\u0010@\u001a\u00020\nH\u0007J\b\u0010A\u001a\u00020\nH\u0007J\b\u0010B\u001a\u00020\nH\u0007R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00048G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006C"}, d2 = {"Lcom/tpln/tpetp/activity/ETPGameWebViewActivity$CommonInteraction;", "", "(Lcom/tpln/tpetp/activity/ETPGameWebViewActivity;)V", "sourceType", "", "getSourceType", "()Ljava/lang/String;", "studentID", "getStudentID", "closeWin", "", "connectError", "coutryCode", "getChapterId", "getClassId", "getDeviceType", "getFriendId", "getPlayerId", "getRecommendMode", "", "getRegisterSource", "getServiceId", "getSource", "html", "getToken", "getUserChoiceLanguage", "hideNext", "", "hostToDns", "host", "isCanContinue", "type", "isDone", "isFromRecommend", "isGameOver", "isScreenOff", "isSupportHttpDns", "jSBindTrack", "trackCode", "content", "languageType", "needReturnRecommend", "productPower", "queryClassifyCardWords", "wordsClassifyList", "queryWordTranslate", "targetWord", "relogin", "requestWithDns", "jsonStr", "securePwdDetection", "showReportDialog", "objectID", "sentenceIndex", "status", "sentenceContent", "showWordPhonation", "subError", "switchStatus", "timeZone", "timeZoneConvert", "time", "", "format", "toClose", "toRead", "toRecommend", "etp_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: ETPGameWebViewActivity.kt */
    public final class CommonInteraction {
        final /* synthetic */ ETPGameWebViewActivity this$0;

        public CommonInteraction(ETPGameWebViewActivity eTPGameWebViewActivity) {
        }

        public static /* synthetic */ void a(ETPGameWebViewActivity eTPGameWebViewActivity) {
        }

        public static /* synthetic */ void b(String str, ETPGameWebViewActivity eTPGameWebViewActivity) {
        }

        public static /* synthetic */ void c(ETPGameWebViewActivity eTPGameWebViewActivity) {
        }

        /* renamed from: connectError$lambda-4 */
        private static final void m593connectError$lambda-4(ETPGameWebViewActivity eTPGameWebViewActivity) {
        }

        public static /* synthetic */ void d(ETPGameWebViewActivity eTPGameWebViewActivity) {
        }

        public static /* synthetic */ void e(ETPGameWebViewActivity eTPGameWebViewActivity) {
        }

        /* renamed from: getSource$lambda-1 */
        private static final void m594getSource$lambda-1(String str, ETPGameWebViewActivity eTPGameWebViewActivity) {
        }

        /* renamed from: relogin$lambda-0 */
        private static final void m595relogin$lambda-0(ETPGameWebViewActivity eTPGameWebViewActivity) {
        }

        /* renamed from: toClose$lambda-3 */
        private static final void m596toClose$lambda-3(ETPGameWebViewActivity eTPGameWebViewActivity) {
        }

        /* renamed from: toRead$lambda-2 */
        private static final void m597toRead$lambda-2(ETPGameWebViewActivity eTPGameWebViewActivity) {
        }

        @JavascriptInterface
        public final void closeWin() {
        }

        @JavascriptInterface
        public final void connectError() {
        }

        @JavascriptInterface
        @NotNull
        public final String coutryCode() {
            return null;
        }

        @JavascriptInterface
        @Nullable
        public final String getChapterId() {
            return null;
        }

        @JavascriptInterface
        @Nullable
        public final String getClassId() {
            return null;
        }

        @JavascriptInterface
        @NotNull
        public final String getDeviceType() {
            return null;
        }

        @JavascriptInterface
        @Nullable
        public final String getFriendId() {
            return null;
        }

        @JavascriptInterface
        @Nullable
        public final String getPlayerId() {
            return null;
        }

        @JavascriptInterface
        public final int getRecommendMode() {
            return 0;
        }

        @JavascriptInterface
        public final int getRegisterSource() {
            return 0;
        }

        @JavascriptInterface
        @Nullable
        public final String getServiceId() {
            return null;
        }

        @JavascriptInterface
        public final void getSource(@NotNull String str) {
        }

        @JavascriptInterface
        @Nullable
        public final String getSourceType() {
            return null;
        }

        @JavascriptInterface
        @Nullable
        public final String getStudentID() {
            return null;
        }

        @JavascriptInterface
        @NotNull
        public final String getToken() {
            return null;
        }

        @JavascriptInterface
        @NotNull
        public final String getUserChoiceLanguage() {
            return null;
        }

        @JavascriptInterface
        public final boolean hideNext() {
            return false;
        }

        @JavascriptInterface
        @Nullable
        public final String hostToDns(@NotNull String str) {
            return null;
        }

        @JavascriptInterface
        public final boolean isCanContinue(int i, boolean z) {
            return false;
        }

        @JavascriptInterface
        public final boolean isFromRecommend() {
            return false;
        }

        @JavascriptInterface
        public final void isGameOver() {
        }

        @JavascriptInterface
        public final boolean isScreenOff() {
            return false;
        }

        @JavascriptInterface
        public final int isSupportHttpDns() {
            return 0;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:51)
            	at jadx.core.ProcessClass.process(Unknown Source:54)
            	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
            	at jadx.core.ProcessClass.process(Unknown Source:68)
            	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
            	at jadx.api.JavaClass.decompile(Unknown Source:19)
            */
        @android.webkit.JavascriptInterface
        public final void jSBindTrack(@org.jetbrains.annotations.Nullable java.lang.String r6, @org.jetbrains.annotations.Nullable java.lang.String r7) {
            /*
            r5 = this;
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tpln.tpetp.activity.ETPGameWebViewActivity.CommonInteraction.jSBindTrack(java.lang.String, java.lang.String):void");
        }

        @JavascriptInterface
        public final int languageType() {
            return 0;
        }

        @JavascriptInterface
        public final boolean needReturnRecommend() {
            return false;
        }

        @JavascriptInterface
        @NotNull
        public final String productPower() {
            return null;
        }

        @JavascriptInterface
        @NotNull
        public final String queryClassifyCardWords(@NotNull String str) {
            return null;
        }

        @JavascriptInterface
        public final void queryWordTranslate(@NotNull String str) {
        }

        @JavascriptInterface
        public final void relogin() {
        }

        @JavascriptInterface
        public final void requestWithDns(@NotNull String str) {
        }

        @JavascriptInterface
        public final void securePwdDetection() {
        }

        @JavascriptInterface
        public final void showReportDialog(@NotNull String str, int i, @NotNull String str2, @Nullable String str3) {
        }

        @JavascriptInterface
        public final void showWordPhonation(@NotNull String str, @NotNull String str2) {
        }

        @JavascriptInterface
        public final boolean subError() {
            return false;
        }

        @JavascriptInterface
        public final boolean switchStatus() {
            return false;
        }

        @JavascriptInterface
        @NotNull
        public final String timeZone() {
            return null;
        }

        @JavascriptInterface
        @NotNull
        @SuppressLint({"SimpleDateFormat"})
        public final String timeZoneConvert(long j, @Nullable String str) {
            return null;
        }

        @JavascriptInterface
        public final void toClose() {
        }

        @JavascriptInterface
        public final void toRead() {
        }

        @JavascriptInterface
        public final void toRecommend() {
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/tpln/tpetp/activity/ETPGameWebViewActivity$ProgressWebChromeClient;", "Lcom/tpln/tpetp/view/ETPWebChromeClient;", "context", "Landroid/content/Context;", "(Lcom/tpln/tpetp/activity/ETPGameWebViewActivity;Landroid/content/Context;)V", "onProgressChanged", "", "view", "Landroid/webkit/WebView;", "newProgress", "", "etp_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: ETPGameWebViewActivity.kt */
    public final class ProgressWebChromeClient extends ETPWebChromeClient {
        final /* synthetic */ ETPGameWebViewActivity this$0;

        public ProgressWebChromeClient(@NotNull ETPGameWebViewActivity eTPGameWebViewActivity, Context context) {
        }

        public void onProgressChanged(@NotNull WebView webView, int i) {
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: ETPGameWebViewActivity.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PadType.values().length];
            iArr[PadType.I3.ordinal()] = 1;
            iArr[PadType.I4.ordinal()] = 2;
            iArr[PadType.I5.ordinal()] = 3;
            iArr[PadType.I5NORMAL.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void a(ETPGameWebViewActivity eTPGameWebViewActivity) {
    }

    public static final /* synthetic */ void access$setSecurityShow$p(ETPGameWebViewActivity eTPGameWebViewActivity, boolean z) {
    }

    public static final /* synthetic */ void access$showSoundDialog(ETPGameWebViewActivity eTPGameWebViewActivity, int i, int i2, int i3) {
    }

    public static /* synthetic */ void b(ETPGameWebViewActivity eTPGameWebViewActivity) {
    }

    private final SmartGoHomeService getMSmartGoHomeService() {
        return null;
    }

    private final StatisticService getMStatisticService() {
        return null;
    }

    private final TPWebView getTpWebView() {
        return null;
    }

    /* renamed from: runnable$lambda-0 */
    private static final void m591runnable$lambda-0(ETPGameWebViewActivity eTPGameWebViewActivity) {
    }

    private final void showExitDialog() {
    }

    /* renamed from: showExitDialog$lambda-3 */
    private static final void m592showExitDialog$lambda-3(ETPGameWebViewActivity eTPGameWebViewActivity) {
    }

    private final void showSoundDialog(int i, int i2, int i3) {
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public final void connectErrorDialog() {
    }

    public void finish() {
    }

    @Nullable
    protected final String getChapterId() {
        return null;
    }

    @Nullable
    protected final String getFriendId() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @NotNull
    protected final onLoginListener getLoginListener() {
        return null;
    }

    @NotNull
    protected final String getMtoken() {
        return null;
    }

    @NotNull
    public final Handler getMwebHandler() {
        return null;
    }

    @Nullable
    protected final String getPlayerId() {
        return null;
    }

    @NotNull
    public final Runnable getRunnable() {
        return null;
    }

    @Nullable
    protected final String getServiceId() {
        return null;
    }

    @Nullable
    protected final String getSource() {
        return null;
    }

    @NotNull
    public final EtpOneViewModel getViewModel() {
        return null;
    }

    @NotNull
    protected final WebViewClient getWebViewClient() {
        return null;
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

    public boolean isShowProtection() {
        return false;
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
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.tpetp.activity.ETPGameWebViewActivity.onDestroy():void");
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    protected void onStart() {
    }

    public void onWindowFocusChanged(boolean z) {
    }

    public final void reflash() {
    }

    protected final void setChapterId(@Nullable String str) {
    }

    protected final void setFriendId(@Nullable String str) {
    }

    protected final void setLoginListener(@NotNull onLoginListener onloginlistener) {
    }

    protected final void setMtoken(@NotNull String str) {
    }

    public final void setMwebHandler(@NotNull Handler handler) {
    }

    protected final void setPlayerId(@Nullable String str) {
    }

    public final void setRunnable(@NotNull Runnable runnable) {
    }

    protected final void setServiceId(@Nullable String str) {
    }

    protected final void setSource(@Nullable String str) {
    }

    protected final boolean shouldOverrideUrlLoading(@Nullable WebView webView, @NotNull String str) {
        return false;
    }
}