package com.tpln.classword.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.classword.R;

public abstract class StuTaskActivityDetailBinding extends ViewDataBinding {
    @NonNull
    public final ImageView ivLessonType;
    @NonNull
    public final ImageView ivTaskType;
    @NonNull
    public final LinearLayout llStuTaskMode0;
    @NonNull
    public final LinearLayout llStuTaskMode1;
    @NonNull
    public final RecyclerView recyclerView;
    @NonNull
    public final RelativeLayout relContent;
    @NonNull
    public final TextView tvEndTime;
    @NonNull
    public final TextView tvLessonType;
    @NonNull
    public final TextView tvTaskType;

    protected StuTaskActivityDetailBinding(Object obj, View view, int i, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, LinearLayout linearLayout2, RecyclerView recyclerView, RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.ivLessonType = imageView;
        this.ivTaskType = imageView2;
        this.llStuTaskMode0 = linearLayout;
        this.llStuTaskMode1 = linearLayout2;
        this.recyclerView = recyclerView;
        this.relContent = relativeLayout;
        this.tvEndTime = textView;
        this.tvLessonType = textView2;
        this.tvTaskType = textView3;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (StuTaskActivityDetailBinding) ViewDataBinding.bind(obj, view, R.layout.stu_task_activity_detail);
    }

    @NonNull
    public static StuTaskActivityDetailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static StuTaskActivityDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (StuTaskActivityDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.stu_task_activity_detail, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static StuTaskActivityDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (StuTaskActivityDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.stu_task_activity_detail, null, false, obj);
    }
}