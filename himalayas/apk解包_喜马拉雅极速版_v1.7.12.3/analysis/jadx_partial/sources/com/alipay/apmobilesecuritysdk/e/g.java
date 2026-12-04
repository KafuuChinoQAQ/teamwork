package com.alipay.apmobilesecuritysdk.e;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static synchronized String a(Context context, String str) {
        String strA = com.alipay.b.a.a.b.e.a(context, "openapi_file_pri", "openApi" + str, "");
        if (com.alipay.b.a.a.a.a.a(strA)) {
            return "";
        }
        String strB = com.alipay.b.a.a.a.a.c.b(com.alipay.b.a.a.a.a.c.a(), strA);
        return com.alipay.b.a.a.a.a.a(strB) ? "" : strB;
    }

    public static synchronized void a() {
    }

    public static synchronized void a(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("openapi_file_pri", 0).edit();
        if (editorEdit != null) {
            editorEdit.clear();
            editorEdit.commit();
        }
    }

    public static synchronized void a(Context context, String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("openapi_file_pri", 0).edit();
            if (editorEdit != null) {
                editorEdit.putString("openApi" + str, com.alipay.b.a.a.a.a.c.a(com.alipay.b.a.a.a.a.c.a(), str2));
                editorEdit.commit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
