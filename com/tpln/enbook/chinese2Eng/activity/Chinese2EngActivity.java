package com.tpln.enbook.chinese2Eng.activity;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.enbook.chinese2Eng.EnBookChineseViewModel;
import com.tpln.enbook.chinese2Eng.bean.Question;
import com.tpln.enbook.chinese2Eng.bean.TranslationSettlementData;
import com.tpln.enbook.databinding.EnbookActivityChineseToEnglishBinding;
import com.tpln.enbook.readBook.bean.QuestionInfo;
import com.tpln.enbook.readBook.bean.SkipBookInfo;
import com.tpln.enbook.readBook.dialog.ChineseToEnlishResultMenuDialog;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.view.dialog.EnCommonTipsDialog;
import com.tpln.view.dialog.MedSkipDialog;
import com.tpln.webview.HomeKeyReceiver;
import com.tpln.xsengine.interfaces.TPXsEngineListener;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b \u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010f\u001a\u00020gH\u0002J\b\u0010h\u001a\u00020gH\u0002J\u000e\u0010i\u001a\u00020g2\u0006\u0010j\u001a\u00020\tJ\b\u0010k\u001a\u00020lH\u0016J\b\u0010m\u001a\u00020gH\u0002J\b\u0010n\u001a\u00020gH\u0002J2\u0010o\u001a\u00020p2\u0006\u0010q\u001a\u00020r2\u000e\b\u0002\u0010s\u001a\b\u0012\u0004\u0012\u00020g0t2\u0010\b\u0002\u0010u\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010tH\u0002J\u000e\u0010v\u001a\b\u0012\u0004\u0012\u00020x0wH\u0002J\u0019\u0010y\u001a\u0004\u0018\u00010\u000f2\b\u0010z\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0002\u0010{J\b\u0010|\u001a\u00020\tH\u0002J\b\u0010}\u001a\u00020gH\u0002J\b\u0010~\u001a\u00020\u0006H\u0016J\u0011\u0010\u001a\u00020\t2\u0007\u0010\u0001\u001a\u00020\u0006H\u0002J\u0011\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fH\u0002J\u0012\u0010\u0001\u001a\u00020g2\u0007\u0010\u0001\u001a\u00020\u0006H\u0002J\u001b\u0010\u0001\u001a\u00020\t2\u0007\u0010\u0001\u001a\u00020\u00062\u0007\u0010\u0001\u001a\u00020\u001aH\u0002J\t\u0010\u0001\u001a\u00020gH\u0002J\t\u0010\u0001\u001a\u00020gH\u0016J\t\u0010\u0001\u001a\u00020gH\u0016J\t\u0010\u0001\u001a\u00020gH\u0016J\t\u0010\u0001\u001a\u00020gH\u0002J\t\u0010\u0001\u001a\u00020gH\u0016J\t\u0010\u0001\u001a\u00020gH\u0002J\u0007\u0010\u0001\u001a\u00020gJ\t\u0010\u0001\u001a\u00020\u001aH\u0002J\t\u0010\u0001\u001a\u00020gH\u0016J\u0015\u0010\u0001\u001a\u00020g2\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0017J\u0015\u0010\u0001\u001a\u00020g2\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0014J\t\u0010\u0001\u001a\u00020gH\u0014J\u001c\u0010\u0001\u001a\u00020\u001a2\u0007\u0010\u0001\u001a\u00020\u00062\b\u0010\u0001\u001a\u00030\u0001H\u0016J\t\u0010\u0001\u001a\u00020gH\u0014J\t\u0010\u0001\u001a\u00020gH\u0014J\t\u0010\u0001\u001a\u00020gH\u0014J\u0015\u0010\u0001\u001a\u00020g2\n\u0010 \u0001\u001a\u0005\u0018\u00010¡\u0001H\u0002J\u0012\u0010¢\u0001\u001a\u00020g2\u0007\u0010£\u0001\u001a\u00020\u001aH\u0002J\t\u0010¤\u0001\u001a\u00020gH\u0002J\t\u0010¥\u0001\u001a\u00020gH\u0002J\t\u0010¦\u0001\u001a\u00020gH\u0002J\u0012\u0010§\u0001\u001a\u00020g2\u0007\u0010¨\u0001\u001a\u00020\u0006H\u0002J\u0012\u0010©\u0001\u001a\u00020g2\u0007\u0010¨\u0001\u001a\u00020\u0006H\u0002J\u0012\u0010ª\u0001\u001a\u00020g2\u0007\u0010«\u0001\u001a\u00020\tH\u0002J\t\u0010¬\u0001\u001a\u00020gH\u0002J\u0012\u0010­\u0001\u001a\u00020g2\u0007\u0010®\u0001\u001a\u00020\tH\u0002J\t\u0010¯\u0001\u001a\u00020gH\u0002J\t\u0010°\u0001\u001a\u00020gH\u0016J\u0012\u0010±\u0001\u001a\u00020g2\u0007\u0010²\u0001\u001a\u00020\u001aH\u0002J\t\u0010³\u0001\u001a\u00020gH\u0002J\t\u0010´\u0001\u001a\u00020gH\u0003J\t\u0010µ\u0001\u001a\u00020gH\u0002JC\u0010¶\u0001\u001a\u00020g2\u000b\b\u0002\u0010·\u0001\u001a\u0004\u0018\u00010\u00062\u000b\b\u0002\u0010¸\u0001\u001a\u0004\u0018\u00010\u00062\u000b\b\u0002\u0010¹\u0001\u001a\u0004\u0018\u00010\u00062\u000b\b\u0002\u0010º\u0001\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0003\u0010»\u0001J\t\u0010¼\u0001\u001a\u00020gH\u0002J\t\u0010½\u0001\u001a\u00020gH\u0002J\t\u0010¾\u0001\u001a\u00020gH\u0002J\u0012\u0010¿\u0001\u001a\u00020g2\u0007\u0010À\u0001\u001a\u00020\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tXD¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010*\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010-\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010.\u001a\u00060/j\u0002`0X\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0012\u00103\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0004\n\u0002\u00104R\u0010\u00105\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010:X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010<\u001a\u0004\u0018\u00010=X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u000e\u0010B\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010D\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010E\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0004\n\u0002\u00104R\u0012\u0010F\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0004\n\u0002\u00104R\u000e\u0010G\u001a\u00020HX\u0004¢\u0006\u0002\n\u0000R\u001c\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001a\u0018\u00010JX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010LX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010NX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010O\u001a\b\u0012\u0004\u0012\u00020P0+X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020SX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010V\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010+X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010]\u001a\u00060/j\u0002`0X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010_\u001a\u00020`8BX\u0002¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\ba\u0010bR\u000e\u0010e\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000¨\u0006Á\u0001"}, d2 = {"Lcom/tpln/enbook/chinese2Eng/activity/Chinese2EngActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/enbook/databinding/EnbookActivityChineseToEnglishBinding;", "Landroid/view/View$OnClickListener;", "()V", "MIN_CLICK_DELAY_TIME", "", "animationType", "bookJsonPath", "", "bookPath", "currentArr", "", "currentBookId", "currentListeningReadSecond", "", "currentPlayIndex", "currentSentence", "englishVoicePath", "errPath", "errRunnable", "Ljava/lang/Runnable;", "firstPassNum", "gLocalScore", "isAvGame", "isBeepMedia", "", "isFavorite", "isFirst", "isGuideMedia", "isInitOk", "isListenRead", "isPlayGuideMediaType", "isPlayRecordJson", "isPlayRightNotification", "isPlayWrongNotification", "isShowDialog", "isStartHint", "isTest", "isTranslateFinish", "jumpDialogShowing", "lastClickTime", "listData", "", "Lcom/tpln/enbook/chinese2Eng/bean/Question;", "listShowData", "listeningPassIndex", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "listeningReadSecond", "mAudioSource", "mAvResourceType", "Ljava/lang/Integer;", "mAvSeasonId", "mAvSeasonName", "mAvSeriesName", "mExitType", "mHomeKeyReceiver", "Lcom/tpln/webview/HomeKeyReceiver;", "mIsRecord", "mMedSkipDialog", "Lcom/tpln/view/dialog/MedSkipDialog;", "getMMedSkipDialog", "()Lcom/tpln/view/dialog/MedSkipDialog;", "setMMedSkipDialog", "(Lcom/tpln/view/dialog/MedSkipDialog;)V", "mMediaIsPlaying", "mNeedReplay", "mQuestionList", "mSingleSkip", "mSkipAll", "mTPXsEngineListener", "Lcom/tpln/xsengine/interfaces/TPXsEngineListener;", "map", "", "mediaPlayer", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "menuDialog", "Lcom/tpln/enbook/readBook/dialog/ChineseToEnlishResultMenuDialog;", "optionsViews", "Landroid/widget/TextView;", "passCnt", "receiver", "Landroid/content/BroadcastReceiver;", "selectItemNum", "selectTag", "showItemList", "skipBook", "startRecordTime", "startTime", "startTranslateTime", "textTime", "totalNum", "translationPassIndex", "translationReadSecond", "viewModel", "Lcom/tpln/enbook/chinese2Eng/EnBookChineseViewModel;", "getViewModel", "()Lcom/tpln/enbook/chinese2Eng/EnBookChineseViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "xsText", "backToMedHome", "", "beepMediaCompletion", "bindTrackMedSkipNew", "trackCodeParam", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "collectSensor", "exitBindTrack", "generate40SettlementErrorDialog", "Lcom/tpln/view/dialog/EnCommonTipsDialog;", "context", "Landroid/content/Context;", "clickOk", "Lkotlin/Function0;", "cancel", "getAnswerMapInfo", "", "Lcom/tpln/enbook/readBook/bean/QuestionInfo;", "getAudioDuration", "filePath", "(Ljava/lang/String;)Ljava/lang/Long;", "getAvGradeTypeStr", "getCurrentItemData", "getLayoutId", "getListDataSenContentEn", "index", "getRandomListData", "getRecordResult", "score", "getVoicePath", "sentenceIndex", "isChinese", "guideMediaCompletion", "initArgus", "initData", "initObserve", "initSysHomeListener", "initView", "initXsEngine", "insertTranslationEnglish", "isFastClick", "onBackPressed", "onClick", "v", "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onPause", "onResume", "onStop", "openAvSettlementPage", "result", "Lcom/tpln/enbook/chinese2Eng/bean/TranslationSettlementData;", "optionClickable", "flag", "pauseGame", "playChineseVoice", "playEnglishSentenceVoice", "playGuideMediaMp3", "type", "playJsonAnimation", "playNotification", "path", "playTryAgainVoice", "playVoicePath", "voicePath", "resumeGame", "resumeRemoteData", "setClickEnabled", "isEnabled", "setStartReading", "showAnswerOptionView", "showMedSkipDialog", "showProgress", "current", "total", "right", "wrong", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "showSettlementRetryDialog", "startXsEngine", "stopXsEngineOutResult", "xsVolumeChange", "volume", "enbook_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: Chinese2EngActivity.kt */
public final class Chinese2EngActivity extends UiStateActivity<EnbookActivityChineseToEnglishBinding> implements OnClickListener {
    private final int MIN_CLICK_DELAY_TIME;
    private int animationType;
    @NotNull
    private String bookJsonPath;
    @NotNull
    private String bookPath;
    @Nullable
    private Set<Integer> currentArr;
    @NotNull
    private String currentBookId;
    private long currentListeningReadSecond;
    private int currentPlayIndex;
    private int currentSentence;
    @NotNull
    private String englishVoicePath;
    @NotNull
    private final String errPath;
    @NotNull
    private final Runnable errRunnable;
    private int firstPassNum;
    private int gLocalScore;
    private int isAvGame;
    private boolean isBeepMedia;
    private int isFavorite;
    private boolean isFirst;
    private boolean isGuideMedia;
    private boolean isInitOk;
    private boolean isListenRead;
    private int isPlayGuideMediaType;
    private boolean isPlayRecordJson;
    private boolean isPlayRightNotification;
    private boolean isPlayWrongNotification;
    private boolean isShowDialog;
    private boolean isStartHint;
    private int isTest;
    private boolean isTranslateFinish;
    private boolean jumpDialogShowing;
    private long lastClickTime;
    @Nullable
    private List<Question> listData;
    @Nullable
    private List<Question> listShowData;
    @NotNull
    private StringBuilder listeningPassIndex;
    private long listeningReadSecond;
    @NotNull
    private String mAudioSource;
    @Nullable
    private Integer mAvResourceType;
    @Nullable
    private String mAvSeasonId;
    @Nullable
    private String mAvSeasonName;
    @Nullable
    private String mAvSeriesName;
    private int mExitType;
    @Nullable
    private HomeKeyReceiver mHomeKeyReceiver;
    private boolean mIsRecord;
    @Nullable
    private MedSkipDialog mMedSkipDialog;
    private boolean mMediaIsPlaying;
    private boolean mNeedReplay;
    @Nullable
    private List<Question> mQuestionList;
    @Nullable
    private Integer mSingleSkip;
    @Nullable
    private Integer mSkipAll;
    @NotNull
    private final TPXsEngineListener mTPXsEngineListener;
    @Nullable
    private Map<Integer, Boolean> map;
    @Nullable
    private MediaPlayerUtil mediaPlayer;
    @Nullable
    private ChineseToEnlishResultMenuDialog menuDialog;
    @NotNull
    private List<TextView> optionsViews;
    private int passCnt;
    @NotNull
    private final BroadcastReceiver receiver;
    private int selectItemNum;
    private int selectTag;
    @Nullable
    private List<Integer> showItemList;
    private int skipBook;
    private long startRecordTime;
    private long startTime;
    private long startTranslateTime;
    private long textTime;
    private int totalNum;
    @NotNull
    private StringBuilder translationPassIndex;
    private long translationReadSecond;
    @NotNull
    private final Lazy viewModel$delegate;
    @NotNull
    private String xsText;

    public static /* synthetic */ void a(Chinese2EngActivity chinese2EngActivity, Object obj) {
    }

    public static final /* synthetic */ void access$beepMediaCompletion(Chinese2EngActivity chinese2EngActivity) {
    }

    public static final /* synthetic */ void access$exitBindTrack(Chinese2EngActivity chinese2EngActivity) {
    }

    public static final /* synthetic */ void access$getCurrentItemData(Chinese2EngActivity chinese2EngActivity) {
    }

    public static final /* synthetic */ void access$getRecordResult(Chinese2EngActivity chinese2EngActivity, int i) {
    }

    public static final /* synthetic */ void access$guideMediaCompletion(Chinese2EngActivity chinese2EngActivity) {
    }

    public static final /* synthetic */ void access$pauseGame(Chinese2EngActivity chinese2EngActivity) {
    }

    public static final /* synthetic */ void access$playChineseVoice(Chinese2EngActivity chinese2EngActivity) {
    }

    public static final /* synthetic */ void access$playEnglishSentenceVoice(Chinese2EngActivity chinese2EngActivity) {
    }

    public static final /* synthetic */ void access$playJsonAnimation(Chinese2EngActivity chinese2EngActivity, int i) {
    }

    public static final /* synthetic */ void access$playNotification(Chinese2EngActivity chinese2EngActivity, String str) {
    }

    public static final /* synthetic */ void access$playTryAgainVoice(Chinese2EngActivity chinese2EngActivity) {
    }

    public static final /* synthetic */ void access$resumeGame(Chinese2EngActivity chinese2EngActivity) {
    }

    public static final /* synthetic */ void access$setBeepMedia$p(Chinese2EngActivity chinese2EngActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setCurrentListeningReadSecond$p(Chinese2EngActivity chinese2EngActivity, long j) {
    }

    public static final /* synthetic */ void access$setCurrentPlayIndex$p(Chinese2EngActivity chinese2EngActivity, int i) {
    }

    public static final /* synthetic */ void access$setGuideMedia$p(Chinese2EngActivity chinese2EngActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setJumpDialogShowing$p(Chinese2EngActivity chinese2EngActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMExitType$p(Chinese2EngActivity chinese2EngActivity, int i) {
    }

    public static final /* synthetic */ void access$setMHomeKeyReceiver$p(Chinese2EngActivity chinese2EngActivity, HomeKeyReceiver homeKeyReceiver) {
    }

    public static final /* synthetic */ void access$setMIsRecord$p(Chinese2EngActivity chinese2EngActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMMediaIsPlaying$p(Chinese2EngActivity chinese2EngActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMenuDialog$p(Chinese2EngActivity chinese2EngActivity, ChineseToEnlishResultMenuDialog chineseToEnlishResultMenuDialog) {
    }

    public static final /* synthetic */ void access$setPassCnt$p(Chinese2EngActivity chinese2EngActivity, int i) {
    }

    public static final /* synthetic */ void access$setPlayRecordJson$p(Chinese2EngActivity chinese2EngActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setPlayRightNotification$p(Chinese2EngActivity chinese2EngActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setPlayWrongNotification$p(Chinese2EngActivity chinese2EngActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setShowDialog$p(Chinese2EngActivity chinese2EngActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setSkipBook$p(Chinese2EngActivity chinese2EngActivity, int i) {
    }

    public static final /* synthetic */ void access$setStartHint$p(Chinese2EngActivity chinese2EngActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setStartReading(Chinese2EngActivity chinese2EngActivity) {
    }

    public static final /* synthetic */ void access$setStartRecordTime$p(Chinese2EngActivity chinese2EngActivity, long j) {
    }

    public static final /* synthetic */ void access$showMedSkipDialog(Chinese2EngActivity chinese2EngActivity) {
    }

    public static final /* synthetic */ void access$startXsEngine(Chinese2EngActivity chinese2EngActivity) {
    }

    public static final /* synthetic */ void access$stopXsEngineOutResult(Chinese2EngActivity chinese2EngActivity) {
    }

    public static final /* synthetic */ void access$xsVolumeChange(Chinese2EngActivity chinese2EngActivity, int i) {
    }

    public static /* synthetic */ void b(Chinese2EngActivity chinese2EngActivity, SkipBookInfo skipBookInfo) {
    }

    private final void backToMedHome() {
    }

    private final void beepMediaCompletion() {
    }

    public static /* synthetic */ void c(Chinese2EngActivity chinese2EngActivity, Result result) {
    }

    private final void collectSensor() {
    }

    public static /* synthetic */ void d(Chinese2EngActivity chinese2EngActivity, TranslationSettlementData translationSettlementData) {
    }

    public static /* synthetic */ void e(View view) {
    }

    /* renamed from: errRunnable$lambda-41 */
    private static final void m211errRunnable$lambda-41(Chinese2EngActivity chinese2EngActivity) {
    }

    private final void exitBindTrack() {
    }

    public static /* synthetic */ void f(Chinese2EngActivity chinese2EngActivity, Result result) {
    }

    public static /* synthetic */ void g(Chinese2EngActivity chinese2EngActivity, String str) {
    }

    private final EnCommonTipsDialog generate40SettlementErrorDialog(Context context, Function0<Unit> function0, Function0<Unit> function02) {
        return null;
    }

    private final List<QuestionInfo> getAnswerMapInfo() {
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0002
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private final java.lang.Long getAudioDuration(java.lang.String r3) {
        /*
        r2 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.chinese2Eng.activity.Chinese2EngActivity.getAudioDuration(java.lang.String):java.lang.Long");
    }

    private final String getAvGradeTypeStr() {
        return null;
    }

    private final void getCurrentItemData() {
    }

    private final String getListDataSenContentEn(int i) {
        return null;
    }

    private final Set<Integer> getRandomListData() {
        return null;
    }

    private final void getRecordResult(int i) {
    }

    private final EnBookChineseViewModel getViewModel() {
        return null;
    }

    private final String getVoicePath(int i, boolean z) {
        return null;
    }

    private final void guideMediaCompletion() {
    }

    public static /* synthetic */ void h(Chinese2EngActivity chinese2EngActivity) {
    }

    /* renamed from: initObserve$lambda-13 */
    private static final void m212initObserve$lambda-13(Chinese2EngActivity chinese2EngActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-14 */
    private static final void m213initObserve$lambda-14(Chinese2EngActivity chinese2EngActivity, Object obj) {
    }

    /* renamed from: initObserve$lambda-15 */
    private static final void m214initObserve$lambda-15(Chinese2EngActivity chinese2EngActivity, SkipBookInfo skipBookInfo) {
    }

    /* renamed from: initObserve$lambda-7 */
    private static final void m215initObserve$lambda-7(Chinese2EngActivity chinese2EngActivity, TranslationSettlementData translationSettlementData) {
    }

    /* renamed from: initObserve$lambda-9 */
    private static final void m216initObserve$lambda-9(Chinese2EngActivity chinese2EngActivity, Result result) {
    }

    private final void initSysHomeListener() {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-17$lambda-16 */
    private static final void m217initView$lambda-17$lambda-16(View view) {
    }

    private final void initXsEngine() {
    }

    private final boolean isFastClick() {
        return false;
    }

    private final void openAvSettlementPage(TranslationSettlementData translationSettlementData) {
    }

    private final void optionClickable(boolean z) {
    }

    private final void pauseGame() {
    }

    private final void playChineseVoice() {
    }

    private final void playEnglishSentenceVoice() {
    }

    private final void playGuideMediaMp3(int i) {
    }

    private final void playJsonAnimation(int i) {
    }

    private final void playNotification(String str) {
    }

    private final void playTryAgainVoice() {
    }

    private final void playVoicePath(String str) {
    }

    /* renamed from: playVoicePath$lambda-28 */
    private static final void m218playVoicePath$lambda-28(Chinese2EngActivity chinese2EngActivity, String str) {
    }

    private final void resumeGame() {
    }

    private final void setClickEnabled(boolean z) {
    }

    private final void setStartReading() {
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    private final void showAnswerOptionView() {
    }

    private final void showMedSkipDialog() {
    }

    private final void showProgress(Integer num, Integer num2, Integer num3, Integer num4) {
    }

    static /* synthetic */ void showProgress$default(Chinese2EngActivity chinese2EngActivity, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
    }

    private final void showSettlementRetryDialog() {
    }

    private final void startXsEngine() {
    }

    private final void stopXsEngineOutResult() {
    }

    private final void xsVolumeChange(int i) {
    }

    public final void bindTrackMedSkipNew(@NotNull String str) {
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @Nullable
    public final MedSkipDialog getMMedSkipDialog() {
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public void initArgus() {
        /*
        r8 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.chinese2Eng.activity.Chinese2EngActivity.initArgus():void");
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public final void insertTranslationEnglish() {
    }

    public void onBackPressed() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    @android.annotation.SuppressLint({"UseCompatLoadingForDrawables"})
    @com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
    public void onClick(@org.jetbrains.annotations.Nullable android.view.View r20) {
        /*
        r19 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.chinese2Eng.activity.Chinese2EngActivity.onClick(android.view.View):void");
    }

    protected void onCreate(@Nullable Bundle bundle) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    protected void onDestroy() {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.chinese2Eng.activity.Chinese2EngActivity.onDestroy():void");
    }

    public boolean onKeyDown(int i, @NotNull KeyEvent keyEvent) {
        return false;
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    protected void onStop() {
    }

    public void resumeRemoteData() {
    }

    public final void setMMedSkipDialog(@Nullable MedSkipDialog medSkipDialog) {
    }
}