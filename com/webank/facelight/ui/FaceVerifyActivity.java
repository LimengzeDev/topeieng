package com.webank.facelight.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.webank.facelight.process.d;
import com.webank.facelight.ui.fragment.b;
import com.webank.mbank.permission_request.a.c;
import java.util.HashMap;
import java.util.Map;
import s.h.e.l.l.C;

public class FaceVerifyActivity extends Activity {
    private static Map<a, Class<?>> g;
    private static int h;
    private Activity a;
    private com.webank.facelight.ui.widget.a b;
    private d c;
    private boolean d;
    private boolean e;
    private com.webank.mbank.permission_request.a f;

    /* renamed from: com.webank.facelight.ui.FaceVerifyActivity$1 */
    class AnonymousClass1 implements com.webank.facelight.ui.widget.a.a {
        final /* synthetic */ c a;
        final /* synthetic */ FaceVerifyActivity b;

        AnonymousClass1(FaceVerifyActivity faceVerifyActivity, c cVar) {
        }

        public void a() {
        }

        public void b() {
        }
    }

    public enum a {
        FaceLiveFragment,
        FaceResultFragment
    }

    static {
        C.i(167772195);
        HashMap hashMap = new HashMap();
        g = hashMap;
        hashMap.put(a.FaceLiveFragment, b.class);
        g.put(a.FaceResultFragment, com.webank.facelight.ui.fragment.c.class);
    }

    static /* synthetic */ void d(FaceVerifyActivity faceVerifyActivity, String str) {
    }

    private void e(com.webank.facelight.ui.widget.a.a aVar) {
    }

    private void f(String str) {
    }

    private void k() {
    }

    public void b() {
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
    public void c(com.webank.facelight.ui.FaceVerifyActivity.a r5, android.os.Bundle r6) {
        /*
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webank.facelight.ui.FaceVerifyActivity.c(com.webank.facelight.ui.FaceVerifyActivity$a, android.os.Bundle):void");
    }

    public boolean g(String[] strArr, int[] iArr) {
        return false;
    }

    public boolean h(String[] strArr, int[] iArr, c cVar) {
        return false;
    }

    protected void i() {
    }

    public void j() {
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    protected native void onCreate(Bundle bundle);

    protected void onDestroy() {
    }

    protected void onPause() {
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
    }

    protected void onResume() {
    }

    protected void onStart() {
    }

    protected void onStop() {
    }
}