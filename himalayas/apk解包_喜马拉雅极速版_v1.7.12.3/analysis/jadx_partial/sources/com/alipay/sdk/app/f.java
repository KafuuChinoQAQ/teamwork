package com.alipay.sdk.app;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
class f implements DialogInterface.OnClickListener {
    final /* synthetic */ d aBp;

    f(d dVar) {
        this.aBp = dVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.aBp.aBn.cancel();
        this.aBp.aBo.f1137b = false;
        com.alipay.sdk.app.a.a.a("net", "SSLDenied", "1");
        k.a(k.c());
        this.aBp.f1139a.finish();
    }
}
