package com.xiaomi.push.service;

import com.xiaomi.push.ff;
import com.xiaomi.push.fx;

/* JADX INFO: loaded from: classes.dex */
class aw extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ff f4891a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private XMPushService f897a;

    public aw(XMPushService xMPushService, ff ffVar) {
        super(4);
        this.f897a = null;
        this.f897a = xMPushService;
        this.f4891a = ffVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "send a message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo320a() {
        try {
            if (this.f4891a != null) {
                this.f897a.a(this.f4891a);
            }
        } catch (fx e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f897a.a(10, e);
        }
    }
}
