package com.tope365.readapp.skilllevel.cn;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.skilllevel.cn.PowerValueChallengeDialog.onClickListener;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

@Route(name = "中国功力值主页", path = "/maincomponent/powervaluemain")
public class PowerValueMainActivity extends BaseMvcActivity {
    private ImageView a;
    private RelativeLayout b;
    private TextView c;
    private TextView d;
    private TextView e;
    private ImageView f;
    private ListView g;
    private LinearLayout h;
    private TextView i;
    private LinearLayout j;
    private LinearLayout k;
    private PowerValueMainAdapter l;
    private ArrayList<String> m;
    private Timer n;
    private TimerTask o;
    private PowerValueRankDialog p;
    private int q;
    private String r;
    private int s;
    private PowerValueDegreeModel t;
    private PowerValueChallengeDialog u;
    private LinearLayout v;
    private int w;
    private int x;

    /* renamed from: com.tope365.readapp.skilllevel.cn.PowerValueMainActivity$4 */
    class AnonymousClass4 implements onClickListener {
        final /* synthetic */ PowerValueChallengeResponse a;
        final /* synthetic */ PowerValueMainActivity b;

        AnonymousClass4(PowerValueMainActivity powerValueMainActivity, PowerValueChallengeResponse powerValueChallengeResponse) {
        }

        public void accpet() {
        }
    }

    private void A() {
    }

    private void B(String str) {
    }

    private void C() {
    }

    private void D() {
    }

    private void E(int i) {
    }

    private void F(String str, String str2) {
    }

    private void G() {
    }

    private void assignViews() {
    }

    static /* synthetic */ void k(PowerValueMainActivity powerValueMainActivity, String str, String str2) {
    }

    static /* synthetic */ void l(PowerValueMainActivity powerValueMainActivity, String str) {
    }

    static /* synthetic */ void n(PowerValueMainActivity powerValueMainActivity, int i) {
    }

    private void showError() {
    }

    private void showList() {
    }

    private void showNone() {
    }

    private void stopTimer() {
    }

    static /* synthetic */ void t(PowerValueMainActivity powerValueMainActivity) {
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
    private void u(java.util.ArrayList<com.tope365.readapp.skilllevel.PowerValueMainListModel> r8) {
        /*
        r7 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.PowerValueMainActivity.u(java.util.ArrayList):void");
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
    private void v() {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x0018 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.PowerValueMainActivity.v():void");
    }

    private /* synthetic */ void w() {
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

    public /* synthetic */ void x() {
    }
}