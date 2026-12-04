package com.ximalaya.ting.android.configurecenter;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class f {
    static String q(Map<String, String> map) {
        String str = HC() + "football-portal/diff2/batch";
        if (map != null && map.size() > 0) {
            str = str + "?";
            for (Map.Entry<String, String> entry : map.entrySet()) {
                str = str + entry.getKey() + "=" + entry.getValue() + "&";
            }
        }
        return str.endsWith("&") ? str.substring(0, str.length() - 1) : str;
    }

    static String HA() {
        return HC() + "abtest-portal/pickOff";
    }

    static String HB() {
        return HC() + "abtest-portal/diff";
    }

    static String r(Map<String, String> map) {
        String str = HC() + "abtest-portal/sync/" + System.currentTimeMillis();
        if (map == null || map.size() <= 0) {
            return str;
        }
        String str2 = str + "?";
        for (Map.Entry<String, String> entry : map.entrySet()) {
            str2 = str2 + entry.getKey() + "=" + entry.getValue() + "&";
        }
        return str2.endsWith("&") ? str2.substring(0, str2.length() - 1) : str2;
    }

    private static String HC() {
        return d.Hu().getEnvironment() == 4 ? "http://mobile.test.ximalaya.com/" : "http://mobile.ximalaya.com/";
    }
}
