package com.huawei.hms.b;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
class d implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f2833a;

    d(a aVar) {
        this.f2833a = aVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f2833a.c();
    }
}
