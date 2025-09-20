package com.luck.picture.lib;

import android.net.Uri;
import android.util.SparseArray;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import com.luck.picture.lib.dialog.PictureCustomDialog;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.listener.OnImageCompleteCallback;
import com.luck.picture.lib.thread.PictureThreadUtils.SimpleTask;
import com.luck.picture.lib.widget.PreviewViewPager;
import com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;

public class PictureExternalPreviewActivity extends PictureBaseActivity implements OnClickListener {
    private SimpleFragmentAdapter adapter;
    private String downloadPath;
    private ImageButton ibDelete;
    private ImageButton ibLeftBack;
    private final List<LocalMedia> images;
    private String mMimeType;
    private int mScreenHeight;
    private int mScreenWidth;
    private View mTitleBar;
    private int position;
    private TextView tvTitle;
    private PreviewViewPager viewPager;

    /* renamed from: com.luck.picture.lib.PictureExternalPreviewActivity$3 */
    class AnonymousClass3 extends SimpleTask<String> {
        final /* synthetic */ PictureExternalPreviewActivity this$0;
        final /* synthetic */ Uri val$inputUri;
        final /* synthetic */ Uri val$uri;

        AnonymousClass3(PictureExternalPreviewActivity pictureExternalPreviewActivity, Uri uri, Uri uri2) {
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:3:0x0002
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:51)
            	at jadx.core.ProcessClass.process(Unknown Source:54)
            	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
            	at jadx.core.ProcessClass.process(Unknown Source:68)
            	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
            	at jadx.api.JavaClass.decompile(Unknown Source:19)
            */
        public java.lang.Object doInBackground() {
            /*
            r3 = this;
            r0 = 0;	 Catch:{ Exception -> 0x002b }
            return r0;	 Catch:{ Exception -> 0x002b }
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.PictureExternalPreviewActivity.3.doInBackground():java.lang.Object");
        }

        public void onSuccess(String str) {
        }
    }

    public class SimpleFragmentAdapter extends PagerAdapter {
        private static final int MAX_CACHE_SIZE = 20;
        private final SparseArray<View> mCacheView;
        final /* synthetic */ PictureExternalPreviewActivity this$0;

        /* renamed from: com.luck.picture.lib.PictureExternalPreviewActivity$SimpleFragmentAdapter$1 */
        class AnonymousClass1 implements OnImageCompleteCallback {
            final /* synthetic */ SimpleFragmentAdapter this$1;
            final /* synthetic */ String val$path;

            AnonymousClass1(SimpleFragmentAdapter simpleFragmentAdapter, String str) {
            }

            public void onHideLoading() {
            }

            public void onShowLoading() {
            }
        }

        public SimpleFragmentAdapter(PictureExternalPreviewActivity pictureExternalPreviewActivity) {
        }

        private /* synthetic */ void a(View view, float f, float f2) {
        }

        static /* synthetic */ void access$1200(SimpleFragmentAdapter simpleFragmentAdapter) {
        }

        @SensorsDataInstrumented
        private /* synthetic */ void c(View view) {
        }

        private void clear() {
        }

        private /* synthetic */ boolean e(String str, LocalMedia localMedia, View view) {
            return false;
        }

        private /* synthetic */ boolean g(String str, LocalMedia localMedia, View view) {
            return false;
        }

        @SensorsDataInstrumented
        static /* synthetic */ void i(LocalMedia localMedia, String str, ViewGroup viewGroup, View view) {
        }

        public /* synthetic */ void b(View view, float f, float f2) {
        }

        public /* synthetic */ void d(View view) {
        }

        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        }

        public /* synthetic */ boolean f(String str, LocalMedia localMedia, View view) {
            return false;
        }

        public int getCount() {
            return 0;
        }

        public int getItemPosition(@NonNull Object obj) {
            return -2;
        }

        public /* synthetic */ boolean h(String str, LocalMedia localMedia, View view) {
            return false;
        }

        public Object instantiateItem(ViewGroup viewGroup, int i) {
            return null;
        }

        public boolean isViewFromObject(View view, Object obj) {
            return false;
        }

        public void removeCacheView(int i) {
        }
    }

    static /* synthetic */ void access$1000(PictureExternalPreviewActivity pictureExternalPreviewActivity) {
    }

    static /* synthetic */ void access$1100(PictureExternalPreviewActivity pictureExternalPreviewActivity, String str) {
    }

    static /* synthetic */ void access$600(PictureExternalPreviewActivity pictureExternalPreviewActivity, Uri uri, SubsamplingScaleImageView subsamplingScaleImageView) {
    }

    static /* synthetic */ void access$900(PictureExternalPreviewActivity pictureExternalPreviewActivity) {
    }

    @SensorsDataInstrumented
    private /* synthetic */ void b(PictureCustomDialog pictureCustomDialog, View view) {
    }

    @SensorsDataInstrumented
    private /* synthetic */ void d(PictureCustomDialog pictureCustomDialog, View view) {
    }

    private void displayLongPic(Uri uri, SubsamplingScaleImageView subsamplingScaleImageView) {
    }

    private void exitAnimation() {
    }

    private void initViewPageAdapterData() {
    }

    private void onSuccessful(String str) {
    }

    private void savePictureAlbum() {
    }

    private void savePictureAlbumAndroidQ(Uri uri) {
    }

    private void showDownLoadDialog() {
    }

    public /* synthetic */ void c(PictureCustomDialog pictureCustomDialog, View view) {
    }

    public /* synthetic */ void e(PictureCustomDialog pictureCustomDialog, View view) {
    }

    public void finish() {
    }

    public int getResourceId() {
        return 0;
    }

    public void initPictureSelectorStyle() {
    }

    protected void initWidgets() {
    }

    public void onBackPressed() {
    }

    @SensorsDataInstrumented
    public void onClick(View view) {
    }

    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
    }

    /*  JADX ERROR: NullPointerException in pass: BlockSplitter
        java.lang.NullPointerException: Attempt to invoke virtual method 'boolean jadx.core.dex.attributes.AttrNode.contains(jadx.core.dex.attributes.AType)' on a null object reference
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.connectExceptionHandlers(Unknown Source:64)
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.setupConnections(Unknown Source:58)
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.splitBasicBlocks(Unknown Source:22)
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.visit(Unknown Source:13)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public java.lang.String showLoadingImage(java.lang.String r7) {
        /*
        r6 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.PictureExternalPreviewActivity.showLoadingImage(java.lang.String):java.lang.String");
    }
}