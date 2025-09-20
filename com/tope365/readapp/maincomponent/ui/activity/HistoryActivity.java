package com.tope365.readapp.maincomponent.ui.activity;

import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.HistoryAdapter;
import com.tope365.readapp.maincomponent.model.bean.HistoryInfoModel.HistoryInfoListBean;
import com.tope365.readapp.maincomponent.model.response.HistoryInfoResponse;
import java.util.List;

@Route(name = "i小测历史成绩", path = "/maincomponent/itesthistory")
public class HistoryActivity extends BaseMvcActivity implements OnClickListener {
    private int KTypeOne;
    private int currentPageNum;
    private GridView gridView;
    private boolean hasMore;
    private ImageView ivBack;
    List<HistoryInfoListBean> list;
    private LinearLayout llError;
    private int mType;
    private Context mcontext;
    private HistoryAdapter oldHistory_adapter;
    private int pageSize;
    private TextView tvTitle;

    static /* synthetic */ void access$100(HistoryActivity historyActivity) {
    }

    private void assignViews() {
    }

    private void getHistoryList() {
    }

    private void initAdapter(List<HistoryInfoListBean> list) {
    }

    private void loadMore() {
    }

    private void showError() {
    }

    private void showList() {
    }

    private void showNone() {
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

    public void setListData(HistoryInfoResponse historyInfoResponse) {
    }

    public String setTag() {
        return null;
    }

    public int setXMLView() {
        return 0;
    }
}