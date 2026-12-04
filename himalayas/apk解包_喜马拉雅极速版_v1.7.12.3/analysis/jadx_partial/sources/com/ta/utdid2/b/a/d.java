package com.ta.utdid2.b.a;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Class<?> f3349a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Method f10a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f3350b;
    public static boolean e;

    public static int getInt(String str, int i) {
        a();
        try {
            return ((Integer) f3350b.invoke(f3349a, str, Integer.valueOf(i))).intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return i;
        }
    }

    static {
        e = getInt("alidebug", 0) == 1;
        f3349a = null;
        f10a = null;
        f3350b = null;
    }

    private static void a() {
        try {
            if (f3349a == null) {
                f3349a = Class.forName("android.os.SystemProperties");
                f10a = f3349a.getDeclaredMethod("get", String.class);
                f3350b = f3349a.getDeclaredMethod("getInt", String.class, Integer.TYPE);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
