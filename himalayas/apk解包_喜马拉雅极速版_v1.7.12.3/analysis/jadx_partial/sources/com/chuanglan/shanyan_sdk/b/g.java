package com.chuanglan.shanyan_sdk.b;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g {
    private static volatile g aHZ;

    private g() {
    }

    public static g vF() {
        if (aHZ == null) {
            synchronized (g.class) {
                if (aHZ == null) {
                    aHZ = new g();
                }
            }
        }
        return aHZ;
    }

    public Map<String, String> a(String str, String str2, String str3, String str4, String str5, String str6) {
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIc, str);
        map.put("randoms", str2);
        map.put("content", str3);
        map.put("sign", str4);
        map.put("packageName", str5);
        map.put("packageSign", str6);
        return map;
    }

    public Map<String, String> a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        HashMap map = new HashMap();
        map.put("packageSign", str);
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIc, str3);
        map.put("client", str5);
        map.put("bundleld", str7);
        map.put("packageName", str6);
        map.put("randoms", str4);
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, str2);
        map.put("sign", str8);
        map.put("device", str9);
        return map;
    }
}
