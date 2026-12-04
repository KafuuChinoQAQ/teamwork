package com.ximalaya.ting.android.host.hybrid.providerSdk.o.a;

import android.app.Dialog;
import android.content.Context;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private Dialog bSl;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("LoadingDialogManager.java", h.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.Dialog", "", "", "", "void"), 49);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.hybrid.providerSdk.ui.dialog.LoadingDialog", "", "", "", "void"), 56);
    }

    private static class a {
        private static h bSm = new h();
    }

    private h() {
    }

    public static h QF() {
        return a.bSm;
    }

    public boolean isShowing() {
        Dialog dialog = this.bSl;
        return dialog != null && dialog.isShowing();
    }

    public void b(Context context, String str, boolean z) {
        if (isShowing()) {
            return;
        }
        if (z) {
            c(context, str, z);
        } else {
            ao(context, str);
        }
    }

    private void ao(Context context, String str) {
        this.bSl = new com.ximalaya.ting.android.framework.view.dialog.j(context);
        ((com.ximalaya.ting.android.framework.view.dialog.j) this.bSl).setMessage(str);
        Dialog dialog = this.bSl;
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, dialog);
        try {
            dialog.show();
        } finally {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
        }
    }

    private void c(Context context, String str, boolean z) {
        this.bSl = new g(context);
        ((g) this.bSl).setTitle(str);
        ((g) this.bSl).dM(z);
        g gVar = (g) this.bSl;
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, gVar);
        try {
            gVar.show();
        } finally {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
        }
    }

    public void QG() {
        if (isShowing()) {
            this.bSl.dismiss();
        } else {
            this.bSl = null;
        }
    }
}
