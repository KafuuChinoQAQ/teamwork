package com.xiaomi.push.service;

import android.database.ContentObserver;
import android.os.Handler;
import com.xiaomi.push.service.XMPushService.f;

/* JADX INFO: loaded from: classes.dex */
class bo extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f4912a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bo(XMPushService xMPushService, Handler handler) {
        super(handler);
        this.f4912a = xMPushService;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        boolean zM524f = this.f4912a.m524f();
        com.xiaomi.channel.commonutils.logger.b.m17a("ExtremePowerMode:" + zM524f);
        if (!zM524f) {
            this.f4912a.a(true);
        } else {
            XMPushService xMPushService = this.f4912a;
            xMPushService.a(xMPushService.new f(23, null));
        }
    }
}
