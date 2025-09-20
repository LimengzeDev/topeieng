package com.tope365.readapp.maincomponent.ui.activity.learn_circle;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.widget.PagerSlidingTabStrip;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.PersonalRankFragmentAdapter;

@Route(name = "排行榜主页", path = "/maincomponent/personalrank")
public class PersonalRankActivity extends BaseMvcActivity implements OnClickListener {
    private PagerSlidingTabStrip PagerSlidingTab;
    private int currentPosition;
    private boolean isFirst;
    private ImageView ivBack;
    private ImageView ivBackLine;
    private PersonalRankFragmentAdapter personalRankFragmentAdapter;
    private RelativeLayout rlTitle;
    private TextView tvTitle;
    private ViewPager viewpager;

    private void assignViews() {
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