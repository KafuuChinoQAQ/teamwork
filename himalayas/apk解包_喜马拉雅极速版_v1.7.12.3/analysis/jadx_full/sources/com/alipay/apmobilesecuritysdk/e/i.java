package com.alipay.apmobilesecuritysdk.e;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f1097a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f1098b = "";
    private static String c = "";
    private static String d = "";
    private static String e = "";
    private static Map<String, String> f = new HashMap();

    public static synchronized String a(String str) {
        String str2 = "apdidTokenCache" + str;
        if (f.containsKey(str2)) {
            String str3 = f.get(str2);
            if (com.alipay.b.a.a.a.a.b(str3)) {
                return str3;
            }
        }
        return "";
    }

    public static synchronized void a() {
    }

    public static synchronized void a(b bVar) {
        if (bVar != null) {
            f1097a = bVar.f1090a;
            f1098b = bVar.f1091b;
            c = bVar.c;
        }
    }

    public static synchronized void a(c cVar) {
        if (cVar != null) {
            f1097a = cVar.f1092a;
            f1098b = cVar.f1093b;
            d = cVar.d;
            e = cVar.e;
            c = cVar.c;
        }
    }

    public static synchronized void a(String str, String str2) {
        String str3 = "apdidTokenCache" + str;
        if (f.containsKey(str3)) {
            f.remove(str3);
        }
        f.put(str3, str2);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized boolean a(Context context, String str) {
        boolean z;
        long j = 86400000;
        long jA = h.a(context);
        if (jA >= 0) {
            j = jA;
        }
        try {
            z = Math.abs(System.currentTimeMillis() - h.h(context, str)) < j;
        } catch (Throwable th) {
            com.alipay.apmobilesecuritysdk.c.a.a(th);
        }
        return z;
    }

    public static synchronized String b() {
        return f1097a;
    }

    public static void b(String str) {
        f1097a = str;
    }

    public static synchronized String c() {
        return f1098b;
    }

    public static void c(String str) {
        f1098b = str;
    }

    public static synchronized String d() {
        return d;
    }

    public static void d(String str) {
        c = str;
    }

    public static synchronized String e() {
        return e;
    }

    public static void e(String str) {
        d = str;
    }

    public static synchronized String f() {
        return c;
    }

    public static void f(String str) {
        e = str;
    }

    public static synchronized c g() {
        return new c(f1097a, f1098b, c, d, e);
    }

    public static void h() {
        f.clear();
        f1097a = "";
        f1098b = "";
        d = "";
        e = "";
        c = "";
    }
}
