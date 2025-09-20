package com.tope365.readapp.maincomponent.ui.activity;

import android.app.Dialog;
import android.content.Intent;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.BookTextListAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.BookTextTrueListAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.HomeWorkOriginAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.HomeWorkPublishingAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.HomeWorkVolumeAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.HomeWorkperiodAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.MenuDetialAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.MenuDetialPressAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.MenuDetialZeroAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.MenuDetialpartAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.MenuTrueDetialAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.TrueTiTypeAdapter;
import com.tope365.readapp.maincomponent.model.bean.MaterialLessonModel;
import com.tope365.readapp.maincomponent.model.bean.MaterialLessonTrueInfoModel;
import com.tope365.readapp.maincomponent.model.bean.MaterialUnitListModel;
import com.tope365.readapp.maincomponent.model.bean.MaterialunitModel;
import com.tope365.readapp.maincomponent.model.bean.MaterialunitModel.DataBean;
import com.tope365.readapp.maincomponent.model.bean.MaterialunitModel.DataBean.StartingPointBean;
import com.tope365.readapp.maincomponent.model.bean.SaveResponseInfoMode;
import com.tope365.readapp.maincomponent.model.bean.SelectTrueYearInfoMode;
import com.tope365.readapp.maincomponent.model.response.HomeWorkOriginResponse;
import com.tope365.readapp.maincomponent.model.response.HomeWorkPeriodResponse;
import com.tope365.readapp.maincomponent.model.response.HomeWorkPublishingResponse;
import com.tope365.readapp.maincomponent.model.response.HomeWorkVolumeResponse;
import com.tope365.readapp.maincomponent.model.response.MaterialunitResponse;
import com.tope365.readapp.maincomponent.model.response.PeriodResponse;
import com.tope365.readapp.maincomponent.model.response.TruetopicTypeResponse;
import java.util.ArrayList;
import java.util.List;

@Route(name = "配套阅读", path = "/maincomponent/menudetailknowledge")
public class MenuDetialKnowledgeActivity extends BaseMvcActivity implements OnClickListener, OnItemClickListener {
    private String PressID;
    private String TAG;
    private MenuDetialpartAdapter adapter;
    private BookTextListAdapter adapter_booktext;
    private MenuDetialAdapter adapter_period;
    private MenuDetialPressAdapter adapter_press;
    private MenuTrueDetialAdapter adapter_true;
    private BookTextTrueListAdapter adapter_truebooktext;
    private MenuDetialZeroAdapter adapter_zero;
    private String bookKind;
    private String bookKinds;
    private String cityID;
    private List<MaterialLessonModel> data;
    MaterialunitModel dataBean1;
    DataBean dataBean2;
    StartingPointBean dataBean3;
    Dialog dialog;
    private HomeWorkOriginAdapter homeWorkOriginAdapter;
    private HomeWorkVolumeAdapter homeWorkVolumeAdapter;
    private int homeWorkgradeKind;
    private HomeWorkperiodAdapter homeWorkperiodAdapter;
    private String isFull_part;
    private String isFull_period;
    private String isFull_press;
    private String isFull_volume;
    private String isFull_zero;
    private String isSelectFive;
    private String isSelectFour;
    private String isSelectThird;
    private String isSelectTwo;
    private String istrueType;
    private String istrueTypeID;
    private ImageView iv_back;
    private String json;
    private View lineView;
    private List<MaterialUnitListModel> listModels;
    private LinearLayout ll_tabBar_layout;
    private String materialUnitID;
    MaterialunitResponse model;
    private ListView myListView;
    private ArrayList<SaveResponseInfoMode> options1Items;
    private ArrayList<ArrayList<String>> options2Items;
    private ArrayList<SelectTrueYearInfoMode> options4Items;
    PeriodResponse periodResponse;
    private String provinceID;
    private String provincename;
    private int readType;
    private int requestCode;
    private String requestTag;
    private String requestTags;
    private String selectlcName;
    private String showTitle;
    private String startingPointID;
    private LinearLayout startpoint_ll;
    private int studySectionID;
    private String teachingMaterialId;
    private String teacingid;
    private String termKindID;
    private int testType;
    private ListView textbookListview;
    private TrueTiTypeAdapter tiTypeAdapter;
    private String title;
    private LinearLayout top_view_layout;
    private List<MaterialLessonTrueInfoModel> truedata;
    private TextView tvTitle;
    private LinearLayout tv_area_layout;
    private LinearLayout tv_cbs_layout;
    private LinearLayout tv_cefour_layout;
    private LinearLayout tv_five_layout;
    private TextView tv_readedlist;
    private TextView tv_select_area;
    private TextView tv_select_first;
    private TextView tv_select_five;
    private TextView tv_select_four;
    private TextView tv_select_second;
    private TextView tv_select_third;
    private TextView tv_select_type;
    private TextView tv_select_year;
    private TextView tv_showtitle;
    private TextView tv_textbook_extensiveReading;
    private TextView tv_textbook_kewen;
    private TextView tv_textbook_read;
    private LinearLayout tv_type_layout;
    private LinearLayout tv_year_layout;
    private HomeWorkPublishingAdapter workPublishingAdapter;
    private String yearID;

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.MenuDetialKnowledgeActivity$1 */
    class AnonymousClass1 implements OnItemClickListener {
        final /* synthetic */ MenuDetialKnowledgeActivity this$0;
        final /* synthetic */ TruetopicTypeResponse val$typeResponse;

