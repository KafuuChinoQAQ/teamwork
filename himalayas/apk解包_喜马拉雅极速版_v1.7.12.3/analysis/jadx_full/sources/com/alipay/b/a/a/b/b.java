package com.alipay.b.a.a.b;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static String a(String str) {
        String strA = "";
        try {
            strA = f.a(str);
        } catch (Throwable unused) {
        }
        if (!com.alipay.b.a.a.a.a.a(strA)) {
            return strA;
        }
        return c.a(".SystemConfig" + File.separator + str);
    }
}
