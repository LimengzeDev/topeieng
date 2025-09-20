package com.tope365.readapp.maincomponent.ui.activity;

import android.content.BroadcastReceiver;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.commonutils.download.FileDownLoaderUtils.OnDownLoadListener;
import com.readapp.basecommon.widget.CountdownTimeView;
import com.readapp.basecommon.widget.SilentTab;
import com.readapp.bean.SilentExamModel;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.ExamSilentTestFragmentAdapter;
import com.tope365.readapp.maincomponent.model.bean.SilentReadExamTestModel;
import com.tope365.readapp.maincomponent.model.bean.SilentReadExamTestModel.ExerciseListBean;
import com.tope365.readapp.maincomponent.model.bean.SilentReadITemModel;
import com.tope365.readapp.maincomponent.model.response.TestBookResponse.TestBookModel;
import com.tope365.readapp.maincomponent.ui.adapter.SilentExamArticleAdapter;
import com.tope365.readapp.maincomponent.ui.fragment.ExamSilentTestTabFragment;
import com.tope365.readapp.maincomponent.ui.view.ExamVDHLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

@Route(path = "/enread/silentexam")
public class ExamSilentReadActivity extends BaseMvcActivity {
    private SilentReadExamTestModel SilentReadExamTestModel;
    private List<String> analysisAnswer;
    private String answer;
    private LinearLayout backLayout;
    private String bookBranch;
    private List<HashMap<String, String>> bookContentList;
    private String bookID;
    private ArrayList<String> bookList;
    private String bookPath;
    private String cacheAnswer;
    private ArrayList<Integer> choiseList;
    private RelativeLayout collectionLayout;
    private CountdownTimeView ctv;
    private SilentTab currentTab;
    private List<Map<String, Object>> displayContentList;
    private int errorCount;
    private RelativeLayout examLayout;
    private SilentExamModel examModel;
    private ExamVDHLayout examVDHlayout;
    private int exerciseKind;
    private List<ExerciseListBean> exerciseList;
    private FrameLayout flGrayBack;
    private ArrayList<ExamSilentTestTabFragment> fragments;
    private Handler handler;
    private View headerView;
    private String imageType;
    private Integer isCollect;
    private boolean isNeedCache;
    private int isOptional;
    private boolean isPass;
    private boolean isPauseTimer;
    private boolean isShowAnalyze;
    private boolean isUpdateLoading;
    private ImageView ivCollection;
    private LinearLayout llBottom;
    private LinearLayout llError;
    private LinearLayout llTest;
    private SilentExamArticleAdapter mAdapter;
    private String next;
    private final long oneMinute;
    private ExamSilentTestFragmentAdapter personalFragmentAdapter;
    private String pkId;
    private int pkStudentSource;
    private BroadcastReceiver receiver;
    private ArrayList<Integer> rightAnswers;
    private RelativeLayout rlBottomSheet;
    private RelativeLayout rlExamContent;
    private RelativeLayout rlGrayLayout;
    private RecyclerView rvTest;
    private Boolean saveData;
    private Boolean showTranslateDialog;
    private List<SilentTab> tabList;
    private LinearLayout tabsLayout;
    private TimerTask task;
    private String testID;
    private long time;
    private Timer timer;
    private long totalCastTime;
    private long totalTime;
    private TextView tvCollect;
    private TextView tvFinish;
    private TextView tvTestContentAnalyze;
    private TextView tvTitle;
    private TextView tvUpdate;
    private ViewPager viewpager;
    private final int what_1;
    private final int what_2;

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.ExamSilentReadActivity$1 */
    class AnonymousClass1 extends Handler {
        final /* synthetic */ ExamSilentReadActivity this$0;

        AnonymousClass1(ExamSilentReadActivity examSilentReadActivity, Looper looper) {
        }

        public void handleMessage(@NonNull Message message) {
        }
    }

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.ExamSilentReadActivity$2 */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ ExamSilentReadActivity this$0;
        final /* synthetic */ TestBookModel val$model;

        AnonymousClass2(ExamSilentReadActivity examSilentReadActivity, TestBookModel testBookModel) {
        }

