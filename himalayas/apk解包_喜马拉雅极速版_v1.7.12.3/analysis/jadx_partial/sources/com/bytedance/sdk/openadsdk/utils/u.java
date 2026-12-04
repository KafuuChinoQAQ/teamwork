package com.bytedance.sdk.openadsdk.utils;

import android.os.StatFs;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class u {
    public static long a(String str) {
        String str2;
        StringBuilder sb;
        long availableBlocks = 0;
        try {
            if (!TextUtils.isEmpty(str)) {
                StatFs statFs = new StatFs(str);
                availableBlocks = ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
            }
            str2 = "MemorySize";
            sb = new StringBuilder();
        } catch (Throwable unused) {
            str2 = "MemorySize";
            sb = new StringBuilder();
        }
        sb.append("getAvailableSize=");
        sb.append(availableBlocks);
        sb.append(", ");
        sb.append(String.valueOf(str));
        t.b(str2, sb.toString());
        return availableBlocks;
    }
}
