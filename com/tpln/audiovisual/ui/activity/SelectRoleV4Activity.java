package com.tpln.audiovisual.ui.activity;

import android.content.BroadcastReceiver;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.audiovisual.databinding.ActivityInitationSelectRoleBinding;
import com.tpln.audiovisual.model.EpisodeDetailMode;
import com.tpln.audiovisual.model.ReadingRoleVo;
import com.tpln.audiovisual.viewmodel.AudioVisualGameViewModel;
import com.tpln.core.router.provider.SmartGoHomeService;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010!\u001a\u00020\"H\u0016J\u0017\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0002\u0010'J\b\u0010(\u001a\u00020$H\u0016J\b\u0010)\u001a\u00020\tH\u0016J\b\u0010*\u001a\u00020$H\u0002J\b\u0010+\u001a\u00020$H\u0016J\b\u0010,\u001a\u00020$H\u0016J\b\u0010-\u001a\u00020$H\u0016J\b\u0010.\u001a\u00020$H\u0016J\u0010\u0010/\u001a\u00020$2\u0006\u00100\u001a\u000201H\u0016J\u0012\u00102\u001a\u00020$2\b\u00103\u001a\u0004\u0018\u000104H\u0014J\b\u00105\u001a\u00020$H\u0014J\u001a\u00106\u001a\u00020\u00052\u0006\u00107\u001a\u00020\t2\b\u00108\u001a\u0004\u0018\u000109H\u0016J\b\u0010:\u001a\u00020$H\u0014J\u0010\u0010;\u001a\u00020$2\u0006\u0010<\u001a\u00020\u0010H\u0002J\b\u0010=\u001a\u00020$H\u0016J\u0010\u0010>\u001a\u00020$2\u0006\u0010?\u001a\u00020&H\u0016J\b\u0010@\u001a\u00020$H\u0002J\u0014\u0010A\u001a\u00020$2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXD¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011X.¢\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00138BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0004¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/tpln/audiovisual/ui/activity/SelectRoleV4Activity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/audiovisual/databinding/ActivityInitationSelectRoleBinding;", "()V", "isInitOk", "", "mAudioSource", "", "mDefaultPageCount", "", "mEntryStepData", "Lcom/tpln/audiovisual/model/EpisodeDetailMode;", "mPosition", "mPrePageOrientation", "mRoleList", "Ljava/util/ArrayList;", "Lcom/tpln/audiovisual/model/ReadingRoleVo;", "Lkotlin/collections/ArrayList;", "mSmartService", "Lcom/tpln/core/router/provider/SmartGoHomeService;", "getMSmartService", "()Lcom/tpln/core/router/provider/SmartGoHomeService;", "mSmartService$delegate", "Lkotlin/Lazy;", "mViewModel", "Lcom/tpln/audiovisual/viewmodel/AudioVisualGameViewModel;", "getMViewModel", "()Lcom/tpln/audiovisual/viewmodel/AudioVisualGameViewModel;", "mViewModel$delegate", "onPageChangeCallback", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "receiver", "Landroid/content/BroadcastReceiver;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "enterEpisodeForMedSkip", "", "nextAudioVisualEpisodeId", "", "(Ljava/lang/Long;)V", "finish", "getLayoutId", "hideBottomUIMenu", "initArgus", "initData", "initObserve", "initView", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onResume", "selectRoleAndStart", "roleInfo", "sensorsExposure", "sensorsLeave", "duration", "settlementForBackToMain", "toastError", "errorMsg", "audiovisual_englishDebug"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "视听跟读选择角色页", path = "/audiovisual/select_role")
/* compiled from: SelectRoleV4Activity.kt */
public final class SelectRoleV4Activity extends UiStateActivity<ActivityInitationSelectRoleBinding> {
    private boolean isInitOk;
    @NotNull
    private String mAudioSource;
    private final int mDefaultPageCount;
    @Nullable
    private EpisodeDetailMode mEntryStepData;
    private int mPosition;
    private int mPrePageOrientation;
    private ArrayList<ReadingRoleVo> mRoleList;
    @NotNull
    private final Lazy mSmartService$delegate;
    @NotNull
    private final Lazy mViewModel$delegate;
    @Nullable
    private OnPageChangeCallback onPageChangeCallback;
    @NotNull
    private final BroadcastReceiver receiver;

    public static /* synthetic */ void a(SelectRoleV4Activity selectRoleV4Activity, Result result) {
    }

    /* renamed from: access$finish$s-2032065428 */
    public static final /* synthetic */ void m93access$finish$s-2032065428(SelectRoleV4Activity selectRoleV4Activity) {
    }

    public static final /* synthetic */ void access$selectRoleAndStart(SelectRoleV4Activity selectRoleV4Activity, ReadingRoleVo readingRoleVo) {
    }

    public static final /* synthetic */ void access$setMPosition$p(SelectRoleV4Activity selectRoleV4Activity, int i) {
    }

    public static final /* synthetic */ void access$setOnPageChangeCallback$p(SelectRoleV4Activity selectRoleV4Activity, OnPageChangeCallback onPageChangeCallback) {
    }

    public static final /* synthetic */ void access$settlementForBackToMain(SelectRoleV4Activity selectRoleV4Activity) {
    }

    private final void enterEpisodeForMedSkip(Long l) {
    }

    private final SmartGoHomeService getMSmartService() {
        return null;
    }

    private final AudioVisualGameViewModel getMViewModel() {
        return null;
    }

    private final void hideBottomUIMenu() {
    }

    /* renamed from: initObserve$lambda-12 */
    private static final void m94initObserve$lambda-12(SelectRoleV4Activity selectRoleV4Activity, Result result) {
    }

    private final void selectRoleAndStart(ReadingRoleVo readingRoleVo) {
    }

    private final void settlementForBackToMain() {
    }

    private final void toastError(String str) {
    }

    static /* synthetic */ void toastError$default(SelectRoleV4Activity selectRoleV4Activity, String str, int i, Object obj) {
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public void finish() {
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

    public void onConfigurationChanged(@NotNull Configuration configuration) {
    }

    protected void onCreate(@Nullable Bundle bundle) {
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
    protected void onDestroy() {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.audiovisual.ui.activity.SelectRoleV4Activity.onDestroy():void");
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    protected void onResume() {
    }

    public void sensorsExposure() {
    }

    public void sensorsLeave(long j) {
    }
}