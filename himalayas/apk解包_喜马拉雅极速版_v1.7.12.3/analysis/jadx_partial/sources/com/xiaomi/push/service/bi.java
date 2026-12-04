package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes.dex */
class bi extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f4906a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bi(XMPushService xMPushService, int i) {
        super(i);
        this.f4906a = xMPushService;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "disconnect for service destroy.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo320a() {
        if (this.f4906a.f835a != null) {
            this.f4906a.f835a.b(15, (Exception) null);
            this.f4906a.f835a = null;
        }
    }
}
