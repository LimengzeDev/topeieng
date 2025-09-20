package com.tpln.message.repository;

import com.tpln.message.api.MessageRequestService;
import com.tpln.message.model.MainMesssageData;
import com.tpln.message.model.MsgTypeModel;
import com.tpln.mvvm.repo.BaseRepository;
import com.tpln.network.entity.Result;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH@ø\u0001\u0000¢\u0006\u0002\u0010\tJ%\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00052\u0006\u0010\u0007\u001a\u00020\bH@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005H@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J%\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000b0\u00052\u0006\u0010\u0007\u001a\u00020\bH@ø\u0001\u0000¢\u0006\u0002\u0010\tJ%\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000b0\u00052\u0006\u0010\u0007\u001a\u00020\bH@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0005H@ø\u0001\u0000¢\u0006\u0002\u0010\u0010\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Lcom/tpln/message/repository/MessageRepository;", "Lcom/tpln/mvvm/repo/BaseRepository;", "Lcom/tpln/message/api/MessageRequestService;", "()V", "getMaskRead", "Lcom/tpln/network/entity/Result;", "", "requestBody", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMsgList", "", "Lcom/tpln/message/model/MainMesssageData;", "goldReceive", "listUnreadCount", "Lcom/tpln/message/model/MsgTypeModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestAllGold", "requestGoldMsgList", "Lcom/tpln/message/model/NameValuePairs;", "requestGoldV2MsgList", "unreceivedGoldSum", "", "enmessage_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: MessageRepository.kt */
public final class MessageRepository extends BaseRepository<MessageRequestService> {
    @Nullable
    public final Object getMaskRead(@NotNull RequestBody requestBody, @NotNull Continuation<? super Result<Unit>> continuation) {
        return null;
    }

    @Nullable
    public final Object getMsgList(@NotNull RequestBody requestBody, @NotNull Continuation<? super Result<? extends List<MainMesssageData>>> continuation) {
        return null;
    }

    @Nullable
    public final Object goldReceive(@NotNull RequestBody requestBody, @NotNull Continuation<? super Result<Unit>> continuation) {
        return null;
    }

    @Nullable
    public final Object listUnreadCount(@NotNull Continuation<? super Result<MsgTypeModel>> continuation) {
        return null;
    }

    @Nullable
    public final Object requestAllGold(@NotNull Continuation<? super Result<Unit>> continuation) {
        return null;
    }

    public final Object requestGoldMsgList(RequestBody requestBody, Continuation continuation) {
        return null;
    }

    public final Object requestGoldV2MsgList(RequestBody requestBody, Continuation continuation) {
        return null;
    }

    public final Object unreceivedGoldSum(Continuation continuation) {
        return null;
    }
}