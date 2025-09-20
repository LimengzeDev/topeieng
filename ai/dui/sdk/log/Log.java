package ai.dui.sdk.log;

import android.content.Context;
import android.os.Build;
import android.os.Build.VERSION;
import com.aispeech.kernel.ailog.LogImp;
import com.google.android.material.transition.MaterialElevationScale;
import java.util.concurrent.atomic.AtomicBoolean;

public class Log {
    public static final int LEVEL_DEBUG = 1;
    public static final int LEVEL_ERROR = 4;
    public static final int LEVEL_FATAL = 5;
    public static final int LEVEL_INFO = 2;
    public static final int LEVEL_NONE = 6;
    public static final int LEVEL_VERBOSE = 0;
    public static final int LEVEL_WARNING = 3;
    private static String a = null;
    private static String b = null;
    private static int c = 6;
    private static final AtomicBoolean d = new MaterialElevationScale(false);
    private static LogImp e;
    private static Uploader f = null;
    private static ldo g = null;
    private static final String h;

    static {
        StringBuilder stringBuilder = new StringBuilder();
        try {
            stringBuilder.append("VERSION.RELEASE:[");
            stringBuilder.append(VERSION.RELEASE);
            stringBuilder.append("] VERSION.CODENAME:[");
            stringBuilder.append(VERSION.CODENAME);
            stringBuilder.append("] VERSION.INCREMENTAL:[");
            stringBuilder.append(VERSION.INCREMENTAL);
            stringBuilder.append("] BOARD:[");
            stringBuilder.append(Build.BOARD);
            stringBuilder.append("] DEVICE:[");
            stringBuilder.append(Build.DEVICE);
            stringBuilder.append("] DISPLAY:[");
            stringBuilder.append(Build.DISPLAY);
            stringBuilder.append("] FINGERPRINT:[");
            stringBuilder.append(Build.FINGERPRINT);
            stringBuilder.append("] HOST:[");
            stringBuilder.append(Build.HOST);
            stringBuilder.append("] MANUFACTURER:[");
            stringBuilder.append(Build.MANUFACTURER);
            stringBuilder.append("] MODEL:[");
            stringBuilder.append(Build.MODEL);
            stringBuilder.append("] PRODUCT:[");
            stringBuilder.append(Build.PRODUCT);
            stringBuilder.append("] TAGS:[");
            stringBuilder.append(Build.TAGS);
            stringBuilder.append("] TYPE:[");
            stringBuilder.append(Build.TYPE);
            stringBuilder.append("] USER:[");
            stringBuilder.append(Build.USER);
            stringBuilder.append("]");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        h = stringBuilder.toString();
    }

    private static String a(Context context) {
        return null;
    }

    public static void d(String str, String str2) {
    }

    public static void d(String str, String str2, Throwable th) {
    }

    public static void e(String str, String str2) {
    }

    public static void e(String str, String str2, Throwable th) {
    }

    public static void f(String str, String str2) {
    }

    public static void f(String str, String str2, Throwable th) {
    }

    public static void flush() {
    }

    public static void flushSync() {
    }

    public static int getConsoleLogLevel() {
        return 0;
    }

    public static String getSysInfo() {
        return null;
    }

    public static void i(String str, String str2) {
    }

    public static void i(String str, String str2, Throwable th) {
    }

    public static void init(Context context) {
    }

    public static void init(Context context, LogConfig logConfig) {
    }

    public static boolean isSalvageEnabled() {
        return false;
    }

    public static void setConsoleLogLevel(int i) {
    }

    public static void uploadLog(String str) throws Exception {
    }

    public static void v(String str, String str2) {
    }

    public static void v(String str, String str2, Throwable th) {
    }

    public static void w(String str, String str2) {
    }

    public static void w(String str, String str2, Throwable th) {
    }
}