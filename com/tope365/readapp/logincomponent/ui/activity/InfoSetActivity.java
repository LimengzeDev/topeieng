package com.tope365.readapp.logincomponent.ui.activity;

import android.os.Bundle;
import android.view.View.OnClickListener;
import android.widget.TextView;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.widget.SureToSetDialog;
import com.readapp.basecommon.widget.SureToSetDialog.onClickListener;
import com.readapp.basecommon.widget.SureToSetExamTimeDialog;
import com.readapp.basecommon.widget.SureToSetZeroDialog;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.basecommonnet.retrofit.BaseModel;
import com.readapp.bean.LoginModel;
import com.readapp.common.mvvm.adapter.PagerFragmentAdapterKt;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.tope365.readapp.componentservice.login.bean.ExamDateModel;
import com.tope365.readapp.componentservice.login.bean.GradeInfo;
import com.tope365.readapp.logincomponent.listener.OnNextClickListener;
import com.tope365.readapp.logincomponent.model.bean.ZeroInfoBean;
import com.tope365.readapp.logincomponent.model.bean.ZeroInfoItem;
import com.tope365.readapp.logincomponent.ui.fragment.BasicsSetFragment;
import com.tope365.readapp.logincomponent.ui.fragment.ExamDateFragment;
import com.tope365.readapp.logincomponent.ui.fragment.GradeSetFragment;
import com.tope365.readapp.logincomponent.ui.fragment.TimeZoneSetFragment;
import com.tope365.readapp.logincomponent.ui.fragment.ZeroLevelSetFragment;
import com.tope365.readapp.logincomponent.ui.fragment.ZeroScoreSetFragment;
import com.tpln.refactor.databinding.LoginActivityUserInfoSetBinding;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import s.h.e.l.l.C;

@Route(name = "完善个人信息", path = "/logincomponent/infoset")
public class InfoSetActivity extends BaseBlueTitleActivity implements OnNextClickListener {
    private GradeSetFragment A;
    private ExamDateFragment B;
    private ZeroScoreSetFragment C;
    private ZeroLevelSetFragment D;
    private LoginActivityUserInfoSetBinding a;
    private PagerFragmentAdapterKt b;
    private SureToSetDialog c;
    private SureToSetZeroDialog d;
    private SureToSetExamTimeDialog e;
    private int f;
    private String g;
    private int h;
    public int i;
    public int j;
    public int k;
    private BasicsSetFragment k0;
    private boolean l;
    private String m;
    private int n;
    private GradeInfo o;
    private int p;
    private final ArrayList<Fragment> p0;
    private LoginModel q;
    private int r;
    private boolean s;
    private TimeZoneSetFragment t;
    private String u;
    private int u0;
    private String v;
    private ZeroInfoBean v0;
    private String w;
    private ZeroInfoItem w0;
    private String x;
    private onClickListener x0;
    private String y;
    private OnClickListener y0;
    private Map<String, ExamDateModel> z;
    private OnServerResponseListener z0;

    /* renamed from: com.tope365.readapp.logincomponent.ui.activity.InfoSetActivity$5 */
    class AnonymousClass5 implements OnServerResponseListener<ZeroInfoBean> {
        final /* synthetic */ ZeroInfoCallback a;
        final /* synthetic */ InfoSetActivity b;

        AnonymousClass5(InfoSetActivity infoSetActivity, ZeroInfoCallback zeroInfoCallback) {
        }

        public void error(int i, Throwable th) {
        }

        public void reTry(int i) {
        }

        public void success(int i, boolean z, BaseModel<ZeroInfoBean> baseModel) {
        }
    }

    @FunctionalInterface
    public interface ZeroInfoCallback {
        void apply(ZeroInfoBean zeroInfoBean);
    }

    static {
        C.i(167772173);
    }

    private void C() {
    }

    private String D() {
        return null;
    }

    private String E() {
        return null;
    }

    private Pair<String, String> F(ExamDateModel examDateModel) {
        return null;
    }

    private int H() {
        return 0;
    }

    private void I() {
    }

    private void J(List<GradeInfo> list) {
    }

    private boolean K() {
        return false;
    }

    private /* synthetic */ void L(ZeroInfoBean zeroInfoBean) {
    }

    private /* synthetic */ void N(ZeroInfoBean zeroInfoBean) {
    }

    private /* synthetic */ void P(ZeroInfoBean zeroInfoBean) {
    }

    private void R() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private void S(boolean r3) {
        /*
        r2 = this;
        return;	 Catch:{ Exception -> 0x0040 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.logincomponent.ui.activity.InfoSetActivity.S(boolean):void");
    }

    private void U(String str, String str2, String str3) {
    }

    private void V(String str, String str2, String str3) {
    }

    private void W(String str, String str2, String str3, String str4, String str5) {
    }

    private void X(String str, String str2, String str3) {
    }

    private void Y(ZeroInfoBean zeroInfoBean) {
    }

    static /* synthetic */ void n(InfoSetActivity infoSetActivity, String str, String str2, String str3) {
    }

    static /* synthetic */ void o(InfoSetActivity infoSetActivity, String str, String str2, String str3) {
    }

    static /* synthetic */ void q(InfoSetActivity infoSetActivity, boolean z) {
    }

    static /* synthetic */ void r(InfoSetActivity infoSetActivity, List list) {
    }

    static /* synthetic */ void s(InfoSetActivity infoSetActivity) {
    }

    public void G(int i, String str, ZeroInfoCallback zeroInfoCallback) {
    }

    public /* synthetic */ void M(ZeroInfoBean zeroInfoBean) {
    }

    public /* synthetic */ void O(ZeroInfoBean zeroInfoBean) {
    }

    public /* synthetic */ void Q(ZeroInfoBean zeroInfoBean) {
    }

    public void T(String str) {
    }

    public void init() {
    }

    public void onBackPressed() {
    }

    protected native void onCreate(Bundle bundle);

    protected void onDestroy() {
    }

    public void onNextClick(TextView textView, Fragment fragment) {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }
}