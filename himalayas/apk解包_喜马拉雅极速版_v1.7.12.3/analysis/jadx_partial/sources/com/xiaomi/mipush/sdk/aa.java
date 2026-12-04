package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class aa implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f4416a;

    aa(Context context) {
        this.f4416a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            PackageInfo packageInfo = this.f4416a.getPackageManager().getPackageInfo(this.f4416a.getPackageName(), 4612);
            z.c(this.f4416a);
            z.d(this.f4416a, packageInfo);
            z.c(this.f4416a, packageInfo);
        } catch (Throwable th) {
            Log.e("ManifestChecker", "", th);
        }
    }
}
