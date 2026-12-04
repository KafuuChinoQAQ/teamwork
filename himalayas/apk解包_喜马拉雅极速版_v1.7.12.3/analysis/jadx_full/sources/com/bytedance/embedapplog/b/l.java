package com.bytedance.embedapplog.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class l extends c {
    private final h aEb;
    private final Context e;

    l(Context context, h hVar) {
        super(true, false);
        this.e = context;
        this.aEb = hVar;
    }

    @Override // com.bytedance.embedapplog.b.c
    protected boolean q(JSONObject jSONObject) throws JSONException {
        String string;
        byte[] hardwareAddress;
        if (!this.aEb.R()) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                while (true) {
                    if (networkInterfaces == null || !networkInterfaces.hasMoreElements()) {
                        string = null;
                        break;
                    }
                    NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                    if ("wlan0".equals(networkInterfaceNextElement.getName()) && (hardwareAddress = networkInterfaceNextElement.getHardwareAddress()) != null && hardwareAddress.length > 0) {
                        StringBuilder sb = new StringBuilder();
                        for (byte b2 : hardwareAddress) {
                            sb.append(String.format("%02X:", Byte.valueOf(b2)));
                        }
                        if (sb.length() > 0) {
                            sb.deleteCharAt(sb.length() - 1);
                        }
                        string = sb.toString();
                        break;
                    }
                }
            } catch (SocketException e) {
                com.bytedance.embedapplog.util.h.a(e);
                string = null;
            }
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            try {
                WifiInfo connectionInfo = ((WifiManager) this.e.getSystemService("wifi")).getConnectionInfo();
                if (connectionInfo != null) {
                    string = connectionInfo.getMacAddress();
                }
            } catch (SecurityException e2) {
                com.bytedance.embedapplog.util.h.a(e2);
            }
        }
        SharedPreferences sharedPreferencesD = this.aEb.d();
        String string2 = sharedPreferencesD.getString("mac_addr", null);
        if (!TextUtils.isEmpty(string)) {
            if (TextUtils.equals(string2, string)) {
                sharedPreferencesD.edit().putString("mac_addr", string).apply();
            }
            jSONObject.put(com.umeng.commonsdk.proguard.e.z, string);
        } else if (!TextUtils.isEmpty(string2)) {
            jSONObject.put(com.umeng.commonsdk.proguard.e.z, string2);
        }
        return true;
    }
}
