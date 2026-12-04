package com.huawei.hms.b;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
class c implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f2832a;

    c(a aVar) {
        this.f2832a = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f2832a.a();
    }
}
