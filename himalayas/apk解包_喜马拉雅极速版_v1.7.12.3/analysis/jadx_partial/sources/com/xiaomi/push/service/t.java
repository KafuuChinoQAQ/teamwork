package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.fx;
import com.xiaomi.push.ic;

/* JADX INFO: loaded from: classes.dex */
final class t extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ic f4947a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f953a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    t(int i, XMPushService xMPushService, ic icVar) {
        super(i);
        this.f953a = xMPushService;
        this.f4947a = icVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "send ack message for unrecognized new miui message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo320a() {
        try {
            ic icVarA = p.a((Context) this.f953a, this.f4947a);
            icVarA.m428a().a("miui_message_unrecognized", "1");
            w.a(this.f953a, icVarA);
        } catch (fx e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f953a.a(10, e);
        }
    }
}
