package com.tope365.readapp.maincomponent.ui.activity;

import android.os.Handler;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.StateLessActivity;
import com.tpln.refactor.databinding.ActivityListeningToMeaningHomeBinding;
import com.tpln.view.dialog.BaseLoadingDialog;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u000bH\u0016J\b\u0010\u001e\u001a\u00020\u001cH\u0016J\b\u0010\u001f\u001a\u00020\u001cH\u0016J\b\u0010 \u001a\u00020\u001cH\u0016J\b\u0010!\u001a\u00020\u001cH\u0016J\b\u0010\"\u001a\u00020\u001cH\u0014J\b\u0010#\u001a\u00020\u001cH\u0014J\u0010\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u0007H\u0002J\b\u0010&\u001a\u00020\u001cH\u0002J\u0010\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020\u000bH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0004\n\u0002\u0010\u0017R\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0004\n\u0002\u0010\f¨\u0006)"}, d2 = {"Lcom/tope365/readapp/maincomponent/ui/activity/ListeningToMeaningHomeActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/refactor/databinding/ActivityListeningToMeaningHomeBinding;", "()V", "baseLoadingDialog", "Lcom/tpln/view/dialog/BaseLoadingDialog;", "bookId", "", "bookPath", "bookPwd", "bookVersion", "", "Ljava/lang/Integer;", "downPath", "handler", "Landroid/os/Handler;", "isAvGame", "mResourceType", "mSeasonId", "mSeasonName", "mSeriesName", "mShowSkipGuide", "", "Ljava/lang/Boolean;", "mSingleSkip", "mSkipAll", "optionType", "downloadTransBook", "", "getLayoutId", "initArgus", "initData", "initObserve", "initView", "onDestroy", "onPause", "showLoadDialog", "string", "toChinese2English", "updateProgressDialog", "progress", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "视听-识音知意", path = "/maincomponent/av/listeningToMeaning")
/* compiled from: ListeningToMeaningHomeActivity.kt */
public final class ListeningToMeaningHomeActivity extends StateLessActivity<ActivityListeningToMeaningHomeBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private BaseLoadingDialog baseLoadingDialog;
    @Nullable
    private String bookId;
    @Nullable
    private String bookPath;
    @Nullable
    private String bookPwd;
    @Nullable
    private Integer bookVersion;
    @Nullable
    private String downPath;
    @NotNull
    private Handler handler;
    private int isAvGame;
    @Nullable
    private Integer mResourceType;
    @Nullable
    private String mSeasonId;
    @Nullable
    private String mSeasonName;
    @Nullable
    private String mSeriesName;
    @Nullable
    private Boolean mShowSkipGuide;
    @Nullable
    private Integer mSingleSkip;
    @Nullable
    private Integer mSkipAll;
    @Nullable
    private Integer optionType;

    public static final /* synthetic */ void access$downloadTransBook(ListeningToMeaningHomeActivity listeningToMeaningHomeActivity) {
    }

    public static final /* synthetic */ void access$showLoadDialog(ListeningToMeaningHomeActivity listeningToMeaningHomeActivity, String str) {
    }

    public static final /* synthetic */ void access$toChinese2English(ListeningToMeaningHomeActivity listeningToMeaningHomeActivity) {
    }

    public static final /* synthetic */ void access$updateProgressDialog(ListeningToMeaningHomeActivity listeningToMeaningHomeActivity, int i) {
    }

    private final void downloadTransBook() {
    }

    private final void showLoadDialog(String str) {
    }

    private final void toChinese2English() {
    }

    private final void updateProgressDialog(int i) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public void initArgus() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    protected void onDestroy() {
    }

    protected void onPause() {
    }
}