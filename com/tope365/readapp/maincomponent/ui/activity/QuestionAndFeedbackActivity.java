package com.tope365.readapp.maincomponent.ui.activity;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;

@Route(name = "视频纠错", path = "/maincomponent/questionandfeedback")
public class QuestionAndFeedbackActivity extends BaseMvcActivity implements OnClickListener {
    private EditText mEditText;
    private int mIntFour;
    private int mIntOne;
    private int mIntThree;
    private int mIntTwo;
    private ImageView mIvFour;
    private ImageView mIvOne;
    private ImageView mIvQuestionInput;
    private ImageView mIvQuestionSelect;
    private ImageView mIvThree;
    private ImageView mIvTwo;
    private String mOralId;
    private int mQuestionType;
    private String mStringContent;
    private TextView mTvLength;
    private TextView mTvTitle;
    private RelativeLayout reQuestionBg;
    private TextView txt1;

    public boolean getBoolean(int i) {
        return false;
    }

    public int getQuestionType() {
        return 0;
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    @SensorsDataInstrumented
    public void onClick(View view) {
    }

    public <E> void onSuccess(int i, String str, E e) {
    }

    public void onfail(int i, String str) {
    }

    public void reflash() {
    }

    public boolean setHasWL() {
        return false;
    }

    public void setIvDefault(ImageView... imageViewArr) {
    }

    public String setTag() {
        return null;
    }

    public int setXMLView() {
        return 0;
    }

    public void switchIv(ImageView imageView, int i) {
    }

    public void switchIv(ImageView imageView, boolean z) {
    }
}