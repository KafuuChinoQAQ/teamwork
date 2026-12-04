package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: renamed from: com.xiaomi.push.do, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
class Cdo implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f4593a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Intent f263a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ dn f264a;

    Cdo(dn dnVar, Context context, Intent intent) {
        this.f264a = dnVar;
        this.f4593a = context;
        this.f263a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f264a.b(this.f4593a, this.f263a);
    }
}
