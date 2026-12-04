package com.cmic.sso.sdk.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static Context f2770a;

    public static void a(Context context) {
        f2770a = context.getApplicationContext();
    }

    public static void a(String str) {
        SharedPreferences sharedPreferences = f2770a.getSharedPreferences("ssoconfigs", 0);
        sharedPreferences.edit().remove(i.a(str)).apply();
    }

    public static void a(String str, int i) {
        SharedPreferences sharedPreferences = f2770a.getSharedPreferences("ssoconfigs", 0);
        sharedPreferences.edit().putInt(i.a(str), i).apply();
    }

    public static void a(String str, long j) {
        SharedPreferences sharedPreferences = f2770a.getSharedPreferences("ssoconfigs", 0);
        sharedPreferences.edit().putLong(i.a(str), j).apply();
    }

    public static void a(String str, String str2) {
        SharedPreferences sharedPreferences = f2770a.getSharedPreferences("ssoconfigs", 0);
        sharedPreferences.edit().putString(i.a(str), str2).apply();
    }

    public static void a(String str, boolean z) {
        SharedPreferences sharedPreferences = f2770a.getSharedPreferences("ssoconfigs", 0);
        sharedPreferences.edit().putBoolean(i.a(str), z).apply();
    }

    public static int b(String str, int i) {
        return f2770a.getSharedPreferences("ssoconfigs", 0).getInt(i.a(str), i);
    }

    public static long b(String str, long j) {
        return f2770a.getSharedPreferences("ssoconfigs", 0).getLong(i.a(str), j);
    }

    public static String b(String str, String str2) {
        return f2770a.getSharedPreferences("ssoconfigs", 0).getString(i.a(str), str2);
    }

    public static boolean b(String str, boolean z) {
        return f2770a.getSharedPreferences("ssoconfigs", 0).getBoolean(i.a(str), z);
    }
}
