package com.cmic.sso.sdk.utils;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class l {
    public static boolean a(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }
}
