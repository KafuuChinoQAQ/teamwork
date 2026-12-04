package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes.dex */
class bp extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f4913a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bp(XMPushService xMPushService, int i) {
        super(i);
        this.f4913a = xMPushService;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "prepare the mi push account.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo320a() {
        w.a(this.f4913a);
        if (com.xiaomi.push.as.b(this.f4913a)) {
            this.f4913a.a(true);
        }
    }
}
