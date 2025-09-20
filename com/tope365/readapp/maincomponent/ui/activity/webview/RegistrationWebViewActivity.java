package com.tope365.readapp.maincomponent.ui.activity.webview;

import android.content.Context;
import android.webkit.JavascriptInterface;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.interaction.IEnglishCommonInteraction;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tpln.webview.TPWebView;

@Route(name = "中高考成绩报名页", path = "/maincomponent/registrationwebview")
public class RegistrationWebViewActivity extends BaseMvcActivity {
    private String TAG;
    private RegistrationWebViewActivity activity;
    private ImageView mIvBack;
    private String mTitle;
    private TextView mTvTitle;
    private String mUrl;
    private TPWebView mWebView;

    public class RegistrationInteraction extends IEnglishCommonInteraction {
        final /* synthetic */ RegistrationWebViewActivity this$0;

        /* renamed from: com.tope365.readapp.maincomponent.ui.activity.webview.RegistrationWebViewActivity$RegistrationInteraction$1 */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ RegistrationInteraction this$1;
            final /* synthetic */ String val$pageTitle;

            AnonymousClass1(RegistrationInteraction registrationInteraction, String str) {
            }

            public void run() {
            }
        }

        public RegistrationInteraction(@Nullable RegistrationWebViewActivity registrationWebViewActivity, @NonNull Context context, TPWebView tPWebView) {
        }

        @JavascriptInterface
        public String getSourceType() {
            return null;
        }

        @JavascriptInterface
        public void setPageTitle(String str) {
        }
    }

    public void finish() {
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    protected void onDestroy() {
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