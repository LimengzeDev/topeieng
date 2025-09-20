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

public abstract class LayoutMbaEntochViewBinding extends ViewDataBinding {
    @NonNull
    public final RoundImageView attachImg;
    @NonNull
    public final ImageView audioImg;
    @NonNull
    public final ConstraintLayout clTabTitle;
    @NonNull
    public final LinearLayout contentLayout;
    @NonNull
    public final RelativeLayout dragBottomLayout;
    @NonNull
    public final ExamTestViewPager pager;
    @NonNull
    public final TextView questionChoiceStemTvPlaceholder;
    @NonNull
    public final RoundImageView rivHeading;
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

    protected LayoutMbaEntochViewBinding(Object obj, View view, int i, RoundImageView roundImageView, ImageView imageView, ConstraintLayout constraintLayout, LinearLayout linearLayout, RelativeLayout relativeLayout, ExamTestViewPager examTestViewPager, TextView textView, RoundImageView roundImageView2, ScrollView scrollView, TimesFontTextView timesFontTextView, RelativeLayout relativeLayout2, TextView textView2, HorizontalScrollView horizontalScrollView, LinearLayout linearLayout2, TextView textView3, TextView textView4, View view2, ExamVDHLayout examVDHLayout, MbaWidgetDirectionsView mbaWidgetDirectionsView) {
        super(obj, view, i);
        this.attachImg = roundImageView;
        this.audioImg = imageView;
        this.clTabTitle = constraintLayout;
        this.contentLayout = linearLayout;
        this.dragBottomLayout = relativeLayout;
        this.pager = examTestViewPager;
        this.questionChoiceStemTvPlaceholder = textView;
        this.rivHeading = roundImageView2;
        this.scroll = scrollView;
        this.stemTv = timesFontTextView;
        this.subLayout = relativeLayout2;
        this.submitTv = textView2;
        this.tabScroll = horizontalScrollView;
        this.tabsLayout = linearLayout2;
        this.tvExamType = textView3;
        this.tvTotalExamNumber = textView4;
        this.vEmpty = view2;
        this.vdLayout = examVDHLayout;
        this.widgetDirectionsView = mbaWidgetDirectionsView;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (LayoutMbaEntochViewBinding) ViewDataBinding.bind(obj, view, R.layout.layout_mba_entoch_view);
    }

    @NonNull
    public static LayoutMbaEntochViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static LayoutMbaEntochViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (LayoutMbaEntochViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_mba_entoch_view, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static LayoutMbaEntochViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (LayoutMbaEntochViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_mba_entoch_view, null, false, obj);
    }
}