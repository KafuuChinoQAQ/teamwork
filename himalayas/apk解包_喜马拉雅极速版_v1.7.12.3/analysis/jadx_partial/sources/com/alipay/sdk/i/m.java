package com.alipay.sdk.i;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class m {
    public static Map<String, String> aJ(String str) {
        Map<String, String> mapA = a();
        try {
            return aK(str);
        } catch (Throwable th) {
            com.alipay.sdk.app.a.a.a("biz", "FormatResultEx", th);
            return mapA;
        }
    }

    private static Map<String, String> a() {
        com.alipay.sdk.app.l lVarFe = com.alipay.sdk.app.l.fe(com.alipay.sdk.app.l.CANCELED.a());
        HashMap map = new HashMap();
        map.put("resultStatus", Integer.toString(lVarFe.a()));
        map.put("memo", lVarFe.b());
        map.put("result", "");
        return map;
    }

    public static Map<String, String> aK(String str) {
        String[] strArrSplit = str.split(";");
        HashMap map = new HashMap();
        for (String str2 : strArrSplit) {
            String strSubstring = str2.substring(0, str2.indexOf("={"));
            map.put(strSubstring, a(str2, strSubstring));
        }
        return map;
    }

    private static String a(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf("}"));
    }
}
