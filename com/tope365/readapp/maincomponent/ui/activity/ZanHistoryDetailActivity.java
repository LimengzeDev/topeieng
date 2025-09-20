package com.tope365.readapp.maincomponent.ui.activity;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.ZanHistoryDetailAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.ZanHistoryDetailAdapter.onClickZanListener;
import com.tope365.readapp.maincomponent.model.bean.ZanHistoryModel;
import java.util.ArrayList;

@Route(name = "排行榜赞列表", path = "/maincomponent/rankzanhistorydetail")
public class ZanHistoryDetailActivity extends BaseMvcActivity implements OnClickListener, onClickZanListener {
    private int currentIndex;
    private int currentPageNum;
    private ImageView currentZanIv;
    private TextView currentZanTv;
    private boolean hasMore;
    private ImageView ivBack;
    private ImageView ivBackLine;
    private LinearLayout llEmpty;
    private LinearLayout llError;
    private LinearLayout llToday;
    private ListView lvHistory;
    private int pageSize;
    private int rankType;
    private RelativeLayout rlTitle;
    private TextView tvEmptymsg;
    private TextView tvErrormsg;
    private TextView tvTitle;
    private TextView tvToday;
    private ZanHistoryDetailAdapter zanHistoryDetailAdapter;

    static /* synthetic */ void access$100(ZanHistoryDetailActivity zanHistoryDetailActivity) {
    }

    private void assignViews() {
    }

    private void initAdapter(ArrayList<ZanHistoryModel> arrayList) {
    }

    private void loadMore() {
    }

    private void showEmpty() {
    }

    private void showError() {
    }

    private void showList() {
    }

    private void showNone() {
    }

    private void toGetZanHistory() {
    }

    private void toZan(String str) {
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

    public void onClick(TextView textView, ImageView imageView, String str, boolean z, int i) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public <E> void onSuccess(int r7, java.lang.String r8, E r9) {
        /*
        r6 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.ZanHistoryDetailActivity.onSuccess(int, java.lang.String, java.lang.Object):void");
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