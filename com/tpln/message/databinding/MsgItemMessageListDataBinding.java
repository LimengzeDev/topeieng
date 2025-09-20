package com.tpln.message.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.message.R;
import com.tpln.message.model.MainMesssageData;
import com.tpln.view.widget.iv.round.RoundImageView;

public abstract class MsgItemMessageListDataBinding extends ViewDataBinding {
    @NonNull
    public final RoundImageView ivCover;
    @NonNull
    public final AppCompatImageView ivIsread;
    @NonNull
    public final LinearLayout llItemContent;
    @Bindable
    protected MainMesssageData mMessage;
    @Bindable
    protected String mTime;
    @NonNull
    public final RelativeLayout relConverContent;
    @NonNull
    public final TextView tvContentSimple;
    @NonNull
    public final TextView tvMask;
    @NonNull
    public final TextView tvTitle;

    protected MsgItemMessageListDataBinding(Object obj, View view, int i, RoundImageView roundImageView, AppCompatImageView appCompatImageView, LinearLayout linearLayout, RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.ivCover = roundImageView;
        this.ivIsread = appCompatImageView;
        this.llItemContent = linearLayout;
        this.relConverContent = relativeLayout;
        this.tvContentSimple = textView;
        this.tvMask = textView2;
        this.tvTitle = textView3;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (MsgItemMessageListDataBinding) ViewDataBinding.bind(obj, view, R.layout.msg_item_message_list_data);
    }

    @NonNull
    public static MsgItemMessageListDataBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static MsgItemMessageListDataBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (MsgItemMessageListDataBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_item_message_list_data, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static MsgItemMessageListDataBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (MsgItemMessageListDataBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_item_message_list_data, null, false, obj);
    }

    @Nullable
    public MainMesssageData getMessage() {
        return this.mMessage;
    }

    @Nullable
    public String getTime() {
        return this.mTime;
    }

    public abstract void setMessage(@Nullable MainMesssageData mainMesssageData);

    public abstract void setTime(@Nullable String str);
}