package com.pgl.sys.ces;

import android.content.Context;
import java.security.MessageDigest;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static String a() {
        try {
            Context applicationContext = b.a().f2962b != null ? b.a().f2962b : com.pgl.sys.ces.a.a.a().getApplicationContext();
            return com.pgl.a.b.a.a(MessageDigest.getInstance(com.ximalaya.ting.android.host.hybrid.provider.b.c.bNo).digest(applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 64).signatures[0].toByteArray())).toUpperCase();
        } catch (Throwable unused) {
            return "0000000000000000000000000000000000000000";
        }
    }

    public static String a(String str) {
        int timeInMillis = (int) (Calendar.getInstance().getTimeInMillis() / 1000);
        b.a();
        try {
            return com.pgl.a.b.a.a((byte[]) a.meta(601, null, (str + "_" + b.b() + "_" + b.c() + "_" + timeInMillis).getBytes()));
        } catch (Throwable unused) {
            return "";
        }
    }
}
