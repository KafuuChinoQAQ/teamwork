package com.tencent.smtt.sdk.b.a;

import android.view.View;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
class c implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f3737a;

    public class AjcClosure1 extends org.a.b.a.a {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.a.b.a.a
        public Object run(Object[] objArr) throws Throwable {
            Object[] objArr2 = this.state;
            c.onClick_aroundBody0((c) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
            return null;
        }
    }

    static {
        ajc$preClinit();
    }

    c(a aVar) {
        this.f3737a = aVar;
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", c.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.tencent.smtt.sdk.b.a.c", "android.view.View", "arg0", "", "void"), 0);
    }

    static final void onClick_aroundBody0(c cVar, View view, org.a.a.a aVar) throws Throwable {
        Object parent = view.getParent();
        if (parent == null || !(parent instanceof View)) {
            return;
        }
        View view2 = (View) parent;
        if (view2.getTag() == cVar.f3737a.f) {
            cVar.f3737a.onClick(view2);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }
}
