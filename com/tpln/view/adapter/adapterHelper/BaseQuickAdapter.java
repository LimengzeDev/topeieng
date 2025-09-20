package com.tpln.view.adapter.adapterHelper;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.IdRes;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil.DiffResult;
import androidx.recyclerview.widget.DiffUtil.ItemCallback;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.tpln.view.adapter.adapterHelper.animation.BaseAnimation;
import com.tpln.view.adapter.adapterHelper.diff.BrvahAsyncDiffer;
import com.tpln.view.adapter.adapterHelper.diff.BrvahAsyncDifferConfig;
import com.tpln.view.adapter.adapterHelper.listener.BaseListenerImp;
import com.tpln.view.adapter.adapterHelper.listener.GridSpanSizeLookup;
import com.tpln.view.adapter.adapterHelper.listener.OnItemChildClickListener;
import com.tpln.view.adapter.adapterHelper.listener.OnItemChildLongClickListener;
import com.tpln.view.adapter.adapterHelper.listener.OnItemClickListener;
import com.tpln.view.adapter.adapterHelper.listener.OnItemLongClickListener;
import com.tpln.view.adapter.adapterHelper.module.BaseDraggableModule;
import com.tpln.view.adapter.adapterHelper.module.BaseLoadMoreModule;
import com.tpln.view.adapter.adapterHelper.module.BaseUpFetchModule;
import com.tpln.view.adapter.adapterHelper.viewholder.BaseViewHolder;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 ü\u0001*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00020\u00042\u00020\u00052\u00020\u0006:\u0004û\u0001ü\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010{\u001a\u00020|2\u0006\u0010}\u001a\u00020~H\u0002J\u0016\u0010\u001a\u00020|2\u000e\b\u0001\u0010\u0001\u001a\u00030\u0001\"\u00020\bJ\u0017\u0010\u0001\u001a\u00020|2\u000e\b\u0001\u0010\u0001\u001a\u00030\u0001\"\u00020\bJ\u0019\u0010\u0001\u001a\u00020|2\b\b\u0001\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0003\u0010\u0001J\"\u0010\u0001\u001a\u00020|2\t\b\u0001\u0010\u0001\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0003\u0010\u0001J$\u0010\u0001\u001a\u00020|2\t\b\u0001\u0010\u0001\u001a\u00020\b2\u000e\u0010\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0001H\u0016J\u001b\u0010\u0001\u001a\u00020|2\u0010\b\u0001\u0010\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0001H\u0016J)\u0010\u0001\u001a\u00020\b2\b\u0010\u0001\u001a\u00030\u00012\t\b\u0002\u0010\u0001\u001a\u00020\b2\t\b\u0002\u0010\u0001\u001a\u00020\bH\u0007J)\u0010\u0001\u001a\u00020\b2\b\u0010\u0001\u001a\u00030\u00012\t\b\u0002\u0010\u0001\u001a\u00020\b2\t\b\u0002\u0010\u0001\u001a\u00020\bH\u0007J!\u0010\u0001\u001a\u00020|2\u0007\u0010\u0001\u001a\u00028\u00012\u0007\u0010\u0001\u001a\u00020\bH\u0014¢\u0006\u0003\u0010\u0001J\t\u0010\u0001\u001a\u00020|H\u0002J\u0012\u0010\u0001\u001a\u00020|2\u0007\u0010\u0001\u001a\u00020\bH\u0004J)\u0010\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00028\u00012\u0007\u0010\u0001\u001a\u00028\u00002\u0007\u0010\u0001\u001a\u00020\bH$¢\u0006\u0003\u0010\u0001J1\u0010\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00028\u00012\u0007\u0010\u0001\u001a\u00028\u00002\u000f\u0010\u0001\u001a\n\u0012\u0005\u0012\u00030\u00010\u0001H\u0014¢\u0006\u0003\u0010\u0001J)\u0010\u0001\u001a\u0004\u0018\u00018\u00012\f\u0010\u0001\u001a\u0007\u0012\u0002\b\u00030\u00012\b\u0010\u0001\u001a\u00030\u0001H\u0002¢\u0006\u0003\u0010 \u0001J\u0019\u0010¡\u0001\u001a\u00028\u00012\b\u0010\u0001\u001a\u00030\u0001H\u0014¢\u0006\u0003\u0010¢\u0001J#\u0010¡\u0001\u001a\u00028\u00012\b\u0010£\u0001\u001a\u00030¤\u00012\b\b\u0001\u0010\u0007\u001a\u00020\bH\u0014¢\u0006\u0003\u0010¥\u0001J\r\u0010¦\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u001aJ\r\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u001aJ\t\u0010¨\u0001\u001a\u00020\bH\u0016J\t\u0010©\u0001\u001a\u00020\bH\u0014J\u0012\u0010ª\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020\bH\u0014J\u000f\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000QH\u0007J\r\u0010¬\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000QJ\u001e\u0010­\u0001\u001a\t\u0012\u0002\b\u0003\u0018\u00010\u00012\f\u0010\u0001\u001a\u0007\u0012\u0002\b\u00030\u0001H\u0002J\u001a\u0010®\u0001\u001a\u00028\u00002\t\b\u0001\u0010\u0001\u001a\u00020\bH\u0016¢\u0006\u0003\u0010¯\u0001J\t\u0010°\u0001\u001a\u00020\bH\u0016J\u0013\u0010±\u0001\u001a\u00030²\u00012\u0007\u0010\u0001\u001a\u00020\bH\u0016J\u001c\u0010³\u0001\u001a\u0004\u0018\u00018\u00002\t\b\u0001\u0010\u0001\u001a\u00020\bH\u0016¢\u0006\u0003\u0010¯\u0001J\u001a\u0010´\u0001\u001a\u00020\b2\t\u0010\u0001\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0003\u0010µ\u0001J\u0012\u0010¶\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020\bH\u0016J\t\u0010·\u0001\u001a\u0004\u0018\u00010\\J\t\u0010¸\u0001\u001a\u0004\u0018\u00010^J\t\u0010¹\u0001\u001a\u0004\u0018\u00010`J\t\u0010º\u0001\u001a\u0004\u0018\u00010bJ\u001e\u0010»\u0001\u001a\u0005\u0018\u00010\u00012\u0007\u0010\u0001\u001a\u00020\b2\t\b\u0001\u0010¼\u0001\u001a\u00020\bJ\u0007\u0010½\u0001\u001a\u00020\u0014J\u0007\u0010¾\u0001\u001a\u00020\u0014J\u0007\u0010¿\u0001\u001a\u00020\u0014J\t\u0010À\u0001\u001a\u00020\u0014H\u0016J\u0012\u0010Á\u0001\u001a\u00020\u00142\u0007\u0010Â\u0001\u001a\u00020\bH\u0014J\u0011\u0010Ã\u0001\u001a\u00020|2\u0006\u0010m\u001a\u00020dH\u0016J \u0010Ä\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00028\u00012\u0007\u0010\u0001\u001a\u00020\bH\u0016¢\u0006\u0003\u0010\u0001J0\u0010Ä\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00028\u00012\u0007\u0010\u0001\u001a\u00020\b2\u000e\u0010\u0001\u001a\t\u0012\u0005\u0012\u00030\u00010\nH\u0016¢\u0006\u0003\u0010Å\u0001J\"\u0010Æ\u0001\u001a\u00028\u00012\b\u0010£\u0001\u001a\u00030¤\u00012\u0007\u0010\u0001\u001a\u00020\bH\u0014¢\u0006\u0003\u0010¥\u0001J\"\u0010Ç\u0001\u001a\u00028\u00012\b\u0010£\u0001\u001a\u00030¤\u00012\u0007\u0010\u0001\u001a\u00020\bH\u0016¢\u0006\u0003\u0010¥\u0001J\u0011\u0010È\u0001\u001a\u00020|2\u0006\u0010m\u001a\u00020dH\u0016J!\u0010É\u0001\u001a\u00020|2\u0007\u0010\u0001\u001a\u00028\u00012\u0007\u0010\u0001\u001a\u00020\bH\u0014¢\u0006\u0003\u0010\u0001J\u0017\u0010Ê\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00028\u0001H\u0016¢\u0006\u0003\u0010Ë\u0001J\u0017\u0010Ì\u0001\u001a\u00020|2\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0003\u0010\u0001J\u0014\u0010Ì\u0001\u001a\u00020|2\t\b\u0001\u0010\u0001\u001a\u00020\bH\u0017J\u0007\u0010Í\u0001\u001a\u00020|J\u0007\u0010Î\u0001\u001a\u00020|J\u0014\u0010Ï\u0001\u001a\u00020|2\t\b\u0001\u0010\u0001\u001a\u00020\bH\u0016J\u0007\u0010Ð\u0001\u001a\u00020|J\u0011\u0010Ñ\u0001\u001a\u00020|2\b\u0010Ò\u0001\u001a\u00030\u0001J\u0011\u0010Ó\u0001\u001a\u00020|2\b\u0010Ô\u0001\u001a\u00030\u0001J\u0019\u0010Õ\u0001\u001a\u00020|2\u000e\u0010\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0001H\u0017J\u0011\u0010Ö\u0001\u001a\u00020|2\b\u0010×\u0001\u001a\u00030Ø\u0001J\"\u0010Ù\u0001\u001a\u00020|2\t\b\u0001\u0010\u0001\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0003\u0010\u0001J\u0017\u0010Ú\u0001\u001a\u00020|2\u000e\u0010Û\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000Ü\u0001J\u0017\u0010Ý\u0001\u001a\u00020|2\u000e\u0010Þ\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000ß\u0001J$\u0010à\u0001\u001a\u00020|2\n\b\u0001\u0010á\u0001\u001a\u00030â\u00012\r\u0010ã\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016J\u001a\u0010à\u0001\u001a\u00020|2\u000f\u0010ã\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nH\u0016J\u0011\u0010ä\u0001\u001a\u00020|2\b\u0010å\u0001\u001a\u00030\u0001J\u000f\u0010ä\u0001\u001a\u00020|2\u0006\u0010\u0007\u001a\u00020\bJ)\u0010æ\u0001\u001a\u00020\b2\b\u0010\u0001\u001a\u00030\u00012\t\b\u0002\u0010\u0001\u001a\u00020\b2\t\b\u0002\u0010\u0001\u001a\u00020\bH\u0007J\u0011\u0010ç\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00020~H\u0014J\u0014\u0010è\u0001\u001a\u00020|2\t\u0010é\u0001\u001a\u0004\u0018\u00010jH\u0016J)\u0010ê\u0001\u001a\u00020\b2\b\u0010\u0001\u001a\u00030\u00012\t\b\u0002\u0010\u0001\u001a\u00020\b2\t\b\u0002\u0010\u0001\u001a\u00020\bH\u0007J\u001b\u0010ë\u0001\u001a\u00020|2\u0010\u0010ã\u0001\u001a\u000b\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0001H\u0016J\u0019\u0010ì\u0001\u001a\u00020|2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nH\u0017J\u001a\u0010í\u0001\u001a\u00020|2\u000f\u0010ã\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nH\u0016J\u001c\u0010î\u0001\u001a\u00020|2\b\u0010ï\u0001\u001a\u00030\u00012\u0007\u0010\u0001\u001a\u00020\bH\u0014J\u0014\u0010ð\u0001\u001a\u00020|2\t\u0010ñ\u0001\u001a\u0004\u0018\u00010\\H\u0016J\u001c\u0010ò\u0001\u001a\u00020\u00142\b\u0010ï\u0001\u001a\u00030\u00012\u0007\u0010\u0001\u001a\u00020\bH\u0014J\u0014\u0010ó\u0001\u001a\u00020|2\t\u0010ñ\u0001\u001a\u0004\u0018\u00010^H\u0016J\u001c\u0010ô\u0001\u001a\u00020|2\b\u0010ï\u0001\u001a\u00030\u00012\u0007\u0010\u0001\u001a\u00020\bH\u0014J\u0014\u0010õ\u0001\u001a\u00020|2\t\u0010ñ\u0001\u001a\u0004\u0018\u00010`H\u0016J\u001c\u0010ö\u0001\u001a\u00020\u00142\b\u0010ï\u0001\u001a\u00030\u00012\u0007\u0010\u0001\u001a\u00020\bH\u0014J\u0014\u0010÷\u0001\u001a\u00020|2\t\u0010ñ\u0001\u001a\u0004\u0018\u00010bH\u0016J\u001c\u0010ø\u0001\u001a\u00020|2\b\u0010ù\u0001\u001a\u00030ú\u00012\u0007\u0010\u0001\u001a\u00020\bH\u0014R(\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u001aX\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u001aX\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR0\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\n@@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0013\u0010)\u001a\u0004\u0018\u00010*8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0013\u0010-\u001a\u0004\u0018\u00010.8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0011\u00101\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b2\u00103R\u001a\u00104\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0016\"\u0004\b6\u0010\u0018R\u0011\u00107\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b8\u00103R\u001a\u00109\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0016\"\u0004\b;\u0010\u0018R\u0013\u0010<\u001a\u0004\u0018\u00010.8F¢\u0006\u0006\u001a\u0004\b=\u00100R\u0011\u0010>\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b?\u00103R\u001a\u0010@\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0016\"\u0004\bB\u0010\u0018R\u0011\u0010C\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bD\u00103R\u001a\u0010E\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u0016\"\u0004\bG\u0010\u0018R\u001a\u0010H\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u0016\"\u0004\bI\u0010\u0018R\u001a\u0010J\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0016\"\u0004\bK\u0010\u0018R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u0011\u0010L\u001a\u00020M8F¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0016\u0010P\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010QX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010R\u001a\u0004\u0018\u00010&X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020*X.¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020.X.¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020.X.¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010W\u001a\u0004\u0018\u00010MX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010O\"\u0004\bY\u0010ZR\u0010\u0010[\u001a\u0004\u0018\u00010\\X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010]\u001a\u0004\u0018\u00010^X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010_\u001a\u0004\u0018\u00010`X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010a\u001a\u0004\u0018\u00010bX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010c\u001a\u0004\u0018\u00010dX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u0010\u0010i\u001a\u0004\u0018\u00010jX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010k\u001a\u0004\u0018\u00010lX\u000e¢\u0006\u0002\n\u0000R$\u0010m\u001a\u00020d2\u0006\u0010\f\u001a\u00020d8F@FX\u000e¢\u0006\f\u001a\u0004\bn\u0010f\"\u0004\bo\u0010hR\u0011\u0010p\u001a\u00020l8F¢\u0006\u0006\u001a\u0004\bq\u0010rR*\u0010s\u001a\b\u0012\u0004\u0012\u00020d0t8\u0006@\u0006X.¢\u0006\u0014\n\u0000\u0012\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010z¨\u0006ý\u0001"}, d2 = {"Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "T", "VH", "Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapterModuleImp;", "Lcom/tpln/view/adapter/adapterHelper/listener/BaseListenerImp;", "layoutResId", "", "data", "", "(ILjava/util/List;)V", "value", "Lcom/tpln/view/adapter/adapterHelper/animation/BaseAnimation;", "adapterAnimation", "getAdapterAnimation", "()Lcom/tpln/view/adapter/adapterHelper/animation/BaseAnimation;", "setAdapterAnimation", "(Lcom/tpln/view/adapter/adapterHelper/animation/BaseAnimation;)V", "animationEnable", "", "getAnimationEnable", "()Z", "setAnimationEnable", "(Z)V", "childClickViewIds", "Ljava/util/LinkedHashSet;", "childLongClickViewIds", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "<set-?>", "getData", "()Ljava/util/List;", "setData$view_release", "(Ljava/util/List;)V", "draggableModule", "Lcom/tpln/view/adapter/adapterHelper/module/BaseDraggableModule;", "getDraggableModule", "()Lcom/tpln/view/adapter/adapterHelper/module/BaseDraggableModule;", "emptyLayout", "Landroid/widget/FrameLayout;", "getEmptyLayout", "()Landroid/widget/FrameLayout;", "footerLayout", "Landroid/widget/LinearLayout;", "getFooterLayout", "()Landroid/widget/LinearLayout;", "footerLayoutCount", "getFooterLayoutCount", "()I", "footerViewAsFlow", "getFooterViewAsFlow", "setFooterViewAsFlow", "footerViewPosition", "getFooterViewPosition", "footerWithEmptyEnable", "getFooterWithEmptyEnable", "setFooterWithEmptyEnable", "headerLayout", "getHeaderLayout", "headerLayoutCount", "getHeaderLayoutCount", "headerViewAsFlow", "getHeaderViewAsFlow", "setHeaderViewAsFlow", "headerViewPosition", "getHeaderViewPosition", "headerWithEmptyEnable", "getHeaderWithEmptyEnable", "setHeaderWithEmptyEnable", "isAnimationFirstOnly", "setAnimationFirstOnly", "isUseEmpty", "setUseEmpty", "loadMoreModule", "Lcom/tpln/view/adapter/adapterHelper/module/BaseLoadMoreModule;", "getLoadMoreModule", "()Lcom/tpln/view/adapter/adapterHelper/module/BaseLoadMoreModule;", "mDiffHelper", "Lcom/tpln/view/adapter/adapterHelper/diff/BrvahAsyncDiffer;", "mDraggableModule", "mEmptyLayout", "mFooterLayout", "mHeaderLayout", "mLastPosition", "mLoadMoreModule", "getMLoadMoreModule$view_release", "setMLoadMoreModule$view_release", "(Lcom/tpln/view/adapter/adapterHelper/module/BaseLoadMoreModule;)V", "mOnItemChildClickListener", "Lcom/tpln/view/adapter/adapterHelper/listener/OnItemChildClickListener;", "mOnItemChildLongClickListener", "Lcom/tpln/view/adapter/adapterHelper/listener/OnItemChildLongClickListener;", "mOnItemClickListener", "Lcom/tpln/view/adapter/adapterHelper/listener/OnItemClickListener;", "mOnItemLongClickListener", "Lcom/tpln/view/adapter/adapterHelper/listener/OnItemLongClickListener;", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getMRecyclerView$view_release", "()Landroidx/recyclerview/widget/RecyclerView;", "setMRecyclerView$view_release", "(Landroidx/recyclerview/widget/RecyclerView;)V", "mSpanSizeLookup", "Lcom/tpln/view/adapter/adapterHelper/listener/GridSpanSizeLookup;", "mUpFetchModule", "Lcom/tpln/view/adapter/adapterHelper/module/BaseUpFetchModule;", "recyclerView", "getRecyclerView", "setRecyclerView", "upFetchModule", "getUpFetchModule", "()Lcom/tpln/view/adapter/adapterHelper/module/BaseUpFetchModule;", "weakRecyclerView", "Ljava/lang/ref/WeakReference;", "getWeakRecyclerView$annotations", "()V", "getWeakRecyclerView", "()Ljava/lang/ref/WeakReference;", "setWeakRecyclerView", "(Ljava/lang/ref/WeakReference;)V", "addAnimation", "", "holder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "addChildClickViewIds", "viewIds", "", "addChildLongClickViewIds", "addData", "(Ljava/lang/Object;)V", "position", "(ILjava/lang/Object;)V", "newData", "", "addFooterView", "view", "Landroid/view/View;", "index", "orientation", "addHeaderView", "bindViewClickListener", "viewHolder", "viewType", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;I)V", "checkModule", "compatibilityDataSizeChanged", "size", "convert", "item", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;Ljava/lang/Object;I)V", "payloads", "", "", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;Ljava/lang/Object;Ljava/util/List;)V", "createBaseGenericKInstance", "z", "Ljava/lang/Class;", "(Ljava/lang/Class;Landroid/view/View;)Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "createBaseViewHolder", "(Landroid/view/View;)Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;I)Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "getChildClickViewIds", "getChildLongClickViewIds", "getClickDelayTime", "getDefItemCount", "getDefItemViewType", "getDiffHelper", "getDiffer", "getInstancedGenericKClass", "getItem", "(I)Ljava/lang/Object;", "getItemCount", "getItemId", "", "getItemOrNull", "getItemPosition", "(Ljava/lang/Object;)I", "getItemViewType", "getOnItemChildClickListener", "getOnItemChildLongClickListener", "getOnItemClickListener", "getOnItemLongClickListener", "getViewByPosition", "viewId", "hasEmptyView", "hasFooterLayout", "hasHeaderLayout", "isClickShowTips", "isFixedViewType", "type", "onAttachedToRecyclerView", "onBindViewHolder", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;ILjava/util/List;)V", "onCreateDefViewHolder", "onCreateViewHolder", "onDetachedFromRecyclerView", "onItemViewHolderCreated", "onViewAttachedToWindow", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;)V", "remove", "removeAllFooterView", "removeAllHeaderView", "removeAt", "removeEmptyView", "removeFooterView", "footer", "removeHeaderView", "header", "replaceData", "setAnimationWithDefault", "animationType", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter$AnimationType;", "setData", "setDiffCallback", "diffCallback", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "setDiffConfig", "config", "Lcom/tpln/view/adapter/adapterHelper/diff/BrvahAsyncDifferConfig;", "setDiffNewData", "diffResult", "Landroidx/recyclerview/widget/DiffUtil$DiffResult;", "list", "setEmptyView", "emptyView", "setFooterView", "setFullSpan", "setGridSpanSizeLookup", "spanSizeLookup", "setHeaderView", "setList", "setNewData", "setNewInstance", "setOnItemChildClick", "v", "setOnItemChildClickListener", "listener", "setOnItemChildLongClick", "setOnItemChildLongClickListener", "setOnItemClick", "setOnItemClickListener", "setOnItemLongClick", "setOnItemLongClickListener", "startAnim", "anim", "Landroid/animation/Animator;", "AnimationType", "Companion", "view_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: BaseQuickAdapter.kt */
public abstract class BaseQuickAdapter<T, VH extends BaseViewHolder> extends Adapter<VH> implements BaseQuickAdapterModuleImp, BaseListenerImp {
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    public static final int EMPTY_VIEW = 268436821;
    public static final int FOOTER_VIEW = 268436275;
    public static final int HEADER_VIEW = 268435729;
    public static final int LOAD_MORE_VIEW = 268436002;
    @Nullable
    private BaseAnimation adapterAnimation;
    private boolean animationEnable;
    @NotNull
    private final LinkedHashSet<Integer> childClickViewIds;
    @NotNull
    private final LinkedHashSet<Integer> childLongClickViewIds;
    @NotNull
    private List<T> data;
    private boolean footerViewAsFlow;
    private boolean footerWithEmptyEnable;
    private boolean headerViewAsFlow;
    private boolean headerWithEmptyEnable;
    private boolean isAnimationFirstOnly;
    private boolean isUseEmpty;
    private final int layoutResId;
    @Nullable
    private BrvahAsyncDiffer<T> mDiffHelper;
    @Nullable
    private BaseDraggableModule mDraggableModule;
    private FrameLayout mEmptyLayout;
    private LinearLayout mFooterLayout;
    private LinearLayout mHeaderLayout;
    private int mLastPosition;
    @Nullable
    private BaseLoadMoreModule mLoadMoreModule;
    @Nullable
    private OnItemChildClickListener mOnItemChildClickListener;
    @Nullable
    private OnItemChildLongClickListener mOnItemChildLongClickListener;
    @Nullable
    private OnItemClickListener mOnItemClickListener;
    @Nullable
    private OnItemLongClickListener mOnItemLongClickListener;
    @Nullable
    private RecyclerView mRecyclerView;
    @Nullable
    private GridSpanSizeLookup mSpanSizeLookup;
    @Nullable
    private BaseUpFetchModule mUpFetchModule;
    public WeakReference<RecyclerView> weakRecyclerView;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter$AnimationType;", "", "(Ljava/lang/String;I)V", "AlphaIn", "ScaleIn", "SlideInBottom", "SlideInLeft", "SlideInRight", "view_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: BaseQuickAdapter.kt */
    public enum AnimationType {
        AlphaIn,
        ScaleIn,
        SlideInBottom,
        SlideInLeft,
        SlideInRight
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter$Companion;", "", "()V", "EMPTY_VIEW", "", "FOOTER_VIEW", "HEADER_VIEW", "LOAD_MORE_VIEW", "view_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: BaseQuickAdapter.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: BaseQuickAdapter.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnimationType.values().length];
            iArr[AnimationType.AlphaIn.ordinal()] = 1;
            iArr[AnimationType.ScaleIn.ordinal()] = 2;
            iArr[AnimationType.SlideInBottom.ordinal()] = 3;
            iArr[AnimationType.SlideInLeft.ordinal()] = 4;
            iArr[AnimationType.SlideInRight.ordinal()] = 5;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmOverloads
    public BaseQuickAdapter(@LayoutRes int i) {
    }

