package com.bytedance.embedapplog.util;

import android.annotation.SuppressLint;
import android.telephony.TelephonyManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ArrayList<String> f1232a = new ArrayList<>();

    public static String a(TelephonyManager telephonyManager) {
        if (h.f1236b) {
            h.a("SensitiveUtils gDI c", null);
        }
        return telephonyManager.getDeviceId();
    }

    public static String b(TelephonyManager telephonyManager) {
        if (h.f1236b) {
            h.a("SensitiveUtils gSSN c", null);
        }
        return telephonyManager.getSimSerialNumber();
    }

    public static String c(TelephonyManager telephonyManager) {
        if (h.f1236b) {
            h.a("SensitiveUtils gSI c", null);
        }
        return telephonyManager.getSubscriberId();
    }

    @SuppressLint({"MissingPermission"})
    public static String d(TelephonyManager telephonyManager) {
        if (!h.f1236b) {
            return "";
        }
        h.a("SensitiveUtils gLN c", null);
        return "";
    }

    public static boolean a(String str) {
        boolean z = !f1232a.contains(str);
        if (h.f1236b) {
            h.a("SensitiveUtils allowed c " + str + " " + z, null);
        }
        return z;
    }
}
