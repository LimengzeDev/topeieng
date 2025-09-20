package com.luck.picture.lib;

import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.animation.Animation;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.luck.picture.lib.adapter.PictureImageGridAdapter;
import com.luck.picture.lib.dialog.PictureCustomDialog;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.listener.OnAlbumItemClickListener;
import com.luck.picture.lib.listener.OnItemClickListener;
import com.luck.picture.lib.listener.OnPhotoSelectChangedListener;
import com.luck.picture.lib.listener.OnQueryDataResultListener;
import com.luck.picture.lib.listener.OnRecyclerViewPreloadMoreListener;
import com.luck.picture.lib.widget.FolderPopWindow;
import com.luck.picture.lib.widget.RecyclerPreloadView;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import s.h.e.l.l.C;

public class PictureSelectorActivity extends PictureBaseActivity implements OnClickListener, OnAlbumItemClickListener, OnPhotoSelectChangedListener<LocalMedia>, OnItemClickListener, OnRecyclerViewPreloadMoreListener {
    private static final String TAG = PictureSelectorActivity.class.getSimpleName();
    private int allFolderSize;
    protected Animation animation;
    protected PictureCustomDialog audioDialog;
    protected FolderPopWindow folderWindow;
    private long intervalClickTime;
    protected boolean isEnterSetting;
    protected boolean isPlayAudio;
    protected boolean isStartAnimation;
    protected PictureImageGridAdapter mAdapter;
    protected RelativeLayout mBottomLayout;
    protected CheckBox mCbOriginal;
    protected ImageView mIvArrow;
    protected ImageView mIvPictureLeftBack;
    private int mOpenCameraCount;
    protected RecyclerPreloadView mRecyclerView;
    public Runnable mRunnable;
    protected View mTitleBar;
    protected TextView mTvEmpty;
    protected TextView mTvMusicStatus;
    protected TextView mTvMusicTime;
    protected TextView mTvMusicTotal;
    protected TextView mTvPictureImgNum;
    protected TextView mTvPictureOk;
    protected TextView mTvPicturePreview;
    protected TextView mTvPictureRight;
    protected TextView mTvPictureTitle;
    protected TextView mTvPlayPause;
    protected TextView mTvQuit;
    protected TextView mTvStop;
    protected MediaPlayer mediaPlayer;
    protected SeekBar musicSeekBar;
    protected int oldCurrentListSize;
    protected View viewClickMask;

    /* renamed from: com.luck.picture.lib.PictureSelectorActivity$1 */
    class AnonymousClass1 extends OnQueryDataResultListener<LocalMedia> {
        final /* synthetic */ PictureSelectorActivity this$0;
        final /* synthetic */ long val$bucketId;

        AnonymousClass1(PictureSelectorActivity pictureSelectorActivity, long j) {
        }

        public void onComplete(List<LocalMedia> list, int i, boolean z) {
        }
    }

    /* renamed from: com.luck.picture.lib.PictureSelectorActivity$5 */
    class AnonymousClass5 extends OnQueryDataResultListener<LocalMedia> {
        final /* synthetic */ PictureSelectorActivity this$0;
        final /* synthetic */ LocalMediaFolder val$firstFolder;

        AnonymousClass5(PictureSelectorActivity pictureSelectorActivity, LocalMediaFolder localMediaFolder) {
        }

        public void onComplete(List<LocalMedia> list, int i, boolean z) {
        }
    }

    /* renamed from: com.luck.picture.lib.PictureSelectorActivity$6 */
    class AnonymousClass6 implements Runnable {
        final /* synthetic */ PictureSelectorActivity this$0;
        final /* synthetic */ String val$path;

        AnonymousClass6(PictureSelectorActivity pictureSelectorActivity, String str) {
        }

        public void run() {
        }
    }

    /* renamed from: com.luck.picture.lib.PictureSelectorActivity$8 */
    class AnonymousClass8 implements Runnable {
        final /* synthetic */ PictureSelectorActivity this$0;
        final /* synthetic */ String val$path;

        AnonymousClass8(PictureSelectorActivity pictureSelectorActivity, String str) {
        }

        public void run() {
        }
    }

    public class onAudioOnClick implements OnClickListener {
        private String path;
        final /* synthetic */ PictureSelectorActivity this$0;

        public onAudioOnClick(PictureSelectorActivity pictureSelectorActivity, String str) {
        }

        private /* synthetic */ void a() {
        }

