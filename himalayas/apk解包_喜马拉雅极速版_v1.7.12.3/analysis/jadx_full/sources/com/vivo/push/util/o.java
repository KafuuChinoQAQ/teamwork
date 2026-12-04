package com.vivo.push.util;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f4373a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f4374b = y.b("persist.sys.log.ctrl", "no").equals("yes");
    private static boolean c;

    public static boolean a() {
        return f4374b;
    }

    public static void a(boolean z) {
        f4374b = z;
        c = z;
    }

    public static int a(String str, String str2) {
        return f4373a.a(str, str2);
    }

    public static int a(String str, String str2, Throwable th) {
        return f4373a.a(str, str2, th);
    }

    public static int b(String str, String str2) {
        return f4373a.b(str, str2);
    }

    public static int c(String str, String str2) {
        return f4373a.c(str, str2);
    }

    public static int d(String str, String str2) {
        return f4373a.d(str, str2);
    }

    public static int b(String str, String str2, Throwable th) {
        return f4373a.b(str, str2, th);
    }

    public static int e(String str, String str2) {
        return f4373a.e(str, str2);
    }

    public static String a(Throwable th) {
        return f4373a.a(th);
    }

    public static void a(Context context, String str) {
        f4373a.a(context, str);
    }

    public static void b(Context context, String str) {
        f4373a.b(context, str);
    }

    public static void c(Context context, String str) {
        f4373a.c(context, str);
    }
}
