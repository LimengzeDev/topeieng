package com.tpln.sprint.activity;

import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.LexiconProvider;
import com.tpln.core.utils.timing.TimingObserver;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.question.entity.ListenReadEntity;
import com.tpln.sprint.databinding.SprintItemReciteSentenceBinding;
import com.tpln.sprint.databinding.SprintReciteSentenceActivityLayoutBinding;
import com.tpln.sprint.viewmodel.SprintReciteTrainModel;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.xsengine.interfaces.TPXsEngineListener;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u00102\u001a\u000203H\u0002J\b\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u00020\u0005H\u0016J\b\u00107\u001a\u000203H\u0016J\b\u00108\u001a\u000203H\u0016J\b\u00109\u001a\u000203H\u0016J\b\u0010:\u001a\u000203H\u0016J\b\u0010;\u001a\u00020\tH\u0016J\b\u0010<\u001a\u00020\u001aH\u0016J\b\u0010=\u001a\u000203H\u0014J\u001a\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020\u00052\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J\b\u0010B\u001a\u000203H\u0014J\b\u0010C\u001a\u000203H\u0014JR\u0010D\u001a\u0002032\u0006\u0010E\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u00072\u0006\u0010G\u001a\u00020H2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010I\u001a\u00020\r2\u0006\u0010J\u001a\u00020\r2\b\u0010K\u001a\u0004\u0018\u00010\u00072\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010MH\u0002J\b\u0010N\u001a\u000203H\u0002J\b\u0010O\u001a\u000203H\u0016J\b\u0010P\u001a\u000203H\u0002J\b\u0010Q\u001a\u000203H\u0002J\b\u0010R\u001a\u000203H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R'\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d8BX\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u000e\u0010$\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010+\u001a\u00020,8BX\u0002¢\u0006\f\n\u0004\b/\u0010#\u001a\u0004\b-\u0010.R\u000e\u00100\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lcom/tpln/sprint/activity/SprintReciteSentenceActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/SprintReciteSentenceActivityLayoutBinding;", "()V", "clickPosition", "", "headingId", "", "isAllmood", "", "isEvaluation", "isSettlement", "ivEnd", "Landroid/widget/ImageView;", "ivPlay", "ivStart", "lexiconContent", "lexiconPosition", "lexiconProvider", "Lcom/tpln/core/router/provider/LexiconProvider;", "mIsRecord", "mTPXsEngineListener", "Lcom/tpln/xsengine/interfaces/TPXsEngineListener;", "mediaPlayer", "Landroid/media/MediaPlayer;", "sentenceNumber", "", "serverName", "sprintReciteSentenceAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/question/entity/ListenReadEntity;", "Lcom/tpln/sprint/databinding/SprintItemReciteSentenceBinding;", "getSprintReciteSentenceAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "sprintReciteSentenceAdapter$delegate", "Lkotlin/Lazy;", "startTime", "sumTime", "textContent", "timingObserver", "Lcom/tpln/core/utils/timing/TimingObserver;", "typeFace", "Landroid/graphics/Typeface;", "viewModel", "Lcom/tpln/sprint/viewmodel/SprintReciteTrainModel;", "getViewModel", "()Lcom/tpln/sprint/viewmodel/SprintReciteTrainModel;", "viewModel$delegate", "wordCount", "wordNumber", "backDialogShow", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initArgus", "initData", "initObserve", "initView", "isKeepScreenOn", "keepScreenOnSpaceTime", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onPause", "onStop", "playAudio", "position", "audioPath", "content", "Landroid/widget/TextView;", "ivPlayStart", "ivPlayEnd", "replaceMoodText", "moodWords", "", "playBeep", "resumeRemoteData", "sendTimeData", "startEvaluation", "stopXsEngineOutResult", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "i冲刺 复述段落", path = "/sprint/reciteSentence")
/* compiled from: SprintReciteSentenceActivity.kt */
public final class SprintReciteSentenceActivity extends UiStateActivity<SprintReciteSentenceActivityLayoutBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private int clickPosition;
    @NotNull
    private String headingId;
    private boolean isAllmood;
    private boolean isEvaluation;
    private int isSettlement;
    @Nullable
    private ImageView ivEnd;
    @Nullable
    private ImageView ivPlay;
    @Nullable
    private ImageView ivStart;
    @NotNull
    private String lexiconContent;
    private int lexiconPosition;
    @Nullable
    private LexiconProvider lexiconProvider;
    private boolean mIsRecord;
    @NotNull
    private final TPXsEngineListener mTPXsEngineListener;
    @Nullable
    private MediaPlayer mediaPlayer;
    private long sentenceNumber;
    @NotNull
    private String serverName;
    @NotNull
    private final Lazy sprintReciteSentenceAdapter$delegate;
    private long startTime;
    private long sumTime;
    @NotNull
    private String textContent;
    @Nullable
    private TimingObserver timingObserver;
    @Nullable
    private Typeface typeFace;
    @NotNull
    private final Lazy viewModel$delegate;
    private long wordCount;
    private long wordNumber;

    public static /* synthetic */ void a(ImageView imageView, TextView textView) {
    }

    public static final /* synthetic */ void access$backDialogShow(SprintReciteSentenceActivity sprintReciteSentenceActivity) {
    }

    public static final /* synthetic */ void access$playAudio(SprintReciteSentenceActivity sprintReciteSentenceActivity, int i, String str, TextView textView, ImageView imageView, ImageView imageView2, ImageView imageView3, String str2, List list) {
    }

    public static final /* synthetic */ void access$sendTimeData(SprintReciteSentenceActivity sprintReciteSentenceActivity) {
    }

    public static final /* synthetic */ void access$setAllmood$p(SprintReciteSentenceActivity sprintReciteSentenceActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setEvaluation$p(SprintReciteSentenceActivity sprintReciteSentenceActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setLexiconPosition$p(SprintReciteSentenceActivity sprintReciteSentenceActivity, int i) {
    }

    public static final /* synthetic */ void access$setMIsRecord$p(SprintReciteSentenceActivity sprintReciteSentenceActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setSentenceNumber$p(SprintReciteSentenceActivity sprintReciteSentenceActivity, long j) {
    }

    public static final /* synthetic */ void access$setSettlement$p(SprintReciteSentenceActivity sprintReciteSentenceActivity, int i) {
    }

    public static final /* synthetic */ void access$setStartTime$p(SprintReciteSentenceActivity sprintReciteSentenceActivity, long j) {
    }

    public static final /* synthetic */ void access$setSumTime$p(SprintReciteSentenceActivity sprintReciteSentenceActivity, long j) {
    }

    public static final /* synthetic */ void access$setWordCount$p(SprintReciteSentenceActivity sprintReciteSentenceActivity, long j) {
    }

    public static final /* synthetic */ void access$setWordNumber$p(SprintReciteSentenceActivity sprintReciteSentenceActivity, long j) {
    }

    public static final /* synthetic */ void access$stopXsEngineOutResult(SprintReciteSentenceActivity sprintReciteSentenceActivity) {
    }

    public static /* synthetic */ void b(SprintReciteSentenceActivity sprintReciteSentenceActivity, ImageView imageView, TextView textView, MediaPlayer mediaPlayer) {
    }

    private final void backDialogShow() {
    }

    public static /* synthetic */ void c(SprintReciteSentenceActivity sprintReciteSentenceActivity, MediaPlayer mediaPlayer) {
    }

    public static /* synthetic */ void e(SprintReciteSentenceActivity sprintReciteSentenceActivity, ImageView imageView, ImageView imageView2, ImageView imageView3, int i, String str, MediaPlayer mediaPlayer, MediaPlayer mediaPlayer2) {
    }

    public static /* synthetic */ void g(SprintReciteSentenceActivity sprintReciteSentenceActivity, MediaPlayer mediaPlayer) {
    }

    private final BaseRVSimpleAdapter<ListenReadEntity, SprintItemReciteSentenceBinding> getSprintReciteSentenceAdapter() {
        return null;
    }

    private final SprintReciteTrainModel getViewModel() {
        return null;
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
    private final void playAudio(int r15, java.lang.String r16, android.widget.TextView r17, android.widget.ImageView r18, android.widget.ImageView r19, android.widget.ImageView r20, java.lang.String r21, java.util.List<java.lang.String> r22) {
        /*
        r14 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.SprintReciteSentenceActivity.playAudio(int, java.lang.String, android.widget.TextView, android.widget.ImageView, android.widget.ImageView, android.widget.ImageView, java.lang.String, java.util.List):void");
    }

    /* renamed from: playAudio$lambda-8$lambda-4 */
    private static final void m576playAudio$lambda-8$lambda-4(SprintReciteSentenceActivity sprintReciteSentenceActivity, ImageView imageView, ImageView imageView2, ImageView imageView3, int i, String str, MediaPlayer mediaPlayer, MediaPlayer mediaPlayer2) {
    }

    /* renamed from: playAudio$lambda-8$lambda-6 */
    private static final void m577playAudio$lambda-8$lambda-6(SprintReciteSentenceActivity sprintReciteSentenceActivity, ImageView imageView, TextView textView, MediaPlayer mediaPlayer) {
    }

    /* renamed from: playAudio$lambda-8$lambda-6$lambda-5 */
    private static final void m578playAudio$lambda-8$lambda-6$lambda-5(ImageView imageView, TextView textView) {
    }

    /* renamed from: playAudio$lambda-8$lambda-7 */
    private static final boolean m579playAudio$lambda-8$lambda-7(SprintReciteSentenceActivity sprintReciteSentenceActivity, MediaPlayer mediaPlayer, int i, int i2) {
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
    private final void playBeep() {
        /*
        r8 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.SprintReciteSentenceActivity.playBeep():void");
    }

    /* renamed from: playBeep$lambda-10 */
    private static final void m580playBeep$lambda-10(SprintReciteSentenceActivity sprintReciteSentenceActivity, MediaPlayer mediaPlayer) {
    }

    /* renamed from: playBeep$lambda-11 */
    private static final void m581playBeep$lambda-11(SprintReciteSentenceActivity sprintReciteSentenceActivity, MediaPlayer mediaPlayer) {
    }

    /* renamed from: playBeep$lambda-12 */
    private static final boolean m582playBeep$lambda-12(SprintReciteSentenceActivity sprintReciteSentenceActivity, MediaPlayer mediaPlayer, int i, int i2) {
        return false;
    }

    private final void sendTimeData() {
    }

    private final void startEvaluation() {
    }

    private final void stopXsEngineOutResult() {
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

    public void initArgus() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public boolean isKeepScreenOn() {
        return true;
    }

    public long keepScreenOnSpaceTime() {
        return 0;
    }

    protected void onDestroy() {
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    protected void onPause() {
    }

    protected void onStop() {
    }

    public void resumeRemoteData() {
    }
}