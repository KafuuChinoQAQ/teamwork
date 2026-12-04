package com.sdk.base.framework.g.k;

import com.sdk.base.framework.b.a.c;
import com.sdk.base.framework.d.f;
import com.sdk.base.framework.g.j.e;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class a extends com.sdk.base.framework.g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3073a = "com.sdk.base.framework.g.k.a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f3074b = f.f3030b;

    public static String a(String str, String str2, TreeMap<String, Object> treeMap) {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            stringBuffer.append(str2);
            stringBuffer.append('?');
            for (Map.Entry<String, Object> entry : treeMap.entrySet()) {
                String key = entry.getKey();
                StringBuilder sb = new StringBuilder();
                sb.append(entry.getValue());
                String string = sb.toString();
                if (entry.getValue() != null && string.length() > 0 && !"null".equals(string) && !"sign".equals(key) && !key.startsWith("_") && !"file".equals(key)) {
                    stringBuffer.append(key);
                    stringBuffer.append('=');
                    stringBuffer.append(entry.getValue());
                    stringBuffer.append('&');
                }
            }
            if (stringBuffer.charAt(stringBuffer.length() - 1) == '&') {
                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
            }
            return e.a(stringBuffer.toString());
        } catch (Exception e) {
            c.b(f3073a, e.getMessage(), Boolean.valueOf(f3074b));
            return null;
        }
    }
}
