package com.ximalaya.ting.android.host.view.a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.ximalaya.ting.android.framework.view.dialog.l;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public class e extends l {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private ImageView cwO;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("SimpleProgressDialog.java", e.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 29);
    }

    public e(Context context) {
        super(context, com.ximalaya.ting.android.host.a.i.host_simple_loading_dialog);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i = com.ximalaya.ting.android.host.a.f.host_simple_loading_dialog;
        View view = (View) com.ximalaya.a.c.Hm().a(new f(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.cwO = (ImageView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_iv_loading);
        com.ximalaya.ting.android.host.util.d.a.a(context, this.cwO, 0, null, new a());
        setCancelable(false);
        setContentView(view, new LinearLayout.LayoutParams(-2, -2));
    }

    static final View a(e eVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    @Override // com.ximalaya.ting.android.firework.dialog.a, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        com.ximalaya.ting.android.host.util.d.a.dl(this.cwO);
        super.dismiss();
    }
}
