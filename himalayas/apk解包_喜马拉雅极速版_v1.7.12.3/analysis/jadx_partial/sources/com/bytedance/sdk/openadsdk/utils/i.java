package com.bytedance.sdk.openadsdk.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class i {
    public static String a() {
        String strA = a("wlan0");
        if (TextUtils.isEmpty(strA)) {
            strA = a("eth0");
        }
        return TextUtils.isEmpty(strA) ? "DU:MM:YA:DD:RE:SS" : strA;
    }

    @SuppressLint({"NewApi"})
    private static String a(String str) {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (str == null || networkInterface.getName().equalsIgnoreCase(str)) {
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
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String a(boolean z) {
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                for (InetAddress inetAddress : Collections.list(((NetworkInterface) it.next()).getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress()) {
                        boolean z2 = inetAddress instanceof Inet4Address;
                        String upperCase = inetAddress.getHostAddress().toUpperCase();
                        if (z) {
                            if (z2) {
                                return upperCase;
                            }
                        } else if (!z2) {
                            int iIndexOf = upperCase.indexOf(37);
                            return iIndexOf < 0 ? upperCase : upperCase.substring(0, iIndexOf);
                        }
                    }
                }
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean a(Context context) {
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean b(Context context) {
        try {
            return (context.getResources().getConfiguration().uiMode & 15) == 4;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int c(Context context) {
        if (b(context)) {
            return 3;
        }
        return a(context) ? 2 : 1;
    }

    public static JSONObject d(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("imei", com.bytedance.sdk.openadsdk.core.i.d(context));
            jSONObject.put("android_id", com.bytedance.sdk.openadsdk.core.i.c(context));
            jSONObject.put("uuid", com.bytedance.sdk.openadsdk.core.i.e(context));
            jSONObject.put("ssid", com.bytedance.sdk.openadsdk.core.i.g(context));
            jSONObject.put("wifi_mac", com.bytedance.sdk.openadsdk.core.i.h(context));
            jSONObject.put("imsi", com.bytedance.sdk.openadsdk.core.i.f(context));
            jSONObject.put("power_on_time", SystemClock.elapsedRealtime() + "");
            jSONObject.put("rom_version", ac.a());
            jSONObject.put("sys_compiling_time", com.bytedance.sdk.openadsdk.core.i.b(context));
            jSONObject.put("type", c(context));
            jSONObject.put(com.umeng.commonsdk.proguard.e.w, 1);
            jSONObject.put(com.umeng.commonsdk.proguard.e.x, Build.VERSION.RELEASE + "");
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put(com.umeng.commonsdk.proguard.e.M, Locale.getDefault().getLanguage());
            jSONObject.put("conn_type", w.b(context));
            jSONObject.put("mac", a());
            jSONObject.put("screen_width", ai.c(context));
            jSONObject.put("screen_height", ai.d(context));
            jSONObject.put("oaid", x.a());
            jSONObject.put("free_space", l.f2337a);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
