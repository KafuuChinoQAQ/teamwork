package com.alipay.b.a.a.d;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static a aCR = new a();

    private a() {
    }

    public static a um() {
        return aCR;
    }

    public String a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16).versionName;
        } catch (Exception unused) {
            return "0.0.0";
        }
    }
}
