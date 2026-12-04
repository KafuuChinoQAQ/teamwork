package com.tencent.connect.a;

import android.content.Context;
import com.tencent.connect.b.b;
import com.tencent.open.d.e;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Class<?> f3513a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Class<?> f3514b = null;
    private static Method bjn = null;
    private static Method bjo = null;
    private static Method c = null;
    private static Method d = null;
    private static boolean g = false;

    public static boolean a(Context context, b bVar) {
        return e.S(context, bVar.getAppId()).b("Common_ta_enable");
    }

    public static void b(Context context, b bVar) {
        try {
            if (a(context, bVar)) {
                bjo.invoke(f3513a, true);
            } else {
                bjo.invoke(f3513a, false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void c(Context context, b bVar) {
        String str = "Aqc" + bVar.getAppId();
        try {
            f3513a = Class.forName("com.tencent.stat.StatConfig");
            f3514b = Class.forName("com.tencent.stat.StatService");
            c = f3514b.getMethod("reportQQ", Context.class, String.class);
            d = f3514b.getMethod("trackCustomEvent", Context.class, String.class, String[].class);
            bjn = f3514b.getMethod("commitEvents", Context.class, Integer.TYPE);
            bjo = f3513a.getMethod("setEnableStatService", Boolean.TYPE);
            b(context, bVar);
            f3513a.getMethod("setAutoExceptionCaught", Boolean.TYPE).invoke(f3513a, false);
            f3513a.getMethod("setEnableSmartReporting", Boolean.TYPE).invoke(f3513a, true);
            f3513a.getMethod("setSendPeriodMinutes", Integer.TYPE).invoke(f3513a, 1440);
            Class<?> cls = Class.forName("com.tencent.stat.StatReportStrategy");
            f3513a.getMethod("setStatSendStrategy", cls).invoke(f3513a, cls.getField("PERIOD").get(null));
            f3514b.getMethod("startStatService", Context.class, String.class, String.class).invoke(f3514b, context, str, Class.forName("com.tencent.stat.common.StatConstants").getField("VERSION").get(null));
            g = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void a(Context context, b bVar, String str, String... strArr) {
        if (g) {
            b(context, bVar);
            try {
                d.invoke(f3514b, context, str, strArr);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
