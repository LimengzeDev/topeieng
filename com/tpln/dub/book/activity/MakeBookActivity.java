package com.tpln.dub.book.activity;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Handler;
import android.view.View;
import android.view.View.OnClickListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.utils.tts.TextToSpeechProxy;
import com.tpln.dub.BaseDubPubActivity;
import com.tpln.dub.book.adapter.StudyCenterListViewAdapter;
import com.tpln.dub.book.adapter.StudyCenterListViewAdapter.GetLongClickListener;
import com.tpln.dub.book.model.DubStatisticsBean;
import com.tpln.dub.book.viewmode.DubBookViewMode;
import com.tpln.dub.databinding.DubActivityMakeBookBinding;
import com.tpln.dub.utils.OnFileZipListener;
import com.tpln.dub.view.CommonDialog;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.xsengine.interfaces.TPXsEngineListener;
import io.reactivex.ObservableEmitter;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010p\u001a\u00020q2\b\u0010r\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010s\u001a\u00020tH\u0016J\u0012\u0010u\u001a\u00020q2\b\u0010v\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010w\u001a\u00020qH\u0002JB\u0010x\u001a\u00020q2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00072\b\u0010y\u001a\u0004\u0018\u00010\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010:\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010z\u001a\u00020qH\u0016J\u0010\u0010{\u001a\u00020\u00102\u0006\u0010|\u001a\u00020\u0007H\u0003J\b\u0010}\u001a\u00020\u0010H\u0016JK\u0010~\u001a\u00020q2\b\u0010y\u001a\u0004\u0018\u00010\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u00072\u0006\u0010:\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0007\u0010\u001a\u00030\u0001H\u0002J3\u0010\u0001\u001a\u00020\u00102\t\u0010\u0001\u001a\u0004\u0018\u00010\u00072\u0007\u0010\u0001\u001a\u00020\u00102\t\u0010\u0001\u001a\u0004\u0018\u00010\u00072\t\u0010\u0001\u001a\u0004\u0018\u00010\u0007H\u0003J\t\u0010\u0001\u001a\u00020qH\u0016J\t\u0010\u0001\u001a\u00020qH\u0016J\t\u0010\u0001\u001a\u00020qH\u0016J\t\u0010\u0001\u001a\u00020qH\u0016J\t\u0010\u0001\u001a\u00020\tH\u0016J\t\u0010\u0001\u001a\u00020\u0017H\u0016J.\u0010\u0001\u001a\u00020q2\t\u0010\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010\u0001\u001a\u00030\u00012\b\u0010*\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0003\u0010\u0001J\t\u0010\u0001\u001a\u00020qH\u0002J&\u0010\u0001\u001a\u00020q2\u0006\u0010Y\u001a\u00020\u00102\u0007\u0010\u0001\u001a\u00020\u00102\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0014J\t\u0010\u0001\u001a\u00020qH\u0016J\u0013\u0010\u0001\u001a\u00020q2\b\u0010\u0001\u001a\u00030\u0001H\u0016J\t\u0010\u0001\u001a\u00020qH\u0014J\t\u0010\u0001\u001a\u00020qH\u0016J\t\u0010\u0001\u001a\u00020qH\u0014J\t\u0010\u0001\u001a\u00020qH\u0002J\u0012\u0010\u0001\u001a\u00020q2\u0007\u0010\u0001\u001a\u00020\tH\u0003J\"\u0010 \u0001\u001a\u00020q2\u0007\u0010¡\u0001\u001a\u00020\u00072\u000e\u0010¢\u0001\u001a\t\u0012\u0004\u0012\u00020q0£\u0001H\u0002J-\u0010¤\u0001\u001a\u00020q2\t\u0010¥\u0001\u001a\u0004\u0018\u00010\u00072\t\u0010¦\u0001\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0003\u0010§\u0001J\u0011\u0010¨\u0001\u001a\u00020q2\u0006\u00101\u001a\u00020\tH\u0002J'\u0010©\u0001\u001a\u00020q2\u0007\u0010ª\u0001\u001a\u00020\u00072\t\u0010«\u0001\u001a\u0004\u0018\u00010\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0003J\u0012\u0010¬\u0001\u001a\u00020q2\u0007\u0010­\u0001\u001a\u00020\u0010H\u0002J\u0013\u0010®\u0001\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0002J\u0013\u0010¯\u0001\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0002J\t\u0010°\u0001\u001a\u00020qH\u0002J\u0010\u0010±\u0001\u001a\u00020q2\u0007\u0010²\u0001\u001a\u00020\tJ\t\u0010³\u0001\u001a\u00020\u0007H\u0016J\t\u0010´\u0001\u001a\u00020qH\u0002J\t\u0010µ\u0001\u001a\u00020qH\u0002J\u0014\u0010¶\u0001\u001a\u00020q2\t\u0010·\u0001\u001a\u0004\u0018\u00010\u0007H\u0002J\t\u0010¸\u0001\u001a\u00020qH\u0002J\t\u0010¹\u0001\u001a\u00020qH\u0002J\t\u0010º\u0001\u001a\u00020qH\u0002J\u0012\u0010»\u0001\u001a\u00020q2\u0007\u0010¼\u0001\u001a\u00020\u0010H\u0002J\t\u0010½\u0001\u001a\u00020qH\u0002J\t\u0010¾\u0001\u001a\u00020qH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007XD¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\f\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R$\u0010\u001a\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\f\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020>X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010?\u001a\u00020@8BX\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bA\u0010BR\u0010\u0010E\u001a\u0004\u0018\u00010FX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010IX\u000e¢\u0006\u0002\n\u0000R\"\u0010J\u001a\n\u0018\u00010Kj\u0004\u0018\u0001`LX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u000e\u0010Q\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u001e\u0010S\u001a\u00020T8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u000e\u0010Y\u001a\u00020\u0010XD¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\\X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010_\u001a\b\u0012\u0004\u0012\u00020`0\u000bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010b\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010c\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010d\u001a\u0004\u0018\u00010eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010h\u001a\u0004\u0018\u00010iX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010j\u001a\u0004\u0018\u00010kX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010m\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010n\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000¨\u0006¿\u0001"}, d2 = {"Lcom/tpln/dub/book/activity/MakeBookActivity;", "Lcom/tpln/dub/BaseDubPubActivity;", "Lcom/tpln/dub/databinding/DubActivityMakeBookBinding;", "Landroid/view/View$OnClickListener;", "Lcom/tpln/dub/book/adapter/StudyCenterListViewAdapter$GetLongClickListener;", "()V", "TAG", "", "bIsReading", "", "bookContentList", "", "", "bookName", "bookPwd", "bookTaskType", "", "bookVersion", "cacheSentenceContent", "cacheSentenceIndex", "color", "currentIdx", "currentReadTimeTotal", "", "currentSentence", "currentTime", "displayContentList", "", "downPath", "duration", "endIndex", "file", "Ljava/io/File;", "firstScore", "fis", "Ljava/io/FileInputStream;", "gLocalScoreThrNum", "getCurrentBookId", "getIsFavorite", "getLocalScoreThr", "handler", "Landroid/os/Handler;", "height", "hideColor", "iStartTime", "idVolume", "", "imageType", "initTime", "isCacheOverstep", "isCanTry", "isComplate", "isLastSenNum", "isMiddleShow", "isPlaying", "kPassScore", "lastMoveDistance", "lastcontent", "level", "mFirstSenText", "mReadingText", "mTPXsEngineListener", "Lcom/tpln/xsengine/interfaces/TPXsEngineListener;", "mViewModel", "Lcom/tpln/dub/book/viewmode/DubBookViewMode;", "getMViewModel", "()Lcom/tpln/dub/book/viewmode/DubBookViewMode;", "mViewModel$delegate", "Lkotlin/Lazy;", "mediaPlayer", "Landroid/media/MediaPlayer;", "passCnt", "passDialog", "Lcom/tpln/dub/view/CommonDialog;", "playProgressStringBuilder", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "getPlayProgressStringBuilder", "()Ljava/lang/StringBuilder;", "setPlayProgressStringBuilder", "(Ljava/lang/StringBuilder;)V", "previousPosition", "readedTime", "receiver", "Landroid/content/BroadcastReceiver;", "getReceiver", "()Landroid/content/BroadcastReceiver;", "setReceiver", "(Landroid/content/BroadcastReceiver;)V", "requestCode", "resolveCount", "runnableRecord", "Ljava/lang/Runnable;", "secondScore", "sentenceIndexList", "staList", "Lcom/tpln/dub/book/model/DubStatisticsBean;", "startTime", "studentTaskBookID", "studentTaskID", "studyAdapter", "Lcom/tpln/dub/book/adapter/StudyCenterListViewAdapter;", "textNum", "textTime", "textToSpeechProxy", "Lcom/tpln/core/utils/tts/TextToSpeechProxy;", "timer", "Ljava/util/Timer;", "toNext", "unBookPath", "userId", "wordFrequency", "allSentence", "", "allstr", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "calculateStrNumAndTime", "str", "checkCacheIndex", "downloadBook", "bookId", "finish", "getFiles", "filepath", "getLayoutId", "getReadBookPath", "onFileZipListener", "Lcom/tpln/dub/utils/OnFileZipListener;", "getSentenceNum", "strWord", "start", "text", "sentencesIndex", "initArgus", "initData", "initObserve", "initView", "isKeepScreenOn", "keepScreenOnSpaceTime", "largeNeedScroll", "indexInList", "scrolltimes", "", "(Ljava/lang/Integer;DLjava/lang/Integer;)V", "loadDataBook", "onActivityResult", "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "onClick", "v", "Landroid/view/View;", "onDestroy", "onPause", "onResume", "play", "playFavoriteAnim", "isFavorite", "playNotification", "hintPath", "block", "Lkotlin/Function0;", "positionHide", "readingText1", "position", "(Ljava/lang/String;Ljava/lang/Integer;I)V", "procReadOver", "readUserAgreementFromAsset", "assetName", "bookPath", "recogniseVolumeCallback", "volume", "removeReadedBook", "removeReadedBookZIP", "setFavoriteStatus", "setStartReading", "bIsStart", "setTag", "showExitDialog", "showPassDialog", "startXS", "strGrammar1", "stopXsEngineOutResult", "timerTaskUpdate", "timerTaskUpdateCancel", "updateDataReadStatus", "currentSentence1", "updateReadStatusByTimer", "updateReadStatusNow", "dub_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "i配音书籍配音主页", path = "/dub/book/make")
/* compiled from: MakeBookActivity.kt */
public final class MakeBookActivity extends BaseDubPubActivity<DubActivityMakeBookBinding> implements OnClickListener, GetLongClickListener {
    @NotNull
    private final String TAG;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private boolean bIsReading;
    @Nullable
    private List<Map<String, String>> bookContentList;
    @Nullable
    private String bookName;
    @Nullable
    private String bookPwd;
    private int bookTaskType;
    @Nullable
    private String bookVersion;
    @Nullable
    private String cacheSentenceContent;
    private int cacheSentenceIndex;
    private int color;
    private int currentIdx;
    private long currentReadTimeTotal;
    private int currentSentence;
    private long currentTime;
    @Nullable
    private List<Map<String, Object>> displayContentList;
    @Nullable
    private String downPath;
    private long duration;
    private int endIndex;
    @Nullable
    private File file;
    private int firstScore;
    @Nullable
    private FileInputStream fis;
    private int gLocalScoreThrNum;
    @Nullable
    private String getCurrentBookId;
    private int getIsFavorite;
    private int getLocalScoreThr;
    @NotNull
    private final Handler handler;
    private int height;
    private int hideColor;
    private long iStartTime;
    @NotNull
    private final int[] idVolume;
    @Nullable
    private String imageType;
    private long initTime;
    private boolean isCacheOverstep;
    private boolean isCanTry;
    private boolean isComplate;
    private boolean isLastSenNum;
    private boolean isMiddleShow;
    private boolean isPlaying;
    private int kPassScore;
    private int lastMoveDistance;
    private int lastcontent;
    private int level;
    @Nullable
    private String mFirstSenText;
    @Nullable
    private String mReadingText;
    @NotNull
    private final TPXsEngineListener mTPXsEngineListener;
    @NotNull
    private final Lazy mViewModel$delegate;
    @Nullable
    private MediaPlayer mediaPlayer;
    private int passCnt;
    @Nullable
    private CommonDialog passDialog;
    @Nullable
    private StringBuilder playProgressStringBuilder;
    private int previousPosition;
    private long readedTime;
    @NotNull
    @SuppressLint({"DefaultLocale"})
    private BroadcastReceiver receiver;
    private final int requestCode;
    private int resolveCount;
    @NotNull
    private final Runnable runnableRecord;
    private int secondScore;
    @NotNull
    private List<Integer> sentenceIndexList;
    @NotNull
    private final List<DubStatisticsBean> staList;
    private long startTime;
    @Nullable
    private String studentTaskBookID;
    @Nullable
    private String studentTaskID;
    @Nullable
    private StudyCenterListViewAdapter studyAdapter;
    private int textNum;
    private long textTime;
    @Nullable
    private TextToSpeechProxy textToSpeechProxy;
    @Nullable
    private Timer timer;
    private boolean toNext;
    @Nullable
    private String unBookPath;
    @Nullable
    private String userId;
    private int wordFrequency;

