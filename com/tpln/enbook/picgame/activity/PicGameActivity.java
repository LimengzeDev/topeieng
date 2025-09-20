package com.tpln.enbook.picgame.activity;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.collection.ArraySet;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.opensource.svgaplayer.SVGAParser;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.core.utils.timing.TimingObserver;
import com.tpln.enbook.databinding.EnbookActivityPicGameBinding;
import com.tpln.enbook.picgame.bean.InsertModel;
import com.tpln.enbook.picgame.bean.PicGameNew;
import com.tpln.enbook.picgame.fragment.PicGameFragment;
import com.tpln.enbook.picgame.fragment.PicGameOverFragment;
import com.tpln.enbook.readBook.EnBookViewModel;
import com.tpln.enbook.readBook.bean.PicGameModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "图片闯关", path = "/enbook/pic_game_aar")
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010T\u001a\u00020UH\u0002J\b\u0010V\u001a\u00020UH\u0002J\b\u0010W\u001a\u00020UH\u0002J\b\u0010X\u001a\u00020UH\u0003J\u0010\u0010Y\u001a\u00020U2\u0006\u0010Z\u001a\u00020\u0016H\u0003J\n\u0010[\u001a\u0004\u0018\u00010\\H\u0016J\u000e\u0010]\u001a\u00020\t2\u0006\u0010F\u001a\u00020\tJ\b\u0010^\u001a\u00020UH\u0002J\b\u0010_\u001a\u00020UH\u0002J\b\u0010`\u001a\u00020UH\u0003J\b\u0010a\u001a\u00020\tH\u0016J\u0006\u0010b\u001a\u00020UJ\b\u0010c\u001a\u00020UH\u0016J\b\u0010d\u001a\u00020UH\u0016J\b\u0010e\u001a\u00020UH\u0016J\u0010\u0010f\u001a\u00020U2\u0006\u0010g\u001a\u00020\u0005H\u0002J\u0016\u0010h\u001a\u00020U2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00160\fH\u0002J\b\u0010j\u001a\u00020UH\u0002J\u0012\u0010k\u001a\u00020U2\b\u0010l\u001a\u0004\u0018\u00010mH\u0014J\b\u0010n\u001a\u00020UH\u0014J\u0018\u0010o\u001a\u00020#2\u0006\u0010p\u001a\u00020\t2\u0006\u0010q\u001a\u00020rH\u0016J\b\u0010s\u001a\u00020UH\u0014J\b\u0010t\u001a\u00020UH\u0014J\b\u0010u\u001a\u00020UH\u0002J\b\u0010v\u001a\u00020UH\u0002J\b\u0010w\u001a\u00020UH\u0002J\b\u0010x\u001a\u00020UH\u0002J\b\u0010y\u001a\u00020UH\u0002J\u0010\u0010z\u001a\u00020U2\u0006\u0010{\u001a\u00020#H\u0002J\u0010\u0010|\u001a\u00020U2\u0006\u0010}\u001a\u00020#H\u0007J\u0010\u0010~\u001a\u00020U2\u0006\u0010\u001a\u00020\tH\u0002J?\u0010\u0001\u001a\u00020U2\u0006\u0010F\u001a\u00020\t2\u0007\u0010\u0001\u001a\u00020\t2\u0007\u0010\u0001\u001a\u00020\t2\t\u0010\u0001\u001a\u0004\u0018\u00010#2\t\u0010\u0001\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0003\u0010\u0001J\u0019\u0010\u0001\u001a\u00020U2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001bH\u0002J\t\u0010\u0001\u001a\u00020UH\u0002J\u0014\u0010\u0001\u001a\u00020U2\t\u0010\u0001\u001a\u0004\u0018\u00010\u0005H\u0002J\t\u0010\u0001\u001a\u00020UH\u0002J\t\u0010\u0001\u001a\u00020UH\u0002J\u0012\u0010\u0001\u001a\u00020U2\u0007\u0010\u0001\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u000e\u0010\u0014\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0019X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0019X\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0004¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000104X\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000107X\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010;X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0019X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010?\u001a\u0004\u0018\u00010@X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020GX\u000e¢\u0006\u0002\n\u0000R\u0018\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010IX\u000e¢\u0006\u0004\n\u0002\u0010JR\u000e\u0010K\u001a\u00020\u0019X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010L\u001a\u00020M8BX\u0002¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bN\u0010OR\u000e\u0010R\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010S\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0001"}, d2 = {"Lcom/tpln/enbook/picgame/activity/PicGameActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/enbook/databinding/EnbookActivityPicGameBinding;", "()V", "KEY_TIME_COUNT_DOWN", "", "SYN_ACTION_GAME_RETRY", "SYN_ACTION_MP3_PLAY_END", "aFailSize", "", "aRightSize", "answerCurreentRound", "", "getAnswerCurreentRound", "()Ljava/util/List;", "setAnswerCurreentRound", "(Ljava/util/List;)V", "answerRemind", "getAnswerRemind", "setAnswerRemind", "bookId", "bookJsonList", "Lcom/tpln/enbook/readBook/bean/PicGameModel;", "bookLevel", "countDownTime", "", "currentList", "Landroidx/collection/ArraySet;", "currentPosition", "currentPositionNum", "currentSize", "finishDialog", "Landroid/app/Dialog;", "firstToThreeDialog", "firstTreasureAnswerHow", "", "firstTreasureAnswerRight", "firstTreasureAnswerRule", "firstTreasureAnswerWrong", "firstTreasureSuccess", "firstTreasureTimes", "gameFragment", "Lcom/tpln/enbook/picgame/fragment/PicGameFragment;", "gameOverFragment", "Lcom/tpln/enbook/picgame/fragment/PicGameOverFragment;", "initTime", "isThroughReward", "json", "mCountDownTime", "mOnClickListener", "Landroid/view/View$OnClickListener;", "mViewModel", "Lcom/tpln/enbook/readBook/EnBookViewModel;", "mediaPlayerType", "mediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "mp3Position", "netType", "parser", "Lcom/opensource/svgaplayer/SVGAParser;", "passValue", "perviewTime", "picGameModel", "picGameNew", "Lcom/tpln/enbook/picgame/bean/PicGameNew;", "qSize", "readSecond", "receiver", "Landroid/content/BroadcastReceiver;", "rightDialog", "score", "", "splitTv", "", "[Ljava/lang/String;", "startTime", "timingObserver", "Lcom/tpln/core/utils/timing/TimingObserver;", "getTimingObserver", "()Lcom/tpln/core/utils/timing/TimingObserver;", "timingObserver$delegate", "Lkotlin/Lazy;", "treasureTimes", "wrongDialog", "actionGameRetry", "", "actionMp3PlayEnd", "answerListener", "answerRight", "answerWrong", "picModel", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "covertShowType", "createCountDownTime", "executePicGame", "firstToThreeOrFour", "getLayoutId", "init", "initData", "initObserve", "initView", "loadSvga", "resource", "mergeSamePicPath", "list", "obtainAchievement", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onPause", "onResume", "playEndFirstAnswerHow", "playEndFirstAnswerRight", "playEndFirstAnswerRule", "playEndFirstAnswerWrong", "playEndFirstToFour", "setIsClick", "click", "showFinishDialog", "isPause", "showGameEnd", "isPass", "showGameOver", "showType", "nextOperation", "changeModuleType", "nextModuleName", "(IIILjava/lang/Boolean;Ljava/lang/String;)V", "showPicGame", "splitMp3", "startMediaPlayer", "url", "startTiming", "stopTiming", "toCloseDialog", "step", "Companion", "enbook_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: PicGameActivity.kt */
public final class PicGameActivity extends UiStateActivity<EnbookActivityPicGameBinding> {
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    private static final String TAG = PicGameActivity.class.getSimpleName();
    public static final int TYPE_NET_ERROR_NORMAL = 1000;
    public static final int TYPE_NET_ERROR_RESULT = 2000;
    @NotNull
    private final String KEY_TIME_COUNT_DOWN;
    @NotNull
    private final String SYN_ACTION_GAME_RETRY;
    @NotNull
    private final String SYN_ACTION_MP3_PLAY_END;
    private int aFailSize;
    private int aRightSize;
    @NotNull
    private List<Integer> answerCurreentRound;
    @Nullable
    private List<Integer> answerRemind;
    @NotNull
    private String bookId;
    @NotNull
    private List<PicGameModel> bookJsonList;
    private int bookLevel;
    private long countDownTime;
    @Nullable
    private ArraySet<PicGameModel> currentList;
    private int currentPosition;
    private int currentPositionNum;
    private int currentSize;
    @Nullable
    private Dialog finishDialog;
    @Nullable
    private Dialog firstToThreeDialog;
    private boolean firstTreasureAnswerHow;
    private boolean firstTreasureAnswerRight;
    private boolean firstTreasureAnswerRule;
    private boolean firstTreasureAnswerWrong;
    private boolean firstTreasureSuccess;
    private boolean firstTreasureTimes;
    @Nullable
    private PicGameFragment gameFragment;
    @Nullable
    private PicGameOverFragment gameOverFragment;
    private long initTime;
    @NotNull
    private String isThroughReward;
    @Nullable
    private String json;
    private long mCountDownTime;
    @NotNull
    private final OnClickListener mOnClickListener;
    @Nullable
    private EnBookViewModel mViewModel;
    private int mediaPlayerType;
    @Nullable
    private MediaPlayerUtil mediaPlayerUtil;
    private int mp3Position;
    private int netType;
    @Nullable
    private SVGAParser parser;
    private int passValue;
    private long perviewTime;
    @Nullable
    private PicGameModel picGameModel;
    @Nullable
    private PicGameNew picGameNew;
    private int qSize;
    private int readSecond;
    @NotNull
    private final BroadcastReceiver receiver;
    @Nullable
    private Dialog rightDialog;
    private float score;
    @Nullable
    private String[] splitTv;
    private long startTime;
    @NotNull
    private final Lazy timingObserver$delegate;
    private int treasureTimes;
    @Nullable
    private Dialog wrongDialog;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tXT¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/tpln/enbook/picgame/activity/PicGameActivity$Companion;", "", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "TYPE_NET_ERROR_NORMAL", "", "TYPE_NET_ERROR_RESULT", "enbook_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: PicGameActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final String getTAG() {
            return null;
        }
    }

    public static /* synthetic */ void a(PicGameActivity picGameActivity, View view) {
    }

    public static final /* synthetic */ void access$actionGameRetry(PicGameActivity picGameActivity) {
    }

    public static final /* synthetic */ void access$actionMp3PlayEnd(PicGameActivity picGameActivity) {
    }

    public static final /* synthetic */ void access$answerRight(PicGameActivity picGameActivity) {
    }

    public static final /* synthetic */ void access$answerWrong(PicGameActivity picGameActivity, PicGameModel picGameModel) {
    }

    public static final /* synthetic */ void access$obtainAchievement(PicGameActivity picGameActivity) {
    }

    public static final /* synthetic */ void access$playEndFirstAnswerHow(PicGameActivity picGameActivity) {
    }

    public static final /* synthetic */ void access$playEndFirstAnswerRight(PicGameActivity picGameActivity) {
    }

    public static final /* synthetic */ void access$playEndFirstAnswerRule(PicGameActivity picGameActivity) {
    }

    public static final /* synthetic */ void access$playEndFirstAnswerWrong(PicGameActivity picGameActivity) {
    }

    public static final /* synthetic */ void access$playEndFirstToFour(PicGameActivity picGameActivity) {
    }

    public static final /* synthetic */ void access$setAFailSize$p(PicGameActivity picGameActivity, int i) {
    }

    public static final /* synthetic */ void access$setARightSize$p(PicGameActivity picGameActivity, int i) {
    }

    public static final /* synthetic */ void access$setCurrentList$p(PicGameActivity picGameActivity, ArraySet arraySet) {
    }

    public static final /* synthetic */ void access$setCurrentPosition$p(PicGameActivity picGameActivity, int i) {
    }

    public static final /* synthetic */ void access$setCurrentPositionNum$p(PicGameActivity picGameActivity, int i) {
    }

    public static final /* synthetic */ void access$setCurrentSize$p(PicGameActivity picGameActivity, int i) {
    }

    public static final /* synthetic */ void access$setMCountDownTime$p(PicGameActivity picGameActivity, long j) {
    }

    public static final /* synthetic */ void access$setMediaPlayerType$p(PicGameActivity picGameActivity, int i) {
    }

    public static final /* synthetic */ void access$setMp3Position$p(PicGameActivity picGameActivity, int i) {
    }

    public static final /* synthetic */ void access$startTiming(PicGameActivity picGameActivity) {
    }

    public static final /* synthetic */ void access$stopTiming(PicGameActivity picGameActivity) {
    }

    private final void actionGameRetry() {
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
    private final void actionMp3PlayEnd() {
        /*
        r6 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.picgame.activity.PicGameActivity.actionMp3PlayEnd():void");
    }

    private final void answerListener() {
    }

    @SuppressLint({"InflateParams"})
    private final void answerRight() {
    }

    @SuppressLint({"InflateParams"})
    private final void answerWrong(PicGameModel picGameModel) {
    }

    public static /* synthetic */ void b(PicGameActivity picGameActivity, View view) {
    }

    public static /* synthetic */ void c(PicGameActivity picGameActivity, InsertModel insertModel) {
    }

    private final void createCountDownTime() {
    }

    public static /* synthetic */ void d(PicGameActivity picGameActivity, InsertModel insertModel) {
    }

    public static /* synthetic */ void e(PicGameActivity picGameActivity, View view) {
    }

    private final void executePicGame() {
    }

    @SuppressLint({"InflateParams"})
    private final void firstToThreeOrFour() {
    }

    private final TimingObserver getTimingObserver() {
        return null;
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m236initObserve$lambda-2(PicGameActivity picGameActivity, InsertModel insertModel) {
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m237initObserve$lambda-3(PicGameActivity picGameActivity, InsertModel insertModel) {
    }

    private final void loadSvga(String str) {
    }

    @SensorsDataInstrumented
    /* renamed from: mOnClickListener$lambda-17 */
    private static final void m238mOnClickListener$lambda-17(PicGameActivity picGameActivity, View view) {
    }

    private final void mergeSamePicPath(List<PicGameModel> list) {
    }

    private final void obtainAchievement() {
    }

    private final void playEndFirstAnswerHow() {
    }

    private final void playEndFirstAnswerRight() {
    }

    private final void playEndFirstAnswerRule() {
    }

    private final void playEndFirstAnswerWrong() {
    }

    private final void playEndFirstToFour() {
    }

    private final void setIsClick(boolean z) {
    }

    @SensorsDataInstrumented
    /* renamed from: showFinishDialog$lambda-26 */
    private static final void m239showFinishDialog$lambda-26(PicGameActivity picGameActivity, View view) {
    }

    @SensorsDataInstrumented
    /* renamed from: showFinishDialog$lambda-27 */
    private static final void m240showFinishDialog$lambda-27(PicGameActivity picGameActivity, View view) {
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
    private final void showGameEnd(int r22) {
        /*
        r21 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.picgame.activity.PicGameActivity.showGameEnd(int):void");
    }

    private final void showGameOver(int i, int i2, int i3, Boolean bool, String str) {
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
    private final void showPicGame(androidx.collection.ArraySet<com.tpln.enbook.readBook.bean.PicGameModel> r5) {
        /*
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.picgame.activity.PicGameActivity.showPicGame(androidx.collection.ArraySet):void");
    }

    private final void splitMp3() {
    }

    private final void startMediaPlayer(String str) {
    }

    private final void startTiming() {
    }

    private final void stopTiming() {
    }

    private final void toCloseDialog(String str) {
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    public final int covertShowType(int i) {
        return 0;
    }

    @NotNull
    public final List<Integer> getAnswerCurreentRound() {
        return null;
    }

    @Nullable
    public final List<Integer> getAnswerRemind() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public final void init() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    protected void onCreate(@Nullable Bundle bundle) {
    }

    protected void onDestroy() {
    }

    public boolean onKeyDown(int i, @NotNull KeyEvent keyEvent) {
        return false;
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    public final void setAnswerCurreentRound(@NotNull List<Integer> list) {
    }

    public final void setAnswerRemind(@Nullable List<Integer> list) {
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
    @android.annotation.SuppressLint({"InflateParams"})
    public final void showFinishDialog(boolean r5) {
        /*
        r4 = this;
        return;	 Catch:{ Exception -> 0x00ad }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.picgame.activity.PicGameActivity.showFinishDialog(boolean):void");
    }
}