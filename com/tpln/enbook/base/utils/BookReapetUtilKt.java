package com.tpln.enbook.base.utils;

import com.tpln.enbook.chinese2Eng.bean.Question;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0001\u001a\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0007\"\u001a\u0010\u0000\u001a\u00020\u0001X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005\"\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b\"\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"currentBookIsRepeat", "", "getCurrentBookIsRepeat", "()I", "setCurrentBookIsRepeat", "(I)V", "currentBookRepeatContent", "", "getCurrentBookRepeatContent", "()Ljava/lang/String;", "setCurrentBookRepeatContent", "(Ljava/lang/String;)V", "questionList", "", "Lcom/tpln/enbook/chinese2Eng/bean/Question;", "getQuestionList", "()Ljava/util/List;", "setQuestionList", "(Ljava/util/List;)V", "getCurrentSentenceRepeatContent", "currentSentence", "setBookRepeatData", "", "json", "enbook_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* compiled from: BookReapetUtil.kt */
public final class BookReapetUtilKt {
    private static int currentBookIsRepeat = 0;
    @NotNull
    private static String currentBookRepeatContent = "";
    @Nullable
    private static List<Question> questionList;

    public static final int getCurrentBookIsRepeat() {
        return 0;
    }

    @NotNull
    public static final String getCurrentBookRepeatContent() {
        return null;
    }

    @NotNull
    public static final String getCurrentSentenceRepeatContent(int i) {
        return null;
    }

    @Nullable
    public static final List<Question> getQuestionList() {
        return null;
    }

    public static final void setBookRepeatData(@NotNull String str) {
    }

    public static final void setCurrentBookIsRepeat(int i) {
    }

    public static final void setCurrentBookRepeatContent(@NotNull String str) {
    }

    public static final void setQuestionList(@Nullable List<Question> list) {
    }
}