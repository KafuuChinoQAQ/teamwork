package com.ximalaya.ting.android.host.hybrid.providerSdk.o.a;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.view.dialog.l;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
public class a extends l {
    private String bRY;
    private String bRZ;
    private String bSa;
    private String bSb;
    private TextView bSc;
    private InterfaceC0222a bSd;
    private EditText sG;

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.a$a, reason: collision with other inner class name */
    public interface InterfaceC0222a {
        void ha(String str);
    }

    public a(Context context) {
        super(context, com.ximalaya.ting.android.host.a.i.host_share_dialog);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        QE();
        initView();
        apply();
    }

    private void apply() {
        if (!TextUtils.isEmpty(this.bSa)) {
            this.sG.setHint(this.bSa);
        }
        if (!TextUtils.isEmpty(this.bRZ)) {
            this.bSc.setText(this.bRZ);
        }
        if (!TextUtils.isEmpty(this.bSb)) {
            if ("number".equals(this.bSb)) {
                this.sG.setInputType(2);
            } else if ("password".equals(this.bSb)) {
                this.sG.setInputType(129);
            }
        }
        if (!TextUtils.isEmpty(this.bRY)) {
            this.sG.setText(this.bRY);
            this.sG.setSelection(this.bRY.length());
        }
        this.bSc.setOnClickListener(new AnonymousClass1());
        this.sG.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.a.2
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                boolean z = keyEvent != null && 66 == keyEvent.getKeyCode() && keyEvent.getAction() == 0;
                if (i != 4 && i != 6 && !z) {
                    return false;
                }
                if (a.this.bSd != null) {
                    a.this.bSd.ha(a.this.sG.getText().toString());
                }
                if (a.this.isShowing()) {
                    a.this.dismiss();
                }
                return true;
            }
        });
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.a$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("InputDialog.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.hybrid.providerSdk.ui.dialog.InputDialog$1", "android.view.View", "v", "", "void"), 81);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (a.this.bSd != null) {
                a.this.bSd.ha(a.this.sG.getText().toString());
            }
            if (a.this.isShowing()) {
                a.this.dismiss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public void hb(String str) {
        this.bSa = str;
    }

    public void hc(String str) {
        this.bSb = str;
    }

    public void hd(String str) {
        this.bRY = str;
    }

    public void a(String str, InterfaceC0222a interfaceC0222a) {
        this.bRZ = str;
        this.bSd = interfaceC0222a;
    }

    private void initView() {
        this.sG = (EditText) findViewById(com.ximalaya.ting.android.host.a.e.edit_input);
        this.bSc = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.ok_btn);
    }

    private void QE() {
        setContentView(com.ximalaya.ting.android.host.a.f.hybrid_dialog_input);
        Window window = getWindow();
        window.clearFlags(2);
        window.setSoftInputMode(4);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        window.setGravity(80);
        window.setAttributes(attributes);
        window.setWindowAnimations(com.ximalaya.ting.android.host.a.i.host_popup_window_from_bottom_animation);
        setCanceledOnTouchOutside(true);
    }
}
