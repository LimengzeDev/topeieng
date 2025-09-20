package com.tope365.readapp.maincomponent.ui.activity;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.MenuAlreadyReadListAdapter;
import com.tope365.readapp.maincomponent.model.bean.GetLevelBookListModel;
import java.util.ArrayList;

@Route(name = "已读书籍列表", path = "/maincomponent/menualreadyreadlist")
public class MenuAlreadyReadListActivity extends BaseMvcActivity implements OnClickListener, OnItemClickListener {
    private MenuAlreadyReadListAdapter adapter;
    private String bookKind;
    private int currentPageNum;
    private boolean hasMore;
    private ImageView ivBack;
    private ImageView ivBackLine;
    private LinearLayout llEmpty;
    private LinearLayout llError;
    private ListView lvReadList;
    private int pageSize;
    private int resultCode;
    private RelativeLayout rlTitle;
    private TextView tvEmptymsg;
    private TextView tvErrormsg;
    private TextView tvTitle;

    static /* synthetic */ void access$100(MenuAlreadyReadListActivity menuAlreadyReadListActivity) {
    }

    private void assignViews() {
    }

    private void getMaterialList() {
    }

    private void initAdapter(ArrayList<GetLevelBookListModel> arrayList) {
    }

    private void loadMore() {
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    public void loadData() {
    }

    public void onBackPressed() {
    }

    @SensorsDataInstrumented
    public void onClick(View view) {
    }

    @SensorsDataInstrumented
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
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

    public void showEmpty() {
    }

    public void showError() {
    }

    public void showList() {
    }

    public void showNone() {
    }
}