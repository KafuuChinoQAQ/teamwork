package com.xiaomi.push.service;

import com.xiaomi.mipush.sdk.ErrorCode;

/* JADX INFO: loaded from: classes.dex */
final class y implements al.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f4952a;

    y(XMPushService xMPushService) {
        this.f4952a = xMPushService;
    }

    @Override // com.xiaomi.push.service.al.b.a
    public void a(al.c cVar, al.c cVar2, int i) {
        if (cVar2 == al.c.binded) {
            o.a(this.f4952a);
            o.b(this.f4952a);
        } else if (cVar2 == al.c.unbind) {
            o.a(this.f4952a, ErrorCode.ERROR_SERVICE_UNAVAILABLE, " the push is not connected.");
        }
    }
}
