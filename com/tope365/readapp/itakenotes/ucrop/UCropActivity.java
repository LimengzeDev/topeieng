package com.tope365.readapp.itakenotes.ucrop;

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
import com.tope365.readapp.itakenotes.ucrop.view.GestureCropImageView;
import com.tope365.readapp.itakenotes.ucrop.view.OverlayView;
import com.tope365.readapp.itakenotes.ucrop.view.TransformImageView.TransformImageListener;
import com.tope365.readapp.itakenotes.ucrop.view.UCropView;
import com.tope365.readapp.itakenotes.ucrop.view.widget.AspectRatioTextView;
import java.util.List;
import s.h.e.l.l.C;

public class UCropActivity extends AppCompatActivity {
    public static final CompressFormat A0 = CompressFormat.JPEG;
    private TextView A;
    protected View B;
    private Transition C;
    private CompressFormat D;
    private String a;
    protected int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    @ColorInt
    private int h;
    @DrawableRes
    private int i;
    @DrawableRes
    private int j;
    private int k;
    private int k0;
    protected boolean l;
    private boolean m;
    protected RelativeLayout n;
    private UCropView o;
    private GestureCropImageView p;
    private int[] p0;
    private OverlayView q;
    private ViewGroup r;
    private ViewGroup s;
    private ViewGroup t;
    private ViewGroup u;
    private boolean u0;
    private ViewGroup v;
    private boolean v0;
    private ViewGroup w;
    private boolean w0;
    private List<ViewGroup> x;
    private boolean x0;
    private List<AspectRatioTextView> y;
    private TransformImageListener y0;
    private TextView z;
    private final OnClickListener z0;

    public @interface GestureTypes {
    }

    static {
        C.i(167772172);
        AppCompatDelegate.z(true);
    }

    static /* synthetic */ void a(UCropActivity uCropActivity, float f) {
    }

    static /* synthetic */ void b(UCropActivity uCropActivity, float f) {
    }

    private void changeSelectedTab(int i) {
    }

    private void getCustomOptionsData(@NonNull Intent intent) {
    }

    static /* synthetic */ void h(UCropActivity uCropActivity) {
    }

    static /* synthetic */ void i(UCropActivity uCropActivity, int i) {
    }

    private void initiateRootViews() {
    }

    private boolean isOnTouch() {
        return false;
    }

    private boolean isOnTouch(Uri uri) {
        return false;
    }

    static /* synthetic */ void j(UCropActivity uCropActivity, int i) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.itakenotes.ucrop.UCropActivity.onCreateOptionsMenu(android.view.Menu):boolean");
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
    protected void setImageData(@androidx.annotation.NonNull android.content.Intent r5) {
        /*
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.itakenotes.ucrop.UCropActivity.setImageData(android.content.Intent):void");
    }

    protected void setInitialState() {
    }

    protected void setResultError(Throwable th) {
    }

    protected void setResultUri(Uri uri, float f, int i, int i2, int i3, int i4) {
    }

    protected void setupViews(@NonNull Intent intent) {
    }
}