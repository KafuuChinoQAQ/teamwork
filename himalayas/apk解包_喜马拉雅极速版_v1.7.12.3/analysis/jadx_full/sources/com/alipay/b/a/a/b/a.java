package com.alipay.b.a.a.b;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static String a(Context context, String str, String str2) {
        synchronized (a.class) {
            String strB = null;
            if (context != null) {
                if (!com.alipay.b.a.a.a.a.a(str) && !com.alipay.b.a.a.a.a.a(str2)) {
                    try {
                        String strA = e.a(context, str, str2, "");
                        if (com.alipay.b.a.a.a.a.a(strA)) {
                            return null;
                        }
                        strB = com.alipay.b.a.a.a.a.c.b(com.alipay.b.a.a.a.a.c.a(), strA);
                    } catch (Throwable unused) {
                    }
                    return strB;
                }
            }
            return null;
        }
    }

    public static void a(Context context, String str, String str2, String str3) {
        synchronized (a.class) {
            if (com.alipay.b.a.a.a.a.a(str) || com.alipay.b.a.a.a.a.a(str2) || context == null) {
                return;
            }
            try {
                String strA = com.alipay.b.a.a.a.a.c.a(com.alipay.b.a.a.a.a.c.a(), str3);
                HashMap map = new HashMap();
                map.put(str2, strA);
                e.a(context, str, map);
            } catch (Throwable unused) {
            }
        }
    }
}
