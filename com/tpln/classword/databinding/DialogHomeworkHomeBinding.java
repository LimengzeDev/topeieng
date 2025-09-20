package com.tpln.classword.databinding;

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
import com.tpln.classword.R;
import com.tpln.classwork.grindears.MaxLimitRecyclerView;

public abstract class DialogHomeworkHomeBinding extends ViewDataBinding {
    @NonNull
    public final ImageView ivCloseDialogHomework;
    @NonNull
    public final ImageView ivIHead;
    @NonNull
    public final ImageView ivWork;
    @NonNull
    public final LinearLayout llContent;
    @NonNull
    public final LinearLayout llInner;
    @NonNull
    public final MaxLimitRecyclerView rvHomework;
    @NonNull
    public final TextView tvTitleTotal;

    protected DialogHomeworkHomeBinding(Object obj, View view, int i, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, LinearLayout linearLayout2, MaxLimitRecyclerView maxLimitRecyclerView, TextView textView) {
        super(obj, view, i);
        this.ivCloseDialogHomework = imageView;
        this.ivIHead = imageView2;
        this.ivWork = imageView3;
        this.llContent = linearLayout;
        this.llInner = linearLayout2;
        this.rvHomework = maxLimitRecyclerView;
        this.tvTitleTotal = textView;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (DialogHomeworkHomeBinding) ViewDataBinding.bind(obj, view, R.layout.dialog_homework_home);
    }

    @NonNull
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (DialogHomeworkHomeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.dialog_homework_home, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (DialogHomeworkHomeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.dialog_homework_home, null, false, obj);
    }
}