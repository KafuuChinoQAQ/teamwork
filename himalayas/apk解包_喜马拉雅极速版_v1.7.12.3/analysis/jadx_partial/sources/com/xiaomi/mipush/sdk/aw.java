package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
class aw implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f4433a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ av f65a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String[] f66a;

    aw(av avVar, String[] strArr, Context context) {
        this.f65a = avVar;
        this.f66a = strArr;
        this.f4433a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (int i = 0; i < this.f66a.length; i++) {
            try {
                if (!TextUtils.isEmpty(this.f66a[i])) {
                    if (i > 0) {
                        Thread.sleep(((long) ((Math.random() * 2.0d) + 1.0d)) * 1000);
                    }
                    PackageInfo packageInfo = this.f4433a.getPackageManager().getPackageInfo(this.f66a[i], 4);
                    if (packageInfo != null) {
                        this.f65a.a(this.f4433a, packageInfo);
                    }
                }
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a(th);
                return;
            }
        }
    }
}
