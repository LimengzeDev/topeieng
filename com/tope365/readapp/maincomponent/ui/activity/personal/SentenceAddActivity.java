package com.tope365.readapp.maincomponent.ui.activity.personal;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View.OnClickListener;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.basecommonnet.retrofit.newModel.StudentSentenceTagModel.RecordsBean;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.tope365.readapp.maincomponent.ui.adapter.FavoriteSentenceAdapter;
import com.tpln.refactor.databinding.ActivitySentenceAddBinding;
import s.h.e.l.l.C;

@Route(name = "句子添加", path = "/maincomponent/sentence_add")
public class SentenceAddActivity extends BaseBlueTitleActivity {
    private String TAG;
    private ActivitySentenceAddBinding binding;
    private Intent intent;
    private FavoriteSentenceAdapter mAdapter;
    private Handler mHandler;
    private LinearLayoutManager mLayoutManager;
    private OnClickListener mOnClickListener;
    private OnServerResponseListener onServerResponseListener;
    private RecordsBean sentenceLable;
    private String sentenceTagID;

    static {
        C.i(167772183);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private /* synthetic */ void a() {
        /*
        r6 = this;
        return;	 Catch:{ Exception -> 0x0085 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.personal.SentenceAddActivity.a():void");
    }

    static /* synthetic */ void access$400(SentenceAddActivity sentenceAddActivity) {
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
    private void requestSentenceAdd() {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.personal.SentenceAddActivity.requestSentenceAdd():void");
    }

    public /* synthetic */ void c() {
    }

    public void init() {
    }

    protected native void onCreate(Bundle bundle);

    protected void onDestroy() {
    }
}