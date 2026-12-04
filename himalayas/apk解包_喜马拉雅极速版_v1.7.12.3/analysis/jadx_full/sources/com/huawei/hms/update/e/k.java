package com.huawei.hms.update.e;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
class k implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f2932a;

    k(i iVar) {
        this.f2932a = iVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f2932a.b();
    }
}
