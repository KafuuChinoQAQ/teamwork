package com.alipay.apmobilesecuritysdk.d;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static synchronized Map<String, String> a(Context context, Map<String, String> map) {
        HashMap map2;
        String strB = com.alipay.b.a.a.a.a.b(map, "appchannel", "");
        map2 = new HashMap();
        map2.put("AA1", context.getPackageName());
        map2.put("AA2", com.alipay.b.a.a.d.a.um().a(context));
        map2.put("AA3", "APPSecuritySDK-ALIPAYSDK");
        map2.put("AA4", "3.3.0.1905151001");
        map2.put("AA6", strB);
        return map2;
    }
}
