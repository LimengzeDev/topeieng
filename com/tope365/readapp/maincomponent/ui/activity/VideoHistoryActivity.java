package com.tope365.readapp.maincomponent.ui.activity;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.VideoHistoryAdapter;
import com.tope365.readapp.maincomponent.model.bean.VideoHistoryModel;
import com.tope365.readapp.maincomponent.model.response.VideodeblockInfoResponse;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.OnMoreDialogClickListener;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.TMoreDialogClickEvent;
import com.tpln.core.router.provider.SecurityProvider;
import java.util.List;

@Route(name = "电影观看历史", path = "/maincomponent/videohistory")
public class VideoHistoryActivity extends BaseMvcActivity implements OnClickListener, OnItemClickListener {
    private int KCurrentPageNum;
    private int KPageSize;
    private VideoHistoryAdapter mAdapter;
    private long mFilmID;
    private boolean mHasMore;
    private LinearLayout mLayoutEmpty;
    private LinearLayout mLayoutError;
    private RelativeLayout mLayoutTitle;
    private ListView mListview;
    private TextView mTvTitle;
    @Autowired(name = "/security/provider_pwd_box")
    SecurityProvider securityProvider;

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.VideoHistoryActivity$2 */
    class AnonymousClass2 implements OnMoreDialogClickListener {
        final /* synthetic */ VideoHistoryActivity this$0;
        final /* synthetic */ VideodeblockInfoResponse val$baseResponse;

        AnonymousClass2(VideoHistoryActivity videoHistoryActivity, VideodeblockInfoResponse videodeblockInfoResponse) {
        }

        public void onDialogClick(TMoreDialogClickEvent tMoreDialogClickEvent, Object obj) {
        }
    }

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.VideoHistoryActivity$3 */
    class AnonymousClass3 implements OnMoreDialogClickListener {
        final /* synthetic */ VideoHistoryActivity this$0;
        final /* synthetic */ VideodeblockInfoResponse val$baseResponse;

        AnonymousClass3(VideoHistoryActivity videoHistoryActivity, VideodeblockInfoResponse videodeblockInfoResponse) {
        }

        public void onDialogClick(TMoreDialogClickEvent tMoreDialogClickEvent, Object obj) {
        }
    }

    static /* synthetic */ void access$100(VideoHistoryActivity videoHistoryActivity) {
    }

    private void findViews() {
    }

    private void initAdapter(List<VideoHistoryModel> list) {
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

    private void toGetData() {
    }

    private void toUnLock(int i) {
    }

    public void initBefore() {
    }

    public void initDataNet() {
    }

    public void initView() {
    }

    public void initdata() {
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
}