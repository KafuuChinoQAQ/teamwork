package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.fn;

/* JADX INFO: loaded from: classes.dex */
class br extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f4915a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f921a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ byte[] f922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f4916b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    br(XMPushService xMPushService, int i, int i2, byte[] bArr, String str) {
        super(i);
        this.f4915a = xMPushService;
        this.f4916b = i2;
        this.f922a = bArr;
        this.f921a = str;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "clear account cache.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo320a() {
        l.m572a((Context) this.f4915a);
        al.a().m542a("5");
        com.xiaomi.push.ab.a(this.f4916b);
        this.f4915a.f836a.c(fn.a());
        this.f4915a.a(this.f922a, this.f921a);
    }
}
