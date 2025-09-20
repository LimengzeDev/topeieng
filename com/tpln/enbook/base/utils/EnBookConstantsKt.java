package com.tpln.enbook.base.utils;

import com.tpln.core.storage.TPSKV;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f\u001a\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f\u001a\u0006\u0010\u000f\u001a\u00020\f\u001a\u0006\u0010\u0010\u001a\u00020\u0007\u001a\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014\u001a\u0006\u0010\u0015\u001a\u00020\u0007\u001a\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\f\u001a\u000e\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0001\u001a\u000e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\f\u001a\n\u0010\u001d\u001a\u00020\u0007*\u00020\u001e\u001a\n\u0010\u001f\u001a\u00020\u0007*\u00020\u001e\u001a\n\u0010 \u001a\u00020\u0007*\u00020\u001e\u001a\n\u0010!\u001a\u00020\u0007*\u00020\u001e\u001a\u0012\u0010\"\u001a\u00020\u0017*\u00020\u001e2\u0006\u0010#\u001a\u00020\u0007\u001a\u0012\u0010$\u001a\u00020\u0017*\u00020\u001e2\u0006\u0010#\u001a\u00020\u0007\u001a\u0012\u0010%\u001a\u00020\u0017*\u00020\u001e2\u0006\u0010#\u001a\u00020\u0007\u001a\u0012\u0010&\u001a\u00020\u0017*\u00020\u001e2\u0006\u0010#\u001a\u00020\u0007\"\u001a\u0010\u0000\u001a\u00020\u0001X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005\"\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\n¨\u0006'"}, d2 = {"crashCourseBookId", "", "getCrashCourseBookId", "()Ljava/lang/String;", "setCrashCourseBookId", "(Ljava/lang/String;)V", "isBookCrashCourse", "", "()Z", "setBookCrashCourse", "(Z)V", "getFromFavorite", "", "fromModuleType", "getModuleType", "getSourceType", "getTestNetSwitch", "getTopActivity", "Landroidx/fragment/app/FragmentActivity;", "context", "Landroid/content/Context;", "isShowEyeSetting", "setBookReadModel", "", "readModel", "setBookType", "bookTheme", "setEnBookVoiceScoreData", "score", "getChineseToEnglishFirstGuide", "Lcom/tpln/core/storage/TPSKV;", "getChineseToEnglishFirstGuideQuickest", "getChineseToEnglishGuide", "getChineseToEnglishGuideQuickest", "setChineseToEnglishFirstGuide", "flag", "setChineseToEnglishFirstGuideQuickest", "setChineseToEnglishGuide", "setChineseToEnglishGuideQuickest", "enbook_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* compiled from: EnBookConstants.kt */
public final class EnBookConstantsKt {
    @NotNull
    private static String crashCourseBookId = "";
    private static boolean isBookCrashCourse;

    public static final boolean getChineseToEnglishFirstGuide(@NotNull TPSKV tpskv) {
        return false;
    }

    public static final boolean getChineseToEnglishFirstGuideQuickest(@NotNull TPSKV tpskv) {
        return false;
    }

    public static final boolean getChineseToEnglishGuide(@NotNull TPSKV tpskv) {
        return false;
    }

    public static final boolean getChineseToEnglishGuideQuickest(@NotNull TPSKV tpskv) {
        return false;
    }

    @NotNull
    public static final String getCrashCourseBookId() {
        return null;
    }

    public static final int getFromFavorite(int i) {
        return 0;
    }

    public static final int getModuleType(int i) {
        return 0;
    }

    public static final String getSourceType() {
        return null;
    }

    public static final boolean getTestNetSwitch() {
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0002
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    @org.jetbrains.annotations.Nullable
    public static final androidx.fragment.app.FragmentActivity getTopActivity(@org.jetbrains.annotations.NotNull android.content.Context r4) {
        /*
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.base.utils.EnBookConstantsKt.getTopActivity(android.content.Context):androidx.fragment.app.FragmentActivity");
    }

    public static final boolean isBookCrashCourse() {
        return false;
    }

    public static final boolean isShowEyeSetting() {
        return false;
    }

    public static final void setBookCrashCourse(boolean z) {
    }

    public static final void setBookReadModel(int i) {
    }

    public static final void setBookType(@NotNull String str) {
    }

    public static final void setChineseToEnglishFirstGuide(@NotNull TPSKV tpskv, boolean z) {
    }

    public static final void setChineseToEnglishFirstGuideQuickest(@NotNull TPSKV tpskv, boolean z) {
    }

    public static final void setChineseToEnglishGuide(@NotNull TPSKV tpskv, boolean z) {
    }

    public static final void setChineseToEnglishGuideQuickest(@NotNull TPSKV tpskv, boolean z) {
    }

    public static final void setCrashCourseBookId(@NotNull String str) {
    }

    public static final void setEnBookVoiceScoreData(int i) {
    }
}