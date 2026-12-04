package com.ximalaya.ting.android.xmutil;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private static int dbE;

    public static boolean ato() {
        int i = dbE;
        if (i != 0) {
            return i == 2;
        }
        try {
            if ("8".equals(a.getSystemProperty("ro.miui.ui.version.code", "7")) || "V10".equals(a.getSystemProperty("ro.miui.ui.version.name", ""))) {
                dbE = 2;
            } else {
                dbE = 1;
            }
        } catch (Exception e) {
            e.printStackTrace();
            dbE = 1;
        }
        return dbE == 2;
    }
}
