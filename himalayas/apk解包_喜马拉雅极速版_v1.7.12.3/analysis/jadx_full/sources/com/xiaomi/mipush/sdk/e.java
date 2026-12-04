package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.Cif;
import com.xiaomi.push.ef;
import com.xiaomi.push.ek;
import com.xiaomi.push.eo;
import com.xiaomi.push.hg;
import com.xiaomi.push.hq;
import com.xiaomi.push.ht;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class e implements eo {
    @Override // com.xiaomi.push.eo
    public void a(Context context, HashMap<String, String> map) {
        Cif cif = new Cif();
        cif.b(ek.a(context).m280a());
        cif.d(ek.a(context).b());
        cif.c(hq.AwakeAppResponse.f511a);
        cif.a(com.xiaomi.push.service.aj.a());
        cif.f651a = map;
        ay.a(context).a(cif, hg.Notification, true, (ht) null, true);
        com.xiaomi.channel.commonutils.logger.b.m17a("MoleInfo：\u3000send data in app layer");
    }

    @Override // com.xiaomi.push.eo
    public void b(Context context, HashMap<String, String> map) {
        MiTinyDataClient.upload("category_awake_app", "wake_up_app", 1L, ef.a(map));
        com.xiaomi.channel.commonutils.logger.b.m17a("MoleInfo：\u3000send data in app layer");
    }

    @Override // com.xiaomi.push.eo
    public void c(Context context, HashMap<String, String> map) {
        com.xiaomi.channel.commonutils.logger.b.m17a("MoleInfo：\u3000" + ef.b(map));
        String str = map.get("event_type");
        String str2 = map.get("awake_info");
        if (String.valueOf(1007).equals(str)) {
            p.a(context, str2);
        }
    }
}
