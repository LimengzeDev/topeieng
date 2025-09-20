package com.tpln.module.home;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.readapp.basecommon.utils.UserLimitUtils;
import com.readapp.basecommon.widget.BaseDialog;
import com.readapp.basecommon.widget.DialogInterface;
import com.readapp.basecommon.widget.DialogTag;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.readapp.books.viewModel.BookViewModel;
import com.tope365.readapp.componentservice.login.LoginService;
import com.tope365.readapp.logincomponent.contactUtil.UpdateProvider;
import com.tope365.readapp.logincomponent.model.bean.GameModel;
import com.tope365.readapp.logincomponent.utils.DeskTopOpenDialog;
import com.tope365.readapp.maincomponent.model.bean.ExitAppModel;
import com.tope365.readapp.maincomponent.model.bean.JumpBookModel;
import com.tope365.readapp.maincomponent.model.bean.StudentRewardModel;
import com.tope365.readapp.maincomponent.myreceiver.SimStateReceiver;
import com.tope365.readapp.maincomponent.response.BossIsShowModel;
import com.tope365.readapp.maincomponent.ui.activity.TabBottomMenuType;
import com.tope365.readapp.maincomponent.ui.dialog.CompetitionTransparentDialog;
import com.tope365.readapp.maincomponent.ui.dialog.GrowthParadiseGuideTransparentDialog;
import com.tope365.readapp.maincomponent.ui.dialog.GrowthParadiseHintTransparentDialog;
import com.tope365.readapp.maincomponent.ui.view.CampaignMsgDialog;
import com.tope365.readapp.maincomponent.ui.view.ExitAppDialog;
import com.tope365.readapp.maincomponent.ui.view.StudentRewardDialog;
import com.tope365.readapp.plugin.audiovisual.medPlusAv.ldbus.CommonLdBusUtils;
import com.tpln.classwork.entities.ETIChildBean;
import com.tpln.classwork.entities.StuWorkBean;
import com.tpln.classwork.grindears.StuHomeworkDialog;
import com.tpln.core.router.provider.HabitClockProvider;
import com.tpln.core.router.provider.SecurityProvider;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.core.utils.ScreenStatusListener;
import com.tpln.dailystory.serivce.PlayStoryMP3Service.MyBinder;
import com.tpln.module.home.lotterydraw.LotteryDrawDialog;
import com.tpln.module.home.sensors.CommonSensorsUtils;
import com.tpln.module.planner.PlanHandler;
import com.tpln.module.planner.PlanHandlerImpl;
import com.tpln.module.story.StoryMp3Service;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.refactor.databinding.ActivityAppHomeRootBinding;
import com.tpln.view.widget.pager.HomePagerTabItemEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"SimpleDateFormat"})
@Metadata(d1 = {"\u0000Ã\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0003\u000f2t\b\u0017\u0018\u0000 Æ\u00022\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0004Æ\u0002Ç\u0002B\u0005¢\u0006\u0002\u0010\u0004J\n\u0010\u0001\u001a\u00030\u0001H\u0002J\n\u0010\u0001\u001a\u00030\u0001H\u0002J\f\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0016J\u0013\u0010\u0001\u001a\u00030\u00012\u0007\u0010 \u0001\u001a\u00020\bH\u0002J\u0013\u0010¡\u0001\u001a\u00030\u00012\u0007\u0010¢\u0001\u001a\u00020(H\u0014J\n\u0010£\u0001\u001a\u00030\u0001H\u0002J\n\u0010¤\u0001\u001a\u00030\u0001H\u0002J\u0007\u0010¥\u0001\u001a\u00020(J\t\u0010¦\u0001\u001a\u00020(H\u0002J\n\u0010§\u0001\u001a\u00030\u0001H\u0002J\n\u0010¨\u0001\u001a\u00030\u0001H\u0002J\u0013\u0010©\u0001\u001a\u00030\u00012\u0007\u0010ª\u0001\u001a\u00020\u000bH\u0002J\u001e\u0010«\u0001\u001a\u00020(2\u0007\u0010¬\u0001\u001a\u00020\b2\n\u0010­\u0001\u001a\u0005\u0018\u00010®\u0001H\u0014J\n\u0010¯\u0001\u001a\u00030\u0001H\u0002J\u0013\u0010°\u0001\u001a\u00030\u00012\u0007\u0010±\u0001\u001a\u00020\u000bH\u0002J\u001d\u0010²\u0001\u001a\u00030\u00012\u0011\u0010³\u0001\u001a\f\u0012\u0005\u0012\u00030µ\u0001\u0018\u00010´\u0001H\u0002J\u0011\u0010¶\u0001\u001a\n\u0012\u0005\u0012\u00030\u00010\u0001H\u0002J\u0015\u0010·\u0001\u001a\u00020(2\n\u0010¸\u0001\u001a\u0005\u0018\u00010¹\u0001H\u0016J\n\u0010º\u0001\u001a\u00030\u0001H\u0002J\n\u0010»\u0001\u001a\u00030\u0001H\u0014J\n\u0010¼\u0001\u001a\u00030\u0001H\u0002J\n\u0010½\u0001\u001a\u00030\u0001H\u0002J\n\u0010¾\u0001\u001a\u00030\u0001H\u0002J\n\u0010¿\u0001\u001a\u00030\u0001H\u0002J\n\u0010À\u0001\u001a\u00030\u0001H\u0002J\u0007\u0010Á\u0001\u001a\u00020\u001cJ\n\u0010Â\u0001\u001a\u00030\u0001H\u0016J\u0011\u0010Ã\u0001\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0003\u0010Ä\u0001J\b\u0010Å\u0001\u001a\u00030\u0001J\n\u0010Æ\u0001\u001a\u00030\u0001H\u0016J\n\u0010Ç\u0001\u001a\u00030\u0001H\u0002J\t\u0010È\u0001\u001a\u00020\bH\u0016J\n\u0010É\u0001\u001a\u00030\u0001H\u0002J\u000f\u0010Ê\u0001\u001a\n\u0018\u00010Ë\u0001R\u00030Ì\u0001J\n\u0010Í\u0001\u001a\u00030Î\u0001H\u0016J\n\u0010Ï\u0001\u001a\u00030\u0001H\u0002J\u000b\u0010Ð\u0001\u001a\u00030\u0001H\u0001J\t\u0010Ñ\u0001\u001a\u00020(H\u0002J\n\u0010Ò\u0001\u001a\u00030\u0001H\u0002J\n\u0010Ó\u0001\u001a\u00030\u0001H\u0002J\n\u0010Ô\u0001\u001a\u00030\u0001H\u0016J\n\u0010Õ\u0001\u001a\u00030\u0001H\u0002J\n\u0010Ö\u0001\u001a\u00030\u0001H\u0002J\n\u0010×\u0001\u001a\u00030\u0001H\u0014J\n\u0010Ø\u0001\u001a\u00030\u0001H\u0004J\n\u0010Ù\u0001\u001a\u00030\u0001H\u0002J\n\u0010Ú\u0001\u001a\u00030\u0001H\u0002J\n\u0010Û\u0001\u001a\u00030\u0001H\u0016J\u000b\u0010Ü\u0001\u001a\u00030\u0001H\u0001J(\u0010Ý\u0001\u001a\u00030\u00012\n\u0010Þ\u0001\u001a\u0005\u0018\u00010ß\u00012\u000f\u0010à\u0001\u001a\n\u0012\u0005\u0012\u00030\u00010á\u0001H\u0001J\n\u0010â\u0001\u001a\u00030\u0001H\u0002J\n\u0010ã\u0001\u001a\u00030\u0001H\u0016J\u0007\u0010ä\u0001\u001a\u00020(J\t\u0010å\u0001\u001a\u00020(H\u0002J\t\u0010æ\u0001\u001a\u00020(H\u0004J\t\u0010ç\u0001\u001a\u00020(H\u0004J\n\u0010è\u0001\u001a\u00030\u0001H\u0002J\n\u0010é\u0001\u001a\u00030\u0001H\u0002J\n\u0010ê\u0001\u001a\u00030\u0001H\u0014J\n\u0010ë\u0001\u001a\u00030\u0001H\u0002J\u0014\u0010ì\u0001\u001a\u00030\u00012\b\u0010í\u0001\u001a\u00030î\u0001H\u0016J\u0016\u0010ï\u0001\u001a\u00030\u00012\n\u0010ð\u0001\u001a\u0005\u0018\u00010ñ\u0001H\u0014J\n\u0010ò\u0001\u001a\u00030\u0001H\u0014J\u001c\u0010ó\u0001\u001a\u00020(2\u0007\u0010¬\u0001\u001a\u00020\b2\b\u0010­\u0001\u001a\u00030®\u0001H\u0016J\u0016\u0010ô\u0001\u001a\u00030\u00012\n\u0010õ\u0001\u001a\u0005\u0018\u00010ö\u0001H\u0014J\u0016\u0010÷\u0001\u001a\u00030\u00012\n\u0010ø\u0001\u001a\u0005\u0018\u00010ù\u0001H\u0016J\n\u0010ú\u0001\u001a\u00030\u0001H\u0014J\n\u0010û\u0001\u001a\u00030\u0001H\u0014J\u0014\u0010ü\u0001\u001a\u00030\u00012\b\u0010ð\u0001\u001a\u00030ñ\u0001H\u0014J\n\u0010ý\u0001\u001a\u00030\u0001H\u0014J\u000b\u0010þ\u0001\u001a\u00030\u0001H\u0001J\u0014\u0010ÿ\u0001\u001a\u00030\u00012\b\u0010\u0002\u001a\u00030ñ\u0001H\u0014J\n\u0010\u0002\u001a\u00030\u0001H\u0014J\u0015\u0010\u0002\u001a\u00030\u00012\t\u0010ª\u0001\u001a\u0004\u0018\u00010\u000bH\u0016J\u0015\u0010\u0002\u001a\u00020(2\n\u0010­\u0001\u001a\u0005\u0018\u00010¹\u0001H\u0016J\n\u0010\u0002\u001a\u00030\u0001H\u0014J\u0016\u0010\u0002\u001a\u00030\u00012\n\u0010\u0002\u001a\u0005\u0018\u00010\u0002H\u0002J\b\u0010\u0002\u001a\u00030\u0001J\n\u0010\u0002\u001a\u00030\u0001H\u0002J\n\u0010\u0002\u001a\u00030\u0001H\u0002J\n\u0010\u0002\u001a\u00030\u0001H\u0002J\b\u0010\u0002\u001a\u00030\u0001J\n\u0010\u0002\u001a\u00030\u0001H\u0002J\n\u0010\u0002\u001a\u00030\u0001H\u0002J\n\u0010\u0002\u001a\u00030\u0001H\u0002J\n\u0010\u0002\u001a\u00030\u0001H\u0002J\n\u0010\u0002\u001a\u00030\u0001H\u0016J\n\u0010\u0002\u001a\u00030\u0001H\u0002J\u0015\u0010\u0002\u001a\u00030\u00012\t\b\u0002\u0010\u0002\u001a\u00020\bH\u0004J\u0013\u0010\u0002\u001a\u00030\u00012\u0007\u0010\u0002\u001a\u00020\bH\u0002J\u0016\u0010\u0002\u001a\u00030\u00012\n\u0010³\u0001\u001a\u0005\u0018\u00010\u0002H\u0002J\u0016\u0010\u0002\u001a\u00030\u00012\n\u0010³\u0001\u001a\u0005\u0018\u00010\u0002H\u0002J\u001c\u0010\u0002\u001a\u00030\u00012\u0007\u0010\u0002\u001a\u00020\u000b2\u0007\u0010\u0002\u001a\u00020\u000bH\u0002J\n\u0010\u0002\u001a\u00030\u0001H\u0002J\u0016\u0010\u0002\u001a\u00030\u00012\n\u0010\u0002\u001a\u0005\u0018\u00010 \u0002H\u0016J\n\u0010¡\u0002\u001a\u00030\u0001H\u0004J\n\u0010¢\u0002\u001a\u00030\u0001H\u0002J\n\u0010£\u0002\u001a\u00030\u0001H\u0002J\u0013\u0010¤\u0002\u001a\u00030\u00012\t\u0010¥\u0002\u001a\u0004\u0018\u00010\u000bJ\n\u0010¦\u0002\u001a\u00030\u0001H\u0002J\u001b\u0010§\u0002\u001a\u00030\u00012\t\u0010¨\u0002\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0003\u0010©\u0002J\u0013\u0010ª\u0002\u001a\u00030\u00012\u0007\u0010¨\u0002\u001a\u00020(H\u0002J\n\u0010«\u0002\u001a\u00030\u0001H\u0002J \u0010¬\u0002\u001a\u00030\u00012\t\u0010\u0002\u001a\u0004\u0018\u00010\u000b2\t\u0010­\u0002\u001a\u0004\u0018\u00010\u000bH\u0002J\n\u0010®\u0002\u001a\u00030\u0001H\u0002J\u001d\u0010¯\u0002\u001a\u00030\u00012\n\u0010°\u0002\u001a\u0005\u0018\u00010±\u00022\u0007\u0010²\u0002\u001a\u00020\bJ\n\u0010³\u0002\u001a\u00030\u0001H\u0002J\n\u0010´\u0002\u001a\u00030\u0001H\u0002J\n\u0010µ\u0002\u001a\u00030\u0001H\u0002J\n\u0010¶\u0002\u001a\u00030\u0001H\u0002J\n\u0010·\u0002\u001a\u00030\u0001H\u0002J\n\u0010¸\u0002\u001a\u00030\u0001H\u0002J\n\u0010¹\u0002\u001a\u00030\u0001H\u0002J\b\u0010º\u0002\u001a\u00030\u0001J\n\u0010»\u0002\u001a\u00030\u0001H\u0002J\n\u0010¼\u0002\u001a\u00030\u0001H\u0016J\u0015\u0010½\u0002\u001a\u00030\u00012\b\u0010õ\u0001\u001a\u00030ö\u0001H\u0001J\n\u0010¾\u0002\u001a\u00030\u0001H\u0002J\n\u0010¿\u0002\u001a\u00030\u0001H\u0002J\n\u0010À\u0002\u001a\u00030\u0001H\u0002J\n\u0010Á\u0002\u001a\u00030\u0001H\u0002J\u0014\u0010Â\u0002\u001a\u00030\u00012\b\u0010²\u0002\u001a\u00030Ã\u0002H\u0002J\u0015\u0010Ä\u0002\u001a\u00030\u00012\t\b\u0002\u0010Å\u0002\u001a\u00020(H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXD¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bXD¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bXD¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001cX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0010\u0010.\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020(X\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020(X\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u000202X\u0004¢\u0006\u0004\n\u0002\u00103R\u0010\u00104\u001a\u0004\u0018\u000105X\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000107X\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020(X\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020(X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010:\u001a\u00020(X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u000e\u0010>\u001a\u00020(X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020(X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020(X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020(X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020(X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020(X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020(X\u000e¢\u0006\u0002\n\u0000R$\u0010F\u001a\u00020\b2\u0006\u0010E\u001a\u00020\b@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010+\"\u0004\bH\u0010-R\u0016\u0010I\u001a\n K*\u0004\u0018\u00010J0JX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010MX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010O\u001a\b\u0018\u00010PR\u00020\u0000X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010RX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010S\u001a\n K*\u0004\u0018\u00010T0TX\u0004¢\u0006\u0002\n\u0000R\u001b\u0010U\u001a\u00020V8BX\u0002¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\bW\u0010XR\u001a\u0010[\u001a\u00020(X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010;\"\u0004\b]\u0010=R\u0010\u0010^\u001a\u0004\u0018\u00010_X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010`\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010a\u001a\u0004\u0018\u00010bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010c\u001a\u0004\u0018\u00010dX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020(X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010f\u001a\u0004\u0018\u00010gX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u001b\u0010l\u001a\u00020m8DX\u0002¢\u0006\f\n\u0004\bp\u0010Z\u001a\u0004\bn\u0010oR\u0010\u0010q\u001a\u0004\u0018\u00010rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010s\u001a\u00020tX\u0004¢\u0006\u0004\n\u0002\u0010uR\u001c\u0010v\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\u0010\u0010{\u001a\u0004\u0018\u00010|X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000R'\u0010\u0001\u001a\u001a\u0012\u0005\u0012\u00030\u0001\u0018\u00010\u0001j\f\u0012\u0005\u0012\u00030\u0001\u0018\u0001`\u0001X\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0001\u001a\u00020\u001cX\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u0001\u001a\f K*\u0005\u0018\u00010\u00010\u0001X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0001\u001a\u00030\u0001X\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0001\u001a\u0005\u0018\u00010\u0001X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0001\u001a\u0005\u0018\u00010\u0001X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0001\u001a\u0005\u0018\u00010\u0001X\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0001\u001a\n\u0012\u0005\u0012\u00030\u00010\u0001X\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0001\u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0001\u001a\u00020&X\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0001\u001a\u00020&X\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0001\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u0001\u001a\f K*\u0005\u0018\u00010\u00010\u0001X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0001\u001a\u00030\u0001X\u0004¢\u0006\u0002\n\u0000¨\u0006È\u0002"}, d2 = {"Lcom/tpln/module/home/CMHomeActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/refactor/databinding/ActivityAppHomeRootBinding;", "Lcom/tpln/module/planner/PlanHandler;", "()V", "ETIBean", "Lcom/tpln/classwork/entities/ETIChildBean;", "EXIT_PERIOD", "", "MIN_REQUEST_BOSS_INTERFACE_TIME", "TIMING_ACTION", "", "alarmManager", "Landroid/app/AlarmManager;", "appDataObserver", "com/tpln/module/home/CMHomeActivity$appDataObserver$1", "Lcom/tpln/module/home/CMHomeActivity$appDataObserver$1;", "bookViewModel", "Lcom/tope365/readapp/books/viewModel/BookViewModel;", "campaignMsgDialog", "Lcom/tope365/readapp/maincomponent/ui/view/CampaignMsgDialog;", "getCampaignMsgDialog", "()Lcom/tope365/readapp/maincomponent/ui/view/CampaignMsgDialog;", "setCampaignMsgDialog", "(Lcom/tope365/readapp/maincomponent/ui/view/CampaignMsgDialog;)V", "competitionGuideDialog", "Lcom/tope365/readapp/maincomponent/ui/dialog/CompetitionTransparentDialog;", "controlStopTime", "", "deskTopOpenDialog", "Lcom/tope365/readapp/logincomponent/utils/DeskTopOpenDialog;", "disorderlyPriceDialog", "Lcom/readapp/basecommon/widget/BaseDialog;", "etiType", "exitAppDialog", "Lcom/tope365/readapp/maincomponent/ui/view/ExitAppDialog;", "exitTime", "eyeProtectionReceiver", "Landroid/content/BroadcastReceiver;", "eyeProtectionRegisterStatus", "", "gameEnv", "getGameEnv", "()I", "setGameEnv", "(I)V", "gameUrlPath", "gotoStudyCenter", "gotoStudycenter", "growthParadiseGameReceiver", "com/tpln/module/home/CMHomeActivity$growthParadiseGameReceiver$1", "Lcom/tpln/module/home/CMHomeActivity$growthParadiseGameReceiver$1;", "growthParadiseGuideDialog", "Lcom/tope365/readapp/maincomponent/ui/dialog/GrowthParadiseGuideTransparentDialog;", "growthParadiseHintDialog", "Lcom/tope365/readapp/maincomponent/ui/dialog/GrowthParadiseHintTransparentDialog;", "hasGrowthParadiseTab", "homeworkDialogShow", "isClickLoginOut", "()Z", "setClickLoginOut", "(Z)V", "isOpenETPGame", "isRegisterGrowthParadiseReceiver", "isScreenLock", "isShowGrowthRedPoint", "isUploadLocation", "isfirst", "jumpStuCenterAuto", "value", "lastTabId", "getLastTabId", "setLastTabId", "loginService", "Lcom/tope365/readapp/componentservice/login/LoginService;", "kotlin.jvm.PlatformType", "lotteryDialog", "Lcom/tpln/module/home/lotterydraw/LotteryDrawDialog;", "mAvGameBackToHome", "mDisorderlyPriceRunnable", "Lcom/tpln/module/home/CMHomeActivity$DisorderlyPriceRunnable;", "mGoldDialog", "Lcom/tope365/readapp/maincomponent/ui/view/StudentRewardDialog;", "mHabitClockProvider", "Lcom/tpln/core/router/provider/HabitClockProvider;", "mHomeStateViewModel", "Lcom/tpln/module/home/HomeStateViewModel;", "getMHomeStateViewModel", "()Lcom/tpln/module/home/HomeStateViewModel;", "mHomeStateViewModel$delegate", "Lkotlin/Lazy;", "mIsRealExit", "getMIsRealExit", "setMIsRealExit", "mMedPlusAudiovisualUtils", "Lcom/tope365/readapp/plugin/audiovisual/medPlusAv/ldbus/CommonLdBusUtils;", "mProtocolDialog", "mScreenStatusController", "Lcom/tpln/core/utils/ScreenStatusListener;", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "mStoryBindStatue", "mStoryMp3Service", "Lcom/tpln/module/story/StoryMp3Service;", "getMStoryMp3Service", "()Lcom/tpln/module/story/StoryMp3Service;", "setMStoryMp3Service", "(Lcom/tpln/module/story/StoryMp3Service;)V", "mViewModel", "Lcom/tpln/module/home/HomeViewModel;", "getMViewModel", "()Lcom/tpln/module/home/HomeViewModel;", "mViewModel$delegate", "mcommonSensorsUtils", "Lcom/tpln/module/home/sensors/CommonSensorsUtils;", "messageReceiver", "com/tpln/module/home/CMHomeActivity$messageReceiver$1", "Lcom/tpln/module/home/CMHomeActivity$messageReceiver$1;", "netTypeChangeDialog", "getNetTypeChangeDialog", "()Lcom/readapp/basecommon/widget/BaseDialog;", "setNetTypeChangeDialog", "(Lcom/readapp/basecommon/widget/BaseDialog;)V", "pendingIntent", "Landroid/app/PendingIntent;", "priceLeaveCount", "priceShowCount", "recommendHintDialog", "rewardModels", "Ljava/util/ArrayList;", "Lcom/tope365/readapp/maincomponent/model/bean/StudentRewardModel;", "Lkotlin/collections/ArrayList;", "sLastRequestTime", "securityProvider", "Lcom/tpln/core/router/provider/SecurityProvider;", "simStateReceiver", "Lcom/tope365/readapp/maincomponent/myreceiver/SimStateReceiver;", "smartPushTask", "Ljava/util/TimerTask;", "smartPushTimer", "Ljava/util/Timer;", "stuHomeworkDialog", "Lcom/tpln/classwork/grindears/StuHomeworkDialog;", "tabList", "", "Lcom/tpln/view/widget/pager/HomePagerTabItemEntity;", "talentGuideDialog", "taskReceiver", "timingReceiver", "unreadNotice", "updateProvider", "Lcom/tope365/readapp/logincomponent/contactUtil/UpdateProvider;", "userLimitUtils", "Lcom/readapp/basecommon/utils/UserLimitUtils;", "avGameToHome", "", "bindStoryService", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "changeDialogStatus", "status", "changeTabVisibleCount", "isShowGameTab", "checkAndUploadLocation", "checkEyeProtection", "checkGrowthParadiseEnv", "checkNetType", "checkNewVersion", "checkOtherPlaceLogin", "checkUserHasDeskTopPermission", "tabId", "childOnKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "clearAvPreload", "createAgreementDialog", "url", "createHomeworkDialog", "data", "", "Lcom/tpln/classwork/entities/StuWorkBean;", "createTabViews", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "doEveryTimes", "doNoUpgradeIEnglish", "doOneTimeDay", "exitClick", "forceExit", "getAvPreloadInfo", "getBossIsShow", "getControlStopTime", "getCtrlRecommendSwitch", "getCurrentPosition", "()Ljava/lang/Integer;", "getHomeworkDialogData", "getHoverViewIsShow", "getIsSKillClose", "getLayoutId", "getNewProtocolByStudentId", "getPlayStoryMP3Service", "Lcom/tpln/dailystory/serivce/PlayStoryMP3Service$MyBinder;", "Lcom/tpln/dailystory/serivce/PlayStoryMP3Service;", "getResources", "Landroid/content/res/Resources;", "getStuReadDayAndBirReward", "gotoPlannerRecommendHome", "hasHabitClock", "hideMedPlusAvLoaidng", "initAvPreloadListener", "initData", "initETP2Config", "initEyeReceiver", "initGameData", "initGrowthParadiseObserver", "initMarkTranslateConfig", "initNetty", "initObserve", "initPlannerFirst", "initPlannerListener", "target", "Landroidx/appcompat/app/AppCompatActivity;", "callback", "Lkotlin/Function0;", "initTaskReceiver", "initView", "isFive", "isForceWindow", "isHideCompetition", "isShowGrowthTabMenu", "loginOut", "modifySmartPushTimerStatus", "noGrowthTab", "observeMsgCount", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onKeyDown", "onNewIntent", "intent", "Landroid/content/Intent;", "onOptionsMenuClosed", "menu", "Landroid/view/Menu;", "onPause", "onRestart", "onRestoreInstanceState", "onResume", "onResumeLoadTask", "onSaveInstanceState", "outState", "onStart", "onTabChangedExt", "onTouchEvent", "onUserLeaveHint", "openETPGame", "game", "Lcom/tope365/readapp/logincomponent/model/bean/GameModel;", "openGrowthParadise", "querySimCardInfo", "refresh", "refreshHabitConfig", "registerGrowthParadiseReceiver", "registerMessageReceiver", "registerScreenState", "registerSimState", "repeatLoadData", "resumeRemoteData", "saveSplashStatus", "selectItem", "position", "setBottomTabIcon", "selectedIndex", "showBoss", "Lcom/tope365/readapp/maincomponent/response/BossIsShowModel;", "showBossHintDialog", "showCampaignMsgNoticeDialog", "title", "messageContent", "showDisorderlyPrice", "showExit", "dataMode", "Lcom/tope365/readapp/maincomponent/model/bean/ExitAppModel;", "showExitDialog", "showGotoDesktopDialog", "showLotteryDrawDialog", "showLowVersionDialog", "paramContent", "showMedPlusAvLoaidng", "showORHideBottomBar", "isShow", "(Ljava/lang/Boolean;)V", "showORHideControllerBar", "showRaceDialog", "showRecommendHintDialog", "content", "showRewardDialog", "showSkipBookDialog", "it", "Lcom/tope365/readapp/maincomponent/model/bean/JumpBookModel;", "type", "showTalentGuideDialog", "startClock", "startDisorderlyPrice", "startEyeProtection", "startSmartPush", "stopDisorderlyPrice", "stopPlay", "stopStoryMp3", "studentView", "subOpenGrowthParadise", "switchTabNoticePlanner", "timerTaskUpdateSmartPushCancel", "timingUploadSensor", "unRegisterGrowthParadiseReceiver", "upLoadXsEngineResult", "updateMsgCount", "Lcom/tope365/readapp/maincomponent/ui/activity/TabBottomMenuType;", "uploadReadInfo", "isShowLoading", "Companion", "DisorderlyPriceRunnable", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: CMHomeActivity.kt */
public class CMHomeActivity extends UiStateActivity<ActivityAppHomeRootBinding> implements PlanHandler {
    @NotNull
    public static final String BACK_TO_I_ENGLISH_ACTION = "cocos_game_back_to_ienglish";
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    @NotNull
    public static final String LD_KEY_UPDATE_MSG_COUNT = "ld_key_update_msg_count";
    private final /* synthetic */ PlanHandlerImpl $$delegate_0;
    @Nullable
    private ETIChildBean ETIBean;
    private final int EXIT_PERIOD;
    private final int MIN_REQUEST_BOSS_INTERFACE_TIME;
    @NotNull
    private final String TIMING_ACTION;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private AlarmManager alarmManager;
    @NotNull
    private CMHomeActivity$appDataObserver$1 appDataObserver;
    @NotNull
    private final BookViewModel bookViewModel;
    @Nullable
    private CampaignMsgDialog campaignMsgDialog;
    @Nullable
    private CompetitionTransparentDialog competitionGuideDialog;
    private long controlStopTime;
    @Nullable
    private DeskTopOpenDialog deskTopOpenDialog;
    @Nullable
    private BaseDialog disorderlyPriceDialog;
    @Nullable
    private String etiType;
    @Nullable
    private ExitAppDialog exitAppDialog;
    private long exitTime;
    @NotNull
    private final BroadcastReceiver eyeProtectionReceiver;
    private boolean eyeProtectionRegisterStatus;
    private int gameEnv;
    @Nullable
    private String gameUrlPath;
    private boolean gotoStudyCenter;
    private boolean gotoStudycenter;
    @NotNull
    private final CMHomeActivity$growthParadiseGameReceiver$1 growthParadiseGameReceiver;
    @Nullable
    private GrowthParadiseGuideTransparentDialog growthParadiseGuideDialog;
    @Nullable
    private GrowthParadiseHintTransparentDialog growthParadiseHintDialog;
    private boolean hasGrowthParadiseTab;
    private boolean homeworkDialogShow;
    private boolean isClickLoginOut;
    private boolean isOpenETPGame;
    private boolean isRegisterGrowthParadiseReceiver;
    private boolean isScreenLock;
    private boolean isShowGrowthRedPoint;
    private boolean isUploadLocation;
    private boolean isfirst;
    private boolean jumpStuCenterAuto;
    private int lastTabId;
    private final LoginService loginService;
    @Nullable
    private LotteryDrawDialog lotteryDialog;
    @Nullable
    private String mAvGameBackToHome;
    @Nullable
    private DisorderlyPriceRunnable mDisorderlyPriceRunnable;
    @Nullable
    private StudentRewardDialog mGoldDialog;
    private final HabitClockProvider mHabitClockProvider;
    @NotNull
    private final Lazy mHomeStateViewModel$delegate;
    private boolean mIsRealExit;
    @Nullable
    private CommonLdBusUtils mMedPlusAudiovisualUtils;
    @Nullable
    private BaseDialog mProtocolDialog;
    @Nullable
    private ScreenStatusListener mScreenStatusController;
    @Nullable
    private StatisticService mStatisticService;
    private boolean mStoryBindStatue;
    @Nullable
    private StoryMp3Service mStoryMp3Service;
    @NotNull
    private final Lazy mViewModel$delegate;
    @Nullable
    private CommonSensorsUtils mcommonSensorsUtils;
    @NotNull
    private final CMHomeActivity$messageReceiver$1 messageReceiver;
    @Nullable
    private BaseDialog netTypeChangeDialog;
    @Nullable
    private PendingIntent pendingIntent;
    private int priceLeaveCount;
    private int priceShowCount;
    @Nullable
    private BaseDialog recommendHintDialog;
    @Nullable
    private ArrayList<StudentRewardModel> rewardModels;
    private long sLastRequestTime;
    private final SecurityProvider securityProvider;
    @NotNull
    private final SimStateReceiver simStateReceiver;
    @Nullable
    private TimerTask smartPushTask;
    @Nullable
    private Timer smartPushTimer;
    @Nullable
    private StuHomeworkDialog stuHomeworkDialog;
    @NotNull
    private List<HomePagerTabItemEntity> tabList;
    @Nullable
    private CompetitionTransparentDialog talentGuideDialog;
    @NotNull
    private final BroadcastReceiver taskReceiver;
    @NotNull
    private final BroadcastReceiver timingReceiver;
    private int unreadNotice;
    private final UpdateProvider updateProvider;
    @NotNull
    private final UserLimitUtils userLimitUtils;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/tpln/module/home/CMHomeActivity$Companion;", "", "()V", "BACK_TO_I_ENGLISH_ACTION", "", "LD_KEY_UPDATE_MSG_COUNT", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: CMHomeActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/tpln/module/home/CMHomeActivity$DisorderlyPriceRunnable;", "Ljava/lang/Runnable;", "(Lcom/tpln/module/home/CMHomeActivity;)V", "run", "", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: CMHomeActivity.kt */
    private final class DisorderlyPriceRunnable implements Runnable {
        final /* synthetic */ CMHomeActivity this$0;

        public DisorderlyPriceRunnable(CMHomeActivity cMHomeActivity) {
        }

        public void run() {
        }
    }

    public static /* synthetic */ void a(Dialog dialog, View view) {
    }

    public static final /* synthetic */ void access$changeDialogStatus(CMHomeActivity cMHomeActivity, int i) {
    }

    public static final /* synthetic */ void access$checkAndUploadLocation(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$checkOtherPlaceLogin(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$createAgreementDialog(CMHomeActivity cMHomeActivity, String str) {
    }

    public static final /* synthetic */ void access$doOneTimeDay(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$forceExit(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$getAvPreloadInfo(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$getBossIsShow(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$getNewProtocolByStudentId(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$getStuReadDayAndBirReward(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$hideMedPlusAvLoaidng(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$loginOut(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$modifySmartPushTimerStatus(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$openETPGame(CMHomeActivity cMHomeActivity, GameModel gameModel) {
    }

    public static final /* synthetic */ void access$refreshHabitConfig(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$repeatLoadData(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$setBottomTabIcon(CMHomeActivity cMHomeActivity, int i) {
    }

    public static final /* synthetic */ void access$setCompetitionGuideDialog$p(CMHomeActivity cMHomeActivity, CompetitionTransparentDialog competitionTransparentDialog) {
    }

    public static final /* synthetic */ void access$setControlStopTime$p(CMHomeActivity cMHomeActivity, long j) {
    }

    public static final /* synthetic */ void access$setGotoStudycenter$p(CMHomeActivity cMHomeActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setHomeworkDialogShow$p(CMHomeActivity cMHomeActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setJumpStuCenterAuto$p(CMHomeActivity cMHomeActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setLotteryDialog$p(CMHomeActivity cMHomeActivity, LotteryDrawDialog lotteryDrawDialog) {
    }

    public static final /* synthetic */ void access$setMAvGameBackToHome$p(CMHomeActivity cMHomeActivity, String str) {
    }

    public static final /* synthetic */ void access$setMMedPlusAudiovisualUtils$p(CMHomeActivity cMHomeActivity, CommonLdBusUtils commonLdBusUtils) {
    }

    public static final /* synthetic */ void access$setMStatisticService$p(CMHomeActivity cMHomeActivity, StatisticService statisticService) {
    }

    public static final /* synthetic */ void access$setMcommonSensorsUtils$p(CMHomeActivity cMHomeActivity, CommonSensorsUtils commonSensorsUtils) {
    }

    public static final /* synthetic */ void access$setPriceLeaveCount$p(CMHomeActivity cMHomeActivity, int i) {
    }

    public static final /* synthetic */ void access$setPriceShowCount$p(CMHomeActivity cMHomeActivity, int i) {
    }

    public static final /* synthetic */ void access$setRewardModels$p(CMHomeActivity cMHomeActivity, ArrayList arrayList) {
    }

    public static final /* synthetic */ void access$setScreenLock$p(CMHomeActivity cMHomeActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setTalentGuideDialog$p(CMHomeActivity cMHomeActivity, CompetitionTransparentDialog competitionTransparentDialog) {
    }

    public static final /* synthetic */ void access$setUnreadNotice$p(CMHomeActivity cMHomeActivity, int i) {
    }

    public static final /* synthetic */ void access$setUploadLocation$p(CMHomeActivity cMHomeActivity, boolean z) {
    }

    public static final /* synthetic */ void access$showBoss(CMHomeActivity cMHomeActivity, BossIsShowModel bossIsShowModel) {
    }

    public static final /* synthetic */ void access$showCampaignMsgNoticeDialog(CMHomeActivity cMHomeActivity, String str, String str2) {
    }

    public static final /* synthetic */ void access$showDisorderlyPrice(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$showLotteryDrawDialog(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$showMedPlusAvLoaidng(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$showORHideControllerBar(CMHomeActivity cMHomeActivity, boolean z) {
    }

    public static final /* synthetic */ void access$showRaceDialog(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$showRecommendHintDialog(CMHomeActivity cMHomeActivity, String str, String str2) {
    }

    public static final /* synthetic */ void access$showRewardDialog(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$startDisorderlyPrice(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$startEyeProtection(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$studentView(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$unRegisterGrowthParadiseReceiver(CMHomeActivity cMHomeActivity) {
    }

    public static final /* synthetic */ void access$updateMsgCount(CMHomeActivity cMHomeActivity, TabBottomMenuType tabBottomMenuType) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private final void avGameToHome() {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.module.home.CMHomeActivity.avGameToHome():void");
    }

    public static /* synthetic */ void b(CMHomeActivity cMHomeActivity) {
    }

    private final void bindStoryService() {
    }

    public static /* synthetic */ void c(CMHomeActivity cMHomeActivity, View view) {
    }

    private final void changeDialogStatus(int i) {
    }

    private final void checkAndUploadLocation() {
    }

    private final void checkEyeProtection() {
    }

    private final boolean checkNetType() {
        return false;
    }

    /* renamed from: checkNetType$lambda-17 */
    private static final void m28checkNetType$lambda-17(Object obj, DialogInterface dialogInterface) {
    }

    /* renamed from: checkNetType$lambda-18 */
    private static final void m29checkNetType$lambda-18(Object obj, DialogInterface dialogInterface) {
    }

    private final void checkNewVersion() {
    }

    private final void checkOtherPlaceLogin() {
    }

    private final void checkUserHasDeskTopPermission(String str) {
    }

    private final void clearAvPreload() {
    }

    private final void createAgreementDialog(String str) {
    }

    /* renamed from: createAgreementDialog$lambda-42 */
    private static final void m30createAgreementDialog$lambda-42(CMHomeActivity cMHomeActivity, SpannableStringBuilder spannableStringBuilder) {
    }

    /* renamed from: createAgreementDialog$lambda-42$lambda-41$lambda-39 */
    private static final void m31createAgreementDialog$lambda-42$lambda-41$lambda-39(CMHomeActivity cMHomeActivity, Object obj, DialogInterface dialogInterface) {
    }

    /* renamed from: createAgreementDialog$lambda-42$lambda-41$lambda-40 */
    private static final void m32createAgreementDialog$lambda-42$lambda-41$lambda-40(CMHomeActivity cMHomeActivity, Object obj, DialogInterface dialogInterface) {
    }

    private final void createHomeworkDialog(List<? extends StuWorkBean> list) {
    }

    /* renamed from: createHomeworkDialog$lambda-7$lambda-6 */
    private static final void m33createHomeworkDialog$lambda-7$lambda-6(CMHomeActivity cMHomeActivity, DialogTag dialogTag) {
    }

    private final List<HomePagerTabItemEntity> createTabViews() {
        return null;
    }

    @SensorsDataInstrumented
    /* renamed from: createTabViews$lambda-23$lambda-19 */
    private static final void m34createTabViews$lambda-23$lambda-19(CMHomeActivity cMHomeActivity, View view) {
    }

    @SensorsDataInstrumented
    /* renamed from: createTabViews$lambda-23$lambda-20 */
    private static final void m35createTabViews$lambda-23$lambda-20(CMHomeActivity cMHomeActivity, View view) {
    }

    @SensorsDataInstrumented
    /* renamed from: createTabViews$lambda-23$lambda-21 */
    private static final void m36createTabViews$lambda-23$lambda-21(CMHomeActivity cMHomeActivity, View view) {
    }

    @SensorsDataInstrumented
    /* renamed from: createTabViews$lambda-23$lambda-22 */
    private static final void m37createTabViews$lambda-23$lambda-22(CMHomeActivity cMHomeActivity, View view) {
    }

    public static /* synthetic */ void d(CMHomeActivity cMHomeActivity, Object obj, DialogInterface dialogInterface) {
    }

    private final void doEveryTimes() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private final void doOneTimeDay() {
        /*
        r10 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.module.home.CMHomeActivity.doOneTimeDay():void");
    }

    public static /* synthetic */ void e(DialogTag dialogTag) {
    }

    private final void exitClick() {
    }

    public static /* synthetic */ void f(CMHomeActivity cMHomeActivity, View view) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private final void forceExit() {
        /*
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.module.home.CMHomeActivity.forceExit():void");
    }

    public static /* synthetic */ void g(CMHomeActivity cMHomeActivity) {
    }

    private final void getAvPreloadInfo() {
    }

    private final void getBossIsShow() {
    }

    private final Integer getCurrentPosition() {
        return null;
    }

    private final void getIsSKillClose() {
    }

    private final HomeStateViewModel getMHomeStateViewModel() {
        return null;
    }

    private final void getNewProtocolByStudentId() {
    }

    private final void getStuReadDayAndBirReward() {
    }

    public static /* synthetic */ void h(CMHomeActivity cMHomeActivity) {
    }

    private final boolean hasHabitClock() {
        return false;
    }

    private final void hideMedPlusAvLoaidng() {
    }

    public static /* synthetic */ void i(Object obj, DialogInterface dialogInterface) {
    }

    private final void initAvPreloadListener() {
    }

    /* renamed from: initData$lambda-0 */
    private static final void m38initData$lambda-0(CMHomeActivity cMHomeActivity) {
    }

    private final void initETP2Config() {
    }

    private final void initEyeReceiver() {
    }

    private final void initMarkTranslateConfig() {
    }

    private final void initNetty() {
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m39initObserve$lambda-3(CMHomeActivity cMHomeActivity, Result result) {
    }

    private final void initTaskReceiver() {
    }

    /* renamed from: initView$lambda-11 */
    private static final void m40initView$lambda-11(Object obj, DialogInterface dialogInterface) {
    }

    private final boolean isForceWindow() {
        return false;
    }

    public static /* synthetic */ void j(CMHomeActivity cMHomeActivity, View view) {
    }

    public static /* synthetic */ void k(Object obj, DialogInterface dialogInterface) {
    }

    public static /* synthetic */ void l(CMHomeActivity cMHomeActivity, SpannableStringBuilder spannableStringBuilder) {
    }

    private final void loginOut() {
    }

    public static /* synthetic */ void m(CMHomeActivity cMHomeActivity, Result result) {
    }

    private final void modifySmartPushTimerStatus() {
    }

    public static /* synthetic */ void n(CMHomeActivity cMHomeActivity, DialogTag dialogTag, android.content.DialogInterface dialogInterface) {
    }

    public static /* synthetic */ void o(Object obj, DialogInterface dialogInterface) {
    }

    private final void observeMsgCount() {
    }

    /* renamed from: onStart$lambda-44 */
    private static final void m41onStart$lambda-44(CMHomeActivity cMHomeActivity) {
    }

    private final void openETPGame(GameModel gameModel) {
    }

    public static /* synthetic */ void p(CMHomeActivity cMHomeActivity) {
    }

    public static /* synthetic */ void q(CMHomeActivity cMHomeActivity) {
    }

    private final void querySimCardInfo() {
    }

    public static /* synthetic */ void r(Object obj, DialogInterface dialogInterface) {
    }

    private final void refresh() {
    }

    /* renamed from: refresh$lambda-24 */
    private static final void m42refresh$lambda-24(CMHomeActivity cMHomeActivity) {
    }

    private final void refreshHabitConfig() {
    }

    private final void registerMessageReceiver() {
    }

    private final void registerScreenState() {
    }

    private final void registerSimState() {
    }

    private final void repeatLoadData() {
    }

    public static /* synthetic */ void s(Object obj, DialogInterface dialogInterface) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private final void saveSplashStatus() {
        /*
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.module.home.CMHomeActivity.saveSplashStatus():void");
    }

    public static /* synthetic */ void selectItem$default(CMHomeActivity cMHomeActivity, int i, int i2, Object obj) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private final void setBottomTabIcon(int r10) {
        /*
        r9 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.module.home.CMHomeActivity.setBottomTabIcon(int):void");
    }

    private final void showBoss(BossIsShowModel bossIsShowModel) {
    }

    /* renamed from: showBoss$lambda-31 */
    private static final void m43showBoss$lambda-31(DialogTag dialogTag, android.content.DialogInterface dialogInterface) {
    }

    private final void showBossHintDialog(BossIsShowModel bossIsShowModel) {
    }

    /* renamed from: showBossHintDialog$lambda-32 */
    private static final void m44showBossHintDialog$lambda-32(CMHomeActivity cMHomeActivity, DialogTag dialogTag, android.content.DialogInterface dialogInterface) {
    }

    /*  JADX ERROR: NullPointerException in pass: BlockSplitter
        java.lang.NullPointerException: Attempt to invoke virtual method 'boolean jadx.core.dex.attributes.AttrNode.contains(jadx.core.dex.attributes.AType)' on a null object reference
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.connectExceptionHandlers(Unknown Source:64)
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.setupConnections(Unknown Source:58)
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.splitBasicBlocks(Unknown Source:22)
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.visit(Unknown Source:13)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private final void showCampaignMsgNoticeDialog(java.lang.String r4, java.lang.String r5) {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.module.home.CMHomeActivity.showCampaignMsgNoticeDialog(java.lang.String, java.lang.String):void");
    }

    private final void showDisorderlyPrice() {
    }

    /* renamed from: showDisorderlyPrice$lambda-36 */
    private static final void m45showDisorderlyPrice$lambda-36(CMHomeActivity cMHomeActivity) {
    }

    /* renamed from: showDisorderlyPrice$lambda-36$lambda-35$lambda-34 */
    private static final void m46showDisorderlyPrice$lambda-36$lambda-35$lambda-34(Object obj, DialogInterface dialogInterface) {
    }

    private final void showGotoDesktopDialog() {
    }

    private final void showLotteryDrawDialog() {
    }

    @SensorsDataInstrumented
    /* renamed from: showLowVersionDialog$lambda-16 */
    private static final void m47showLowVersionDialog$lambda-16(Dialog dialog, View view) {
    }

    private final void showMedPlusAvLoaidng() {
    }

    /* renamed from: showMedPlusAvLoaidng$lambda-50 */
    private static final void m48showMedPlusAvLoaidng$lambda-50(CMHomeActivity cMHomeActivity) {
    }

    private final void showORHideControllerBar(boolean z) {
    }

    private final void showRaceDialog() {
    }

    private final void showRecommendHintDialog(String str, String str2) {
    }

    /* renamed from: showRecommendHintDialog$lambda-14 */
    private static final void m49showRecommendHintDialog$lambda-14(Object obj, DialogInterface dialogInterface) {
    }

    /* renamed from: showRecommendHintDialog$lambda-15 */
    private static final void m50showRecommendHintDialog$lambda-15(DialogTag dialogTag) {
    }

    private final void showRewardDialog() {
    }

    private final void showTalentGuideDialog() {
    }

    private final void startClock() {
    }

    private final void startDisorderlyPrice() {
    }

    private final void startEyeProtection() {
    }

    private final void startSmartPush() {
    }

    private final void stopDisorderlyPrice() {
    }

    private final void stopPlay() {
    }

    private final void studentView() {
    }

    public static /* synthetic */ void t(CMHomeActivity cMHomeActivity, View view) {
    }

    private final void timerTaskUpdateSmartPushCancel() {
    }

    private final void timingUploadSensor() {
    }

    public static /* synthetic */ void u(DialogTag dialogTag, android.content.DialogInterface dialogInterface) {
    }

    private final void unRegisterGrowthParadiseReceiver() {
    }

    private final void upLoadXsEngineResult() {
    }

    private final void updateMsgCount(TabBottomMenuType tabBottomMenuType) {
    }

    private final void uploadReadInfo(boolean z) {
    }

    static /* synthetic */ void uploadReadInfo$default(CMHomeActivity cMHomeActivity, boolean z, int i, Object obj) {
    }

    public static /* synthetic */ void v(CMHomeActivity cMHomeActivity, Object obj, DialogInterface dialogInterface) {
    }

    public static /* synthetic */ void w(CMHomeActivity cMHomeActivity, DialogTag dialogTag) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    protected void changeTabVisibleCount(boolean z) {
    }

    public final boolean checkGrowthParadiseEnv() {
        return false;
    }

    protected boolean childOnKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    public boolean dispatchTouchEvent(@Nullable MotionEvent motionEvent) {
        return false;
    }

    protected void doNoUpgradeIEnglish() {
    }

    @Nullable
    public final CampaignMsgDialog getCampaignMsgDialog() {
        return null;
    }

    public final long getControlStopTime() {
        return 0;
    }

    public void getCtrlRecommendSwitch() {
    }

    public final int getGameEnv() {
        return 0;
    }

    public final void getHomeworkDialogData() {
    }

    public void getHoverViewIsShow() {
    }

    public final int getLastTabId() {
        return 0;
    }

    public int getLayoutId() {
        return 0;
    }

    protected final boolean getMIsRealExit() {
        return false;
    }

    @Nullable
    public final StoryMp3Service getMStoryMp3Service() {
        return null;
    }

    @NotNull
    protected final HomeViewModel getMViewModel() {
        return null;
    }

    @Nullable
    protected final BaseDialog getNetTypeChangeDialog() {
        return null;
    }

    @Nullable
    public final MyBinder getPlayStoryMP3Service() {
        return null;
    }

    @NotNull
    public Resources getResources() {
        return null;
    }

    public void gotoPlannerRecommendHome() {
    }

    public void initData() {
    }

    protected void initGameData() {
    }

    protected final void initGrowthParadiseObserver() {
    }

    public void initObserve() {
    }

    public void initPlannerFirst() {
    }

    public void initPlannerListener(@Nullable AppCompatActivity appCompatActivity, @NotNull Function0<Unit> function0) {
    }

    public void initView() {
    }

    public final boolean isClickLoginOut() {
        return false;
    }

    public final boolean isFive() {
        return false;
    }

    protected final boolean isHideCompetition() {
        return false;
    }

    protected final boolean isShowGrowthTabMenu() {
        return false;
    }

    protected void noGrowthTab() {
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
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
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    protected void onDestroy() {
        /*
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.module.home.CMHomeActivity.onDestroy():void");
    }

    public boolean onKeyDown(int i, @NotNull KeyEvent keyEvent) {
        return false;
    }

    protected void onNewIntent(@Nullable Intent intent) {
    }

    public void onOptionsMenuClosed(@Nullable Menu menu) {
    }

    protected void onPause() {
    }

    protected void onRestart() {
    }

    protected void onRestoreInstanceState(@NotNull Bundle bundle) {
    }

    protected void onResume() {
    }

    public void onResumeLoadTask() {
    }

    protected void onSaveInstanceState(@NotNull Bundle bundle) {
    }

    protected void onStart() {
    }

    public void onTabChangedExt(@Nullable String str) {
    }

    public boolean onTouchEvent(@Nullable MotionEvent motionEvent) {
        return false;
    }

    protected void onUserLeaveHint() {
    }

    public final void openGrowthParadise() {
    }

    public final void registerGrowthParadiseReceiver() {
    }

    public void resumeRemoteData() {
    }

    protected final void selectItem(int i) {
    }

    public final void setCampaignMsgDialog(@Nullable CampaignMsgDialog campaignMsgDialog) {
    }

    public final void setClickLoginOut(boolean z) {
    }

    public final void setGameEnv(int i) {
    }

    public final void setLastTabId(int i) {
    }

    protected final void setMIsRealExit(boolean z) {
    }

    public final void setMStoryMp3Service(@Nullable StoryMp3Service storyMp3Service) {
    }

    protected final void setNetTypeChangeDialog(@Nullable BaseDialog baseDialog) {
    }

    public void showExit(@Nullable ExitAppModel exitAppModel) {
    }

    protected final void showExitDialog() {
    }

    public final void showLowVersionDialog(@Nullable String str) {
    }

    public void showORHideBottomBar(@Nullable Boolean bool) {
    }

    public final void showSkipBookDialog(@Nullable JumpBookModel jumpBookModel, int i) {
    }

    public final void stopStoryMp3() {
    }

    public void subOpenGrowthParadise() {
    }

    public void switchTabNoticePlanner(@NotNull Intent intent) {
    }
}