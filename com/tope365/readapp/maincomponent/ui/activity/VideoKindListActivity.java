package com.tope365.readapp.maincomponent.ui.activity;

import android.content.Intent;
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
import com.tope365.readapp.maincomponent.controller.adapter.VideoTypeAdapter;
import com.tope365.readapp.maincomponent.model.bean.VideoInfoModel;
import com.tope365.readapp.maincomponent.model.response.VideodeblockInfoResponse;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.OnMoreDialogClickListener;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.TMoreDialogClickEvent;
import com.tpln.core.router.provider.SecurityProvider;
import java.util.List;

@Route(name = "视频分类详情列表", path = "/maincomponent/videokindlist")
public class VideoKindListActivity extends BaseMvcActivity implements OnClickListener, OnItemClickListener {
    private static int pageSize = 20;
    private int currentPageNum;
    private long filmKind;
    private GridView gvList;
    private boolean hasMore;
    private ImageView ivBack;
    private ImageView ivBackLine;
    private LinearLayout llEmpty;
    private LinearLayout llError;
    private LinearLayout llList;
    private long mFilmID;
    private RelativeLayout rlTitle;
    private String sectionID;
    @Autowired(name = "/security/provider_pwd_box")
    SecurityProvider securityProvider;
    private String themeID;
    private String themeName;
    private TextView tvErrormsg;
    private TextView tvSelectkind;
    private TextView tvThemeName;
    private TextView tvTitle;
    private long videoCategoryId;
    private VideoTypeAdapter videoTypeAdapter;

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.VideoKindListActivity$2 */
    class AnonymousClass2 implements OnMoreDialogClickListener {
        final /* synthetic */ VideoKindListActivity this$0;
        final /* synthetic */ VideodeblockInfoResponse val$baseResponse;

        AnonymousClass2(VideoKindListActivity videoKindListActivity, VideodeblockInfoResponse videodeblockInfoResponse) {
        }

        public void onDialogClick(TMoreDialogClickEvent tMoreDialogClickEvent, Object obj) {
        }
    }

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.VideoKindListActivity$3 */
    class AnonymousClass3 implements OnMoreDialogClickListener {
        final /* synthetic */ VideoKindListActivity this$0;
        final /* synthetic */ VideodeblockInfoResponse val$baseResponse;

        AnonymousClass3(VideoKindListActivity videoKindListActivity, VideodeblockInfoResponse videodeblockInfoResponse) {
        }

        public void onDialogClick(TMoreDialogClickEvent tMoreDialogClickEvent, Object obj) {
        }
    }

    static /* synthetic */ void access$100(VideoKindListActivity videoKindListActivity) {
    }

    private void assignViews() {
    }

    private void getThemeList() {
    }

    private void initAdapter(List<VideoInfoModel> list) {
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

    protected void onActivityResult(int i, int i2, Intent intent) {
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