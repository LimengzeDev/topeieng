package com.tpln.dub.video.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.utils.net.NetChangeListener;
import com.tpln.core.utils.net.NetChangeWatcher;
import com.tpln.dub.BaseDubPubActivity;
import com.tpln.dub.databinding.DubActivityVideoVideoListBinding;
import com.tpln.dub.seg.mode.FReadParams;
import com.tpln.dub.studycircle.model.SpokenIpeiyinRankModel;
import com.tpln.dub.video.adapter.SpokenAttentionListAdapter;
import com.tpln.dub.video.adapter.SpokenIpeiyinRankAdapter;
import com.tpln.dub.video.model.SpokenIpeiyinRankData;
import com.tpln.dub.video.model.SpokenReadStatusModel;
import com.tpln.dub.video.view.ReportIpeiyinDialog;
import com.tpln.dub.video.viewmode.VideoViewMode;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.view.dialog.EnCommonTipsDialog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010l\u001a\u00020+H\u0002J$\u0010m\u001a\u00020+2\u001a\u0010n\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u0010H\u0002J$\u0010o\u001a\u00020+2\u001a\u0010n\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u0010H\u0002J\b\u0010p\u001a\u00020qH\u0016J\b\u0010r\u001a\u00020+H\u0002J \u0010s\u001a\u00020+2\u0006\u0010t\u001a\u00020u2\u0006\u0010v\u001a\u00020\u00122\u0006\u0010w\u001a\u00020\u0012H\u0002J\b\u0010x\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020+H\u0002J\u0006\u0010y\u001a\u00020zJ\b\u0010{\u001a\u00020\u0006H\u0016J\b\u0010|\u001a\u00020\fH\u0002J\b\u0010}\u001a\u00020+H\u0016J\b\u0010~\u001a\u00020+H\u0016J\b\u0010\u001a\u00020+H\u0002J\t\u0010\u0001\u001a\u00020+H\u0002J\t\u0010\u0001\u001a\u00020+H\u0016J\t\u0010\u0001\u001a\u00020+H\u0002J\t\u0010\u0001\u001a\u00020+H\u0002J\t\u0010\u0001\u001a\u00020+H\u0016J\t\u0010\u0001\u001a\u00020\fH\u0016J\u0013\u0010\u0001\u001a\u00020\f2\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001J\t\u0010\u0001\u001a\u00020+H\u0002J\n\u0010\u0001\u001a\u00030\u0001H\u0016J\u0010\u0010\u0001\u001a\u00020+2\u0007\u0010\u0001\u001a\u00020\u0012J&\u0010\u0001\u001a\u00020+2\u0007\u0010\u0001\u001a\u00020\u00062\u0007\u0010\u0001\u001a\u00020\u00062\t\u0010n\u001a\u0005\u0018\u00010\u0001H\u0014J\t\u0010\u0001\u001a\u00020+H\u0016J\u0013\u0010\u0001\u001a\u00020+2\b\u0010\u0001\u001a\u00030\u0001H\u0016J\t\u0010\u0001\u001a\u00020+H\u0014J\t\u0010\u0001\u001a\u00020+H\u0014J\t\u0010\u0001\u001a\u00020+H\u0014J\t\u0010\u0001\u001a\u00020+H\u0002J\t\u0010\u0001\u001a\u00020+H\u0002J\u0019\u0010\u0001\u001a\u00020+2\u0006\u0010v\u001a\u00020\u00122\u0006\u0010w\u001a\u00020\u0012H\u0002J\t\u0010\u0001\u001a\u00020\u0012H\u0016J\u0012\u0010\u0001\u001a\u00020+2\u0007\u0010\u0001\u001a\u00020\fH\u0002J\u0007\u0010\u0001\u001a\u00020+J\t\u0010\u0001\u001a\u00020+H\u0002J\u0007\u0010 \u0001\u001a\u00020+J\u001b\u0010¡\u0001\u001a\u00020+2\u0007\u0010\u0001\u001a\u00020\f2\u0007\u0010¢\u0001\u001a\u00020\fH\u0002J\t\u0010£\u0001\u001a\u00020+H\u0002J\t\u0010¤\u0001\u001a\u00020+H\u0002J\t\u0010¥\u0001\u001a\u00020+H\u0002J\u0011\u0010¦\u0001\u001a\u00020+2\u0006\u0010t\u001a\u00020uH\u0002J\t\u0010§\u0001\u001a\u00020+H\u0002J\u0014\u0010¨\u0001\u001a\u00020+2\t\u0010©\u0001\u001a\u0004\u0018\u00010\u0012H\u0002J(\u0010ª\u0001\u001a\u00020+2\u0006\u0010_\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u00122\u0006\u0010`\u001a\u00020\u00122\u0007\u0010«\u0001\u001a\u00020\u0006R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\"\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u0010X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u000e\u0010\u001d\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u0016R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R\u001c\u0010%\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0014\"\u0004\b'\u0010\u0016R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\u00020+8BX\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u000e\u0010.\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u001c\u00100\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0014\"\u0004\b1\u0010\u0016R\u000e\u00102\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u0012\u00107\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0004\n\u0002\u00108R\u0010\u00109\u001a\u0004\u0018\u00010:X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020>X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010?\u001a\u00020@8BX\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bA\u0010BR\u000e\u0010E\u001a\u00020FX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010G\u001a\u0004\u0018\u00010HX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010JX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010M\u001a\u00020+8BX\u0004¢\u0006\u0006\u001a\u0004\bN\u0010-R\u000e\u0010O\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010P\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u0014\"\u0004\bR\u0010\u0016R\u0010\u0010S\u001a\u0004\u0018\u00010TX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010V\u001a\u0004\u0018\u00010WX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010X\u001a\n\u0012\u0004\u0012\u00020Z\u0018\u00010YX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010[\u001a\u0004\u0018\u00010\\X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010]\u001a\u0004\u0018\u00010^X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010_\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010`\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010a\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0014\"\u0004\bc\u0010\u0016R\u0014\u0010d\u001a\u00020\u0006XD¢\u0006\b\n\u0000\u001a\u0004\be\u0010\bR\u001a\u0010f\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010\b\"\u0004\bh\u0010\nR\u001c\u0010i\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010\u0014\"\u0004\bk\u0010\u0016¨\u0006¬\u0001"}, d2 = {"Lcom/tpln/dub/video/activity/VideoListActivity;", "Lcom/tpln/dub/BaseDubPubActivity;", "Lcom/tpln/dub/databinding/DubActivityVideoVideoListBinding;", "Landroid/view/View$OnClickListener;", "()V", "attentionCurrentPage", "", "getAttentionCurrentPage", "()I", "setAttentionCurrentPage", "(I)V", "attentionHaveData", "", "attentionListData", "Ljava/util/ArrayList;", "Lcom/tpln/dub/studycircle/model/SpokenIpeiyinRankModel;", "Lkotlin/collections/ArrayList;", "audioHour", "", "getAudioHour", "()Ljava/lang/String;", "setAudioHour", "(Ljava/lang/String;)V", "audioMinute", "getAudioMinute", "setAudioMinute", "audioSecond", "getAudioSecond", "setAudioSecond", "bookKind", "bookPath", "coverUrl", "getCoverUrl", "setCoverUrl", "ebookKind", "getEbookKind", "setEbookKind", "ebookName", "getEbookName", "setEbookName", "fReadParams", "Lcom/tpln/dub/seg/mode/FReadParams;", "guanzhu", "", "getGuanzhu", "()Lkotlin/Unit;", "isActivityFront", "isAttention", "isFavorite", "setFavorite", "isSlidingToLeft", "isThumbUp", "itemAttention", "itemCanClick", "itemRank", "jumpFromStudyCicle", "Ljava/lang/Boolean;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "listZanIndex", "listZanStudentId", "mOnScrollListener", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "mViewModel", "Lcom/tpln/dub/video/viewmode/VideoViewMode;", "getMViewModel", "()Lcom/tpln/dub/video/viewmode/VideoViewMode;", "mViewModel$delegate", "Lkotlin/Lazy;", "netChangeListener", "Lcom/tpln/core/utils/net/NetChangeListener;", "netTypeChangeDialog", "Lcom/tpln/view/dialog/EnCommonTipsDialog;", "netWatchdog", "Lcom/tpln/core/utils/net/NetChangeWatcher;", "oralID", "playUrl", "rank", "getRank", "rankTotalNum", "readNum", "getReadNum", "setReadNum", "reportIpeiyinDialog", "Lcom/tpln/dub/video/view/ReportIpeiyinDialog;", "requestType", "spokenAttentionListAdapter", "Lcom/tpln/dub/video/adapter/SpokenAttentionListAdapter;", "spokenIpeiyinActivity", "Ljava/lang/ref/WeakReference;", "Landroidx/fragment/app/FragmentActivity;", "spokenIpeiyinRankAdapter", "Lcom/tpln/dub/video/adapter/SpokenIpeiyinRankAdapter;", "spokenIpeiyinRankResponseData", "Lcom/tpln/dub/video/model/SpokenIpeiyinRankData;", "studentEbookID", "studentID", "thumbUpNum", "getThumbUpNum", "setThumbUpNum", "tryMax", "getTryMax", "tryStartTime", "getTryStartTime", "setTryStartTime", "wordNum", "getWordNum", "setWordNum", "assignViews", "bindAttention", "data", "bindRankAdapter", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "deitailZan", "downloadBook", "readStatusModel", "Lcom/tpln/dub/video/model/SpokenReadStatusModel;", "bookId", "bookVersion", "favorite", "getJumpParams", "Landroid/os/Bundle;", "getLayoutId", "haveNoRoleSentence", "initArgus", "initData", "initInfo", "initListData", "initObserve", "initUserInfo", "initVideoView", "initView", "isKeepScreenOn", "isVisibleLocal", "target", "Landroid/view/View;", "jumpSettlementReading", "keepScreenOnSpaceTime", "", "loadSegRes", "segId", "onActivityResult", "requestCode", "resultCode", "Landroid/content/Intent;", "onBackPressed", "onClick", "v", "onDestroy", "onPause", "onResume", "pauseVideo", "playVideo", "removeHadReadBookZIP", "setTag", "showAttention", "isShow", "showError", "showNoRoleAlertDialog", "showNone", "showRank", "isSuccess", "showReportDialog", "startFollowRead", "startFollowReadForJump", "toMux", "toNetSpokenList", "toReport", "content", "zan", "itemIndex", "dub_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "配音组件视频i配音个人列表", path = "/dub/video/videolist")
/* compiled from: VideoListActivity.kt */
public final class VideoListActivity extends BaseDubPubActivity<DubActivityVideoVideoListBinding> implements OnClickListener {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private int attentionCurrentPage;
    private boolean attentionHaveData;
    @Nullable
    private ArrayList<SpokenIpeiyinRankModel> attentionListData;
    @Nullable
    private String audioHour;
    @Nullable
    private String audioMinute;
    @Nullable
    private String audioSecond;
    private int bookKind;
    @Nullable
    private String bookPath;
    @Nullable
    private String coverUrl;
    @Nullable
    private String ebookKind;
    @Nullable
    private String ebookName;
    @Nullable
    private FReadParams fReadParams;
    private boolean isActivityFront;
    @Nullable
    private String isAttention;
    @Nullable
    private String isFavorite;
    private boolean isSlidingToLeft;
    @Nullable
    private String isThumbUp;
    @Nullable
    private SpokenIpeiyinRankModel itemAttention;
    private boolean itemCanClick;
    @Nullable
    private SpokenIpeiyinRankModel itemRank;
    @Nullable
    private Boolean jumpFromStudyCicle;
    @Nullable
    private LinearLayoutManager layoutManager;
    private int listZanIndex;
    @NotNull
    private String listZanStudentId;
    @NotNull
    private final OnScrollListener mOnScrollListener;
    @NotNull
    private final Lazy mViewModel$delegate;
    @NotNull
    private final NetChangeListener netChangeListener;
    @Nullable
    private EnCommonTipsDialog netTypeChangeDialog;
    @Nullable
    private NetChangeWatcher netWatchdog;
    @Nullable
    private String oralID;
    @Nullable
    private String playUrl;
    private int rankTotalNum;
    @Nullable
    private String readNum;
    @Nullable
    private ReportIpeiyinDialog reportIpeiyinDialog;
    private int requestType;
    @Nullable
    private SpokenAttentionListAdapter spokenAttentionListAdapter;
    @Nullable
    private WeakReference<FragmentActivity> spokenIpeiyinActivity;
    @Nullable
    private SpokenIpeiyinRankAdapter spokenIpeiyinRankAdapter;
    @Nullable
    private SpokenIpeiyinRankData spokenIpeiyinRankResponseData;
    @Nullable
    private String studentEbookID;
    @Nullable
    private String studentID;
    @Nullable
    private String thumbUpNum;
    private final int tryMax;
    private int tryStartTime;
    @Nullable
    private String wordNum;

