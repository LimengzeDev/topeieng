package com.tope365.readapp.maincomponent.ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.ExchangeReadDayListAdapter;
import com.tope365.readapp.maincomponent.ui.view.ExchangeReadDayDialog;
import com.tpln.core.router.provider.SecurityProvider;
import java.util.Map;

@Route(name = "兑换天数", path = "/maincomponent/exchangereaddays")
public class ExchangeReadDaysActivity extends BaseMvcActivity {
    private Map exchangeParams;
    private ExchangeReadDayDialog exchangeReadDayDialog;
    private ExchangeReadDayListAdapter exchangeReadDayListAdapter;
    private ImageView ivBack;
    private ListView listview;
    private LinearLayout llError;
    private LinearLayout llList;
    private String msg;
    private RelativeLayout rlTitle1;
    @Autowired(name = "/security/provider_pwd_box")
    SecurityProvider securityProvider;
    private int totalGold;
    private int totalNeedGoldNum;
    private TextView tvExchangeDay;
    private TextView tvExchangeInfo;
    private TextView tvExchangeNum;
    private TextView tvTitle;
    private TextView tvTotalDay;

    static /* synthetic */ void access$400(ExchangeReadDaysActivity exchangeReadDaysActivity) {
    }

    private void assignViews() {
    }

    private void showData() {
    }

    private void showError() {
    }

    private void showNone() {
    }

    private void toExchange() {
    }

    private void toGetData() {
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

    protected void onPause() {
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