package com.ximalaya.ting.android.xmtrace.c;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private static int dbB = Integer.MAX_VALUE;

    public static void setLevel(int i) {
        dbB = i;
    }

    public static void v(String str, String str2) {
        if (ns(2)) {
            Log.v(str, str2);
        }
    }

    public static void d(String str, String str2) {
        if (ns(3)) {
            Log.d(str, str2 + "");
        }
    }

    public static void i(String str, String str2) {
        if (ns(4)) {
            Log.i(str, str2 + "");
        }
    }

    public static void w(String str, String str2) {
        if (ns(5)) {
            Log.w(str, str2 + "");
        }
    }

    public static void e(String str, String str2) {
        if (ns(6)) {
            Log.e(str, str2 + "");
        }
    }

    private static boolean ns(int i) {
        return dbB <= i;
    }
}
