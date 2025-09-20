package com.tpln.message.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.message.R;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;

public abstract class MsgActivityDetailJinbiBinding extends ViewDataBinding {
    @NonNull
    public final FrameLayout flContent;
    @NonNull
    public final AppCompatImageView ivBack;
    @NonNull
    public final ConstraintLayout relContent;
    @NonNull
    public final RelativeLayout rlTopBar;
    @NonNull
    public final TextView tvGetAllGold;
    @NonNull
    public final TextView tvTitle;
    @NonNull
    public final XRecyclerView xrvRecyclerView;

    protected MsgActivityDetailJinbiBinding(Object obj, View view, int i, FrameLayout frameLayout, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, RelativeLayout relativeLayout, TextView textView, TextView textView2, XRecyclerView xRecyclerView) {
        super(obj, view, i);
        this.flContent = frameLayout;
        this.ivBack = appCompatImageView;
        this.relContent = constraintLayout;
        this.rlTopBar = relativeLayout;
        this.tvGetAllGold = textView;
        this.tvTitle = textView2;
        this.xrvRecyclerView = xRecyclerView;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (MsgActivityDetailJinbiBinding) ViewDataBinding.bind(obj, view, R.layout.msg_activity_detail_jinbi);
    }

    @NonNull
    public static MsgActivityDetailJinbiBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static MsgActivityDetailJinbiBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (MsgActivityDetailJinbiBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_activity_detail_jinbi, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static MsgActivityDetailJinbiBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (MsgActivityDetailJinbiBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_activity_detail_jinbi, null, false, obj);
    }
}