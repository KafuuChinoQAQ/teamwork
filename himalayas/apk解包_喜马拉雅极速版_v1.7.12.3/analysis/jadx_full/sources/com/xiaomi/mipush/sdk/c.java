package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.hl;

/* JADX INFO: loaded from: classes.dex */
final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f4446a;

    c(Context context) {
        this.f4446a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (b.m54b(this.f4446a)) {
            String strB = b.b(com.xiaomi.push.service.ag.a(this.f4446a).a(hl.AggregationSdkMonitorDepth.a(), 4));
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            MiTinyDataClient.upload(this.f4446a, "monitor_upload", "call_stack", 1L, strB);
            b.c(this.f4446a);
        }
    }
}
