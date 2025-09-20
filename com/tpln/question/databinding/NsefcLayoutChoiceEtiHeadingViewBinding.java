package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;
import com.tpln.question.widget.ExamVDHLayout;
import com.tpln.view.widget.iv.round.RoundImageView;

public abstract class NsefcLayoutChoiceEtiHeadingViewBinding extends ViewDataBinding {
    @NonNull
    public final RoundImageView attachImg;
    @NonNull
    public final ImageView audioImg;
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
    public final ViewPager2 pager;
    @NonNull
    public final ScrollView scroll;
    @NonNull
    public final TextView stemTv;
    @NonNull
    public final RelativeLayout subLayout;
    @NonNull
    public final TextView submitTv;
    @NonNull
    public final HorizontalScrollView tabScroll;
    @NonNull
    public final LinearLayout tabsLayout;
    @NonNull
    public final ExamVDHLayout vdLayout;
    @NonNull
    public final ImageView writeImg;

    protected NsefcLayoutChoiceEtiHeadingViewBinding(Object obj, View view, int i, RoundImageView roundImageView, ImageView imageView, RelativeLayout relativeLayout, LinearLayout linearLayout, RelativeLayout relativeLayout2, View view2, TextView textView, ViewPager2 viewPager2, ScrollView scrollView, TextView textView2, RelativeLayout relativeLayout3, TextView textView3, HorizontalScrollView horizontalScrollView, LinearLayout linearLayout2, ExamVDHLayout examVDHLayout, ImageView imageView2) {
        super(obj, view, i);
        this.attachImg = roundImageView;
        this.audioImg = imageView;
        this.barLayout = relativeLayout;
        this.contentLayout = linearLayout;
        this.dragBottomLayout = relativeLayout2;
        this.dragView = view2;
        this.headingTv = textView;
        this.pager = viewPager2;
        this.scroll = scrollView;
        this.stemTv = textView2;
        this.subLayout = relativeLayout3;
        this.submitTv = textView3;
        this.tabScroll = horizontalScrollView;
        this.tabsLayout = linearLayout2;
        this.vdLayout = examVDHLayout;
        this.writeImg = imageView2;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (NsefcLayoutChoiceEtiHeadingViewBinding) ViewDataBinding.bind(obj, view, R.layout.nsefc_layout_choice_eti_heading_view);
    }

    @NonNull
    public static NsefcLayoutChoiceEtiHeadingViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static NsefcLayoutChoiceEtiHeadingViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (NsefcLayoutChoiceEtiHeadingViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_layout_choice_eti_heading_view, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static NsefcLayoutChoiceEtiHeadingViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (NsefcLayoutChoiceEtiHeadingViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_layout_choice_eti_heading_view, null, false, obj);
    }
}