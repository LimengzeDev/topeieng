package com.tope365.readapp.plugin.utils;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tope365.readapp.maincomponent.model.bean.JumpBookModel;
import com.tope365.readapp.maincomponent.ui.view.olddialog.JumpBookDialog;
import com.tpln.core.router.provider.SecurityProvider;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\u001a\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u000bH\u0014J\u0012\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/tope365/readapp/plugin/utils/HandlerPluginDialogActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "isInitOk", "", "jumpBookDialog", "Lcom/tope365/readapp/maincomponent/ui/view/olddialog/JumpBookDialog;", "securityProvider", "Lcom/tpln/core/router/provider/SecurityProvider;", "kotlin.jvm.PlatformType", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onKeyDown", "keyCode", "", "event", "Landroid/view/KeyEvent;", "onResume", "showSkipBookDialog", "it", "Lcom/tope365/readapp/maincomponent/model/bean/JumpBookModel;", "updateLanguage", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: HandlerPluginDialogActivity.kt */
public final class HandlerPluginDialogActivity extends AppCompatActivity {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private boolean isInitOk;
    @NotNull
    private final JumpBookDialog jumpBookDialog;
    private final SecurityProvider securityProvider;

    private final void showSkipBookDialog(JumpBookModel jumpBookModel) {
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
    private final void updateLanguage() {
        /*
        r5 = this;
        return;	 Catch:{ Exception -> 0x0066 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.plugin.utils.HandlerPluginDialogActivity.updateLanguage():void");
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    protected void onCreate(@Nullable Bundle bundle) {
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    protected void onResume() {
    }
}