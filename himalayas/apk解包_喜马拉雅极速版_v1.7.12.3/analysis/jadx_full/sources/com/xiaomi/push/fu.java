package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes.dex */
class fu extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f4674a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ ft f415a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    fu(ft ftVar, int i, long j) {
        super(i);
        this.f415a = ftVar;
        this.f4674a = j;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "check the ping-pong." + this.f4674a;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo320a() {
        Thread.yield();
        if (!this.f415a.c() || this.f415a.a(this.f4674a)) {
            return;
        }
        this.f415a.f4673b.a(22, (Exception) null);
    }
}
