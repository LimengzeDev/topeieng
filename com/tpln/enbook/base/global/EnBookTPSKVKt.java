package com.tpln.enbook.base.global;

import com.tpln.core.storage.TPSKV;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\bQ\u001a\u0006\u0010\u0003\u001a\u00020\u0001\u001a\u0010\u0010\u0004\u001a\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u001a\u0006\u0010\u0006\u001a\u00020\u0001\u001a\u0006\u0010\u0007\u001a\u00020\b\u001a\u001a\u0010\t\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\n\u0010\f\u001a\u00020\u0001*\u00020\r\u001a\n\u0010\u000e\u001a\u00020\u0001*\u00020\r\u001a\n\u0010\u000f\u001a\u00020\u0010*\u00020\r\u001a\n\u0010\u0011\u001a\u00020\u0001*\u00020\r\u001a\n\u0010\u0012\u001a\u00020\b*\u00020\r\u001a\n\u0010\u0013\u001a\u00020\u0001*\u00020\r\u001a\n\u0010\u0014\u001a\u00020\u0001*\u00020\r\u001a\n\u0010\u0015\u001a\u00020\u0010*\u00020\r\u001a\n\u0010\u0016\u001a\u00020\b*\u00020\r\u001a\n\u0010\u0017\u001a\u00020\u0010*\u00020\r\u001a\n\u0010\u0018\u001a\u00020\b*\u00020\r\u001a\n\u0010\u0019\u001a\u00020\b*\u00020\r\u001a\n\u0010\u001a\u001a\u00020\b*\u00020\r\u001a\n\u0010\u001b\u001a\u00020\b*\u00020\r\u001a\n\u0010\u001c\u001a\u00020\u0010*\u00020\r\u001a\u0012\u0010\u001d\u001a\u00020\u0010*\u00020\r2\u0006\u0010\u001e\u001a\u00020\u0001\u001a\n\u0010\u001f\u001a\u00020\b*\u00020\r\u001a\n\u0010 \u001a\u00020\u0010*\u00020\r\u001a\n\u0010!\u001a\u00020\u0001*\u00020\r\u001a\n\u0010\"\u001a\u00020\u0010*\u00020\r\u001a\n\u0010#\u001a\u00020\u0010*\u00020\r\u001a\n\u0010$\u001a\u00020\u0010*\u00020\r\u001a\n\u0010%\u001a\u00020\u0010*\u00020\r\u001a\n\u0010&\u001a\u00020\u0001*\u00020\r\u001a\n\u0010'\u001a\u00020\u0001*\u00020\r\u001a\n\u0010(\u001a\u00020\b*\u00020\r\u001a\n\u0010)\u001a\u00020\b*\u00020\r\u001a\n\u0010*\u001a\u00020\u0010*\u00020\r\u001a\n\u0010+\u001a\u00020\u0001*\u00020\r\u001a\n\u0010,\u001a\u00020\u0001*\u00020\r\u001a\u0012\u0010-\u001a\u00020\n*\u00020\r2\u0006\u0010.\u001a\u00020\u0001\u001a\u0012\u0010/\u001a\u00020\n*\u00020\r2\u0006\u00100\u001a\u00020\u0001\u001a\u0012\u00101\u001a\u00020\n*\u00020\r2\u0006\u00102\u001a\u00020\u0010\u001a\u0012\u00103\u001a\u00020\n*\u00020\r2\u0006\u00104\u001a\u00020\u0001\u001a\u0012\u00105\u001a\u00020\n*\u00020\r2\u0006\u00106\u001a\u00020\b\u001a\u0012\u00107\u001a\u00020\n*\u00020\r2\u0006\u00108\u001a\u00020\u0001\u001a\u0012\u00109\u001a\u00020\n*\u00020\r2\u0006\u0010:\u001a\u00020\u0001\u001a\u0012\u0010;\u001a\u00020\n*\u00020\r2\u0006\u0010<\u001a\u00020\u0010\u001a\u0012\u0010=\u001a\u00020\n*\u00020\r2\u0006\u0010>\u001a\u00020\b\u001a\u0012\u0010?\u001a\u00020\n*\u00020\r2\u0006\u0010@\u001a\u00020\u0010\u001a\u0012\u0010A\u001a\u00020\n*\u00020\r2\u0006\u0010B\u001a\u00020\b\u001a\u0012\u0010C\u001a\u00020\n*\u00020\r2\u0006\u0010D\u001a\u00020\b\u001a\u0012\u0010E\u001a\u00020\n*\u00020\r2\u0006\u0010D\u001a\u00020\b\u001a\u0012\u0010F\u001a\u00020\n*\u00020\r2\u0006\u0010B\u001a\u00020\b\u001a\u0012\u0010G\u001a\u00020\n*\u00020\r2\u0006\u0010H\u001a\u00020\u0010\u001a\u001a\u0010I\u001a\u00020\n*\u00020\r2\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010J\u001a\u00020\u0010\u001a\u0012\u0010K\u001a\u00020\n*\u00020\r2\u0006\u0010L\u001a\u00020\b\u001a\u0012\u0010M\u001a\u00020\n*\u00020\r2\u0006\u0010N\u001a\u00020\u0010\u001a\u0012\u0010O\u001a\u00020\n*\u00020\r2\u0006\u0010P\u001a\u00020\u0001\u001a\u0012\u0010Q\u001a\u00020\n*\u00020\r2\u0006\u0010R\u001a\u00020\u0010\u001a\u0012\u0010S\u001a\u00020\n*\u00020\r2\u0006\u0010T\u001a\u00020\u0010\u001a\u0012\u0010U\u001a\u00020\n*\u00020\r2\u0006\u0010V\u001a\u00020\u0010\u001a\u0012\u0010W\u001a\u00020\n*\u00020\r2\u0006\u0010P\u001a\u00020\u0010\u001a\u0012\u0010X\u001a\u00020\n*\u00020\r2\u0006\u0010\u001e\u001a\u00020\u0001\u001a\u0012\u0010Y\u001a\u00020\n*\u00020\r2\u0006\u0010Z\u001a\u00020\u0001\u001a\u0012\u0010[\u001a\u00020\n*\u00020\r2\u0006\u0010\\\u001a\u00020\u0010\u001a\u0012\u0010]\u001a\u00020\n*\u00020\r2\u0006\u0010^\u001a\u00020\u0001\u001a\u0012\u0010_\u001a\u00020\n*\u00020\r2\u0006\u0010`\u001a\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000¨\u0006a"}, d2 = {"is_select_recommend", "", "is_select_studycenter", "getEnStudentName", "getPowerValueReview", "typeName", "getUserId", "homeIsInRecommend", "", "setPowerValueReview", "", "value", "getBookBranch", "Lcom/tpln/core/storage/TPSKV;", "getBookLevel", "getBookMark", "", "getChallengePowerTime", "getClickPicGamePreContinueBtn", "getEnBookBackupData", "getEnBookVoiceScore", "getHasExercise", "getHasPlannerTask", "getHomeClickTable", "getIsFromCollect", "getIsGongliBook", "getIsLastSenNum", "getIsPlayNotification", "getIsSettlement", "getListenBookIndex", "bookId", "getOpenEnglishPrimary", "getReadBookHelpType", "getReadBookId", "getReadBookLastEndIndex", "getReadBookLastTaskBookType", "getReadBookLastTimeModel", "getReadBookLevel", "getReadBookTransId", "getReadBookTransLang", "getSelectRecommend", "getSelectStudyCenter", "getShowLogUi", "getSilentAnswerData", "getStrTeacherTaskId", "setBookBranch", "bookBranch", "setBookLevel", "level", "setBookMark", "bookMark", "setChallengePowerTime", "isChallengePowerTime", "setClickPicGamePreContinueBtn", "b", "setEnBookBackupData", "enBookBackupData", "setEnBookVoiceScore", "enBookVoiceScore", "setHasExercise", "hasExercise", "setHasPlannerTask", "hasPlannerTask", "setHomeClickTable", "clickTable", "setIsFromCollect", "taskBookType", "setIsGongliBook", "isGongliBook", "setIsLastSenNum", "setIsPlayNotification", "setIsSettlement", "isSettlement", "setListenBookIndex", "index", "setOpenEnglishPrimary", "openEnglishPrimary", "setReadBookHelpType", "readBookHelpType", "setReadBookId", "readBookLevel", "setReadBookLastEndIndex", "readBookLastEndIndex", "setReadBookLastTaskBookType", "readBookLastTaskBookType", "setReadBookLastTimeModel", "readBookLastTimeModel", "setReadBookLevel", "setReadBookTransId", "setReadBookTransLang", "language", "setShowLogUi", "showLogUi", "setSilentAnswerData", "silentAnswerData", "setStrTeacherTaskId", "strTeacherTaskId", "enbook_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* compiled from: EnBookTPSKV.kt */
public final class EnBookTPSKVKt {
    @NotNull
    public static final String is_select_recommend = "is_select_recommend";
    @NotNull
    public static final String is_select_studycenter = "is_select_studycenter";

    @NotNull
    public static final String getBookBranch(@NotNull TPSKV tpskv) {
        return null;
    }

    @NotNull
    public static final String getBookLevel(@NotNull TPSKV tpskv) {
        return null;
    }

    public static final int getBookMark(@NotNull TPSKV tpskv) {
        return 0;
    }

    @NotNull
    public static final String getChallengePowerTime(@NotNull TPSKV tpskv) {
        return null;
    }

    public static final boolean getClickPicGamePreContinueBtn(@NotNull TPSKV tpskv) {
        return false;
    }

    @NotNull
    public static final String getEnBookBackupData(@NotNull TPSKV tpskv) {
        return null;
    }

    @NotNull
    public static final String getEnBookVoiceScore(@NotNull TPSKV tpskv) {
        return null;
    }

    @NotNull
    public static final String getEnStudentName() {
        return null;
    }

    public static final int getHasExercise(@NotNull TPSKV tpskv) {
        return 0;
    }

    public static final boolean getHasPlannerTask(@NotNull TPSKV tpskv) {
        return false;
    }

    public static final int getHomeClickTable(@NotNull TPSKV tpskv) {
        return 0;
    }

    public static final boolean getIsFromCollect(@NotNull TPSKV tpskv) {
        return false;
    }

    public static final boolean getIsGongliBook(@NotNull TPSKV tpskv) {
        return false;
    }

    public static final boolean getIsLastSenNum(@NotNull TPSKV tpskv) {
        return false;
    }

    public static final boolean getIsPlayNotification(@NotNull TPSKV tpskv) {
        return false;
    }

    public static final int getIsSettlement(@NotNull TPSKV tpskv) {
        return 0;
    }

    public static final int getListenBookIndex(@NotNull TPSKV tpskv, @NotNull String str) {
        return 0;
    }

    public static final boolean getOpenEnglishPrimary(@NotNull TPSKV tpskv) {
        return false;
    }

    @NotNull
    public static final String getPowerValueReview(@Nullable String str) {
        return null;
    }

    public static final int getReadBookHelpType(@NotNull TPSKV tpskv) {
        return 0;
    }

    @NotNull
    public static final String getReadBookId(@NotNull TPSKV tpskv) {
        return null;
    }

    public static final int getReadBookLastEndIndex(@NotNull TPSKV tpskv) {
        return 0;
    }

    public static final int getReadBookLastTaskBookType(@NotNull TPSKV tpskv) {
        return 0;
    }

    public static final int getReadBookLastTimeModel(@NotNull TPSKV tpskv) {
        return 0;
    }

    public static final int getReadBookLevel(@NotNull TPSKV tpskv) {
        return 0;
    }

    @NotNull
    public static final String getReadBookTransId(@NotNull TPSKV tpskv) {
        return null;
    }

    @NotNull
    public static final String getReadBookTransLang(@NotNull TPSKV tpskv) {
        return null;
    }

    public static final boolean getSelectRecommend(@NotNull TPSKV tpskv) {
        return false;
    }

    public static final boolean getSelectStudyCenter(@NotNull TPSKV tpskv) {
        return false;
    }

    public static final int getShowLogUi(@NotNull TPSKV tpskv) {
        return 0;
    }

    @NotNull
    public static final String getSilentAnswerData(@NotNull TPSKV tpskv) {
        return null;
    }

    @NotNull
    public static final String getStrTeacherTaskId(@NotNull TPSKV tpskv) {
        return null;
    }

    @NotNull
    public static final String getUserId() {
        return null;
    }

    public static final boolean homeIsInRecommend() {
        return false;
    }

    public static final void setBookBranch(@NotNull TPSKV tpskv, @NotNull String str) {
    }

    public static final void setBookLevel(@NotNull TPSKV tpskv, @NotNull String str) {
    }

    public static final void setBookMark(@NotNull TPSKV tpskv, int i) {
    }

    public static final void setChallengePowerTime(@NotNull TPSKV tpskv, @NotNull String str) {
    }

    public static final void setClickPicGamePreContinueBtn(@NotNull TPSKV tpskv, boolean z) {
    }

    public static final void setEnBookBackupData(@NotNull TPSKV tpskv, @NotNull String str) {
    }

    public static final void setEnBookVoiceScore(@NotNull TPSKV tpskv, @NotNull String str) {
    }

    public static final void setHasExercise(@NotNull TPSKV tpskv, int i) {
    }

    public static final void setHasPlannerTask(@NotNull TPSKV tpskv, boolean z) {
    }

    public static final void setHomeClickTable(@NotNull TPSKV tpskv, int i) {
    }

    public static final void setIsFromCollect(@NotNull TPSKV tpskv, boolean z) {
    }

    public static final void setIsGongliBook(@NotNull TPSKV tpskv, boolean z) {
    }

    public static final void setIsLastSenNum(@NotNull TPSKV tpskv, boolean z) {
    }

    public static final void setIsPlayNotification(@NotNull TPSKV tpskv, boolean z) {
    }

    public static final void setIsSettlement(@NotNull TPSKV tpskv, int i) {
    }

    public static final void setListenBookIndex(@NotNull TPSKV tpskv, @NotNull String str, int i) {
    }

    public static final void setOpenEnglishPrimary(@NotNull TPSKV tpskv, boolean z) {
    }

    public static final void setPowerValueReview(@Nullable String str, @Nullable String str2) {
    }

    public static final void setReadBookHelpType(@NotNull TPSKV tpskv, int i) {
    }

    public static final void setReadBookId(@NotNull TPSKV tpskv, @NotNull String str) {
    }

    public static final void setReadBookLastEndIndex(@NotNull TPSKV tpskv, int i) {
    }

    public static final void setReadBookLastTaskBookType(@NotNull TPSKV tpskv, int i) {
    }

    public static final void setReadBookLastTimeModel(@NotNull TPSKV tpskv, int i) {
    }

    public static final void setReadBookLevel(@NotNull TPSKV tpskv, int i) {
    }

    public static final void setReadBookTransId(@NotNull TPSKV tpskv, @NotNull String str) {
    }

    public static final void setReadBookTransLang(@NotNull TPSKV tpskv, @NotNull String str) {
    }

    public static final void setShowLogUi(@NotNull TPSKV tpskv, int i) {
    }

    public static final void setSilentAnswerData(@NotNull TPSKV tpskv, @NotNull String str) {
    }

    public static final void setStrTeacherTaskId(@NotNull TPSKV tpskv, @NotNull String str) {
    }
}