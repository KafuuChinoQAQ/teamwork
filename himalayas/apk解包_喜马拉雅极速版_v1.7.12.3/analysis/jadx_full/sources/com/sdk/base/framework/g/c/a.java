package com.sdk.base.framework.g.c;

import android.annotation.TargetApi;
import android.content.Context;
import android.telephony.TelephonyManager;
import com.sdk.base.framework.b.a.c;
import com.sdk.base.framework.bean.KInfo;
import com.sdk.base.framework.d.f;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a extends com.sdk.base.framework.g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f3044a = f.f3030b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f3045b = a.class.getSimpleName();

    public static ArrayList<KInfo> a(Context context) {
        ArrayList<KInfo> arrayList = new ArrayList<>();
        try {
            arrayList = com.sdk.base.framework.g.a.a.b() >= 21 ? b(context) : c(context);
        } catch (Exception e) {
            c.b(f3045b, e.getMessage(), Boolean.valueOf(f3044a));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v16 */
    @TargetApi(22)
    private static ArrayList<KInfo> b(Context context) {
        System.currentTimeMillis();
        ArrayList<KInfo> arrayList = new ArrayList<>();
        try {
            Class<?> cls = Class.forName("android.telephony.SubscriptionInfo");
            int i = 0;
            Method declaredMethod = cls.getDeclaredMethod("getIccId", new Class[0]);
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = cls.getDeclaredMethod("getSubscriptionId", new Class[0]);
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = cls.getDeclaredMethod("getNumber", new Class[0]);
            declaredMethod3.setAccessible(true);
            Method declaredMethod4 = cls.getDeclaredMethod("getSimSlotIndex", new Class[0]);
            declaredMethod4.setAccessible(true);
            Method declaredMethod5 = cls.getDeclaredMethod("getCarrierName", new Class[0]);
            declaredMethod5.setAccessible(true);
            List list = (List) a(context, "getActiveSubscriptionInfoList", false, null, null);
            if (list != null) {
                int i2 = 0;
                while (i2 < list.size()) {
                    Object obj = list.get(i2);
                    KInfo kInfo = new KInfo();
                    int iIntValue = ((Integer) declaredMethod2.invoke(obj, new Object[i])).intValue();
                    int iIntValue2 = ((Integer) declaredMethod4.invoke(obj, new Object[i])).intValue();
                    Method method = declaredMethod2;
                    Method method2 = declaredMethod4;
                    String str = (String) b(context, "getSubscriberId", Boolean.valueOf((boolean) i), new Class[]{Integer.TYPE}, new Object[]{Integer.valueOf(iIntValue)});
                    if (c.a(str).booleanValue()) {
                        str = (String) b(context, "getSubscriberId", false, null, null);
                    }
                    if (c.b(str).booleanValue()) {
                        kInfo.setIs(str);
                    }
                    String str2 = (String) b(context, "getDeviceId", false, new Class[]{Integer.TYPE}, new Object[]{Integer.valueOf(iIntValue2)});
                    if (c.a(str2).booleanValue()) {
                        str2 = (String) b(context, "getDeviceId", false, null, null);
                    }
                    if (c.b(str2).booleanValue()) {
                        kInfo.setIe(str2);
                    }
                    String str3 = (String) declaredMethod.invoke(obj, new Object[0]);
                    if (c.b(str3).booleanValue()) {
                        kInfo.setIc(str3);
                    }
                    String str4 = (String) declaredMethod3.invoke(obj, new Object[0]);
                    if (c.b(str4).booleanValue()) {
                        kInfo.setM(str4);
                    }
                    i = 0;
                    String str5 = (String) declaredMethod5.invoke(obj, new Object[0]);
                    if (c.b(str5).booleanValue()) {
                        kInfo.setCn(str5);
                    }
                    try {
                        if (iIntValue == ((Integer) a(context, "getDefaultDataSubId", true, null, null)).intValue()) {
                            kInfo.setIdfd(true);
                        }
                    } catch (Exception unused) {
                        if (iIntValue == ((Integer) a(context, "getDefaultDataSubscriptionId", true, null, null)).intValue()) {
                            kInfo.setIdfd(true);
                        }
                    }
                    kInfo.setSid(iIntValue2);
                    try {
                        if (iIntValue == ((Integer) a(context, "getDefaultSmsSubId", true, null, null)).intValue()) {
                            kInfo.setIdfs(true);
                        }
                    } catch (Throwable unused2) {
                        if (iIntValue == ((Integer) a(context, "getDefaultSmsSubscriptionId", true, null, null)).intValue()) {
                            kInfo.setIdfs(true);
                        }
                    }
                    arrayList.add(kInfo);
                    i2++;
                    declaredMethod2 = method;
                    declaredMethod4 = method2;
                }
            }
        } catch (Throwable th) {
            c.b(f3045b, th.getMessage(), Boolean.valueOf(f3044a));
        }
        return arrayList;
    }

    private static ArrayList<KInfo> c(Context context) {
        Object objInvoke;
        Method declaredMethod;
        Method declaredMethod2;
        Method declaredMethod3;
        String str;
        String str2;
        String str3;
        String str4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<KInfo> arrayList = new ArrayList<>();
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            Class<?> cls = Class.forName(telephonyManager.getClass().getName());
            Method declaredMethod4 = null;
            boolean z = true;
            try {
                Method declaredMethod5 = cls.getDeclaredMethod("getSubscriberInfo", new Class[0]);
                declaredMethod5.setAccessible(true);
                objInvoke = declaredMethod5.invoke(telephonyManager, new Object[0]);
                try {
                    Class<?> cls2 = Class.forName("com.android.internal.telephony.IPhoneSubInfo");
                    declaredMethod4 = cls2.getDeclaredMethod("getDeviceId", new Class[0]);
                    declaredMethod4.setAccessible(true);
                    declaredMethod = cls2.getDeclaredMethod("getSubscriberId", new Class[0]);
                    declaredMethod.setAccessible(true);
                    declaredMethod2 = cls2.getDeclaredMethod("getLine1Number", new Class[0]);
                    declaredMethod2.setAccessible(true);
                    declaredMethod3 = cls2.getDeclaredMethod("getIccSerialNumber", new Class[0]);
                    declaredMethod3.setAccessible(true);
                } catch (Exception unused) {
                    declaredMethod = cls.getDeclaredMethod("getSubscriberId", new Class[0]);
                    declaredMethod.setAccessible(true);
                    declaredMethod2 = cls.getDeclaredMethod("getLine1Number", new Class[0]);
                    declaredMethod2.setAccessible(true);
                    declaredMethod3 = cls.getDeclaredMethod("getSimSerialNumber", new Class[0]);
                    declaredMethod3.setAccessible(true);
                    z = false;
                }
            } catch (Exception unused2) {
                objInvoke = null;
            }
            if (z) {
                str3 = (String) declaredMethod3.invoke(objInvoke, new Object[0]);
                str4 = (String) declaredMethod.invoke(objInvoke, new Object[0]);
                str = (String) declaredMethod4.invoke(objInvoke, new Object[0]);
                str2 = (String) declaredMethod2.invoke(objInvoke, new Object[0]);
            } else {
                String str5 = (String) declaredMethod3.invoke(telephonyManager, new Object[0]);
                String str6 = (String) declaredMethod.invoke(telephonyManager, new Object[0]);
                str = (String) declaredMethod4.invoke(telephonyManager, new Object[0]);
                str2 = (String) declaredMethod2.invoke(telephonyManager, new Object[0]);
                str3 = str5;
                str4 = str6;
            }
            KInfo kInfo = new KInfo();
            kInfo.setIs(str4);
            kInfo.setIc(str3);
            kInfo.setIe(str);
            kInfo.setM(str2);
            kInfo.setSid(0);
            arrayList.add(kInfo);
        } catch (Exception e) {
            c.b(f3045b, e.getMessage(), Boolean.valueOf(f3044a));
        }
        if (f3044a) {
            c.a(f3045b, "应用层获取sim卡信息耗时：" + (System.currentTimeMillis() - jCurrentTimeMillis), Boolean.valueOf(f3044a));
        }
        return arrayList;
    }
}
