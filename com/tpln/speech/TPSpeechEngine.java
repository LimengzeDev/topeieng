package com.tpln.speech;

import android.os.Handler;
import com.tencent.aai.AAIClient;
import com.tencent.aai.auth.AbsCredentialProvider;
import com.tencent.aai.listener.AudioRecognizeResultListener;
import com.tencent.aai.listener.AudioRecognizeStateListener;
import com.tencent.aai.listener.AudioRecognizeTimeoutListener;
import com.tencent.aai.model.AudioRecognizeRequest;
import com.tencent.aai.model.type.AudioRecognizeConfiguration;
import com.tpln.core.router.provider.SpeechEngineCallback;
import com.tpln.speech.interfaces.TPSpeechEngineInitListener;
import java.io.DataOutputStream;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0016\u0018\u0000 s2\u00020\u0001:\u0001sB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J2\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020_2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010a\u001a\u00020\u00122\n\b\u0002\u0010b\u001a\u0004\u0018\u00010(H\u0002J\b\u0010c\u001a\u00020]H\u0016J\b\u0010d\u001a\u00020]H\u0002J\u0006\u0010e\u001a\u00020]J\b\u0010f\u001a\u00020]H\u0016J\b\u0010g\u001a\u00020]H\u0002J\b\u0010h\u001a\u00020]H\u0002J\b\u0010i\u001a\u00020&H\u0016J\u0006\u0010j\u001a\u00020]J\u0010\u0010k\u001a\u00020\u00002\b\u0010l\u001a\u0004\u0018\u00010UJ\b\u0010m\u001a\u00020]H\u0002J\b\u0010n\u001a\u00020]H\u0016J\b\u0010o\u001a\u00020]H\u0016J\u001c\u0010p\u001a\u00020\u00002\u0006\u0010q\u001a\u00020D2\n\b\u0002\u0010r\u001a\u0004\u0018\u00010(H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012XD¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020&X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R\u0014\u00100\u001a\u00020\u0012XD¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0014R\u0014\u00102\u001a\u00020\u0012XD¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0014R\u0014\u00104\u001a\u00020\u0012XD¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0014R\u001a\u00106\u001a\u000207X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010<\u001a\u00020\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0014\"\u0004\b>\u0010\u001eR\u001a\u0010?\u001a\u00020&X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u000e\u0010C\u001a\u00020DX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010G\u001a\u00020&X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010@\"\u0004\bI\u0010BR\u001c\u0010J\u001a\u0004\u0018\u00010KX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001a\u0010P\u001a\u00020&X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010@\"\u0004\bR\u0010BR.\u0010S\u001a\"\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010U0Tj\u0010\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010U`VX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010W\u001a\u00020&XD¢\u0006\b\n\u0000\u001a\u0004\bX\u0010@R\u0014\u0010Y\u001a\u00020\u0012XD¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010\u0014R\u000e\u0010[\u001a\u00020(X\u000e¢\u0006\u0002\n\u0000¨\u0006t"}, d2 = {"Lcom/tpln/speech/TPSpeechEngine;", "", "()V", "aaiClient", "Lcom/tencent/aai/AAIClient;", "getAaiClient", "()Lcom/tencent/aai/AAIClient;", "setAaiClient", "(Lcom/tencent/aai/AAIClient;)V", "audioRecognizeResultlistener", "Lcom/tencent/aai/listener/AudioRecognizeResultListener;", "audioRecognizeStateListener", "Lcom/tencent/aai/listener/AudioRecognizeStateListener;", "audioRecognizeTimeoutListener", "Lcom/tencent/aai/listener/AudioRecognizeTimeoutListener;", "getAudioRecognizeTimeoutListener", "()Lcom/tencent/aai/listener/AudioRecognizeTimeoutListener;", "convertNumMode", "", "getConvertNumMode", "()I", "credentialProvider", "Lcom/tencent/aai/auth/AbsCredentialProvider;", "getCredentialProvider", "()Lcom/tencent/aai/auth/AbsCredentialProvider;", "setCredentialProvider", "(Lcom/tencent/aai/auth/AbsCredentialProvider;)V", "currentRequestId", "getCurrentRequestId", "setCurrentRequestId", "(I)V", "dataOutputStream", "Ljava/io/DataOutputStream;", "getDataOutputStream", "()Ljava/io/DataOutputStream;", "setDataOutputStream", "(Ljava/io/DataOutputStream;)V", "engineRunning", "", "fileName", "", "getFileName", "()Ljava/lang/String;", "setFileName", "(Ljava/lang/String;)V", "filePath", "getFilePath", "setFilePath", "filterDirty", "getFilterDirty", "filterModal", "getFilterModal", "filterPunc", "getFilterPunc", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "setHandler", "(Landroid/os/Handler;)V", "initState", "getInitState", "setInitState", "isSaveAudioRecordFiles", "()Z", "setSaveAudioRecordFiles", "(Z)V", "localVoiceFunType", "Lcom/tpln/speech/TPSpeechFunType;", "mBookId", "mCurrentIndex", "mDisableRepeatStart", "getMDisableRepeatStart", "setMDisableRepeatStart", "mExecutorService", "Ljava/util/concurrent/ExecutorService;", "getMExecutorService", "()Ljava/util/concurrent/ExecutorService;", "setMExecutorService", "(Ljava/util/concurrent/ExecutorService;)V", "mIsRecording", "getMIsRecording", "setMIsRecording", "mListener", "Ljava/util/HashMap;", "Lcom/tpln/core/router/provider/SpeechEngineCallback;", "Lkotlin/collections/HashMap;", "openSilentDetectTimeOut", "getOpenSilentDetectTimeOut", "openVad", "getOpenVad", "userId", "callback", "", "speechType", "Lcom/tpln/speech/TPSpeechEngineType;", "value", "code", "message", "cancelAudioRecognize", "convertVoiceFile", "deleteVoiceFile", "disableRepeatStart", "dismissLoading", "initEngine", "isRecording", "remove", "setListener", "listener", "showLoading", "startAudioRecognize", "stopAudioRecognize", "updateWavPath", "speechFunType", "bookId", "Companion", "xsengine_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: TPSpeechEngine.kt */
public class TPSpeechEngine {
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    @Nullable
    private static TPSpeechEngineInitListener mInitListener;
    @Nullable
    private static volatile TPSpeechEngine mInstance;
    @Nullable
    private AAIClient aaiClient;
    @NotNull
    private final AudioRecognizeResultListener audioRecognizeResultlistener;
    @NotNull
    private final AudioRecognizeStateListener audioRecognizeStateListener;
    @NotNull
    private final AudioRecognizeTimeoutListener audioRecognizeTimeoutListener;
    private final int convertNumMode;
    @Nullable
    private AbsCredentialProvider credentialProvider;
    private int currentRequestId;
    @Nullable
    private DataOutputStream dataOutputStream;
    private boolean engineRunning;
    @Nullable
    private String fileName;
    @Nullable
    private String filePath;
    private final int filterDirty;
    private final int filterModal;
    private final int filterPunc;
    @NotNull
    private Handler handler;
    private volatile int initState;
    private boolean isSaveAudioRecordFiles;
    @NotNull
    private TPSpeechFunType localVoiceFunType;
    @Nullable
    private String mBookId;
    private int mCurrentIndex;
    private boolean mDisableRepeatStart;
    @Nullable
    private ExecutorService mExecutorService;
    private boolean mIsRecording;
    @NotNull
    private HashMap<String, SpeechEngineCallback> mListener;
    private final boolean openSilentDetectTimeOut;
    private final int openVad;
    @NotNull
    private String userId;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\u0006J\u0012\u0010\u000b\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tpln/speech/TPSpeechEngine$Companion;", "", "()V", "mInitListener", "Lcom/tpln/speech/interfaces/TPSpeechEngineInitListener;", "mInstance", "Lcom/tpln/speech/TPSpeechEngine;", "getMInstance", "()Lcom/tpln/speech/TPSpeechEngine;", "setMInstance", "(Lcom/tpln/speech/TPSpeechEngine;)V", "getInstance", "initListener", "xsengine_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: TPSpeechEngine.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public final TPSpeechEngine getInstance() {
            return null;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0002
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:51)
            	at jadx.core.ProcessClass.process(Unknown Source:54)
            	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
            	at jadx.core.ProcessClass.process(Unknown Source:68)
            	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
            	at jadx.api.JavaClass.decompile(Unknown Source:19)
            */
        @org.jetbrains.annotations.NotNull
        public final com.tpln.speech.TPSpeechEngine getInstance(@org.jetbrains.annotations.Nullable com.tpln.speech.interfaces.TPSpeechEngineInitListener r4) {
            /*
            r3 = this;
            r0 = 0;
            return r0;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tpln.speech.TPSpeechEngine.Companion.getInstance(com.tpln.speech.interfaces.TPSpeechEngineInitListener):com.tpln.speech.TPSpeechEngine");
        }

        @Nullable
        public final TPSpeechEngine getMInstance() {
            return null;
        }

        public final void setMInstance(@Nullable TPSpeechEngine tPSpeechEngine) {
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: TPSpeechEngine.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TPSpeechEngineType.values().length];
            iArr[TPSpeechEngineType.START_RECORD.ordinal()] = 1;
            iArr[TPSpeechEngineType.VOLUME.ordinal()] = 2;
            iArr[TPSpeechEngineType.RESULT.ordinal()] = 3;
            iArr[TPSpeechEngineType.FIRST_VOICE_FLOW_TIMEOUT.ordinal()] = 4;
            iArr[TPSpeechEngineType.NEXT_VOICE_FLOW_TIMEOUT.ordinal()] = 5;
            iArr[TPSpeechEngineType.STOP_RECORD.ordinal()] = 6;
            iArr[TPSpeechEngineType.UPLOAD_MP3.ordinal()] = 7;
            iArr[TPSpeechEngineType.ERROR.ordinal()] = 8;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private TPSpeechEngine() {
    }

    public /* synthetic */ TPSpeechEngine(DefaultConstructorMarker defaultConstructorMarker) {
    }

    public static /* synthetic */ void a(TPSpeechEngine tPSpeechEngine) {
    }

    public static final /* synthetic */ void access$dismissLoading(TPSpeechEngine tPSpeechEngine) {
    }

    public static final /* synthetic */ void access$setMInitListener$cp(TPSpeechEngineInitListener tPSpeechEngineInitListener) {
    }

    public static final /* synthetic */ void access$setMInstance$cp(TPSpeechEngine tPSpeechEngine) {
    }

    public static /* synthetic */ void b() {
    }

    public static /* synthetic */ void c(TPSpeechEngine tPSpeechEngine) {
    }

    private final void callback(TPSpeechEngineType tPSpeechEngineType, Object obj, int i, String str) {
    }

    static /* synthetic */ void callback$default(TPSpeechEngine tPSpeechEngine, TPSpeechEngineType tPSpeechEngineType, Object obj, int i, String str, int i2, Object obj2) {
    }

    /* renamed from: callback$lambda-7 */
    private static final void m455callback$lambda-7(TPSpeechEngine tPSpeechEngine, TPSpeechEngineType tPSpeechEngineType, Object obj, String str) {
    }

    /* renamed from: cancelAudioRecognize$lambda-4 */
    private static final void m456cancelAudioRecognize$lambda-4(TPSpeechEngine tPSpeechEngine) {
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
    private final void convertVoiceFile() {
        /*
        r13 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.speech.TPSpeechEngine.convertVoiceFile():void");
    }

    public static /* synthetic */ void d(TPSpeechEngine tPSpeechEngine, AudioRecognizeRequest audioRecognizeRequest, AudioRecognizeConfiguration audioRecognizeConfiguration) {
    }

    private final void dismissLoading() {
    }

    /* renamed from: dismissLoading$lambda-1 */
    private static final void m457dismissLoading$lambda-1() {
    }

    public static /* synthetic */ void e(TPSpeechEngine tPSpeechEngine, TPSpeechEngineType tPSpeechEngineType, Object obj, String str) {
    }

    public static /* synthetic */ void f() {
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
    private final synchronized void initEngine() {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.speech.TPSpeechEngine.initEngine():void");
    }

    private final void showLoading() {
    }

    /* renamed from: showLoading$lambda-0 */
    private static final void m458showLoading$lambda-0() {
    }

    /* renamed from: startAudioRecognize$lambda-2 */
    private static final void m459startAudioRecognize$lambda-2(TPSpeechEngine tPSpeechEngine, AudioRecognizeRequest audioRecognizeRequest, AudioRecognizeConfiguration audioRecognizeConfiguration) {
    }

    /* renamed from: stopAudioRecognize$lambda-3 */
    private static final void m460stopAudioRecognize$lambda-3(TPSpeechEngine tPSpeechEngine) {
    }

    public void cancelAudioRecognize() {
    }

    public final void deleteVoiceFile() {
    }

    public void disableRepeatStart() {
    }

    @Nullable
    public final AAIClient getAaiClient() {
        return null;
    }

    @NotNull
    public final AudioRecognizeTimeoutListener getAudioRecognizeTimeoutListener() {
        return null;
    }

    public final int getConvertNumMode() {
        return 0;
    }

    @Nullable
    public final AbsCredentialProvider getCredentialProvider() {
        return null;
    }

    public final int getCurrentRequestId() {
        return 0;
    }

    @Nullable
    public final DataOutputStream getDataOutputStream() {
        return null;
    }

    @Nullable
    public final String getFileName() {
        return null;
    }

    @Nullable
    public final String getFilePath() {
        return null;
    }

    public final int getFilterDirty() {
        return 0;
    }

    public final int getFilterModal() {
        return 0;
    }

    public final int getFilterPunc() {
        return 0;
    }

    @NotNull
    public final Handler getHandler() {
        return null;
    }

    public final int getInitState() {
        return 0;
    }

    public final boolean getMDisableRepeatStart() {
        return false;
    }

    @Nullable
    public final ExecutorService getMExecutorService() {
        return null;
    }

    public final boolean getMIsRecording() {
        return false;
    }

    public final boolean getOpenSilentDetectTimeOut() {
        return false;
    }

    public final int getOpenVad() {
        return 0;
    }

    public boolean isRecording() {
        return false;
    }

    public final boolean isSaveAudioRecordFiles() {
        return false;
    }

    public final void remove() {
    }

    public final void setAaiClient(@Nullable AAIClient aAIClient) {
    }

    public final void setCredentialProvider(@Nullable AbsCredentialProvider absCredentialProvider) {
    }

    public final void setCurrentRequestId(int i) {
    }

    public final void setDataOutputStream(@Nullable DataOutputStream dataOutputStream) {
    }

    public final void setFileName(@Nullable String str) {
    }

    public final void setFilePath(@Nullable String str) {
    }

    public final void setHandler(@NotNull Handler handler) {
    }

    public final void setInitState(int i) {
    }

    @NotNull
    public final TPSpeechEngine setListener(@Nullable SpeechEngineCallback speechEngineCallback) {
        return null;
    }

    public final void setMDisableRepeatStart(boolean z) {
    }

    public final void setMExecutorService(@Nullable ExecutorService executorService) {
    }

    public final void setMIsRecording(boolean z) {
    }

    public final void setSaveAudioRecordFiles(boolean z) {
    }

    public void startAudioRecognize() {
    }

    public void stopAudioRecognize() {
    }

    @NotNull
    public TPSpeechEngine updateWavPath(@NotNull TPSpeechFunType tPSpeechFunType, @Nullable String str) {
        return null;
    }
}