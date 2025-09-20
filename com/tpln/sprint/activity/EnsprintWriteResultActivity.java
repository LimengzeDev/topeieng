package com.tpln.sprint.activity;

import android.view.KeyEvent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.sprint.activity.image.LocalMediaImg;
import com.tpln.sprint.databinding.EnsprintActivityWriteResultBinding;
import com.tpln.sprint.databinding.SprintItemPic2Binding;
import com.tpln.sprint.viewmodel.SprintMainViewModel;
import com.tpln.view.adapter.adapterHelper.BaseQuickAdapter;
import com.tpln.view.adapter.adapterHelper.viewholder.BaseDataBindingHolder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020'H\u0002J\b\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020'H\u0016J\b\u0010.\u001a\u00020)H\u0002J\b\u0010/\u001a\u00020)H\u0016J\b\u00100\u001a\u00020)H\u0016J\b\u00101\u001a\u00020)H\u0002J\b\u00102\u001a\u00020)H\u0016J\b\u00103\u001a\u00020)H\u0002J\b\u00104\u001a\u00020)H\u0016J\u001a\u00105\u001a\u0002062\u0006\u00107\u001a\u00020'2\b\u00108\u001a\u0004\u0018\u000109H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R.\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016j\n\u0012\u0004\u0012\u00020\u0017\u0018\u0001`\u0018X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R-\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0 8BX\u0002¢\u0006\f\n\u0004\b%\u0010\t\u001a\u0004\b#\u0010$R\u0012\u0010&\u001a\u00020'8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/tpln/sprint/activity/EnsprintWriteResultActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/EnsprintActivityWriteResultBinding;", "()V", "mViewModel", "Lcom/tpln/sprint/viewmodel/SprintMainViewModel;", "getMViewModel", "()Lcom/tpln/sprint/viewmodel/SprintMainViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "matchInfo", "", "", "getMatchInfo", "()Ljava/util/List;", "setMatchInfo", "(Ljava/util/List;)V", "matchInfoJson", "matchInfoSample", "getMatchInfoSample", "setMatchInfoSample", "picList", "Ljava/util/ArrayList;", "Lcom/tpln/sprint/activity/image/LocalMediaImg;", "Lkotlin/collections/ArrayList;", "getPicList", "()Ljava/util/ArrayList;", "setPicList", "(Ljava/util/ArrayList;)V", "picListJson", "secondCourseId", "sprintPicAdapter", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseDataBindingHolder;", "Lcom/tpln/sprint/databinding/SprintItemPic2Binding;", "getSprintPicAdapter", "()Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "sprintPicAdapter$delegate", "sptrintWriteStatusType", "", "back", "", "type", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initAdapter", "initArgus", "initData", "initMatchInfoSample", "initObserve", "initParams", "initView", "onKeyDown", "", "keyCode", "event", "Landroid/view/KeyEvent;", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "i冲刺 听写，范文默写，知识拓展 结果页", path = "/sprint/write/skills")
/* compiled from: EnsprintWriteResultActivity.kt */
public final class EnsprintWriteResultActivity extends UiStateActivity<EnsprintActivityWriteResultBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy mViewModel$delegate;
    @Nullable
    private List<String> matchInfo;
    @Autowired(name = "SPRINT_DATA")
    @Nullable
    @JvmField
    public String matchInfoJson;
    @NotNull
    private List<String> matchInfoSample;
    @Nullable
    private ArrayList<LocalMediaImg> picList;
    @Autowired(name = "SPRINT_PIC_LIDT")
    @Nullable
    @JvmField
    public String picListJson;
    @Autowired(name = "secondCourseId")
    @Nullable
    @JvmField
    public String secondCourseId;
    @NotNull
    private final Lazy sprintPicAdapter$delegate;
    @Autowired(name = "sptrint_Write_Status_Type")
    @JvmField
    public int sptrintWriteStatusType;

    public static /* synthetic */ void a(EnsprintWriteResultActivity ensprintWriteResultActivity, Object obj) {
    }

    public static final /* synthetic */ void access$back(EnsprintWriteResultActivity ensprintWriteResultActivity, int i) {
    }

    public static /* synthetic */ void b(EnsprintWriteResultActivity ensprintWriteResultActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    private final void back(int i) {
    }

    private final SprintMainViewModel getMViewModel() {
        return null;
    }

    private final BaseQuickAdapter<LocalMediaImg, BaseDataBindingHolder<SprintItemPic2Binding>> getSprintPicAdapter() {
        return null;
    }

    private final void initAdapter() {
    }

    /* renamed from: initAdapter$lambda-9$lambda-8 */
    private static final void m502initAdapter$lambda-9$lambda-8(EnsprintWriteResultActivity ensprintWriteResultActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    private final void initMatchInfoSample() {
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m503initObserve$lambda-2(EnsprintWriteResultActivity ensprintWriteResultActivity, Object obj) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0001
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
    private final void initParams() {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x0025 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.EnsprintWriteResultActivity.initParams():void");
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

    @Nullable
    public final List<String> getMatchInfo() {
        return null;
    }

    @NotNull
    public final List<String> getMatchInfoSample() {
        return null;
    }

    @Nullable
    public final ArrayList<LocalMediaImg> getPicList() {
        return null;
    }

    public void initArgus() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    public final void setMatchInfo(@Nullable List<String> list) {
    }

    public final void setMatchInfoSample(@NotNull List<String> list) {
    }

    public final void setPicList(@Nullable ArrayList<LocalMediaImg> arrayList) {
    }
}