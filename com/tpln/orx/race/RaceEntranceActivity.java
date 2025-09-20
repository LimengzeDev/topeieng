package com.tpln.orx.race;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.IEtpMatchProvider;
import com.tpln.webview.WebViewLandscapeActivity;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\u0012\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0010H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/tpln/orx/race/RaceEntranceActivity;", "Lcom/tpln/webview/WebViewLandscapeActivity;", "()V", "etpMatchProvider", "Lcom/tpln/core/router/provider/IEtpMatchProvider;", "getEtpMatchProvider", "()Lcom/tpln/core/router/provider/IEtpMatchProvider;", "etpMatchProvider$delegate", "Lkotlin/Lazy;", "isOthers", "", "isReturnMathPersonal", "isToAchievement", "receiver", "Landroid/content/BroadcastReceiver;", "initView", "", "onDestroy", "onNewIntent", "intent", "Landroid/content/Intent;", "returnAchievement", "Companion", "orx_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "赛事游戏页", path = "/orx/race/entrance")
/* compiled from: RaceEntranceActivity.kt */
public final class RaceEntranceActivity extends WebViewLandscapeActivity {
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    @NotNull
    public static final String JS_METHOD_REFRESH_RACE = "refreshRace";
    @NotNull
    public static final String JS_METHOD_TO_ACHIEVEMENT = "toAchievement";
    @NotNull
    public static final String JS_METHOD_TO_RETURN_MATH_PERSONAL = "returnMathPersonal";
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy etpMatchProvider$delegate;
    private boolean isOthers;
    private boolean isReturnMathPersonal;
    private boolean isToAchievement;
    @NotNull
    private final BroadcastReceiver receiver;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/tpln/orx/race/RaceEntranceActivity$Companion;", "", "()V", "JS_METHOD_REFRESH_RACE", "", "JS_METHOD_TO_ACHIEVEMENT", "JS_METHOD_TO_RETURN_MATH_PERSONAL", "orx_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: RaceEntranceActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private final IEtpMatchProvider getEtpMatchProvider() {
        return null;
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    public void initView() {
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
        r1 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.orx.race.RaceEntranceActivity.onDestroy():void");
    }

    protected void onNewIntent(@Nullable Intent intent) {
    }

    public void returnAchievement() {
    }
}