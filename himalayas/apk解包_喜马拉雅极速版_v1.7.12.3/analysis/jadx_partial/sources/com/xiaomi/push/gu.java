package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes.dex */
class gu extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ gt f4713a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    gu(gt gtVar, int i) {
        super(i);
        this.f4713a = gtVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "Handling bind stats";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo320a() {
        this.f4713a.c();
    }
}
