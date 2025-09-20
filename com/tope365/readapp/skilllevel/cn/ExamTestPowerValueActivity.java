package com.tope365.readapp.skilllevel.cn;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout.Tab;
import com.google.android.material.tabs.TabLayout.ViewPagerOnTabSelectedListener;
import com.readapp.basecommon.widget.SentenceHintDialog;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.ExamTestAdapter2;
import com.tope365.readapp.maincomponent.controller.adapter.ExamTestFragmentAdapter;
import com.tope365.readapp.maincomponent.model.bean.ExamTestModel1;
import com.tope365.readapp.maincomponent.model.bean.ExamTestModel1.ExerciseListBean;
import com.tope365.readapp.maincomponent.ui.fragment.ExamTestTabFragment;
import com.tope365.readapp.maincomponent.ui.view.ExamVDHLayout;
import com.tope365.readapp.maincomponent.ui.view.helper.DefaultItemTouchHelper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

@Route(name = "中国功力值习题", path = "/maincomponent/powervalueexamtest")
public class ExamTestPowerValueActivity extends BaseMvcActivity {
    private String A;
    private TextView A0;
    private int B;
    private TabLayout B0;
    private DefaultItemTouchHelper C;
    private TabLayout C0;
    private SentenceHintDialog D;
    private ViewPager D0;
    private ArrayList<ExamTestTabFragment> E0;
    private ExamTestFragmentAdapter F0;
    private LinearLayout G0;
    private RelativeLayout H0;
    private RelativeLayout I0;
    private int J0;
    private RelativeLayout K0;
    private TextView L0;
    private TextView M0;
    private RelativeLayout N0;
    private TextView O0;
    private TextView P0;
    private boolean Q0;
    private int R0;
    int S0;
    int T0;
    private ArrayList<Integer> U0;
    private TextView a;
    private TextView b;
    private TextView c;
    private LinearLayout d;
    private RecyclerView e;
    private LinearLayout f;
    private RelativeLayout g;
    private TextView h;
    private int i;
    private int j;
    private int k;
    private Handler k0;
    private Timer l;
    private TimerTask m;
    private SimpleDateFormat n;
    private TextView o;
    private String p;
    private ImageView p0;
    private ExamTestAdapter2 q;
    private ArrayList<Integer> r;
    private ArrayList<Long> s;
    private String t;
    private List<ExerciseListBean> u;
    private FrameLayout u0;
    private View v;
    private ImageView v0;
    private String w;
    private LinearLayout w0;
    private String x;
    private RelativeLayout x0;
    private String y;
    private ExamVDHLayout y0;
    private int z;
    private ScrollView z0;

    /* renamed from: com.tope365.readapp.skilllevel.cn.ExamTestPowerValueActivity$11 */
    class AnonymousClass11 extends ViewPagerOnTabSelectedListener {
        final /* synthetic */ ExamTestPowerValueActivity a;

        AnonymousClass11(ExamTestPowerValueActivity examTestPowerValueActivity, ViewPager viewPager) {
        }

        public void onTabSelected(Tab tab) {
        }
    }

    /* renamed from: com.tope365.readapp.skilllevel.cn.ExamTestPowerValueActivity$3 */
    class AnonymousClass3 implements OnClickListener {
        final /* synthetic */ PowerValueReviewModel a;
        final /* synthetic */ ExamTestPowerValueActivity b;

        AnonymousClass3(ExamTestPowerValueActivity examTestPowerValueActivity, PowerValueReviewModel powerValueReviewModel) {
        }

        @SensorsDataInstrumented
        public void onClick(View view) {
        }
    }

    /* renamed from: com.tope365.readapp.skilllevel.cn.ExamTestPowerValueActivity$8 */
    class AnonymousClass8 extends ViewPagerOnTabSelectedListener {
        final /* synthetic */ ExamTestPowerValueActivity a;

        AnonymousClass8(ExamTestPowerValueActivity examTestPowerValueActivity, ViewPager viewPager) {
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0001
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:51)
            	at jadx.core.ProcessClass.process(Unknown Source:54)
            	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
            	at jadx.api.JavaClass.decompile(Unknown Source:19)
            */
        public void onTabSelected(com.google.android.material.tabs.TabLayout.Tab r3) {
            /*
            r2 = this;
            return;	 Catch:{ Exception -> 0x001f }
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.ExamTestPowerValueActivity.8.onTabSelected(com.google.android.material.tabs.TabLayout$Tab):void");
        }
    }

    static /* synthetic */ void A(ExamTestPowerValueActivity examTestPowerValueActivity, View view, int i, int i2, boolean z) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0002
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private java.util.List AnalyzeAnswer() {
        /*
        r11 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.ExamTestPowerValueActivity.AnalyzeAnswer():java.util.List");
    }

    private void C(PowerValueResultModel powerValueResultModel) {
    }

    private void D(ExamTestModel1 examTestModel1) {
    }

    private void E(ExamTestModel1 examTestModel1) {
    }

    private void F(ExamTestModel1 examTestModel1) {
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
    private void G(com.tope365.readapp.maincomponent.model.bean.ExamTestModel1 r13) {
        /*
        r12 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.ExamTestPowerValueActivity.G(com.tope365.readapp.maincomponent.model.bean.ExamTestModel1):void");
    }

    private void H(int i) {
    }

    private void I() {
    }

    private void J() {
    }

    private void assignViews() {
    }

    static /* synthetic */ void k(ExamTestPowerValueActivity examTestPowerValueActivity) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:3:0x0002
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private android.view.View makePaixuTabView(int r7) {
        /*
        r6 = this;
        r0 = 0;
        return r0;	 Catch:{ Exception -> 0x0010 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.ExamTestPowerValueActivity.makePaixuTabView(int):android.view.View");
    }

    private View makeTabView(int i) {
        return null;
    }

    private void requestMeasure() {
    }

    private void showAnalyzeResult() {
    }

    private void showData(String str) {
    }

    private void showError() {
    }

    private void showExitDialog() {
    }

    private void showNone() {
    }

    private void stopTimer() {
    }

    static /* synthetic */ void t(ExamTestPowerValueActivity examTestPowerValueActivity) {
    }

    private void timeCast() {
    }

    private void toGetTestInfo() {
    }

    private void toUpdate() {
    }

    static /* synthetic */ void u(ExamTestPowerValueActivity examTestPowerValueActivity) {
    }

    private void updateTabView(View view, int i, int i2, boolean z) {
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    public void onBackPressed() {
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
    @com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
    public void onClick(android.view.View r5) {
        /*
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.ExamTestPowerValueActivity.onClick(android.view.View):void");
    }

    protected void onDestroy() {
    }

    protected void onPause() {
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
    public <E> void onSuccess(int r2, java.lang.String r3, E r4) {
        /*
        r1 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.ExamTestPowerValueActivity.onSuccess(int, java.lang.String, java.lang.Object):void");
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void onfail(int i, String str) {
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

    public void showDialogOne(String str, boolean z) {
    }

    public void showDialogTwo(String str, boolean z) {
    }
}