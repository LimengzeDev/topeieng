package com.tope365.readapp.skilllevel.en;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.skilllevel.cn.PowerValueChallengeDialog;
import com.tope365.readapp.skilllevel.cn.PowerValueChallengeDialog.onClickListener;
import com.tope365.readapp.skilllevel.cn.PowerValueDegreeModel;
import com.tope365.readapp.skilllevel.cn.PowerValueMainAdapter;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

@Route(name = "美国功力值首页", path = "/maincomponent/pmpowervaluemain")
public class PmPowerValueMainActivity extends BaseMvcActivity {
    private ImageView a;
    private RelativeLayout b;
    private TextView c;
    private TextView d;
    private TextView e;
    private LinearLayout f;
    private ListView g;
    private LinearLayout h;
    private TextView i;
    private LinearLayout j;
    private LinearLayout k;
    private PowerValueMainAdapter l;
    private ArrayList<String> m;
    private Timer n;
    private TimerTask o;
    private String p;
    private int q;
    private PowerValueDegreeModel r;
    private PowerValueChallengeDialog s;
    private LinearLayout t;
    private int u;
    private LinearLayout v;
    private int w;

    /* renamed from: com.tope365.readapp.skilllevel.en.PmPowerValueMainActivity$3 */
    class AnonymousClass3 implements onClickListener {
        final /* synthetic */ PmPowerValueReviewResponse a;
        final /* synthetic */ PmPowerValueMainActivity b;

        AnonymousClass3(PmPowerValueMainActivity pmPowerValueMainActivity, PmPowerValueReviewResponse pmPowerValueReviewResponse) {
        }

        public void accpet() {
        }
    }

    private void A(int i) {
    }

    private void B(String str, String str2) {
    }

    private void C() {
    }

    private void assignViews() {
    }

    static /* synthetic */ void k(PmPowerValueMainActivity pmPowerValueMainActivity, String str, String str2) {
    }

    static /* synthetic */ void l(PmPowerValueMainActivity pmPowerValueMainActivity, String str) {
    }

    static /* synthetic */ void r(PmPowerValueMainActivity pmPowerValueMainActivity) {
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
    private void s(java.util.ArrayList<com.tope365.readapp.skilllevel.PowerValueMainListModel> r8) {
        /*
        r7 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.en.PmPowerValueMainActivity.s(java.util.ArrayList):void");
    }

    private void showError() {
    }

    private void showList() {
    }

    private void showNone() {
    }

    private void stopTimer() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:2:0x0001 in {1, 3} preds:[]
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.computeDominators(Unknown Source:184)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:0)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private void t() {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x0018 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.en.PmPowerValueMainActivity.t():void");
    }

    private void u() {
    }

    private void v() {
    }

    private void w() {
    }

    private void x(String str) {
    }

    private void y() {
    }

    private void z() {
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

    protected void onPause() {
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