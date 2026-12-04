package com.ss.android.downloadlib.c;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.ss.android.downloadlib.a.k;
import com.ss.android.downloadlib.d.g;
import com.ss.android.socialbase.appdownloader.b.h;
import com.ss.android.socialbase.appdownloader.b.i;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class c extends com.ss.android.socialbase.appdownloader.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f3196a = "c";

    @Override // com.ss.android.socialbase.appdownloader.b.a, com.ss.android.socialbase.appdownloader.b.c
    public boolean a() {
        return true;
    }

    @Override // com.ss.android.socialbase.appdownloader.b.a, com.ss.android.socialbase.appdownloader.b.c
    public i bo(final Context context) {
        return new i() { // from class: com.ss.android.downloadlib.c.c.1
            private com.ss.android.a.a.c.c.a bds;
            private DialogInterface.OnClickListener bdt;
            private DialogInterface.OnClickListener bdu;
            private DialogInterface.OnCancelListener bdv;

            {
                this.bds = new com.ss.android.a.a.c.c.a(context);
            }

            @Override // com.ss.android.socialbase.appdownloader.b.i
            public i gz(int i) {
                this.bds.df(context.getResources().getString(i));
                return this;
            }

            @Override // com.ss.android.socialbase.appdownloader.b.i
            public i dP(String str) {
                this.bds.dg(str);
                return this;
            }

            @Override // com.ss.android.socialbase.appdownloader.b.i
            public i a(int i, DialogInterface.OnClickListener onClickListener) {
                this.bds.dh(context.getResources().getString(i));
                this.bdt = onClickListener;
                return this;
            }

            @Override // com.ss.android.socialbase.appdownloader.b.i
            public i b(int i, DialogInterface.OnClickListener onClickListener) {
                this.bds.di(context.getResources().getString(i));
                this.bdu = onClickListener;
                return this;
            }

            @Override // com.ss.android.socialbase.appdownloader.b.i
            public i b(DialogInterface.OnCancelListener onCancelListener) {
                this.bdv = onCancelListener;
                return this;
            }

            @Override // com.ss.android.socialbase.appdownloader.b.i
            public h CS() {
                this.bds.a(new com.ss.android.a.a.c.c.b() { // from class: com.ss.android.downloadlib.c.c.1.1
                    @Override // com.ss.android.a.a.c.c.b
                    public void a(DialogInterface dialogInterface) {
                        if (AnonymousClass1.this.bdt != null) {
                            AnonymousClass1.this.bdt.onClick(dialogInterface, -1);
                        }
                    }

                    @Override // com.ss.android.a.a.c.c.b
                    public void b(DialogInterface dialogInterface) {
                        if (AnonymousClass1.this.bdu != null) {
                            AnonymousClass1.this.bdu.onClick(dialogInterface, -2);
                        }
                    }

                    @Override // com.ss.android.a.a.c.c.b
                    public void c(DialogInterface dialogInterface) {
                        if (AnonymousClass1.this.bdv == null || dialogInterface == null) {
                            return;
                        }
                        AnonymousClass1.this.bdv.onCancel(dialogInterface);
                    }
                });
                g.a(c.f3196a, "getThemedAlertDlgBuilder", null);
                this.bds.gs(3);
                return new a(k.CH().b(this.bds.Cm()));
            }
        };
    }

    private static class a implements h {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        private Dialog bdy;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("NewDownloadDepend.java", a.class);
            ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.Dialog", "", "", "", "void"), 157);
        }

        public a(Dialog dialog) {
            if (dialog != null) {
                this.bdy = dialog;
                a();
            }
        }

        @Override // com.ss.android.socialbase.appdownloader.b.h
        public void a() {
            Dialog dialog = this.bdy;
            if (dialog != null) {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, dialog);
                try {
                    dialog.show();
                } finally {
                    PluginAgent.aspectOf().afterDialogShow(aVarA);
                }
            }
        }

        @Override // com.ss.android.socialbase.appdownloader.b.h
        public boolean b() {
            Dialog dialog = this.bdy;
            if (dialog != null) {
                return dialog.isShowing();
            }
            return false;
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.b.a
    public boolean b() {
        return com.ss.android.downloadlib.d.h.a();
    }
}
