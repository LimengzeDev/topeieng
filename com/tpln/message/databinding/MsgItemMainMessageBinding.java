package com.tpln.message.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.message.R;

public abstract class MsgItemMainMessageBinding extends ViewDataBinding {
    @NonNull
    public final AppCompatImageView ivIcon;
    @NonNull
    public final AppCompatImageView ivNext;
    @NonNull
    public final View line;
    @NonNull
    public final LinearLayout llItemContent;
    @NonNull
    public final TextView readNum;
    @NonNull
    public final FrameLayout relReadNum;
    @NonNull
    public final TextView tvTitle;

    protected MsgItemMainMessageBinding(Object obj, View view, int i, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, View view2, LinearLayout linearLayout, TextView textView, FrameLayout frameLayout, TextView textView2) {
        super(obj, view, i);
        this.ivIcon = appCompatImageView;
        this.ivNext = appCompatImageView2;
        this.line = view2;
        this.llItemContent = linearLayout;
        this.readNum = textView;
        this.relReadNum = frameLayout;
        this.tvTitle = textView2;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (MsgItemMainMessageBinding) ViewDataBinding.bind(obj, view, R.layout.msg_item_main_message);
    }

    @NonNull
    public static MsgItemMainMessageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static MsgItemMainMessageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (MsgItemMainMessageBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_item_main_message, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static MsgItemMainMessageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (MsgItemMainMessageBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_item_main_message, null, false, obj);
    }
}