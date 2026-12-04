package com.xiaomi.push.service;

import com.xiaomi.push.gy;
import com.xiaomi.push.service.XMPushService.d;

/* JADX INFO: loaded from: classes.dex */
class av {
    private static int d = 300000;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private XMPushService f896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4890b = 0;
    private int c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4889a = 500;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f895a = 0;

    public av(XMPushService xMPushService) {
        this.f896a = xMPushService;
    }

    private int a() {
        if (this.f4890b > 8) {
            return 300000;
        }
        double dRandom = (Math.random() * 2.0d) + 1.0d;
        int i = this.f4890b;
        if (i > 4) {
            return (int) (dRandom * 60000.0d);
        }
        if (i > 1) {
            return (int) (dRandom * 10000.0d);
        }
        if (this.f895a == 0) {
            return 0;
        }
        if (System.currentTimeMillis() - this.f895a >= 310000) {
            this.f4889a = 1000;
            this.c = 0;
            return 0;
        }
        int i2 = this.f4889a;
        int i3 = d;
        if (i2 >= i3) {
            return i2;
        }
        this.c++;
        if (this.c >= 4) {
            return i3;
        }
        double d2 = i2;
        Double.isNaN(d2);
        this.f4889a = (int) (d2 * 1.5d);
        return i2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m549a() {
        this.f895a = System.currentTimeMillis();
        this.f896a.a(1);
        this.f4890b = 0;
    }

    public void a(boolean z) {
        if (!this.f896a.m530a()) {
            com.xiaomi.channel.commonutils.logger.b.c("should not reconnect as no client or network.");
            return;
        }
        if (z) {
            if (!this.f896a.m531a(1)) {
                this.f4890b++;
            }
            this.f896a.a(1);
            XMPushService xMPushService = this.f896a;
            xMPushService.getClass();
            xMPushService.a(xMPushService.new d());
            return;
        }
        if (this.f896a.m531a(1)) {
            return;
        }
        int iA = a();
        if (!this.f896a.m531a(1)) {
            this.f4890b++;
        }
        com.xiaomi.channel.commonutils.logger.b.m17a("schedule reconnect in " + iA + "ms");
        XMPushService xMPushService2 = this.f896a;
        xMPushService2.getClass();
        xMPushService2.a(xMPushService2.new d(), (long) iA);
        if (this.f4890b == 2 && gy.m350a().m355a()) {
            ac.b();
        }
        if (this.f4890b == 3) {
            ac.a();
        }
    }
}
