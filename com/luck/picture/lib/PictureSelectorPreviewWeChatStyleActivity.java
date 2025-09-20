package com.luck.picture.lib;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.adapter.PictureWeChatPreviewGalleryAdapter;
import com.luck.picture.lib.entity.LocalMedia;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;

public class PictureSelectorPreviewWeChatStyleActivity extends PicturePreviewActivity {
    private static final int ALPHA_DURATION = 300;
    private static final int GALLERY_MAX_COUNT = 5;
    private View bottomLine;
    private PictureWeChatPreviewGalleryAdapter mGalleryAdapter;
    private RecyclerView mRvGallery;
    private TextView mTvSelected;

    private /* synthetic */ void d(int i, LocalMedia localMedia, View view) {
    }

    private void goneParent() {
    }

    private boolean isEqualsDirectory(String str, String str2) {
        return false;
    }

    private void onChangeMediaStatus(LocalMedia localMedia) {
    }

    public /* synthetic */ void e(int i, LocalMedia localMedia, View view) {
    }

    public int getResourceId() {
        return 0;
    }

    protected void initCompleteText(int i) {
    }

    public void initPictureSelectorStyle() {
    }

    protected void initWidgets() {
    }

    @SensorsDataInstrumented
    public void onClick(View view) {
    }

    protected void onPageSelectedChange(LocalMedia localMedia) {
    }

    protected void onSelectNumChange(boolean z) {
    }

    protected void onSelectedChange(boolean z, LocalMedia localMedia) {
    }

    protected void onUpdateGalleryChange(LocalMedia localMedia) {
    }

    protected void onUpdateSelectedChange(LocalMedia localMedia) {
    }
}