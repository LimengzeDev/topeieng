package com.readapp.its.activity;

import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.View.OnClickListener;
import com.readapp.its.model.ItsExamMode;
import com.readapp.its.viewmodel.ItsViewModel;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.refactor.databinding.ActivityExamBinding;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020'H\u0002J*\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u0005H\u0002J\b\u0010/\u001a\u00020'H\u0002J\b\u00100\u001a\u00020\u0005H\u0016J\b\u00101\u001a\u00020'H\u0016J\b\u00102\u001a\u00020'H\u0016J\b\u00103\u001a\u00020'H\u0016J\b\u00104\u001a\u00020\u0012H\u0016J\b\u00105\u001a\u00020'H\u0002J\b\u00106\u001a\u00020'H\u0014J\b\u00107\u001a\u00020'H\u0014J\b\u00108\u001a\u00020'H\u0002J!\u00109\u001a\u00020'2\b\u00109\u001a\u0004\u0018\u00010\u00052\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0002\u0010;J\b\u0010<\u001a\u00020'H\u0002J\b\u0010=\u001a\u00020'H\u0002J\b\u0010>\u001a\u00020'H\u0002J\b\u0010?\u001a\u00020'H\u0002J\b\u0010@\u001a\u00020'H\u0002J\b\u0010A\u001a\u00020'H\u0002J\u0012\u0010B\u001a\u00020'2\b\u0010C\u001a\u0004\u0018\u00010+H\u0002J\b\u0010D\u001a\u00020'H\u0002J\b\u0010E\u001a\u00020'H\u0002J\b\u0010F\u001a\u00020'H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0004¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/readapp/its/activity/ExamActivityKt;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/refactor/databinding/ActivityExamBinding;", "()V", "STATUS_MONI_KAOSHI_END", "", "STATUS_MONI_KAOSHI_START", "STATUS_MONI_LIANXI_CONTINUE", "STATUS_MONI_LIANXI_END", "STATUS_MONI_LIANXI_START", "STATUS_XUNLIAN_KAOSHI_END", "STATUS_XUNLIAN_KAOSHI_START", "STATUS_XUNLIAN_LIANXI_CONTINUE", "STATUS_XUNLIAN_LIANXI_END", "STATUS_XUNLIAN_LIANXI_START", "examLianxiStatus", "examMoniStatus", "isNeedRefreshPaper", "", "isReSet", "itsModeKaoshi", "Lcom/readapp/its/model/ItsExamMode;", "itsModeLianxi", "itsModeRefresh", "itsModel", "Lcom/readapp/its/viewmodel/ItsViewModel;", "getItsModel", "()Lcom/readapp/its/viewmodel/ItsViewModel;", "itsModel$delegate", "Lkotlin/Lazy;", "list", "Ljava/util/ArrayList;", "listener", "Landroid/view/View$OnClickListener;", "mHandlers", "Landroid/os/Handler;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "checkPermissions", "", "conversionSingleLineSize", "Landroid/text/SpannableStringBuilder;", "fistText", "", "sendText", "firstSize", "secondSize", "fullOthers", "getLayoutId", "initData", "initObserve", "initView", "isShowProtection", "loadData", "onDestroy", "onPause", "requestGetStudentPaper", "showEmpty", "drawable", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "showKaoshiEnd", "showLianxi", "showLianxiEnd", "showMoniKaoshiStart", "showMoniLianxiContinue", "showMoniLianxiStart", "showNetDialog", "textContent", "showXunlianLianxiContinue", "showXunlianLianxiStart", "showkaoshi", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: ExamActivityKt.kt */
public final class ExamActivityKt extends UiStateActivity<ActivityExamBinding> {
    private final int STATUS_MONI_KAOSHI_END;
    private final int STATUS_MONI_KAOSHI_START;
    private final int STATUS_MONI_LIANXI_CONTINUE;
    private final int STATUS_MONI_LIANXI_END;
    private final int STATUS_MONI_LIANXI_START;
    private final int STATUS_XUNLIAN_KAOSHI_END;
    private final int STATUS_XUNLIAN_KAOSHI_START;
    private final int STATUS_XUNLIAN_LIANXI_CONTINUE;
    private final int STATUS_XUNLIAN_LIANXI_END;
    private final int STATUS_XUNLIAN_LIANXI_START;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private int examLianxiStatus;
    private int examMoniStatus;
    private boolean isNeedRefreshPaper;
    private boolean isReSet;
    @Nullable
    private ItsExamMode itsModeKaoshi;
    @Nullable
    private ItsExamMode itsModeLianxi;
    @Nullable
    private ItsExamMode itsModeRefresh;
    @NotNull
    private final Lazy itsModel$delegate;
    @Nullable
    private ArrayList<ItsExamMode> list;
    @NotNull
    private final OnClickListener listener;
    @NotNull
    private final Handler mHandlers;

    public static /* synthetic */ void a(ExamActivityKt examActivityKt, ArrayList arrayList) {
    }

    public static final /* synthetic */ void access$requestGetStudentPaper(ExamActivityKt examActivityKt) {
    }

    public static final /* synthetic */ void access$setNeedRefreshPaper$p(ExamActivityKt examActivityKt, boolean z) {
    }

    public static final /* synthetic */ void access$showLianxi(ExamActivityKt examActivityKt) {
    }

    public static final /* synthetic */ void access$showkaoshi(ExamActivityKt examActivityKt) {
    }

    public static /* synthetic */ void b(ExamActivityKt examActivityKt, View view) {
    }

    private final void checkPermissions() {
    }

    private final SpannableStringBuilder conversionSingleLineSize(String str, String str2, int i, int i2) {
        return null;
    }

    private final void fullOthers() {
    }

    private final ItsViewModel getItsModel() {
        return null;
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
    /* renamed from: initObserve$lambda-14 */
    private static final void m10initObserve$lambda-14(com.readapp.its.activity.ExamActivityKt r8, java.util.ArrayList r9) {
        /*
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.readapp.its.activity.ExamActivityKt.initObserve$lambda-14(com.readapp.its.activity.ExamActivityKt, java.util.ArrayList):void");
    }

    @SensorsDataInstrumented
    /* renamed from: listener$lambda-5 */
    private static final void m11listener$lambda-5(ExamActivityKt examActivityKt, View view) {
    }

    private final void loadData() {
    }

    private final void requestGetStudentPaper() {
    }

    private final void showKaoshiEnd() {
    }

    private final void showLianxi() {
    }

    private final void showLianxiEnd() {
    }

    private final void showMoniKaoshiStart() {
    }

    private final void showMoniLianxiContinue() {
    }

    private final void showMoniLianxiStart() {
    }

    private final void showNetDialog(String str) {
    }

    private final void showXunlianLianxiContinue() {
    }

    private final void showXunlianLianxiStart() {
    }

    private final void showkaoshi() {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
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

    public boolean isShowProtection() {
        return false;
    }

    protected void onDestroy() {
    }

    protected void onPause() {
    }

    public void showEmpty(@Nullable Integer num, @Nullable Integer num2) {
    }
}