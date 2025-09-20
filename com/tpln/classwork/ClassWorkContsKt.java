package com.tpln.classwork;

import com.tpln.core.storage.TPSKV;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0017\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000f\u001a\n\u0010\u0010\u001a\u00020\u000e*\u00020\u0011\"\u000e\u0010\u0000\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"GET_HOMEWORK_DISMISS", "", "Get_New_HomeWork_1", "HOMEWORK_EAR_TYPE", "HOMEWORK_ETI_TYPE", "HOMEWORK_LIST_EAR_TYPE", "KEY_INTENT_PARAMS", "STU_TASK_DETAIL", "STU_TASK_DETAIL_DESC", "STU_TASK_LIST", "STU_TASK_LIST_DESC", "setClickCloseCurrentDay", "", "close", "", "(Ljava/lang/Boolean;)V", "getClickCloseCurrentDay", "Lcom/tpln/core/storage/TPSKV;", "classwork_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* compiled from: ClassWorkConts.kt */
public final class ClassWorkContsKt {
    @NotNull
    public static final String GET_HOMEWORK_DISMISS = "GET_HOMEWORK_DISMISS";
    @NotNull
    public static final String Get_New_HomeWork_1 = "getNewHomeWork1";
    @NotNull
    public static final String HOMEWORK_EAR_TYPE = "Ear";
    @NotNull
    public static final String HOMEWORK_ETI_TYPE = "ETI";
    @NotNull
    public static final String HOMEWORK_LIST_EAR_TYPE = "磨耳朵";
    @NotNull
    public static final String KEY_INTENT_PARAMS = "key_intent_params";
    @NotNull
    public static final String STU_TASK_DETAIL = "/stu_task/detail";
    @NotNull
    public static final String STU_TASK_DETAIL_DESC = "作业详情";
    @NotNull
    public static final String STU_TASK_LIST = "/stu_task/list";
    @NotNull
    public static final String STU_TASK_LIST_DESC = "作业列表";

    public static final boolean getClickCloseCurrentDay(@NotNull TPSKV tpskv) {
        return false;
    }

    public static final void setClickCloseCurrentDay(@Nullable Boolean bool) {
    }

    public static /* synthetic */ void setClickCloseCurrentDay$default(Boolean bool, int i, Object obj) {
    }
}