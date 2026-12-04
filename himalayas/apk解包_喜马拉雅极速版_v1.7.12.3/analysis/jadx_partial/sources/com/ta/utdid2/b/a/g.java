package com.ta.utdid2.b.a;

import android.content.Context;
import android.telephony.TelephonyManager;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public static final String c() {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNanoTime = (int) System.nanoTime();
        int iNextInt = new Random().nextInt();
        int iNextInt2 = new Random().nextInt();
        byte[] bytes = e.getBytes(iCurrentTimeMillis);
        byte[] bytes2 = e.getBytes(iNanoTime);
        byte[] bytes3 = e.getBytes(iNextInt);
        byte[] bytes4 = e.getBytes(iNextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bytes, 0, bArr, 0, 4);
        System.arraycopy(bytes2, 0, bArr, 4, 4);
        System.arraycopy(bytes3, 0, bArr, 8, 4);
        System.arraycopy(bytes4, 0, bArr, 12, 4);
        return b.encodeToString(bArr, 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0011  */
    public static String a(Context context) {
        String deviceId;
        if (context != null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    deviceId = telephonyManager.getDeviceId();
                } else {
                    deviceId = null;
                }
            } catch (Exception unused) {
            }
        } else {
            deviceId = null;
        }
        return i.m8a(deviceId) ? c() : deviceId;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0011  */
    public static String b(Context context) {
        String subscriberId;
        if (context != null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    subscriberId = telephonyManager.getSubscriberId();
                } else {
                    subscriberId = null;
                }
            } catch (Exception unused) {
            }
        } else {
            subscriberId = null;
        }
        return i.m8a(subscriberId) ? c() : subscriberId;
    }
}
