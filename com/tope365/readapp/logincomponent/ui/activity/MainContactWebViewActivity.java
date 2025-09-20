package com.tope365.readapp.logincomponent.ui.activity;

import android.net.http.SslError;
import android.view.View;
import android.view.View.OnClickListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tpln.webview.TPWebView;

@Route(name = "在线联系我们聊天室", path = "/logincomponent/maincontactwebview")
public class MainContactWebViewActivity extends BaseMvcActivity implements OnClickListener {
    private RelativeLayout a;
    private TextView b;
    private TPWebView c;
    private LinearLayout d;
    private String e;
    private String f;

    final class MyWebChromeClient extends WebChromeClient {
        MyWebChromeClient(MainContactWebViewActivity mainContactWebViewActivity) {
        }
    }

    public class MyWebViewClient2 extends WebViewClient {
        public MyWebViewClient2(MainContactWebViewActivity mainContactWebViewActivity) {
        }

        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        }
    }

    private void assignViews() {
    }

    private void j() {
    }

    private String k() {
        return null;
    }

    private String l(String str, String str2) {
        return null;
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    @SensorsDataInstrumented
    public void onClick(View view) {
    }

    protected void onDestroy() {
    }

    public <E> void onSuccess(int i, String str, E e) {
    }

    public void onfail(int i, String str) {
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
}