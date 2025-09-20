package com.tpln.deepread.activity;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.deepread.databinding.DrActivityOptionEntranceBinding;
import com.tpln.mvvm.activity.StateLessActivity;
import kotlin.Metadata;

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
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0014J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0002¨\u0006\u000e"}, d2 = {"Lcom/tpln/deepread/activity/DrOptionEntranceActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/deepread/databinding/DrActivityOptionEntranceBinding;", "()V", "getLayoutId", "", "initData", "", "initObserve", "initView", "onDestroy", "sensorsExposure", "setI5Theme", "binding", "deepread_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "精读自选入口", path = "/deepread/option_entrance")
/* compiled from: DrOptionEntranceActivity.kt */
public final class DrOptionEntranceActivity extends StateLessActivity<DrActivityOptionEntranceBinding> {
    public static /* synthetic */ void a(DrOptionEntranceActivity drOptionEntranceActivity, View view) {
    }

    public static /* synthetic */ boolean b(View view) {
        return;
    }

    public static /* synthetic */ void c(View view) {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-0 */
    private static final void m112initView$lambda-0(View view) {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-1 */
    private static final void m113initView$lambda-1(DrOptionEntranceActivity drOptionEntranceActivity, View view) {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-2 */
    private static final void m84initView$lambda-2(View view) {
    }

    private final void setI5Theme(DrActivityOptionEntranceBinding drActivityOptionEntranceBinding) {
    }

    public int getLayoutId() {
        return 0;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    protected void onDestroy() {
    }

    public void sensorsExposure() {
    }
}