package com.ximalaya.ting.android.xmutil;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.telephony.TelephonyManager;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private static boolean fL(Context context) {
        int networkType;
        try {
            networkType = ((TelephonyManager) context.getSystemService("phone")).getNetworkType();
        } catch (Exception unused) {
            networkType = 0;
        }
        switch (networkType) {
            case 0:
                return false;
            case 1:
                return false;
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                return false;
            case 5:
                return true;
            case 6:
                return true;
            case 7:
                return false;
            case 8:
                return true;
            case 9:
                return true;
            case 10:
                return true;
            case 11:
                return false;
            case 12:
                return true;
            case 13:
                return true;
            case 14:
                return true;
            case 15:
                return true;
            default:
                return false;
        }
    }

    public static a fM(Context context) {
        a aVar;
        if (context == null) {
            return a.NETWORKTYPE_INVALID;
        }
        NetworkInfo activeNetworkInfo = null;
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception e) {
            e.printStackTrace();
        }
        a aVar2 = a.NETWORKTYPE_INVALID;
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            String typeName = activeNetworkInfo.getTypeName();
            if (typeName.equalsIgnoreCase("WIFI")) {
                return a.NETWORKTYPE_WIFI;
            }
            if (!typeName.equalsIgnoreCase("MOBILE")) {
                return aVar2;
            }
            if (TextUtils.isEmpty(Proxy.getDefaultHost())) {
                aVar = fL(context) ? a.NETWORKTYPE_3G : a.NETWORKTYPE_2G;
            } else {
                aVar = a.NETWORKTYPE_WAP;
            }
            return aVar;
        }
        return a.NETWORKTYPE_INVALID;
    }

    public enum a {
        NETWORKTYPE_INVALID("no_network", 1),
        NETWORKTYPE_WAP("wap", 2),
        NETWORKTYPE_2G("2g", 3),
        NETWORKTYPE_3G("3g", 4),
        NETWORKTYPE_WIFI("wifi", 5);

        private int index;
        private String name;

        a(String str, int i) {
            this.name = str;
            this.index = i;
        }

        public String getName() {
            return this.name;
        }
    }

    public static boolean fN(Context context) {
        return fM(context) != a.NETWORKTYPE_INVALID;
    }

    public static boolean fO(Context context) {
        return fM(context) == a.NETWORKTYPE_WIFI;
    }

    public static boolean fP(Context context) {
        a aVarFM = fM(context);
        return aVarFM == a.NETWORKTYPE_WAP || aVarFM == a.NETWORKTYPE_2G || aVarFM == a.NETWORKTYPE_3G;
    }

    public static int eF(Context context) {
        if (context == null) {
            return 3;
        }
        String simOperator = null;
        try {
            simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
        } catch (Exception unused) {
        }
        if (simOperator == null) {
            return 3;
        }
        if ("46000".equals(simOperator) || "46002".equals(simOperator) || "46007".equals(simOperator) || "46020".equals(simOperator)) {
            return 0;
        }
        if ("46001".equals(simOperator) || "46006".equals(simOperator) || "46009".equals(simOperator)) {
            return 1;
        }
        return ("46003".equals(simOperator) || "46005".equals(simOperator) || "46011".equals(simOperator)) ? 2 : 3;
    }
}
