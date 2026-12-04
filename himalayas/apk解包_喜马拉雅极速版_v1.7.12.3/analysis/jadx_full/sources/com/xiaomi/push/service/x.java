package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.Cif;
import com.xiaomi.push.hg;
import com.xiaomi.push.hq;
import com.xiaomi.push.iq;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
final class x extends bc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f4951a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ k f958a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    x(String str, long j, XMPushService xMPushService, k kVar) {
        super(str, j);
        this.f4951a = xMPushService;
        this.f958a = kVar;
    }

    @Override // com.xiaomi.push.service.bc.a
    void a(bc bcVar) {
        String strA = bcVar.a("GAID", "gaid");
        String strB = com.xiaomi.push.i.b((Context) this.f4951a);
        com.xiaomi.channel.commonutils.logger.b.c("gaid :" + strB);
        if (TextUtils.isEmpty(strB) || TextUtils.equals(strA, strB)) {
            return;
        }
        bcVar.a("GAID", "gaid", strB);
        Cif cif = new Cif();
        cif.b(this.f958a.d);
        cif.c(hq.ClientInfoUpdate.f511a);
        cif.a(aj.a());
        cif.a(new HashMap());
        cif.m443a().put("gaid", strB);
        byte[] bArrA = iq.a(w.a(this.f4951a.getPackageName(), this.f958a.d, cif, hg.Notification));
        XMPushService xMPushService = this.f4951a;
        xMPushService.a(xMPushService.getPackageName(), bArrA, true);
    }
}
