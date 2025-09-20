package com.tpln.enbook.base.dialog;

import android.app.Dialog;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.ImageView;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.enbook.readBook.dialog.DialogInterface;
import com.tpln.enbook.readBook.dialog.DialogInterface.onDialogAccpetClickListener;
import com.tpln.enbook.readBook.dialog.DialogInterface.onDialogCancelClickListener;

public class BaseDialog implements DialogInterface, OnCheckedChangeListener {
    protected View containerView;
    private Context context;
    protected Dialog dialog;
    protected int height;
    protected boolean isCancelable;
    protected boolean isCanceledOnTouchOutside;
    private boolean isPlayMp3;
    private boolean isSetLayout;
    private boolean isShow;
    protected ImageView ivClose;
    protected View logoView;
    private Object obj;
    protected CheckBox rbAccpet;
    protected View topBg;
    protected TextView tvAccpet;
    protected TextView tvAccpetText;
    protected TextView tvCancel;
    private TextView tvClose;
    protected TextView tvContent;
    protected TextView tvTitle;
    protected int width;
    private int xmlLayout;

    /* renamed from: com.tpln.enbook.base.dialog.BaseDialog$2 */
    class AnonymousClass2 implements OnClickListener {
        final /* synthetic */ BaseDialog this$0;
        final /* synthetic */ onDialogCancelClickListener val$listener;
        final /* synthetic */ String val$text;

        AnonymousClass2(BaseDialog baseDialog, onDialogCancelClickListener ondialogcancelclicklistener, String str) {
        }

        @SensorsDataInstrumented
        public void onClick(View view) {
        }
    }

    /* renamed from: com.tpln.enbook.base.dialog.BaseDialog$3 */
    class AnonymousClass3 implements OnClickListener {
        final /* synthetic */ BaseDialog this$0;
        final /* synthetic */ onDialogCancelClickListener val$listener;
        final /* synthetic */ String val$text;

        AnonymousClass3(BaseDialog baseDialog, onDialogCancelClickListener ondialogcancelclicklistener, String str) {
        }

        @SensorsDataInstrumented
        public void onClick(View view) {
        }
    }

    /* renamed from: com.tpln.enbook.base.dialog.BaseDialog$4 */
    class AnonymousClass4 implements OnClickListener {
        final /* synthetic */ BaseDialog this$0;
        final /* synthetic */ String val$accept;
        final /* synthetic */ onDialogAccpetClickListener val$listener;

        AnonymousClass4(BaseDialog baseDialog, onDialogAccpetClickListener ondialogaccpetclicklistener, String str) {
        }

        @SensorsDataInstrumented
        public void onClick(View view) {
        }
    }

    /* renamed from: com.tpln.enbook.base.dialog.BaseDialog$5 */
    class AnonymousClass5 implements OnClickListener {
        final /* synthetic */ BaseDialog this$0;
        final /* synthetic */ String val$accpet;
        final /* synthetic */ onDialogAccpetClickListener val$listener;

        AnonymousClass5(BaseDialog baseDialog, onDialogAccpetClickListener ondialogaccpetclicklistener, String str) {
        }

        @SensorsDataInstrumented
        public void onClick(View view) {
        }
    }

    /* renamed from: com.tpln.enbook.base.dialog.BaseDialog$6 */
    class AnonymousClass6 implements OnClickListener {
        final /* synthetic */ BaseDialog this$0;
        final /* synthetic */ String val$cancel;
        final /* synthetic */ onDialogCancelClickListener val$listener;

        AnonymousClass6(BaseDialog baseDialog, onDialogCancelClickListener ondialogcancelclicklistener, String str) {
        }

        @SensorsDataInstrumented
        public void onClick(View view) {
        }
    }

    /* renamed from: com.tpln.enbook.base.dialog.BaseDialog$7 */
    class AnonymousClass7 implements OnClickListener {
        final /* synthetic */ BaseDialog this$0;
        final /* synthetic */ String val$cancel;
        final /* synthetic */ onDialogCancelClickListener val$listener;

        AnonymousClass7(BaseDialog baseDialog, onDialogCancelClickListener ondialogcancelclicklistener, String str) {
        }

        @SensorsDataInstrumented
        public void onClick(View view) {
        }
    }

    public BaseDialog(int i) {
    }

    public BaseDialog create(Context context) {
        return null;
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
    public com.tpln.enbook.base.dialog.BaseDialog dismiss() {
        /*
        r2 = this;
        r0 = 0;
        return r0;	 Catch:{ Exception -> 0x0021 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.base.dialog.BaseDialog.dismiss():com.tpln.enbook.base.dialog.BaseDialog");
    }

    public TextView getCancelButton() {
        return null;
    }

    public boolean getCheckBoxStatus() {
        return false;
    }

    public void init() {
    }

    public boolean isNeedReset() {
        return false;
    }

    public boolean isShow() {
        return false;
    }

    public boolean isShowing() {
        return false;
    }

    @SensorsDataInstrumented
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
    }

    public BaseDialog setAccept(String str, float f, onDialogAccpetClickListener ondialogaccpetclicklistener) {
        return null;
    }

    public BaseDialog setAccept(String str, onDialogAccpetClickListener ondialogaccpetclicklistener) {
        return null;
    }

    public BaseDialog setCancel(String str, float f, onDialogCancelClickListener ondialogcancelclicklistener) {
        return null;
    }

    public BaseDialog setCancel(String str, onDialogCancelClickListener ondialogcancelclicklistener) {
        return null;
    }

    public BaseDialog setCloseShow(boolean z) {
        return null;
    }

    public BaseDialog setCloseShow(boolean z, String str, onDialogCancelClickListener ondialogcancelclicklistener) {
        return null;
    }

    public BaseDialog setContent(SpannableStringBuilder spannableStringBuilder) {
        return null;
    }

    public BaseDialog setContent(String str) {
        return null;
    }

    public BaseDialog setContent(String str, float f, int i) {
        return null;
    }

    public BaseDialog setHw(int i, int i2) {
        return null;
    }

    public BaseDialog setIsCancelable(boolean z) {
        return null;
    }

    public BaseDialog setIsCanceledOnTouchOutside(boolean z) {
        return null;
    }

    public int setLayoutXml() {
        return 0;
    }

    public BaseDialog setObj(Object obj) {
        return null;
    }

    public void setTitle(String str) {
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
    public com.tpln.enbook.base.dialog.BaseDialog show() {
        /*
        r1 = this;
        r0 = 0;
        return r0;	 Catch:{ Exception -> 0x0013 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.base.dialog.BaseDialog.show():com.tpln.enbook.base.dialog.BaseDialog");
    }

    public BaseDialog showTitle(boolean z) {
        return null;
    }
}