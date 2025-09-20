package com.tope365.readapp.logincomponent.ui.activity;

import android.app.Activity;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.commonutils.net.NetWatchDog;
import com.readapp.bean.LoginModel;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.componentservice.security.SecurityLoginPwdProvider;
import com.tpln.webview.TPWebView;
import java.util.HashMap;
import kotlin.Unit;

@Route(name = "用户协议", path = "/logincomponent/agreementwebview")
public class AgreementWebViewActivity extends BaseMvcActivity implements OnCheckedChangeListener, OnClickListener {
    protected TextView a;
    protected TPWebView b;
    protected CheckBox c;
    protected TextView d;
    protected String e;
    protected boolean f;
    protected boolean g;
    protected String h;
    protected String i;
    protected String j;
    protected boolean k;
    protected int l;
    protected ImageView m;
    protected TextView n;
    protected LoginModel o;
    protected HashMap<String, String> p;
    protected Activity q;
    protected boolean r;
    protected RelativeLayout s;
    protected NetWatchDog t;
    public SecurityLoginPwdProvider u;
    private boolean v;

    static /* synthetic */ void j(AgreementWebViewActivity agreementWebViewActivity) {
    }

    private void k() {
    }

    private void l() {
    }

    private void m() {
    }

    private void q() {
    }

    private /* synthetic */ Unit s(Object obj) {
        return null;
    }

    private void v() {
    }

    private void w() {
    }

    private void x() {
    }

    protected void assignViews() {
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    public void n() {
    }

    public void o() {
    }

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
    }

    @SensorsDataInstrumented
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
    }

    @SensorsDataInstrumented
    public void onClick(View view) {
    }

    protected void onDestroy() {
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return false;
    }

    protected void onResume() {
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

    public /* synthetic */ Unit t(Object obj) {
        return null;
    }
}