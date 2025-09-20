package com.tope365.readapp.maincomponent.ui.personalinfo;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.android.material.tabs.TabLayout.OnTabSelectedListener;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.readapp.maincomponent.ui.fragment.personal.FavoriteBVFragment;
import com.tope365.readapp.maincomponent.ui.fragment.personal.FavoriteETPFragment;
import com.tope365.readapp.maincomponent.ui.fragment.personal.FavoriteSentenceFragment;
import com.tpln.module.personal.word.FavoriteWordFragment;
import com.tpln.module.quickest.fragment.FavoriteETPListenFragment;
import com.tpln.module.quickest.fragment.FavoriteQuickestFragment;
import com.tpln.refactor.databinding.ActivityFavoriteListBinding;
import java.util.ArrayList;
import java.util.Map;
import s.h.e.l.l.C;

/*  JADX ERROR: IndexOutOfBoundsException in pass: ClassModifier
    java.lang.IndexOutOfBoundsException: Index: 0
    	at java.util.Collections$EmptyList.get(Collections.java:4511)
    	at jadx.core.dex.nodes.InsnNode.getArg(Unknown Source:2)
    	at jadx.core.dex.visitors.ClassModifier.removeBridgeMethod(Unknown Source:30)
    	at jadx.core.dex.visitors.ClassModifier.removeSyntheticMethods(Unknown Source:18)
    	at jadx.core.dex.visitors.ClassModifier.visit(Unknown Source:88)
    	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:0)
    	at jadx.core.ProcessClass.process(Unknown Source:54)
    	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
    	at jadx.api.JavaClass.decompile(Unknown Source:19)
    */
@Route(name = "收藏列表", path = "/maincomponent/favorite")
public class FavoriteListActivity extends BaseBlueTitleActivity {
    private final int SYNOBSERVER_BOOK_KEY;
    private final int SYNOBSERVER_ETP_KEY;
    private final int SYNOBSERVER_ETP_LISTEN_KEY;
    private final int SYNOBSERVER_INITIATION_KEY;
    private final int SYNOBSERVER_QUICKEST_KEY;
    private final int SYNOBSERVER_SENTENCE_KEY;
    private final int SYNOBSERVER_VIDEO_KEY;
    private final int SYNOBSERVER_WORD_KEY;
    private String TAG;
    private ArrayList<String> arrayList;
    protected ActivityFavoriteListBinding binding;
    protected FavoriteBVFragment bvFragment;
    protected FavoriteETPFragment etpFragment;
    protected FavoriteETPListenFragment etpListenFragment;
    protected int finalCurrentPage;
    protected ArrayList<Fragment> fragments;
    protected Fragment mAvFavoriteFragment;
    private boolean mIsInit4;
    protected OnClickListener mOnClickListener;
    private OnTabSelectedListener mOnTabSelectListener;
    Map<Integer, String> mPageIndexInfo;
    protected FavoriteQuickestFragment quickestFragment;
    protected FavoriteSentenceFragment sentenceFragment;
    protected SlidingPagerAdapter slidingPagerAdapter;
    protected FavoriteWordFragment wordFragment;

    public class SlidingPagerAdapter extends FragmentPagerAdapter {
        final /* synthetic */ FavoriteListActivity this$0;

        public SlidingPagerAdapter(FavoriteListActivity favoriteListActivity, FragmentManager fragmentManager) {
        }

        public int getCount() {
            return 0;
        }

        public Object getItem(int i) {
            return null;
        }

        public CharSequence getPageTitle(int i) {
            return null;
        }
    }

    static {
        C.i(167772185);
    }

    @SensorsDataInstrumented
    private /* synthetic */ void a(View view) {
    }

    static /* synthetic */ void access$100(FavoriteListActivity favoriteListActivity, int i) {
    }

    private void initCurrentAction(int i) {
    }

    public /* synthetic */ boolean b(View view) {
        return;
    }

    public void init() {
    }

    protected native void onCreate(Bundle bundle);

    protected void onResume() {
    }
}