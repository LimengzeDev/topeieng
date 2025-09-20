package com.tope365.readapp.plugin.utils;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.refactor.databinding.ActivityPluginRestartBinding;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0015J\u0012\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/tope365/readapp/plugin/utils/PluginRestartActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/refactor/databinding/ActivityPluginRestartBinding;", "()V", "pluginName", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initArgus", "", "initData", "initObserve", "initView", "onStart", "showReStartAppDialog", "paramContent", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "插件重启provider", path = "/maincomponent/plugin/restart")
/* compiled from: PluginRestartActivity.kt */
public final class PluginRestartActivity extends UiStateActivity<ActivityPluginRestartBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private String pluginName;

    public static /* synthetic */ void a(Dialog dialog, PluginRestartActivity pluginRestartActivity, View view) {
    }

    private final void showReStartAppDialog(String str) {
    }

    @SensorsDataInstrumented
    /* renamed from: showReStartAppDialog$lambda-1 */
    private static final void m57showReStartAppDialog$lambda-1(Dialog dialog, PluginRestartActivity pluginRestartActivity, View view) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public void initArgus() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    protected void onStart() {
    }
}