package com.tope365.readapp.books.listen;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.content.BroadcastReceiver;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.commonutils.File.BaseFileUtils.OnFileZipListener;
import com.readapp.basecommon.commonutils.download.FileDownLoaderUtils.OnDownLoadListener;
import com.readapp.basecommonnet.retrofit.newModel.CommonListenData;
import com.readapp.basecommonnet.retrofit.newModel.Recommend;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.books.viewModel.BookViewModel;
import com.tope365.readapp.maincomponent.controller.adapter.ListenBookListViewAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.ListenBookListViewAdapter.getLongClickListener;
import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import s.h.e.l.l.C;

@Route(name = "书籍聆听", path = "/enread/listenbook")
public class ListenBookActivity extends BaseMvcActivity implements OnClickListener, getLongClickListener {
    private boolean A;
    private File A0;
    private boolean B;
    private FileInputStream B0;
    private boolean C;
    private TextView C0;
    private LottieAnimationView D;
    private TextView D0;
    private RelativeLayout E0;
    private RelativeLayout F0;
    private RelativeLayout G0;
    private List<HashMap<String, String>> H0;
    private List<Map<String, Object>> I0;
    private ListenBookListViewAdapter J0;
    private ListView K0;
    private long L0;
    private long M0;
    private long N0;
    private int O0;
    private Handler P0;
    public BroadcastReceiver Q0;
    private int R0;
    private BookViewModel a;
    private String b;
    private int c;
    private int d;
    private int e;
    private int f;
    private long g;
    private int h;
    private int i;
    private int j;
    private int k;
    private ImageView k0;
    private int l;
    private int m;
    private int n;
    private String o;
    private String p;
    private ImageView p0;
    private String q;
    private String r;
    private String s;
    private String t;
    private String u;
    private ImageView u0;
    private String v;
    private ImageView v0;
    private String w;
    private ImageView w0;
    private boolean x;
    private ImageView x0;
    private boolean y;
    private MediaPlayer y0;
    private boolean z;
    private RelativeLayout z0;

    /* renamed from: com.tope365.readapp.books.listen.ListenBookActivity$2 */
    class AnonymousClass2 extends Handler {
        final /* synthetic */ ListenBookActivity a;

        AnonymousClass2(ListenBookActivity listenBookActivity, Looper looper) {
        }

        public void handleMessage(Message message) {
        }
    }

    /* renamed from: com.tope365.readapp.books.listen.ListenBookActivity$6 */
    class AnonymousClass6 implements OnFileZipListener {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ OnFileZipListener c;
        final /* synthetic */ ListenBookActivity d;

        AnonymousClass6(ListenBookActivity listenBookActivity, String str, String str2, OnFileZipListener onFileZipListener) {
        }

        public void zipPath(String str) {
        }
    }

    /* renamed from: com.tope365.readapp.books.listen.ListenBookActivity$7 */
    class AnonymousClass7 implements OnDownLoadListener {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;
        final /* synthetic */ String e;
        final /* synthetic */ ListenBookActivity f;

        AnonymousClass7(ListenBookActivity listenBookActivity, String str, String str2, String str3, int i, String str4) {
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

    /* renamed from: com.tope365.readapp.books.listen.ListenBookActivity$8 */
    class AnonymousClass8 implements AnimatorListener {
        final /* synthetic */ boolean a;
        final /* synthetic */ ListenBookActivity b;

        AnonymousClass8(ListenBookActivity listenBookActivity, boolean z) {
        }

        public void onAnimationCancel(Animator animator) {
        }

        public void onAnimationEnd(Animator animator) {
        }

        public void onAnimationRepeat(Animator animator) {
        }

        public void onAnimationStart(Animator animator) {
        }
    }

    public interface OnLoadListner {
        void onSuccess();
    }

    static {
        C.i(167772170);
        Class cls = ListenBookActivity.class;
    }

    static /* synthetic */ void E(ListenBookActivity listenBookActivity, String str, String str2, String str3, int i, String str4, String str5) {
    }

    static /* synthetic */ void X(ListenBookActivity listenBookActivity, String str, int i, int i2) {
    }

    private void Y(String str, String str2, String str3, OnFileZipListener onFileZipListener) {
    }

    private void Z(Recommend recommend) {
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
    private void a0(int r7, java.lang.String r8) {
        /*
        r6 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.books.listen.ListenBookActivity.a0(int, java.lang.String):void");
    }

    private void assignViews() {
    }

    private /* synthetic */ Unit b0(CommonListenData commonListenData) {
        return null;
    }

    private void changeListenMode() {
    }

    private /* synthetic */ Unit d0(CommonListenData commonListenData) {
        return null;
    }

    private void downloadBook(String str, String str2, String str3, int i, String str4, String str5) {
    }

    private /* synthetic */ void f0(int i, String str) {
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
    private int getSentenceNum(java.lang.String r12, int r13, java.lang.String r14, java.lang.String r15) {
        /*
        r11 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.books.listen.ListenBookActivity.getSentenceNum(java.lang.String, int, java.lang.String, java.lang.String):int");
    }

    private /* synthetic */ Unit h0(Recommend recommend) {
        return null;
    }

    private /* synthetic */ Unit j0(Recommend recommend) {
        return null;
    }

    static /* synthetic */ void l0(String str) {
    }

    private void loadDataBook() {
    }

    private /* synthetic */ void m0(String str) {
    }

    static /* synthetic */ void n(ListenBookActivity listenBookActivity) {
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
    private /* synthetic */ void o0(java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
        r8 = this;
        return;	 Catch:{ Exception -> 0x004a }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.books.listen.ListenBookActivity.o0(java.lang.String, java.lang.String, java.lang.String):void");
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
        r11 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.books.listen.ListenBookActivity.play():void");
    }

    private void playFavoriteAnim(boolean z) {
    }

    private void positionHide(String str, int i, int i2) {
    }

    private void procReadOver() {
    }

    private void q0(int i, String str) {
    }

    private void r0(int i, String str) {
    }

    private void readUserAgreementFromAsset(String str, String str2, String str3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.books.listen.ListenBookActivity.removeReadedBookZIP(java.lang.String):int");
    }

    static /* synthetic */ void s(ListenBookActivity listenBookActivity, int i, int i2) {
    }

    private void s0(int i, int i2) {
    }

    private void setFavoriteStatus() {
    }

    private void showExitDialog() {
    }

    static /* synthetic */ void z(ListenBookActivity listenBookActivity, String str, String str2, String str3) {
    }

    public void allSentence(String str) {
    }

    public /* synthetic */ Unit c0(CommonListenData commonListenData) {
        return null;
    }

    public /* synthetic */ Unit e0(CommonListenData commonListenData) {
        return null;
    }

    public /* synthetic */ void g0(int i, String str) {
    }

    public /* synthetic */ Unit i0(Recommend recommend) {
        return null;
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    public /* synthetic */ Unit k0(Recommend recommend) {
        return null;
    }

    public /* synthetic */ void n0(String str) {
    }

    public void onBackPressed() {
    }

    @SensorsDataInstrumented
    public void onClick(View view) {
    }

    protected native void onCreate(Bundle bundle);

    protected void onDestroy() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.books.listen.ListenBookActivity.onPause():void");
    }

    protected void onResume() {
    }

    public <E> void onSuccess(int i, String str, E e) {
    }

    public void onfail(int i, String str) {
    }

    public /* synthetic */ void p0(String str, String str2, String str3) {
    }

    public void reflash() {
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
}