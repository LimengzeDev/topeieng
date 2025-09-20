package com.tpln.habitclock.activity;

import android.view.KeyEvent;
import com.tpln.habitclock.databinding.ActivityHabitGuideBinding;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/tpln/habitclock/activity/HabitGuideActivity;", "Lcom/tpln/habitclock/activity/HabitClockBaseActivity;", "Lcom/tpln/habitclock/databinding/ActivityHabitGuideBinding;", "()V", "mCurrentPosition", "", "bindAction", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initData", "initObserve", "initView", "onKeyDown", "", "keyCode", "event", "Landroid/view/KeyEvent;", "habitclock_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: HabitGuideActivity.kt */
public final class HabitGuideActivity extends HabitClockBaseActivity<ActivityHabitGuideBinding> {
    private int mCurrentPosition;

    public static final /* synthetic */ void access$setMCurrentPosition$p(HabitGuideActivity habitGuideActivity, int i) {
    }

    public void bindAction() {
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return true;
    }
}