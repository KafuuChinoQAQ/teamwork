package com.xiaomi.push;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f4959a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f966a;

    public static int a() {
        try {
            Class<?> cls = Class.forName("miui.os.Build");
            if (cls.getField("IS_STABLE_VERSION").getBoolean(null)) {
                return 3;
            }
            return cls.getField("IS_DEVELOPMENT_VERSION").getBoolean(null) ? 2 : 1;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static Context m588a() {
        return f4959a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized String m589a() {
        String strB;
        if (f966a != null) {
            return f966a;
        }
        String strValueOf = Build.VERSION.INCREMENTAL;
        if (a() <= 0) {
            strB = b();
            if (TextUtils.isEmpty(strB)) {
                strB = c();
                if (TextUtils.isEmpty(strB)) {
                    strB = d();
                    if (TextUtils.isEmpty(strB)) {
                        strValueOf = String.valueOf(s.a("ro.product.brand", "Android") + "_" + strValueOf);
                        strB = strValueOf;
                    }
                }
            }
        } else {
            strB = strValueOf;
        }
        f966a = strB;
        return strB;
    }

    public static String a(Context context) {
        if (l.m512b()) {
            return "";
        }
        String str = (String) at.a("com.xiaomi.xmsf.helper.MIIDAccountHelper", "getMIID", context);
        return TextUtils.isEmpty(str) ? com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT : str;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m590a(Context context) {
        f4959a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m591a() {
        return TextUtils.equals((String) at.a("android.os.SystemProperties", "get", "sys.boot_completed"), "1");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m592a(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    private static String b() {
        f966a = s.a("ro.build.version.emui", "");
        return f966a;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m593b() {
        try {
            return Class.forName("miui.os.Build").getField("IS_GLOBAL_BUILD").getBoolean(false);
        } catch (ClassNotFoundException unused) {
            com.xiaomi.channel.commonutils.logger.b.d("miui.os.Build ClassNotFound");
            return false;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    private static String c() {
        String strA = s.a("ro.build.version.opporom", "");
        if (!TextUtils.isEmpty(strA) && !strA.startsWith("ColorOS_")) {
            f966a = "ColorOS_" + strA;
        }
        return f966a;
    }

    private static String d() {
        String strA = s.a("ro.vivo.os.version", "");
        if (!TextUtils.isEmpty(strA) && !strA.startsWith("FuntouchOS_")) {
            f966a = "FuntouchOS_" + strA;
        }
        return f966a;
    }
}
