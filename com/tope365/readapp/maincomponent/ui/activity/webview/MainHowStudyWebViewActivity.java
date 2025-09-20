package com.tope365.readapp.maincomponent.ui.activity.webview;

import android.app.Activity;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.utils.WebUrlConfigUtil.WebUrlEntity;
import com.tpln.webview.TPWebView;

@Route(name = "学习方法", path = "/maincomponent/mainhowstudy")
public class MainHowStudyWebViewActivity extends BaseMvcActivity {
    Activity context;
    TPWebView help_webview;

    private /* synthetic */ void j(WebUrlEntity webUrlEntity) {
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