package com.bytedance.sdk.a.e;

import com.bytedance.sdk.a.d.m;
import com.bytedance.sdk.a.d.r;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static com.bytedance.sdk.a.g.b.a c(m mVar) {
        long j;
        long j2;
        boolean z;
        long j3;
        long j4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, String> map = mVar.c;
        String str = map.get("Date");
        long jA = str != null ? a(str) : 0L;
        String str2 = map.get("Cache-Control");
        int i = 0;
        if (str2 != null) {
            String[] strArrSplit = str2.split(Constants.ACCEPT_TIME_SEPARATOR_SP, 0);
            j = 0;
            int i2 = 0;
            j2 = 0;
            while (i < strArrSplit.length) {
                String strTrim = strArrSplit[i].trim();
                if (strTrim.equals("no-cache") || strTrim.equals("no-store")) {
                    return null;
                }
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (strTrim.startsWith("stale-while-revalidate=")) {
                    j2 = Long.parseLong(strTrim.substring(23));
                } else if (strTrim.equals("must-revalidate") || strTrim.equals("proxy-revalidate")) {
                    i2 = 1;
                }
                i++;
            }
            i = i2;
            z = true;
        } else {
            j = 0;
            j2 = 0;
            z = false;
        }
        String str3 = map.get("Expires");
        long jA2 = str3 != null ? a(str3) : 0L;
        String str4 = map.get("Last-Modified");
        long jA3 = str4 != null ? a(str4) : 0L;
        String str5 = map.get("ETag");
        if (z) {
            j3 = jCurrentTimeMillis + (j * 1000);
            if (i != 0) {
                j4 = j3;
            } else {
                Long.signum(j2);
                j4 = (j2 * 1000) + j3;
            }
        } else if (jA <= 0 || jA2 < jA) {
            j3 = 0;
            j4 = 0;
        } else {
            j4 = (jA2 - jA) + jCurrentTimeMillis;
            j3 = j4;
        }
        com.bytedance.sdk.a.g.b.a aVar = new com.bytedance.sdk.a.g.b.a();
        aVar.f1309a = mVar.f1290a;
        aVar.f1310b = mVar.f1291b;
        aVar.c = str5;
        aVar.g = j3;
        aVar.f = j4;
        aVar.d = jA;
        aVar.e = jA3;
        aVar.h = map;
        aVar.i = mVar.d;
        return aVar;
    }

    public static long a(String str) {
        try {
            return va().parse(str).getTime();
        } catch (Throwable th) {
            r.a(th, "Unable to parse dateStr: %s, falling back to 0", str);
            return 0L;
        }
    }

    public static String a(long j) {
        return va().format(new Date(j));
    }

    private static SimpleDateFormat va() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }

    public static String c(Map<String, String> map, String str) {
        String str2 = map.get("Content-Type");
        if (str2 != null) {
            String[] strArrSplit = str2.split(";", 0);
            for (int i = 1; i < strArrSplit.length; i++) {
                String[] strArrSplit2 = strArrSplit[i].trim().split("=", 0);
                if (strArrSplit2.length == 2 && strArrSplit2[0].equals("charset")) {
                    return strArrSplit2[1];
                }
            }
        }
        return str;
    }

    public static String a(Map<String, String> map) {
        return c(map, "ISO-8859-1");
    }

    public static Map<String, String> t(List<com.bytedance.sdk.a.d.a> list) {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        if (list != null) {
            for (com.bytedance.sdk.a.d.a aVar : list) {
                treeMap.put(aVar.getName(), aVar.getValue());
            }
        }
        return treeMap;
    }

    public static List<com.bytedance.sdk.a.d.a> g(Map<String, String> map) {
        if (map == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new com.bytedance.sdk.a.d.a(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }
}
