package com.ximalaya.ting.android.host.util;

/* JADX INFO: loaded from: classes.dex */
public class k {
    private static long aYT;
    private static long cmm;

    public static void log(String str) {
        if (aYT == 0) {
            cmm = System.currentTimeMillis();
        }
        com.ximalaya.ting.android.xmutil.d.log("LogToTimeUtil : " + str + "  time=" + (System.currentTimeMillis() - aYT) + "   total=" + (System.currentTimeMillis() - cmm));
        aYT = System.currentTimeMillis();
    }
}
