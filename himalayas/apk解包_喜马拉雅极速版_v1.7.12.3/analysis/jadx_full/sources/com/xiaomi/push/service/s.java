package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.fx;
import com.xiaomi.push.ic;

/* JADX INFO: loaded from: classes.dex */
final class s extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ic f4946a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f952a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    s(int i, XMPushService xMPushService, ic icVar) {
        super(i);
        this.f952a = xMPushService;
        this.f4946a = icVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "send ack message for obsleted message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo320a() {
        try {
            ic icVarA = p.a((Context) this.f952a, this.f4946a);
            icVarA.m428a().a("message_obsleted", "1");
            w.a(this.f952a, icVarA);
        } catch (fx e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f952a.a(10, e);
        }
    }
}
