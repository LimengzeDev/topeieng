package com.tope365.readapp.maincomponent.ui.activity.webview;

import android.app.Activity;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.utils.WebUrlConfigUtil.WebUrlEntity;
import com.tpln.webview.TPWebView;

@Route(name = "活动webview", path = "/maincomponent/campaignwebview")
public class CampaignWebViewActivity extends BaseMvcActivity implements OnClickListener {
    private boolean isLoadError;
    private ImageView ivBack;
    private ImageView ivBackLine;
    private LinearLayout llError;
    private Activity mActivity;
    private RelativeLayout rlTitle;
    private TextView tvTitle;
    private TPWebView webView;

    static /* synthetic */ void access$200(CampaignWebViewActivity campaignWebViewActivity) {
    }

    static /* synthetic */ void access$400(CampaignWebViewActivity campaignWebViewActivity) {
    }

    private void assignViews() {
    }

    private /* synthetic */ void j(WebUrlEntity webUrlEntity) {
    }

    private void showError() {
    }

    private void showNone() {
    }

    private void showWeb() {
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    public /* synthetic */ void k(WebUrlEntity webUrlEntity) {
    }

    public void onBackPressed() {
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