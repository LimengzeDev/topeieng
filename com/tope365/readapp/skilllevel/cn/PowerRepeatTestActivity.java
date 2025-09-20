package com.tope365.readapp.skilllevel.cn;

import android.content.BroadcastReceiver;
import android.media.MediaPlayer;
import android.media.MediaPlayer.OnCompletionListener;
import android.media.MediaPlayer.OnErrorListener;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.commonutils.File.BaseFileUtils.OnFileZipListener;
import com.readapp.basecommon.commonutils.File.BaseFileUtils.UnZipListener;
import com.readapp.basecommon.commonutils.download.FileDownLoaderUtils.OnDownLoadListener;
import com.readapp.basecommon.database.PutReadStatusModel;
import com.readapp.basecommon.widget.BaseDialog;
import com.readapp.basecommon.widget.SentenceHintDialog;
import com.readapp.basecommon.widget.SentenceHintDialog.OnDialogClickListener;
import com.readapp.basecommon.widget.SentenceHintDialog.TDialogClickEvent;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.componentservice.main.bean.ReadStatusModel;
import com.tope365.readapp.maincomponent.controller.adapter.StudyCenterListViewNewAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.StudyCenterListViewNewAdapter.getLongClickListener;
import com.tope365.readapp.maincomponent.model.bean.AddAndDeleLabelModel;
import com.tope365.readapp.maincomponent.model.bean.TranslateModel;
import com.tope365.readapp.maincomponent.model.bean.UnderlineWord;
import com.tope365.readapp.maincomponent.ui.view.DictContentDialog;
import com.tope365.readapp.maincomponent.ui.view.UpdateLevelDialog;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.OnMoreDialogClickListener;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.TMoreDialogClickEvent;
import com.tope365.readapp.maincomponent.ui.view.olddialog.LookUpDialog;
import com.tope365.readapp.maincomponent.ui.view.popupwindow.CollectPopupWindow;
import com.tpln.core.utils.tts.TextToSpeechProxy;
import com.tpln.xsengine.interfaces.TPXsEngineListener;
import io.realm.RealmResults;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import kotlin.Unit;

@Route(name = "中国功力值读书", path = "/enread/powerrepeattest")
public class PowerRepeatTestActivity extends BaseMvcActivity implements OnClickListener, getLongClickListener {
    private static boolean j2 = false;
    private static String k2 = "0";
    private String A;
    private boolean A0;
    private TextView A1;
    private String B;
    private boolean B0;
    private TextView B1;
    private String C;
    private boolean C0;
    private boolean C1;
    private String D;
    private boolean D0;
    private int D1;
    private boolean E0;
    private int E1;
    private boolean F0;
    private int F1;
    private boolean G0;
    private boolean G1;
    private boolean H0;
    private TextToSpeechProxy H1;
    private List<HashMap<String, String>> I0;
    private final MyUpZipHandler I1;
    private List<Map<String, Object>> J0;
    private String J1;
    private ArrayList<Integer> K0;
    private TextView K1;
    private HashMap<Integer, Boolean> L0;
    private String L1;
    private AddAndDeleLabelModel M0;
    private SpannableStringBuilder M1;
    private File N0;
    private boolean N1;
    private FileInputStream O0;
    private boolean O1;
    private TextView P0;
    Runnable P1;
    private ImageView Q0;
    private Timer Q1;
    private ImageView R0;
    private String R1;
    private ImageView S0;
    private String S1;
    private ImageView T0;
    private String T1;
    private ImageView U0;
    private String U1;
    private ImageView V0;
    private String V1;
    private RelativeLayout W0;
    private String W1;
    private RelativeLayout X0;
    private TranslateModel X1;
    private LinearLayout Y0;
    private int Y1;
    private LinearLayout Z0;
    private String Z1;
    private int a;
    private ListView a1;
    private String a2;
    private int b;
    private ReadStatusModel b1;
    private String b2;
    private int c;
    private StudyCenterListViewNewAdapter c1;
    private int c2;
    private int d;
    private MediaPlayer d1;
    public BroadcastReceiver d2;
    private int e;
    private LookUpDialog e1;
    private long e2;
    private int f;
    private DictContentDialog f1;
    private long f2;
    private int g;
    private UpdateLevelDialog g1;
    private int g2;
    private int h;
    private SentenceHintDialog h1;
    boolean h2;
    private String i;
    private boolean i1;
    private final TPXsEngineListener i2;
    private int j;
    private CollectPopupWindow j1;
    private int k;
    private String k0;
    private Handler k1;
    private int l;
    private String l1;
    private int m;
    private int m1;
    private int n;
    private String n1;
    private int o;
    private BaseDialog o1;
    private int p;
    private String p0;
    private boolean p1;
    private int q;
    private String q1;
    private int r;
    private TextView r1;
    private String s;
    private RelativeLayout s1;
    private int t;
    private PowerValueDialog t1;
    private int u;
    private long u0;
    private String u1;
    private int v;
    private long v0;
    private String v1;
    private int w;
    private long w0;
    private int w1;
    private String x;
    private boolean x0;
    private boolean x1;
    private String y;
    private boolean y0;
    private ImageView y1;
    private String z;
    private boolean z0;
    private RelativeLayout z1;

