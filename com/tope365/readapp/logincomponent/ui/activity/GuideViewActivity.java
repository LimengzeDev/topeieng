package com.tope365.readapp.logincomponent.ui.activity;

import android.annotation.SuppressLint;
import android.media.MediaPlayer;
import android.os.Handler;
import android.view.KeyEvent;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.books.dialog.KnowledgeGuideDialog;
import com.tpln.evaluation.provider.EvaluationProvider;
import com.tpln.view.widget.video.FullScreenVideoView;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Unit;
import kotlin.jvm.JvmField;

@Route(name = "引导页", path = "/logincomponent/guideview")
public class GuideViewActivity extends BaseMvcActivity {
    private KnowledgeGuideDialog a;
    private TextView b;
    private boolean c;
    private int d;
    private FullScreenVideoView e;
    @Autowired(name = "/enread/evaluation_impl")
    @JvmField
    EvaluationProvider evaluationProvider;
    private RelativeLayout f;
    private Timer g;
    private boolean h;
    private int i;
    private boolean j;
    protected boolean k;
    protected boolean l;
    private String m;
    private TimerTask n;
    @SuppressLint({"HandlerLeak"})
    private Handler o;

    private void D() {
    }

    private void E() {
    }

    private void initVideo() {
    }

    static /* synthetic */ void o(GuideViewActivity guideViewActivity) {
    }

    static /* synthetic */ void q(GuideViewActivity guideViewActivity) {
    }

    private void r() {
    }

    private /* synthetic */ void t(MediaPlayer mediaPlayer) {
    }

    private /* synthetic */ void v(MediaPlayer mediaPlayer) {
    }

    private /* synthetic */ Unit x(String str) {
        return null;
    }

    private /* synthetic */ Unit z(Integer num) {
        return null;
    }

    public /* synthetic */ Unit A(Integer num) {
        return null;
    }

    public void B() {
    }

    public void C() {
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    protected void onDestroy() {
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return false;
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
    public <E> void onSuccess(int r4, java.lang.String r5, E r6) {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.logincomponent.ui.activity.GuideViewActivity.onSuccess(int, java.lang.String, java.lang.Object):void");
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
    public void onfail(int r1, java.lang.String r2) {
        /*
        r0 = this;
        return;	 Catch:{ Exception -> 0x0004 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.logincomponent.ui.activity.GuideViewActivity.onfail(int, java.lang.String):void");
    }

    public void reflash() {
    }

    protected void s() {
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

    public /* synthetic */ void u(MediaPlayer mediaPlayer) {
    }

    public /* synthetic */ void w(MediaPlayer mediaPlayer) {
    }

    public /* synthetic */ Unit y(String str) {
        return null;
    }
}