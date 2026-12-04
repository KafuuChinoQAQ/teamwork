package com.chuanglan.shanyan_sdk.c;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f2439a;

    public static boolean a(Context context) {
        Long l = (Long) q.b(context, "authPageFlag", 2L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f2439a < l.longValue() * 1000 && jCurrentTimeMillis - f2439a >= 0) {
            return false;
        }
        f2439a = jCurrentTimeMillis;
        return true;
    }
}
