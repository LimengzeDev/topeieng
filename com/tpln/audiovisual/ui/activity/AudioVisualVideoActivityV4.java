package com.tpln.audiovisual.ui.activity;

import android.animation.AnimatorSet;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.player.IPlayer.OnSeekCompleteListener;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.readapp.audiovisual.ui.video.QIMNewAliyunVodPlayerView;
import com.tpln.audiovisual.GameVideoCacheMode;
import com.tpln.audiovisual.databinding.ActivityAudioVisualVideoV4Binding;
import com.tpln.audiovisual.model.EpisodeDetailMode;
import com.tpln.audiovisual.model.ReadingDataVo;
import com.tpln.audiovisual.ui.assistant.AssistantAudioVisualVideo;
import com.tpln.audiovisual.ui.databases.VideoRecordV4;
import com.tpln.audiovisual.ui.dialog.TicketDialog;
import com.tpln.audiovisual.ui.dialog.VolumeDialog;
import com.tpln.audiovisual.ui.utils.VolumeChangeUtil;
import com.tpln.audiovisual.viewmodel.AudioVisualGameViewModel;
import com.tpln.audiovisual.viewmodel.FollowReadViewModel;
import com.tpln.audiovisual.viewmodel.FollowReadViewModel.Res;
import com.tpln.core.router.provider.SmartGoHomeService;
import com.tpln.core.utils.ScreenStatusListener;
import com.tpln.core.utils.net.NetChangeWatcher;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.view.dialog.EnCommonTipsDialog;
import com.tpln.view.dialog.MedSkipDialog;
import com.tpln.webview.HomeKeyReceiver;
import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Metadata;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "视听视频主页", path = "/audiovisual/start_play")
@Metadata(d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002ê\u0001B\u0005¢\u0006\u0002\u0010\u0004J\n\u0010\u0001\u001a\u00030\u0001H\u0002J\n\u0010\u0001\u001a\u00030\u0001H\u0002J\u0011\u0010\u0001\u001a\u00030\u00012\u0007\u0010\u0001\u001a\u00020\nJ\n\u0010\u0001\u001a\u00030\u0001H\u0016J\u0011\u0010\u0001\u001a\u00030\u00012\u0007\u0010\u0001\u001a\u00020\u0011J\n\u0010\u0001\u001a\u00030\u0001H\u0002J\u001d\u0010\u0001\u001a\u00030\u00012\u000b\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0003\u0010\u0001J\n\u0010\u0001\u001a\u00030\u0001H\u0002J\n\u0010\u0001\u001a\u00030\u0001H\u0002J\u0013\u0010\u0001\u001a\u00030\u00012\u0007\u0010\u0001\u001a\u00020<H\u0002J\n\u0010\u0001\u001a\u00030\u0001H\u0002J\u0015\u0010\u0001\u001a\u00030\u00012\t\u0010\u0001\u001a\u0004\u0018\u00010<H\u0002J\n\u0010\u0001\u001a\u00030\u0001H\u0002J\u0013\u0010\u0001\u001a\u00030\u00012\u0007\u0010\u0001\u001a\u00020\u0011H\u0002J\n\u0010\u0001\u001a\u00030\u0001H\u0016J\u0013\u0010\u0001\u001a\u00030\u00012\u0007\u0010\u0001\u001a\u00020\rH\u0002J\n\u0010\u0001\u001a\u00030\u0001H\u0002J\t\u0010 \u0001\u001a\u00020\u0006H\u0016J\u0015\u0010¡\u0001\u001a\u00030\u00012\t\u0010¢\u0001\u001a\u0004\u0018\u00010\nH\u0002J\t\u0010£\u0001\u001a\u00020\u0011H\u0002J\n\u0010¤\u0001\u001a\u00030¥\u0001H\u0002J\b\u0010¦\u0001\u001a\u00030\u0001J\n\u0010§\u0001\u001a\u00030\u0001H\u0002J\n\u0010¨\u0001\u001a\u00030\u0001H\u0002J\n\u0010©\u0001\u001a\u00030\u0001H\u0002J\n\u0010ª\u0001\u001a\u00030\u0001H\u0016J\u001e\u0010«\u0001\u001a\u00030\u00012\t\u0010\u0001\u001a\u0004\u0018\u00010<2\u0007\u0010¬\u0001\u001a\u00020\u0006H\u0002J\n\u0010­\u0001\u001a\u00030\u0001H\u0002J\n\u0010®\u0001\u001a\u00030\u0001H\u0016J\n\u0010¯\u0001\u001a\u00030\u0001H\u0002J\u0014\u0010°\u0001\u001a\u00030\u00012\b\u0010±\u0001\u001a\u00030\u0001H\u0002J\u0013\u0010²\u0001\u001a\u00030\u00012\u0007\u0010\u0001\u001a\u00020<H\u0002J\n\u0010³\u0001\u001a\u00030\u0001H\u0002J\n\u0010´\u0001\u001a\u00030\u0001H\u0016J\b\u0010µ\u0001\u001a\u00030\u0001J\t\u0010¶\u0001\u001a\u00020\rH\u0016J\t\u0010·\u0001\u001a\u00020\rH\u0002J\t\u0010¸\u0001\u001a\u00020\u0011H\u0016J\n\u0010¹\u0001\u001a\u00030\u0001H\u0002J\u0016\u0010º\u0001\u001a\u00030\u00012\n\u0010»\u0001\u001a\u0005\u0018\u00010¼\u0001H\u0014J\n\u0010½\u0001\u001a\u00030\u0001H\u0014J\u001e\u0010¾\u0001\u001a\u00020\r2\u0007\u0010¿\u0001\u001a\u00020\u00062\n\u0010À\u0001\u001a\u0005\u0018\u00010Á\u0001H\u0016J\u0016\u0010Â\u0001\u001a\u00030\u00012\n\u0010Ã\u0001\u001a\u0005\u0018\u00010Ä\u0001H\u0014J\n\u0010Å\u0001\u001a\u00030\u0001H\u0014J\n\u0010Æ\u0001\u001a\u00030\u0001H\u0014J\b\u0010Ç\u0001\u001a\u00030\u0001J\b\u0010È\u0001\u001a\u00030\u0001J\n\u0010É\u0001\u001a\u00030\u0001H\u0002J\n\u0010Ê\u0001\u001a\u00030\u0001H\u0002J\u0013\u0010Ë\u0001\u001a\u00030\u00012\u0007\u0010Ì\u0001\u001a\u00020\nH\u0002J\n\u0010Í\u0001\u001a\u00030\u0001H\u0002J\n\u0010Î\u0001\u001a\u00030\u0001H\u0002J\n\u0010Ï\u0001\u001a\u00030\u0001H\u0002J\n\u0010Ð\u0001\u001a\u00030\u0001H\u0002J\n\u0010Ñ\u0001\u001a\u00030\u0001H\u0002J\u0011\u0010Ò\u0001\u001a\u00030\u00012\u0007\u0010Ó\u0001\u001a\u00020\u0006J\n\u0010Ô\u0001\u001a\u00030\u0001H\u0016J\u0013\u0010Õ\u0001\u001a\u00030\u00012\u0007\u0010Ö\u0001\u001a\u00020\u0011H\u0016J\b\u0010×\u0001\u001a\u00030\u0001J\u0013\u0010Ø\u0001\u001a\u00030\u00012\u0007\u0010\u0001\u001a\u00020<H\u0002J\u0017\u0010Ù\u0001\u001a\u00030\u00012\u000b\b\u0002\u0010Ú\u0001\u001a\u0004\u0018\u00010\nH\u0002J\n\u0010Û\u0001\u001a\u00030\u0001H\u0002J\u0013\u0010Ü\u0001\u001a\u00030\u00012\u0007\u0010Ý\u0001\u001a\u00020lH\u0002J\n\u0010Þ\u0001\u001a\u00030\u0001H\u0002J\n\u0010ß\u0001\u001a\u00030\u0001H\u0002J\n\u0010à\u0001\u001a\u00030\u0001H\u0002J\b\u0010á\u0001\u001a\u00030\u0001J\n\u0010â\u0001\u001a\u00030\u0001H\u0002J\n\u0010ã\u0001\u001a\u00030\u0001H\u0002J\n\u0010ä\u0001\u001a\u00030\u0001H\u0002J\u0013\u0010å\u0001\u001a\u00030\u00012\u0007\u0010æ\u0001\u001a\u00020\nH\u0002J\n\u0010ç\u0001\u001a\u00030\u0001H\u0002J\n\u0010è\u0001\u001a\u00030\u0001H\u0002J\n\u0010é\u0001\u001a\u00030\u0001H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006XD¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006XD¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nXD¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006XD¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u00020#X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u001b\u00100\u001a\u0002018BX\u0002¢\u0006\f\n\u0004\b4\u0010\u0018\u001a\u0004\b2\u00103R\u0010\u00105\u001a\u0004\u0018\u000106X\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X.¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020GX\u0004¢\u0006\u0002\n\u0000R\u001c\u0010H\u001a\u0004\u0018\u00010IX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0010\u0010N\u001a\u0004\u0018\u00010OX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010P\u001a\u0004\u0018\u00010QX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0010\u0010V\u001a\u0004\u0018\u000106X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u00010YX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020[X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0006XD¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010c\u001a\u0004\u0018\u00010dX\u000e¢\u0006\u0002\n\u0000R\u001d\u0010e\u001a\u0004\u0018\u00010f8BX\u0002¢\u0006\f\n\u0004\bi\u0010\u0018\u001a\u0004\bg\u0010hR\u0014\u0010j\u001a\b\u0012\u0004\u0012\u00020l0kX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010o\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010p\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010q\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u0010\u0010v\u001a\u0004\u0018\u000106X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010x\u001a\u00020y8BX\u0002¢\u0006\f\n\u0004\b|\u0010\u0018\u001a\u0004\bz\u0010{R\u0010\u0010}\u001a\u0004\u0018\u00010~X\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001a\u0005\u0018\u00010\u0001X\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0001\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0001\u001a\u0005\u0018\u00010\u0001X\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0001\u001a\u00020[X\u0004¢\u0006\u0002\n\u0000¨\u0006ë\u0001"}, d2 = {"Lcom/tpln/audiovisual/ui/activity/AudioVisualVideoActivityV4;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/audiovisual/databinding/ActivityAudioVisualVideoV4Binding;", "Lme/jessyan/autosize/internal/CancelAdapt;", "()V", "COUNT_DOWN_TIME", "", "COUNT_DOWN_TYPE1", "COUNT_UP_TYPE2", "TAG", "", "TIMER_DELAY_TIME", "enableNativeLog", "", "isGuideShowing", "isInitOk", "lastPts", "", "mAgeLessTwo", "mAssistant", "Lcom/tpln/audiovisual/ui/assistant/AssistantAudioVisualVideo;", "getMAssistant", "()Lcom/tpln/audiovisual/ui/assistant/AssistantAudioVisualVideo;", "mAssistant$delegate", "Lkotlin/Lazy;", "mAudioPlayer", "Landroid/media/MediaPlayer;", "mAudioSource", "mBeforeSrtEndPts", "mBtnContinue", "Landroid/widget/TextView;", "mBtnKnown", "mBtnSexAnimatorSet", "Landroid/animation/AnimatorSet;", "mCacheMode", "Lcom/tpln/audiovisual/GameVideoCacheMode;", "getMCacheMode", "()Lcom/tpln/audiovisual/GameVideoCacheMode;", "setMCacheMode", "(Lcom/tpln/audiovisual/GameVideoCacheMode;)V", "mClickPauseBtn", "mCurrentDialogStatus", "mCurrentPass", "mCurrentProgress", "mCurrentSendType", "mCurrentSrtEndPts", "mCurrentSrtIndex", "mCurrentSrtStartPts", "mDownSrtViewModel", "Lcom/tpln/audiovisual/viewmodel/FollowReadViewModel;", "getMDownSrtViewModel", "()Lcom/tpln/audiovisual/viewmodel/FollowReadViewModel;", "mDownSrtViewModel$delegate", "mExitDialog", "Lcom/tpln/audiovisual/ui/dialog/TicketDialog;", "mExitType", "mFlagCanNext", "mFlagFinishedVideoPart", "mFlagHasStart", "mGameEntryStepData", "Lcom/tpln/audiovisual/model/EpisodeDetailMode;", "mGuideShowed", "mHomeKeyReceiver", "Lcom/tpln/webview/HomeKeyReceiver;", "mInValidTime", "Ljava/util/concurrent/atomic/AtomicInteger;", "mIsFavorite", "mIsOpeningOtherPage", "mIsPrepared", "mLastVideoPosition", "mLock", "Ljava/util/concurrent/Semaphore;", "mMedSkipDialog", "Lcom/tpln/view/dialog/MedSkipDialog;", "getMMedSkipDialog", "()Lcom/tpln/view/dialog/MedSkipDialog;", "setMMedSkipDialog", "(Lcom/tpln/view/dialog/MedSkipDialog;)V", "mNetChangeWatcher", "Lcom/tpln/core/utils/net/NetChangeWatcher;", "mNetWifiDialog", "Lcom/tpln/view/dialog/EnCommonTipsDialog;", "getMNetWifiDialog", "()Lcom/tpln/view/dialog/EnCommonTipsDialog;", "setMNetWifiDialog", "(Lcom/tpln/view/dialog/EnCommonTipsDialog;)V", "mNextGuideDialog", "mNextSrtStartPts", "mNoClickDialog", "Landroid/app/Dialog;", "mPlannerReceiver", "Landroid/content/BroadcastReceiver;", "mPlayEndTime", "mPlayStartTime", "mPlayStatusWhenPause", "mPlayTime", "mPrePageOrientation", "mRetrySettlementMax", "mRetrySettlementTimes", "mScreenStatusController", "Lcom/tpln/core/utils/ScreenStatusListener;", "mSmartService", "Lcom/tpln/core/router/provider/SmartGoHomeService;", "getMSmartService", "()Lcom/tpln/core/router/provider/SmartGoHomeService;", "mSmartService$delegate", "mSrtList", "", "Lcom/tpln/audiovisual/model/ReadingDataVo;", "mTotalInValidTime", "mTotalStudyTime", "mTvCountDown", "mTvCountUp", "mUsePreloadAndResAvailable", "getMUsePreloadAndResAvailable", "()Z", "setMUsePreloadAndResAvailable", "(Z)V", "mVideoChangeModeDialog", "mVideoUrl", "mViewModel", "Lcom/tpln/audiovisual/viewmodel/AudioVisualGameViewModel;", "getMViewModel", "()Lcom/tpln/audiovisual/viewmodel/AudioVisualGameViewModel;", "mViewModel$delegate", "mVolumeChangeUtil", "Lcom/tpln/audiovisual/ui/utils/VolumeChangeUtil;", "mVolumeDialog", "Lcom/tpln/audiovisual/ui/dialog/VolumeDialog;", "onResumeTimes", "qimVideoAliyun", "Lcom/tope365/readapp/audiovisual/ui/video/QIMNewAliyunVodPlayerView;", "receiver", "backToMedHome", "", "backVideo", "bindTrackMedSkipNew", "trackCodeParam", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "calculateVideoPlayTime", "mCurrentPosition", "checkGuide", "clickNext", "changeMode", "(Ljava/lang/Integer;)V", "clickSendDelayed", "completeOnce", "dealEpisodeData", "episodeDetailMode", "delInvalidCacheLog", "downLoadSrt", "entryStepData", "exitBindTrack", "findCurrentSrt", "pts", "finish", "firstPrepared", "skipAutoPlay", "getExtras", "getLayoutId", "getNextStepData", "nextAudioVisualEpisodeId", "getValidTime", "getVideoRecordV4", "Lcom/tpln/audiovisual/ui/databases/VideoRecordV4;", "hidLoadingView", "hideBottomUIMenu", "hideGuide", "hideKeyDown", "initData", "initIntentData", "prePageOrientation", "initNoClickDialog", "initObserve", "initPlayer", "initPlayerViewListener", "player", "initStepData", "initSysHomeListener", "initView", "initVolumeListener", "isKeepScreenOn", "isWifi", "keepScreenOnSpaceTime", "needContinuePlay", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onNewIntent", "intent", "Landroid/content/Intent;", "onPause", "onResume", "onVideoPause", "onVideoPlaying", "pauseGame", "pauseVideo", "playNotification", "path", "registPlannerReceiver", "registerScreen", "releaseGuideAudio", "resetSrtData", "resumeGame", "sendVideoLog", "type", "sensorsExposure", "sensorsLeave", "duration", "setListener", "setPlayerResource", "settlementForMedSkip", "skipType", "showChangeModeDialog", "showCurrentSrt", "currSrt", "showExitDialog", "showGuide", "showGuideDialog", "showLoadingView", "showMedSkipDialog", "showNetErrorDialog", "showNoClick", "showTipDialog", "alertText", "skipPrePageOrientationFinish", "trackGuid", "unregisterScreen", "MySeekCompleteListener", "audiovisual_englishDebug"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: AudioVisualVideoActivityV4.kt */
public final class AudioVisualVideoActivityV4 extends UiStateActivity<ActivityAudioVisualVideoV4Binding> implements CancelAdapt {
    private final int COUNT_DOWN_TIME;
    private final int COUNT_DOWN_TYPE1;
    private final int COUNT_UP_TYPE2;
    @NotNull
    private final String TAG;
    private final int TIMER_DELAY_TIME;
    private boolean enableNativeLog;
    private int isGuideShowing;
    private boolean isInitOk;
    private long lastPts;
    private boolean mAgeLessTwo;
    @NotNull
    private final Lazy mAssistant$delegate;
    @Nullable
    private MediaPlayer mAudioPlayer;
    @NotNull
    private String mAudioSource;
    private long mBeforeSrtEndPts;
    @Nullable
    private TextView mBtnContinue;
    @Nullable
    private TextView mBtnKnown;
    @Nullable
    private AnimatorSet mBtnSexAnimatorSet;
    @NotNull
    private GameVideoCacheMode mCacheMode;
    private boolean mClickPauseBtn;
    private int mCurrentDialogStatus;
    private int mCurrentPass;
    private long mCurrentProgress;
    private int mCurrentSendType;
    private long mCurrentSrtEndPts;
    private int mCurrentSrtIndex;
    private long mCurrentSrtStartPts;
    @NotNull
    private final Lazy mDownSrtViewModel$delegate;
    @Nullable
    private TicketDialog mExitDialog;
    private int mExitType;
    private volatile boolean mFlagCanNext;
    private volatile boolean mFlagFinishedVideoPart;
    private boolean mFlagHasStart;
    private EpisodeDetailMode mGameEntryStepData;
    private boolean mGuideShowed;
    @Nullable
    private HomeKeyReceiver mHomeKeyReceiver;
    @NotNull
    private final AtomicInteger mInValidTime;
    private int mIsFavorite;
    private boolean mIsOpeningOtherPage;
    private volatile boolean mIsPrepared;
    private long mLastVideoPosition;
    @NotNull
    private final Semaphore mLock;
    @Nullable
    private MedSkipDialog mMedSkipDialog;
    @Nullable
    private NetChangeWatcher mNetChangeWatcher;
    @Nullable
    private EnCommonTipsDialog mNetWifiDialog;
    @Nullable
    private TicketDialog mNextGuideDialog;
    private long mNextSrtStartPts;
    @Nullable
    private Dialog mNoClickDialog;
    @NotNull
    private final BroadcastReceiver mPlannerReceiver;
    private long mPlayEndTime;
    private long mPlayStartTime;
    private boolean mPlayStatusWhenPause;
    private volatile long mPlayTime;
    private int mPrePageOrientation;
    private final int mRetrySettlementMax;
    private int mRetrySettlementTimes;
    @Nullable
    private ScreenStatusListener mScreenStatusController;
    @NotNull
    private final Lazy mSmartService$delegate;
    @NotNull
    private final List<ReadingDataVo> mSrtList;
    private long mTotalInValidTime;
    private long mTotalStudyTime;
    @Nullable
    private TextView mTvCountDown;
    @Nullable
    private TextView mTvCountUp;
    private boolean mUsePreloadAndResAvailable;
    @Nullable
    private TicketDialog mVideoChangeModeDialog;
    @NotNull
    private String mVideoUrl;
    @NotNull
    private final Lazy mViewModel$delegate;
    @Nullable
    private VolumeChangeUtil mVolumeChangeUtil;
    @Nullable
    private VolumeDialog mVolumeDialog;
    private int onResumeTimes;
    @Nullable
    private QIMNewAliyunVodPlayerView qimVideoAliyun;
    @NotNull
    private final BroadcastReceiver receiver;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/tpln/audiovisual/ui/activity/AudioVisualVideoActivityV4$MySeekCompleteListener;", "Lcom/aliyun/player/IPlayer$OnSeekCompleteListener;", "(Lcom/tpln/audiovisual/ui/activity/AudioVisualVideoActivityV4;)V", "onSeekComplete", "", "audiovisual_englishDebug"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: AudioVisualVideoActivityV4.kt */
    private final class MySeekCompleteListener implements OnSeekCompleteListener {
        final /* synthetic */ AudioVisualVideoActivityV4 this$0;

        public MySeekCompleteListener(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
        }

        public void onSeekComplete() {
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: AudioVisualVideoActivityV4.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GameVideoCacheMode.values().length];
            iArr[GameVideoCacheMode.CACHE_STATUS_NORMAL.ordinal()] = 1;
            iArr[GameVideoCacheMode.CACHE_STATUS_LOCAL.ordinal()] = 2;
            iArr[GameVideoCacheMode.CACHE_STATUS_VIDEO_CACHE.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void a(View view) {
    }

    public static final /* synthetic */ void access$backVideo(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static final /* synthetic */ void access$clickNext(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, Integer num) {
    }

    public static final /* synthetic */ void access$clickSendDelayed(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static final /* synthetic */ void access$completeOnce(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static final /* synthetic */ void access$delInvalidCacheLog(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static final /* synthetic */ void access$exitBindTrack(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static final /* synthetic */ void access$findCurrentSrt(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, long j) {
    }

    public static final /* synthetic */ void access$firstPrepared(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, boolean z) {
    }

    public static final /* synthetic */ void access$hideBottomUIMenu(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static final /* synthetic */ void access$hideKeyDown(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static final /* synthetic */ void access$initPlayer(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static final /* synthetic */ void access$initStepData(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, EpisodeDetailMode episodeDetailMode) {
    }

    public static final /* synthetic */ void access$needContinuePlay(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static final /* synthetic */ void access$pauseGame(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static final /* synthetic */ void access$pauseVideo(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static final /* synthetic */ void access$resetSrtData(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static final /* synthetic */ void access$resumeGame(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static final /* synthetic */ void access$setGuideShowing$p(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, int i) {
    }

    public static final /* synthetic */ void access$setMCurrentDialogStatus$p(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, int i) {
    }

    public static final /* synthetic */ void access$setMCurrentProgress$p(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, long j) {
    }

    public static final /* synthetic */ void access$setMCurrentSendType$p(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, int i) {
    }

    public static final /* synthetic */ void access$setMExitType$p(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, int i) {
    }

    public static final /* synthetic */ void access$setMFlagCanNext$p(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, boolean z) {
    }

    public static final /* synthetic */ void access$setMFlagHasStart$p(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, boolean z) {
    }

    public static final /* synthetic */ void access$setMHomeKeyReceiver$p(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, HomeKeyReceiver homeKeyReceiver) {
    }

    public static final /* synthetic */ void access$setMPlayStartTime$p(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, long j) {
    }

    public static final /* synthetic */ void access$setMPlayTime$p(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, long j) {
    }

    public static final /* synthetic */ void access$setMRetrySettlementTimes$p(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, int i) {
    }

    public static final /* synthetic */ void access$setMTotalInValidTime$p(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, long j) {
    }

    public static final /* synthetic */ void access$setMTotalStudyTime$p(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, long j) {
    }

    public static final /* synthetic */ void access$settlementForMedSkip(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, String str) {
    }

    public static final /* synthetic */ void access$showChangeModeDialog(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static final /* synthetic */ void access$showExitDialog(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static final /* synthetic */ void access$showMedSkipDialog(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static final /* synthetic */ void access$showNoClick(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static final /* synthetic */ void access$skipPrePageOrientationFinish(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static final /* synthetic */ void access$trackGuid(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static /* synthetic */ void b(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, Result result) {
    }

    private final void backToMedHome() {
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
    private final void backVideo() {
        /*
        r7 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.audiovisual.ui.activity.AudioVisualVideoActivityV4.backVideo():void");
    }

    public static /* synthetic */ void c(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, Result result) {
    }

    private final void checkGuide() {
    }

    /* renamed from: checkGuide$lambda-10$lambda-9 */
    private static final void m73checkGuide$lambda-10$lambda-9(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    /* renamed from: checkGuide$lambda-8 */
    private static final void m74checkGuide$lambda-8(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    private final void clickNext(Integer num) {
    }

    static /* synthetic */ void clickNext$default(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, Integer num, int i, Object obj) {
    }

    private final void clickSendDelayed() {
    }

    private final void completeOnce() {
    }

    public static /* synthetic */ void d(boolean z, AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    private final void dealEpisodeData(EpisodeDetailMode episodeDetailMode) {
    }

    private final void delInvalidCacheLog() {
    }

    private final void downLoadSrt(EpisodeDetailMode episodeDetailMode) {
    }

    public static /* synthetic */ void e(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, MediaPlayer mediaPlayer) {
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
    private final void exitBindTrack() {
        /*
        r15 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.audiovisual.ui.activity.AudioVisualVideoActivityV4.exitBindTrack():void");
    }

    public static /* synthetic */ void f(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, MediaPlayer mediaPlayer) {
    }

    private final void findCurrentSrt(long j) {
    }

    private final void firstPrepared(boolean z) {
    }

    /* renamed from: firstPrepared$lambda-19 */
    private static final void m75firstPrepared$lambda-19(boolean z, AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    public static /* synthetic */ void g(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, Result result) {
    }

    private final Bundle getExtras() {
        return;
    }

    private final AssistantAudioVisualVideo getMAssistant() {
        return null;
    }

    private final FollowReadViewModel getMDownSrtViewModel() {
        return null;
    }

    private final SmartGoHomeService getMSmartService() {
        return null;
    }

    private final AudioVisualGameViewModel getMViewModel() {
        return null;
    }

    private final void getNextStepData(String str) {
    }

    private final long getValidTime() {
        return 0;
    }

    private final VideoRecordV4 getVideoRecordV4() {
        return null;
    }

    public static /* synthetic */ void h(QIMNewAliyunVodPlayerView qIMNewAliyunVodPlayerView, boolean z) {
    }

    private final void hideBottomUIMenu() {
    }

    private final void hideGuide() {
    }

    private final void hideKeyDown() {
    }

    public static /* synthetic */ void i(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    private final void initIntentData(EpisodeDetailMode episodeDetailMode, int i) {
    }

    private final void initNoClickDialog() {
    }

    /* renamed from: initObserve$lambda-21 */
    private static final void m76initObserve$lambda-21(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, Result result) {
    }

    /* renamed from: initObserve$lambda-22 */
    private static final void m77initObserve$lambda-22(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, Result result) {
    }

    /* renamed from: initObserve$lambda-23 */
    private static final void m78initObserve$lambda-23(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, Result result) {
    }

    /* renamed from: initObserve$lambda-27 */
    private static final void m79initObserve$lambda-27(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, Result result) {
    }

    /* renamed from: initObserve$lambda-31 */
    private static final void m80initObserve$lambda-31(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, Result result) {
    }

    /* renamed from: initObserve$lambda-32 */
    private static final void m81initObserve$lambda-32(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, Res res) {
    }

    private final void initPlayer() {
    }

    private final void initPlayerViewListener(QIMNewAliyunVodPlayerView qIMNewAliyunVodPlayerView) {
    }

    /* renamed from: initPlayerViewListener$lambda-5 */
    private static final void m82initPlayerViewListener$lambda-5(QIMNewAliyunVodPlayerView qIMNewAliyunVodPlayerView, boolean z) {
    }

    /* renamed from: initPlayerViewListener$lambda-6 */
    private static final void m83initPlayerViewListener$lambda-6(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    private final void initStepData(EpisodeDetailMode episodeDetailMode) {
    }

    private final void initSysHomeListener() {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-2 */
    private static final void m84initView$lambda-2(View view) {
    }

    /* renamed from: initView$lambda-3 */
    private static final boolean m85initView$lambda-3(View view, MotionEvent motionEvent) {
        return false;
    }

    private final boolean isWifi() {
        return false;
    }

    public static /* synthetic */ void j(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, Res res) {
    }

    public static /* synthetic */ void k(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, Result result) {
    }

    public static /* synthetic */ void m(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, Result result) {
    }

    public static /* synthetic */ void n(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    private final void needContinuePlay() {
    }

    public static /* synthetic */ void p(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    private final void pauseGame() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0001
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
    private final void pauseVideo() {
        /*
        r2 = this;
        return;	 Catch:{ Exception -> 0x000e }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.audiovisual.ui.activity.AudioVisualVideoActivityV4.pauseVideo():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0001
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
    private final void playNotification(java.lang.String r8) {
        /*
        r7 = this;
        return;	 Catch:{ Exception -> 0x0075 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.audiovisual.ui.activity.AudioVisualVideoActivityV4.playNotification(java.lang.String):void");
    }

    /* renamed from: playNotification$lambda-12 */
    private static final void m86playNotification$lambda-12(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, MediaPlayer mediaPlayer) {
    }

    /* renamed from: playNotification$lambda-14 */
    private static final void m87playNotification$lambda-14(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, MediaPlayer mediaPlayer) {
    }

    /* renamed from: playNotification$lambda-16 */
    private static final boolean m88playNotification$lambda-16(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, MediaPlayer mediaPlayer, int i, int i2) {
        return false;
    }

    public static /* synthetic */ void q(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    private final void registPlannerReceiver() {
    }

    private final void registerScreen() {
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
    private final void releaseGuideAudio() {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.audiovisual.ui.activity.AudioVisualVideoActivityV4.releaseGuideAudio():void");
    }

    private final void resetSrtData() {
    }

    private final void resumeGame() {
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
    private final void setPlayerResource(com.tpln.audiovisual.model.EpisodeDetailMode r18) {
        /*
        r17 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.audiovisual.ui.activity.AudioVisualVideoActivityV4.setPlayerResource(com.tpln.audiovisual.model.EpisodeDetailMode):void");
    }

    private final void settlementForMedSkip(String str) {
    }

    static /* synthetic */ void settlementForMedSkip$default(AudioVisualVideoActivityV4 audioVisualVideoActivityV4, String str, int i, Object obj) {
    }

    private final void showChangeModeDialog() {
    }

    private final void showCurrentSrt(ReadingDataVo readingDataVo) {
    }

    private final void showExitDialog() {
    }

    private final void showGuide() {
    }

    /* renamed from: showGuide$lambda-11 */
    private static final void m89showGuide$lambda-11(AudioVisualVideoActivityV4 audioVisualVideoActivityV4) {
    }

    private final void showGuideDialog() {
    }

    private final void showMedSkipDialog() {
    }

    private final void showNetErrorDialog() {
    }

    private final void showNoClick() {
    }

    private final void showTipDialog(String str) {
    }

    private final void skipPrePageOrientationFinish() {
    }

    private final void trackGuid() {
    }

    private final void unregisterScreen() {
    }

    public final void bindTrackMedSkipNew(@NotNull String str) {
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public final void calculateVideoPlayTime(long j) {
    }

    public void finish() {
    }

    public int getLayoutId() {
        return 0;
    }

    @NotNull
    public final GameVideoCacheMode getMCacheMode() {
        return null;
    }

    @Nullable
    public final MedSkipDialog getMMedSkipDialog() {
        return null;
    }

    @Nullable
    public final EnCommonTipsDialog getMNetWifiDialog() {
        return null;
    }

    public final boolean getMUsePreloadAndResAvailable() {
        return false;
    }

    public final void hidLoadingView() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public final void initVolumeListener() {
    }

    public boolean isKeepScreenOn() {
        return true;
    }

    public long keepScreenOnSpaceTime() {
        return 0;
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
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.audiovisual.ui.activity.AudioVisualVideoActivityV4.onDestroy():void");
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    protected void onNewIntent(@Nullable Intent intent) {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    public final void onVideoPause() {
    }

    public final void onVideoPlaying() {
    }

    public final void sendVideoLog(int i) {
    }

    public void sensorsExposure() {
    }

    public void sensorsLeave(long j) {
    }

    public final void setListener() {
    }

    public final void setMCacheMode(@NotNull GameVideoCacheMode gameVideoCacheMode) {
    }

    public final void setMMedSkipDialog(@Nullable MedSkipDialog medSkipDialog) {
    }

    public final void setMNetWifiDialog(@Nullable EnCommonTipsDialog enCommonTipsDialog) {
    }

    public final void setMUsePreloadAndResAvailable(boolean z) {
    }

    public final void showLoadingView() {
    }
}