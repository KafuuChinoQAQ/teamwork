package com.ximalaya.ting.android.host.util;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class q {
    public static boolean cmA = false;
    public static boolean cmB = false;
    public static String cmt = null;
    public static String cmu = null;
    public static boolean cmv = false;
    public static boolean cmw = false;
    public static boolean cmx = false;
    public static boolean cmy = false;
    public static boolean cmz = false;

    public static boolean jD(String str) {
        if (!cmA) {
            if (!TextUtils.isEmpty(str)) {
                cmt = str;
                cmu = str;
            }
            if (cmw && cmy && !cmz) {
                return false;
            }
        }
        return true;
    }

    public static void ZB() {
        cmA = true;
        cmt = null;
        if (cmw && cmy) {
            cmu = null;
        }
    }
}
