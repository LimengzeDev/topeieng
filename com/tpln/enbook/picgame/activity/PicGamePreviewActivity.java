package com.tpln.enbook.picgame.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.enbook.databinding.EnbookActivityPicgamePreviewBinding;
import com.tpln.enbook.readBook.EnBookViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "图片闯关预览", path = "/enbook/pic_game_pre_aar")
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001uB\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010N\u001a\u00020O2\b\u0010P\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010Q\u001a\u00020OH\u0002J\n\u0010R\u001a\u0004\u0018\u00010SH\u0016J\u0010\u0010T\u001a\u00020O2\u0006\u0010U\u001a\u00020VH\u0002J8\u0010W\u001a\u00020O2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010X\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\b\u0010Y\u001a\u00020\u0011H\u0016J8\u0010Z\u001a\u00020\u00052\u0006\u0010X\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\b\u0010[\u001a\u00020-H\u0002J\b\u0010\\\u001a\u00020OH\u0016J\b\u0010]\u001a\u00020OH\u0016J\b\u0010^\u001a\u00020OH\u0016J\b\u0010_\u001a\u00020OH\u0002J\b\u0010`\u001a\u00020OH\u0003J\"\u0010a\u001a\u00020O2\u0006\u0010b\u001a\u00020\u00112\u0006\u0010c\u001a\u00020\u00112\b\u0010d\u001a\u0004\u0018\u00010eH\u0014J\b\u0010f\u001a\u00020OH\u0014J\b\u0010g\u001a\u00020OH\u0014J\b\u0010h\u001a\u00020OH\u0014J\b\u0010i\u001a\u00020OH\u0002J\b\u0010j\u001a\u00020OH\u0002J\b\u0010k\u001a\u00020OH\u0002J \u0010l\u001a\u00020O2\u0006\u0010m\u001a\u00020\u00052\u0006\u0010n\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u0010\u0010o\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u0010\u0010p\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u000e\u0010q\u001a\u00020O2\u0006\u0010r\u001a\u00020\bJ\u0010\u0010s\u001a\u00020O2\u0006\u0010t\u001a\u00020\u0005H\u0002R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000RJ\u0010\t\u001a>\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b\u0018\u00010\nj&\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000bj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\r\u0018\u0001`\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u000e\u0010\u001c\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R2\u0010\u001d\u001a&\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000bj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\r\u0018\u00010\u001eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u001eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020-X\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020-X\u000e¢\u0006\u0002\n\u0000R\u001e\u0010=\u001a\u0012\u0012\u0004\u0012\u00020\u00050\nj\b\u0012\u0004\u0012\u00020\u0005`\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010?\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000RB\u0010F\u001a*\u0012\u0010\u0012\u000e\u0012\u0002\b\u00030\nj\u0006\u0012\u0002\b\u0003`\f0\nj\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u00030\nj\u0006\u0012\u0002\b\u0003`\f`\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u000e\u0010K\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020-X\u000e¢\u0006\u0002\n\u0000¨\u0006v"}, d2 = {"Lcom/tpln/enbook/picgame/activity/PicGamePreviewActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/enbook/databinding/EnbookActivityPicgamePreviewBinding;", "()V", "TAG", "", "kotlin.jvm.PlatformType", "bIsReading", "", "bookContentList", "Ljava/util/ArrayList;", "Ljava/util/HashMap;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/HashMap;", "bookID", "bookJson", "bookKind", "", "getBookKind", "()I", "setBookKind", "(I)V", "bookName", "bookPwd", "bookVersion", "currentPage", "getCurrentPage", "setCurrentPage", "currentSentence", "displayContentList", "", "downPath", "firstTreasureAnswerHow", "firstTreasureAnswerRight", "firstTreasureAnswerRule", "firstTreasureAnswerWrong", "firstTreasurePreview", "firstTreasureSuccess", "firstTreasureTimes", "fragments", "Landroidx/fragment/app/Fragment;", "getCurrentBookId", "handler", "Lcom/tpln/enbook/picgame/activity/PicGamePreviewActivity$MyHandler;", "iStartTime", "", "imagePath", "imageType", "initTime", "isClickStartOrEnd", "isFirst", "isMiddleShow", "isNeedStop", "isThroughReward", "lastIndexInList", "level", "mViewModel", "Lcom/tpln/enbook/readBook/EnBookViewModel;", "mediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "mp3Duration", "mp3List", "passValue", "picGameJson", "readOver", "resolveCount", "sentence", "sentenceIndexList", "startDo", "studyProgress", "sumMp3List", "getSumMp3List", "()Ljava/util/ArrayList;", "setSumMp3List", "(Ljava/util/ArrayList;)V", "treasureTimes", "unBookPath", "validTime", "addMp3ListData", "", "sentencesIndex", "assignViews", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "btnShowOrHide", "view", "Landroid/widget/ImageView;", "downloadBook", "bookId", "getLayoutId", "getReadBookPath", "getUnixTime", "initData", "initObserve", "initView", "loadDataBook", "loadPageData", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onDestroy", "onPause", "onResume", "play", "playNextMp3", "procReadOver", "readUserAgreementFromAsset", "assetName", "bookPath", "removeReadedBook", "removeReadedBookZIP", "setStartReading", "bIsStart", "toCloseDialog", "step", "MyHandler", "enbook_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: PicGamePreviewActivity.kt */
public final class PicGamePreviewActivity extends UiStateActivity<EnbookActivityPicgamePreviewBinding> {
    private String TAG;
    private boolean bIsReading;
    @Nullable
    private ArrayList<HashMap<String, String>> bookContentList;
    @NotNull
    private String bookID;
    @Nullable
    private String bookJson;
    private int bookKind;
    @NotNull
    private String bookName;
    @NotNull
    private String bookPwd;
    @NotNull
    private String bookVersion;
    private int currentPage;
    private int currentSentence;
    @Nullable
    private List<HashMap<String, String>> displayContentList;
    @NotNull
    private String downPath;
    private boolean firstTreasureAnswerHow;
    private boolean firstTreasureAnswerRight;
    private boolean firstTreasureAnswerRule;
    private boolean firstTreasureAnswerWrong;
    private boolean firstTreasurePreview;
    private boolean firstTreasureSuccess;
    private boolean firstTreasureTimes;
    @NotNull
    private List<Fragment> fragments;
    @NotNull
    private String getCurrentBookId;
    @NotNull
    private MyHandler handler;
    private long iStartTime;
    @NotNull
    private String imagePath;
    @NotNull
    private String imageType;
    private long initTime;
    private boolean isClickStartOrEnd;
    private boolean isFirst;
    private boolean isMiddleShow;
    private boolean isNeedStop;
    @Nullable
    private String isThroughReward;
    private int lastIndexInList;
    private int level;
    @Nullable
    private EnBookViewModel mViewModel;
    @NotNull
    private final MediaPlayerUtil mediaPlayerUtil;
    private long mp3Duration;
    @NotNull
    private ArrayList<String> mp3List;
    private int passValue;
    @Nullable
    private String picGameJson;
    private boolean readOver;
    private int resolveCount;
    @NotNull
    private String sentence;
    @NotNull
    private String sentenceIndexList;
    private boolean startDo;
    private int studyProgress;
    @NotNull
    private ArrayList<ArrayList<?>> sumMp3List;
    private int treasureTimes;
    @Nullable
    private String unBookPath;
    private long validTime;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/tpln/enbook/picgame/activity/PicGamePreviewActivity$MyHandler;", "Landroid/os/Handler;", "activity", "Lcom/tpln/enbook/picgame/activity/PicGamePreviewActivity;", "(Lcom/tpln/enbook/picgame/activity/PicGamePreviewActivity;)V", "mActivity", "Ljava/lang/ref/WeakReference;", "getMActivity", "()Ljava/lang/ref/WeakReference;", "setMActivity", "(Ljava/lang/ref/WeakReference;)V", "handleMessage", "", "msg", "Landroid/os/Message;", "enbook_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: PicGamePreviewActivity.kt */
    public static final class MyHandler extends Handler {
        @Nullable
        private WeakReference<PicGamePreviewActivity> mActivity;

