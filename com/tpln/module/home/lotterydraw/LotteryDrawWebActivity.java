package com.tpln.module.home.lotterydraw;

import android.content.Context;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.webview.WebViewLandscapeActivity;
import com.tpln.webview.interation.WebCommonInteraction;
import com.tpln.webview.listener.WebViewListener;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/tpln/module/home/lotterydraw/LotteryDrawWebActivity;", "Lcom/tpln/webview/WebViewLandscapeActivity;", "()V", "currentLotteryDrawInfo", "Lcom/tpln/module/home/lotterydraw/LotteryDrawInfo;", "statusChanged", "", "finish", "", "initView", "LotteryDrawWebInteraction", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "抽奖续费H5页面", path = "/maincomponent/main_sub/lottery_draw_web")
/* compiled from: LotteryDrawWebActivity.kt */
public final class LotteryDrawWebActivity extends WebViewLandscapeActivity {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private LotteryDrawInfo currentLotteryDrawInfo;
    private boolean statusChanged;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0004\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0007¨\u0006\u000e"}, d2 = {"Lcom/tpln/module/home/lotterydraw/LotteryDrawWebActivity$LotteryDrawWebInteraction;", "Lcom/tpln/webview/interation/WebCommonInteraction;", "context", "Landroid/content/Context;", "webView", "Landroid/webkit/WebView;", "gson", "", "mWebViewListener", "Lcom/tpln/webview/listener/WebViewListener;", "(Lcom/tpln/module/home/lotterydraw/LotteryDrawWebActivity;Landroid/content/Context;Landroid/webkit/WebView;Ljava/lang/String;Lcom/tpln/webview/listener/WebViewListener;)V", "changeLotteryStatus", "", "lotteryStatus", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: LotteryDrawWebActivity.kt */
    public final class LotteryDrawWebInteraction extends WebCommonInteraction {
        final /* synthetic */ LotteryDrawWebActivity this$0;

        public LotteryDrawWebInteraction(@Nullable LotteryDrawWebActivity lotteryDrawWebActivity, @Nullable Context context, @Nullable WebView webView, @Nullable String str, WebViewListener webViewListener) {
        }

        public /* synthetic */ LotteryDrawWebInteraction(LotteryDrawWebActivity lotteryDrawWebActivity, Context context, WebView webView, String str, WebViewListener webViewListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        }

        @JavascriptInterface
        public final void changeLotteryStatus(@NotNull String str) {
        }
    }

    public static final /* synthetic */ void access$setStatusChanged$p(LotteryDrawWebActivity lotteryDrawWebActivity, boolean z) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    public void finish() {
    }

    public void initView() {
    }
}