    @JvmOverloads
    public BaseQuickAdapter(@LayoutRes int i, @Nullable List<T> list) {
    }

    public /* synthetic */ BaseQuickAdapter(int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
    }

    private final void addAnimation(ViewHolder viewHolder) {
    }

    /* renamed from: bindViewClickListener$lambda-13$lambda-12$lambda-11 */
    private static final boolean m475bindViewClickListener$lambda-13$lambda-12$lambda-11(BaseViewHolder baseViewHolder, BaseQuickAdapter baseQuickAdapter, View view) {
        return false;
    }

    /* renamed from: bindViewClickListener$lambda-8$lambda-7 */
    private static final boolean m476bindViewClickListener$lambda-8$lambda-7(BaseViewHolder baseViewHolder, BaseQuickAdapter baseQuickAdapter, View view) {
        return false;
    }

    private final void checkModule() {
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
    private final VH createBaseGenericKInstance(java.lang.Class<?> r7, android.view.View r8) {
        /*
        r6 = this;
        r0 = 0;	 Catch:{ NoSuchMethodException -> 0x0076, IllegalAccessException -> 0x0071, InstantiationException -> 0x006c, InvocationTargetException -> 0x0067 }
        return r0;	 Catch:{ NoSuchMethodException -> 0x0076, IllegalAccessException -> 0x0071, InstantiationException -> 0x006c, InvocationTargetException -> 0x0067 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.view.adapter.adapterHelper.BaseQuickAdapter.createBaseGenericKInstance(java.lang.Class, android.view.View):VH");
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
    private final java.lang.Class<?> getInstancedGenericKClass(java.lang.Class<?> r6) {
        /*
        r5 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.view.adapter.adapterHelper.BaseQuickAdapter.getInstancedGenericKClass(java.lang.Class):java.lang.Class<?>");
    }

    @Deprecated(message = "Please use recyclerView", replaceWith = @ReplaceWith(expression = "recyclerView", imports = {}))
    public static /* synthetic */ void getWeakRecyclerView$annotations() {
    }

    public final void addChildClickViewIds(@NotNull @IdRes int... iArr) {
    }

    public final void addChildLongClickViewIds(@NotNull @IdRes int... iArr) {
    }

    public void addData(@IntRange(from = 0) int i, T t) {
    }

    public void addData(@IntRange(from = 0) int i, @NotNull Collection<? extends T> collection) {
    }

    public void addData(@NonNull T t) {
    }

    public void addData(@NotNull @NonNull Collection<? extends T> collection) {
    }

    @NotNull
    public BaseDraggableModule addDraggableModule(@NotNull BaseQuickAdapter<?, ?> baseQuickAdapter) {
        return null;
    }

    @JvmOverloads
    public final int addFooterView(@NotNull View view) {
        return 0;
    }

    @JvmOverloads
    public final int addFooterView(@NotNull View view, int i) {
        return 0;
    }

    @JvmOverloads
    public final int addFooterView(@NotNull View view, int i, int i2) {
        return 0;
    }

    @JvmOverloads
    public final int addHeaderView(@NotNull View view) {
        return 0;
    }

    @JvmOverloads
    public final int addHeaderView(@NotNull View view, int i) {
        return 0;
    }

    @JvmOverloads
    public final int addHeaderView(@NotNull View view, int i, int i2) {
        return 0;
    }

    @NotNull
    public BaseLoadMoreModule addLoadMoreModule(@NotNull BaseQuickAdapter<?, ?> baseQuickAdapter) {
        return null;
    }

    @NotNull
    public BaseUpFetchModule addUpFetchModule(@NotNull BaseQuickAdapter<?, ?> baseQuickAdapter) {
        return null;
    }

    protected void bindViewClickListener(@NotNull VH vh, int i) {
    }

    protected final void compatibilityDataSizeChanged(int i) {
    }

    protected abstract void convert(@NotNull VH vh, T t, int i);

    protected void convert(@NotNull VH vh, T t, @NotNull List<? extends Object> list) {
    }

    @NotNull
    protected VH createBaseViewHolder(@NotNull View view) {
        return null;
    }

    @NotNull
    protected VH createBaseViewHolder(@NotNull ViewGroup viewGroup, @LayoutRes int i) {
        return null;
    }

    @Nullable
    public final BaseAnimation getAdapterAnimation() {
        return null;
    }

    public final boolean getAnimationEnable() {
        return false;
    }

    @NotNull
    public final LinkedHashSet<Integer> getChildClickViewIds() {
        return null;
    }

    @NotNull
    public final LinkedHashSet<Integer> getChildLongClickViewIds() {
        return null;
    }

    public int getClickDelayTime() {
        return 0;
    }

    @NotNull
    public final Context getContext() {
        return null;
    }

    @NotNull
    public final List<T> getData() {
        return null;
    }

    protected int getDefItemCount() {
        return 0;
    }

    protected int getDefItemViewType(int i) {
        return 0;
    }

    @NotNull
    @Deprecated(message = "User getDiffer()", replaceWith = @ReplaceWith(expression = "getDiffer()", imports = {}))
    public final BrvahAsyncDiffer<T> getDiffHelper() {
        return null;
    }

    @NotNull
    public final BrvahAsyncDiffer<T> getDiffer() {
        return null;
    }

    @NotNull
    public final BaseDraggableModule getDraggableModule() {
        return null;
    }

    @Nullable
    public final FrameLayout getEmptyLayout() {
        return null;
    }

    @Nullable
    public final LinearLayout getFooterLayout() {
        return null;
    }

    public final int getFooterLayoutCount() {
        return 0;
    }

    public final boolean getFooterViewAsFlow() {
        return false;
    }

    public final int getFooterViewPosition() {
        return 0;
    }

    public final boolean getFooterWithEmptyEnable() {
        return false;
    }

    @Nullable
    public final LinearLayout getHeaderLayout() {
        return null;
    }

    public final int getHeaderLayoutCount() {
        return 0;
    }

    public final boolean getHeaderViewAsFlow() {
        return false;
    }

    public final int getHeaderViewPosition() {
        return 0;
    }

    public final boolean getHeaderWithEmptyEnable() {
        return false;
    }

    public T getItem(@IntRange(from = 0) int i) {
        return null;
    }

    public int getItemCount() {
        return 0;
    }

    public long getItemId(int i) {
        return (long) i;
    }

    @Nullable
    public T getItemOrNull(@IntRange(from = 0) int i) {
        return null;
    }

    public int getItemPosition(@Nullable T t) {
        return 0;
    }

    public int getItemViewType(int i) {
        return 0;
    }

    @NotNull
    public final BaseLoadMoreModule getLoadMoreModule() {
        return null;
    }

    @Nullable
    public final BaseLoadMoreModule getMLoadMoreModule$view_release() {
        return null;
    }

    @Nullable
    public final RecyclerView getMRecyclerView$view_release() {
        return null;
    }

    @Nullable
    public final OnItemChildClickListener getOnItemChildClickListener() {
        return null;
    }

    @Nullable
    public final OnItemChildLongClickListener getOnItemChildLongClickListener() {
        return null;
    }

    @Nullable
    public final OnItemClickListener getOnItemClickListener() {
        return null;
    }

    @Nullable
    public final OnItemLongClickListener getOnItemLongClickListener() {
        return null;
    }

    @NotNull
    public final RecyclerView getRecyclerView() {
        return null;
    }

    @NotNull
    public final BaseUpFetchModule getUpFetchModule() {
        return null;
    }

    @Nullable
    public final View getViewByPosition(int i, @IdRes int i2) {
        return null;
    }

    @NotNull
    public final WeakReference<RecyclerView> getWeakRecyclerView() {
        return null;
    }

    public final boolean hasEmptyView() {
        return false;
    }

    public final boolean hasFooterLayout() {
        return false;
    }

    public final boolean hasHeaderLayout() {
        return false;
    }

    public final boolean isAnimationFirstOnly() {
        return false;
    }

    public boolean isClickShowTips() {
        return false;
    }

    protected boolean isFixedViewType(int i) {
        return false;
    }

    public final boolean isUseEmpty() {
        return false;
    }

    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
    }

    public void onBindViewHolder(@NotNull VH vh, int i) {
    }

    public void onBindViewHolder(@NotNull VH vh, int i, @NotNull List<Object> list) {
    }

    @NotNull
    protected VH onCreateDefViewHolder(@NotNull ViewGroup viewGroup, int i) {
        return null;
    }

    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return null;
    }

