package com.xiaomi.push.service;

import com.xiaomi.push.fx;

/* JADX INFO: loaded from: classes.dex */
class bs extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f4917a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f923a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ byte[] f924a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bs(XMPushService xMPushService, int i, String str, byte[] bArr) {
        super(i);
        this.f4917a = xMPushService;
        this.f923a = str;
        this.f924a = bArr;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "send mi push message";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo320a() {
        try {
            w.a(this.f4917a, this.f923a, this.f924a);
        } catch (fx e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f4917a.a(10, e);
        }
    }
}
