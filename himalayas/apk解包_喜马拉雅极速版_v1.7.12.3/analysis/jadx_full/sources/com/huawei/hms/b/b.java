package com.huawei.hms.b;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
class b implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f2831a;

    b(a aVar) {
        this.f2831a = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f2831a.d();
    }
}
