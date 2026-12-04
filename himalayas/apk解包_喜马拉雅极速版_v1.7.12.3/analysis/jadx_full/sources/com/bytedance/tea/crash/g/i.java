package com.bytedance.tea.crash.g;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static String a(Context context) {
        return a(ax(context));
    }

    public static String a(com.bytedance.tea.crash.upload.b.EnumC0080b enumC0080b) {
        try {
            switch (enumC0080b) {
                case WIFI:
                    return "wifi";
                case MOBILE_2G:
                    return "2g";
                case MOBILE_3G:
                    return "3g";
                case MOBILE_4G:
                    return "4g";
                case MOBILE:
                    return "mobile";
                default:
                    return "";
            }
        } catch (Exception unused) {
            return "";
        }
    }

    private static com.bytedance.tea.crash.upload.b.EnumC0080b ax(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return com.bytedance.tea.crash.upload.b.EnumC0080b.NONE;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (1 == type) {
                    return com.bytedance.tea.crash.upload.b.EnumC0080b.WIFI;
                }
                if (type == 0) {
                    switch (((TelephonyManager) context.getSystemService("phone")).getNetworkType()) {
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            return com.bytedance.tea.crash.upload.b.EnumC0080b.MOBILE_3G;
                        case 4:
                        case 7:
                        case 11:
                        default:
                            return com.bytedance.tea.crash.upload.b.EnumC0080b.MOBILE;
                        case 13:
                            return com.bytedance.tea.crash.upload.b.EnumC0080b.MOBILE_4G;
                    }
                }
                return com.bytedance.tea.crash.upload.b.EnumC0080b.MOBILE;
            }
            return com.bytedance.tea.crash.upload.b.EnumC0080b.NONE;
        } catch (Throwable unused) {
            return com.bytedance.tea.crash.upload.b.EnumC0080b.MOBILE;
        }
    }

    public static boolean b(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isAvailable()) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }
}
