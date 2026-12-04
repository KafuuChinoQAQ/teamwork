package com.bytedance.embedapplog.util;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile String f1231a;

    public static String a(Context context, com.bytedance.embedapplog.b.h hVar) {
        String string;
        if (TextUtils.isEmpty(f1231a)) {
            synchronized (c.class) {
                if (!TextUtils.isEmpty(f1231a)) {
                    return f1231a;
                }
                try {
                    AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
                    string = advertisingIdInfo != null ? advertisingIdInfo.getId() : null;
                } catch (Throwable th) {
                    if (!(th instanceof ClassNotFoundException) && !(th instanceof NoClassDefFoundError)) {
                        th.printStackTrace();
                    }
                    string = null;
                }
                if (TextUtils.isEmpty(string)) {
                    string = hVar.d().getString("google_aid", null);
                } else if (!TextUtils.equals(hVar.d().getString("google_aid", null), string)) {
                    a(context, string, hVar);
                }
                f1231a = string;
            }
        }
        return f1231a;
    }

    private static void a(Context context, String str, com.bytedance.embedapplog.b.h hVar) {
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        hVar.d().edit().putString("google_aid", str).apply();
    }
}
