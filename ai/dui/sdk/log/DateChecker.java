package ai.dui.sdk.log;

import android.content.Context;
import java.util.concurrent.ExecutorService;

public class DateChecker {
    private String a;
    private String b;
    private int c;
    private String d;
    private ExecutorService e;

    public DateChecker(Context context, int i, String str, String str2) {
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
    private synchronized void b() {
        /*
        r10 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: ai.dui.sdk.log.DateChecker.b():void");
    }

    static /* synthetic */ void c(DateChecker dateChecker) {
    }
}