package com.tope365.readapp.maincomponent.ui.activity.help;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.tpln.module.devLog.xsengine.UploadFileBean;
import com.tpln.refactor.databinding.HelpActivityMainAboutBinding;
import kotlin.Unit;
import s.h.e.l.l.C;

@Route(name = "关于我们", path = "/maincomponent/mainabout")
public class MainAboutActivity extends BaseBlueTitleActivity {
    private HelpActivityMainAboutBinding binding;
    private int clickPwdCount;
    long[] counts;
    private long[] mHints;
    private OnClickListener mOnClickListener;

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.help.MainAboutActivity$2 */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ MainAboutActivity this$0;
        final /* synthetic */ UploadFileBean val$uploadFileBean;

        AnonymousClass2(MainAboutActivity mainAboutActivity, UploadFileBean uploadFileBean) {
        }

        public void run() {
        }
    }

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.help.MainAboutActivity$3 */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ MainAboutActivity this$0;
        final /* synthetic */ String val$s;

        AnonymousClass3(MainAboutActivity mainAboutActivity, String str) {
        }

        public void run() {
        }
    }

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.help.MainAboutActivity$4 */
    class AnonymousClass4 implements Runnable {
        final /* synthetic */ MainAboutActivity this$0;
        final /* synthetic */ String val$s;

        AnonymousClass4(MainAboutActivity mainAboutActivity, String str) {
        }

        public void run() {
        }
    }

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.help.MainAboutActivity$5 */
    class AnonymousClass5 implements Runnable {
        final /* synthetic */ MainAboutActivity this$0;
        final /* synthetic */ UploadFileBean val$uploadFileBean;

        AnonymousClass5(MainAboutActivity mainAboutActivity, UploadFileBean uploadFileBean) {
        }

        public void run() {
        }
    }

    static {
        C.i(167772177);
    }

    private /* synthetic */ void B() {
    }

    private /* synthetic */ Unit D(UploadFileBean uploadFileBean) {
        return null;
    }

    private /* synthetic */ Unit F(String str) {
        return null;
    }

    private /* synthetic */ Unit H(String str) {
        return null;
    }

    private /* synthetic */ boolean a(View view) {
        return false;
    }

    static /* synthetic */ void access$000(MainAboutActivity mainAboutActivity) {
    }

    static /* synthetic */ void access$100(MainAboutActivity mainAboutActivity) {
    }

    static /* synthetic */ void access$700(MainAboutActivity mainAboutActivity) {
    }

    private /* synthetic */ void c(UploadFileBean uploadFileBean) {
    }

    private /* synthetic */ Unit e(UploadFileBean uploadFileBean) {
        return null;
    }

    private /* synthetic */ void g(String str) {
    }

    private /* synthetic */ Unit i(String str) {
        return null;
    }

    private /* synthetic */ void k(String str) {
    }

    private /* synthetic */ Unit m(String str) {
        return null;
    }

    private /* synthetic */ void o() {
    }

    private /* synthetic */ Unit r(UploadFileBean uploadFileBean) {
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
    private void showUserInfo() {
        /*
        r8 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.help.MainAboutActivity.showUserInfo():void");
    }

    private /* synthetic */ void t(String str) {
    }

    private void uploadBookLogs() {
    }

    private void uploadJarLogs() {
    }

    private void uploadLogs() {
    }

    private /* synthetic */ Unit v(String str) {
        return null;
    }

    private /* synthetic */ void x(String str) {
    }

    private /* synthetic */ Unit z(String str) {
        return null;
    }

    public /* synthetic */ Unit A(String str) {
        return null;
    }

    public /* synthetic */ void C() {
    }

    public /* synthetic */ Unit E(UploadFileBean uploadFileBean) {
        return null;
    }

    public /* synthetic */ Unit G(String str) {
        return null;
    }

    public /* synthetic */ Unit I(String str) {
        return null;
    }

    public /* synthetic */ boolean b(View view) {
        return false;
    }

    public /* synthetic */ void d(UploadFileBean uploadFileBean) {
    }

    public /* synthetic */ Unit f(UploadFileBean uploadFileBean) {
        return null;
    }

    public /* synthetic */ void h(String str) {
    }

    public void init() {
    }

    public /* synthetic */ Unit j(String str) {
        return null;
    }

    public /* synthetic */ void l(String str) {
    }

    public /* synthetic */ Unit n(String str) {
        return null;
    }

    protected native void onCreate(Bundle bundle);

    protected void onResume() {
    }

    protected void onStop() {
    }

    public /* synthetic */ void q() {
    }

    public /* synthetic */ Unit s(UploadFileBean uploadFileBean) {
        return null;
    }

    public /* synthetic */ void u(String str) {
    }

    public /* synthetic */ Unit w(String str) {
        return null;
    }

    public /* synthetic */ void y(String str) {
    }
}