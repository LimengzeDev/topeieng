package com.tope365.readapp.logincomponent.ui.activity;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tpln.webview.TPWebView;

@Route(name = "协议关于我们", path = "/logincomponent/mainagreementwebview")
public class MainAgreementWebViewActivity extends BaseMvcActivity implements OnClickListener {
    private TextView a;
    protected TPWebView b;
    private RelativeLayout c;
    protected String d;

    private void assignViews() {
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