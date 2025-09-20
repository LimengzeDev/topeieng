package com.tope365.readapp.maincomponent.ui.activity.webview;

import android.view.View;
import android.webkit.JavascriptInterface;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.mvvm.activity.StateLessActivity;
import com.tpln.refactor.databinding.ActivityEbookwebBinding;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "学习报告web", path = "/maincomponent/ebookwebview")
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\nH\u0002J\b\u0010\u000f\u001a\u00020\nH\u0014J\b\u0010\u0010\u001a\u00020\u0005H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/tope365/readapp/maincomponent/ui/activity/webview/StudyReportActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/refactor/databinding/ActivityEbookwebBinding;", "()V", "murl", "", "title", "getLayoutId", "", "initArgus", "", "initData", "initObserve", "initView", "initWebView", "onDestroy", "setTag", "CommonInteraction", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: StudyReportActivity.kt */
public final class StudyReportActivity extends StateLessActivity<ActivityEbookwebBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private String murl;
    @Nullable
    private String title;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0007J\n\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0007J\n\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0007J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0007J\b\u0010\u0010\u001a\u00020\u000fH\u0007J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0004H\u0007J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0007J\b\u0010\u0014\u001a\u00020\bH\u0007J\b\u0010\u0015\u001a\u00020\bH\u0007J\b\u0010\u0016\u001a\u00020\bH\u0007R\u0011\u0010\u0003\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0017"}, d2 = {"Lcom/tope365/readapp/maincomponent/ui/activity/webview/StudyReportActivity$CommonInteraction;", "", "(Lcom/tope365/readapp/maincomponent/ui/activity/webview/StudyReportActivity;)V", "productPower", "", "getProductPower", "()Ljava/lang/String;", "closeWin", "", "coutryCode", "getStudentID", "getToken", "hostToDns", "host", "isSupportHttpDns", "", "languageType", "requestWithDns", "jsonStr", "timeZone", "toDubbingBook", "toDubbingRead", "toDubbingVideo", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: StudyReportActivity.kt */
    public final class CommonInteraction {
        final /* synthetic */ StudyReportActivity this$0;

        public CommonInteraction(StudyReportActivity studyReportActivity) {
        }

        @JavascriptInterface
        public final void closeWin() {
        }

        @JavascriptInterface
        @Nullable
        public final String coutryCode() {
            return null;
        }

        @JavascriptInterface
        @NotNull
        public final String getProductPower() {
            return null;
        }

        @JavascriptInterface
        @Nullable
        public final String getStudentID() {
            return null;
        }

        @JavascriptInterface
        @Nullable
        public final String getToken() {
            return null;
        }

        @JavascriptInterface
        @Nullable
        public final String hostToDns(@NotNull String str) {
            return null;
        }

        @JavascriptInterface
        public final int isSupportHttpDns() {
            return 0;
        }

        @JavascriptInterface
        public final int languageType() {
            return 0;
        }

        @JavascriptInterface
        public final void requestWithDns(@NotNull String str) {
        }

        @JavascriptInterface
        @Nullable
        public final String timeZone() {
            return null;
        }

        @JavascriptInterface
        public final void toDubbingBook() {
        }

        @JavascriptInterface
        public final void toDubbingRead() {
        }

        @JavascriptInterface
        public final void toDubbingVideo() {
        }
    }

    public static /* synthetic */ void a(StudyReportActivity studyReportActivity, View view) {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-2 */
    private static final void m54initView$lambda-2(StudyReportActivity studyReportActivity, View view) {
    }

    private final void initWebView() {
    }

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

    protected void onDestroy() {
    }

    @NotNull
    public String setTag() {
        return null;
    }
}