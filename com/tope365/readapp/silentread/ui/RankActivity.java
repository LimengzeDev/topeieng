package com.tope365.readapp.silentread.ui;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.silentread.adapter.RankAdapter;
import com.tope365.readapp.silentread.entity.RankResponse.RankModel;
import java.text.SimpleDateFormat;
import java.util.List;

@Route(name = "排行榜页", path = "/silentread/rank")
public class RankActivity extends BaseMvcActivity implements OnClickListener {
    private String bookId;
    private int defaultSelect;
    private RelativeLayout emptyLayout;
    private ImageView ivBack;
    private ImageView ivFirst;
    private ImageView ivHolder;
    private ImageView ivSecond;
    private ImageView ivThird;
    private RankAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SimpleDateFormat sdf;
    private TextView tvFirstName;
    private TextView tvFirstRate;
    private TextView tvFirstTime;
    private TextView tvHolder;
    private TextView tvLeftTab;
    private TextView tvRetry;
    private TextView tvRightTab;
    private TextView tvSecondName;
    private TextView tvSecondRate;
    private TextView tvSecondTime;
    private TextView tvThirdName;
    private TextView tvThirdRate;
    private TextView tvThirdTime;

    private void getClassRank() {
    }

    private void getNationRank() {
    }

    private void loadDataPage(boolean z) {
    }

    private void loadNetErrorPage() {
    }

    private void loadServerErrorPage() {
    }

    private void loadTopThree(List<RankModel> list) {
    }

    private void loadTopThreeImgWithBorder(ImageView imageView, String str, int i) {
    }

    private void selectGradeTab() {
    }

    private void selectNationTab() {
    }

    private void setRankEmpty(ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
    }

    private void setRankEmpty(ImageView imageView, TextView textView, TextView textView2, TextView textView3, int i) {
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
    private void setRankInfo(android.widget.ImageView r5, android.widget.TextView r6, android.widget.TextView r7, android.widget.TextView r8, com.tope365.readapp.silentread.entity.RankResponse.RankModel r9, int r10) {
        /*
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.silentread.ui.RankActivity.setRankInfo(android.widget.ImageView, android.widget.TextView, android.widget.TextView, android.widget.TextView, com.tope365.readapp.silentread.entity.RankResponse$RankModel, int):void");
    }

    private void setTopThreeEmpty() {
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

    public String setTag() {
        return null;
    }

    public int setXMLView() {
        return 0;
    }
}