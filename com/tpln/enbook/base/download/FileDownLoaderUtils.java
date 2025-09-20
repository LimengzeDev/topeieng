package com.tpln.enbook.base.download;

import androidx.annotation.Nullable;
import com.tpln.core.utils.download.DownLoadUtils;

public class FileDownLoaderUtils {
    DownLoadUtils downLoadUtils;
    private OnDownLoadListener onDownLoadListener;

    /* renamed from: com.tpln.enbook.base.download.FileDownLoaderUtils$1 */
    class AnonymousClass1 implements com.tpln.core.utils.download.OnDownLoadListener {
        final /* synthetic */ FileDownLoaderUtils this$0;
        final /* synthetic */ OnDownLoadListener val$listener;

        AnonymousClass1(FileDownLoaderUtils fileDownLoaderUtils, OnDownLoadListener onDownLoadListener) {
        }

        public void completed() {
        }

        public void error(@Nullable Throwable th) {
        }

        public void onPause() {
        }

        public void progress(int i) {
        }
    }

    public interface OnDownLoadListener {
        void completed();

        void error(Throwable th);

        void onPause();

        void progress(int i);
    }

    public FileDownLoaderUtils(int i) {
    }

    public void downLoadFile(String str, String str2) {
    }

    public void downloadBookFile(String str, String str2, OnDownLoadListener onDownLoadListener) {
    }

    public void ienglishDownLoad(String str, String str2) {
    }

    public void pause() {
    }

    public void setOnDownLoadListener(OnDownLoadListener onDownLoadListener) {
    }
}