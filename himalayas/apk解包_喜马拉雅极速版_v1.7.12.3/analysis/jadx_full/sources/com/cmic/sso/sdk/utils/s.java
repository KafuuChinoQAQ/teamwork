package com.cmic.sso.sdk.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import java.net.NetworkInterface;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class s {
    @SuppressLint({"MissingPermission"})
    public static String a() {
        try {
            com.cmic.sso.sdk.a.b.C0103b c0103bB = com.cmic.sso.sdk.a.b.a().b();
            String strH = c0103bB.h((c0103bB.f() + 1) % 2);
            return strH == null ? "" : strH;
        } catch (Exception unused) {
            return "";
        }
    }

    private static String a(int i) {
        return (i & 255) + "." + ((i >> 8) & 255) + "." + ((i >> 16) & 255) + "." + ((i >> 24) & 255);
    }

    public static String a(Context context) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (wifiManager == null || !wifiManager.isWifiEnabled()) {
            return "";
        }
        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
        g.a("SimCollection", "getWifiIp() wi=" + connectionInfo);
        if (connectionInfo == null) {
            return "";
        }
        int ipAddress = connectionInfo.getIpAddress();
        g.a("SimCollection", "getWifiIp() ipAdd=" + ipAddress);
        if (ipAddress == 0) {
            return "";
        }
        String strA = a(ipAddress);
        g.a("SimCollection", "getWifiIp() ip=" + strA);
        return (strA == null || strA.startsWith(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT)) ? "" : strA;
    }

    @SuppressLint({"MissingPermission"})
    public static String b() {
        com.cmic.sso.sdk.a.b.C0103b c0103bB = com.cmic.sso.sdk.a.b.a().b();
        return c0103bB.a(c0103bB.f());
    }

    @SuppressLint({"HardwareIds"})
    public static String b(Context context) {
        try {
            if (Build.VERSION.SDK_INT < 23) {
                WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
                if (wifiManager == null) {
                    return "";
                }
                WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                String macAddress = connectionInfo.getMacAddress();
                return (connectionInfo == null || TextUtils.isEmpty(macAddress) || "02:00:00:00:00:00".equals(macAddress)) ? "" : macAddress;
            }
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    for (byte b2 : hardwareAddress) {
                        sb.append(String.format("%02X:", Byte.valueOf(b2)));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
            return "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @SuppressLint({"MissingPermission"})
    public static String c() {
        com.cmic.sso.sdk.a.b.C0103b c0103bB = com.cmic.sso.sdk.a.b.a().b();
        return c0103bB.a((c0103bB.f() + 1) % 2);
    }

    public static String c(Context context) {
        return Settings.Secure.getString(context.getContentResolver(), "android_id");
    }
}
