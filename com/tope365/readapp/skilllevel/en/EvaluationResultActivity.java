package com.tope365.readapp.skilllevel.en;

import android.os.Bundle;
import android.os.Handler;
import com.readapp.basecommon.observer.SynObserver.OnSynController;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.tpln.refactor.databinding.ActivityEvaResultBinding;
import s.h.e.l.l.C;

public class EvaluationResultActivity extends BaseBlueTitleActivity {
    private ActivityEvaResultBinding a;
    private long b;
    private Handler c;
    private OnSynController d;

    static {
        C.i(167772188);
    }

    static /* synthetic */ void a(EvaluationResultActivity evaluationResultActivity, EvaResult evaResult) {
    }

    private void c(EvaResult evaResult) {
    }

    public void init() {
    }

    protected native void onCreate(Bundle bundle);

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
    protected void onDestroy() {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.en.EvaluationResultActivity.onDestroy():void");
    }
}