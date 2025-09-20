package com.tope365.readapp.maincomponent.ui.activity.personal;

import android.os.Handler;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.ui.adapter.GrammarPassbookDetailAdapter;
import com.tope365.readapp.maincomponent.ui.view.GrammarEffectiveTimeDialog;

@Route(name = "语法训练存折详情", path = "/maincomponent/grammar_detail")
public class GrammarPassbookDetailActivity extends BaseMvcActivity implements OnClickListener {
    private static final String TAG = GrammarPassbookDetailActivity.class.getSimpleName();
    private String createTime;
    private GrammarEffectiveTimeDialog grammarEffectiveTimeDialog;
    private GrammarPassbookDetailAdapter grammarPassbookDetailAdapter;
    private boolean hasMore;
    private int lastVisibleItem;
    private OnClickListener mClickListener;
    private int mCurrentPage;
    private Handler mHandler;
    private OnScrollListener mOnScrollListener;
    private RelativeLayout netError;
    private String newCreateTime;
    private TextView noData;
    private OnServerResponseListener onServerResponseListener;
    private RecyclerView recyclerView;

    static /* synthetic */ void access$300(GrammarPassbookDetailActivity grammarPassbookDetailActivity) {
    }

    private void loadPage() {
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

    public void onDestroy() {
    }

    public void reflash() {
    }

    public boolean setHasWL() {
        return true;
    }

    public String setTag() {
        return null;
    }

    public int setXMLView() {
        return 0;
    }

    public void showGrammarEffectiveTimeDialog() {
    }
}