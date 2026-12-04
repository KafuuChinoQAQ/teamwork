package com.pgl.sys.a;

import android.content.Context;
import android.util.Base64;
import com.pgl.a.b.d;
import com.umeng.commonsdk.proguard.e;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static int f2954a = 504;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static boolean f2955b = false;
    static String c = "";
    static String d = "";
    private static long e;

    public static String a() {
        String str;
        String str2;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(e.w, "Android");
            jSONObject.put(com.ximalaya.ting.android.hybridview.e.a.cHK, "1.0.3");
            if (f2955b) {
                str = "token_id";
                str2 = d;
            } else {
                str = "token_id";
                str2 = "";
            }
            jSONObject.put(str, str2);
            jSONObject.put("code", f2954a);
            return Base64.encodeToString(jSONObject.toString().getBytes(), 2);
        } catch (Throwable unused) {
            d.a("Call onEvent Error");
            return "";
        }
    }

    public static void a(Context context, String str, com.pgl.sys.a.a.a aVar) {
        int i = f2954a;
        if (i == 102 || i == 202 || i == 200) {
            return;
        }
        e = System.currentTimeMillis();
        f2955b = false;
        c = str;
        f2954a = 102;
        Thread thread = new Thread(new b(context, aVar));
        thread.setName("CZL-3");
        thread.start();
    }
}
