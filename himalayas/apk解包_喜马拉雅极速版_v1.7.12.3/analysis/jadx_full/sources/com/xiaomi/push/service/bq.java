package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes.dex */
class bq implements l.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService.i f4914a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f920a;

    bq(XMPushService xMPushService, XMPushService.i iVar) {
        this.f920a = xMPushService;
        this.f4914a = iVar;
    }

    @Override // com.xiaomi.push.service.l.a
    public void a() {
        this.f920a.a(this.f4914a);
    }
}
