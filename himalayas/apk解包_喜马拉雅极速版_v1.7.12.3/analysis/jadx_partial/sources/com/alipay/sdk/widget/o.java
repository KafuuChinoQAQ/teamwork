package com.alipay.sdk.widget;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
class o implements DialogInterface.OnClickListener {
    final /* synthetic */ n aCN;

    o(n nVar) {
        this.aCN = nVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.aCN.aCL.w = true;
        com.alipay.sdk.app.a.a.a("net", "SSLProceed", "2");
        this.aCN.f1175a.proceed();
        dialogInterface.dismiss();
    }
}
