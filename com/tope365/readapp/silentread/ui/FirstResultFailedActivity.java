package com.tope365.readapp.silentread.ui;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
import com.tope365.readapp.silentread.entity.SilentExamTestUpdateResponse.SilentExamTestUpdateModel;
import com.tpln.core.router.provider.StatisticService;

@Route(name = "默读首次答题结果失败页面", path = "/silentread/firstresultfailed")
public class FirstResultFailedActivity extends BaseMvcActivity implements RequestListener<Drawable> {
    private LinearLayout bottomLl;
    private int count;
    private int isFavorite;
    private boolean isLow;
    private ImageView ivCollect;
    private ImageView ivGoldRate;
    private ImageView ivLeft;
    private RelativeLayout ivResult;
    private ImageView ivResultShine;
    private ImageView ivRight;
    private ImageView ivpK;
    private Animation leftInAnimation;
    private ConstraintLayout leftLayout;
    private TranslateAnimation leftTranslate;
    private StatisticService mStatisticService;
    private SilentExamTestUpdateModel model;
    private LinearLayout operation_layout2;
    private Animation rightInAnimation;
    private ConstraintLayout rightLayout;
    private TranslateAnimation rightTranslate;
    private ScaleAnimation scaleAnimation;
    private TextView tvAnalysic;
    private TextView tvBookLevel;
    private TextView tvContinue;
    private TextView tvLeft;
    private TextView tvNextModule2;
    private TextView tvRateLeft;
    private TextView tvRateRight;
    private TextView tvRight;
    private TextView tvRightNum;
    private TextView tvTimeLeft;
    private TextView tvTimeRight;
    private TextView tvTryAgain;
    private TextView tvWrongNum;

    static /* synthetic */ void access$200(FirstResultFailedActivity firstResultFailedActivity) {
    }

    private void collectOrUncollectBook() {
    }

    private void executeAnimations() {
    }

    private String getAnswer(int i) {
        return null;
    }

    @SensorsDataInstrumented
    private /* synthetic */ void j(View view) {
    }

    private void toRecommendPage() {
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    public /* synthetic */ void k(View view) {
    }

    protected void onDestroy() {
    }

    public boolean onLoadFailed(@Nullable GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
        return false;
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
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.silentread.ui.FirstResultFailedActivity.onResourceReady(android.graphics.drawable.Drawable, java.lang.Object, com.bumptech.glide.request.target.Target, com.bumptech.glide.load.DataSource, boolean):boolean");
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