package com.tpln.spoken.activity;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.utils.libffmpeg.ZipMode;
import com.tpln.core.utils.libffmpeg.ZipMode.DialogListBean;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.spoken.adapter.GetLongClickListener;
import com.tpln.spoken.adapter.ListenSpokenListViewAdapter;
import com.tpln.spoken.api.SpokenViewModel;
import com.tpln.spoken.databinding.ActivityOnlylistenSpokenBinding;
import com.tpln.spoken.listener.DialogInterface;
import com.tpln.view.dialog.BaseLoadingDialog;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0002\u0001B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010M\u001a\u00020NH\u0002J\u0012\u0010O\u001a\u00020N2\b\u0010P\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010Q\u001a\u00020NH\u0002J\b\u0010R\u001a\u00020SH\u0016J\b\u0010T\u001a\u00020NH\u0002J\b\u0010U\u001a\u00020NH\u0002J>\u0010V\u001a\u00020N2\b\u0010%\u001a\u0004\u0018\u00010\t2\b\u0010W\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u00102\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001d\u001a\u00020\tH\u0002J\b\u0010X\u001a\u00020\u0007H\u0016J>\u0010Y\u001a\u0004\u0018\u00010\t2\u0006\u0010W\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\t2\u0006\u00102\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\tH\u0002J \u0010Z\u001a\u00020\u00072\u0006\u0010[\u001a\u00020\t2\u0006\u0010\\\u001a\u00020\u00072\u0006\u0010]\u001a\u00020\tH\u0002J\u0012\u0010^\u001a\u0004\u0018\u00010\t2\u0006\u0010_\u001a\u00020\tH\u0002J\b\u0010`\u001a\u00020NH\u0016J\b\u0010a\u001a\u00020NH\u0016J\b\u0010b\u001a\u00020NH\u0016J\b\u0010c\u001a\u00020NH\u0002J\b\u0010d\u001a\u00020NH\u0002J\"\u0010e\u001a\u00020N2\u0006\u0010f\u001a\u00020\u00072\u0006\u0010g\u001a\u00020\u00072\b\u0010h\u001a\u0004\u0018\u00010iH\u0014J\b\u0010j\u001a\u00020NH\u0016J\u0010\u0010k\u001a\u00020N2\u0006\u0010l\u001a\u00020mH\u0016J\b\u0010n\u001a\u00020NH\u0014J\b\u0010o\u001a\u00020NH\u0014J\b\u0010p\u001a\u00020NH\u0014J\b\u0010q\u001a\u00020NH\u0002J\b\u0010r\u001a\u00020NH\u0002J\u0010\u0010s\u001a\u00020N2\u0006\u0010t\u001a\u00020\u0016H\u0002J\"\u0010u\u001a\u00020N2\b\u0010v\u001a\u0004\u0018\u00010\t2\u0006\u0010w\u001a\u00020\u00072\u0006\u0010x\u001a\u00020\u0007H\u0002J\u0010\u0010y\u001a\u00020N2\u0006\u0010z\u001a\u00020\tH\u0002J\b\u0010{\u001a\u00020NH\u0002J\u001a\u0010|\u001a\u00020\u00072\u0006\u0010}\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0002J\u001a\u0010~\u001a\u00020\u00072\u0006\u0010}\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\u001a\u00020NH\u0002J\u0010\u0010\u0001\u001a\u00020N2\u0007\u0010\u0001\u001a\u00020\u0016J\t\u0010\u0001\u001a\u00020\tH\u0016J\t\u0010\u0001\u001a\u00020NH\u0002J\t\u0010\u0001\u001a\u00020NH\u0002J\u0012\u0010\u0001\u001a\u00020N2\u0007\u0010\u0001\u001a\u00020\tH\u0002J\b\u0010\\\u001a\u00020NH\u0002J\u0007\u0010\u0001\u001a\u00020NJ\t\u0010\u0001\u001a\u00020NH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXD¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tXD¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007XD¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tXD¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tXD¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tXD¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tXD¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tXD¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tXD¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tXD¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tXD¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tXD¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R \u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001b0\u001aX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0#X\u000e¢\u0006\u0002\n\u0000R \u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001b0\u001aX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0016X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0016X\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0016X\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0016X\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000108X\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u000101X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010CX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010D\u001a\u00020E8BX\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bF\u0010GR\u000e\u0010J\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010LX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0001"}, d2 = {"Lcom/tpln/spoken/activity/ListenSpokenBookActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/spoken/databinding/ActivityOnlylistenSpokenBinding;", "Landroid/view/View$OnClickListener;", "Lcom/tpln/spoken/adapter/GetLongClickListener;", "()V", "HIDE_COLOR", "", "KAudioMp3", "", "KIndexInList", "KMesWhatZero", "KMp3", "KText", "KTimeBegin", "KTimeEnd", "KVideo", "KVideoJson", "KWav", "KZip", "KZipTemp", "bIsReading", "", "baseLoadingDialog", "Lcom/tpln/view/dialog/BaseLoadingDialog;", "bookContentList", "", "", "bookName", "bookPwd", "bookVersion", "dialogListBeen", "", "Lcom/tpln/core/utils/libffmpeg/ZipMode$DialogListBean;", "displayContent", "", "displayContentList", "downPath", "file", "Ljava/io/File;", "fis", "Ljava/io/FileInputStream;", "getCurrentBookId", "getIsFavorite", "handler", "Landroid/os/Handler;", "isLoop", "isRecordTime", "iv_back", "Landroid/widget/ImageView;", "level", "listenTime", "", "mIsFirstSpoken", "mIsShowText", "mLayoutTitleRight", "Landroid/widget/RelativeLayout;", "mPlayPosition", "mRunnable", "Ljava/lang/Runnable;", "mTitleRight", "mUnBookPath", "mediaPlayer", "Landroid/media/MediaPlayer;", "receiver", "Landroid/content/BroadcastReceiver;", "spokenVideo_adapter", "Lcom/tpln/spoken/adapter/ListenSpokenListViewAdapter;", "spokenViewModel", "Lcom/tpln/spoken/api/SpokenViewModel;", "getSpokenViewModel", "()Lcom/tpln/spoken/api/SpokenViewModel;", "spokenViewModel$delegate", "Lkotlin/Lazy;", "wordFrequency", "zipMode", "Lcom/tpln/core/utils/libffmpeg/ZipMode;", "acquireWakeLock", "", "allSentence", "allstr", "assignViews", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "changeListenMode", "disProcess", "downloadBook", "bookId", "getLayoutId", "getReadBookPath", "getSentenceNum", "strWord", "start", "text", "getVoicePath", "video", "initData", "initObserve", "initView", "loadDa", "loadDataBook", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "onClick", "v", "Landroid/view/View;", "onDestroy", "onPause", "onResume", "pause", "play", "playFavoriteAnim", "isFavorite", "positionHide", "readingText", "position", "color", "readUserAgreementFromAsset", "assetName", "releaseWakeLock", "removeReadiedBook", "bookDownLoadPath", "removeReadiedBookZIP", "setFavoriteStatus", "setStartReading", "bIsStart", "setTag", "showDetailDialog", "showExitDialog", "showProgressDialog", "s", "stop", "updateListenTime", "MyHandler", "spoken_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: ListenSpokenBookActivity.kt */
public final class ListenSpokenBookActivity extends UiStateActivity<ActivityOnlylistenSpokenBinding> implements OnClickListener, GetLongClickListener {
    private int HIDE_COLOR;
    @NotNull
    private final String KAudioMp3;
    @NotNull
    private final String KIndexInList;
    private final int KMesWhatZero;
    @NotNull
    private final String KMp3;
    @NotNull
    private final String KText;
    @NotNull
    private final String KTimeBegin;
    @NotNull
    private final String KTimeEnd;
    @NotNull
    private final String KVideo;
    @NotNull
    private final String KVideoJson;
    @NotNull
    private final String KWav;
    @NotNull
    private final String KZip;
    @NotNull
    private final String KZipTemp;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private boolean bIsReading;
    @Nullable
    private BaseLoadingDialog baseLoadingDialog;
    @NotNull
    private final List<Map<String, String>> bookContentList;
    @Nullable
    private String bookName;
    @NotNull
    private String bookPwd;
    @NotNull
    private String bookVersion;
    @Nullable
    private List<? extends DialogListBean> dialogListBeen;
    @NotNull
    private Map<String, String> displayContent;
    @NotNull
    private final List<Map<String, String>> displayContentList;
    @Nullable
    private String downPath;
    @Nullable
    private File file;
    @Nullable
    private FileInputStream fis;
    @NotNull
    private String getCurrentBookId;
    private int getIsFavorite;
    @NotNull
    private final Handler handler;
    private boolean isLoop;
    private boolean isRecordTime;
    @Nullable
    private ImageView iv_back;
    private int level;
    private long listenTime;
    private boolean mIsFirstSpoken;
    private boolean mIsShowText;
    @Nullable
    private RelativeLayout mLayoutTitleRight;
    private int mPlayPosition;
    @NotNull
    private Runnable mRunnable;
    @Nullable
    private ImageView mTitleRight;
    @NotNull
    private String mUnBookPath;
    @Nullable
    private MediaPlayer mediaPlayer;
    @NotNull
    private BroadcastReceiver receiver;
    @Nullable
    private ListenSpokenListViewAdapter spokenVideo_adapter;
    @NotNull
    private final Lazy spokenViewModel$delegate;
    private int wordFrequency;
    @Nullable
    private ZipMode zipMode;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/tpln/spoken/activity/ListenSpokenBookActivity$MyHandler;", "Landroid/os/Handler;", "activity", "Lcom/tpln/spoken/activity/ListenSpokenBookActivity;", "(Lcom/tpln/spoken/activity/ListenSpokenBookActivity;)V", "weakReference", "Ljava/lang/ref/WeakReference;", "handleMessage", "", "msg", "Landroid/os/Message;", "spoken_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: ListenSpokenBookActivity.kt */
    public static final class MyHandler extends Handler {
        @NotNull
        private final WeakReference<ListenSpokenBookActivity> weakReference;

        public MyHandler(@NotNull ListenSpokenBookActivity listenSpokenBookActivity) {
        }

        public void handleMessage(@NotNull Message message) {
        }
    }

    public static /* synthetic */ void a(ListenSpokenBookActivity listenSpokenBookActivity, Result result) {
    }

    public static final /* synthetic */ void access$disProcess(ListenSpokenBookActivity listenSpokenBookActivity) {
    }

    public static final /* synthetic */ void access$pause(ListenSpokenBookActivity listenSpokenBookActivity) {
    }

    public static final /* synthetic */ void access$positionHide(ListenSpokenBookActivity listenSpokenBookActivity, String str, int i, int i2) {
    }

    public static final /* synthetic */ void access$readUserAgreementFromAsset(ListenSpokenBookActivity listenSpokenBookActivity, String str) {
    }

    public static final /* synthetic */ void access$setListenTime$p(ListenSpokenBookActivity listenSpokenBookActivity, long j) {
    }

    public static final /* synthetic */ void access$setMPlayPosition$p(ListenSpokenBookActivity listenSpokenBookActivity, int i) {
    }

    public static final /* synthetic */ void access$setMUnBookPath$p(ListenSpokenBookActivity listenSpokenBookActivity, String str) {
    }

    private final void acquireWakeLock() {
    }

    private final void assignViews() {
    }

    public static /* synthetic */ void b(ListenSpokenBookActivity listenSpokenBookActivity, Result result) {
    }

    private final void changeListenMode() {
    }

    public static /* synthetic */ void d(ListenSpokenBookActivity listenSpokenBookActivity, MediaPlayer mediaPlayer) {
    }

    private final void disProcess() {
    }

    private final void downloadBook(String str, String str2, String str3, int i, String str4, String str5) {
    }

    public static /* synthetic */ void e(Object obj, DialogInterface dialogInterface) {
    }

    public static /* synthetic */ void f(ListenSpokenBookActivity listenSpokenBookActivity, Object obj, DialogInterface dialogInterface) {
    }

    public static /* synthetic */ void g(ListenSpokenBookActivity listenSpokenBookActivity, MediaPlayer mediaPlayer) {
    }

    private final String getReadBookPath(String str, String str2, String str3, String str4, int i, String str5) {
        return null;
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
    private final int getSentenceNum(java.lang.String r19, int r20, java.lang.String r21) {
        /*
        r18 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.spoken.activity.ListenSpokenBookActivity.getSentenceNum(java.lang.String, int, java.lang.String):int");
    }

    private final SpokenViewModel getSpokenViewModel() {
        return null;
    }

    private final String getVoicePath(String str) {
        return null;
    }

    public static /* synthetic */ void h(String str, ListenSpokenBookActivity listenSpokenBookActivity) {
    }

    public static /* synthetic */ void i(ListenSpokenBookActivity listenSpokenBookActivity, Object obj, DialogInterface dialogInterface) {
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m465initObserve$lambda-1(ListenSpokenBookActivity listenSpokenBookActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m466initObserve$lambda-2(ListenSpokenBookActivity listenSpokenBookActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m467initObserve$lambda-3(ListenSpokenBookActivity listenSpokenBookActivity, Result result) {
    }

    public static /* synthetic */ void j(ListenSpokenBookActivity listenSpokenBookActivity, Result result) {
    }

    private final void loadDa() {
    }

    private final void loadDataBook() {
    }

    private final void pause() {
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
    private final void play() {
        /*
        r7 = this;
        return;	 Catch:{ Exception -> 0x00c2 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.spoken.activity.ListenSpokenBookActivity.play():void");
    }

    /* renamed from: play$lambda-11 */
    private static final void m468play$lambda-11(ListenSpokenBookActivity listenSpokenBookActivity, MediaPlayer mediaPlayer) {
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
    /* renamed from: play$lambda-12 */
    private static final void m469play$lambda-12(com.tpln.spoken.activity.ListenSpokenBookActivity r3, android.media.MediaPlayer r4) {
        /*
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.spoken.activity.ListenSpokenBookActivity.play$lambda-12(com.tpln.spoken.activity.ListenSpokenBookActivity, android.media.MediaPlayer):void");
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
    /* renamed from: play$lambda-13 */
    private static final boolean m470play$lambda-13(com.tpln.spoken.activity.ListenSpokenBookActivity r0, android.media.MediaPlayer r1, int r2, int r3) {
        /*
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.spoken.activity.ListenSpokenBookActivity.play$lambda-13(com.tpln.spoken.activity.ListenSpokenBookActivity, android.media.MediaPlayer, int, int):boolean");
    }

    private final void playFavoriteAnim(boolean z) {
    }

    private final void positionHide(String str, int i, int i2) {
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
    private final void readUserAgreementFromAsset(java.lang.String r14) {
        /*
        r13 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.spoken.activity.ListenSpokenBookActivity.readUserAgreementFromAsset(java.lang.String):void");
    }

    /* renamed from: readUserAgreementFromAsset$lambda-8$lambda-7 */
    private static final void m471readUserAgreementFromAsset$lambda-8$lambda-7(String str, ListenSpokenBookActivity listenSpokenBookActivity) {
    }

    private final void releaseWakeLock() {
    }

    private final int removeReadiedBook(String str, String str2) {
        return 0;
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
    private final int removeReadiedBookZIP(java.lang.String r10, java.lang.String r11) {
        /*
        r9 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.spoken.activity.ListenSpokenBookActivity.removeReadiedBookZIP(java.lang.String, java.lang.String):int");
    }

    private final void setFavoriteStatus() {
    }

    private final void showDetailDialog() {
    }

    /* renamed from: showDetailDialog$lambda-4 */
    private static final void m472showDetailDialog$lambda-4(ListenSpokenBookActivity listenSpokenBookActivity, Object obj, DialogInterface dialogInterface) {
    }

    private final void showExitDialog() {
    }

    /* renamed from: showExitDialog$lambda-17 */
    private static final void m473showExitDialog$lambda-17(ListenSpokenBookActivity listenSpokenBookActivity, Object obj, DialogInterface dialogInterface) {
    }

    /* renamed from: showExitDialog$lambda-18 */
    private static final void m474showExitDialog$lambda-18(Object obj, DialogInterface dialogInterface) {
    }

    private final void showProgressDialog(String str) {
    }

    private final void start() {
    }

    private final void updateListenTime() {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    public void allSentence(@Nullable String str) {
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

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
    }

    public void onBackPressed() {
    }

    @SensorsDataInstrumented
    public void onClick(@NotNull View view) {
    }

    protected void onDestroy() {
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
    protected void onPause() {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.spoken.activity.ListenSpokenBookActivity.onPause():void");
    }

    protected void onResume() {
    }

    public final void setStartReading(boolean z) {
    }

    @NotNull
    public String setTag() {
        return null;
    }

    public final void stop() {
    }
}