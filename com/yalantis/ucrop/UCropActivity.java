package com.yalantis.ucrop;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap.CompressFormat;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.transition.Transition;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.yalantis.ucrop.view.GestureCropImageView;
import com.yalantis.ucrop.view.OverlayView;
import com.yalantis.ucrop.view.TransformImageView.TransformImageListener;
import com.yalantis.ucrop.view.UCropView;
import com.yalantis.ucrop.view.widget.AspectRatioTextView;
import java.util.List;
import s.h.e.l.l.C;

public class UCropActivity extends AppCompatActivity {
    public static final int ALL = 3;
    private static final long CONTROLS_ANIMATION_DURATION = 50;
    public static final CompressFormat DEFAULT_COMPRESS_FORMAT = CompressFormat.JPEG;
    public static final int DEFAULT_COMPRESS_QUALITY = 90;
    public static final int NONE = 0;
    public static final int ROTATE = 2;
    private static final int ROTATE_WIDGET_SENSITIVITY_COEFFICIENT = 42;
    public static final int SCALE = 1;
    private static final int SCALE_WIDGET_SENSITIVITY_COEFFICIENT = 15000;
    private static final int TABS_COUNT = 3;
    private static final String TAG = "UCropActivity";
    private boolean isDragFrame;
    private boolean isOpenWhiteStatusBar;
    private boolean isRotateEnabled;
    private boolean isScaleEnabled;
    private int mActiveControlsWidgetColor;
    private int mActiveWidgetColor;
    private int[] mAllowedGestures;
    private List<AspectRatioTextView> mAspectRatioTextViews;
    protected View mBlockingView;
    private CompressFormat mCompressFormat;
    private int mCompressQuality;
    private Transition mControlsTransition;
    private List<ViewGroup> mCropAspectRatioViews;
    private GestureCropImageView mGestureCropImageView;
    private TransformImageListener mImageListener;
    private ViewGroup mLayoutAspectRatio;
    private ViewGroup mLayoutRotate;
    private ViewGroup mLayoutScale;
    private int mLogoColor;
    private OverlayView mOverlayView;
    @ColorInt
    private int mRootViewBackgroundColor;
    protected int mScreenWidth;
    protected boolean mShowBottomControls;
    private boolean mShowLoader;
    private final OnClickListener mStateClickListener;
    private int mStatusBarColor;
    private TextView mTextViewRotateAngle;
    private TextView mTextViewScalePercent;
    @DrawableRes
    private int mToolbarCancelDrawable;
    private int mToolbarColor;
    @DrawableRes
    private int mToolbarCropDrawable;
    private String mToolbarTitle;
    private int mToolbarWidgetColor;
    private UCropView mUCropView;
    private ViewGroup mWrapperStateAspectRatio;
    private ViewGroup mWrapperStateRotate;
    private ViewGroup mWrapperStateScale;
    protected RelativeLayout uCropPhotoBox;

    public @interface GestureTypes {
    }

    static {
        C.i(167772197);
        AppCompatDelegate.z(true);
    }

    static /* synthetic */ void access$000(UCropActivity uCropActivity, float f) {
    }

    static /* synthetic */ void access$100(UCropActivity uCropActivity, float f) {
    }

    static /* synthetic */ void access$700(UCropActivity uCropActivity) {
    }

    static /* synthetic */ void access$800(UCropActivity uCropActivity, int i) {
    }

    static /* synthetic */ void access$900(UCropActivity uCropActivity, int i) {
    }

    private void changeSelectedTab(int i) {
    }

    private void getCustomOptionsData(@NonNull Intent intent) {
    }

    private void initiateRootViews() {
    }

    private boolean isOnTouch() {
        return false;
    }

    private boolean isOnTouch(Uri uri) {
        return false;
    }

    private void processOptions(@NonNull Intent intent) {
    }

    private void resetRotation() {
    }

    private void rotateByAngle(int i) {
    }

    private void setAllowedGestures(int i) {
    }

    private void setAngleText(float f) {
    }

    private void setNavBar() {
    }

    private void setScaleText(float f) {
    }

    @TargetApi(21)
    private void setStatusBarColor(@ColorInt int i) {
    }

    private void setWidgetState(@IdRes int i) {
    }

    private void setupAppBar() {
    }

    private void setupAspectRatioWidget(@NonNull Intent intent) {
    }

    private void setupRotateWidget() {
    }

    private void setupScaleWidget() {
    }

    private void setupStatesWrapper() {
    }

    protected void addBlockingView() {
    }

    protected void closeActivity() {
    }

    protected void cropAndSaveImage() {
    }

    protected void exitAnimation() {
    }

    protected Activity getCurrentActivity() {
        return this;
    }

    public void immersive() {
    }

    public boolean isImmersive() {
        return true;
    }

    public void onBackPressed() {
    }

    public native void onCreate(Bundle bundle);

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
    public boolean onCreateOptionsMenu(android.view.Menu r6) {
        /*
        r5 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yalantis.ucrop.UCropActivity.onCreateOptionsMenu(android.view.Menu):boolean");
    }

    @SensorsDataInstrumented
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    public boolean onPrepareOptionsMenu(Menu menu) {
        return false;
    }

    protected void onStop() {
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
    protected void setImageData(@androidx.annotation.NonNull android.content.Intent r6) {
        /*
        r5 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yalantis.ucrop.UCropActivity.setImageData(android.content.Intent):void");
    }

    protected void setInitialState() {
    }

    protected void setNewRequestedOrientation(Intent intent) {
    }

    protected void setResultError(Throwable th) {
    }

    protected void setResultUri(Uri uri, float f, int i, int i2, int i3, int i4) {
    }

    protected void setupViews(@NonNull Intent intent) {
    }
}