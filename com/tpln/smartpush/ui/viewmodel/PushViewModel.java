package com.tpln.smartpush.ui.viewmodel;

import androidx.lifecycle.LiveData;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.smartpush.ui.bean.PushResultBean;
import com.tpln.smartpush.ui.repository.PushRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ6\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nJ\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012J\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00130\u0012J\u000e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/tpln/smartpush/ui/viewmodel/PushViewModel;", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "pushRepository", "Lcom/tpln/smartpush/ui/repository/PushRepository;", "(Lcom/tpln/smartpush/ui/repository/PushRepository;)V", "countPlusOne", "", "studentId", "", "module_type", "", "age", "getPushResult", "isPass", "time_long", "", "clickJump", "getPushResultCache", "Landroidx/lifecycle/LiveData;", "Lcom/tpln/network/entity/Result;", "Lcom/tpln/smartpush/ui/bean/PushResultBean;", "getRecommendAVInfoCache", "getRecommendAudioVisualInfo", "Companion", "smartPush_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: PushViewModel.kt */
public final class PushViewModel extends BaseViewModel {
    @NotNull
    public static final String COUNT_PLUS_ONE = "count_plus_one";
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    @NotNull
    public static final String GET_AUDIO_VISUAL_INFO = "get_audio_visual_info";
    @NotNull
    public static final String GET_PUSH_RESULT = "get_push_result";
    @NotNull
    private final PushRepository pushRepository;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/tpln/smartpush/ui/viewmodel/PushViewModel$Companion;", "", "()V", "COUNT_PLUS_ONE", "", "GET_AUDIO_VISUAL_INFO", "GET_PUSH_RESULT", "smartPush_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: PushViewModel.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public PushViewModel(@NotNull PushRepository pushRepository) {
    }

    public /* synthetic */ PushViewModel(PushRepository pushRepository, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }

    public final void countPlusOne(@NotNull String str, int i, int i2) {
    }

    public final void getPushResult(@NotNull String str, int i, int i2, long j, int i3, int i4) {
    }

    @NotNull
    public final LiveData<Result<PushResultBean>> getPushResultCache() {
        return null;
    }

    @NotNull
    public final LiveData<Result<Integer>> getRecommendAVInfoCache() {
        return null;
    }

    public final void getRecommendAudioVisualInfo(long j) {
    }
}