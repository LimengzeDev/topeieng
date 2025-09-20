package com.tope365.readapp.plugin.utils;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.SecurityProvider;
import com.tpln.mvvm.activity.StateLessActivity;
import com.tpln.refactor.databinding.ActivityPluginLoadBinding;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\rH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/tope365/readapp/plugin/utils/HandlerSecurityDialogActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/refactor/databinding/ActivityPluginLoadBinding;", "()V", "packageName", "", "securityProvider", "Lcom/tpln/core/router/provider/SecurityProvider;", "kotlin.jvm.PlatformType", "specialKey", "getLayoutId", "", "initArgus", "", "initData", "initObserve", "initView", "onResume", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(path = "/maincomponent/handlersecuritydialog")
/* compiled from: HandlerSecurityDialogActivity.kt */
public final class HandlerSecurityDialogActivity extends StateLessActivity<ActivityPluginLoadBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private String packageName;
    private final SecurityProvider securityProvider;
    @NotNull
    private String specialKey;

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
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

    protected void onResume() {
    }
}