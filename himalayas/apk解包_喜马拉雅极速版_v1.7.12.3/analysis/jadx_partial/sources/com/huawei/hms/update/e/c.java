package com.huawei.hms.update.e;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
class c implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f2926a;

    c(b bVar) {
        this.f2926a = bVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f2926a.d();
    }
}
