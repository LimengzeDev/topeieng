package com.tpln.enbook.base.utils;

import com.tpln.enbook.readBook.bean.ReadLogJson;
import com.tpln.enbook.readBook.bean.YuSuModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0015\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011\u001a\u0006\u0010\u0012\u001a\u00020\u000e\u001a\u0006\u0010\u0013\u001a\u00020\u0001\u001a\u0006\u0010\u0014\u001a\u00020\u0007\u001a8\u0010\u0015\u001a\u00020\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u001b\u001a\u0006\u0010\u001c\u001a\u00020\u000e\u001a\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0001\u001a\u0006\u0010 \u001a\u00020\u000e\u001a\u000e\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u001b\u001a\u0010\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u001bH\u0002\u001a(\u0010$\u001a\u00020\u000e2\u0016\u0010%\u001a\u0012\u0012\u0004\u0012\u00020'0&j\b\u0012\u0004\u0012\u00020'`(2\u0006\u0010)\u001a\u00020\u001bH\u0002\u001a\u0006\u0010*\u001a\u00020\u000e\u001aL\u0010+\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u00012<\b\u0002\u0010-\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\u000e\u0018\u00010.\u001a\u0010\u00103\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002\u001a\u0006\u00104\u001a\u00020\u000e\"\u001a\u0010\u0000\u001a\u00020\u0001X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005\"\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b\"\u000e\u0010\f\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"currentBookId", "", "getCurrentBookId", "()Ljava/lang/String;", "setCurrentBookId", "(Ljava/lang/String;)V", "mScreenStartTime", "", "getMScreenStartTime", "()J", "setMScreenStartTime", "(J)V", "mScreenTotalTime", "clearInvalidReadLog", "", "currentBookBranch", "", "(Ljava/lang/Integer;)V", "clearLocalReadLog", "getLocalReadLog", "getScreenTime", "getYuSuData", "sentenceIndex", "", "sentenceTime", "sentenceModel", "readLogJson", "Lcom/tpln/enbook/readBook/bean/ReadLogJson;", "pauseCountScreenTime", "readIsWord", "", "wordText", "resetScreenTime", "saveReadLog", "readLogModel", "setFirstReadLogData", "setYuSuModels", "yuSuModels", "Ljava/util/ArrayList;", "Lcom/tpln/enbook/readBook/bean/YuSuModel;", "Lkotlin/collections/ArrayList;", "model", "startCountScreenTime", "testNetwork", "urlPath", "callBack", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "msg", "code", "updateReadLogModel", "uploadingDataFail", "enbook_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* compiled from: EnBookLogUtils.kt */
public final class EnBookLogUtilsKt {
    @NotNull
    private static String currentBookId = "";
    private static long mScreenStartTime;
    private static long mScreenTotalTime;

    public static final void clearInvalidReadLog(@Nullable Integer num) {
    }

    public static final void clearLocalReadLog() {
    }

    @NotNull
    public static final String getCurrentBookId() {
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
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String getLocalReadLog() {
        /*
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.base.utils.EnBookLogUtilsKt.getLocalReadLog():java.lang.String");
    }

    public static final long getMScreenStartTime() {
        return 0;
    }

    public static final long getScreenTime() {
        return 0;
    }

    public static final void getYuSuData(@NotNull List<String> list, @NotNull List<String> list2, @NotNull List<String> list3, @NotNull ReadLogJson readLogJson) {
    }

    public static final void pauseCountScreenTime() {
    }

    public static final boolean readIsWord(@NotNull String str) {
        return false;
    }

    public static final void resetScreenTime() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public static final void saveReadLog(@org.jetbrains.annotations.NotNull com.tpln.enbook.readBook.bean.ReadLogJson r5) {
        /*
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.base.utils.EnBookLogUtilsKt.saveReadLog(com.tpln.enbook.readBook.bean.ReadLogJson):void");
    }

    public static final void setCurrentBookId(@NotNull String str) {
    }

    private static final void setFirstReadLogData(ReadLogJson readLogJson) {
    }

    public static final void setMScreenStartTime(long j) {
    }

    private static final void setYuSuModels(ArrayList<YuSuModel> arrayList, ReadLogJson readLogJson) {
    }

    public static final void startCountScreenTime() {
    }

    public static final void testNetwork(@NotNull String str, @Nullable Function2<? super String, ? super Integer, Unit> function2) {
    }

    public static /* synthetic */ void testNetwork$default(String str, Function2 function2, int i, Object obj) {
    }

    private static final void updateReadLogModel(ReadLogJson readLogJson) {
    }

    public static final void uploadingDataFail() {
    }
}