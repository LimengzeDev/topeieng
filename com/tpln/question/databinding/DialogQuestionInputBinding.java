package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;
import com.tpln.question.view.errorCorrection.weight.ErrorCorrectionEditText;

public abstract class DialogQuestionInputBinding extends ViewDataBinding {
    @NonNull
    public final ErrorCorrectionEditText dialogQuestionInputEtDes;
    @NonNull
    public final ImageView dialogQuestionInputIvClose;
    @NonNull
    public final ImageView dialogQuestionInputIvTips;
    @NonNull
    public final LinearLayout dialogQuestionInputLlContent;
    @NonNull
    public final TextView dialogQuestionInputTvCancel;
    @NonNull
    public final TextView dialogQuestionInputTvSure;
    @NonNull
    public final TextView dialogQuestionInputTvTitle;

    protected DialogQuestionInputBinding(Object obj, View view, int i, ErrorCorrectionEditText errorCorrectionEditText, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.dialogQuestionInputEtDes = errorCorrectionEditText;
        this.dialogQuestionInputIvClose = imageView;
        this.dialogQuestionInputIvTips = imageView2;
        this.dialogQuestionInputLlContent = linearLayout;
        this.dialogQuestionInputTvCancel = textView;
        this.dialogQuestionInputTvSure = textView2;
        this.dialogQuestionInputTvTitle = textView3;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (DialogQuestionInputBinding) ViewDataBinding.bind(obj, view, R.layout.dialog_question_input);
    }

    @NonNull
    public static DialogQuestionInputBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static DialogQuestionInputBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (DialogQuestionInputBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.dialog_question_input, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static DialogQuestionInputBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (DialogQuestionInputBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.dialog_question_input, null, false, obj);
    }
}