        public /* synthetic */ void b() {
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
        @com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
        public void onClick(android.view.View r5) {
            /*
            r4 = this;
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.PictureSelectorActivity.onAudioOnClick.onClick(android.view.View):void");
        }
    }

    static {
        C.i(167772167);
    }

    static /* synthetic */ void access$000(PictureSelectorActivity pictureSelectorActivity) {
    }

    static /* synthetic */ void access$100(PictureSelectorActivity pictureSelectorActivity, String str, int i) {
    }

    static /* synthetic */ void access$200(PictureSelectorActivity pictureSelectorActivity, String str) {
    }

    static /* synthetic */ void access$300(PictureSelectorActivity pictureSelectorActivity, List list) {
    }

    static /* synthetic */ void access$400(PictureSelectorActivity pictureSelectorActivity, List list) {
    }

    static /* synthetic */ void access$600(PictureSelectorActivity pictureSelectorActivity, String str) {
    }

    static /* synthetic */ void access$700(PictureSelectorActivity pictureSelectorActivity) {
    }

    @SensorsDataInstrumented
    private /* synthetic */ void b(CompoundButton compoundButton, boolean z) {
    }

    private void bothMimeTypeWith(boolean z, List<LocalMedia> list) {
    }

    private boolean checkVideoLegitimacy(LocalMedia localMedia) {
        return false;
    }

    @SensorsDataInstrumented
    private /* synthetic */ void d(PictureCustomDialog pictureCustomDialog, boolean z, View view) {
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
    private void dispatchHandleCamera(android.content.Intent r11) {
        /*
        r10 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.PictureSelectorActivity.dispatchHandleCamera(android.content.Intent):void");
    }

    private void dispatchHandleMultiple(LocalMedia localMedia) {
    }

    private void dispatchHandleSingle(LocalMedia localMedia) {
    }

    @SensorsDataInstrumented
    private /* synthetic */ void f(PictureCustomDialog pictureCustomDialog, View view) {
    }

    private int getPageLimit() {
        return 0;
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
    private /* synthetic */ void h(java.lang.String r4, android.content.DialogInterface r5) {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.PictureSelectorActivity.h(java.lang.String, android.content.DialogInterface):void");
    }

    private void hideDataNull() {
    }

    private void initAllModel(List<LocalMediaFolder> list) {
    }

    private void initPageModel(List<LocalMediaFolder> list) {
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
    private void initPlayer(java.lang.String r3) {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.PictureSelectorActivity.initPlayer(java.lang.String):void");
    }

    private boolean isAddSameImp(int i) {
        return false;
    }

    private boolean isCurrentCacheFolderData(int i) {
        return false;
    }

    private boolean isLocalMediaSame(LocalMedia localMedia) {
        return false;
    }

    private void isNumComplete(boolean z) {
    }

    private void loadAllMediaData() {
    }

    private void loadMoreData() {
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
    private void manualSaveFolder(com.luck.picture.lib.entity.LocalMedia r7) {
        /*
        r6 = this;
        return;	 Catch:{ Exception -> 0x00e5 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.PictureSelectorActivity.manualSaveFolder(com.luck.picture.lib.entity.LocalMedia):void");
    }

    private void manualSaveFolderForPageModel(LocalMedia localMedia) {
    }

    private void notifyAdapterData(LocalMedia localMedia) {
    }

    private void onComplete() {
    }

    private void onPreview() {
    }

    private void playAudio() {
    }

    private void previewCallback(Intent intent) {
    }

    private void separateMimeTypeWith(boolean z, List<LocalMedia> list) {
    }

    private void setLastCacheFolderData() {
    }

    private void setTitle(String str) {
    }

    private void showDataNull(String str, int i) {
    }

    private void singleCropHandleResult(Intent intent) {
    }

    private void singleDirectReturnCameraHandleResult(LocalMedia localMedia) {
    }

    private void singleRadioMediaImage() {
    }

    private void startPlayAudioDialog(String str) {
    }

    private void updateMediaFolder(List<LocalMediaFolder> list, LocalMedia localMedia) {
    }

    public /* synthetic */ void c(CompoundButton compoundButton, boolean z) {
    }

    protected void calculateFileTotalSize(List<LocalMedia> list) {
    }

    protected void changeImageNumber(List<LocalMedia> list) {
    }

    public /* synthetic */ void e(PictureCustomDialog pictureCustomDialog, boolean z, View view) {
    }

    public /* synthetic */ void g(PictureCustomDialog pictureCustomDialog, View view) {
    }

    public int getResourceId() {
        return 0;
    }

    public /* synthetic */ void i(String str, DialogInterface dialogInterface) {
    }

    protected void initCompleteText(int i) {
    }

    public void initPictureSelectorStyle() {
    }

    protected void initWidgets() {
    }

    protected void multiCropHandleResult(Intent intent) {
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
    }

    public void onBackPressed() {
    }

    public void onChange(List<LocalMedia> list) {
    }

    protected void onChangeData(List<LocalMedia> list) {
    }

    @SensorsDataInstrumented
    public void onClick(View view) {
    }

    protected native void onCreate(Bundle bundle);

    protected void onDestroy() {
    }

    public void onItemClick(int i, boolean z, long j, String str, List<LocalMedia> list) {
    }

    public void onItemClick(View view, int i) {
    }

    public void onPictureClick(LocalMedia localMedia, int i) {
    }

    public void onRecyclerViewPreloadMore() {
    }

    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
    }

    protected void onResume() {
    }

    protected void onSaveInstanceState(@NotNull Bundle bundle) {
    }

    public void onTakePhoto() {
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
    public void playOrPause() {
        /*
        r1 = this;
        return;	 Catch:{ Exception -> 0x0016 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.PictureSelectorActivity.playOrPause():void");
    }

    protected void readLocalMedia() {
    }

    protected void showPermissionsDialog(boolean z, String[] strArr, String str) {
    }

    public void startCamera() {
    }

    public void startPreview(List<LocalMedia> list, int i) {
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
    public void stop(java.lang.String r3) {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.PictureSelectorActivity.stop(java.lang.String):void");
    }
}