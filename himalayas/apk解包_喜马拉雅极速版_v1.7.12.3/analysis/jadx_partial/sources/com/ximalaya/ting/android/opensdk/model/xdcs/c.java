package com.ximalaya.ting.android.opensdk.model.xdcs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class c implements com.ximalaya.ting.android.player.c.a {
    private static final String TAG = "IStatToServer";
    private List<d> mEventList = new ArrayList();

    public void addHttpDnsEvent(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        d dVar = new d();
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
        com.ximalaya.ting.android.xmutil.d.i(TAG, "addHttpDnsEvent " + dVar);
        List<d> list = this.mEventList;
        if (list != null) {
            list.add(dVar);
        }
    }

    public void addEndHttpDnsRequest(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        List<d> list = this.mEventList;
        if (list == null || list.size() <= 0) {
            return;
        }
        addHttpDnsEvent(str, str2, str3, str4, str5, str6, str7);
        endAllHttpDnsRequest();
    }

    public void statNormalRequest(String str, String str2, String str3, String str4) {
        d dVar = new d();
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
        com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
        if (bVar != null) {
            bVar.a(e.createXdcsRecord(arrayList));
        }
    }

    public void endAllHttpDnsRequest() {
        List<d> list = this.mEventList;
        if (list == null || list.size() <= 1) {
            return;
        }
        com.ximalaya.ting.android.xmutil.d.i(TAG, "sendHttpDnsEvent : " + this.mEventList.size());
        com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
        if (bVar != null) {
            bVar.a(e.createXdcsRecord(this.mEventList));
        }
    }
}
