package com.alipay.sdk.i;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static b aBV;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1165b;
    private String c;
    private String d;

    public static b ah(Context context) {
        if (aBV == null) {
            aBV = new b(context);
        }
        return aBV;
    }

    private b(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getApplicationContext().getSystemService("phone");
            b(telephonyManager.getDeviceId());
            a(telephonyManager.getSubscriberId());
            this.d = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getMacAddress();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (TextUtils.isEmpty(this.d)) {
                this.d = "00:00:00:00:00:00";
            }
        }
    }

    public String a() {
        if (TextUtils.isEmpty(this.f1165b)) {
            this.f1165b = "000000000000000";
        }
        return this.f1165b;
    }

    public String b() {
        if (TextUtils.isEmpty(this.c)) {
            this.c = "000000000000000";
        }
        return this.c;
    }

    public void a(String str) {
        if (str != null) {
            str = (str + "000000000000000").substring(0, 15);
        }
        this.f1165b = str;
    }

    public void b(String str) {
        if (str != null) {
            byte[] bytes = str.getBytes();
            for (int i = 0; i < bytes.length; i++) {
                if (bytes[i] < 48 || bytes[i] > 57) {
                    bytes[i] = 48;
                }
            }
            str = (new String(bytes) + "000000000000000").substring(0, 15);
        }
        this.c = str;
    }

    public String c() {
        String str = b() + "|";
        String strA = a();
        if (TextUtils.isEmpty(strA)) {
            return str + "000000000000000";
        }
        return str + strA;
    }

    public String d() {
        return this.d;
    }

    public static e ai(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.getType() == 0) {
                return e.ff(activeNetworkInfo.getSubtype());
            }
            if (activeNetworkInfo != null && activeNetworkInfo.getType() == 1) {
                return e.WIFI;
            }
            return e.NONE;
        } catch (Exception unused) {
            return e.NONE;
        }
    }

    public static String c(Context context) {
        return ah(context).c().substring(0, 8);
    }

    public static String d(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getResources().getConfiguration().locale.toString();
        } catch (Throwable unused) {
            return "";
        }
    }
}
