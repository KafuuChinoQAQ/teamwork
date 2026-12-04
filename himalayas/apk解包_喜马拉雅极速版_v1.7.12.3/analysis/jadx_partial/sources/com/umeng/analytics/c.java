package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.z;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String[] f3903a = new String[2];

    public static void a(Context context, String str, String str2) {
        String[] strArr = f3903a;
        strArr[0] = str;
        strArr[1] = str2;
        if (context != null) {
            z.a(context).a(str, str2);
        }
    }

    public static String[] a(Context context) {
        String[] strArrA;
        if (!TextUtils.isEmpty(f3903a[0]) && !TextUtils.isEmpty(f3903a[1])) {
            return f3903a;
        }
        if (context == null || (strArrA = z.a(context).a()) == null) {
            return null;
        }
        String[] strArr = f3903a;
        strArr[0] = strArrA[0];
        strArr[1] = strArrA[1];
        return strArr;
    }

    public static void b(Context context) {
        String[] strArr = f3903a;
        strArr[0] = null;
        strArr[1] = null;
        if (context != null) {
            z.a(context).b();
        }
    }
}
