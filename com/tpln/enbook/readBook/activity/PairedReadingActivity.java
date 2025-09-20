package com.tpln.enbook.readBook.activity;

import com.tpln.enbook.databinding.EnbookActivityPairedReadingBinding;
import com.tpln.enbook.readBook.fragment.PairedReadingFragment;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u001aH\u0016J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020#H\u0016J\b\u0010%\u001a\u00020#H\u0016J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020#H\u0016J\b\u0010+\u001a\u00020#H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u001aX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006,"}, d2 = {"Lcom/tpln/enbook/readBook/activity/PairedReadingActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/enbook/databinding/EnbookActivityPairedReadingBinding;", "()V", "mBookId", "", "getMBookId", "()Ljava/lang/String;", "setMBookId", "(Ljava/lang/String;)V", "mGuideVideoFragment", "Lcom/tpln/enbook/readBook/fragment/PairedReadingFragment;", "getMGuideVideoFragment", "()Lcom/tpln/enbook/readBook/fragment/PairedReadingFragment;", "setMGuideVideoFragment", "(Lcom/tpln/enbook/readBook/fragment/PairedReadingFragment;)V", "mPairedVideoId", "getMPairedVideoId", "setMPairedVideoId", "mPairedVideoName", "getMPairedVideoName", "setMPairedVideoName", "mPlayDomainInternation", "getMPlayDomainInternation", "setMPlayDomainInternation", "mStudentLevel", "", "getMStudentLevel", "()I", "setMStudentLevel", "(I)V", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initData", "", "initObserve", "initView", "isKeepScreenOn", "", "keepScreenOnSpaceTime", "", "onBackPressed", "showGuideVideoFragment", "enbook_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: PairedReadingActivity.kt */
public final class PairedReadingActivity extends UiStateActivity<EnbookActivityPairedReadingBinding> {
    @NotNull
    private String mBookId;
    @Nullable
    private PairedReadingFragment mGuideVideoFragment;
    @NotNull
    private String mPairedVideoId;
    @NotNull
    private String mPairedVideoName;
    @NotNull
    private String mPlayDomainInternation;
    private int mStudentLevel;

    private final void showGuideVideoFragment() {
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @NotNull
    public final String getMBookId() {
        return null;
    }

    @Nullable
    public final PairedReadingFragment getMGuideVideoFragment() {
        return null;
    }

    @NotNull
    public final String getMPairedVideoId() {
        return null;
    }

    @NotNull
    public final String getMPairedVideoName() {
        return null;
    }

    @NotNull
    public final String getMPlayDomainInternation() {
        return null;
    }

    public final int getMStudentLevel() {
        return 0;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public boolean isKeepScreenOn() {
        return true;
    }

    public long keepScreenOnSpaceTime() {
        return 0;
    }

    public void onBackPressed() {
    }

    public final void setMBookId(@NotNull String str) {
    }

    public final void setMGuideVideoFragment(@Nullable PairedReadingFragment pairedReadingFragment) {
    }

    public final void setMPairedVideoId(@NotNull String str) {
    }

    public final void setMPairedVideoName(@NotNull String str) {
    }

    public final void setMPlayDomainInternation(@NotNull String str) {
    }

    public final void setMStudentLevel(int i) {
    }
}