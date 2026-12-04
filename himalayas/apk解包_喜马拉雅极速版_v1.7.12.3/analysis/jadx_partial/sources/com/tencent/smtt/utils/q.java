package com.tencent.smtt.utils;

import android.text.TextUtils;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Class f3873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f3874b;

    static {
        try {
            f3873a = Class.forName("android.os.SystemProperties");
            f3874b = f3873a.getDeclaredMethod("get", String.class, String.class);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static String a(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : b(str, str2);
    }

    private static String b(String str, String str2) {
        Method method;
        Class cls = f3873a;
        if (cls == null || (method = f3874b) == null) {
            return str2;
        }
        try {
            return (String) method.invoke(cls, str, str2);
        } catch (Throwable th) {
            th.printStackTrace();
            return str2;
        }
    }
}
