package com.xiaomi.push.service;

import com.xiaomi.push.ee;
import com.xiaomi.push.fn;
import com.xiaomi.push.fq;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class bm extends fn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f4910a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bm(XMPushService xMPushService, Map map, int i, String str, fq fqVar) {
        super(map, i, str, fqVar);
        this.f4910a = xMPushService;
    }

    @Override // com.xiaomi.push.fn
    /* JADX INFO: renamed from: a */
    public byte[] mo316a() {
        try {
            ee.b bVar = new ee.b();
            bVar.a(ba.a().m556a());
            return bVar.a();
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m17a("getOBBString err: " + e.toString());
            return null;
        }
    }
}
