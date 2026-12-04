package com.huawei.hms.update.a;

import android.os.Handler;
import android.os.Looper;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
final class l implements com.huawei.hms.update.a.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.huawei.hms.update.a.a.b f2910a;

    l(com.huawei.hms.update.a.a.b bVar) {
        this.f2910a = bVar;
    }

    @Override // com.huawei.hms.update.a.a.b
    public void a(int i, com.huawei.hms.update.a.a.c cVar) {
        new Handler(Looper.getMainLooper()).post(new m(this, i, cVar));
    }

    @Override // com.huawei.hms.update.a.a.b
    public void a(int i, int i2, int i3, File file) {
        new Handler(Looper.getMainLooper()).post(new n(this, i, i2, i3, file));
    }
}
