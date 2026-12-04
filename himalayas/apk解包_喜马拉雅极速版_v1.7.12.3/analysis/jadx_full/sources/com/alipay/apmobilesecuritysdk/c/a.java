package com.alipay.apmobilesecuritysdk.c;

import android.content.Context;
import android.os.Build;
import com.alipay.b.a.a.c.d;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static synchronized void a(Context context, String str, String str2, String str3) {
        com.alipay.b.a.a.c.a aVarB = b(context, str, str2, str3);
        d.a(context.getFilesDir().getAbsolutePath() + "/log/ap", new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime()) + ".log", aVarB.toString());
    }

    public static synchronized void a(String str) {
        d.a(str);
    }

    public static synchronized void a(Throwable th) {
        d.a(th);
    }

    private static com.alipay.b.a.a.c.a b(Context context, String str, String str2, String str3) {
        String packageName = "";
        try {
            packageName = context.getPackageName();
        } catch (Throwable unused) {
        }
        return new com.alipay.b.a.a.c.a(Build.MODEL, packageName, "APPSecuritySDK-ALIPAYSDK", "3.3.0.1905151001", str, str2, str3);
    }
}
