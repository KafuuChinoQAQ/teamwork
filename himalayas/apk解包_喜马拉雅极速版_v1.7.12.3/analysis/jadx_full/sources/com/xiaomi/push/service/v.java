package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.fx;
import com.xiaomi.push.ic;

/* JADX INFO: loaded from: classes.dex */
final class v extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ic f4949a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f956a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f4950b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    v(int i, XMPushService xMPushService, ic icVar, String str, String str2) {
        super(i);
        this.f956a = xMPushService;
        this.f4949a = icVar;
        this.f957a = str;
        this.f4950b = str2;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "send wrong message ack for message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo320a() {
        try {
            ic icVarA = p.a((Context) this.f956a, this.f4949a);
            icVarA.f633a.a("error", this.f957a);
            icVarA.f633a.a("reason", this.f4950b);
            w.a(this.f956a, icVarA);
        } catch (fx e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f956a.a(10, e);
        }
    }
}
