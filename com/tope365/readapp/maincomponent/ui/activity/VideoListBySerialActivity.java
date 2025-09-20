package com.tope365.readapp.maincomponent.ui.activity;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.VideoSerialTypeAdapter;
import com.tope365.readapp.maincomponent.model.bean.VideoSerialListModel;
import com.tope365.readapp.maincomponent.model.response.VideodeblockInfoResponse;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.OnMoreDialogClickListener;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.TMoreDialogClickEvent;
import com.tpln.core.router.provider.SecurityProvider;
import java.util.List;

@Route(name = "电影系列列表", path = "/maincomponent/videolistbyserial")
public class VideoListBySerialActivity extends BaseMvcActivity implements OnClickListener, OnItemClickListener {
    private static int pageSize = 20;
    private int currentPageNum;
    private GridView gvList;
    private boolean hasMore;
    private ImageView ivBack;
    private ImageView ivBackLine;
    private LinearLayout llEmpty;
    private LinearLayout llError;
    private long mFilmID;
    private RelativeLayout rlTitle;
    @Autowired(name = "/security/provider_pwd_box")
    SecurityProvider securityProvider;
    private long serialID;
    private String serialName;
    private TextView tvEmptymsg;
    private TextView tvErrormsg;
    private TextView tvTitle;
    private VideoSerialTypeAdapter videoSerialTypeAdapter;

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.VideoListBySerialActivity$2 */
    class AnonymousClass2 implements OnMoreDialogClickListener {
        final /* synthetic */ VideoListBySerialActivity this$0;
        final /* synthetic */ VideodeblockInfoResponse val$baseResponse;

        AnonymousClass2(VideoListBySerialActivity videoListBySerialActivity, VideodeblockInfoResponse videodeblockInfoResponse) {
        }

        public void onDialogClick(TMoreDialogClickEvent tMoreDialogClickEvent, Object obj) {
        }
    }

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.VideoListBySerialActivity$3 */
    class AnonymousClass3 implements OnMoreDialogClickListener {
        final /* synthetic */ VideoListBySerialActivity this$0;
        final /* synthetic */ VideodeblockInfoResponse val$baseResponse;

        AnonymousClass3(VideoListBySerialActivity videoListBySerialActivity, VideodeblockInfoResponse videodeblockInfoResponse) {
        }

        public void onDialogClick(TMoreDialogClickEvent tMoreDialogClickEvent, Object obj) {
        }
    }

    static /* synthetic */ void access$100(VideoListBySerialActivity videoListBySerialActivity) {
    }

    private void assignViews() {
    }

    private void getList() {
    }

    private void initAdapter(List<VideoSerialListModel> list) {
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

    private void toUnLock(long j) {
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