package com.sdk.base.framework.g.c;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.sdk.base.framework.b.a.c;
import com.sdk.base.framework.d.f;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b extends com.sdk.base.framework.g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3046a = "com.sdk.base.framework.g.c.b";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f3047b = Boolean.valueOf(f.f3030b);

    public static ArrayList<String> a(Context context) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            arrayList = com.sdk.base.framework.g.a.a.b() >= 21 ? c(context) : d(context);
        } catch (Exception e) {
            c.b(f3046a, e.getMessage(), f3047b);
        }
        return arrayList;
    }

    public static String b(Context context) {
        try {
            String strA = c.a(context);
            return c.b(strA).booleanValue() ? strA.replaceAll(Constants.COLON_SEPARATOR, "") : "020000000000";
        } catch (Throwable unused) {
            return "020000000000";
        }
    }

    private static ArrayList<String> c(Context context) {
        ArrayList<String> arrayList = new ArrayList<>();
        System.currentTimeMillis();
        try {
            Method declaredMethod = Class.forName("android.telephony.SubscriptionInfo").getDeclaredMethod("getSimSlotIndex", new Class[0]);
            declaredMethod.setAccessible(true);
            List list = (List) a(context, "getActiveSubscriptionInfoList", false, null, null);
            if (list != null) {
                for (int i = 0; i < list.size(); i++) {
                    String str = (String) b(context, "getDeviceId", false, new Class[]{Integer.TYPE}, new Object[]{Integer.valueOf(((Integer) declaredMethod.invoke(list.get(i), new Object[0])).intValue())});
                    if (c.a(str).booleanValue()) {
                        str = (String) b(context, "getDeviceId", false, null, null);
                    }
                    if (c.b(str).booleanValue()) {
                        arrayList.add(str);
                    }
                }
            }
        } catch (Throwable th) {
            c.b(f3046a, th.getMessage(), f3047b);
        }
        f3047b.booleanValue();
        return arrayList;
    }

    private static ArrayList<String> d(Context context) {
        Method declaredMethod;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            Class<?> cls = Class.forName(telephonyManager.getClass().getName());
            Object objInvoke = null;
            boolean z = true;
            try {
                Method declaredMethod2 = cls.getDeclaredMethod("getSubscriberInfo", new Class[0]);
                declaredMethod2.setAccessible(true);
                objInvoke = declaredMethod2.invoke(telephonyManager, new Object[0]);
                declaredMethod = Class.forName("com.android.internal.telephony.IPhoneSubInfo").getDeclaredMethod("getDeviceId", new Class[0]);
                declaredMethod.setAccessible(true);
            } catch (Exception unused) {
                declaredMethod = cls.getDeclaredMethod("getDeviceId", new Class[0]);
                declaredMethod.setAccessible(true);
                z = false;
            }
            arrayList.add((String) (z ? declaredMethod.invoke(objInvoke, new Object[0]) : declaredMethod.invoke(telephonyManager, new Object[0])));
        } catch (Exception e) {
            c.b(f3046a, e.getMessage(), f3047b);
        }
        if (f3047b.booleanValue()) {
            c.a(f3046a, "应用层获取IMEI信息耗时：" + (System.currentTimeMillis() - jCurrentTimeMillis), f3047b);
        }
        return arrayList;
    }
}