    public static /* synthetic */ void a(MakeBookActivity makeBookActivity, int i) {
    }

    public static final /* synthetic */ void access$dismissPubLoading(MakeBookActivity makeBookActivity) {
    }

    public static final /* synthetic */ void access$downloadBook(MakeBookActivity makeBookActivity, String str, String str2, String str3, int i, String str4, String str5) {
    }

    public static final /* synthetic */ void access$loadDataBook(MakeBookActivity makeBookActivity) {
    }

    public static final /* synthetic */ void access$play(MakeBookActivity makeBookActivity) {
    }

    public static final /* synthetic */ void access$playFavoriteAnim(MakeBookActivity makeBookActivity, boolean z) {
    }

    public static final /* synthetic */ void access$positionHide(MakeBookActivity makeBookActivity, String str, Integer num, int i) {
    }

    public static final /* synthetic */ void access$readUserAgreementFromAsset(MakeBookActivity makeBookActivity, String str, String str2, String str3) {
    }

    public static final /* synthetic */ void access$recogniseVolumeCallback(MakeBookActivity makeBookActivity, int i) {
    }

    public static final /* synthetic */ void access$setCacheSentenceIndex$p(MakeBookActivity makeBookActivity, int i) {
    }

    public static final /* synthetic */ void access$setColor$p(MakeBookActivity makeBookActivity, int i) {
    }

