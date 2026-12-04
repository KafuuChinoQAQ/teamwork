package com.xiaomi.push.service;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f4868a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f871a = "";

    public static String a() {
        if (TextUtils.isEmpty(f871a)) {
            f871a = com.xiaomi.push.ay.a(4);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(f871a);
        long j = f4868a;
        f4868a = 1 + j;
        sb.append(j);
        return sb.toString();
    }
}
