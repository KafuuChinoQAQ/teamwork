package com.ximalaya.ting.android.host.hybrid.providerSdk.o.a;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.view.dialog.l;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
public class i extends l {
    private TextView bIr;
    private String bRY;
    private String bRZ;
    private TextView bSn;
    private Button bSo;
    private Button bSp;
    private String bSq;
    private a bSr;
    private a bSs;
    private String mMessage;
    private String mTitle;
    private EditText sG;

    public interface a {
        void ha(String str);
    }

    public i(Context context) {
        super(context, com.ximalaya.ting.android.host.a.i.host_share_dialog);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        QE();
        initView();
        apply();
    }

    private void apply() {
        if (!TextUtils.isEmpty(this.mTitle)) {
            this.bIr.setText(this.mTitle);
            this.bIr.setVisibility(0);
            findViewById(com.ximalaya.ting.android.host.a.e.title_border).setVisibility(0);
        }
        this.bSn.setText(this.mMessage);
        if (!TextUtils.isEmpty(this.bRY)) {
            this.sG.setText(this.bRY);
            this.sG.setSelection(this.bRY.length());
        }
        this.bSo.setText(this.bRZ);
        this.bSp.setText(this.bSq);
        this.bSo.setOnClickListener(new AnonymousClass1());
        this.bSp.setOnClickListener(new AnonymousClass2());
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.i$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PromptDialog.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.hybrid.providerSdk.ui.dialog.PromptDialog$1", "android.view.View", "v", "", "void"), 75);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (i.this.bSr != null) {
                i.this.bSr.ha(i.this.sG.getText().toString());
            }
            if (i.this.isShowing()) {
                i.this.dismiss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new j(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.i$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PromptDialog.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.hybrid.providerSdk.ui.dialog.PromptDialog$2", "android.view.View", "v", "", "void"), 86);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (i.this.bSs != null) {
                i.this.bSs.ha(i.this.sG.getText().toString());
            }
            if (i.this.isShowing()) {
                i.this.dismiss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new k(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    public void setMessage(String str) {
        this.mMessage = str;
    }

    public void hd(String str) {
        this.bRY = str;
    }

    public void a(String str, a aVar) {
        this.bRZ = str;
        this.bSr = aVar;
    }

    public void b(String str, a aVar) {
        this.bSq = str;
        this.bSs = aVar;
    }

    private void initView() {
        this.bIr = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.title_tv);
        this.bSn = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.msg_tv);
        this.sG = (EditText) findViewById(com.ximalaya.ting.android.host.a.e.edit_input);
        this.bSo = (Button) findViewById(com.ximalaya.ting.android.host.a.e.ok_btn);
        this.bSp = (Button) findViewById(com.ximalaya.ting.android.host.a.e.cancel_btn);
    }

    private void QE() {
        setContentView(com.ximalaya.ting.android.host.a.f.hybrid_dialog_prompt);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        window.setGravity(17);
        window.setAttributes(attributes);
        window.setWindowAnimations(com.ximalaya.ting.android.host.a.i.host_popup_window_from_bottom_animation);
        setCanceledOnTouchOutside(true);
    }
}
