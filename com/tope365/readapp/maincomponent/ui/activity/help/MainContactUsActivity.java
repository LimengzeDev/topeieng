package com.tope365.readapp.maincomponent.ui.activity.help;

import android.os.Bundle;
import android.view.View.OnClickListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.tpln.refactor.databinding.HelpActivityContactUsBinding;
import s.h.e.l.l.C;

@Route(name = "联系我们", path = "/maincomponent/maincontactus")
public class MainContactUsActivity extends BaseBlueTitleActivity {
    private HelpActivityContactUsBinding binding;
    private OnClickListener mOnClickListener;

    static {
        C.i(167772178);
    }

    public void init() {
    }

    protected native void onCreate(Bundle bundle);

    protected void onResume() {
    }

    protected void onStop() {
    }
}