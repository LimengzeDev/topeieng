package com.tpln.classword.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.R;

public abstract class ItemListHomeworkNewBinding extends ViewDataBinding {
    @NonNull
    public final ImageView ivHomeworkArrow;
    @Bindable
    protected OnClickListener mListener;
    @NonNull
    public final ConstraintLayout relCoverContent;
    @NonNull
    public final ConstraintLayout relCoverTask;
    @NonNull
    public final TextView tvCompletePercent;
    @NonNull
    public final TextView tvContent;
    @NonNull
    public final TextView tvEndTime;
    @NonNull
    public final TextView tvFinish;
    @NonNull
    public final TextView tvLessonType;
    @NonNull
    public final TextView tvStudyMode;
    @NonNull
    public final TextView tvTaskType;
    @NonNull
    public final TextView tvTime;

    protected ItemListHomeworkNewBinding(Object obj, View view, int i, ImageView imageView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8) {
        super(obj, view, i);
        this.ivHomeworkArrow = imageView;
        this.relCoverContent = constraintLayout;
        this.relCoverTask = constraintLayout2;
        this.tvCompletePercent = textView;
        this.tvContent = textView2;
        this.tvEndTime = textView3;
        this.tvFinish = textView4;
        this.tvLessonType = textView5;
        this.tvStudyMode = textView6;
        this.tvTaskType = textView7;
        this.tvTime = textView8;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemListHomeworkNewBinding) ViewDataBinding.bind(obj, view, R.layout.item_list_homework_new);
    }

    @NonNull
    public static ItemListHomeworkNewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static ItemListHomeworkNewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemListHomeworkNewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_list_homework_new, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static ItemListHomeworkNewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemListHomeworkNewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_list_homework_new, null, false, obj);
    }

    @Nullable
    public OnClickListener getListener() {
        return this.mListener;
    }

    public abstract void setListener(@Nullable OnClickListener onClickListener);
}