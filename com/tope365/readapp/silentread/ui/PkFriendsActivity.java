package com.tope365.readapp.silentread.ui;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.silentread.adapter.PkFriendAdapter;
import com.tope365.readapp.silentread.entity.RandomPkResponse.RandomPkModel;
import com.tope365.readapp.silentread.listener.FriendItemClickListener;

@Route(name = "默读好友列表页面", path = "/enread/friends")
public class PkFriendsActivity extends BaseMvcActivity implements OnClickListener, FriendItemClickListener {
    private String bookId;
    private RelativeLayout emptyLayout;
    private boolean hasEnterExamTest;
    private ImageView ivBack;
    private ImageView ivPlaceHolder;
    private PkFriendAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private int pageNum;
    private SmartRefreshLayout refreshLayout;
    private TextView tvPlaceHolder;
    private TextView tvRetry;

    private void loadData() {
    }

    private void loadNetErrorPage() {
    }

    private void loadServerErrorPage() {
    }

    private void showEmptyLayout() {
    }

    public void getFriendList(String str) {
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

    protected void onDestroy() {
    }

    public void onItemClickListener(RandomPkModel randomPkModel) {
    }

    protected void onPause() {
    }

    protected void onResume() {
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
    public <E> void onSuccess(int r1, java.lang.String r2, E r3) {
        /*
        r0 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.silentread.ui.PkFriendsActivity.onSuccess(int, java.lang.String, java.lang.Object):void");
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