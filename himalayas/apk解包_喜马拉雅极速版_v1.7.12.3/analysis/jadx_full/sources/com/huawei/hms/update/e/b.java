package com.huawei.hms.update.e;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Build;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AlertDialog f2924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f2925b;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("AbstractDialog.java", b.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.AlertDialog", "", "", "", "void"), 78);
    }

    protected abstract AlertDialog a();

    public void a(a aVar) {
        this.f2925b = aVar;
        if (f() == null || f().isFinishing()) {
            com.huawei.hms.support.log.a.d("AbstractDialog", "In show, The activity is null or finishing.");
            return;
        }
        this.f2924a = a();
        this.f2924a.setCanceledOnTouchOutside(false);
        this.f2924a.setOnCancelListener(new c(this));
        AlertDialog alertDialog = this.f2924a;
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, alertDialog);
        try {
            alertDialog.show();
        } finally {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
        }
    }

    public void b() {
        AlertDialog alertDialog = this.f2924a;
        if (alertDialog != null) {
            alertDialog.cancel();
        }
    }

    public void c() {
        AlertDialog alertDialog = this.f2924a;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    protected void d() {
        a aVar = this.f2925b;
        if (aVar != null) {
            aVar.a(this);
        }
    }

    protected void e() {
        a aVar = this.f2925b;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    protected Activity f() {
        a aVar = this.f2925b;
        if (aVar != null) {
            return aVar.c();
        }
        return null;
    }

    protected int g() {
        return (a(f()) == 0 || Build.VERSION.SDK_INT < 16) ? 3 : 0;
    }

    private static int a(Context context) {
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier("androidhwext:style/Theme.Emui", null, null);
    }
}
