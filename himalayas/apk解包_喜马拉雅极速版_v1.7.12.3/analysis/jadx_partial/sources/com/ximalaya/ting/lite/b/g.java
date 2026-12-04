package com.ximalaya.ting.lite.b;

import android.view.View;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
public class g extends c<View.OnClickListener> implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("OnClickListenerWrapper.java", g.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.utils.OnClickListenerWrapper", "android.view.View", "v", "", "void"), 20);
    }

    public g(View.OnClickListener onClickListener) {
        super(onClickListener);
    }

    static final void a(g gVar, View view, org.a.a.a aVar) {
        if (gVar.aBj() != null) {
            gVar.aBj().onClick(view);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new h(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }
}
