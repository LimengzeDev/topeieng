package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;
import com.tpln.question.view.nodrag.ImageTextNoScrollView;

public abstract class NsefcAnalysisLayoutBinding extends ViewDataBinding {
    @NonNull
    public final ImageTextNoScrollView itvBottomContext;
    @NonNull
    public final ConstraintLayout llAnswer;
    @NonNull
    public final LinearLayout llInspirations;
    @NonNull
    public final LinearLayout llSilkBag;
    @NonNull
    public final TextView tvAnswerKey;
    @NonNull
    public final TextView tvSilkBag;
    @NonNull
    public final View vAnswerKeyTag;
    @NonNull
    public final View vSilkBagTag;

    protected NsefcAnalysisLayoutBinding(Object obj, View view, int i, ImageTextNoScrollView imageTextNoScrollView, ConstraintLayout constraintLayout, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, View view2, View view3) {
        super(obj, view, i);
        this.itvBottomContext = imageTextNoScrollView;
        this.llAnswer = constraintLayout;
        this.llInspirations = linearLayout;
        this.llSilkBag = linearLayout2;
        this.tvAnswerKey = textView;
        this.tvSilkBag = textView2;
        this.vAnswerKeyTag = view2;
        this.vSilkBagTag = view3;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (NsefcAnalysisLayoutBinding) ViewDataBinding.bind(obj, view, R.layout.nsefc_analysis_layout);
    }

    @NonNull
    public static NsefcAnalysisLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static NsefcAnalysisLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (NsefcAnalysisLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_analysis_layout, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static NsefcAnalysisLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (NsefcAnalysisLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_analysis_layout, null, false, obj);
    }
}