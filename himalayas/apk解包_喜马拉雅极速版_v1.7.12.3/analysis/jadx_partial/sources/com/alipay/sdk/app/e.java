package com.alipay.sdk.app;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
class e implements DialogInterface.OnClickListener {
    final /* synthetic */ d aBp;

    e(d dVar) {
        this.aBp = dVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.aBp.aBo.f1137b = true;
        com.alipay.sdk.app.a.a.a("net", "SSLProceed", "1");
        this.aBp.aBn.proceed();
        dialogInterface.dismiss();
    }
}
