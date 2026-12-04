package com.bytedance.embedapplog.util;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f1235a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f1236b = false;

    public static void a(String str, Throwable th) {
        if (f1236b) {
            Log.d("TeaLog", str, th);
        }
    }

    public static void b(String str, Throwable th) {
        Log.w("TeaLog", str, th);
    }

    public static void c(String str, Throwable th) {
        Log.e("TeaLog", str, th);
    }

    public static void d(String str, Throwable th) {
        Log.i("TeaLog", str, th);
    }

    public static void a(Throwable th) {
        Log.e("TeaLog", "U SHALL NOT PASS!", th);
    }
}
