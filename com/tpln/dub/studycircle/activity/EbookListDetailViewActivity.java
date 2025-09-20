package com.tpln.dub.studycircle.activity;

import android.content.Context;
import android.view.View;
import android.webkit.JavascriptInterface;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.router.provider.DubProvider;
import com.tpln.dub.BaseDubActivity;
import com.tpln.dub.databinding.DubActivityEbookDetailBinding;
import com.tpln.dub.studycircle.viewmode.StudyCircleViewMode;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.webview.TPWebView;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "DUB_EBook_webview", path = "/dub/circle/ebooklistdetailview")
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00012B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\u001d\u001a\u00020\u001eJ\n\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u001eH\u0002J\b\u0010\"\u001a\u00020\u000bH\u0016J\b\u0010#\u001a\u00020\u001eH\u0016J\b\u0010$\u001a\u00020\u001eH\u0016J\b\u0010%\u001a\u00020\u001eH\u0016J\b\u0010&\u001a\u00020\u001eH\u0016J\b\u0010'\u001a\u00020\u001eH\u0002J\b\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020)H\u0016J\b\u0010+\u001a\u00020,H\u0016J\u0012\u0010-\u001a\u00020\u001e2\b\u0010.\u001a\u0004\u0018\u00010\u0016H\u0002J\b\u0010/\u001a\u00020\u001eH\u0014J\u0010\u00100\u001a\u00020)2\b\u0010.\u001a\u0004\u0018\u00010\u0016J\u0006\u00101\u001a\u00020\u001eR\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\t\u001a\u0004\b\u001a\u0010\u001b¨\u00063"}, d2 = {"Lcom/tpln/dub/studycircle/activity/EbookListDetailViewActivity;", "Lcom/tpln/dub/BaseDubActivity;", "Lcom/tpln/dub/databinding/DubActivityEbookDetailBinding;", "()V", "dubProvider", "Lcom/tpln/core/router/provider/DubProvider;", "getDubProvider", "()Lcom/tpln/core/router/provider/DubProvider;", "dubProvider$delegate", "Lkotlin/Lazy;", "ebookKind", "", "Ljava/lang/Integer;", "mTimeOutCount", "mViewModel", "Lcom/tpln/dub/studycircle/viewmode/StudyCircleViewMode;", "getMViewModel", "()Lcom/tpln/dub/studycircle/viewmode/StudyCircleViewMode;", "mViewModel$delegate", "mcontext", "Landroid/content/Context;", "strAttentionId", "", "strStudentEbookId", "tpWebView", "Lcom/tpln/webview/TPWebView;", "getTpWebView", "()Lcom/tpln/webview/TPWebView;", "tpWebView$delegate", "assignViews", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "clearAllCookies", "getLayoutId", "initArgus", "initData", "initObserve", "initView", "initWebView", "isKeepScreenOn", "", "isShowProtection", "keepScreenOnSpaceTime", "", "loadUrl", "url", "onDestroy", "shouldOverrideUrlLoading", "synAndLoad", "CommonInteraction", "dub_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: EbookListDetailViewActivity.kt */
public class EbookListDetailViewActivity extends BaseDubActivity<DubActivityEbookDetailBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy dubProvider$delegate;
    @Nullable
    private Integer ebookKind;
    private int mTimeOutCount;
    @NotNull
    private final Lazy mViewModel$delegate;
    @Nullable
    private Context mcontext;
    @Nullable
    private String strAttentionId;
    @Nullable
    private String strStudentEbookId;
    @NotNull
    private final Lazy tpWebView$delegate;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\u0004H\u0007J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\b\u0010\f\u001a\u00020\rH\u0007J\b\u0010\u000e\u001a\u00020\rH\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004H\u0007J\b\u0010\u0012\u001a\u00020\u0004H\u0007J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0007R\u0011\u0010\u0003\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/tpln/dub/studycircle/activity/EbookListDetailViewActivity$CommonInteraction;", "", "(Lcom/tpln/dub/studycircle/activity/EbookListDetailViewActivity;)V", "studentID", "", "getStudentID", "()Ljava/lang/String;", "token", "getToken", "coutryCode", "hostToDns", "host", "isSupportHttpDns", "", "languageType", "requestWithDns", "", "jsonStr", "timeZone", "updateFav", "isFav", "", "dub_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: EbookListDetailViewActivity.kt */
    public final class CommonInteraction {
        final /* synthetic */ EbookListDetailViewActivity this$0;

        public CommonInteraction(EbookListDetailViewActivity ebookListDetailViewActivity) {
        }

        @JavascriptInterface
        @NotNull
        public final String coutryCode() {
            return null;
        }

        @JavascriptInterface
        @NotNull
        public final String getStudentID() {
            return null;
        }

        @JavascriptInterface
        @NotNull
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
        @NotNull
        public final String timeZone() {
            return null;
        }

        @JavascriptInterface
        public final void updateFav(boolean z) {
        }
    }

    public static /* synthetic */ void a(EbookListDetailViewActivity ebookListDetailViewActivity, View view) {
    }

    public static final /* synthetic */ void access$loadUrl(EbookListDetailViewActivity ebookListDetailViewActivity, String str) {
    }

    @SensorsDataInstrumented
    /* renamed from: assignViews$lambda-1 */
    private static final void m171assignViews$lambda-1(EbookListDetailViewActivity ebookListDetailViewActivity, View view) {
    }

    private final void clearAllCookies() {
    }

    private final DubProvider getDubProvider() {
        return null;
    }

    private final StudyCircleViewMode getMViewModel() {
        return null;
    }

    private final TPWebView getTpWebView() {
        return null;
    }

    private final void initWebView() {
    }

    private final void loadUrl(String str) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    public final void assignViews() {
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

    public boolean isKeepScreenOn() {
        return true;
    }

    public boolean isShowProtection() {
        return true;
    }

    public long keepScreenOnSpaceTime() {
        return 0;
    }

    protected void onDestroy() {
    }

    public final boolean shouldOverrideUrlLoading(@Nullable String str) {
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public final synchronized void synAndLoad() {
        /*
        r1 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.studycircle.activity.EbookListDetailViewActivity.synAndLoad():void");
    }
}