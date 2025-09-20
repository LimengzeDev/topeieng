package com.tope365.readapp.maincomponent.ui.activity.personal;

import android.os.Bundle;
import android.os.Handler;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.tope365.readapp.maincomponent.ui.adapter.SentenceDetailAdapter;
import com.tope365.readapp.maincomponent.ui.adapter.SentenceDetailAdapter.OnRereadClickListener;
import com.tpln.refactor.databinding.ActivitySentenceDetailBinding;
import s.h.e.l.l.C;

@Route(name = "习题存折详情", path = "/maincomponent/sentence_detail")
public class SentenceDetailActivity extends BaseBlueTitleActivity {
    private ActivitySentenceDetailBinding binding;
    private String createTime;
    private int lastVisibleItem;
    private boolean loadMore;
    private SentenceDetailAdapter mAdapter;
    private int mCurrentPage;
    private Handler mHandler;
    private LinearLayoutManager mLayoutManager;
    private OnRereadClickListener mOnRereadClickListener;
    private OnScrollListener mOnScrollListener;
    private OnServerResponseListener onServerResponseListener;

    static {
        C.i(167772184);
    }

    static /* synthetic */ void access$500(SentenceDetailActivity sentenceDetailActivity) {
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