    public void onDetachedFromRecyclerView(@NotNull RecyclerView recyclerView) {
    }

    protected void onItemViewHolderCreated(@NotNull VH vh, int i) {
    }

    public void onViewAttachedToWindow(@NotNull VH vh) {
    }

    @Deprecated(message = "Please use removeAt()", replaceWith = @ReplaceWith(expression = "removeAt(position)", imports = {}))
    public void remove(@IntRange(from = 0) int i) {
    }

    public void remove(T t) {
    }

    public final void removeAllFooterView() {
    }

    public final void removeAllHeaderView() {
    }

    public void removeAt(@IntRange(from = 0) int i) {
    }

    public final void removeEmptyView() {
    }

    public final void removeFooterView(@NotNull View view) {
    }

    public final void removeHeaderView(@NotNull View view) {
    }

    @Deprecated(message = "Please use setData()", replaceWith = @ReplaceWith(expression = "setData(newData)", imports = {}))
    public void replaceData(@NotNull Collection<? extends T> collection) {
    }

    public final void setAdapterAnimation(@Nullable BaseAnimation baseAnimation) {
    }

    public final void setAnimationEnable(boolean z) {
    }

    public final void setAnimationFirstOnly(boolean z) {
    }

    public final void setAnimationWithDefault(@NotNull AnimationType animationType) {
    }

