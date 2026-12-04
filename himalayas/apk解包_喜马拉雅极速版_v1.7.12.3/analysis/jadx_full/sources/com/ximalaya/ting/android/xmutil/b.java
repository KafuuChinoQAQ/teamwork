package com.ximalaya.ting.android.xmutil;

import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static String jO(String str) throws Exception {
        Class<?> cls = Class.forName("android.os.SystemProperties");
        return (String) cls.getMethod("get", String.class).invoke(cls, str);
    }

    private static boolean atl() throws Exception {
        return jO("ro.hardware").contains("goldfish") || (jO("ro.kernel.qemu").length() > 0) || jO("ro.product.model").equals("sdk");
    }

    private static boolean atm() throws Exception {
        return Build.FINGERPRINT.toLowerCase().contains("vbox") || Build.FINGERPRINT.toLowerCase().contains("test-keys") || Build.FINGERPRINT.equalsIgnoreCase("sdk") || Build.MODEL.contains("google_sdk") || Build.MODEL.contains("Emulator") || Build.MANUFACTURER.contains("Genymotion") || Build.PRODUCT.contains("google_sdk") || Build.HARDWARE.equalsIgnoreCase("goldfish") || Build.BRAND.equalsIgnoreCase("generic");
    }

    public static boolean atn() {
        try {
            return atl() || atm();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
