package com.xiaomi.push;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f4824a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Map<String, o> f819a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f4825b = -1;

    public static synchronized int a() {
        if (f4824a == 0) {
            try {
                int i = 1;
                if (!((TextUtils.isEmpty(m509a("ro.miui.ui.version.code")) && TextUtils.isEmpty(m509a("ro.miui.ui.version.name"))) ? false : true)) {
                    i = 2;
                }
                f4824a = i;
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a("get isMIUI failed", th);
                f4824a = 0;
            }
            com.xiaomi.channel.commonutils.logger.b.b("isMIUI's value is: " + f4824a);
        }
        return f4824a;
    }

    public static o a(String str) {
        o oVarB = b(str);
        return oVarB == null ? o.Global : oVarB;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized String m508a() {
        int iA = t.a();
        if (!m511a() || iA <= 0) {
            return "";
        }
        if (iA < 2) {
            return "alpha";
        }
        return iA < 3 ? "development" : "stable";
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m509a(String str) {
        try {
            try {
                return (String) at.a("android.os.SystemProperties", "get", str, "");
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static void m510a() {
        if (f819a != null) {
            return;
        }
        f819a = new HashMap();
        f819a.put("CN", o.China);
        f819a.put("FI", o.Europe);
        f819a.put("SE", o.Europe);
        f819a.put("NO", o.Europe);
        f819a.put("FO", o.Europe);
        f819a.put("EE", o.Europe);
        f819a.put("LV", o.Europe);
        f819a.put("LT", o.Europe);
        f819a.put("BY", o.Europe);
        f819a.put("MD", o.Europe);
        f819a.put("UA", o.Europe);
        f819a.put("PL", o.Europe);
        f819a.put("CZ", o.Europe);
        f819a.put("SK", o.Europe);
        f819a.put("HU", o.Europe);
        f819a.put("DE", o.Europe);
        f819a.put("AT", o.Europe);
        f819a.put("CH", o.Europe);
        f819a.put("LI", o.Europe);
        f819a.put("GB", o.Europe);
        f819a.put("IE", o.Europe);
        f819a.put("NL", o.Europe);
        f819a.put("BE", o.Europe);
        f819a.put("LU", o.Europe);
        f819a.put("FR", o.Europe);
        f819a.put("RO", o.Europe);
        f819a.put("BG", o.Europe);
        f819a.put("RS", o.Europe);
        f819a.put("MK", o.Europe);
        f819a.put("AL", o.Europe);
        f819a.put("GR", o.Europe);
        f819a.put("SI", o.Europe);
        f819a.put("HR", o.Europe);
        f819a.put("IT", o.Europe);
        f819a.put("SM", o.Europe);
        f819a.put("MT", o.Europe);
        f819a.put("ES", o.Europe);
        f819a.put("PT", o.Europe);
        f819a.put("AD", o.Europe);
        f819a.put("CY", o.Europe);
        f819a.put("DK", o.Europe);
        f819a.put("RU", o.Russia);
        f819a.put("IN", o.India);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized boolean m511a() {
        return a() == 1;
    }

    private static o b(String str) {
        m510a();
        return f819a.get(str.toUpperCase());
    }

    public static String b() {
        String strA = s.a("ro.miui.region", "");
        if (TextUtils.isEmpty(strA)) {
            strA = s.a("persist.sys.oppo.region", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = s.a("ro.oppo.regionmark", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = s.a("ro.hw.country", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = s.a("ro.csc.countryiso_code", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = s.a("ro.product.country.region", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = s.a("gsm.vivo.countrycode", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = s.a("persist.sys.oem.region", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = s.a("ro.product.locale.region", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = s.a("persist.sys.country", "");
        }
        if (!TextUtils.isEmpty(strA)) {
            com.xiaomi.channel.commonutils.logger.b.m17a("get region from system, region = " + strA);
        }
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String country = Locale.getDefault().getCountry();
        com.xiaomi.channel.commonutils.logger.b.m17a("locale.default.country = " + country);
        return country;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static synchronized boolean m512b() {
        return a() == 2;
    }

    public static boolean c() {
        if (f4825b < 0) {
            Object objA = at.a("miui.external.SdkHelper", "isMiuiSystem", new Object[0]);
            f4825b = 0;
            if (objA != null && (objA instanceof Boolean) && !((Boolean) Boolean.class.cast(objA)).booleanValue()) {
                f4825b = 1;
            }
        }
        return f4825b > 0;
    }

    public static boolean d() {
        return !o.China.name().equalsIgnoreCase(a(b()).name());
    }
}
