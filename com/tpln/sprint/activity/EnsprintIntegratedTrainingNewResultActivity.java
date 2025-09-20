package com.tpln.sprint.activity;

import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.LexiconProvider;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.sprint.activity.EnsprintIntegratedTrainingNewResultActivity$initRvRightOrWrong$madapter$2.AnonymousClass1;
import com.tpln.sprint.bean.SprintITAnswerNewBean;
import com.tpln.sprint.bean.SprintITResultNewBean;
import com.tpln.sprint.databinding.EnsprintActivityIntegratedTrainingNewResultBinding;
import com.tpln.sprint.databinding.SprintItemIntegratedTrainingNewResultBinding;
import com.tpln.sprint.view.SprintBottomButtonView.ButtonFunctionType;
import com.tpln.sprint.viewmodel.SprintIntegratedTrainingResultViewModel;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001d\u001a\u00020\u0012H\u0002J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010 \u001a\u00020\u0012H\u0002J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\u0012H\u0016J\b\u0010$\u001a\u00020\u0012H\u0016J\b\u0010%\u001a\u00020\u0012H\u0016J\u0012\u0010&\u001a\u00020\u00122\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010'\u001a\u00020\u0012H\u0016J\b\u0010(\u001a\u00020)H\u0002J\"\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\"2\u0006\u0010,\u001a\u00020\"2\b\u0010-\u001a\u0004\u0018\u00010.H\u0014J\u001a\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020\"2\b\u00101\u001a\u0004\u0018\u000102H\u0016J\b\u00103\u001a\u00020\u0012H\u0014J\b\u00104\u001a\u00020\u0012H\u0014R\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R&\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001a¨\u00065²\u0006\u0016\u00106\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020907X\u0002"}, d2 = {"Lcom/tpln/sprint/activity/EnsprintIntegratedTrainingNewResultActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/EnsprintActivityIntegratedTrainingNewResultBinding;", "()V", "dataPath", "", "itResultBean", "Lcom/tpln/sprint/bean/SprintITResultNewBean;", "getItResultBean", "()Lcom/tpln/sprint/bean/SprintITResultNewBean;", "setItResultBean", "(Lcom/tpln/sprint/bean/SprintITResultNewBean;)V", "ldsqData", "lexiconProvider", "Lcom/tpln/core/router/provider/LexiconProvider;", "onClickListener", "Lkotlin/Function1;", "Lcom/tpln/sprint/view/SprintBottomButtonView$ButtonFunctionType;", "", "getOnClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnClickListener", "(Lkotlin/jvm/functions/Function1;)V", "viewModel", "Lcom/tpln/sprint/viewmodel/SprintIntegratedTrainingResultViewModel;", "getViewModel", "()Lcom/tpln/sprint/viewmodel/SprintIntegratedTrainingResultViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "back", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "clearCache", "getLayoutId", "", "initArgus", "initData", "initObserve", "initRvRightOrWrong", "initView", "isAllRight", "", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onPause", "onResume", "enSprint_release", "madapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/sprint/bean/SprintITAnswerNewBean;", "Lcom/tpln/sprint/databinding/SprintItemIntegratedTrainingNewResultBinding;"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "新综合训练结果页", path = "/sprint/integrated/newtraining")
/* compiled from: EnsprintIntegratedTrainingNewResultActivity.kt */
public final class EnsprintIntegratedTrainingNewResultActivity extends UiStateActivity<EnsprintActivityIntegratedTrainingNewResultBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    @Autowired(name = "SPRINT_DATA_PATH")
    @JvmField
    public String dataPath;
    @Nullable
    private SprintITResultNewBean itResultBean;
    @NotNull
    @Autowired(name = "SPRINT_DATA")
    @JvmField
    public String ldsqData;
    @Nullable
    private LexiconProvider lexiconProvider;
    @NotNull
    private Function1<? super ButtonFunctionType, Unit> onClickListener;
    @NotNull
    private final Lazy viewModel$delegate;

    public static final /* synthetic */ void access$back(EnsprintIntegratedTrainingNewResultActivity ensprintIntegratedTrainingNewResultActivity) {
    }

    public static final /* synthetic */ void access$clearCache(EnsprintIntegratedTrainingNewResultActivity ensprintIntegratedTrainingNewResultActivity) {
    }

    private final void back() {
    }

    private final void clearCache() {
    }

    private final SprintIntegratedTrainingResultViewModel getViewModel() {
        return null;
    }

    private final void initRvRightOrWrong(SprintITResultNewBean sprintITResultNewBean) {
    }

    /* renamed from: initRvRightOrWrong$lambda-2 */
    private static final BaseRVSimpleAdapter<SprintITAnswerNewBean, SprintItemIntegratedTrainingNewResultBinding> m483initRvRightOrWrong$lambda-2(Lazy<AnonymousClass1> lazy) {
        return null;
    }

    private final boolean isAllRight() {
        return false;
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

    @Nullable
    public final SprintITResultNewBean getItResultBean() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @NotNull
    public final Function1<ButtonFunctionType, Unit> getOnClickListener() {
        return null;
    }

    public void initArgus() {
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
    public void initData() {
        /*
        r7 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.EnsprintIntegratedTrainingNewResultActivity.initData():void");
    }

    public void initObserve() {
    }

    public void initView() {
    }

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    public final void setItResultBean(@Nullable SprintITResultNewBean sprintITResultNewBean) {
    }

    public final void setOnClickListener(@NotNull Function1<? super ButtonFunctionType, Unit> function1) {
    }
}