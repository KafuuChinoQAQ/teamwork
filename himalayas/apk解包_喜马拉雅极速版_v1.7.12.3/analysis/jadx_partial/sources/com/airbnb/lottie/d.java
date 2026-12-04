package com.airbnb.lottie;

import android.util.Log;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public static boolean atu = false;
    private static String[] atx;
    private static long[] aty;
    private static final Set<String> atv = new HashSet();
    private static boolean atw = false;
    private static int atz = 0;
    private static int atA = 0;

    public static void aq(String str) {
        if (atu) {
            Log.d("LOTTIE", str);
        }
    }

    public static void ar(String str) {
        if (atv.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str);
        atv.add(str);
    }

    public static void beginSection(String str) {
        if (atw) {
            int i = atz;
            if (i == 20) {
                atA++;
                return;
            }
            atx[i] = str;
            aty[i] = System.nanoTime();
            android.support.v4.os.b.beginSection(str);
            atz++;
        }
    }

    public static float as(String str) {
        int i = atA;
        if (i > 0) {
            atA = i - 1;
            return 0.0f;
        }
        if (!atw) {
            return 0.0f;
        }
        atz--;
        int i2 = atz;
        if (i2 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (!str.equals(atx[i2])) {
            throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + atx[atz] + ".");
        }
        android.support.v4.os.b.endSection();
        return (System.nanoTime() - aty[atz]) / 1000000.0f;
    }
}
