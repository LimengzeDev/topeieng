package ai.dui.sdk.log;

import android.content.Context;

public class LogConfig {
    public final String apiKey;
    public final String apiSecret;
    public final int cacheDays;
    public final int consoleLogLevel;
    public final int delayTime;
    public final String deviceId;
    public final String fileLogDir;
    public final int fileLogLevel;
    public final int intervalTime;
    public final String outputCacheDir;
    public final boolean salvageEnabled;

    public static class Builder {
        private int a;
        private int b;
        private String c;
        private String d;
        private String e;
        private String f;
        private String g;
        private boolean h;
        private int i;
        private int j;
        private int k;

        public Builder(Context context) {
        }

        public LogConfig build() {
            return null;
        }

        public Builder setApiKey(String str) {
            return null;
        }

        public Builder setApiSecret(String str) {
            return null;
        }

        public Builder setCacheDays(int i) {
            return null;
        }

        public void setConsoleLogLevel(int i) {
        }

        public Builder setDelayTime(int i) {
            return null;
        }

        public Builder setDeviceId(String str) {
            return null;
        }

        public Builder setFileLogDir(String str) {
            return null;
        }

        public Builder setFileLogLevel(int i) {
            return null;
        }

        public Builder setIntervalTime(int i) {
            return null;
        }

        public Builder setOutputCacheDir(String str) {
            return null;
        }

        public Builder setSalvageEnabled(boolean z) {
            return null;
        }
    }

    private LogConfig(Builder builder) {
    }

    /* synthetic */ LogConfig(Builder builder, byte b) {
    }

    public String toString() {
        return null;
    }
}