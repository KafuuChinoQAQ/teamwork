package com.huawei.hms.support.log;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f2875a = new b();

    public static void a(Context context, int i, String str) {
        f2875a.a(context, i, str);
        f2875a.a(str, "============================================================================\n====== " + a(context) + "\n============================================================================");
    }

    private static String a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return "HMS-[unknown-version]";
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            return "HMS-" + packageInfo.versionName + "(" + packageInfo.versionCode + ")";
        } catch (PackageManager.NameNotFoundException unused) {
            return "HMS-[unknown-version]";
        }
    }

    public static boolean a() {
        return f2875a.a(3);
    }

    public static boolean b() {
        return f2875a.a(4);
    }

    public static boolean c() {
        return f2875a.a(5);
    }

    public static boolean d() {
        return f2875a.a(6);
    }

    public static void a(String str, String str2) {
        f2875a.a(3, str, str2);
    }

    public static void b(String str, String str2) {
        f2875a.a(4, str, str2);
    }

    public static void c(String str, String str2) {
        f2875a.a(5, str, str2);
    }

    public static void d(String str, String str2) {
        f2875a.a(6, str, str2);
    }
}
