package com.cmic.sso.sdk.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f2756b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f2755a = false;

    public static final void a(String str, String str2) {
        if (f2755a) {
            Log.e(str, "CMCC-SDK:" + str2);
        }
    }

    public static void a(boolean z) {
        f2755a = z;
    }

    public static final void b(String str, String str2) {
        if (f2755a) {
            Log.d(str, "CMCC-SDK:" + str2);
        }
    }

    public static final void c(String str, String str2) {
        if (f2755a) {
            Log.i(str, "CMCC-SDK:" + str2);
        }
    }
}
