package com.tpln.classwork.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.tpln.classword.databinding.FootviewBinding;
import java.util.List;

public class BaseAdapter<T> extends Adapter<ViewHolder> {
    protected static final int LOAD_COMPLETE = 100;
    public static final int LOAD_EMPTY_FOOTER = 103;
    public static final int LOAD_ING = 101;
    public static final int LOAD_OTHERS = 104;
    public static final int LOAD_OVER = 102;
    protected static final int TYPE_FOOTER = 1;
    protected static final int TYPE_NORMAL = 0;
    protected OnItemDeleteClickListener<T> deleteClickListener;
    protected LayoutInflater inflater;
    protected int loadType;
    public Context mContext;
    protected List<T> mDatas;
    protected OnItemClickListener<T> onItemClickListener;

    public static class FootLoadHolder extends ViewHolder {
        public FootviewBinding binding;

        public FootLoadHolder(View view) {
        }
    }

    public interface OnItemClickListener<T> {
        void onItemClickListener(int i, T t);
    }

    public interface OnItemDeleteClickListener<T> {
        void onItemDeleteClickListener(int i, T t);
    }

    public BaseAdapter(Context context) {
    }

    public BaseAdapter(Context context, List<T> list) {
    }

    public int currentLoadType() {
        return 0;
    }

    public List<T> getDatas() {
        return null;
    }

    public T getIndexEntity(int i) {
        return null;
    }

    public int getItemCount() {
        return 0;
    }

    public int getItemViewType(int i) {
        return 0;
    }

    public T getLastEntity() {
        return null;
    }

    public void onBindViewHolder(ViewHolder viewHolder, int i) {
    }

    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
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
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public synchronized void setDatas(int r3, java.util.List<T> r4) {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.classwork.adapter.BaseAdapter.setDatas(int, java.util.List):void");
    }

    public void setDatas(List<T> list) {
    }

    public void setDeleteClickListener(OnItemDeleteClickListener onItemDeleteClickListener) {
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
    }

    public void showLoadding() {
    }
}