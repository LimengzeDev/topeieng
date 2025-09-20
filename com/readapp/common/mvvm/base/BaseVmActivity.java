package com.readapp.common.mvvm.base;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View.OnClickListener;
import com.readapp.basecommon.listener.OnDialogClickListener;
import com.readapp.basecommon.ui.BaseCommonActivity;
import com.readapp.basecommon.widget.BaseDialog;
import com.readapp.basecommon.widget.DialogInterface;
import com.readapp.basecommon.widget.DialogInterface.onDialogAccpetClickListener;
import com.readapp.basecommon.widget.DialogInterface.onDialogCancelClickListener;
import com.readapp.basecommonnet.interfaces.OnDismissListener;
import com.readapp.common.mvvm.fragment.EmptyFragment;
import com.readapp.common.mvvm.fragment.NetErrorFragment;
import com.readapp.common.mvvm.listener.OnGrantsListener;
import com.tpln.refactor.databinding.ActivityBaseBinding;
import com.tpln.view.dialog.BaseLoadingDialog;

public abstract class BaseVmActivity extends BaseCommonActivity {
    public static final int PERMISSION_CODE_INIT = 4010;
    private static final String TAG = BaseVmActivity.class.getName();
    public ActivityBaseBinding baseBinding;
    protected BaseLoadingDialog baseLoadingDialog;
    private BaseDialog mBaseDialog;
    protected int mCurrentWhat;
    private EmptyFragment mEmptyFragment;
    private NetErrorFragment mNetErrorFragment;
    private final OnGrantsListener mOnGrantsListener;
    public OnClickListener parentOnClickListener;
    private int what;

    /* renamed from: com.readapp.common.mvvm.base.BaseVmActivity$1 */
    class AnonymousClass1 implements onDialogAccpetClickListener {
        final /* synthetic */ BaseVmActivity this$0;
        final /* synthetic */ OnDialogClickListener val$mOnDialogClickListener;

        AnonymousClass1(BaseVmActivity baseVmActivity, OnDialogClickListener onDialogClickListener) {
        }

        public void accept(Object obj, DialogInterface dialogInterface) {
        }
    }

    /* renamed from: com.readapp.common.mvvm.base.BaseVmActivity$2 */
    class AnonymousClass2 implements onDialogCancelClickListener {
        final /* synthetic */ BaseVmActivity this$0;
        final /* synthetic */ OnDialogClickListener val$mOnDialogClickListener;

        AnonymousClass2(BaseVmActivity baseVmActivity, OnDialogClickListener onDialogClickListener) {
        }

        public void cancel(Object obj, DialogInterface dialogInterface) {
        }
    }

    /* renamed from: com.readapp.common.mvvm.base.BaseVmActivity$5 */
    class AnonymousClass5 implements Runnable {
        final /* synthetic */ BaseVmActivity this$0;
        final /* synthetic */ String val$desc;
        final /* synthetic */ OnDismissListener val$onDismissListener;

        AnonymousClass5(BaseVmActivity baseVmActivity, String str, OnDismissListener onDismissListener) {
        }

        public void run() {
        }
    }

    private boolean checkPermissionAllGranted(String[] strArr) {
        return false;
    }

    protected void checkPermissions() {
    }

    public void checkPermissions(int i, String[] strArr) {
    }

    protected void checkPermissions(String[] strArr) {
    }

    public void disPross() {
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
    public void hide() {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x003a }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.readapp.common.mvvm.base.BaseVmActivity.hide():void");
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
    public void hideEmpty() {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.readapp.common.mvvm.base.BaseVmActivity.hideEmpty():void");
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
    public void hideLoadFragment() {
        /*
        r1 = this;
        return;	 Catch:{ Exception -> 0x000b }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.readapp.common.mvvm.base.BaseVmActivity.hideLoadFragment():void");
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
    public void hideNetError() {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.readapp.common.mvvm.base.BaseVmActivity.hideNetError():void");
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
    public void hidePop() {
        /*
        r1 = this;
        return;	 Catch:{ Exception -> 0x0013 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.readapp.common.mvvm.base.BaseVmActivity.hidePop():void");
    }

    public abstract void init();

    public boolean isLoadShowing() {
        return false;
    }

    public boolean isNetErrorVisible() {
        return false;
    }

    public boolean isPopShowing() {
        return false;
    }

    public void missPermission() {
    }

    protected void onCreate(Bundle bundle) {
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
    protected void onDestroy() {
        /*
        r1 = this;
        return;	 Catch:{ Exception -> 0x0011 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.readapp.common.mvvm.base.BaseVmActivity.onDestroy():void");
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
    }

    @SuppressLint({"MissingSuperCall"})
    protected void onSaveInstanceState(Bundle bundle) {
    }

    public boolean setHasWL() {
        return false;
    }

    public void showDialog(String str, String str2, String str3, OnDialogClickListener onDialogClickListener) {
    }

    public void showEmpty(int i, int i2, String str) {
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
    public void showEmpty(int r3, int r4, java.lang.String r5, int r6, int r7) {
        /*
        r2 = this;
        return;	 Catch:{ Exception -> 0x0046 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.readapp.common.mvvm.base.BaseVmActivity.showEmpty(int, int, java.lang.String, int, int):void");
    }

    public void showEmpty(int i, String str) {
    }

    public void showLoadDialog(int i, String str) {
    }

    public void showLoadDialog(String str) {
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
    @java.lang.Deprecated
    public void showLoadFragment(int r1, int r2, int r3, int r4, java.lang.String r5) {
        /*
        r0 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.readapp.common.mvvm.base.BaseVmActivity.showLoadFragment(int, int, int, int, java.lang.String):void");
    }

    @Deprecated
    public void showLoadFragment(int i, int i2, int i3, String str) {
    }

    public void showLoadFragment(int i, String str) {
    }

    public void showLoadUpload(String str) {
    }

    public void showNetError(int i, int i2) {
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
    public synchronized void showNetError(int r3, int r4, android.view.View.OnClickListener r5) {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.readapp.common.mvvm.base.BaseVmActivity.showNetError(int, int, android.view.View$OnClickListener):void");
    }

    public void showPopOk(String str, OnDismissListener onDismissListener) {
    }

    public void showToast(String str) {
    }

    public <T> void startActivity(Class<T> cls) {
    }

    public <T> void startActivity(Class<T> cls, Bundle bundle) {
    }

    public void startActivity(String str, Bundle bundle) {
    }
}