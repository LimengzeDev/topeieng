package com.tpln.smartpush.ui.repository;

import com.tpln.network.entity.Result;
import com.tpln.smartpush.ui.api.SmartPushService;
import com.tpln.smartpush.ui.base.SmartPushBaseRepository;
import com.tpln.smartpush.ui.bean.PushResultBean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\f\u001a\u00020\rH@ø\u0001\u0000¢\u0006\u0002\u0010\u000e\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/tpln/smartpush/ui/repository/PushRepository;", "Lcom/tpln/smartpush/ui/base/SmartPushBaseRepository;", "Lcom/tpln/smartpush/ui/api/SmartPushService;", "()V", "getPushResult", "Lcom/tpln/network/entity/Result;", "Lcom/tpln/smartpush/ui/bean/PushResultBean;", "requestBody", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecommendAudioVisualInfo", "", "studentId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "smartPush_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: PushRepository.kt */
public final class PushRepository extends SmartPushBaseRepository<SmartPushService> {
    @Nullable
    public final Object getPushResult(@NotNull RequestBody requestBody, @NotNull Continuation<? super Result<PushResultBean>> continuation) {
        return null;
    }

    @Nullable
    public final Object getRecommendAudioVisualInfo(long j, @NotNull Continuation<? super Result<Integer>> continuation) {
        return null;
    }
}