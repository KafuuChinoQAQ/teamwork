package com.huawei.hms.update.f;

import android.content.Context;
import android.content.res.Configuration;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static String a(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        if (configuration.locale == null) {
            return "";
        }
        String language = configuration.locale.getLanguage();
        String country = configuration.locale.getCountry();
        if (language == null || country == null) {
            return "";
        }
        return language.toLowerCase(Locale.getDefault()) + '_' + country.toUpperCase(Locale.getDefault());
    }

    public static String b(Context context) {
        String strA = a("ro.product.locale.region");
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String strD = d(context);
        return !TextUtils.isEmpty(strD) ? strD : "";
    }

    private static String d(Context context) {
        String country;
        Configuration configuration = context.getResources().getConfiguration();
        return (configuration.locale == null || (country = configuration.locale.getCountry()) == null) ? "" : country;
    }

    private static String a(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException unused) {
            com.huawei.hms.support.log.a.d("UpdateUtils", "An exception occurred while reading: " + str);
            return "";
        }
    }

    public static boolean c(Context context) {
        String strA = a("ro.product.locale.region");
        if (!TextUtils.isEmpty(strA)) {
            return "cn".equalsIgnoreCase(strA);
        }
        String strD = d(context);
        if (TextUtils.isEmpty(strD)) {
            return e(context).startsWith("460") ? true : true;
        }
        return "cn".equalsIgnoreCase(strD);
    }

    private static String e(Context context) {
        String simOperator = "";
        com.huawei.hms.update.f.a.a aVarA = com.huawei.hms.update.f.a.a.a();
        if (aVarA != null) {
            int iB = aVarA.b();
            if (iB == -1 || 5 == aVarA.b(iB)) {
                simOperator = aVarA.a(iB);
                if (TextUtils.isEmpty(simOperator)) {
                    simOperator = aVarA.c(iB);
                }
            }
        } else {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null && 5 == telephonyManager.getSimState()) {
                simOperator = telephonyManager.getSimOperator();
                if (TextUtils.isEmpty(simOperator)) {
                    simOperator = telephonyManager.getSubscriberId();
                }
            }
        }
        return TextUtils.isEmpty(simOperator) ? "00000" : simOperator.substring(0, 5);
    }
}