        public void run() {
        }
    }

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.ExamSilentReadActivity$3 */
    class AnonymousClass3 implements OnDownLoadListener {
        final /* synthetic */ ExamSilentReadActivity this$0;
        final /* synthetic */ String val$bookId;
        final /* synthetic */ String val$bookKey;
        final /* synthetic */ String val$bookVersion;

        AnonymousClass3(ExamSilentReadActivity examSilentReadActivity, String str, String str2, String str3) {
        }

        public void completed() {
        }

        public void error(Throwable th) {
        }

        public void onPause() {
        }

        public void progress(int i) {
        }
    }

    private List<SilentReadITemModel> AnalyzeAnswer() {
        return null;
    }

    static /* synthetic */ void access$000(ExamSilentReadActivity examSilentReadActivity, String str, String str2, int i) {
    }

    static /* synthetic */ void access$1100(ExamSilentReadActivity examSilentReadActivity) {
    }

    static /* synthetic */ void access$1700(ExamSilentReadActivity examSilentReadActivity) {
    }

    static /* synthetic */ void access$400(ExamSilentReadActivity examSilentReadActivity) {
    }

    static /* synthetic */ void access$700(ExamSilentReadActivity examSilentReadActivity, int i) {
    }

    static /* synthetic */ void access$900(ExamSilentReadActivity examSilentReadActivity, SilentTab silentTab) {
    }

    private void assignViews() {
    }

    private void bindKnowledgeData(SilentReadExamTestModel silentReadExamTestModel) {
    }

    private void closePage() {
    }

    private void collectOrUncollectBook() {
    }

    private void downloadBook(String str, String str2, String str3, int i, String str4, String str5) {
    }

    private void getCacheProgress() {
    }

    private String getReadBookPath(TestBookModel testBookModel) {
        return null;
    }

    private void initAnswerAndQuestion(SilentReadExamTestModel silentReadExamTestModel) {
    }

    private void initCacheAnswer(List<ExerciseListBean> list) {
    }

    private void initKnowledgeHeader(SilentReadExamTestModel silentReadExamTestModel) {
    }

    private void initListener() {
    }

    private void initQuestionNumInfo() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private /* synthetic */ void j(int r5, int r6) {
        /*
        r4 = this;
        return;	 Catch:{ Exception -> 0x0004 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.ExamSilentReadActivity.j(int, int):void");
    }

    @SensorsDataInstrumented
    private /* synthetic */ void l(int i, SilentTab silentTab, View view) {
    }

    private void loadBook(TestBookModel testBookModel) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private void readUserAgreementFromAsset(java.lang.String r7, java.lang.String r8, int r9) {
        /*
        r6 = this;
        return;	 Catch:{ Exception -> 0x005c }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.ExamSilentReadActivity.readUserAgreementFromAsset(java.lang.String, java.lang.String, int):void");
    }

    private void recordTimeAndAnswer() {
    }

    private int removeReadedBook(String str) {
        return 0;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0002
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private int removeReadedBookZIP(java.lang.String r9) {
        /*
        r8 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.ExamSilentReadActivity.removeReadedBookZIP(java.lang.String):int");
    }

    private void requestMeasure() {
    }

    private void setTabAnswer(int i, SilentTab silentTab) {
    }

    private void showError() {
    }

    private void showKnowledgeData(String str) {
    }

    private void showNone() {
    }

    private void stopTimer() {
    }

    private void timeCast() {
    }

    private void toGetTestInfo() {
    }

    private void toUpdate() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private void updateProgressDialog(int r4) {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x0028 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.ExamSilentReadActivity.updateProgressDialog(int):void");
    }

    private void updateTabView(int i, int i2) {
    }

    private void updateTabViewBySelect(SilentTab silentTab) {
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    public /* synthetic */ void k(int i, int i2) {
    }

    public /* synthetic */ void m(int i, SilentTab silentTab, View view) {
    }

    public void onBackPressed() {
    }

    @SensorsDataInstrumented
    public void onClick(View view) {
    }

    protected void onDestroy() {
    }

    protected void onPause() {
    }

    protected void onResume() {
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
    public <E> void onSuccess(int r5, java.lang.String r6, E r7) {
        /*
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.ExamSilentReadActivity.onSuccess(int, java.lang.String, java.lang.Object):void");
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void onfail(int i, String str) {
    }

    public void reflash() {
    }

    public boolean setHasWL() {
        return true;
    }

    public String setTag() {
        return null;
    }

    public int setXMLView() {
        return 0;
    }
}