package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;
import com.tpln.question.mba.widget.MbaWidgetDirectionsView;
import com.tpln.question.widget.ExamTestViewPager;
import com.tpln.question.widget.ExamVDHLayout;
import com.tpln.question.widget.font.TimesFontTextView;
import com.tpln.view.widget.iv.round.RoundImageView;

public abstract class LayoutMbaChoiceWithHeadingViewBinding extends ViewDataBinding {
    @NonNull
    public final RoundImageView attachImg;
    @NonNull
    public final ConstraintLayout clTabTitle;
    @NonNull
    public final LinearLayout contentLayout;
    @NonNull
    public final RelativeLayout dragBottomLayout;
    @NonNull
    public final View dragView;
    @NonNull
    public final ExamTestViewPager pager;
    @NonNull
    public final TextView questionChoiceStemTvPlaceholder;
    @NonNull
    public final ScrollView scroll;
    @NonNull
    public final TimesFontTextView stemTv;
    @NonNull
    public final RelativeLayout subLayout;
    @NonNull
    public final TextView submitTv;
    @NonNull
    public final HorizontalScrollView tabScroll;
    @NonNull
    public final LinearLayout tabsLayout;
    @NonNull
    public final TextView tvExamType;
    @NonNull
    public final TextView tvTotalExamNumber;
    @NonNull
    public final View vEmpty;
    @NonNull
    public final ExamVDHLayout vdLayout;
    @NonNull
    public final MbaWidgetDirectionsView widgetDirectionsView;

    protected LayoutMbaChoiceWithHeadingViewBinding(Object obj, View view, int i, RoundImageView roundImageView, ConstraintLayout constraintLayout, LinearLayout linearLayout, RelativeLayout relativeLayout, View view2, ExamTestViewPager examTestViewPager, TextView textView, ScrollView scrollView, TimesFontTextView timesFontTextView, RelativeLayout relativeLayout2, TextView textView2, HorizontalScrollView horizontalScrollView, LinearLayout linearLayout2, TextView textView3, TextView textView4, View view3, ExamVDHLayout examVDHLayout, MbaWidgetDirectionsView mbaWidgetDirectionsView) {
        super(obj, view, i);
        this.attachImg = roundImageView;
        this.clTabTitle = constraintLayout;
        this.contentLayout = linearLayout;
        this.dragBottomLayout = relativeLayout;
        this.dragView = view2;
        this.pager = examTestViewPager;
        this.questionChoiceStemTvPlaceholder = textView;
        this.scroll = scrollView;
        this.stemTv = timesFontTextView;
        this.subLayout = relativeLayout2;
        this.submitTv = textView2;
        this.tabScroll = horizontalScrollView;
        this.tabsLayout = linearLayout2;
        this.tvExamType = textView3;
        this.tvTotalExamNumber = textView4;
        this.vEmpty = view3;
        this.vdLayout = examVDHLayout;
        this.widgetDirectionsView = mbaWidgetDirectionsView;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (LayoutMbaChoiceWithHeadingViewBinding) ViewDataBinding.bind(obj, view, R.layout.layout_mba_choice_with_heading_view);
    }

    @NonNull
    public static LayoutMbaChoiceWithHeadingViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static LayoutMbaChoiceWithHeadingViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (LayoutMbaChoiceWithHeadingViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_mba_choice_with_heading_view, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static LayoutMbaChoiceWithHeadingViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (LayoutMbaChoiceWithHeadingViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_mba_choice_with_heading_view, null, false, obj);
    }
}