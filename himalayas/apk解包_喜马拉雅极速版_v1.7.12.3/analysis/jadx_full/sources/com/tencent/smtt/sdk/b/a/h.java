package com.tencent.smtt.sdk.b.a;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsConfig;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
class h implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f3744a;

    public class AjcClosure1 extends org.a.b.a.a {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.a.b.a.a
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            h.onClick_aroundBody0((h) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
            return null;
        }
    }

    static {
        ajc$preClinit();
    }

    h(f fVar) {
        this.f3744a = fVar;
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", h.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.tencent.smtt.sdk.b.a.h", "android.view.View", "arg0", "", "void"), 0);
    }

    static final void onClick_aroundBody0(h hVar, View view, org.a.a.a aVar) {
        e eVarA = hVar.f3744a.g.a();
        if (eVarA == null || eVarA.b() == null) {
            return;
        }
        Intent intent = hVar.f3744a.i;
        Context context = hVar.f3744a.getContext();
        String str = eVarA.b().activityInfo.packageName;
        intent.setPackage(str);
        if (TbsConfig.APP_QB.equals(str)) {
            intent.putExtra(QbSdk.LOGIN_TYPE_KEY_PARTNER_ID, context.getApplicationContext().getPackageName());
            intent.putExtra(QbSdk.LOGIN_TYPE_KEY_PARTNER_CALL_POS, "4");
        }
        if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
            intent.addFlags(1);
        }
        context.startActivity(intent);
        if (f.f3741a.get() != null) {
            f.f3741a.get().onReceiveValue("once");
        }
        hVar.f3744a.dismiss();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }
}
