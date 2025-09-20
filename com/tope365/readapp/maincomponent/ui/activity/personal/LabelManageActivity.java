package com.tope365.readapp.maincomponent.ui.activity.personal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View.OnClickListener;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.basecommonnet.retrofit.newModel.StudentSentenceTagModel.RecordsBean;
import com.readapp.common.mvvm.adapter.BaseAdapter.OnItemClickListener;
import com.readapp.common.mvvm.adapter.BaseAdapter.OnItemDeleteClickListener;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.tope365.readapp.maincomponent.ui.adapter.LableManagerAdapter;
import com.tope365.readapp.maincomponent.ui.view.SentenceLabelEditDialog;
import com.tpln.refactor.databinding.ActivityLableManageBinding;
import java.util.List;
import s.h.e.l.l.C;

@Route(name = "标签管理", path = "/maincomponent/lable_manager")
public class LabelManageActivity extends BaseBlueTitleActivity {
    private ActivityLableManageBinding binding;
    private int lastVisibleItem;
    private List<RecordsBean> list;
    private boolean loadMore;
    private LableManagerAdapter mAdapter;
    private int mCurrentPage;
    private Handler mHandler;
    private LinearLayoutManager mLayoutManager;
    private OnClickListener mOnClickListener;
    private OnItemClickListener<RecordsBean> mOnItemClickListener;
    private OnItemDeleteClickListener<RecordsBean> mOnItemDeleteClickListener;
    private OnScrollListener mOnScrollListener;
    private String name;
    private OnServerResponseListener onServerResponseListener;
    private SentenceLabelEditDialog sentenceLabelEditDialog;
    private List<RecordsBean> showList;

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.personal.LabelManageActivity$1 */
    class AnonymousClass1 extends Handler {
        final /* synthetic */ LabelManageActivity this$0;

        AnonymousClass1(LabelManageActivity labelManageActivity, Looper looper) {
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:51)
            	at jadx.core.ProcessClass.process(Unknown Source:54)
            	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
            	at jadx.api.JavaClass.decompile(Unknown Source:19)
            */
        public void handleMessage(android.os.Message r10) {
            /*
            r9 = this;
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.personal.LabelManageActivity.1.handleMessage(android.os.Message):void");
        }
    }

    static {
        C.i(167772180);
    }

    static /* synthetic */ void access$1200(LabelManageActivity labelManageActivity, String str) {
    }

    static /* synthetic */ void access$1300(LabelManageActivity labelManageActivity) {
    }

    static /* synthetic */ void access$600(LabelManageActivity labelManageActivity) {
    }

    private void deleteItem() {
    }

    private void etSearchTextChanged() {
    }

    private void loadPage() {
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
    private void request(java.lang.String r4) {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.personal.LabelManageActivity.request(java.lang.String):void");
    }

    public void init() {
    }

    protected native void onCreate(Bundle bundle);

    protected void onDestroy() {
    }

    protected void onResume() {
    }
}