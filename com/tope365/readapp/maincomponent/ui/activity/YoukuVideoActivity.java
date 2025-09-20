package com.tope365.readapp.maincomponent.ui.activity;

import android.media.AudioManager;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.commonutils.net.NetWatchDog;
import com.readapp.basecommon.widget.BaseDialog;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.model.bean.StoryZanOrCaiModel;
import com.tope365.readapp.maincomponent.model.bean.VideoInfoDetailModel;
import com.youku.cloud.module.CustomInfo;
import com.youku.cloud.module.VideoInfo;
import com.youku.cloud.player.PlayerListener;
import com.youku.cloud.player.YoukuPlayerView;

@Route(name = "优酷看视频", path = "/maincomponent/youkuvideo")
public class YoukuVideoActivity extends BaseMvcActivity {
    private static final String TAG = YoukuVideoActivity.class.getSimpleName();
    private AudioManager audioManager;
    private int currentVolume;
    private long filmID;
    private boolean isAdverRuning;
    private boolean isLongAdverRuning;
    private volatile boolean isSeekToSZero;
    private ImageView ivAdver;
    private ImageView ivPlayPause;
    private ImageView ivZan;
    private LinearLayout llTitleBack;
    private LinearLayout llZan;
    private ScrollView mScrollView;
    private BaseDialog netTypeChangeDialog;
    private NetWatchDog netWatchdog;
    private OnClickListener onClickListener;
    private TextView tvAdverDescBottom;
    private TextView tvAdverDescTop;
    private TextView tvContent;
    private TextView tvNameChg;
    private TextView tvNameEng;
    private TextView tvVideoKind;
    private TextView tvVideoNum;
    private TextView tvZanNum;
    private YoukuPlayerView videoView;
    private RelativeLayout viewOut;

    private class MyPlayerListener extends PlayerListener {
        final /* synthetic */ YoukuVideoActivity this$0;

        private MyPlayerListener(YoukuVideoActivity youkuVideoActivity) {
        }

        /* synthetic */ MyPlayerListener(YoukuVideoActivity youkuVideoActivity, AnonymousClass1 anonymousClass1) {
        }

        public void OnCurrentPositionChanged(int i) {
        }

        public void needPay(String str) {
        }

        public void onAdBegin(int i) {
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:51)
            	at jadx.core.ProcessClass.process(Unknown Source:54)
            	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
            	at jadx.api.JavaClass.decompile(Unknown Source:19)
            */
        public void onAdCountUpdate(int r5) {
            /*
            r4 = this;
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.YoukuVideoActivity.MyPlayerListener.onAdCountUpdate(int):void");
        }

        public void onAdEnd(int i) {
        }

        public void onBufferingUpdate(int i) {
        }

        public void onComplete() {
        }

        public void onCustomInfoGetted(CustomInfo customInfo) {
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:2:0x0001 in {1, 3} preds:[]
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.computeDominators(Unknown Source:184)
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:0)
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:51)
            	at jadx.core.ProcessClass.process(Unknown Source:54)
            	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
            	at jadx.api.JavaClass.decompile(Unknown Source:19)
            */
        public void onError(int r4, com.youku.cloud.module.PlayerErrorInfo r5) {
            /*
            r3 = this;
            return;	 Catch:{ Exception -> 0x0047 }
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.YoukuVideoActivity.MyPlayerListener.onError(int, com.youku.cloud.module.PlayerErrorInfo):void");
        }

        public void onLoaded() {
        }

        public void onLoading() {
        }

        public void onNetSpeedChanged(int i) {
        }

        public void onPrepared() {
        }

        public void onRealVideoStart() {
        }

        public void onSeekComplete() {
        }

        public void onStartRenderVideo() {
        }

        public void onTimeout() {
        }

        public void onVideoDefinitionChanged() {
        }

        public void onVideoInfoGetted(boolean z, VideoInfo videoInfo) {
        }

        public void onVideoNeedPassword(int i) {
        }

        public void onVideoSizeChanged(int i, int i2) {
        }
    }

    static /* synthetic */ void access$300(YoukuVideoActivity youkuVideoActivity) {
    }

    static /* synthetic */ void access$401(YoukuVideoActivity youkuVideoActivity, View view) {
    }

    static /* synthetic */ void access$600(YoukuVideoActivity youkuVideoActivity, int i) {
    }

    static /* synthetic */ void access$700(YoukuVideoActivity youkuVideoActivity) {
    }

    private void bindData(VideoInfoDetailModel videoInfoDetailModel) {
    }

    private void hideAdver() {
    }

    private void selectZan(StoryZanOrCaiModel storyZanOrCaiModel) {
    }

    private void showAdver(int i) {
    }

    private void toZan() {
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
    private void writeToTxt(java.lang.String r5) {
        /*
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.YoukuVideoActivity.writeToTxt(java.lang.String):void");
    }

    public int eyeProtectionShow() {
        return 1;
    }

    public void initBefore() {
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
    public void initView() {
        /*
        r5 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.YoukuVideoActivity.initView():void");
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
    public void initdata() {
        /*
        r5 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.YoukuVideoActivity.initdata():void");
    }

    public void onBackPressed() {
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
    protected void onDestroy() {
        /*
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.YoukuVideoActivity.onDestroy():void");
    }

    protected void onPause() {
    }

    protected void onStop() {
    }

    public <E> void onSuccess(int i, String str, E e) {
    }

    public void onfail(int i, String str) {
    }

    public void reflash() {
    }

    public boolean setHasWL() {
        return false;
    }

    public String setTag() {
        return null;
    }

    public int setXMLView() {
        return 0;
    }
}