    public static /* synthetic */ void a(VideoListActivity videoListActivity, Result result) {
    }

    public static final /* synthetic */ void access$dismissPubLoading(VideoListActivity videoListActivity) {
    }

    public static final /* synthetic */ void access$getGuanzhu(VideoListActivity videoListActivity) {
    }

    public static final /* synthetic */ void access$pauseVideo(VideoListActivity videoListActivity) {
    }

    public static final /* synthetic */ void access$setBookPath$p(VideoListActivity videoListActivity, String str) {
    }

    public static final /* synthetic */ void access$setItemCanClick$p(VideoListActivity videoListActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setNetTypeChangeDialog$p(VideoListActivity videoListActivity, EnCommonTipsDialog enCommonTipsDialog) {
    }

    public static final /* synthetic */ void access$setSlidingToLeft$p(VideoListActivity videoListActivity, boolean z) {
    }

    public static final /* synthetic */ void access$showPubLoading(VideoListActivity videoListActivity, String str, boolean z) {
    }

    public static final /* synthetic */ void access$startFollowRead(VideoListActivity videoListActivity) {
    }

    public static final /* synthetic */ void access$startFollowReadForJump(VideoListActivity videoListActivity) {
    }

    public static final /* synthetic */ void access$toMux(VideoListActivity videoListActivity, SpokenReadStatusModel spokenReadStatusModel) {
    }

    public static final /* synthetic */ void access$toReport(VideoListActivity videoListActivity, String str) {
    }

    private final void assignViews() {
    }

    public static /* synthetic */ void b(VideoListActivity videoListActivity, Result result) {
    }

    private final void bindAttention(ArrayList<SpokenIpeiyinRankModel> arrayList) {
    }

    private final void bindRankAdapter(ArrayList<SpokenIpeiyinRankModel> arrayList) {
    }

    public static /* synthetic */ void c(VideoListActivity videoListActivity, Result result) {
    }

    public static /* synthetic */ void d(VideoListActivity videoListActivity, Result result) {
    }

    private final void deitailZan() {
    }

    private final void downloadBook(SpokenReadStatusModel spokenReadStatusModel, String str, String str2) {
    }

    public static /* synthetic */ void e(VideoListActivity videoListActivity, Result result) {
    }

    public static /* synthetic */ void f(VideoListActivity videoListActivity, Result result) {
    }

    private final void favorite() {
    }

    public static /* synthetic */ void g(VideoListActivity videoListActivity, Result result) {
    }

    private final Unit getGuanzhu() {
        return null;
    }

    private final Unit getGuanzhu() {
        return;
    }

    private final VideoViewMode getMViewModel() {
        return null;
    }

    private final Unit getRank() {
        return null;
    }

    public static /* synthetic */ void h(VideoListActivity videoListActivity, Result result) {
    }

    private final boolean haveNoRoleSentence() {
        return false;
    }

    public static /* synthetic */ void i(VideoListActivity videoListActivity, Result result) {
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
    private final void initInfo() {
        /*
        r7 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.video.activity.VideoListActivity.initInfo():void");
    }

    private final void initListData() {
    }

    /* renamed from: initObserve$lambda-14 */
    private static final void m180initObserve$lambda-14(VideoListActivity videoListActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-16 */
    private static final void m181initObserve$lambda-16(VideoListActivity videoListActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-17 */
    private static final void m182initObserve$lambda-17(VideoListActivity videoListActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-18 */
    private static final void m183initObserve$lambda-18(VideoListActivity videoListActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-20 */
    private static final void m184initObserve$lambda-20(VideoListActivity videoListActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-21 */
    private static final void m185initObserve$lambda-21(VideoListActivity videoListActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-24 */
    private static final void m186initObserve$lambda-24(VideoListActivity videoListActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-25 */
    private static final void m187initObserve$lambda-25(VideoListActivity videoListActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-26 */
    private static final void m188initObserve$lambda-26(VideoListActivity videoListActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-27 */
    private static final void m189initObserve$lambda-27(VideoListActivity videoListActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-28 */
    private static final void m190initObserve$lambda-28(VideoListActivity videoListActivity, Result result) {
    }

    private final void initUserInfo() {
    }

    private final void initVideoView() {
    }

    public static /* synthetic */ void j(VideoListActivity videoListActivity, Result result) {
    }

    private final void jumpSettlementReading() {
    }

    public static /* synthetic */ void k(VideoListActivity videoListActivity, Result result) {
    }

    private final void pauseVideo() {
    }

    private final void playVideo() {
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
    private final void removeHadReadBookZIP(java.lang.String r9, java.lang.String r10) {
        /*
        r8 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.video.activity.VideoListActivity.removeHadReadBookZIP(java.lang.String, java.lang.String):void");
    }

    private final void showAttention(boolean z) {
    }

    private final void showNoRoleAlertDialog() {
    }

    private final void showRank(boolean z, boolean z2) {
    }

    private final void showReportDialog() {
    }

    private final void startFollowRead() {
    }

    private final void startFollowReadForJump() {
    }

    private final void toMux(SpokenReadStatusModel spokenReadStatusModel) {
    }

    private final void toNetSpokenList() {
    }

    private final void toReport(String str) {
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

    public final int getAttentionCurrentPage() {
        return 0;
    }

    @Nullable
    public final String getAudioHour() {
        return null;
    }

    @Nullable
    public final String getAudioMinute() {
        return null;
    }

    @Nullable
    public final String getAudioSecond() {
        return null;
    }

    @Nullable
    public final String getCoverUrl() {
        return null;
    }

    @Nullable
    public final String getEbookKind() {
        return null;
    }

    @Nullable
    public final String getEbookName() {
        return null;
    }

    @NotNull
    public final Bundle getJumpParams() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @Nullable
    public final String getReadNum() {
        return null;
    }

    @Nullable
    public final String getThumbUpNum() {
        return null;
    }

    public final int getTryMax() {
        return 0;
    }

    public final int getTryStartTime() {
        return 0;
    }

    @Nullable
    public final String getWordNum() {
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

    @Nullable
    public final String isFavorite() {
        return null;
    }

    public boolean isKeepScreenOn() {
        return true;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0002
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
    public final boolean isVisibleLocal(@org.jetbrains.annotations.Nullable android.view.View r3) {
        /*
        r2 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.video.activity.VideoListActivity.isVisibleLocal(android.view.View):boolean");
    }

    public long keepScreenOnSpaceTime() {
        return 0;
    }

    public final void loadSegRes(@NotNull String str) {
    }

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
    }

    public void onBackPressed() {
    }

    @SensorsDataInstrumented
    public void onClick(@NotNull View view) {
    }

    protected void onDestroy() {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    public final void setAttentionCurrentPage(int i) {
    }

    public final void setAudioHour(@Nullable String str) {
    }

    public final void setAudioMinute(@Nullable String str) {
    }

    public final void setAudioSecond(@Nullable String str) {
    }

    public final void setCoverUrl(@Nullable String str) {
    }

    public final void setEbookKind(@Nullable String str) {
    }

    public final void setEbookName(@Nullable String str) {
    }

    public final void setFavorite(@Nullable String str) {
    }

    public final void setReadNum(@Nullable String str) {
    }

    @NotNull
    public String setTag() {
        return null;
    }

    public final void setThumbUpNum(@Nullable String str) {
    }

    public final void setTryStartTime(int i) {
    }

    public final void setWordNum(@Nullable String str) {
    }

    public final void showError() {
    }

    public final void showNone() {
    }

    public final void zan(@NotNull String str, @NotNull String str2, @NotNull String str3, int i) {
    }
}