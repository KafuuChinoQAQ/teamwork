package com.ximalaya.ting.android.host.view.a;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.view.dialog.l;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
public class b extends l {
    private TextView bIr;
    private TextView cwM;

    public b(Context context) {
        super(context, com.ximalaya.ting.android.host.a.i.host_statement_dialog);
        setContentView(com.ximalaya.ting.android.host.a.f.host_dialog_logout_user_prompt);
        View viewFindViewById = findViewById(com.ximalaya.ting.android.host.a.e.host_root_view);
        TextView textView = (TextView) viewFindViewById.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_ok);
        this.bIr = (TextView) viewFindViewById.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_title);
        this.cwM = (TextView) viewFindViewById.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_intro);
        textView.setOnClickListener(new AnonymousClass1());
        viewFindViewById.findViewById(com.ximalaya.ting.android.host.a.e.host_iv_cancel).setOnClickListener(new AnonymousClass2());
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.view.a.b$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("LogoutUserPromptDialog.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.view.dialog.LogoutUserPromptDialog$1", "android.view.View", "v", "", "void"), 27);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            b.this.dismiss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.view.a.b$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("LogoutUserPromptDialog.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.view.dialog.LogoutUserPromptDialog$2", "android.view.View", "v", "", "void"), 33);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            b.this.dismiss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public void az(String str, String str2) {
        if (this.bIr != null && !TextUtils.isEmpty(str)) {
            this.bIr.setText(str);
        }
        if (this.cwM == null || TextUtils.isEmpty(str2)) {
            return;
        }
        this.cwM.setText(str2);
    }
}
