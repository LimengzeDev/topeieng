package com.tope365.readapp.maincomponent.ui.activity;

import android.annotation.SuppressLint;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.utils.rxjava.RxTimer.RxAction;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.model.bean.TodayPopupModel;

@Route(name = "效果外化", path = "/maincomponent/todaypopup")
public class TodayPopupActivity extends BaseMvcActivity implements OnTouchListener {
    private static final long TIMER_MILLISECONDS = 2000;
    private static final long TIMER_TODAYPOPUP = 500;
    private static final String TIMER_TODAYPOPUPTYPE = "todayPopup";
    private static final String TIMER_TYPE = "ivLike";
    private int currentPosition;
    private TodayPopupModel data;
    private float downX;
    TextView tvContent;
    TextView xgnzPosition;
    TextView xgwhPosition;

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.TodayPopupActivity$1 */
    class AnonymousClass1 implements RxAction {
        final /* synthetic */ TodayPopupActivity this$0;
        final /* synthetic */ ImageView val$ivLike;
        final /* synthetic */ RelativeLayout val$rlLikeGif;

        AnonymousClass1(TodayPopupActivity todayPopupActivity, RelativeLayout relativeLayout, ImageView imageView) {
        }

        public void action(long j) {
        }
    }

    @SensorsDataInstrumented
    private /* synthetic */ void j(View view) {
    }

    @SensorsDataInstrumented
    private /* synthetic */ void l(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, View view) {
    }

    private /* synthetic */ void n() {
    }

    private void showTodaypopup() {
    }

    public void initBefore() {
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public void initView() {
    }

    public void initdata() {
    }

    public /* synthetic */ void k(View view) {
    }

    public /* synthetic */ void m(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, View view) {
    }

    public /* synthetic */ void o() {
    }

    protected void onDestroy() {
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return false;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        return false;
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
}