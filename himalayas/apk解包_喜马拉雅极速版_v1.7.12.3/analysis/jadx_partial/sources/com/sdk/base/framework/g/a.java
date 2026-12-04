package com.sdk.base.framework.g;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.sdk.base.framework.b.a.c;
import com.sdk.base.framework.d.f;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3038a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f3039b = f.f3030b;

    protected static Object a(Context context, String str, Boolean bool, Class<?>[] clsArr, Object[] objArr) {
        Object objInvoke = null;
        try {
            Class<?> cls = Class.forName("android.telephony.SubscriptionManager");
            Object objNewInstance = cls.getConstructor(Class.forName("android.content.Context")).newInstance(context);
            Method declaredMethod = cls.getDeclaredMethod(str, null);
            declaredMethod.setAccessible(true);
            objInvoke = bool.booleanValue() ? declaredMethod.invoke(null, null) : declaredMethod.invoke(objNewInstance, null);
        } catch (Exception unused) {
        }
        return objInvoke;
    }

    protected static void a(String str, String str2, Object obj, boolean z) {
        if (z) {
            Log.e(str, "==>" + str2 + "\n==>" + obj);
        }
    }

    protected static Object b(Context context, String str, Boolean bool, Class<?>[] clsArr, Object[] objArr) {
        Object objInvoke = null;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            Method declaredMethod = Class.forName(telephonyManager.getClass().getName()).getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            objInvoke = bool.booleanValue() ? declaredMethod.invoke(null, objArr) : declaredMethod.invoke(telephonyManager, objArr);
        } catch (Exception e) {
            c.b(f3038a, e.getMessage(), Boolean.valueOf(f3039b));
        }
        return objInvoke;
    }
}
