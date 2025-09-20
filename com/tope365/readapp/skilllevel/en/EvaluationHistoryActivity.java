package com.tope365.readapp.skilllevel.en;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.common.mvvm.adapter.BaseAdapter.OnItemClickListener;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.tpln.refactor.databinding.ActivityEvaHistoryBinding;
import s.h.e.l.l.C;

@Route(name = "美国功力值评测历史记录", path = "/maincomponent/eva_history")
public class EvaluationHistoryActivity extends BaseBlueTitleActivity {
    private ActivityEvaHistoryBinding a;
    private EvaHistoryAdapter b;
    private LinearLayoutManager c;
    private int d;
    private int e;
    private OnScrollListener f;
    private OnItemClickListener<EvaHistory> g;
    private OnServerResponseListener h;

    static {
        C.i(167772187);
    }

    static /* synthetic */ void g(EvaluationHistoryActivity evaluationHistoryActivity) {
    }

    private void loadPage() {
    }

    public void init() {
    }

    protected native void onCreate(Bundle bundle);
}