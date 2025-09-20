package com.tope365.readapp.maincomponent.ui.activity.personal;

import android.os.Bundle;
import android.os.Handler;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.tope365.readapp.maincomponent.ui.adapter.ETPDetailAdapter;
import com.tpln.refactor.databinding.ActivityEtpDetailBinding;
import s.h.e.l.l.C;

@Route(name = "ETP存折详情", path = "/maincomponent/etp_detail")
public class ETPDetailActivity extends BaseBlueTitleActivity {
    private ActivityEtpDetailBinding binding;
    private String createTime;
    private int lastVisibleItem;
    private ETPDetailAdapter mAdapter;
    private int mCurrentPage;
    private Handler mHandler;
    private LinearLayoutManager mLayoutManager;
    private OnScrollListener mOnScrollListener;
    private String newcreateTime;
    private OnServerResponseListener onServerResponseListener;

    static {
        C.i(167772179);
    }

    static /* synthetic */ void access$400(ETPDetailActivity eTPDetailActivity) {
    }

    private void loadPage() {
    }

    public void init() {
    }

    protected native void onCreate(Bundle bundle);

    protected void onDestroy() {
    }

    protected void onResume() {
    }
}