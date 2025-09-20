package com.tpln.habitclock.activity;

import android.webkit.WebView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.habitclock.databinding.ActivityRuleBinding;
import com.tpln.habitclock.viewmodel.HabitClockViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.webview.listener.WebViewListener;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "学习习惯规则", path = "/habitclock/rule")
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001$B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0012\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001c\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u000fH\u0016J\b\u0010\u0017\u001a\u00020\u0007H\u0016J\b\u0010\u0018\u001a\u00020\u000fH\u0016J\b\u0010\u0019\u001a\u00020\u000fH\u0016J\b\u0010\u001a\u001a\u00020\u000fH\u0016J\u0010\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0012\u0010\u001d\u001a\u00020\u000f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u001f\u001a\u00020\u000f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010 \u001a\u00020\u000f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0014H\u0016J\u001c\u0010!\u001a\u00020\u001c2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0014H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006%"}, d2 = {"Lcom/tpln/habitclock/activity/RuleActivity;", "Lcom/tpln/habitclock/activity/HabitClockBaseActivity;", "Lcom/tpln/habitclock/databinding/ActivityRuleBinding;", "Lcom/tpln/webview/listener/WebViewListener;", "Lme/jessyan/autosize/internal/CancelAdapt;", "()V", "habitType", "", "viewModel", "Lcom/tpln/habitclock/viewmodel/HabitClockViewModel;", "getViewModel", "()Lcom/tpln/habitclock/viewmodel/HabitClockViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindAction", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "callJSMethod", "method", "", "params", "closeWin", "getLayoutId", "initData", "initObserve", "initView", "isCanClose", "", "onPageLoadErrorPage", "url", "onPageLoadFinished", "onPageStarted", "shouldOverrideUrlLoading", "webView", "Landroid/webkit/WebView;", "Companion", "habitclock_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: RuleActivity.kt */
public final class RuleActivity extends HabitClockBaseActivity<ActivityRuleBinding> implements WebViewListener, CancelAdapt {
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    @NotNull
    public static final String HABIT_TYPE = "habitType";
    private int habitType;
    @NotNull
    private final Lazy viewModel$delegate;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/tpln/habitclock/activity/RuleActivity$Companion;", "", "()V", "HABIT_TYPE", "", "habitclock_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: RuleActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public static /* synthetic */ void a(RuleActivity ruleActivity, Result result) {
    }

    private final HabitClockViewModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-5 */
    private static final void m372initObserve$lambda-5(RuleActivity ruleActivity, Result result) {
    }

    public void bindAction() {
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public void callJSMethod(@Nullable String str) {
    }

    public void callJSMethod(@Nullable String str, @Nullable String str2) {
    }

    public void closeWin() {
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

    public void isCanClose(boolean z) {
    }

    public void onPageLoadErrorPage(@Nullable String str) {
    }

    public void onPageLoadFinished(@Nullable String str) {
    }

    public void onPageStarted(@Nullable String str) {
    }

    public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable String str) {
        return false;
    }
}