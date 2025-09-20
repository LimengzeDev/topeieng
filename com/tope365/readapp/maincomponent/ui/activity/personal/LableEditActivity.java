package com.tope365.readapp.maincomponent.ui.activity.personal;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.readapp.maincomponent.ui.adapter.LableEditAdapter;
import com.tope365.readapp.maincomponent.ui.adapter.LableEditAdapter.OnTagClickListener;
import com.tpln.refactor.databinding.ActivityLableEditBinding;
import com.tpln.view.widget.sougoutext.CloudEditText.OnCloudChangeListener;
import s.h.e.l.l.C;

/*  JADX ERROR: IndexOutOfBoundsException in pass: ClassModifier
    java.lang.IndexOutOfBoundsException: Index: 0
    	at java.util.Collections$EmptyList.get(Collections.java:4511)
    	at jadx.core.dex.nodes.InsnNode.getArg(Unknown Source:2)
    	at jadx.core.dex.visitors.ClassModifier.removeBridgeMethod(Unknown Source:30)
    	at jadx.core.dex.visitors.ClassModifier.removeSyntheticMethods(Unknown Source:18)
    	at jadx.core.dex.visitors.ClassModifier.visit(Unknown Source:88)
    	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:0)
    	at jadx.core.ProcessClass.process(Unknown Source:54)
    	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
    	at jadx.api.JavaClass.decompile(Unknown Source:19)
    */
@Route(name = "习题存折，标签编辑", path = "/maincomponent/lable_edit")
public class LableEditActivity extends BaseBlueTitleActivity {
    private static final String TAG = LableEditActivity.class.getSimpleName();
    private ActivityLableEditBinding binding;
    private String boodID;
    private String favoriteSentenceID;
    private LableEditAdapter mAdapter;
    private int mCurrentWhat;
    private final OnClickListener mOnClickListener;
    private final OnCloudChangeListener mOnCloudChangeListener;
    private final OnTagClickListener mOnTagClickListener;
    private final OnServerResponseListener onServerResponseListener;
    private String sentenceIndex;
    private String tagType;

    static {
        C.i(167772182);
    }

    @SensorsDataInstrumented
    private /* synthetic */ void a(View view) {
    }

    static /* synthetic */ void access$300(LableEditActivity lableEditActivity) {
    }

    private void requestLableDatas() {
    }

    public /* synthetic */ boolean b(View view) {
        return;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void init() {
    }

    public boolean isShouldHideInput(View view, MotionEvent motionEvent) {
        return false;
    }

    protected native void onCreate(Bundle bundle);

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
    public void requestLableUpdate() {
        /*
        r6 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.personal.LableEditActivity.requestLableUpdate():void");
    }
}