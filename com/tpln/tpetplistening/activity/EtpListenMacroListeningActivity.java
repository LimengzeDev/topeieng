package com.tpln.tpetplistening.activity;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.view.KeyEvent;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.MutableLiveData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.SmartGoHomeService;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.core.utils.ScreenStatusListener;
import com.tpln.core.utils.timing.TimingObserver;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.readbook.fragment.ReadBookIntegratedFragment;
import com.tpln.tpetplistening.bean.EtpListenMacroRepeatLoopItem;
import com.tpln.tpetplistening.bean.EtpListenMacroTimingStopItem;
import com.tpln.tpetplistening.bean.ReadBookModel;
import com.tpln.tpetplistening.databinding.ActivityEtplistenMacroListeningLayoutBinding;
import com.tpln.tpetplistening.dialog.EtpListenMacroListDialog;
import com.tpln.tpetplistening.dialog.EtpListenMacroRepeatLoopDialog;
import com.tpln.tpetplistening.dialog.EtpListenMacroRightTopSetDialog;
import com.tpln.tpetplistening.dialog.EtpListenMacroStopPlaySetDialog;
import com.tpln.tpetplistening.dialog.EtpListenMacroVocabularyMarkDialog;
import com.tpln.tpetplistening.dialog.EtpListenMacroVocabularyMarkDialog.MarkState;
import com.tpln.tpetplistening.fragment.EtpListenMacroListeningFragment;
import com.tpln.tpetplistening.view.SentenceModelView.SentenceModelState;
import com.tpln.tpetplistening.viewModel.CollectionModel;
import com.tpln.tpetplistening.viewModel.ETPListenMacroViewModel;
import com.tpln.tpetplistening.viewModel.ExamLevels;
import com.tpln.tpetplistening.viewModel.ModelShow;
import com.tpln.tpetplistening.viewModel.ResourceInfo;
import com.tpln.tpetplistening.viewModel.SettlementModel;
import com.tpln.view.dialog.BaseLoadingDialog;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010S\u001a\u00020TH\u0002J\n\u0010U\u001a\u0004\u0018\u00010VH\u0016J\b\u0010W\u001a\u00020TH\u0002J\b\u0010X\u001a\u00020TH\u0002J\u001c\u0010Y\u001a\u00020T2\b\u0010Z\u001a\u0004\u0018\u00010[2\b\b\u0002\u0010\\\u001a\u00020\u001eH\u0002J\u0006\u0010]\u001a\u00020\bJ\n\u0010^\u001a\u0004\u0018\u00010>H\u0002J\b\u0010_\u001a\u00020\bH\u0016J:\u0010`\u001a\u00020T2\u0006\u0010a\u001a\u00020\n2\u0006\u0010b\u001a\u00020\n2\u0006\u0010c\u001a\u00020\n2\u0006\u0010d\u001a\u00020\n2\u0006\u0010e\u001a\u00020\n2\b\b\u0002\u0010f\u001a\u00020\u001eH\u0002J\u001c\u0010g\u001a\u00020T2\b\u0010Z\u001a\u0004\u0018\u00010[2\b\b\u0002\u0010\\\u001a\u00020\u001eH\u0002J\u0018\u0010h\u001a\u00020T2\u000e\u0010i\u001a\n\u0012\u0004\u0012\u00020<\u0018\u000106H\u0002J*\u0010j\u001a\u00020T2\b\b\u0002\u0010\\\u001a\u00020\u001e2\u0018\u0010k\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0004\u0012\u00020T0lJ\b\u0010m\u001a\u00020TH\u0016J\u001e\u0010n\u001a\u00020T2\u0006\u0010\t\u001a\u00020\n2\f\u0010k\u001a\b\u0012\u0004\u0012\u00020T0oH\u0002J\b\u0010p\u001a\u00020TH\u0017J\b\u0010q\u001a\u00020TH\u0002J\u0010\u0010r\u001a\u00020T2\u0006\u0010s\u001a\u00020tH\u0002J\b\u0010u\u001a\u00020TH\u0016J\b\u0010v\u001a\u00020TH\u0002J\b\u0010w\u001a\u00020TH\u0017J\b\u0010x\u001a\u00020TH\u0002J\u0012\u0010y\u001a\u00020T2\b\b\u0002\u0010f\u001a\u00020\u001eH\u0002J\u001c\u0010z\u001a\u00020T2\b\b\u0002\u0010{\u001a\u00020\u001e2\b\b\u0002\u0010|\u001a\u00020\u001eH\u0002J\b\u0010}\u001a\u00020TH\u0014J\u001c\u0010~\u001a\u00020\u001e2\u0006\u0010\u001a\u00020\b2\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0016J\t\u0010\u0001\u001a\u00020TH\u0014J\t\u0010\u0001\u001a\u00020TH\u0002J\t\u0010\u0001\u001a\u00020TH\u0002J\u0013\u0010\u0001\u001a\u00020T2\b\b\u0002\u0010f\u001a\u00020\u001eH\u0002J\u0007\u0010\u0001\u001a\u00020TJ\t\u0010\u0001\u001a\u00020TH\u0016J\u0012\u0010\u0001\u001a\u00020T2\u0007\u0010\u0001\u001a\u00020\bH\u0002J\u0014\u0010\u0001\u001a\u00020T2\t\b\u0002\u0010\u0001\u001a\u00020\nH\u0002J\u0017\u0010\u0001\u001a\u00020T2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020>0\u0005H\u0002J\t\u0010\u0001\u001a\u00020TH\u0002J\t\u0010\u0001\u001a\u00020TH\u0002J\u0015\u0010\u0001\u001a\u00020T2\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0002J4\u0010\u0001\u001a\u00020T2\n\u0010\u0001\u001a\u0005\u0018\u00010\u00012\b\b\u0002\u0010{\u001a\u00020\u001e2\b\b\u0002\u0010|\u001a\u00020\u001e2\t\b\u0002\u0010\u0001\u001a\u00020\u001eH\u0002J8\u0010\u0001\u001a\u00020T2\b\b\u0002\u0010{\u001a\u00020\u001e2\b\b\u0002\u0010|\u001a\u00020\u001e2\t\b\u0002\u0010\u0001\u001a\u00020\u001e2\u000e\b\u0002\u0010k\u001a\b\u0012\u0004\u0012\u00020T0oH\u0002R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010%\u001a\u00020&8BX\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b'\u0010(R\u001d\u0010+\u001a\u0004\u0018\u00010,8FX\u0002¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b-\u0010.R\u001d\u00100\u001a\u0004\u0018\u0001018FX\u0002¢\u0006\f\n\u0004\b4\u0010*\u001a\u0004\b2\u00103R\u0016\u00105\u001a\n\u0012\u0004\u0012\u000207\u0018\u000106X\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010;\u001a\n\u0012\u0004\u0012\u00020<\u0018\u000106X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010=\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020AX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020AX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010D\u001a\u0004\u0018\u00010EX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u000e\u0010J\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010MX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u00010OX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010P\u001a\b\u0012\u0004\u0012\u00020R0QX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0001"}, d2 = {"Lcom/tpln/tpetplistening/activity/EtpListenMacroListeningActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/tpetplistening/databinding/ActivityEtplistenMacroListeningLayoutBinding;", "()V", "bookList", "", "Lcom/tpln/tpetplistening/bean/ReadBookModel;", "currentSentence", "", "dataPath", "", "enterInfo", "etpListenMacroListDialog", "Lcom/tpln/tpetplistening/dialog/EtpListenMacroListDialog;", "etpListenMacroRepeatLoopDialog", "Lcom/tpln/tpetplistening/dialog/EtpListenMacroRepeatLoopDialog;", "etpListenMacroRightTopSetDialog", "Lcom/tpln/tpetplistening/dialog/EtpListenMacroRightTopSetDialog;", "etpListenMacroStopPlaySetDialog", "Lcom/tpln/tpetplistening/dialog/EtpListenMacroStopPlaySetDialog;", "etpListenMacroVocabularyMarkDialog", "Lcom/tpln/tpetplistening/dialog/EtpListenMacroVocabularyMarkDialog;", "homekeyBroadcastReceiver", "Landroid/content/BroadcastReceiver;", "getHomekeyBroadcastReceiver", "()Landroid/content/BroadcastReceiver;", "setHomekeyBroadcastReceiver", "(Landroid/content/BroadcastReceiver;)V", "initbookList", "isFirstLoadData", "", "isUpataSunccess", "listenSourceId", "listenSourceType", "listenSourceTypeIndex", "loadingDialog", "Lcom/tpln/view/dialog/BaseLoadingDialog;", "mScreenStatusListener", "Lcom/tpln/core/utils/ScreenStatusListener;", "getMScreenStatusListener", "()Lcom/tpln/core/utils/ScreenStatusListener;", "mScreenStatusListener$delegate", "Lkotlin/Lazy;", "mSmartGoHomeService", "Lcom/tpln/core/router/provider/SmartGoHomeService;", "getMSmartGoHomeService", "()Lcom/tpln/core/router/provider/SmartGoHomeService;", "mSmartGoHomeService$delegate", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "getMStatisticService", "()Lcom/tpln/core/router/provider/StatisticService;", "mStatisticService$delegate", "mTabInfoList", "", "Lcom/tpln/tpetplistening/viewModel/ModelShow;", "mainViewModel", "Lcom/tpln/tpetplistening/viewModel/ETPListenMacroViewModel;", "mresourceInfoIndex", "mresourceInfoList", "Lcom/tpln/tpetplistening/viewModel/ResourceInfo;", "mresourceInfoListLoop", "Lcom/tpln/tpetplistening/bean/EtpListenMacroRepeatLoopItem;", "mresourceInfoLoopListIndex", "noUpdataTimeNumber", "", "pageNo", "pageSize", "readBookFragment", "Lcom/tpln/tpetplistening/fragment/EtpListenMacroListeningFragment;", "getReadBookFragment", "()Lcom/tpln/tpetplistening/fragment/EtpListenMacroListeningFragment;", "setReadBookFragment", "(Lcom/tpln/tpetplistening/fragment/EtpListenMacroListeningFragment;)V", "startIndex", "timeStart", "timingObserver", "Lcom/tpln/core/utils/timing/TimingObserver;", "timingStopItem", "Lcom/tpln/tpetplistening/bean/EtpListenMacroTimingStopItem;", "vocabularyMarkModel", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tpln/tpetplistening/dialog/EtpListenMacroVocabularyMarkDialog$MarkState;", "backDialogShow", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "closeModelView", "closeSpeedView", "getCollectionData", "collectionModel", "Lcom/tpln/tpetplistening/viewModel/CollectionModel;", "isFistLoad", "getCurrentSentenceIndex", "getInfoLoopData", "getLayoutId", "getListenSource", "resourceId", "resourceVersion", "downloadPath", "pwd", "resourceType", "isAutoPlay", "getRecentLearningListData", "getRecentPlayData", "resourceList", "getVocabularyData", "onSuccess", "Lkotlin/Function1;", "initArgus", "initBookReadDate", "Lkotlin/Function0;", "initData", "initFragment", "initLastData", "last", "Lcom/tpln/tpetplistening/view/SentenceModelView$SentenceModelState;", "initObserve", "initPageData", "initView", "lastArticle", "nextArticle", "noUpdataTime", "isLast", "isUpArticle", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onPause", "playClick", "playLongtimeClick", "preArticle", "resetPlayComplete", "resumeRemoteData", "setPlayStatus", "playBtnStatus", "showLoadDialog", "string", "showLoopSetDialog", "showModelView", "showRightTopSetDialog", "showVocabularyMarkDialog", "data", "Lcom/tpln/tpetplistening/viewModel/ExamLevels;", "updataMacroTimeLiveData", "settlementModel", "Lcom/tpln/tpetplistening/viewModel/SettlementModel;", "isNextPlay", "updataTime", "etplistening_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "泛听首页", path = "/app/macrolistening")
/* compiled from: EtpListenMacroListeningActivity.kt */
public final class EtpListenMacroListeningActivity extends UiStateActivity<ActivityEtplistenMacroListeningLayoutBinding> {
    @Nullable
    private List<ReadBookModel> bookList;
    private int currentSentence;
    @NotNull
    private String dataPath;
    private int enterInfo;
    @Nullable
    private EtpListenMacroListDialog etpListenMacroListDialog;
    @Nullable
    private EtpListenMacroRepeatLoopDialog etpListenMacroRepeatLoopDialog;
    @Nullable
    private EtpListenMacroRightTopSetDialog etpListenMacroRightTopSetDialog;
    @Nullable
    private EtpListenMacroStopPlaySetDialog etpListenMacroStopPlaySetDialog;
    @Nullable
    private EtpListenMacroVocabularyMarkDialog etpListenMacroVocabularyMarkDialog;
    @Nullable
    private BroadcastReceiver homekeyBroadcastReceiver;
    @Nullable
    private List<ReadBookModel> initbookList;
    private boolean isFirstLoadData;
    private boolean isUpataSunccess;
    @NotNull
    private String listenSourceId;
    @NotNull
    private String listenSourceType;
    @NotNull
    private String listenSourceTypeIndex;
    @Nullable
    private BaseLoadingDialog loadingDialog;
    @NotNull
    private final Lazy mScreenStatusListener$delegate;
    @NotNull
    private final Lazy mSmartGoHomeService$delegate;
    @NotNull
    private final Lazy mStatisticService$delegate;
    @Nullable
    private List<ModelShow> mTabInfoList;
    @Nullable
    private ETPListenMacroViewModel mainViewModel;
    private int mresourceInfoIndex;
    @Nullable
    private List<ResourceInfo> mresourceInfoList;
    @Nullable
    private List<EtpListenMacroRepeatLoopItem> mresourceInfoListLoop;
    private int mresourceInfoLoopListIndex;
    private long noUpdataTimeNumber;
    private long pageNo;
    private long pageSize;
    @Nullable
    private EtpListenMacroListeningFragment readBookFragment;
    private int startIndex;
    private int timeStart;
    @Nullable
    private TimingObserver timingObserver;
    @Nullable
    private EtpListenMacroTimingStopItem timingStopItem;
    @NotNull
    private MutableLiveData<MarkState> vocabularyMarkModel;

    public static final /* synthetic */ void access$backDialogShow(EtpListenMacroListeningActivity etpListenMacroListeningActivity) {
    }

    public static final /* synthetic */ void access$closeModelView(EtpListenMacroListeningActivity etpListenMacroListeningActivity) {
    }

    public static final /* synthetic */ void access$closeSpeedView(EtpListenMacroListeningActivity etpListenMacroListeningActivity) {
    }

    public static final /* synthetic */ void access$getCollectionData(EtpListenMacroListeningActivity etpListenMacroListeningActivity, CollectionModel collectionModel, boolean z) {
    }

    public static final /* synthetic */ void access$getListenSource(EtpListenMacroListeningActivity etpListenMacroListeningActivity, String str, String str2, String str3, String str4, String str5, boolean z) {
    }

    public static final /* synthetic */ void access$getRecentLearningListData(EtpListenMacroListeningActivity etpListenMacroListeningActivity, CollectionModel collectionModel, boolean z) {
    }

    public static final /* synthetic */ void access$getRecentPlayData(EtpListenMacroListeningActivity etpListenMacroListeningActivity, List list) {
    }

    public static final /* synthetic */ void access$initBookReadDate(EtpListenMacroListeningActivity etpListenMacroListeningActivity, String str, Function0 function0) {
    }

    public static final /* synthetic */ void access$initFragment(EtpListenMacroListeningActivity etpListenMacroListeningActivity) {
    }

    public static final /* synthetic */ void access$initLastData(EtpListenMacroListeningActivity etpListenMacroListeningActivity, SentenceModelState sentenceModelState) {
    }

    public static final /* synthetic */ void access$initPageData(EtpListenMacroListeningActivity etpListenMacroListeningActivity) {
    }

    public static final /* synthetic */ void access$playClick(EtpListenMacroListeningActivity etpListenMacroListeningActivity) {
    }

    public static final /* synthetic */ void access$setBookList$p(EtpListenMacroListeningActivity etpListenMacroListeningActivity, List list) {
    }

    public static final /* synthetic */ void access$setCurrentSentence$p(EtpListenMacroListeningActivity etpListenMacroListeningActivity, int i) {
    }

    public static final /* synthetic */ void access$setDataPath$p(EtpListenMacroListeningActivity etpListenMacroListeningActivity, String str) {
    }

    public static final /* synthetic */ void access$setEnterInfo$p(EtpListenMacroListeningActivity etpListenMacroListeningActivity, int i) {
    }

    public static final /* synthetic */ void access$setEtpListenMacroListDialog$p(EtpListenMacroListeningActivity etpListenMacroListeningActivity, EtpListenMacroListDialog etpListenMacroListDialog) {
    }

    public static final /* synthetic */ void access$setEtpListenMacroStopPlaySetDialog$p(EtpListenMacroListeningActivity etpListenMacroListeningActivity, EtpListenMacroStopPlaySetDialog etpListenMacroStopPlaySetDialog) {
    }

    public static final /* synthetic */ void access$setInitbookList$p(EtpListenMacroListeningActivity etpListenMacroListeningActivity, List list) {
    }

    public static final /* synthetic */ void access$setListenSourceId$p(EtpListenMacroListeningActivity etpListenMacroListeningActivity, String str) {
    }

    public static final /* synthetic */ void access$setListenSourceType$p(EtpListenMacroListeningActivity etpListenMacroListeningActivity, String str) {
    }

    public static final /* synthetic */ void access$setMresourceInfoIndex$p(EtpListenMacroListeningActivity etpListenMacroListeningActivity, int i) {
    }

    public static final /* synthetic */ void access$setMresourceInfoList$p(EtpListenMacroListeningActivity etpListenMacroListeningActivity, List list) {
    }

    public static final /* synthetic */ void access$setMresourceInfoListLoop$p(EtpListenMacroListeningActivity etpListenMacroListeningActivity, List list) {
    }

    public static final /* synthetic */ void access$setMresourceInfoLoopListIndex$p(EtpListenMacroListeningActivity etpListenMacroListeningActivity, int i) {
    }

    public static final /* synthetic */ void access$setNoUpdataTimeNumber$p(EtpListenMacroListeningActivity etpListenMacroListeningActivity, long j) {
    }

    public static final /* synthetic */ void access$setPageNo$p(EtpListenMacroListeningActivity etpListenMacroListeningActivity, long j) {
    }

    public static final /* synthetic */ void access$setPlayStatus(EtpListenMacroListeningActivity etpListenMacroListeningActivity, int i) {
    }

    public static final /* synthetic */ void access$setTimeStart$p(EtpListenMacroListeningActivity etpListenMacroListeningActivity, int i) {
    }

    public static final /* synthetic */ void access$setTimingStopItem$p(EtpListenMacroListeningActivity etpListenMacroListeningActivity, EtpListenMacroTimingStopItem etpListenMacroTimingStopItem) {
    }

    public static final /* synthetic */ void access$setUpataSunccess$p(EtpListenMacroListeningActivity etpListenMacroListeningActivity, boolean z) {
    }

    public static final /* synthetic */ void access$showLoadDialog(EtpListenMacroListeningActivity etpListenMacroListeningActivity, String str) {
    }

    public static final /* synthetic */ void access$showLoopSetDialog(EtpListenMacroListeningActivity etpListenMacroListeningActivity, List list) {
    }

    public static final /* synthetic */ void access$showModelView(EtpListenMacroListeningActivity etpListenMacroListeningActivity) {
    }

    public static final /* synthetic */ void access$showRightTopSetDialog(EtpListenMacroListeningActivity etpListenMacroListeningActivity) {
    }

    public static final /* synthetic */ void access$showVocabularyMarkDialog(EtpListenMacroListeningActivity etpListenMacroListeningActivity, ExamLevels examLevels) {
    }

    public static final /* synthetic */ void access$updataMacroTimeLiveData(EtpListenMacroListeningActivity etpListenMacroListeningActivity, SettlementModel settlementModel, boolean z, boolean z2, boolean z3) {
    }

    public static final /* synthetic */ void access$updataTime(EtpListenMacroListeningActivity etpListenMacroListeningActivity, boolean z, boolean z2, boolean z3, Function0 function0) {
    }

    private final void backDialogShow() {
    }

    private final void closeModelView() {
    }

    private final void closeSpeedView() {
    }

    private final void getCollectionData(CollectionModel collectionModel, boolean z) {
    }

    static /* synthetic */ void getCollectionData$default(EtpListenMacroListeningActivity etpListenMacroListeningActivity, CollectionModel collectionModel, boolean z, int i, Object obj) {
    }

    private final EtpListenMacroRepeatLoopItem getInfoLoopData() {
        return null;
    }

    private final void getListenSource(String str, String str2, String str3, String str4, String str5, boolean z) {
    }

    static /* synthetic */ void getListenSource$default(EtpListenMacroListeningActivity etpListenMacroListeningActivity, String str, String str2, String str3, String str4, String str5, boolean z, int i, Object obj) {
    }

    private final ScreenStatusListener getMScreenStatusListener() {
        return null;
    }

    private final void getRecentLearningListData(CollectionModel collectionModel, boolean z) {
    }

    static /* synthetic */ void getRecentLearningListData$default(EtpListenMacroListeningActivity etpListenMacroListeningActivity, CollectionModel collectionModel, boolean z, int i, Object obj) {
    }

    private final void getRecentPlayData(List<ResourceInfo> list) {
    }

    public static /* synthetic */ void getVocabularyData$default(EtpListenMacroListeningActivity etpListenMacroListeningActivity, boolean z, Function1 function1, int i, Object obj) {
    }

    private final void initBookReadDate(String str, Function0<Unit> function0) {
    }

    private final void initFragment() {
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
    private final void initLastData(com.tpln.tpetplistening.view.SentenceModelView.SentenceModelState r11) {
        /*
        r10 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.tpetplistening.activity.EtpListenMacroListeningActivity.initLastData(com.tpln.tpetplistening.view.SentenceModelView$SentenceModelState):void");
    }

    private final void initPageData() {
    }

    private final void lastArticle() {
    }

    private final void nextArticle(boolean z) {
    }

    static /* synthetic */ void nextArticle$default(EtpListenMacroListeningActivity etpListenMacroListeningActivity, boolean z, int i, Object obj) {
    }

    private final void noUpdataTime(boolean z, boolean z2) {
    }

    static /* synthetic */ void noUpdataTime$default(EtpListenMacroListeningActivity etpListenMacroListeningActivity, boolean z, boolean z2, int i, Object obj) {
    }

    private final void playClick() {
    }

    private final void playLongtimeClick() {
    }

    private final void preArticle(boolean z) {
    }

    static /* synthetic */ void preArticle$default(EtpListenMacroListeningActivity etpListenMacroListeningActivity, boolean z, int i, Object obj) {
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
    private final void setPlayStatus(int r4) {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.tpetplistening.activity.EtpListenMacroListeningActivity.setPlayStatus(int):void");
    }

    private final void showLoadDialog(String str) {
    }

    static /* synthetic */ void showLoadDialog$default(EtpListenMacroListeningActivity etpListenMacroListeningActivity, String str, int i, Object obj) {
    }

    private final void showLoopSetDialog(List<EtpListenMacroRepeatLoopItem> list) {
    }

    private final void showModelView() {
    }

    private final void showRightTopSetDialog() {
    }

    private final void showVocabularyMarkDialog(ExamLevels examLevels) {
    }

    private final void updataMacroTimeLiveData(SettlementModel settlementModel, boolean z, boolean z2, boolean z3) {
    }

    static /* synthetic */ void updataMacroTimeLiveData$default(EtpListenMacroListeningActivity etpListenMacroListeningActivity, SettlementModel settlementModel, boolean z, boolean z2, boolean z3, int i, Object obj) {
    }

    private final void updataTime(boolean z, boolean z2, boolean z3, Function0<Unit> function0) {
    }

    static /* synthetic */ void updataTime$default(EtpListenMacroListeningActivity etpListenMacroListeningActivity, boolean z, boolean z2, boolean z3, Function0 function0, int i, Object obj) {
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    public final int getCurrentSentenceIndex() {
        return 0;
    }

    @Nullable
    public final BroadcastReceiver getHomekeyBroadcastReceiver() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @Nullable
    public final SmartGoHomeService getMSmartGoHomeService() {
        return null;
    }

    @Nullable
    public final StatisticService getMStatisticService() {
        return null;
    }

    @Nullable
    public final ReadBookIntegratedFragment getReadBookFragment() {
        return null;
    }

    public final void getVocabularyData(boolean z, @NotNull Function1<? super List<String>, Unit> function1) {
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
    public void initArgus() {
        /*
        r5 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.tpetplistening.activity.EtpListenMacroListeningActivity.initArgus():void");
    }

    @RequiresApi(23)
    @SuppressLint({"SetTextI18n"})
    public void initData() {
    }

    public void initObserve() {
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
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    public void initView() {
        /*
        r22 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.tpetplistening.activity.EtpListenMacroListeningActivity.initView():void");
    }

    protected void onDestroy() {
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    protected void onPause() {
    }

    public final void resetPlayComplete() {
    }

    public void resumeRemoteData() {
    }

    public final void setHomekeyBroadcastReceiver(@Nullable BroadcastReceiver broadcastReceiver) {
    }

    public final void setReadBookFragment(@Nullable EtpListenMacroListeningFragment etpListenMacroListeningFragment) {
    }
}