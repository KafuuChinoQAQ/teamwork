package com.coloros.mcssdk.c;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f2795a = "com.coloros.mcssdk---";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f2796b = "MCS";
    private static boolean c = false;
    private static boolean d = false;
    private static boolean e = true;
    private static boolean f = true;
    private static boolean g = true;
    private static String h = "-->";
    private static boolean i = true;

    private static String a() {
        return f2796b;
    }

    private static void a(Exception exc) {
        if (g) {
            exc.printStackTrace();
        }
    }

    public static void a(String str) {
        if (e && i) {
            Log.d(f2795a, f2796b + h + str);
        }
    }

    private static void a(String str, String str2) {
        if (c && i) {
            Log.v(str, f2796b + h + str2);
        }
    }

    private static void a(String str, Throwable th) {
        if (g) {
            Log.e(str, th.toString());
        }
    }

    private static void a(boolean z) {
        c = z;
    }

    public static void b(String str) {
        if (g && i) {
            Log.e(f2795a, f2796b + h + str);
        }
    }

    private static void b(String str, String str2) {
        if (e && i) {
            Log.d(str, f2796b + h + str2);
        }
    }

    private static void b(boolean z) {
        e = z;
    }

    private static boolean b() {
        return c;
    }

    private static void c(String str) {
        if (c && i) {
            Log.v(f2795a, f2796b + h + str);
        }
    }

    private static void c(String str, String str2) {
        if (d && i) {
            Log.i(str, f2796b + h + str2);
        }
    }

    private static void c(boolean z) {
        d = z;
    }

    private static boolean c() {
        return e;
    }

    private static void d(String str) {
        if (d && i) {
            Log.i(f2795a, f2796b + h + str);
        }
    }

    private static void d(String str, String str2) {
        if (f && i) {
            Log.w(str, f2796b + h + str2);
        }
    }

    private static void d(boolean z) {
        f = z;
    }

    private static boolean d() {
        return d;
    }

    private static void e(String str) {
        if (f && i) {
            Log.w(f2795a, f2796b + h + str);
        }
    }

    private static void e(String str, String str2) {
        if (g && i) {
            Log.e(str, f2796b + h + str2);
        }
    }

    private static void e(boolean z) {
        g = z;
    }

    private static boolean e() {
        return f;
    }

    private static void f(String str) {
        f2796b = str;
    }

    private static void f(boolean z) {
        i = z;
        boolean z2 = z;
        c = z2;
        e = z2;
        d = z2;
        f = z2;
        g = z2;
    }

    private static boolean f() {
        return g;
    }

    private static void g(String str) {
        h = str;
    }

    private static boolean g() {
        return i;
    }

    private static String h() {
        return h;
    }
}
