package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes.dex */
class ao extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ al.b.c f4881a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ao(al.b.c cVar, int i) {
        super(i);
        this.f4881a = cVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "check peer job";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo320a() {
        if (al.a().a(this.f4881a.f889a.g, this.f4881a.f889a.f885b).f876a == null) {
            al.b.this.f878a.a(this.f4881a.f889a.g, this.f4881a.f889a.f885b, 2, null, null);
        }
    }
}
