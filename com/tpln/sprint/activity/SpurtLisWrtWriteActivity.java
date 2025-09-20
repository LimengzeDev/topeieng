package com.tpln.sprint.activity;

import android.content.Intent;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.StringRes;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.luck.picture.lib.entity.LocalMedia;
import com.tpln.core.databinding.ViewNavigationBarBinding;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.core.utils.ScreenStatusListener;
import com.tpln.mvvm.activity.UiBarStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.sprint.activity.image.LocalMediaImg;
import com.tpln.sprint.bean.Paragraph;
import com.tpln.sprint.bean.SprintUpdateReturnBean;
import com.tpln.sprint.databinding.SprintItemPic2Binding;
import com.tpln.sprint.databinding.SpurtLayoutListwritWriteBinding;
import com.tpln.sprint.utils.EnsprintTimer;
import com.tpln.sprint.utils.writeresult.compress.DiffResult;
import com.tpln.sprint.viewmodel.ListWritViewModel;
import com.tpln.view.adapter.adapterHelper.BaseQuickAdapter;
import com.tpln.view.adapter.adapterHelper.viewholder.BaseDataBindingHolder;
import com.tpln.view.dialog.LoadingDialog;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "听写训练默写界面", path = "/listenwrit/write")
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 z2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001zB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010;\u001a\u00020<H\u0002J\b\u0010=\u001a\u00020<H\u0002J\u0012\u0010>\u001a\u00020<2\b\u0010?\u001a\u0004\u0018\u00010\u000bH\u0002J\n\u0010@\u001a\u0004\u0018\u00010AH\u0016J\b\u0010B\u001a\u00020<H\u0002J\u0010\u0010C\u001a\u00020<2\u0006\u0010D\u001a\u00020EH\u0002J\u0010\u0010F\u001a\u00020<2\u0006\u0010G\u001a\u00020\u0005H\u0002J\b\u0010H\u001a\u00020\u0005H\u0016J\b\u0010I\u001a\u00020<H\u0016J\u0019\u0010J\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u000bH@ø\u0001\u0000¢\u0006\u0002\u0010LJ\b\u0010M\u001a\u00020<H\u0016J\b\u0010N\u001a\u00020<H\u0016J\b\u0010O\u001a\u00020<H\u0016J\b\u0010P\u001a\u00020\u000fH\u0016J\b\u0010Q\u001a\u00020<H\u0002J\"\u0010R\u001a\u00020<2\u0006\u0010S\u001a\u00020\u00052\u0006\u0010T\u001a\u00020\u00052\b\u0010U\u001a\u0004\u0018\u00010VH\u0014J\b\u0010W\u001a\u00020<H\u0016J\b\u0010X\u001a\u00020<H\u0016J\b\u0010Y\u001a\u00020<H\u0014J\b\u0010Z\u001a\u00020<H\u0014J-\u0010[\u001a\u00020<2\u0006\u0010S\u001a\u00020\u00052\u000e\u0010\\\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0]2\u0006\u0010^\u001a\u00020_H\u0016¢\u0006\u0002\u0010`J\b\u0010a\u001a\u00020<H\u0014J\b\u0010b\u001a\u00020<H\u0014J\b\u0010c\u001a\u00020<H\u0014J\u000e\u0010d\u001a\u00020<2\u0006\u0010e\u001a\u00020fJ\b\u0010g\u001a\u00020<H\u0002J\u0010\u0010h\u001a\u00020<2\u0006\u0010i\u001a\u00020\rH\u0016J\b\u0010j\u001a\u00020<H\u0002J\b\u0010k\u001a\u00020<H\u0002J\u0012\u0010l\u001a\u00020<2\b\b\u0001\u0010m\u001a\u00020\u0005H\u0002J\b\u0010n\u001a\u00020\u0005H\u0016J\b\u0010o\u001a\u00020\u0005H\u0016J\b\u0010p\u001a\u00020<H\u0002J\b\u0010q\u001a\u00020\u0005H\u0016J\b\u0010r\u001a\u00020\u0005H\u0016J\b\u0010s\u001a\u00020<H\u0002J\u0018\u0010t\u001a\u00020<2\u0006\u0010u\u001a\u00020\u00052\u0006\u0010v\u001a\u00020\u0005H\u0002J\b\u0010w\u001a\u00020<H\u0002J\u0010\u0010x\u001a\u00020<2\u0006\u0010y\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b\u001e\u0010\u001fR\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0004¢\u0006\u0002\n\u0000R\u001e\u0010#\u001a\u0012\u0012\u0004\u0012\u00020%0$j\b\u0012\u0004\u0012\u00020%`&X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0004¢\u0006\u0002\n\u0000R-\u0010)\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+0*8BX\u0002¢\u0006\f\n\u0004\b/\u0010\u001b\u001a\u0004\b-\u0010.R\u0010\u00100\u001a\u0004\u0018\u000101X\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u000e¢\u0006\u0002\n\u0000R\u001b\u00106\u001a\u0002078BX\u0002¢\u0006\f\n\u0004\b:\u0010\u001b\u001a\u0004\b8\u00109\u0002\u0004\n\u0002\b\u0019¨\u0006{"}, d2 = {"Lcom/tpln/sprint/activity/SpurtLisWrtWriteActivity;", "Lcom/tpln/mvvm/activity/UiBarStateActivity;", "Lcom/tpln/sprint/databinding/SpurtLayoutListwritWriteBinding;", "()V", "buttonType", "", "diffResult", "Lcom/tpln/sprint/utils/writeresult/compress/DiffResult;", "dp10", "escapeSeconds", "guideInfoContent", "", "header", "Lcom/tpln/core/databinding/ViewNavigationBarBinding;", "isAddOne", "", "isShowDialog", "()Z", "setShowDialog", "(Z)V", "item", "Lcom/tpln/sprint/bean/Paragraph;", "loadingDialog", "Lcom/tpln/view/dialog/LoadingDialog;", "getLoadingDialog", "()Lcom/tpln/view/dialog/LoadingDialog;", "loadingDialog$delegate", "Lkotlin/Lazy;", "mScreenStatusListener", "Lcom/tpln/core/utils/ScreenStatusListener;", "getMScreenStatusListener", "()Lcom/tpln/core/utils/ScreenStatusListener;", "mScreenStatusListener$delegate", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "picList", "Ljava/util/ArrayList;", "Lcom/tpln/sprint/activity/image/LocalMediaImg;", "Lkotlin/collections/ArrayList;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "sprintPicAdapter", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseDataBindingHolder;", "Lcom/tpln/sprint/databinding/SprintItemPic2Binding;", "getSprintPicAdapter", "()Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "sprintPicAdapter$delegate", "sprintUpdateReturnBean", "Lcom/tpln/sprint/bean/SprintUpdateReturnBean;", "timer", "Lcom/tpln/sprint/utils/EnsprintTimer;", "typeFace", "Landroid/graphics/Typeface;", "viewModel", "Lcom/tpln/sprint/viewmodel/ListWritViewModel;", "getViewModel", "()Lcom/tpln/sprint/viewmodel/ListWritViewModel;", "viewModel$delegate", "backHome", "", "backPreview", "backUpdate", "userWrite", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "commitPic", "deleteByPath", "localMedia", "Lcom/luck/picture/lib/entity/LocalMedia;", "deletePic", "position", "getLayoutId", "initArgus", "initCompareDiffStr", "rightText", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initData", "initObserve", "initView", "isShowRight", "noPass", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onBackClick", "onBackPressed", "onDestroy", "onPause", "onRequestPermissionsResult", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onResume", "onStart", "onStop", "onSubmit", "v", "Landroid/view/View;", "pass", "providerHeaderBinding", "headerBinding", "sendHomeBus", "sendPreviewBus", "setBtnText", "strId", "setNavigationBarBgRes", "setRightDrawable", "setStartTime", "setTextColor", "setTextTitle", "stopTimer", "toNext", "nextUnit", "subjectType", "toNextUnit", "toWriteResult", "type", "Companion", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: SpurtLisWrtWriteActivity.kt */
public final class SpurtLisWrtWriteActivity extends UiBarStateActivity<SpurtLayoutListwritWriteBinding> {
    public static final int COMMIT = 0;
    public static final int COMMITTING = 1;
    public static final int COMMIT_SECOND = 2;
    public static final int CORRECTING = 3;
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private int buttonType;
    @Nullable
    private DiffResult diffResult;
    private final int dp10;
    private int escapeSeconds;
    @NotNull
    private String guideInfoContent;
    private ViewNavigationBarBinding header;
    private boolean isAddOne;
    private boolean isShowDialog;
    @Nullable
    private Paragraph item;
    @NotNull
    private final Lazy loadingDialog$delegate;
    @NotNull
    private final Lazy mScreenStatusListener$delegate;
    @Nullable
    private final StatisticService mStatisticService;
    @NotNull
    private ArrayList<LocalMediaImg> picList;
    @NotNull
    private final CoroutineScope scope;
    @NotNull
    private final Lazy sprintPicAdapter$delegate;
    @Nullable
    private SprintUpdateReturnBean sprintUpdateReturnBean;
    @Nullable
    private EnsprintTimer timer;
    @Nullable
    private Typeface typeFace;
    @NotNull
    private final Lazy viewModel$delegate;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/tpln/sprint/activity/SpurtLisWrtWriteActivity$Companion;", "", "()V", "COMMIT", "", "COMMITTING", "COMMIT_SECOND", "CORRECTING", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: SpurtLisWrtWriteActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public static /* synthetic */ void a(SpurtLisWrtWriteActivity spurtLisWrtWriteActivity, Result result) {
    }

    public static final /* synthetic */ void access$sendHomeBus(SpurtLisWrtWriteActivity spurtLisWrtWriteActivity) {
    }

    public static final /* synthetic */ void access$setDiffResult$p(SpurtLisWrtWriteActivity spurtLisWrtWriteActivity, DiffResult diffResult) {
    }

    public static final /* synthetic */ void access$setEscapeSeconds$p(SpurtLisWrtWriteActivity spurtLisWrtWriteActivity, int i) {
    }

    public static final /* synthetic */ void access$setStartTime(SpurtLisWrtWriteActivity spurtLisWrtWriteActivity) {
    }

    public static final /* synthetic */ void access$stopTimer(SpurtLisWrtWriteActivity spurtLisWrtWriteActivity) {
    }

    public static /* synthetic */ void b(SpurtLisWrtWriteActivity spurtLisWrtWriteActivity, BaseQuickAdapter baseQuickAdapter, BaseQuickAdapter baseQuickAdapter2, View view, int i) {
    }

    private final void backHome() {
    }

    private final void backPreview() {
    }

    private final void backUpdate(String str) {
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
    private final void commitPic() {
        /*
        r13 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.SpurtLisWrtWriteActivity.commitPic():void");
    }

    private final void deleteByPath(LocalMedia localMedia) {
    }

    private final void deletePic(int i) {
    }

    private final LoadingDialog getLoadingDialog() {
        return null;
    }

    private final ScreenStatusListener getMScreenStatusListener() {
        return null;
    }

    private final BaseQuickAdapter<LocalMediaImg, BaseDataBindingHolder<SprintItemPic2Binding>> getSprintPicAdapter() {
        return null;
    }

    private final ListWritViewModel getViewModel() {
        return null;
    }

    private final Object initCompareDiffStr(String str, Continuation<? super DiffResult> continuation) {
        return null;
    }

    /* renamed from: initObserve$lambda-8 */
    private static final void m585initObserve$lambda-8(SpurtLisWrtWriteActivity spurtLisWrtWriteActivity, Result result) {
    }

    /* renamed from: initView$lambda-12$lambda-10 */
    private static final boolean m586initView$lambda-12$lambda-10(View view, MotionEvent motionEvent) {
        return false;
    }

    /* renamed from: initView$lambda-14$lambda-13 */
    private static final void m587initView$lambda-14$lambda-13(SpurtLisWrtWriteActivity spurtLisWrtWriteActivity, BaseQuickAdapter baseQuickAdapter, BaseQuickAdapter baseQuickAdapter2, View view, int i) {
    }

    private final void noPass() {
    }

    private final void pass() {
    }

    private final void sendHomeBus() {
    }

    private final void sendPreviewBus() {
    }

    private final void setBtnText(@StringRes int i) {
    }

    private final void setStartTime() {
    }

    private final void stopTimer() {
    }

    private final void toNext(int i, int i2) {
    }

    private final void toNextUnit() {
    }

    private final void toWriteResult(int i) {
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

    public final boolean isShowDialog() {
        return false;
    }

    public boolean isShowRight() {
        return true;
    }

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
    }

    public void onBackClick() {
    }

    public void onBackPressed() {
    }

    protected void onDestroy() {
    }

    protected void onPause() {
    }

    public void onRequestPermissionsResult(int i, @NotNull String[] strArr, @NotNull int[] iArr) {
    }

    protected void onResume() {
    }

    protected void onStart() {
    }

    protected void onStop() {
    }

    public final void onSubmit(@NotNull View view) {
    }

    public void providerHeaderBinding(@NotNull ViewNavigationBarBinding viewNavigationBarBinding) {
    }

    public int setNavigationBarBgRes() {
        return 0;
    }

    public int setRightDrawable() {
        return 0;
    }

    public final void setShowDialog(boolean z) {
    }

    public int setTextColor() {
        return 0;
    }

    public int setTextTitle() {
        return 0;
    }
}