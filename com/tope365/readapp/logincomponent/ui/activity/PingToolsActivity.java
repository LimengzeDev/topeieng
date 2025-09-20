package com.tope365.readapp.logincomponent.ui.activity;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import s.h.e.l.l.C;

public class PingToolsActivity extends Activity implements OnClickListener {
    private static final String[] p = new String[]{"readapp.tope365.com", "ppe.tope365.com", "10.10.0.92:8383", "mtreadapp.tope365.com"};
    private int a;
    private TextView b;
    private TextView c;
    String d;
    final Message e;
    private Button f;
    private Button g;
    private Button h;
    private EditText i;
    private TextView j;
    private boolean k;
    private Thread l;
    private UIHandler m;
    private Spinner n;
    private ArrayAdapter<String> o;

    class SpinnerSelectedListener implements OnItemSelectedListener {
        final /* synthetic */ PingToolsActivity a;

        SpinnerSelectedListener(PingToolsActivity pingToolsActivity) {
        }

        @SensorsDataInstrumented
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        }

        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    private class UIHandler extends Handler {
        final /* synthetic */ PingToolsActivity a;

        private UIHandler(PingToolsActivity pingToolsActivity) {
        }

        /* synthetic */ UIHandler(PingToolsActivity pingToolsActivity, AnonymousClass1 anonymousClass1) {
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:51)
            	at jadx.core.ProcessClass.process(Unknown Source:54)
            	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
            	at jadx.api.JavaClass.decompile(Unknown Source:19)
            */
        public void handleMessage(android.os.Message r7) {
            /*
            r6 = this;
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.logincomponent.ui.activity.PingToolsActivity.UIHandler.handleMessage(android.os.Message):void");
        }
    }

    static {
        C.i(167772174);
    }

    private void n() {
    }

    @SensorsDataInstrumented
    public void onClick(View view) {
    }

    protected native void onCreate(Bundle bundle);

    protected void onStart() {
    }
}