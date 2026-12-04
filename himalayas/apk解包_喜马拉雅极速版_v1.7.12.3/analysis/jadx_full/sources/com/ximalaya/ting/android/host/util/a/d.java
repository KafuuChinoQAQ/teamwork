package com.ximalaya.ting.android.host.util.a;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.StatFs;
import android.text.TextUtils;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private static DecimalFormat cmT = new DecimalFormat("#0");
    private static DecimalFormat cmU = new DecimalFormat("#0.#");

    public static long jF(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            StatFs statFs = new StatFs(str);
            return c(statFs) * a(statFs);
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public static long jG(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            StatFs statFs = new StatFs(str);
            return b(statFs) * a(statFs);
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    @SuppressLint({"NewApi"})
    private static long a(StatFs statFs) {
        if (Build.VERSION.SDK_INT < 18) {
            return statFs.getBlockSize();
        }
        return statFs.getBlockSizeLong();
    }

    @SuppressLint({"NewApi"})
    private static long b(StatFs statFs) {
        if (Build.VERSION.SDK_INT < 18) {
            return statFs.getBlockCount();
        }
        return statFs.getBlockCountLong();
    }

    @SuppressLint({"NewApi"})
    private static long c(StatFs statFs) {
        if (Build.VERSION.SDK_INT < 18) {
            return statFs.getAvailableBlocks();
        }
        return statFs.getAvailableBlocksLong();
    }
}
