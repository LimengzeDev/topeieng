package com.tpln.deepread.activity;

import android.content.res.Resources;
import android.text.SpannableString;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.deepread.bean.ChoiceItem;
import com.tpln.deepread.bean.cache.DrQuizData;
import com.tpln.deepread.databinding.DrActivityQuizDetailBinding;
import com.tpln.deepread.fragment.DrQuizResultFragment;
import com.tpln.mvvm.activity.StateLessActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "精读quiz详情界面", path = "/deepread/quiz_detail")
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002 !B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0016\u001a\u00020\u000eH\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001c\u001a\u00020\u001aH\u0016J\b\u0010\u001d\u001a\u00020\u001aH\u0016J\b\u0010\u001e\u001a\u00020\u001aH\u0016J\b\u0010\u001f\u001a\u00020\u001aH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/tpln/deepread/activity/DrQuizDetailActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/deepread/databinding/DrActivityQuizDetailBinding;", "()V", "bookID", "", "bookName", "keyMemory", "mEntrance", "", "mOnItemChangeListener", "Lcom/tpln/deepread/activity/DrQuizDetailActivity$OnItemChangeListener;", "mPassGuide", "mRightRate", "", "mVideoDuration", "quizQuestions", "", "Lcom/tpln/deepread/bean/ChoiceItem;", "resultFragment", "Lcom/tpln/deepread/fragment/DrQuizResultFragment;", "studentID", "getLayoutId", "getResources", "Landroid/content/res/Resources;", "init", "", "initData", "initObserve", "initView", "onBackPressed", "onDestroy", "Companion", "OnItemChangeListener", "deepread_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: DrQuizDetailActivity.kt */
public final class DrQuizDetailActivity extends StateLessActivity<DrActivityQuizDetailBinding> {
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    @NotNull
    private static final String TAG;
    @Nullable
    private String bookID;
    @Nullable
    private String bookName;
    @Nullable
    private String keyMemory;
    private boolean mEntrance;
    @NotNull
    private final OnItemChangeListener mOnItemChangeListener;
    private boolean mPassGuide;
    private int mRightRate;
    private int mVideoDuration;
    @Nullable
    private List<ChoiceItem> quizQuestions;
    @Nullable
    private DrQuizResultFragment resultFragment;
    @Nullable
    private String studentID;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/tpln/deepread/activity/DrQuizDetailActivity$Companion;", "", "()V", "TAG", "", "covertToSingLine", "Landroid/text/SpannableString;", "text", "selectCount", "", "getRealString", "count", "deepread_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: DrQuizDetailActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public final SpannableString covertToSingLine(@Nullable String str, int i) {
            return null;
        }

        @NotNull
        public final String getRealString(int i) {
            return null;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lcom/tpln/deepread/activity/DrQuizDetailActivity$OnItemChangeListener;", "", "onChange", "", "status", "", "selecCount", "", "onSubmit", "drQuizData", "Lcom/tpln/deepread/bean/cache/DrQuizData;", "deepread_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: DrQuizDetailActivity.kt */
    public interface OnItemChangeListener {
        void onChange(@Nullable String str, int i);

        void onSubmit(@NotNull DrQuizData drQuizData);
    }

    static {
        String simpleName = DrQuizDetailActivity.class.getSimpleName();
        Intrinsics.f(simpleName, "DrQuizDetailActivity::class.java.simpleName");
        TAG = simpleName;
    }

    public static final /* synthetic */ void access$setResultFragment$p(DrQuizDetailActivity drQuizDetailActivity, DrQuizResultFragment drQuizResultFragment) {
    }

    public int getLayoutId() {
        return 0;
    }

    @NotNull
    public Resources getResources() {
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
    public final void init() {
        /*
        r6 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.deepread.activity.DrQuizDetailActivity.init():void");
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public void onBackPressed() {
    }

    protected void onDestroy() {
    }
}