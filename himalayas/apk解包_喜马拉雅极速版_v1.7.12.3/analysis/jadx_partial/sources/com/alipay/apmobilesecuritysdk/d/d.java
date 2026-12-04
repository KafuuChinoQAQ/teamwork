package com.alipay.apmobilesecuritysdk.d;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static synchronized Map<String, String> a() {
        HashMap map;
        map = new HashMap();
        try {
            new com.alipay.apmobilesecuritysdk.c.b();
            map.put("AE16", "");
        } catch (Throwable unused) {
        }
        return map;
    }

    public static synchronized Map<String, String> a(Context context) {
        HashMap map;
        com.alipay.b.a.a.d.d dVarUq = com.alipay.b.a.a.d.d.uq();
        com.alipay.b.a.a.d.b bVarUn = com.alipay.b.a.a.d.b.un();
        map = new HashMap();
        map.put("AE1", dVarUq.b());
        StringBuilder sb = new StringBuilder();
        sb.append(dVarUq.c() ? "1" : com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        map.put("AE2", sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(dVarUq.a(context) ? "1" : com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        map.put("AE3", sb2.toString());
        map.put("AE4", dVarUq.d());
        map.put("AE5", dVarUq.e());
        map.put("AE6", dVarUq.f());
        map.put("AE7", dVarUq.g());
        map.put("AE8", dVarUq.h());
        map.put("AE9", dVarUq.i());
        map.put("AE10", dVarUq.j());
        map.put("AE11", dVarUq.k());
        map.put("AE12", dVarUq.l());
        map.put("AE13", dVarUq.m());
        map.put("AE14", dVarUq.n());
        map.put("AE15", dVarUq.o());
        map.put("AE21", bVarUn.h());
        return map;
    }
}
