package com.tope365.readapp.maincomponent.ui.activity.help;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;

@Route(name = "账户信息", path = "/maincomponent/accountinfo")
public class AccountInfoActivity extends BaseMvcActivity implements OnClickListener {
    private int isExperimental;
    private ImageView ivDivide;
    private LinearLayout ll3G;
    private LinearLayout llPad;
    private LinearLayout llTitle;
    private int payKind;
    private RelativeLayout rlFufei;
    private RelativeLayout rlTitle;
    private TextView tv3GFee;
    private TextView tvHistory;
    private TextView tvMianfei;
    private TextView tvPadFee;
    private TextView tvPay;
    private TextView tvTime;
    private TextView tvTitle;

    private void assignViews() {
    }

    private void getPayInfo() {
    }

    private void toPay() {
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

    protected void onStop() {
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