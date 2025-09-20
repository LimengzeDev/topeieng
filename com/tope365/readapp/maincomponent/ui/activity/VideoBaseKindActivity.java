package com.tope365.readapp.maincomponent.ui.activity;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.model.response.HotTypeItem;
import com.tope365.readapp.maincomponent.model.response.HotVideoTypeItem;
import com.tope365.readapp.maincomponent.model.response.VideodeblockInfoResponse;
import com.tope365.readapp.maincomponent.ui.adapter.VideoTopBaseKindAdapter;
import com.tope365.readapp.maincomponent.ui.adapter.VideobottomBaseKindAdapter;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.OnMoreDialogClickListener;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.TMoreDialogClickEvent;
import com.tpln.core.router.provider.SecurityProvider;
import java.util.ArrayList;
import java.util.List;

@Route(name = "电影主页", path = "/maincomponent/videobasekind")
public class VideoBaseKindActivity extends BaseMvcActivity implements OnClickListener {
    private List<HotTypeItem> hotTypeItems;
    private ArrayList<HotVideoTypeItem> hotVideoList;
    private LinearLayout llError;
    private LinearLayout ll_show_videokind;
    private long mFilmID;
    private LinearLayout mLayoutCalendar;
    private RelativeLayout rlTitle;
    private RecyclerView rv_video;
    private RecyclerView rv_video_top_type;
    @Autowired(name = "/security/provider_pwd_box")
    SecurityProvider securityProvider;
    private TextView tvTitle;
    private VideoTopBaseKindAdapter videoTopBaseKindAdapter;
    private VideobottomBaseKindAdapter videobottomBaseKindAdapter;

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.VideoBaseKindActivity$1 */
    class AnonymousClass1 implements OnMoreDialogClickListener {
        final /* synthetic */ VideoBaseKindActivity this$0;
        final /* synthetic */ VideodeblockInfoResponse val$baseResponse;

        AnonymousClass1(VideoBaseKindActivity videoBaseKindActivity, VideodeblockInfoResponse videodeblockInfoResponse) {
        }

        public void onDialogClick(TMoreDialogClickEvent tMoreDialogClickEvent, Object obj) {
        }
    }

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.VideoBaseKindActivity$2 */
    class AnonymousClass2 implements OnMoreDialogClickListener {
        final /* synthetic */ VideoBaseKindActivity this$0;
        final /* synthetic */ VideodeblockInfoResponse val$baseResponse;

        AnonymousClass2(VideoBaseKindActivity videoBaseKindActivity, VideodeblockInfoResponse videodeblockInfoResponse) {
        }

        public void onDialogClick(TMoreDialogClickEvent tMoreDialogClickEvent, Object obj) {
        }
    }

    static /* synthetic */ void access$300(VideoBaseKindActivity videoBaseKindActivity, long j) {
    }

    private void assignViews() {
    }

    private void bindData(ArrayList<HotTypeItem> arrayList) {
    }

    private void getHotVideoInfo() {
    }

    private void showError() {
    }

    private void showList() {
    }

    private void showNone() {
    }

    private void toGetVideoCategory() {
    }

    private void toUnLock(long j) {
    }

    public int eyeProtectionShow() {
        return 1;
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