    public static final /* synthetic */ void access$setCurrentReadTimeTotal$p(MakeBookActivity makeBookActivity, long j) {
    }

    public static final /* synthetic */ void access$setCurrentSentence$p(MakeBookActivity makeBookActivity, int i) {
    }

    public static final /* synthetic */ void access$setCurrentTime$p(MakeBookActivity makeBookActivity, long j) {
    }

    public static final /* synthetic */ void access$setDuration$p(MakeBookActivity makeBookActivity, long j) {
    }

    public static final /* synthetic */ void access$setGLocalScoreThrNum$p(MakeBookActivity makeBookActivity, int i) {
    }

    public static final /* synthetic */ void access$setGetIsFavorite$p(MakeBookActivity makeBookActivity, int i) {
    }

    public static final /* synthetic */ void access$setGetLocalScoreThr$p(MakeBookActivity makeBookActivity, int i) {
    }

    public static final /* synthetic */ void access$setHideColor$p(MakeBookActivity makeBookActivity, int i) {
    }

    public static final /* synthetic */ void access$setIStartTime$p(MakeBookActivity makeBookActivity, long j) {
    }

    public static final /* synthetic */ void access$setKPassScore$p(MakeBookActivity makeBookActivity, int i) {
    }

    public static final /* synthetic */ void access$setMReadingText$p(MakeBookActivity makeBookActivity, String str) {
    }

