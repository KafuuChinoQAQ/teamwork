package com.ximalaya.ting.android.configurecenter;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static final int bpf;

    static {
        bpf = Build.VERSION.SDK_INT >= 24 ? 4 : 7;
    }

    private static SharedPreferences bA(Context context) {
        return context.getSharedPreferences("configure_data", bpf);
    }

    public static void l(Context context, String str, String str2) {
        if (context == null || str == null) {
            return;
        }
        bA(context).edit().putString(str, str2).apply();
    }

    public static String X(Context context, String str) {
        return (context == null || str == null) ? "" : bA(context).getString(str, "");
    }

    public static void Y(Context context, String str) {
        bA(context).edit().remove(str).apply();
    }

    public static void c(Context context, String str, long j) {
        bA(context).edit().putLong(str, j).apply();
    }

    public static long Z(Context context, String str) {
        return bA(context).getLong(str, 0L);
    }
}
