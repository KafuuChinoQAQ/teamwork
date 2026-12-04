package com.ximalaya.ting.android.framework.c;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static boolean bsR = false;
    private static boolean bsS = false;
    private static boolean bsT = false;
    private static boolean bsU = false;
    private static boolean bsV = false;
    private static boolean bsW = false;
    private static boolean bsX = false;
    private static boolean bsY = false;
    private static boolean bsZ = false;
    private static boolean bta = false;

    public static boolean Jo() {
        if (bsV) {
            return bsW;
        }
        String systemProperty = getSystemProperty("ro.build.display.id", "");
        if (TextUtils.isEmpty(systemProperty)) {
            bsW = false;
        } else if (systemProperty.contains("Flyme") || systemProperty.toLowerCase().contains("flyme")) {
            bsW = true;
        } else {
            bsW = false;
        }
        bsV = true;
        return bsW;
    }

    public static boolean Jp() {
        if (bsX) {
            return bsY;
        }
        try {
            bsY = TextUtils.isEmpty(getSystemProperty("ro.miui.ui.version.code", "")) || TextUtils.isEmpty(getSystemProperty("ro.miui.ui.version.name", "")) || TextUtils.isEmpty(getSystemProperty("ro.miui.internal.storage", ""));
        } catch (Exception unused) {
            bsY = false;
        }
        return bsY;
    }

    public static boolean Jq() {
        if (bsZ) {
            return bta;
        }
        if (TextUtils.isEmpty(getSystemProperty("ro.build.version.opporom", ""))) {
            bta = false;
        } else {
            bta = true;
        }
        bsZ = true;
        return bta;
    }

    public static boolean Jr() {
        if (bsR) {
            return bsS;
        }
        if (TextUtils.isEmpty(getSystemProperty("ro.build.version.emui", ""))) {
            bsS = false;
        } else {
            bsS = true;
        }
        bsR = true;
        return bsS;
    }

    public static boolean Js() {
        if (bsT) {
            return bsU;
        }
        if (TextUtils.isEmpty(getSystemProperty("ro.vivo.os.version", ""))) {
            bsU = false;
        } else {
            bsU = true;
        }
        bsT = true;
        return bsU;
    }

    private static String getSystemProperty(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e) {
            com.ximalaya.ting.android.xmutil.d.e(e);
            return str2;
        }
    }
}