        AnonymousClass1(MenuDetialKnowledgeActivity menuDetialKnowledgeActivity, TruetopicTypeResponse truetopicTypeResponse) {
        }

        @SensorsDataInstrumented
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        }
    }

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.MenuDetialKnowledgeActivity$2 */
    class AnonymousClass2 implements OnItemClickListener {
        final /* synthetic */ MenuDetialKnowledgeActivity this$0;
        final /* synthetic */ HomeWorkPeriodResponse val$homeworkPeriodResponse;

        AnonymousClass2(MenuDetialKnowledgeActivity menuDetialKnowledgeActivity, HomeWorkPeriodResponse homeWorkPeriodResponse) {
        }

        @SensorsDataInstrumented
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        }
    }

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.MenuDetialKnowledgeActivity$3 */
    class AnonymousClass3 implements OnItemClickListener {
        final /* synthetic */ MenuDetialKnowledgeActivity this$0;
        final /* synthetic */ HomeWorkPublishingResponse val$workPublishingResponse;

        AnonymousClass3(MenuDetialKnowledgeActivity menuDetialKnowledgeActivity, HomeWorkPublishingResponse homeWorkPublishingResponse) {
        }

        @SensorsDataInstrumented
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        }
    }

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.MenuDetialKnowledgeActivity$4 */
    class AnonymousClass4 implements OnItemClickListener {
        final /* synthetic */ MenuDetialKnowledgeActivity this$0;
        final /* synthetic */ HomeWorkOriginResponse val$homeWorkOriginResponse;

        AnonymousClass4(MenuDetialKnowledgeActivity menuDetialKnowledgeActivity, HomeWorkOriginResponse homeWorkOriginResponse) {
        }

        @SensorsDataInstrumented
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        }
    }

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.MenuDetialKnowledgeActivity$5 */
    class AnonymousClass5 implements OnItemClickListener {
        final /* synthetic */ MenuDetialKnowledgeActivity this$0;
        final /* synthetic */ HomeWorkVolumeResponse val$homeWorkVolumeResponse;

        AnonymousClass5(MenuDetialKnowledgeActivity menuDetialKnowledgeActivity, HomeWorkVolumeResponse homeWorkVolumeResponse) {
        }

        @SensorsDataInstrumented
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        }
    }

    static /* synthetic */ void access$2300(MenuDetialKnowledgeActivity menuDetialKnowledgeActivity, String str) {
    }

    static /* synthetic */ void access$2400(MenuDetialKnowledgeActivity menuDetialKnowledgeActivity, int i) {
    }

    static /* synthetic */ void access$2500(MenuDetialKnowledgeActivity menuDetialKnowledgeActivity, int i) {
    }

    static /* synthetic */ void access$3800(MenuDetialKnowledgeActivity menuDetialKnowledgeActivity) {
    }

    static /* synthetic */ void access$4500(MenuDetialKnowledgeActivity menuDetialKnowledgeActivity) {
    }

    private void getAreaCityInfo() {
    }

    private void getHomeWorkOriginData() {
    }

    private void getHomeWorkPeriod() {
    }

    private void getHomeWorkPublishingData() {
    }

    private void getHomeWorkVolumeData() {
    }

    private void getMaterialUnitName(String str) {
    }

    private void getQueryBookInfo() {
    }

    private void getTimePickerView2() {
    }

    private void getTrueTiDataInfo() {
    }

    private void getTrueTiType() {
    }

    private void getTrueTiYear() {
    }

    private void initAdapter(List<MaterialLessonModel> list) {
    }

    private void initTrueAdapter(List<MaterialLessonTrueInfoModel> list) {
    }

    private void onItemClickRead(int i) {
    }

    private void onItemClickTest(int i) {
    }

    private void pullDataBookList() {
    }

    private void selectItemValue(String str) {
    }

    private void showAreaPickerView() {
    }

    public void assignViews() {
    }

    protected void createDetialDialog() {
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
    }

    public void onBackPressed() {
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