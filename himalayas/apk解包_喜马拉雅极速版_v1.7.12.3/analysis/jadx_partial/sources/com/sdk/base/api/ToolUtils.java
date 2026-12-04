package com.sdk.base.api;

import android.content.Context;
import com.sdk.base.framework.g.i.b;
import com.sdk.base.framework.g.j.a;
import com.sdk.base.framework.g.j.d;

/* JADX INFO: loaded from: classes.dex */
public class ToolUtils {
    public static String AES_Decrypt(String str, String str2) {
        return a.a(str, str2);
    }

    public static String Base64_Decrypt(String str) {
        return d.a(str);
    }

    public static String RsaDecrypt(String str, String str2) {
        return b.a(str, str2);
    }

    public static void clearCache(Context context) {
        com.sdk.base.framework.b.a.a.a(context);
    }

    public static String getAppMd5(Context context) {
        return com.sdk.base.framework.g.a.a.e(context);
    }
}
