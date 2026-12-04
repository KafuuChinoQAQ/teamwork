package com.xiaomi.push;

import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
class fe {
    public static void a(com.xiaomi.push.service.al.b bVar, String str, fm fmVar) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String strA;
        ee.c cVar = new ee.c();
        if (!TextUtils.isEmpty(bVar.c)) {
            cVar.a(bVar.c);
        }
        if (!TextUtils.isEmpty(bVar.e)) {
            cVar.d(bVar.e);
        }
        if (!TextUtils.isEmpty(bVar.f)) {
            cVar.e(bVar.f);
        }
        cVar.b(bVar.f884a ? "1" : com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        cVar.c(!TextUtils.isEmpty(bVar.d) ? bVar.d : "XIAOMI-SASL");
        ff ffVar = new ff();
        ffVar.c(bVar.f885b);
        ffVar.a(Integer.parseInt(bVar.g));
        ffVar.b(bVar.f882a);
        ffVar.a("BIND", (String) null);
        ffVar.a(ffVar.e());
        com.xiaomi.channel.commonutils.logger.b.m17a("[Slim]: bind id=" + ffVar.e());
        HashMap map = new HashMap();
        map.put("challenge", str);
        map.put("token", bVar.c);
        map.put("chid", bVar.g);
        map.put("from", bVar.f885b);
        map.put("id", ffVar.e());
        map.put("to", "xiaomi.com");
        if (bVar.f884a) {
            str2 = "kick";
            str3 = "1";
        } else {
            str2 = "kick";
            str3 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
        }
        map.put(str2, str3);
        if (TextUtils.isEmpty(bVar.e)) {
            str4 = "client_attrs";
            str5 = "";
        } else {
            str4 = "client_attrs";
            str5 = bVar.e;
        }
        map.put(str4, str5);
        if (TextUtils.isEmpty(bVar.f)) {
            str6 = "cloud_attrs";
            str7 = "";
        } else {
            str6 = "cloud_attrs";
            str7 = bVar.f;
        }
        map.put(str6, str7);
        if (bVar.d.equals("XIAOMI-PASS") || bVar.d.equals("XMPUSH-PASS")) {
            strA = aw.a(bVar.d, null, map, bVar.h);
        } else {
            bVar.d.equals("XIAOMI-SASL");
            strA = null;
        }
        cVar.f(strA);
        ffVar.a(cVar.a(), (String) null);
        fmVar.b(ffVar);
    }

    public static void a(String str, String str2, fm fmVar) {
        ff ffVar = new ff();
        ffVar.c(str2);
        ffVar.a(Integer.parseInt(str));
        ffVar.a("UBND", (String) null);
        fmVar.b(ffVar);
    }
}
