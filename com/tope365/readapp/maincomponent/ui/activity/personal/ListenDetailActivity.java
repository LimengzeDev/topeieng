package com.tope365.readapp.maincomponent.ui.activity.personal;

import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.ui.adapter.ListenDetailAdapter;
import com.tope365.readapp.maincomponent.ui.view.ExamWordDialog;
import com.tope365.readapp.maincomponent.ui.view.ListenCommonTipDialog;
import java.lang.ref.WeakReference;

@Route(name = "听力或单词存折详情", path = "/maincomponent/Listen_detail")
public class ListenDetailActivity extends BaseMvcActivity {
    private static final String TAG = ListenDetailActivity.class.getSimpleName();
    ExamWordDialog examWordDialog;
    private boolean hasMore;
    private Boolean isWord;
    private ImageView ivBack;
    private int lastVisibleItem;
    ListenCommonTipDialog listenCommonTipDialog;
    private ListenDetailAdapter listenDetailAdapter;
    private final OnClickListener mClickListener;
    private int mCurrentPage;
    MHandler mHandler;
    private OnScrollListener mOnScrollListener;
    private RelativeLayout netError;
    private TextView noData;
    private OnServerResponseListener onServerResponseListener;
    private String readDay;
    private RecyclerView recyclerView;
    private TextView tvTitle;

    private static class MHandler extends Handler {
        private final WeakReference<ListenDetailActivity> weakReference;

        public MHandler(ListenDetailActivity listenDetailActivity) {
        }

        public void handleMessage(Message message) {
        }
    }

    static /* synthetic */ void access$300(ListenDetailActivity listenDetailActivity) {
    }

    @SensorsDataInstrumented
    private /* synthetic */ void j(View view) {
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
    private void loadPage() {
        /*
        r5 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.personal.ListenDetailActivity.loadPage():void");
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    public /* synthetic */ void k(View view) {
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

    public void showExamWordDialog() {
    }

    public void showGrammarEffectiveTimeDialog() {
    }
}