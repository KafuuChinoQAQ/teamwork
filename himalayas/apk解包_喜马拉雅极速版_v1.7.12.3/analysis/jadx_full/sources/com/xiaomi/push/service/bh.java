package com.xiaomi.push.service;

import com.xiaomi.push.ff;
import com.xiaomi.push.fr;
import com.xiaomi.push.gd;
import com.xiaomi.push.service.XMPushService.c;
import com.xiaomi.push.service.XMPushService.k;

/* JADX INFO: loaded from: classes.dex */
class bh implements fr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f4905a;

    bh(XMPushService xMPushService) {
        this.f4905a = xMPushService;
    }

    @Override // com.xiaomi.push.fr
    public void a(ff ffVar) {
        XMPushService xMPushService = this.f4905a;
        xMPushService.a(xMPushService.new c(ffVar));
    }

    @Override // com.xiaomi.push.fr
    public void a(gd gdVar) {
        XMPushService xMPushService = this.f4905a;
        xMPushService.a(xMPushService.new k(gdVar));
    }
}
