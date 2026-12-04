package com.ximalaya.ting.android.framework.g;

import android.os.Build;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class s {
    private static final String[] bwM = {"/su", "/su/bin/su", "/sbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/data/local/su", "/system/xbin/su", "/system/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/system/bin/cufsdosck", "/system/xbin/cufsdosck", "/system/bin/cufsmgr", "/system/xbin/cufsmgr", "/system/bin/cufaevdd", "/system/xbin/cufaevdd", "/system/bin/conbb", "/system/xbin/conbb"};

    public static boolean KD() {
        int i = 0;
        while (true) {
            String[] strArr = bwM;
            if (i >= strArr.length) {
                return Build.TAGS != null && Build.TAGS.contains("test-keys");
            }
            if (new File(strArr[i]).exists()) {
                return true;
            }
            i++;
        }
    }
}
