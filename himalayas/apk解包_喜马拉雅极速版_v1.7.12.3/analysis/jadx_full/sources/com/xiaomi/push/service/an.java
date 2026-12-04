package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes.dex */
class an extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ al.b.c f4880a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    an(al.b.c cVar, int i) {
        super(i);
        this.f4880a = cVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "clear peer job";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo320a() {
        if (this.f4880a.f4875a == this.f4880a.f889a.f876a) {
            com.xiaomi.channel.commonutils.logger.b.b("clean peer, chid = " + this.f4880a.f889a.g);
            this.f4880a.f889a.f876a = null;
        }
    }
}
