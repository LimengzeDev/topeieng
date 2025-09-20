package com.yalantis.ucrop;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;
import s.h.e.l.l.C;

public class PictureMultiCuttingActivity extends UCropActivity {
    private static final int MIN_NUM = 1;
    private int cutIndex;
    private boolean isAnimation;
    private boolean isCamera;
    private boolean isWithVideoImage;
    private final ArrayList<LocalMedia> list;
    private PicturePhotoGalleryAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private int oldCutIndex;
    private String renameCropFilename;

    static {
        C.i(167772196);
    }

    static /* synthetic */ void access$200(PictureMultiCuttingActivity pictureMultiCuttingActivity) {
    }

    private void addPhotoRecyclerView() {
    }

    private void changeLayoutParams(boolean z) {
    }

    private void getIndex(int i) {
    }

    private void initLoadCutData() {
    }

    private void refreshPhotoRecyclerData() {
    }

    private void resetCutDataStatus() {
    }

    private void resetLastCropStatus() {
    }

    public native void onCreate(Bundle bundle);

    protected void onDestroy() {
    }

    protected void resetCutData() {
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
    protected void setResultUri(android.net.Uri r3, float r4, int r5, int r6, int r7, int r8) {
        /*
        r2 = this;
        return;	 Catch:{ Exception -> 0x00da }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yalantis.ucrop.PictureMultiCuttingActivity.setResultUri(android.net.Uri, float, int, int, int, int):void");
    }
}