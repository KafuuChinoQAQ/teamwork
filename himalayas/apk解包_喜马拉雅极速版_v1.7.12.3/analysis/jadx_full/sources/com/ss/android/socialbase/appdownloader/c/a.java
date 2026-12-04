package com.ss.android.socialbase.appdownloader.c;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.ss.android.socialbase.appdownloader.b.h;
import com.ss.android.socialbase.appdownloader.b.i;
import com.ximalaya.ting.android.host.model.ad.c;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class a extends com.ss.android.socialbase.appdownloader.b.b {
    private AlertDialog.Builder bdX;

    public a(Context context) {
        this.bdX = new AlertDialog.Builder(context);
    }

    @Override // com.ss.android.socialbase.appdownloader.b.i
    public i gz(int i) {
        AlertDialog.Builder builder = this.bdX;
        if (builder != null) {
            builder.setTitle(i);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.b.i
    public i dP(String str) {
        AlertDialog.Builder builder = this.bdX;
        if (builder != null) {
            builder.setMessage(str);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.b.i
    public i a(int i, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder = this.bdX;
        if (builder != null) {
            builder.setPositiveButton(i, onClickListener);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.b.i
    public i b(int i, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder = this.bdX;
        if (builder != null) {
            builder.setNegativeButton(i, onClickListener);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.b.i
    public i b(DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog.Builder builder = this.bdX;
        if (builder != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.b.i
    public h CS() {
        return new C0132a(this.bdX);
    }

    /* JADX INFO: renamed from: com.ss.android.socialbase.appdownloader.c.a$a, reason: collision with other inner class name */
    private static class C0132a implements h {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AlertDialog f3213a;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("DefaultAlertDialogBuilder.java", C0132a.class);
            ajc$tjp_0 = bVar.a("method-call", bVar.b("1", c.TYPE_TOUTIAO_SHOW, "android.app.AlertDialog", "", "", "", "void"), 91);
        }

        public C0132a(AlertDialog.Builder builder) {
            if (builder != null) {
                this.f3213a = builder.show();
            }
        }

        @Override // com.ss.android.socialbase.appdownloader.b.h
        public void a() {
            AlertDialog alertDialog = this.f3213a;
            if (alertDialog != null) {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, alertDialog);
                try {
                    alertDialog.show();
                } finally {
                    PluginAgent.aspectOf().afterDialogShow(aVarA);
                }
            }
        }

        @Override // com.ss.android.socialbase.appdownloader.b.h
        public boolean b() {
            AlertDialog alertDialog = this.f3213a;
            if (alertDialog != null) {
                return alertDialog.isShowing();
            }
            return false;
        }
    }
}
