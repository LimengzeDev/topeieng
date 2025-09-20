package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;
import com.tpln.question.widget.ExamVDHLayout;
import com.tpln.view.widget.EditTextWithSouGouInput;
import com.tpln.view.widget.iv.round.RoundImageView;

public abstract class LayoutWriteViewBinding extends ViewDataBinding {
    @NonNull
    public final RoundImageView attachImg;
    @NonNull
    public final RelativeLayout barLayout;
    @NonNull
    public final LinearLayout contentLayout;
    @NonNull
    public final RelativeLayout dragBottomLayout;
    @NonNull
    public final View dragView;
    @NonNull
    public final TextView headingTv;
    @NonNull
    public final ScrollView scroll;
    @NonNull
    public final TextView stemTv;
    @NonNull
    public final RelativeLayout subLayout;
    @NonNull
    public final TextView submitTv;
    @NonNull
    public final ExamVDHLayout vdLayout;
    @NonNull
    public final EditTextWithSouGouInput writeEdit;
    @NonNull
    public final ImageView writeImg;

    protected LayoutWriteViewBinding(Object obj, View view, int i, RoundImageView roundImageView, RelativeLayout relativeLayout, LinearLayout linearLayout, RelativeLayout relativeLayout2, View view2, TextView textView, ScrollView scrollView, TextView textView2, RelativeLayout relativeLayout3, TextView textView3, ExamVDHLayout examVDHLayout, EditTextWithSouGouInput editTextWithSouGouInput, ImageView imageView) {
        super(obj, view, i);
        this.attachImg = roundImageView;
        this.barLayout = relativeLayout;
        this.contentLayout = linearLayout;
        this.dragBottomLayout = relativeLayout2;
        this.dragView = view2;
        this.headingTv = textView;
        this.scroll = scrollView;
        this.stemTv = textView2;
        this.subLayout = relativeLayout3;
        this.submitTv = textView3;
        this.vdLayout = examVDHLayout;
        this.writeEdit = editTextWithSouGouInput;
        this.writeImg = imageView;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (LayoutWriteViewBinding) ViewDataBinding.bind(obj, view, R.layout.layout_write_view);
    }

    @NonNull
    public static LayoutWriteViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static LayoutWriteViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (LayoutWriteViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_write_view, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static LayoutWriteViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (LayoutWriteViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_write_view, null, false, obj);
    }
}