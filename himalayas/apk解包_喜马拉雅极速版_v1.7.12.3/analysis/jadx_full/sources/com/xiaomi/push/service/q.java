package com.xiaomi.push.service;

import com.xiaomi.push.fx;
import com.xiaomi.push.ic;

/* JADX INFO: loaded from: classes.dex */
final class q extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ic f4941a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f945a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    q(int i, XMPushService xMPushService, ic icVar) {
        super(i);
        this.f945a = xMPushService;
        this.f4941a = icVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "send app absent message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo320a() {
        try {
            w.a(this.f945a, w.a(this.f4941a.b(), this.f4941a.m429a()));
        } catch (fx e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f945a.a(10, e);
        }
    }
}
