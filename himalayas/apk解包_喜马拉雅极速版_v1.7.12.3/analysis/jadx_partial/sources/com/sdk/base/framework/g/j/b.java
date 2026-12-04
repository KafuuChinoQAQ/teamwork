package com.sdk.base.framework.g.j;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f3066a = false;

    public static boolean a(Context context) {
        String str;
        long jValueOf;
        Long lC = com.sdk.base.framework.g.b.a.c(context, "access_limit_time");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (lC == null) {
            str = "access_limit_time";
            jValueOf = Long.valueOf(jCurrentTimeMillis);
        } else {
            if (jCurrentTimeMillis - lC.longValue() > 600000) {
                com.sdk.base.framework.g.b.a.a(context, "access_limit_time", Long.valueOf(jCurrentTimeMillis));
            } else {
                Long lC2 = com.sdk.base.framework.g.b.a.c(context, "access_limit_count");
                if (lC2 != null) {
                    return lC2.longValue() <= 30;
                }
            }
            str = "access_limit_count";
            jValueOf = 0L;
        }
        com.sdk.base.framework.g.b.a.a(context, str, jValueOf);
        return true;
    }

    public static void b(Context context) {
        Long lC = com.sdk.base.framework.g.b.a.c(context, "access_limit_count");
        if (lC == null) {
            com.sdk.base.framework.g.b.a.a(context, "access_limit_count", (Long) 0L);
        } else {
            com.sdk.base.framework.g.b.a.a(context, "access_limit_count", Long.valueOf(lC.longValue() + 1));
        }
    }
}
