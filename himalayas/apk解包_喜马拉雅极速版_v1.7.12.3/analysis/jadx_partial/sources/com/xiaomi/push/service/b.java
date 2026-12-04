package com.xiaomi.push.service;

import com.xiaomi.push.Cif;
import com.xiaomi.push.hg;
import com.xiaomi.push.iq;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class b extends com.xiaomi.push.ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Cif f4896a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private WeakReference<XMPushService> f904a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f905a;

    public b(Cif cif, WeakReference<XMPushService> weakReference, boolean z) {
        this.f905a = false;
        this.f4896a = cif;
        this.f904a = weakReference;
        this.f905a = z;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public int mo127a() {
        return 22;
    }

    @Override // java.lang.Runnable
    public void run() {
        XMPushService xMPushService;
        WeakReference<XMPushService> weakReference = this.f904a;
        if (weakReference == null || this.f4896a == null || (xMPushService = weakReference.get()) == null) {
            return;
        }
        this.f4896a.a(aj.a());
        this.f4896a.a(false);
        com.xiaomi.channel.commonutils.logger.b.c("MoleInfo aw_ping : send aw_Ping msg " + this.f4896a.a());
        try {
            String strC = this.f4896a.c();
            xMPushService.a(strC, iq.a(w.a(strC, this.f4896a.b(), this.f4896a, hg.Notification)), this.f905a);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("MoleInfo aw_ping : send help app ping error" + e.toString());
        }
    }
}
