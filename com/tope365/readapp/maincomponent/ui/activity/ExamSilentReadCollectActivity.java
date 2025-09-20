package com.tope365.readapp.maincomponent.ui.activity;

import android.content.BroadcastReceiver;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.commonutils.download.FileDownLoaderUtils.OnDownLoadListener;
import com.readapp.basecommon.widget.CountdownTimeView;
import com.readapp.basecommon.widget.SilentTab;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.ExamSilentTestFragmentAdapter;
import com.tope365.readapp.maincomponent.model.bean.SilentReadExamTestModel;
import com.tope365.readapp.maincomponent.model.bean.SilentReadExamTestModel.ExerciseListBean;
import com.tope365.readapp.maincomponent.model.bean.SilentReadITemModel;
import com.tope365.readapp.maincomponent.model.response.TestBookResponse.TestBookModel;
import com.tope365.readapp.maincomponent.ui.adapter.SilentExamArticleAdapter;
import com.tope365.readapp.maincomponent.ui.callback.OnSureClick;
import com.tope365.readapp.maincomponent.ui.fragment.ExamSilentTestTabFragment;
import com.tope365.readapp.maincomponent.ui.view.ExamVDHLayout;
import com.tope365.readapp.maincomponent.ui.view.QuitSRDialog;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

@Route(path = "/maincomponent/silentexamcollect")
public class ExamSilentReadCollectActivity extends BaseMvcActivity implements OnSureClick {
    private SilentReadExamTestModel SilentReadExamTestModel;
    private String answer;
    private LinearLayout backLayout;
    private String bookBranch;
    private List<HashMap<String, String>> bookContentList;
    private String bookID;
    private ArrayList<String> bookList;
    private String bookPath;
    private ArrayList<Integer> choiseList;
    private RelativeLayout collectionLayout;
    private CountdownTimeView ctv;
    private SilentTab currentTab;
    private List<Map<String, Object>> displayContentList;
    private RelativeLayout examLayout;
    private ExamVDHLayout examVDHlayout;
    private int exerciseKind;
    private List<ExerciseListBean> exerciseList;
    private FrameLayout flGrayBack;
    private ArrayList<ExamSilentTestTabFragment> fragments;
    private Handler handler;
    private View headerView;
    private String imageType;
    private Integer isCollect;
    private boolean isPauseTimer;
    private boolean isShowAnalyze;
    private ImageView ivCollection;
    private LinearLayout llBottom;
    private LinearLayout llError;
    private LinearLayout llTest;
    private SilentExamArticleAdapter mAdapter;
    private QuitSRDialog mExitDialog;
    private long oneMinute;
    private ExamSilentTestFragmentAdapter personalFragmentAdapter;
    private ArrayList<Long> questionIDs;
    private BroadcastReceiver receiver;
    private ArrayList<Integer> rightAnswers;
    private RelativeLayout rlBottomSheet;
    private RelativeLayout rlExamContent;
    private RelativeLayout rlGrayLayout;
    private RecyclerView rvTest;
    private SimpleDateFormat sdf;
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

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.ExamSilentReadCollectActivity$1 */
    class AnonymousClass1 implements OnDownLoadListener {
        final /* synthetic */ ExamSilentReadCollectActivity this$0;
        final /* synthetic */ String val$bookId;
        final /* synthetic */ String val$bookKey;
        final /* synthetic */ String val$bookName;
        final /* synthetic */ String val$bookVersion;
        final /* synthetic */ int val$level;

        AnonymousClass1(ExamSilentReadCollectActivity examSilentReadCollectActivity, String str, String str2, String str3, int i, String str4) {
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

    /* renamed from: com.tope365.readapp.maincomponent.ui.activity.ExamSilentReadCollectActivity$3 */
    class AnonymousClass3 implements OnClickListener {
        final /* synthetic */ ExamSilentReadCollectActivity this$0;
        final /* synthetic */ int val$finalI;
        final /* synthetic */ SilentTab val$tab;

        AnonymousClass3(ExamSilentReadCollectActivity examSilentReadCollectActivity, int i, SilentTab silentTab) {
        }

        @SensorsDataInstrumented
        public void onClick(View view) {
        }
    }

    private List<SilentReadITemModel> AnalyzeAnswer() {
        return null;
    }

    static /* synthetic */ void access$000(ExamSilentReadCollectActivity examSilentReadCollectActivity, int i) {
    }

    static /* synthetic */ void access$1400(ExamSilentReadCollectActivity examSilentReadCollectActivity, SilentTab silentTab) {
    }

    static /* synthetic */ void access$1600(ExamSilentReadCollectActivity examSilentReadCollectActivity) {
    }

    static /* synthetic */ void access$1800(ExamSilentReadCollectActivity examSilentReadCollectActivity) {
    }

    static /* synthetic */ void access$200(ExamSilentReadCollectActivity examSilentReadCollectActivity, String str, String str2, int i) {
    }

    static /* synthetic */ void access$500(ExamSilentReadCollectActivity examSilentReadCollectActivity) {
    }

    static /* synthetic */ void access$600(ExamSilentReadCollectActivity examSilentReadCollectActivity, int i, int i2, boolean z) {
    }

    private void assignViews() {
    }

    private void bindKnowledgeData(SilentReadExamTestModel silentReadExamTestModel) {
    }

    private void closePage() {
    }

    private void closeThisPage() {
    }

    private void collectOrUncollectBook() {
    }

    private void downloadBook(String str, String str2, String str3, int i, String str4, String str5) {
    }

    private String getReadBookPath(TestBookModel testBookModel) {
        return null;
    }

    private void initAnswerAndQuestion(SilentReadExamTestModel silentReadExamTestModel) {
    }

    private void initKnowledgeHeader(SilentReadExamTestModel silentReadExamTestModel) {
    }

    private void initListener() {
    }

    private void loadBook(TestBookModel testBookModel) {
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
    private void readUserAgreementFromAsset(java.lang.String r7, java.lang.String r8, int r9) {
        /*
        r6 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.ExamSilentReadCollectActivity.readUserAgreementFromAsset(java.lang.String, java.lang.String, int):void");
    }

    private void recordTime() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.ExamSilentReadCollectActivity.removeReadedBookZIP(java.lang.String):int");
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
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.ExamSilentReadCollectActivity.updateProgressDialog(int):void");
    }

    private void updateTabView(int i, int i2, boolean z) {
    }

    private void updateTabViewBySelect(SilentTab silentTab) {
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    public void onBackPressed() {
    }

    public void onClick() {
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
    public <E> void onSuccess(int r3, java.lang.String r4, E r5) {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.maincomponent.ui.activity.ExamSilentReadCollectActivity.onSuccess(int, java.lang.String, java.lang.Object):void");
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