package com.tope365.readapp.maincomponent.ui.activity;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tope365.readapp.maincomponent.response.HoverViewIsShowInfo;
import com.tpln.module.home.CMHomeActivity;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010\f\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u0006H\u0002J\b\u0010\u000e\u001a\u00020\u0006H\u0002J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\bH\u0002J\b\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0002J\b\u0010\u0013\u001a\u00020\u0004H\u0002J\b\u0010\u0014\u001a\u00020\u0004H\u0002J\u0012\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\u001a\u0010\u0018\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\"\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/tope365/readapp/maincomponent/ui/activity/HomeActivity;", "Lcom/tpln/module/home/CMHomeActivity;", "()V", "reloadEtpPlugin", "", "downloadHoverZip", "", "url", "", "path", "hoverViewIsShowInfo", "Lcom/tope365/readapp/maincomponent/response/HoverViewIsShowInfo;", "getHoverViewIsShow", "initHoverView", "initOfflineInfo", "initPlauginByPackage", "pluginPackage", "initView", "isDesktopUser", "isDesktopUserInstalled", "isDesktopUserToUnInstall", "onTabChangedExt", "tabId", "subOpenGrowthParadise", "unZipHoverResource", "updateHover", "isShow", "hasNew", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "主页面", path = "/maincomponent/main")
/* compiled from: HomeActivity.kt */
public final class HomeActivity extends CMHomeActivity {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private boolean reloadEtpPlugin;

    public static final /* synthetic */ void access$downloadHoverZip(HomeActivity homeActivity, String str, String str2, HoverViewIsShowInfo hoverViewIsShowInfo) {
    }

    public static final /* synthetic */ void access$selectItem(HomeActivity homeActivity, int i) {
    }

    public static final /* synthetic */ void access$unZipHoverResource(HomeActivity homeActivity, String str, HoverViewIsShowInfo hoverViewIsShowInfo) {
    }

    public static final /* synthetic */ void access$updateHover(HomeActivity homeActivity, boolean z, boolean z2, HoverViewIsShowInfo hoverViewIsShowInfo) {
    }

    private final void downloadHoverZip(String str, String str2, HoverViewIsShowInfo hoverViewIsShowInfo) {
    }

    private final void initHoverView() {
    }

    private final void initOfflineInfo() {
    }

    private final void initPlauginByPackage(String str) {
    }

    private final boolean isDesktopUser() {
        return false;
    }

    private final boolean isDesktopUserInstalled() {
        return false;
    }

    private final boolean isDesktopUserToUnInstall() {
        return false;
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
    private final void unZipHoverResource(java.lang.String r4, com.tope365.readapp.maincomponent.response.HoverViewIsShowInfo r5) {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x0033 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.HomeActivity.unZipHoverResource(java.lang.String, com.tope365.readapp.maincomponent.response.HoverViewIsShowInfo):void");
    }

    /* renamed from: unZipHoverResource$lambda-3 */
    private static final void m26unZipHoverResource$lambda-3(HomeActivity homeActivity, HoverViewIsShowInfo hoverViewIsShowInfo, String str) {
    }

    /* renamed from: unZipHoverResource$lambda-3$lambda-2 */
    private static final void m27unZipHoverResource$lambda-3$lambda-2(HomeActivity homeActivity, HoverViewIsShowInfo hoverViewIsShowInfo) {
    }

    private final void updateHover(boolean z, boolean z2, HoverViewIsShowInfo hoverViewIsShowInfo) {
    }

    public static /* synthetic */ void x(HomeActivity homeActivity, HoverViewIsShowInfo hoverViewIsShowInfo, String str) {
    }

    public static /* synthetic */ void y(HomeActivity homeActivity, HoverViewIsShowInfo hoverViewIsShowInfo) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    public void getHoverViewIsShow() {
    }

    public void initView() {
    }

    public void onTabChangedExt(@Nullable String str) {
    }

    public void subOpenGrowthParadise() {
    }
}