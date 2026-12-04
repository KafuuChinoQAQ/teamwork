package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class m {
    public static boolean a(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }
}
