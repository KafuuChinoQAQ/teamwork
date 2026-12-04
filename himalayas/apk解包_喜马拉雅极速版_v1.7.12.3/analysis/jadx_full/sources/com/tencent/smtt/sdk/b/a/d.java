package com.tencent.smtt.sdk.b.a;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.tencent.smtt.sdk.TbsConfig;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
class d implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f3738a;

    public class AjcClosure1 extends org.a.b.a.a {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.a.b.a.a
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            d.onClick_aroundBody0((d) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
            return null;
        }
    }

    static {
        ajc$preClinit();
    }

    d(a aVar) {
        this.f3738a = aVar;
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", d.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.tencent.smtt.sdk.b.a.d", "android.view.View", "arg0", "", "void"), 0);
    }

    static final void onClick_aroundBody0(d dVar, View view, org.a.a.a aVar) {
        if (TbsConfig.APP_QQ.equals(dVar.f3738a.getContext().getApplicationContext().getPackageName())) {
            if (dVar.f3738a.j != null) {
                dVar.f3738a.j.onReceiveValue("http://mdc.html5.qq.com/d/directdown.jsp?channel_id=11047");
            }
            ((f) dVar.f3738a.e.get()).dismiss();
        } else {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://mdc.html5.qq.com/d/directdown.jsp?channel_id=11041"));
            intent.addFlags(268435456);
            dVar.f3738a.getContext().startActivity(intent);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }
}
