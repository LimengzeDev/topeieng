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
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;
import com.tpln.question.widget.ExamTestViewPager;
import com.tpln.question.widget.ExamVDHLayout;
import com.tpln.view.widget.iv.round.RoundImageView;

public abstract class LayoutChoiceWithHeadingViewBinding extends ViewDataBinding {
    @NonNull
    public final RoundImageView attachImg;
    @NonNull
    public final ImageView audioImg;
    @NonNull
    public final LinearLayout contentLayout;
    @NonNull
    public final RelativeLayout dragBottomLayout;
    @NonNull
    public final View dragView;
    @NonNull
    public final TextView headingTv;
    @NonNull
    public final ExamTestViewPager pager;
    @NonNull
    public final TextView questionChoiceStemTvPlaceholder;
    @NonNull
    public final RoundImageView rivHeading;
    @NonNull
    public final RelativeLayout rlExamTitle;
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
    public final View vEmpty;
    @NonNull
    public final ExamVDHLayout vdLayout;
    @NonNull
    public final ImageView writeImg;

    protected LayoutChoiceWithHeadingViewBinding(Object obj, View view, int i, RoundImageView roundImageView, ImageView imageView, LinearLayout linearLayout, RelativeLayout relativeLayout, View view2, TextView textView, ExamTestViewPager examTestViewPager, TextView textView2, RoundImageView roundImageView2, RelativeLayout relativeLayout2, ScrollView scrollView, TextView textView3, RelativeLayout relativeLayout3, TextView textView4, HorizontalScrollView horizontalScrollView, LinearLayout linearLayout2, View view3, ExamVDHLayout examVDHLayout, ImageView imageView2) {
        super(obj, view, i);
        this.attachImg = roundImageView;
        this.audioImg = imageView;
        this.contentLayout = linearLayout;
        this.dragBottomLayout = relativeLayout;
        this.dragView = view2;
        this.headingTv = textView;
        this.pager = examTestViewPager;
        this.questionChoiceStemTvPlaceholder = textView2;
        this.rivHeading = roundImageView2;
        this.rlExamTitle = relativeLayout2;
        this.scroll = scrollView;
        this.stemTv = textView3;
        this.subLayout = relativeLayout3;
        this.submitTv = textView4;
        this.tabScroll = horizontalScrollView;
        this.tabsLayout = linearLayout2;
        this.vEmpty = view3;
        this.vdLayout = examVDHLayout;
        this.writeImg = imageView2;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (LayoutChoiceWithHeadingViewBinding) ViewDataBinding.bind(obj, view, R.layout.layout_choice_with_heading_view);
    }

    @NonNull
    public static LayoutChoiceWithHeadingViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static LayoutChoiceWithHeadingViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (LayoutChoiceWithHeadingViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_choice_with_heading_view, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static LayoutChoiceWithHeadingViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (LayoutChoiceWithHeadingViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_choice_with_heading_view, null, false, obj);
    }
}