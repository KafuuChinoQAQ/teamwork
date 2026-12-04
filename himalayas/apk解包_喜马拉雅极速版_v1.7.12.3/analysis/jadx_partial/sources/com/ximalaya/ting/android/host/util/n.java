package com.ximalaya.ting.android.host.util;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class n {
    public static String cmn = "0";
    public static String cmp = "2";
    public static String cmo = "1";
    private static String cmq = cmo;

    public static String Zz() {
        return cmq;
    }

    public static Map<String, String> H(Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("vipShow", Zz());
        return map;
    }
}
