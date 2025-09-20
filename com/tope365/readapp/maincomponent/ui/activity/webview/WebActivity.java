package com.tope365.readapp.maincomponent.ui.activity.webview;

import android.app.Activity;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.utils.WebUrlConfigUtil.WebUrlEntity;
import com.tpln.webview.TPWebView;
import com.tpln.webview.listener.WebViewListener;
import org.jetbrains.annotations.Nullable;

@Route(name = "活动web", path = "/maincomponent/webview")
public class WebActivity extends BaseMvcActivity implements WebViewListener {
    private Activity mActivity;
    private WebChromeClient mWebChromeClient;
    private String noticeOnRoadUrl;
    private int pageType;
    private ProgressBar progressBar;
    private RelativeLayout rlTitle;
    private TextView tvTitle;
    private String url;
    private TPWebView webView;

    private void assignViews() {
    }

    private /* synthetic */ void j(WebUrlEntity webUrlEntity) {
    }

    public void callJSMethod(@Nullable String str) {
    }

    public void callJSMethod(@Nullable String str, @Nullable String str2) {
    }

    public void closeWin() {
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    public void isCanClose(boolean z) {
    }

    public /* synthetic */ void k(WebUrlEntity webUrlEntity) {
    }

    @SensorsDataInstrumented
    public void onClick(View view) {
    }

    protected void onDestroy() {
    }

    public void onPageLoadErrorPage(@Nullable String str) {
    }

    public void onPageLoadFinished(@Nullable String str) {
    }

    public void onPageStarted(@Nullable String str) {
    }

    public void reflash() {
    }

    public boolean setHasWL() {
        return false;
    }

    public String setTag() {
        return null;
    }

    public int setXMLView() {
        return 0;
    }

    public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable String str) {
        return false;
    }
}