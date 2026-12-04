package com.bytedance.embedapplog.util;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f1233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f1234b;
    private static long c;

    public static long a() {
        return System.currentTimeMillis() / 86400000;
    }

    public static void b() {
        f1234b++;
        h.a("addFailedCount " + f1234b, null);
    }

    public static boolean c() {
        h.a("canSave " + f1233a, null);
        return f1233a;
    }

    public static boolean d() {
        boolean z = f1234b < 3 && a() != c && f1233a;
        h.a("canSend " + z, null);
        return z;
    }

    public static void e() {
        c = a();
        h.a("setSendFinished " + c, null);
    }

    public static void a(boolean z) {
        f1233a = z;
    }
}
