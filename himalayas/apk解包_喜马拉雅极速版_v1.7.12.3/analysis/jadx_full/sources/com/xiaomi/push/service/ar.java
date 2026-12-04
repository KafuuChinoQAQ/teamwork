package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.Cif;
import com.xiaomi.push.ef;
import com.xiaomi.push.ek;
import com.xiaomi.push.eo;
import com.xiaomi.push.he;
import com.xiaomi.push.hg;
import com.xiaomi.push.hq;
import com.xiaomi.push.iq;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ar implements eo {
    @Override // com.xiaomi.push.eo
    public void a(Context context, HashMap<String, String> map) {
        Cif cif = new Cif();
        cif.b(ek.a(context).m280a());
        cif.d(ek.a(context).b());
        cif.c(hq.AwakeAppResponse.f511a);
        cif.a(aj.a());
        cif.f651a = map;
        byte[] bArrA = iq.a(w.a(cif.c(), cif.b(), cif, hg.Notification));
        if (!(context instanceof XMPushService)) {
            com.xiaomi.channel.commonutils.logger.b.m17a("MoleInfo : context is not correct in pushLayer " + cif.a());
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m17a("MoleInfo : send data directly in pushLayer " + cif.a());
        ((XMPushService) context).a(context.getPackageName(), bArrA, true);
    }

    @Override // com.xiaomi.push.eo
    public void b(Context context, HashMap<String, String> map) {
        he heVarA = he.a(context);
        if (heVarA != null) {
            heVarA.a("category_awake_app", "wake_up_app", 1L, ef.a(map));
        }
    }

    @Override // com.xiaomi.push.eo
    public void c(Context context, HashMap<String, String> map) {
        com.xiaomi.channel.commonutils.logger.b.m17a("MoleInfo：\u3000" + ef.b(map));
    }
}
