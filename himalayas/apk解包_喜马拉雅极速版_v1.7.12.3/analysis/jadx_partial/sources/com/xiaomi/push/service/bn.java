package com.xiaomi.push.service;

import com.xiaomi.push.service.XMPushService.f;

/* JADX INFO: loaded from: classes.dex */
class bn implements al.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f4911a;

    bn(XMPushService xMPushService) {
        this.f4911a = xMPushService;
    }

    @Override // com.xiaomi.push.service.al.a
    public void a() {
        this.f4911a.e();
        if (al.a().m537a() <= 0) {
            XMPushService xMPushService = this.f4911a;
            xMPushService.a(xMPushService.new f(12, null));
        }
    }
}
