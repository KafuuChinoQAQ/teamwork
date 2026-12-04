package com.alipay.sdk.app.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static c aBC;

    public static void a(Context context) {
        if (aBC != null) {
            return;
        }
        aBC = new c(context);
    }

    public static void a(Context context, String str) {
        new Thread(new b(context, str)).start();
    }

    public static synchronized void b(Context context, String str) {
        if (aBC == null) {
            return;
        }
        a(context, aBC.a(str));
        aBC = null;
    }

    public static void a(String str, Throwable th) {
        if (aBC == null || th == null || th.getClass() == null) {
            return;
        }
        aBC.a(str, th.getClass().getSimpleName(), th);
    }

    public static void a(String str, String str2, Throwable th, String str3) {
        c cVar = aBC;
        if (cVar == null) {
            return;
        }
        cVar.a(str, str2, th, str3);
    }

    public static void a(String str, String str2, Throwable th) {
        c cVar = aBC;
        if (cVar == null) {
            return;
        }
        cVar.a(str, str2, th);
    }

    public static void a(String str, String str2, String str3) {
        c cVar = aBC;
        if (cVar == null) {
            return;
        }
        cVar.a(str, str2, str3);
    }
}
