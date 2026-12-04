package com.ximalaya.ting.android.xmutil;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class BaseDeviceUtil {
    private static String mCachedMacAddress;
    private static String mChannelInApk;
    private static c mChannelProvider;

    public static String generateUUID(Context context) {
        if (b.atn()) {
            return UUID.randomUUID().toString();
        }
        UUID uuidNameUUIDFromBytes = null;
        if (context != null) {
            try {
                String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                if (!TextUtils.isEmpty(string) && !"9774d56d682e549c".equals(string) && !"a5f5faddde9e9f02".equals(string) && !"8e17f7422b35fbea".equals(string) && !"780e2c5023c135b5".equals(string)) {
                    uuidNameUUIDFromBytes = UUID.nameUUIDFromBytes(string.getBytes("UTF-8"));
                } else if (context.checkPermission("Manifest.permission.READ_PHONE_STATE", Process.myPid(), Process.myUid()) == 0) {
                    String deviceId = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
                    if (!TextUtils.isEmpty(deviceId)) {
                        uuidNameUUIDFromBytes = UUID.nameUUIDFromBytes(deviceId.getBytes("UTF-8"));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (uuidNameUUIDFromBytes == null) {
            uuidNameUUIDFromBytes = UUID.randomUUID();
        }
        return uuidNameUUIDFromBytes.toString();
    }

    public static String getLocalMacAddress(Context context) {
        if (!TextUtils.isEmpty(mCachedMacAddress)) {
            return mCachedMacAddress;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (f.fO(context)) {
                mCachedMacAddress = getLocalMacAddressOnM();
            }
        } else {
            mCachedMacAddress = getLocalMacAddressOnLessM(context);
        }
        return mCachedMacAddress;
    }

    private static String getLocalMacAddressOnLessM(Context context) {
        WifiManager wifiManager;
        if (context == null || (wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi")) == null) {
            return "";
        }
        WifiInfo connectionInfo = null;
        try {
            connectionInfo = wifiManager.getConnectionInfo();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return connectionInfo == null ? "" : connectionInfo.getMacAddress();
    }

    private static String getLocalMacAddressOnM() {
        Enumeration<NetworkInterface> networkInterfaces;
        String str = null;
        try {
            networkInterfaces = NetworkInterface.getNetworkInterfaces();
        } catch (SocketException e) {
            e.printStackTrace();
            networkInterfaces = null;
        }
        if (networkInterfaces == null) {
            return "";
        }
        while (networkInterfaces.hasMoreElements()) {
            NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
            if (networkInterfaceNextElement != null) {
                byte[] hardwareAddress = new byte[0];
                try {
                    hardwareAddress = networkInterfaceNextElement.getHardwareAddress();
                } catch (SocketException e2) {
                    e2.printStackTrace();
                }
                if (hardwareAddress != null && hardwareAddress.length != 0) {
                    StringBuilder sb = new StringBuilder();
                    for (byte b2 : hardwareAddress) {
                        sb.append(String.format("%02X:", Byte.valueOf(b2)));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    String string = sb.toString();
                    if ("wlan0".equals(networkInterfaceNextElement.getName())) {
                        str = string;
                    }
                }
            }
        }
        return str;
    }

    public static String getChannelInApk(Context context) {
        c cVar;
        if (TextUtils.isEmpty(mChannelInApk) && (cVar = mChannelProvider) != null) {
            mChannelInApk = cVar.LD();
        }
        if (mChannelInApk == null) {
            mChannelInApk = "default";
        }
        return mChannelInApk;
    }

    public static void setChannelInApk(String str) {
        mChannelInApk = str;
    }

    public static void setChannelProvider(c cVar) {
        mChannelProvider = cVar;
    }
}
