package com.sdk.base.framework.g.l;

import android.content.Context;
import com.sdk.base.framework.b.a.c;
import com.sdk.base.framework.b.k;
import com.sdk.base.framework.bean.DataInfo;
import com.sdk.base.framework.d.f;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f3076b;

    static {
        new TreeMap();
        f3075a = a.class.getSimpleName();
        f3076b = Boolean.valueOf(f.f3030b);
    }

    public static String a(Context context, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strA = com.sdk.base.framework.g.i.b.a(jSONObject.optString("aesKey"), com.sdk.base.framework.g.b.a.a(context, "public_key"));
            return com.sdk.base.framework.g.j.a.b(jSONObject.optString("data"), strA.substring(0, 16), strA.substring(16));
        } catch (Throwable th) {
            com.sdk.base.framework.g.g.b.a(th.toString());
            c.b(f3075a, "SDK解密异常：" + th.toString(), f3076b);
            return null;
        }
    }

    public static void a(Context context, int i, String str, String str2, int i2) {
        if (i == 101005 || i == 302001 || i == 302002 || i == 302003) {
            try {
                com.sdk.base.framework.g.g.b.b().a(i2);
                com.sdk.mobile.b.a aVar = new com.sdk.mobile.b.a(context, new b());
                String strA = com.sdk.base.framework.g.g.b.a(i);
                DataInfo dataInfo = new DataInfo();
                dataInfo.putData("status", String.valueOf(i));
                dataInfo.putData("msg", str);
                dataInfo.putData("obj", strA);
                dataInfo.putData("seq", str2);
                aVar.a(aVar.c, "/st/api/v1.0/ses", dataInfo, aVar.a(), 0, k.f3013b);
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean a(String str) {
        try {
            return new JSONObject(str).optLong("exp") < System.currentTimeMillis();
        } catch (Exception e) {
            c.c(f3075a, "out data error" + e, f3076b);
            return true;
        }
    }
}