    public void setData(@IntRange(from = 0) int i, T t) {
    }

    public final void setData$view_release(@NotNull List<T> list) {
    }

    public final void setDiffCallback(@NotNull ItemCallback<T> itemCallback) {
    }

    public final void setDiffConfig(@NotNull BrvahAsyncDifferConfig<T> brvahAsyncDifferConfig) {
    }

    public void setDiffNewData(@NotNull @NonNull DiffResult diffResult, @NotNull List<T> list) {
    }

    public void setDiffNewData(@Nullable List<T> list) {
    }

    public final void setEmptyView(int i) {
    }

    public final void setEmptyView(@NotNull View view) {
    }

    @JvmOverloads
    public final int setFooterView(@NotNull View view) {
        return 0;
    }

    @JvmOverloads
    public final int setFooterView(@NotNull View view, int i) {
        return 0;
    }

    @JvmOverloads
    public final int setFooterView(@NotNull View view, int i, int i2) {
        return 0;
    }

    public final void setFooterViewAsFlow(boolean z) {
    }

    public final void setFooterWithEmptyEnable(boolean z) {
    }

    protected void setFullSpan(@NotNull ViewHolder viewHolder) {
    }

    public void setGridSpanSizeLookup(@Nullable GridSpanSizeLookup gridSpanSizeLookup) {
    }

