package com.tpln.classword.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.R;

public abstract class ItemDetailListHomeworkBinding extends ViewDataBinding {
    @NonNull
    public final Group groupFinish;
    @NonNull
    public final ImageView ivCompleteArrow;
    @NonNull
    public final ImageView ivCompleteTo;
    @NonNull
    public final LinearLayout llNum;
    @Bindable
    protected OnClickListener mListener;
    @NonNull
    public final ConstraintLayout relContentTask;
    @NonNull
    public final TextView tvCompletePercent;
    @NonNull
    public final TextView tvGoTest;
    @NonNull
    public final TextView tvLookDuration;
    @NonNull
    public final TextView tvLookDurationTitle;
    @NonNull
    public final TextView tvRightRate;
    @NonNull
    public final TextView tvSentencesNum;
    @NonNull
    public final TextView tvStuTaskFinish;
    @NonNull
    public final TextView tvStuTaskTimeCount;
    @NonNull
    public final TextView tvStuVideoTimeCount;
    @NonNull
    public final TextView tvTitle;
    @NonNull
    public final TextView tvVideoDurationTitle;
    @NonNull
    public final TextView tvWordsNum;

    protected ItemDetailListHomeworkBinding(Object obj, View view, int i, Group group, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12) {
        super(obj, view, i);
        this.groupFinish = group;
        this.ivCompleteArrow = imageView;
        this.ivCompleteTo = imageView2;
        this.llNum = linearLayout;
        this.relContentTask = constraintLayout;
        this.tvCompletePercent = textView;
        this.tvGoTest = textView2;
        this.tvLookDuration = textView3;
        this.tvLookDurationTitle = textView4;
        this.tvRightRate = textView5;
        this.tvSentencesNum = textView6;
        this.tvStuTaskFinish = textView7;
        this.tvStuTaskTimeCount = textView8;
        this.tvStuVideoTimeCount = textView9;
        this.tvTitle = textView10;
        this.tvVideoDurationTitle = textView11;
        this.tvWordsNum = textView12;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemDetailListHomeworkBinding) ViewDataBinding.bind(obj, view, R.layout.item_detail_list_homework);
    }

    @NonNull
    public static ItemDetailListHomeworkBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static ItemDetailListHomeworkBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemDetailListHomeworkBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_detail_list_homework, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static ItemDetailListHomeworkBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemDetailListHomeworkBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_detail_list_homework, null, false, obj);
    }

    @Nullable
    public OnClickListener getListener() {
        return this.mListener;
    }

    public abstract void setListener(@Nullable OnClickListener onClickListener);
}