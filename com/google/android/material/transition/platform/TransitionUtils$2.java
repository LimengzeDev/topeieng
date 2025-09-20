package com.google.android.material.transition.platform;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.transition.platform.TransitionUtils.CornerSizeBinaryOperator;
import com.tpln.view.adapter.adapterHelper.animation.AlphaInAnimation;

class TransitionUtils$2 implements CornerSizeBinaryOperator {
    final /* synthetic */ RectF val$endBounds;
    final /* synthetic */ float val$endFraction;
    final /* synthetic */ float val$fraction;
    final /* synthetic */ RectF val$startBounds;
    final /* synthetic */ float val$startFraction;

    @NonNull
    public CornerSize apply(@NonNull CornerSize cornerSize, @NonNull CornerSize cornerSize2) {
        return new AlphaInAnimation(TransitionUtils.lerp(cornerSize.getCornerSize(this.val$startBounds), cornerSize2.getCornerSize(this.val$endBounds), this.val$startFraction, this.val$endFraction, this.val$fraction));
    }

    TransitionUtils$2(RectF rectF, RectF rectF2, float f, float f2, float f3) {
        this.val$startBounds = rectF;
        this.val$endBounds = rectF2;
        this.val$startFraction = f;
        this.val$endFraction = f2;
        this.val$fraction = f3;
    }
}