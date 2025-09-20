package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;
import com.tpln.question.view.drag.DragBottomView;
import com.tpln.question.view.drag.DragContentImageTextView;
import com.tpln.question.widget.ExamVDHLayout;

public abstract class LayoutDragQuestionViewBinding extends ViewDataBinding {
    @NonNull
    public final DragContentImageTextView contentLayout;
    @NonNull
    public final DragBottomView dragBottomLayout;
    @NonNull
    public final NestedScrollView scroll;
    @NonNull
    public final RelativeLayout subLayout;
    @NonNull
    public final TextView submitTv;
    @NonNull
    public final ExamVDHLayout vdLayout;

    protected LayoutDragQuestionViewBinding(Object obj, View view, int i, DragContentImageTextView dragContentImageTextView, DragBottomView dragBottomView, NestedScrollView nestedScrollView, RelativeLayout relativeLayout, TextView textView, ExamVDHLayout examVDHLayout) {
        super(obj, view, i);
        this.contentLayout = dragContentImageTextView;
        this.dragBottomLayout = dragBottomView;
        this.scroll = nestedScrollView;
        this.subLayout = relativeLayout;
        this.submitTv = textView;
        this.vdLayout = examVDHLayout;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (LayoutDragQuestionViewBinding) ViewDataBinding.bind(obj, view, R.layout.layout_drag_question_view);
    }

    @NonNull
    public static LayoutDragQuestionViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static LayoutDragQuestionViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (LayoutDragQuestionViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_drag_question_view, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static LayoutDragQuestionViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (LayoutDragQuestionViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_drag_question_view, null, false, obj);
    }
}