    public static final /* synthetic */ void access$setPassCnt$p(MakeBookActivity makeBookActivity, int i) {
    }

    public static final /* synthetic */ void access$setPreviousPosition$p(MakeBookActivity makeBookActivity, int i) {
    }

    public static final /* synthetic */ void access$setTextToSpeechProxy$p(MakeBookActivity makeBookActivity, TextToSpeechProxy textToSpeechProxy) {
    }

    public static final /* synthetic */ void access$setToNext$p(MakeBookActivity makeBookActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setUnBookPath$p(MakeBookActivity makeBookActivity, String str) {
    }

    public static final /* synthetic */ void access$showPassDialog(MakeBookActivity makeBookActivity) {
    }

    public static final /* synthetic */ void access$stopXsEngineOutResult(MakeBookActivity makeBookActivity) {
    }

    public static final /* synthetic */ void access$updateDataReadStatus(MakeBookActivity makeBookActivity, int i) {
    }

    public static final /* synthetic */ void access$updateReadStatusByTimer(MakeBookActivity makeBookActivity) {
    }

    public static final /* synthetic */ void access$updateReadStatusNow(MakeBookActivity makeBookActivity) {
    }

    public static /* synthetic */ void b(MakeBookActivity makeBookActivity, Function0 function0, MediaPlayer mediaPlayer) {
    }

    private final void calculateStrNumAndTime(String str) {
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
    private final void checkCacheIndex() {
        /*
        r20 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.book.activity.MakeBookActivity.checkCacheIndex():void");
    }

    private final void downloadBook(String str, String str2, String str3, int i, String str4, String str5) {
    }

    public static /* synthetic */ void e(String str, MakeBookActivity makeBookActivity) {
    }

    public static /* synthetic */ void f(MakeBookActivity makeBookActivity) {
    }

    public static /* synthetic */ void g(MakeBookActivity makeBookActivity, int i) {
    }

    @SuppressLint({"DefaultLocale"})
    private final int getFiles(String str) {
        return 0;
    }

    private final DubBookViewMode getMViewModel() {
        return null;
    }

    private final void getReadBookPath(String str, String str2, String str3, String str4, int i, String str5, OnFileZipListener onFileZipListener) {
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
    @android.annotation.SuppressLint({"DefaultLocale"})
    private final int getSentenceNum(java.lang.String r23, int r24, java.lang.String r25, java.lang.String r26) {
        /*
        r22 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.book.activity.MakeBookActivity.getSentenceNum(java.lang.String, int, java.lang.String, java.lang.String):int");
    }

    public static /* synthetic */ void h(MakeBookActivity makeBookActivity, String str, MediaPlayer mediaPlayer) {
    }

    public static /* synthetic */ void i(MakeBookActivity makeBookActivity, String str, ObservableEmitter observableEmitter) {
    }

    /* renamed from: initData$lambda-3 */
    private static final void m131initData$lambda-3(MakeBookActivity makeBookActivity) {
    }

    public static /* synthetic */ void j(MakeBookActivity makeBookActivity) {
    }

    public static /* synthetic */ void k(MakeBookActivity makeBookActivity, MediaPlayer mediaPlayer) {
    }

    private final void largeNeedScroll(Integer num, double d, Integer num2) {
    }

    /* renamed from: largeNeedScroll$lambda-13 */
    private static final void m132largeNeedScroll$lambda-13(MakeBookActivity makeBookActivity, int i) {
    }

    /* renamed from: largeNeedScroll$lambda-13$lambda-12 */
    private static final void m133largeNeedScroll$lambda-13$lambda-12(MakeBookActivity makeBookActivity, int i) {
    }

    private final void loadDataBook() {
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
    private final void play() {
        /*
        r18 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.book.activity.MakeBookActivity.play():void");
    }

    /* renamed from: play$lambda-19 */
    private static final void m134play$lambda-19(MakeBookActivity makeBookActivity, String str, ObservableEmitter observableEmitter) {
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
    /* renamed from: play$lambda-29$lambda-27 */
    private static final void m135play$lambda-29$lambda-27(com.tpln.dub.book.activity.MakeBookActivity r2, java.lang.String r3, android.media.MediaPlayer r4) {
        /*
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.book.activity.MakeBookActivity.play$lambda-29$lambda-27(com.tpln.dub.book.activity.MakeBookActivity, java.lang.String, android.media.MediaPlayer):void");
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
    /* renamed from: play$lambda-29$lambda-28 */
    private static final boolean m136play$lambda-29$lambda-28(com.tpln.dub.book.activity.MakeBookActivity r1, java.lang.String r2, android.media.MediaPlayer r3, int r4, int r5) {
        /*
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.book.activity.MakeBookActivity.play$lambda-29$lambda-28(com.tpln.dub.book.activity.MakeBookActivity, java.lang.String, android.media.MediaPlayer, int, int):boolean");
    }

    @SuppressLint({"ObjectAnimatorBinding"})
    private final void playFavoriteAnim(boolean z) {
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
    private final void playNotification(java.lang.String r9, kotlin.jvm.functions.Function0<kotlin.Unit> r10) {
        /*
        r8 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.book.activity.MakeBookActivity.playNotification(java.lang.String, kotlin.jvm.functions.Function0):void");
    }

    /* renamed from: playNotification$lambda-30 */
    private static final void m137playNotification$lambda-30(MakeBookActivity makeBookActivity, MediaPlayer mediaPlayer) {
    }

    /* renamed from: playNotification$lambda-31 */
    private static final void m138playNotification$lambda-31(MakeBookActivity makeBookActivity, Function0 function0, MediaPlayer mediaPlayer) {
    }

    /* renamed from: playNotification$lambda-32 */
    private static final boolean m139playNotification$lambda-32(MakeBookActivity makeBookActivity, Function0 function0, MediaPlayer mediaPlayer, int i, int i2) {
        return false;
    }

    private final void positionHide(String str, Integer num, int i) {
    }

    private final void procReadOver(boolean z) {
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
    @android.annotation.SuppressLint({"StaticFieldLeak"})
    private final void readUserAgreementFromAsset(java.lang.String r13, java.lang.String r14, java.lang.String r15) {
        /*
        r12 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.book.activity.MakeBookActivity.readUserAgreementFromAsset(java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* renamed from: readUserAgreementFromAsset$lambda-7 */
    private static final void m140readUserAgreementFromAsset$lambda-7(String str, MakeBookActivity makeBookActivity) {
    }

    private final void recogniseVolumeCallback(int i) {
    }

    private final int removeReadedBook(String str) {
        return 0;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:3:0x0002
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
    private final int removeReadedBookZIP(java.lang.String r10) {
        /*
        r9 = this;
        r0 = 0;
        return r0;	 Catch:{ Exception -> 0x00d0 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.book.activity.MakeBookActivity.removeReadedBookZIP(java.lang.String):int");
    }

    /* renamed from: runnableRecord$lambda-0 */
    private static final void m141runnableRecord$lambda-0(MakeBookActivity makeBookActivity) {
    }

    private final void setFavoriteStatus() {
    }

    private final void showExitDialog() {
    }

    private final void showPassDialog() {
    }

    private final void startXS(String str) {
    }

    private final void stopXsEngineOutResult() {
    }

    private final void timerTaskUpdate() {
    }

    private final void timerTaskUpdateCancel() {
    }

    private final void updateDataReadStatus(int i) {
    }

    private final void updateReadStatusByTimer() {
    }

    private final void updateReadStatusNow() {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    public void allSentence(@Nullable String str) {
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public void finish() {
    }

    public int getLayoutId() {
        return 0;
    }

    @Nullable
    public final StringBuilder getPlayProgressStringBuilder() {
        return null;
    }

    @NotNull
    public final BroadcastReceiver getReceiver() {
        return null;
    }

    public void initArgus() {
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

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
    }

    public void onBackPressed() {
    }

    @SensorsDataInstrumented
    public void onClick(@NotNull View view) {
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
        r10 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.book.activity.MakeBookActivity.onDestroy():void");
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
    public void onPause() {
        /*
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.book.activity.MakeBookActivity.onPause():void");
    }

    protected void onResume() {
    }

    public final void setPlayProgressStringBuilder(@Nullable StringBuilder stringBuilder) {
    }

    public final void setReceiver(@NotNull BroadcastReceiver broadcastReceiver) {
    }

    public final void setStartReading(boolean z) {
    }

    @NotNull
    public String setTag() {
        return null;
    }
}