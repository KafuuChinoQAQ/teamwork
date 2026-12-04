package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.Cif;
import com.xiaomi.push.hg;
import com.xiaomi.push.ht;

/* JADX INFO: loaded from: classes.dex */
final class q extends com.xiaomi.push.ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f4463a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Cif f96a;

    q(Cif cif, Context context) {
        this.f96a = cif;
        this.f4463a = context;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public int mo127a() {
        return 22;
    }

    @Override // java.lang.Runnable
    public void run() {
        Cif cif = this.f96a;
        if (cif != null) {
            cif.a(com.xiaomi.push.service.aj.a());
            ay.a(this.f4463a.getApplicationContext()).a(this.f96a, hg.Notification, true, (ht) null, true);
        }
    }
}
