package com.ximalaya.ting.android.opensdk.httputil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static void ay(List<com.ximalaya.ting.android.opensdk.model.xdcs.d> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        com.ximalaya.ting.android.xmutil.d.i("XDCSEventUtil", "sendHttpDnsEvent : " + list.size());
        com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
        if (bVar != null && com.sina.util.dnscache.b.a.aVV && bVar.XX()) {
            bVar.a(com.ximalaya.ting.android.opensdk.model.xdcs.e.createXdcsRecord(list));
        }
    }

    public static com.ximalaya.ting.android.opensdk.model.xdcs.d a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        com.ximalaya.ting.android.opensdk.model.xdcs.d dVar = new com.ximalaya.ting.android.opensdk.model.xdcs.d();
        HashMap map = new HashMap();
        map.put("type", "httpdns_request");
        map.put("request_url", str);
        map.put("request_result", str2);
        map.put("request_seq", str3);
        map.put("request_host", str4);
        map.put("ua", str5);
        map.put("request_ts", str6);
        map.put("error_info", str7);
        dVar.props = map;
        dVar.setTs(System.currentTimeMillis());
        dVar.setType("NETWORKINFO");
        com.ximalaya.ting.android.xmutil.d.i("XDCSEventUtil", "createXdcsEvent " + dVar);
        return dVar;
    }

    public static com.ximalaya.ting.android.opensdk.model.xdcs.d a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        com.ximalaya.ting.android.opensdk.model.xdcs.d dVar = new com.ximalaya.ting.android.opensdk.model.xdcs.d();
        HashMap map = new HashMap();
        map.put("type", "httpdns_request");
        map.put("request_url", str);
        map.put("request_result", str2);
        map.put("request_seq", str3);
        map.put("request_host", str4);
        map.put("ua", str5);
        map.put("request_ts", str6);
        map.put("error_info", str7);
        map.put("request_ip", str8);
        dVar.props = map;
        dVar.setTs(System.currentTimeMillis());
        dVar.setType("NETWORKINFO");
        com.ximalaya.ting.android.xmutil.d.i("XDCSEventUtil", "createXdcsEvent " + dVar);
        return dVar;
    }

    public static void i(String str, String str2, String str3, String str4) {
        com.ximalaya.ting.android.opensdk.model.xdcs.d dVar = new com.ximalaya.ting.android.opensdk.model.xdcs.d();
        HashMap map = new HashMap();
        map.put("type", "normal_request");
        map.put("request_url", str);
        map.put("ua", str2);
        map.put("request_ts", str3);
        map.put("error_info", str4);
        dVar.props = map;
        dVar.setTs(System.currentTimeMillis());
        dVar.setType("NETWORKINFO");
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar);
        com.ximalaya.ting.android.xmutil.d.i("XDCSEventUtil", "sendNormalRequestEvent " + dVar);
        com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
        if (bVar != null && com.sina.util.dnscache.b.a.aVV && bVar.XX()) {
            bVar.a(com.ximalaya.ting.android.opensdk.model.xdcs.e.createXdcsRecord(arrayList));
        }
    }
}
