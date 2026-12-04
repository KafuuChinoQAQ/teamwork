package com.ximalaya.ting.android.host.util.b;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class c extends com.ximalaya.ting.android.opensdk.a.a {
    public static String cnA;
    public static boolean cnB;
    public static boolean cnC;
    public static String cnD;
    public static String cnE;
    public static String cnF;
    public static boolean cny;
    public static boolean cnz;
    public static final String[] cnw = {"yesterdaySchedules", "todaySchedules", "tomorrowSchedules"};
    public static boolean cnx = false;
    public static boolean bzr = false;

    static {
        cny = Build.VERSION.SDK_INT >= 12;
        cnz = true;
        cnA = "exit_app";
        cnB = true;
        cnC = false;
        cnD = "fra_className";
        cnE = "from_view";
        cnF = "fra_bundle";
    }
}
