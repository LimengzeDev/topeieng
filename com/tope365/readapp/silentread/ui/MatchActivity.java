package com.tope365.readapp.silentread.ui;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import s.h.e.l.l.C;

@Route(name = "随机匹配页面", path = "/enread/randommatch")
public class MatchActivity extends BaseMvcActivity implements OnClickListener, RequestListener<Drawable> {
    private String bookId;
    private int challengeType;
    private int count;
    private RelativeLayout emptyLayout;
    private boolean hasEnterExamTest;
    private boolean isBack;
    private ImageView ivBack;
    private ImageView ivHead;
    private ImageView ivLeft;
    private ImageView ivMatching;
    private ImageView ivPk;
    private ImageView ivPlaceHolder;
    private ImageView ivRight;
    private ImageView ivStatus;
    private Animation leftInAnimation;
    private ConstraintLayout leftLayout;
    private TranslateAnimation leftTranslate;
    private String pkHead;
    private String pkId;
    private String pkName;
    private Animation rightInAnimation;
    private ConstraintLayout rightLayout;
    private TranslateAnimation rightTranslate;
    private ScaleAnimation scaleAnimation;
    private TextView tvNameLeft;
    private TextView tvNameRight;
    private TextView tvPlaceHolder;
    private TextView tvRetry;
    private TextView tvStatus;
    private TextView tvTitle;
    private ConstraintLayout userInfoLayout;

    static {
        C.i(167772186);
    }

    private void executeAnimations() {
    }

    private void loadNetErrorPage() {
    }

    private void loadPlayerInfo(String str, String str2) {
    }

    private void loadServerErrorPage() {
    }

    private void matchPkPlayer() {
    }

    private void showMatchResultLayout() {
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    public void onBackPressed() {
    }

    @SensorsDataInstrumented
    public void onClick(View view) {
    }

    protected native void onCreate(Bundle bundle);

    protected void onDestroy() {
    }

    public boolean onLoadFailed(@Nullable GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
        return false;
    }

    protected void onPause() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:3:0x0002 in {2, 6} preds:[]
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.computeDominators(Unknown Source:184)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:0)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public boolean onResourceReady(android.graphics.drawable.Drawable r1, java.lang.Object r2, com.bumptech.glide.request.target.Target<android.graphics.drawable.Drawable> r3, com.bumptech.glide.load.DataSource r4, boolean r5) {
        /*
        r0 = this;
        r0 = 0;
        return r0;	 Catch:{ all -> 0x0010 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.silentread.ui.MatchActivity.onResourceReady(android.graphics.drawable.Drawable, java.lang.Object, com.bumptech.glide.request.target.Target, com.bumptech.glide.load.DataSource, boolean):boolean");
    }

    protected void onResume() {
    }

    public <E> void onSuccess(int i, String str, E e) {
    }

    public void onfail(int i, String str) {
    }

    public void reflash() {
    }

    public boolean setHasWL() {
        return true;
    }

    public String setTag() {
        return null;
    }

    public int setXMLView() {
        return 0;
    }
}