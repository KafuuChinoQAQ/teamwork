package com.ximalaya.ting.lite.b;

import android.view.View;
import android.widget.AdapterView;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
public class j extends c<AdapterView.OnItemClickListener> implements AdapterView.OnItemClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("OnItemClickListenerWrapper.java", j.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.utils.OnItemClickListenerWrapper", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 19);
    }

    public j(AdapterView.OnItemClickListener onItemClickListener) {
        super(onItemClickListener);
    }

    static final void a(j jVar, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
        if (jVar.aBj() != null) {
            jVar.aBj().onItemClick(adapterView, view, i, j);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        com.ximalaya.a.f.Hn().c(new k(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }
}