    @JvmOverloads
    public final int setHeaderView(@NotNull View view) {
        return 0;
    }

    @JvmOverloads
    public final int setHeaderView(@NotNull View view, int i) {
        return 0;
    }

    @JvmOverloads
    public final int setHeaderView(@NotNull View view, int i, int i2) {
        return 0;
    }

    public final void setHeaderViewAsFlow(boolean z) {
    }

    public final void setHeaderWithEmptyEnable(boolean z) {
    }

    public void setList(@Nullable Collection<? extends T> collection) {
    }

    public final void setMLoadMoreModule$view_release(@Nullable BaseLoadMoreModule baseLoadMoreModule) {
    }

    public final void setMRecyclerView$view_release(@Nullable RecyclerView recyclerView) {
    }

    @Deprecated(message = "Please use setNewInstance(), This method will be removed in the next version", replaceWith = @ReplaceWith(expression = "setNewInstance(data)", imports = {}))
    public void setNewData(@Nullable List<T> list) {
    }

    public void setNewInstance(@Nullable List<T> list) {
    }

    protected void setOnItemChildClick(@NotNull View view, int i) {
    }

    public void setOnItemChildClickListener(@Nullable OnItemChildClickListener onItemChildClickListener) {
    }

    protected boolean setOnItemChildLongClick(@NotNull View view, int i) {
        return false;
    }

    public void setOnItemChildLongClickListener(@Nullable OnItemChildLongClickListener onItemChildLongClickListener) {
    }

    protected void setOnItemClick(@NotNull View view, int i) {
    }

    public void setOnItemClickListener(@Nullable OnItemClickListener onItemClickListener) {
    }

    protected boolean setOnItemLongClick(@NotNull View view, int i) {
        return false;
    }

    public void setOnItemLongClickListener(@Nullable OnItemLongClickListener onItemLongClickListener) {
    }

    public final void setRecyclerView(@NotNull RecyclerView recyclerView) {
    }

    public final void setUseEmpty(boolean z) {
    }

    public final void setWeakRecyclerView(@NotNull WeakReference<RecyclerView> weakReference) {
    }

    protected void startAnim(@NotNull Animator animator, int i) {
    }
}