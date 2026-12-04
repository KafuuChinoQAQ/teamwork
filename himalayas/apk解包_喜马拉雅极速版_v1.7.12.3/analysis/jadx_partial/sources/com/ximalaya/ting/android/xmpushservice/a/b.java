package com.ximalaya.ting.android.xmpushservice.a;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static String ne(int i) {
        switch (i) {
            case 1:
                return "http://pns.ximalaya.com/";
            case 2:
                return "http://pns.test.ximalaya.com/";
            case 3:
                return "http://pns.uat.ximalaya.com/";
            default:
                return "http://pns.ximalaya.com/";
        }
    }

    public static String nb(int i) {
        return ne(i) + "pns-portal/pns/xiaomi/bind/v2";
    }

    public static String nc(int i) {
        return ne(i) + "pns-portal/push/receive";
    }

    public static String nd(int i) {
        return ne(i) + "pns-portal/push/click";
    }

    public static String p(String str, Map<String, String> map) {
        if (map == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        if (str.contains("?")) {
            sb.append("&");
        } else {
            sb.append("?");
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String value = entry.getValue() == null ? "" : entry.getValue();
            sb.append(entry.getKey());
            sb.append("=");
            sb.append(value);
            sb.append("&");
        }
        return sb.substring(0, sb.length() - 1);
    }
}
