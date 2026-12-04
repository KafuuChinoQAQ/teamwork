package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class bd implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4521a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.clientreport.processor.d f162a;

    public bd(Context context, com.xiaomi.clientreport.processor.d dVar) {
        this.f4521a = context;
        this.f162a = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f162a != null) {
                this.f162a.b();
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }
}
