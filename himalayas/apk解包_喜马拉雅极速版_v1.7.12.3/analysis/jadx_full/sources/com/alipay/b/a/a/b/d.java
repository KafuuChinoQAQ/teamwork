package com.alipay.b.a.a.b;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static synchronized void a(Context context, String str, String str2, String str3) {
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
