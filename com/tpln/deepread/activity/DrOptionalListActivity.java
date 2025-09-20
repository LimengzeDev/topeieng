package com.tpln.deepread.activity;

import android.content.Intent;
import android.graphics.Typeface;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.deepread.adapter.DrListAdapter;
import com.tpln.deepread.bean.DrOptionBookDetail;
import com.tpln.deepread.bean.IntensiveMessageVo;
import com.tpln.deepread.databinding.DrActivityListBinding;
import com.tpln.deepread.dialog.SelectLevelDialog;
import com.tpln.deepread.model.DrListViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*  JADX ERROR: IndexOutOfBoundsException in pass: ClassModifier
    java.lang.IndexOutOfBoundsException: Index: 0
    	at java.util.Collections$EmptyList.get(Collections.java:4511)
    	at jadx.core.dex.nodes.InsnNode.getArg(Unknown Source:2)
    	at jadx.core.dex.visitors.ClassModifier.removeBridgeMethod(Unknown Source:30)
    	at jadx.core.dex.visitors.ClassModifier.removeSyntheticMethods(Unknown Source:18)
    	at jadx.core.dex.visitors.ClassModifier.visit(Unknown Source:88)
    	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:0)
    	at jadx.core.ProcessClass.process(Unknown Source:54)
    	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
    	at jadx.core.ProcessClass.process(Unknown Source:68)
    	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
    	at jadx.api.JavaClass.decompile(Unknown Source:19)
    */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0016\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002J\n\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0018\u0010+\u001a\u00020%2\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0011H\u0002J\b\u0010.\u001a\u00020\u0011H\u0016J\b\u0010/\u001a\u00020%H\u0016J\b\u00100\u001a\u00020%H\u0016J\b\u00101\u001a\u00020%H\u0016J\b\u00102\u001a\u00020%H\u0002J\"\u00103\u001a\u00020%2\u0006\u00104\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\b\u00106\u001a\u0004\u0018\u000107H\u0014J\b\u00108\u001a\u00020%H\u0014J\b\u00109\u001a\u00020%H\u0016J\u0006\u0010:\u001a\u00020%J\u0012\u0010;\u001a\u00020%2\b\u0010<\u001a\u0004\u0018\u00010=H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168FX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u001b\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006>"}, d2 = {"Lcom/tpln/deepread/activity/DrOptionalListActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/deepread/databinding/DrActivityListBinding;", "()V", "bookId", "", "bookname", "isRefresh", "", "isSelectBook", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLinearLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLinearLayoutManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listBgType", "", "mAdapter", "Lcom/tpln/deepread/adapter/DrListAdapter;", "mCurrentBookRightRate", "mViewModel", "Lcom/tpln/deepread/model/DrListViewModel;", "getMViewModel", "()Lcom/tpln/deepread/model/DrListViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "selectLevel", "selectLevelDialog", "Lcom/tpln/deepread/dialog/SelectLevelDialog;", "typeface", "Landroid/graphics/Typeface;", "getTypeface", "()Landroid/graphics/Typeface;", "setTypeface", "(Landroid/graphics/Typeface;)V", "aboutListData", "", "it", "Ljava/util/ArrayList;", "Lcom/tpln/deepread/bean/IntensiveMessageVo;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getBookDetailById", "detailreadBookId", "rightRate", "getLayoutId", "initData", "initObserve", "initView", "initViewBefore", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onDestroy", "sensorsExposure", "showDrRankPage", "toPageMain", "detail", "Lcom/tpln/deepread/bean/DrOptionBookDetail;", "deepread_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "精读自选入口列表", path = "/deepread/option_list")
/* compiled from: DrOptionalListActivity.kt */
public final class DrOptionalListActivity extends UiStateActivity<DrActivityListBinding> {
    @NotNull
    private String bookId;
    @Nullable
    private String bookname;
    @JvmField
    public boolean isRefresh;
    private boolean isSelectBook;
    @Nullable
    private LinearLayoutManager linearLayoutManager;
    private int listBgType;
    @Nullable
    @JvmField
    public DrListAdapter mAdapter;
    private int mCurrentBookRightRate;
    @NotNull
    private final Lazy mViewModel$delegate;
    private int selectLevel;
    @Nullable
    private SelectLevelDialog selectLevelDialog;
    @Nullable
    private Typeface typeface;

    public static /* synthetic */ void a(DrOptionalListActivity drOptionalListActivity, View view) {
    }

    private final void aboutListData(ArrayList<IntensiveMessageVo> arrayList) {
    }

    public static final /* synthetic */ void access$aboutListData(DrOptionalListActivity drOptionalListActivity, ArrayList arrayList) {
    }

    public static final /* synthetic */ void access$setBookId$p(DrOptionalListActivity drOptionalListActivity, String str) {
    }

    public static final /* synthetic */ void access$setListBgType$p(DrOptionalListActivity drOptionalListActivity, int i) {
    }

    public static final /* synthetic */ void access$setSelectBook$p(DrOptionalListActivity drOptionalListActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setSelectLevel$p(DrOptionalListActivity drOptionalListActivity, int i) {
    }

    public static final /* synthetic */ void access$setSelectLevelDialog$p(DrOptionalListActivity drOptionalListActivity, SelectLevelDialog selectLevelDialog) {
    }

    public static final /* synthetic */ void access$toPageMain(DrOptionalListActivity drOptionalListActivity, DrOptionBookDetail drOptionBookDetail) {
    }

    public static /* synthetic */ boolean b(View view) {
        return;
    }

    public static /* synthetic */ void c(DrOptionalListActivity drOptionalListActivity, IntensiveMessageVo intensiveMessageVo) {
    }

    private final void getBookDetailById(String str, int i) {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-6$lambda-1 */
    private static final void m115initView$lambda-6$lambda-1(DrOptionalListActivity drOptionalListActivity, View view) {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-6$lambda-2 */
    private static final void m116initView$lambda-6$lambda-2(View view) {
    }

    /* renamed from: initView$lambda-6$lambda-5$lambda-4$lambda-3 */
    private static final void m117initView$lambda-6$lambda-5$lambda-4$lambda-3(DrOptionalListActivity drOptionalListActivity, IntensiveMessageVo intensiveMessageVo) {
    }

    private final void initViewBefore() {
    }

    private final void toPageMain(DrOptionBookDetail drOptionBookDetail) {
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @Nullable
    public final LinearLayoutManager getLinearLayoutManager() {
        return null;
    }

    @NotNull
    public final DrListViewModel getMViewModel() {
        return null;
    }

    @Nullable
    public final Typeface getTypeface() {
        return null;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
    }

    protected void onDestroy() {
    }

    public void sensorsExposure() {
    }

    public final void setLinearLayoutManager(@Nullable LinearLayoutManager linearLayoutManager) {
    }

    public final void setTypeface(@Nullable Typeface typeface) {
    }

    public final void showDrRankPage() {
    }
}