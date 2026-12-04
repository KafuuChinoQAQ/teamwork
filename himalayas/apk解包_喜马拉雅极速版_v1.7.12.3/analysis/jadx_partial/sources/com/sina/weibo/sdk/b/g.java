package com.sina.weibo.sdk.b;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public static boolean bc(Context context) {
        return context == null || context.checkCallingOrSelfPermission("android.permission.INTERNET") == 0;
    }
}
