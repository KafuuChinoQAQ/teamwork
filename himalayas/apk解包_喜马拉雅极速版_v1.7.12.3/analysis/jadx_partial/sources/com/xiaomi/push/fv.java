package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes.dex */
class fv extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ft f4675a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Exception f416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f4676b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    fv(ft ftVar, int i, int i2, Exception exc) {
        super(i);
        this.f4675a = ftVar;
        this.f4676b = i2;
        this.f416a = exc;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "shutdown the connection. " + this.f4676b + ", " + this.f416a;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo320a() {
        this.f4675a.f4673b.a(this.f4676b, this.f416a);
    }
}
