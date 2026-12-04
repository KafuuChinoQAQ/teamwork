package com.ximalaya.ting.httpclient;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class l {
    public static String mW(String str) {
        if (!TextUtils.isEmpty(str) && "https://".regionMatches(true, 0, str, 0, 8)) {
            String strSubstring = str.substring(8, str.length());
            int iIndexOf = str.indexOf("/");
            if (iIndexOf > 0 && strSubstring.substring(0, iIndexOf).contains("_")) {
                return "http://" + strSubstring;
            }
        }
        return str;
    }

    public static boolean d(Map map, Map map2) {
        return (map == null && map2 == null) || !(map == null || map2 == null || !map.equals(map2));
    }
}
