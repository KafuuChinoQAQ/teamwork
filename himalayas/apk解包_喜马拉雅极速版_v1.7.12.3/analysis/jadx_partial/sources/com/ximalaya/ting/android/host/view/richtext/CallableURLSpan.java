package com.ximalaya.ting.android.host.view.richtext;

import android.text.style.URLSpan;
import android.view.View;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
class CallableURLSpan extends URLSpan {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private e onURLClickListener;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("CallableURLSpan.java", CallableURLSpan.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.view.richtext.CallableURLSpan", "android.view.View", "widget", "", "void"), 30);
    }

    public CallableURLSpan(String str, e eVar) {
        super(str);
        this.onURLClickListener = eVar;
    }

    static final void a(CallableURLSpan callableURLSpan, View view, org.a.a.a aVar) {
        e eVar = callableURLSpan.onURLClickListener;
        if (eVar == null || !eVar.ki(callableURLSpan.getURL())) {
            super.onClick(view);
        }
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        boolean z = this instanceof View.OnClickListener;
        if (z) {
            PluginAgent.aspectOf().onClick(aVarA);
        }
        if (z) {
            com.ximalaya.a.f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        } else {
            a(this, view, aVarA);
        }
    }
}
