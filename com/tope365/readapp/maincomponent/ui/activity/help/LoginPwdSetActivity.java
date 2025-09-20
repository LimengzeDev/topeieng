package com.tope365.readapp.maincomponent.ui.activity.help;

import android.os.Bundle;
import android.view.View.OnClickListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.tope365.readapp.maincomponent.ui.view.LoginCheckQuestionDialog;
import com.tope365.readapp.maincomponent.ui.view.RePWDDialog;
import com.tpln.refactor.databinding.HelpAcitivityLoginPwdSetBinding;
import s.h.e.l.l.C;

@Route(name = "登录密码设置", path = "/maincomponent/mainrepwd")
public class LoginPwdSetActivity extends BaseBlueTitleActivity {
    private String answer;
    private HelpAcitivityLoginPwdSetBinding binding;
    private LoginCheckQuestionDialog loginCheckQuestionDialog;
    private OnClickListener mOnClickListener;
    private OnServerResponseListener mOnServerResponseListener;
    private String newPWD;
    private String oldPWD;
    private String questionID;
    private RePWDDialog rePWDDialog;
    private String strUserPwd;

    static {
        C.i(167772175);
    }

    static /* synthetic */ void access$000(LoginPwdSetActivity loginPwdSetActivity) {
    }

    static /* synthetic */ void access$100(LoginPwdSetActivity loginPwdSetActivity) {
    }

    private void showReDialog() {
    }

    private void showReLoginDialog() {
    }

    public void init() {
    }

    protected native void onCreate(Bundle bundle);

    protected void onResume() {
    }

    protected void onStop() {
    }
}