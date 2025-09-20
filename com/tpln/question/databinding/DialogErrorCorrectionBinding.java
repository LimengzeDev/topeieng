package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;

public abstract class DialogErrorCorrectionBinding extends ViewDataBinding {
    @NonNull
    public final LinearLayout dialogErrorCorrectionLlAdd;
    @NonNull
    public final LinearLayout dialogErrorCorrectionLlWithdraw;
    @NonNull
    public final RelativeLayout dialogErrorCorrectionRlBody;
    @NonNull
    public final RelativeLayout dialogErrorCorrectionRlMarginTop;
    @NonNull
    public final TextView dialogErrorCorrectionTvAdd;
    @NonNull
    public final TextView dialogErrorCorrectionTvDelete;
    @NonNull
    public final TextView dialogErrorCorrectionTvUpdate;
    @NonNull
    public final TextView dialogErrorCorrectionTvWithdraw;

    protected DialogErrorCorrectionBinding(Object obj, View view, int i, LinearLayout linearLayout, LinearLayout linearLayout2, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.dialogErrorCorrectionLlAdd = linearLayout;
        this.dialogErrorCorrectionLlWithdraw = linearLayout2;
        this.dialogErrorCorrectionRlBody = relativeLayout;
        this.dialogErrorCorrectionRlMarginTop = relativeLayout2;
        this.dialogErrorCorrectionTvAdd = textView;
        this.dialogErrorCorrectionTvDelete = textView2;
        this.dialogErrorCorrectionTvUpdate = textView3;
        this.dialogErrorCorrectionTvWithdraw = textView4;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (DialogErrorCorrectionBinding) ViewDataBinding.bind(obj, view, R.layout.dialog_error_correction);
    }

    @NonNull
    public static DialogErrorCorrectionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static DialogErrorCorrectionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (DialogErrorCorrectionBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.dialog_error_correction, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static DialogErrorCorrectionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (DialogErrorCorrectionBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.dialog_error_correction, null, false, obj);
    }
}