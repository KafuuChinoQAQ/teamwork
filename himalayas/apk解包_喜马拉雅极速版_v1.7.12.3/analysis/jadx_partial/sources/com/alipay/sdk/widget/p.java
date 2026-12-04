package com.alipay.sdk.widget;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
class p implements DialogInterface.OnClickListener {
    final /* synthetic */ n aCN;

    p(n nVar) {
        this.aCN = nVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.aCN.f1175a.cancel();
        this.aCN.aCL.w = false;
        com.alipay.sdk.app.a.a.a("net", "SSLDenied", "2");
        com.alipay.sdk.app.k.a(com.alipay.sdk.app.k.c());
        this.aCN.aCL.f1173a.finish();
    }
}
