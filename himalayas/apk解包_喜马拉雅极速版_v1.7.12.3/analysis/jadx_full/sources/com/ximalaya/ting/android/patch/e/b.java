package com.ximalaya.ting.android.patch.e;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static int cTy = 4;

    public static String apS() {
        return apU() + "/dog-portal/checkOld2/patchPlugin/" + System.currentTimeMillis();
    }

    public static String apT() {
        return aai() + "/nuwa-portal/collect/" + System.currentTimeMillis();
    }

    private static String apU() {
        int i = cTy;
        if (i == 1) {
            return "http://mobile.ximalaya.com";
        }
        if (i != 4) {
            return i != 6 ? "http://mobile.ximalaya.com" : "http://mobile.uat.ximalaya.com";
        }
        return "http://mobile.test.ximalaya.com";
    }

    public static String aai() {
        int i = cTy;
        if (i == 1) {
            return "http://mobile.ximalaya.com";
        }
        if (i != 4) {
            return i != 6 ? "http://mobile.ximalaya.com" : "http://mobile.uat.ximalaya.com";
        }
        return "http://mobile.test.ximalaya.com";
    }
}
