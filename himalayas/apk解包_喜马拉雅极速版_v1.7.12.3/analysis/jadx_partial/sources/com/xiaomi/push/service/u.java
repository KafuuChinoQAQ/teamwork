package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.fx;
import com.xiaomi.push.ic;

/* JADX INFO: loaded from: classes.dex */
final class u extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ic f4948a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f954a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f955a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    u(int i, XMPushService xMPushService, ic icVar, String str) {
        super(i);
        this.f954a = xMPushService;
        this.f4948a = icVar;
        this.f955a = str;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "send app absent ack message for message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo320a() {
        try {
            ic icVarA = p.a((Context) this.f954a, this.f4948a);
            icVarA.m428a().a("absent_target_package", this.f955a);
            w.a(this.f954a, icVarA);
        } catch (fx e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f954a.a(10, e);
        }
    }
}
