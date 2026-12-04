package com.alipay.sdk.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ View f1176a;
    final /* synthetic */ q aCO;

    r(q qVar, View view) {
        this.aCO = qVar;
        this.f1176a = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1176a.setEnabled(true);
    }
}
