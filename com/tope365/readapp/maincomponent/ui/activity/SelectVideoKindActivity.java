package com.tope365.readapp.maincomponent.ui.activity;

import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.mvc.controller.adapter.BasicListAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.FilmThemeAdapter;
import com.tope365.readapp.maincomponent.model.bean.video.VideoSelectKindDateModel;
import java.util.ArrayList;

@Route(name = "视频分类", path = "/maincomponent/selectvideokind")
public class SelectVideoKindActivity extends BaseMvcActivity implements OnClickListener {
    private ArrayList<BasicListAdapter> adapters;
    private boolean isFromList;
    private ImageView ivBack;
    private ImageView ivBackLine;
    private LinearLayout llContainer;
    private RelativeLayout rlTitle;
    private String sectionID;
    private String themeID;
    private String themeName;
    private TextView tvAccpet;
    private TextView tvTitle;
    private long videoCategoryId;
    private String videoCategoryName;
    private ArrayList<VideoSelectKindDateModel> videoSelectKindDateModels;

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.SelectVideoKindActivity$1 */
    class AnonymousClass1 implements OnItemClickListener {
        final /* synthetic */ SelectVideoKindActivity this$0;
        final /* synthetic */ FilmThemeAdapter val$filmThemeAdapter;
        final /* synthetic */ VideoSelectKindDateModel val$sectionBean;

        AnonymousClass1(SelectVideoKindActivity selectVideoKindActivity, FilmThemeAdapter filmThemeAdapter, VideoSelectKindDateModel videoSelectKindDateModel) {
        }

        @SensorsDataInstrumented
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        }
    }

    private void assignViews() {
    }

    private void loadData(ArrayList<VideoSelectKindDateModel> arrayList) {
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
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