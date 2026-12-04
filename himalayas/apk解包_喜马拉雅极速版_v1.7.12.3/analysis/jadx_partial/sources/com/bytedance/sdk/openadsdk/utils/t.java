package com.bytedance.sdk.openadsdk.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f2345a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f2346b = 4;

    public static void a(int i) {
        f2346b = i;
    }

    public static boolean a() {
        return f2346b <= 3;
    }

    public static void b() {
        f2345a = true;
        a(3);
    }

    public static boolean c() {
        return f2345a;
    }

    public static void a(String str, String str2) {
        if (c() && str2 != null && f2346b <= 2) {
            Log.v(str, str2);
        }
    }

    public static void a(String str) {
        if (c()) {
            b("Logger", str);
        }
    }

    public static void b(String str, String str2) {
        if (c() && str2 != null && f2346b <= 3) {
            Log.d(str, str2);
        }
    }

    public static void a(String str, String str2, Throwable th) {
        if (c()) {
            if (!(str2 == null && th == null) && f2346b <= 3) {
                Log.d(str, str2, th);
            }
        }
    }

    public static void c(String str, String str2) {
        if (c() && str2 != null && f2346b <= 4) {
            Log.i(str, str2);
        }
    }

    public static void d(String str, String str2) {
        if (c() && str2 != null && f2346b <= 5) {
            Log.w(str, str2);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        if (c()) {
            if (!(str2 == null && th == null) && f2346b <= 5) {
                Log.w(str, str2, th);
            }
        }
    }

    public static void b(String str) {
        if (c()) {
            e("Logger", str);
        }
    }

    public static void e(String str, String str2) {
        if (c() && str2 != null && f2346b <= 6) {
            Log.e(str, str2);
        }
    }

    public static void c(String str, String str2, Throwable th) {
        if (c()) {
            if (!(str2 == null && th == null) && f2346b <= 6) {
                Log.e(str, str2, th);
            }
        }
    }
}
