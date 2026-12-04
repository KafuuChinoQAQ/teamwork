package com.xiaomi.push.service;

import com.xiaomi.push.ff;
import com.xiaomi.push.fx;

/* JADX INFO: loaded from: classes.dex */
class c extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private XMPushService f4918a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ff[] f925a;

    public c(XMPushService xMPushService, ff[] ffVarArr) {
        super(4);
        this.f4918a = null;
        this.f4918a = xMPushService;
        this.f925a = ffVarArr;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "batch send message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo320a() {
        try {
            if (this.f925a != null) {
                this.f4918a.a(this.f925a);
            }
        } catch (fx e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f4918a.a(10, e);
        }
    }
}
