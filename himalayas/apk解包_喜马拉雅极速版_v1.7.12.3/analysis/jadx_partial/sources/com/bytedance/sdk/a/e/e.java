package com.bytedance.sdk.a.e;

import android.content.Context;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static void a(Context context, int i, String str) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (i == 1) {
                linkedHashMap.put("tnc_config", str);
            }
            d.b("MultiProcessFileUtils", "saveData = " + str);
            com.bytedance.sdk.a.a.uO().a(context, linkedHashMap);
        } catch (Exception unused) {
        }
    }

    public static String a(Context context, int i) {
        String strA = "";
        if (i == 1) {
            try {
                strA = com.bytedance.sdk.a.a.uO().a(context, "tnc_config", "");
            } catch (Exception unused) {
                strA = "";
            }
        }
        return strA instanceof String ? String.valueOf(strA) : "";
    }
}