    /* renamed from: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity$10 */
    class AnonymousClass10 implements OnMoreDialogClickListener {
        final /* synthetic */ String a;
        final /* synthetic */ PowerRepeatTestActivity b;

        AnonymousClass10(PowerRepeatTestActivity powerRepeatTestActivity, String str) {
        }

        public void onDialogClick(TMoreDialogClickEvent tMoreDialogClickEvent, Object obj) {
        }
    }

    /* renamed from: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity$12 */
    class AnonymousClass12 implements Runnable {
        final /* synthetic */ UnderlineWord a;
        final /* synthetic */ PowerRepeatTestActivity b;

        AnonymousClass12(PowerRepeatTestActivity powerRepeatTestActivity, UnderlineWord underlineWord) {
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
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
        public void run() {
            /*
            r13 = this;
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity.12.run():void");
        }
    }

    /* renamed from: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity$1 */
    class AnonymousClass1 implements OnDialogClickListener {
        final /* synthetic */ String a;
        final /* synthetic */ PowerRepeatTestActivity b;

        AnonymousClass1(PowerRepeatTestActivity powerRepeatTestActivity, String str) {
        }

        public void onDialogClick(TDialogClickEvent tDialogClickEvent) {
        }
    }

    /* renamed from: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity$20 */
    class AnonymousClass20 implements OnFileZipListener {
        final /* synthetic */ ReadStatusModel a;
        final /* synthetic */ UnZipListener b;
        final /* synthetic */ PowerRepeatTestActivity c;

        AnonymousClass20(PowerRepeatTestActivity powerRepeatTestActivity, ReadStatusModel readStatusModel, UnZipListener unZipListener) {
        }

        public void zipPath(String str) {
        }
    }

    /* renamed from: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity$21 */
    class AnonymousClass21 implements OnDownLoadListener {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ PowerRepeatTestActivity e;

        AnonymousClass21(PowerRepeatTestActivity powerRepeatTestActivity, String str, String str2, int i, String str3) {
        }

        public void completed() {
        }

        public void error(Throwable th) {
        }

        public void onPause() {
        }

        public void progress(int i) {
        }
    }

    /* renamed from: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity$25 */
    class AnonymousClass25 implements OnCompletionListener {
        final /* synthetic */ String a;
        final /* synthetic */ PowerRepeatTestActivity b;

        AnonymousClass25(PowerRepeatTestActivity powerRepeatTestActivity, String str) {
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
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
        public void onCompletion(android.media.MediaPlayer r6) {
            /*
            r5 = this;
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity.25.onCompletion(android.media.MediaPlayer):void");
        }
    }

    /* renamed from: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity$26 */
    class AnonymousClass26 implements OnErrorListener {
        final /* synthetic */ String a;
        final /* synthetic */ PowerRepeatTestActivity b;

        AnonymousClass26(PowerRepeatTestActivity powerRepeatTestActivity, String str) {
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0002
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
        public boolean onError(android.media.MediaPlayer r5, int r6, int r7) {
            /*
            r4 = this;
            r0 = 0;
            return r0;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity.26.onError(android.media.MediaPlayer, int, int):boolean");
        }
    }

    /* renamed from: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity$28 */
    class AnonymousClass28 implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ PowerRepeatTestActivity b;

        AnonymousClass28(PowerRepeatTestActivity powerRepeatTestActivity, int i) {
        }

        public void run() {
        }
    }

    /* renamed from: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity$2 */
    class AnonymousClass2 implements OnDialogClickListener {
        final /* synthetic */ String a;
        final /* synthetic */ PowerRepeatTestActivity b;

        AnonymousClass2(PowerRepeatTestActivity powerRepeatTestActivity, String str) {
        }

        public void onDialogClick(TDialogClickEvent tDialogClickEvent) {
        }
    }

    /* renamed from: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity$8 */
    class AnonymousClass8 implements OnClickListener {
        final /* synthetic */ PowerValueReviewModel a;
        final /* synthetic */ PowerRepeatTestActivity b;

        AnonymousClass8(PowerRepeatTestActivity powerRepeatTestActivity, PowerValueReviewModel powerValueReviewModel) {
        }

        @SensorsDataInstrumented
        public void onClick(View view) {
        }
    }

    private static class MyUpZipHandler extends Handler {
        private final WeakReference<PowerRepeatTestActivity> a;

        public MyUpZipHandler(PowerRepeatTestActivity powerRepeatTestActivity) {
        }

        public void handleMessage(Message message) {
        }
    }

    static /* synthetic */ void A0(PowerRepeatTestActivity powerRepeatTestActivity) {
    }

    private void A1(ReadStatusModel readStatusModel, UnZipListener unZipListener) {
    }

    static /* synthetic */ void B(PowerRepeatTestActivity powerRepeatTestActivity) {
    }

    private void B1() {
    }

    private /* synthetic */ Unit E1(Object obj) {
        return null;
    }

    static /* synthetic */ void F(PowerRepeatTestActivity powerRepeatTestActivity, ReadStatusModel readStatusModel, UnZipListener unZipListener) {
    }

    private /* synthetic */ Unit G1(Object obj) {
        return null;
    }

    private /* synthetic */ Unit I1(Object obj) {
        return null;
    }

    private /* synthetic */ Unit K1(Object obj) {
        return null;
    }

    static /* synthetic */ void M1() {
    }

    static /* synthetic */ void N(PowerRepeatTestActivity powerRepeatTestActivity, String str, String str2, String str3) {
    }

    private void N1(int i, double d, int i2) {
    }

    static /* synthetic */ void O(PowerRepeatTestActivity powerRepeatTestActivity, String str, String str2, String str3, int i, String str4) {
    }

    private void O1() {
    }

    static /* synthetic */ void P(PowerRepeatTestActivity powerRepeatTestActivity) {
    }

    private void P1(RealmResults<PutReadStatusModel> realmResults, boolean z) {
    }

    static /* synthetic */ void Q(PowerRepeatTestActivity powerRepeatTestActivity, int i) {
    }

    private void R1(int i) {
    }

    private void S1() {
    }

    private void W1(UnderlineWord underlineWord) {
    }

    private void X1(int i) {
    }

    private void Y1() {
    }

    private void Z1() {
    }

    private void assignViews() {
    }

    static /* synthetic */ void c1(PowerRepeatTestActivity powerRepeatTestActivity, int i) {
    }

    private void f2() {
    }

    /*  JADX ERROR: NullPointerException in pass: BlockSplitter
        java.lang.NullPointerException: Attempt to invoke virtual method 'boolean jadx.core.dex.attributes.AttrNode.contains(jadx.core.dex.attributes.AType)' on a null object reference
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.connectExceptionHandlers(Unknown Source:64)
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.setupConnections(Unknown Source:58)
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.splitBasicBlocks(Unknown Source:22)
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.visit(Unknown Source:13)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private int getSentenceNum(java.lang.String r12, int r13, java.lang.String r14, java.lang.String r15) {
        /*
        r11 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity.getSentenceNum(java.lang.String, int, java.lang.String, java.lang.String):int");
    }

    static /* synthetic */ void h0(PowerRepeatTestActivity powerRepeatTestActivity, String str) {
    }

    private void j(String str) {
    }

    private void k() {
    }

    private void l() {
    }

    static /* synthetic */ void n0(PowerRepeatTestActivity powerRepeatTestActivity) {
    }

    static /* synthetic */ void o1(PowerRepeatTestActivity powerRepeatTestActivity) {
    }

    static /* synthetic */ void p1(PowerRepeatTestActivity powerRepeatTestActivity) {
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
    private void play() {
        /*
        r15 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity.play():void");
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
    private void playNotification(java.lang.String r12) {
        /*
        r11 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity.playNotification(java.lang.String):void");
    }

    private void positionHide(String str, int i, int i2) {
    }

    private void procReadOver() {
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
    private void readUserAgreementFromAsset(java.lang.String r11, java.lang.String r12, java.lang.String r13) {
        /*
        r10 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity.readUserAgreementFromAsset(java.lang.String, java.lang.String, java.lang.String):void");
    }

    private int removeReadedBook(String str) {
        return 0;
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
    private int removeReadedBookZIP(java.lang.String r9) {
        /*
        r8 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity.removeReadedBookZIP(java.lang.String):int");
    }

    static /* synthetic */ void s(PowerRepeatTestActivity powerRepeatTestActivity, String str, int i, int i2) {
    }

    private void setFavoriteStatus() {
    }

    private void showExitDialog() {
    }

    private void showPassDialog() {
    }

    private void showReportDialog() {
    }

    private void startXS(String str) {
    }

    private void stopXsEngineOutResult() {
    }

    private void timerTaskUpdateCancel() {
    }

    static /* synthetic */ void u(PowerRepeatTestActivity powerRepeatTestActivity) {
    }

    private void u1(PowerValueResultModel powerValueResultModel) {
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
    private void updateProgressDialog(int r4) {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x0028 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity.updateProgressDialog(int):void");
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
    private void v1(java.util.List<java.util.HashMap<java.lang.String, java.lang.String>> r10) {
        /*
        r9 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity.v1(java.util.List):void");
    }

    private void w1(int i) {
    }

    private void x1(String str, String str2, String str3, int i, String str4) {
    }

    private void y1(String str) {
    }

    static /* synthetic */ void z(PowerRepeatTestActivity powerRepeatTestActivity) {
    }

    private int z1() {
        return 0;
    }

    public void C1() {
    }

    public TranslateModel D1(Bundle bundle, int i) {
        return null;
    }

    public /* synthetic */ Unit F1(Object obj) {
        return null;
    }

    public /* synthetic */ Unit H1(Object obj) {
        return null;
    }

    public /* synthetic */ Unit J1(Object obj) {
        return null;
    }

    public /* synthetic */ Unit L1(Object obj) {
        return null;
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
    public void Q1() {
        /*
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity.Q1():void");
    }

    public void T1() {
    }

    public void U1(String str) {
    }

    public void V1() {
    }

    public void a2() {
    }

    public void allSentence(String str, TextView textView, String str2, SpannableStringBuilder spannableStringBuilder) {
    }

    public void b2(int i) {
    }

    public void c2() {
    }

    public void d2() {
    }

    public void e2(int i) {
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    public void onBackPressed() {
    }

    @SensorsDataInstrumented
    public void onClick(View view) {
    }

    public void onDestroy() {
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
    public void onPause() {
        /*
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity.onPause():void");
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
    public <E> void onSuccess(int r7, java.lang.String r8, E r9) {
        /*
        r6 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity.onSuccess(int, java.lang.String, java.lang.Object):void");
    }

    public void onfail(int i, String str) {
    }

    public void r1() {
    }

    public void reflash() {
    }

    public void s1(TextView textView, String str, SpannableStringBuilder spannableStringBuilder) {
    }

    public boolean setHasWL() {
        return true;
    }

    public void setStartReading(boolean z) {
    }

    public String setTag() {
        return null;
    }

    public int setXMLView() {
        return 0;
    }

    public void showDialogOne(String str, boolean z) {
    }

    public void t1() {
    }
}