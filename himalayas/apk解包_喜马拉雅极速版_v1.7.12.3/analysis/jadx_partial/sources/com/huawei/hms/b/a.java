package com.huawei.hms.b;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Build;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f2829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AlertDialog f2830b;
    private InterfaceC0112a c;

    /* JADX INFO: renamed from: com.huawei.hms.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0112a {
        void a(a aVar);

        void b(a aVar);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("AbstractDialog.java", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.AlertDialog", "", "", "", "void"), TbsListener.ErrorCode.STARTDOWNLOAD_3);
    }

    protected abstract String a(Context context);

    protected abstract String b(Context context);

    protected abstract String c(Context context);

    protected abstract String d(Context context);

    protected AlertDialog a(Activity activity) {
        AlertDialog.Builder builder = new AlertDialog.Builder(e(), f());
        String strC = c(activity);
        if (strC != null) {
            builder.setTitle(strC);
        }
        String strA = a((Context) activity);
        if (strA != null) {
            builder.setMessage(strA);
        }
        String strB = b(activity);
        if (strB != null) {
            builder.setPositiveButton(strB, new b(this));
        }
        String strD = d(activity);
        if (strD != null) {
            builder.setNegativeButton(strD, new c(this));
        }
        return builder.create();
    }

    public void a(Activity activity, InterfaceC0112a interfaceC0112a) {
        this.f2829a = activity;
        this.c = interfaceC0112a;
        Activity activity2 = this.f2829a;
        if (activity2 == null || activity2.isFinishing()) {
            com.huawei.hms.support.log.a.d("AbstractDialog", "In show, The activity is null or finishing.");
            return;
        }
        this.f2830b = a(this.f2829a);
        this.f2830b.setCanceledOnTouchOutside(false);
        this.f2830b.setOnCancelListener(new d(this));
        this.f2830b.setOnKeyListener(new e(this));
        AlertDialog alertDialog = this.f2830b;
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, alertDialog);
        try {
            alertDialog.show();
        } finally {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
        }
    }

    public void a() {
        AlertDialog alertDialog = this.f2830b;
        if (alertDialog != null) {
            alertDialog.cancel();
        }
    }

    public void b() {
        AlertDialog alertDialog = this.f2830b;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    protected void c() {
        InterfaceC0112a interfaceC0112a = this.c;
        if (interfaceC0112a != null) {
            interfaceC0112a.b(this);
        }
    }

    protected void d() {
        InterfaceC0112a interfaceC0112a = this.c;
        if (interfaceC0112a != null) {
            interfaceC0112a.a(this);
        }
    }

    protected Activity e() {
        return this.f2829a;
    }

    protected int f() {
        return (e(this.f2829a) == 0 || Build.VERSION.SDK_INT < 16) ? 3 : 0;
    }

    private static int e(Context context) {
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier("androidhwext:style/Theme.Emui", null, null);
    }
}