        public MyHandler(@NotNull PicGamePreviewActivity picGamePreviewActivity) {
        }

        @Nullable
        public final WeakReference<PicGamePreviewActivity> getMActivity() {
            return null;
        }

        public void handleMessage(@NotNull Message message) {
        }

        public final void setMActivity(@Nullable WeakReference<PicGamePreviewActivity> weakReference) {
        }
    }

    public static final /* synthetic */ void access$btnShowOrHide(PicGamePreviewActivity picGamePreviewActivity, ImageView imageView) {
    }

    public static final /* synthetic */ void access$play(PicGamePreviewActivity picGamePreviewActivity) {
    }

    public static final /* synthetic */ void access$playNextMp3(PicGamePreviewActivity picGamePreviewActivity) {
    }

    public static final /* synthetic */ void access$readUserAgreementFromAsset(PicGamePreviewActivity picGamePreviewActivity, String str, String str2, String str3) {
    }

    public static final /* synthetic */ void access$setClickStartOrEnd$p(PicGamePreviewActivity picGamePreviewActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setCurrentSentence$p(PicGamePreviewActivity picGamePreviewActivity, int i) {
    }

    public static final /* synthetic */ void access$setFirstTreasurePreview$p(PicGamePreviewActivity picGamePreviewActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setNeedStop$p(PicGamePreviewActivity picGamePreviewActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setUnBookPath$p(PicGamePreviewActivity picGamePreviewActivity, String str) {
    }

    public static final /* synthetic */ void access$setValidTime$p(PicGamePreviewActivity picGamePreviewActivity, long j) {
    }

    public static final /* synthetic */ void access$toCloseDialog(PicGamePreviewActivity picGamePreviewActivity, String str) {
    }

    private final void addMp3ListData(String str) {
    }

    private final void assignViews() {
    }

    public static /* synthetic */ void b(PicGamePreviewActivity picGamePreviewActivity) {
    }

    private final void btnShowOrHide(ImageView imageView) {
    }

    private final void downloadBook(String str, String str2, String str3, int i, String str4, String str5) {
    }

    private final String getReadBookPath(String str, String str2, String str3, String str4, int i, String str5) {
        return null;
    }

    private final long getUnixTime() {
        return 0;
    }

    private final void loadDataBook() {
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void loadPageData() {
    }

    /* renamed from: loadPageData$lambda-3$lambda-2 */
    private static final boolean m242loadPageData$lambda-3$lambda-2(PicGamePreviewActivity picGamePreviewActivity, View view, MotionEvent motionEvent) {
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
    private final void play() {
        /*
        r9 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.picgame.activity.PicGamePreviewActivity.play():void");
    }

    /* renamed from: play$lambda-10$lambda-7 */
    private static final void m243play$lambda-10$lambda-7(PicGamePreviewActivity picGamePreviewActivity) {
    }

    private final void playNextMp3() {
    }

    private final void procReadOver() {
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
    private final void readUserAgreementFromAsset(java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
        r8 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.picgame.activity.PicGamePreviewActivity.readUserAgreementFromAsset(java.lang.String, java.lang.String, java.lang.String):void");
    }

    private final int removeReadedBook(String str) {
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
    private final int removeReadedBookZIP(java.lang.String r10) {
        /*
        r9 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.picgame.activity.PicGamePreviewActivity.removeReadedBookZIP(java.lang.String):int");
    }

    private final void toCloseDialog(String str) {
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    public final int getBookKind() {
        return 0;
    }

    public final int getCurrentPage() {
        return 0;
    }

    public int getLayoutId() {
        return 0;
    }

    @NotNull
    public final ArrayList<ArrayList<?>> getSumMp3List() {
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

    protected void onPause() {
    }

    protected void onResume() {
    }

    public final void setBookKind(int i) {
    }

    public final void setCurrentPage(int i) {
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
    public final void setStartReading(boolean r4) {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.picgame.activity.PicGamePreviewActivity.setStartReading(boolean):void");
    }

    public final void setSumMp3List(@NotNull ArrayList<ArrayList<?>> arrayList) {
    }
}