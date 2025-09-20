package com.tpln.message.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/tpln/message/model/MsgTypeModel;", "Ljava/io/Serializable;", "systemMessage", "", "goldMessage", "activityMessage", "(III)V", "getActivityMessage", "()I", "setActivityMessage", "(I)V", "getGoldMessage", "setGoldMessage", "getSystemMessage", "setSystemMessage", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "enmessage_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: MsgTypeModel.kt */
public final class MsgTypeModel implements Serializable {
    private int activityMessage;
    private int goldMessage;
    private int systemMessage;

    public MsgTypeModel(int i, int i2, int i3) {
    }

    public /* synthetic */ MsgTypeModel(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
    }

    public final String component1() {
        return null;
    }

    public final int component2() {
        return 0;
    }

    public final String component3() {
        return null;
    }

    @NotNull
    public final MsgTypeModel copy(int i, int i2, int i3) {
        return null;
    }

    public boolean equals(@Nullable Object obj) {
        return false;
    }

    public final int getActivityMessage() {
        return 0;
    }

    public final int getGoldMessage() {
        return 0;
    }

    public final int getSystemMessage() {
        return 0;
    }

    public int hashCode() {
        return 0;
    }

    public final void setActivityMessage(int i) {
    }

    public final void setGoldMessage(int i) {
    }

    public final void setSystemMessage(int i) {
    }

    @NotNull
    public String toString() {
        return null;
    }
}