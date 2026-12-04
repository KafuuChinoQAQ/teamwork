package com.ximalaya.ting.android.host.manager.ad;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import com.xiaomi.clientreport.data.Config;
import com.ximalaya.ting.android.xmutil.d;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static long cks;
    private static int ckt;
    private static long cku;
    private static int ckv;
    private static a ckw;
    private static final FileFilter ckx = new FileFilter() { // from class: com.ximalaya.ting.android.host.manager.ad.b.1
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches("cpu[0-9]", file.getName());
        }
    };

    public enum a {
        BEST(5),
        HIGH(4),
        MIDDLE(3),
        LOW(2),
        BAD(1),
        UN_KNOW(-1);

        int value;

        a(int i) {
            this.value = i;
        }
    }

    public static long dR(Context context) {
        long j = cks;
        if (0 != j) {
            return j;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Build.VERSION.SDK_INT < 16) {
            return 0L;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        activityManager.getMemoryInfo(memoryInfo);
        cks = memoryInfo.totalMem;
        cku = memoryInfo.threshold;
        long jMaxMemory = Runtime.getRuntime().maxMemory();
        if (jMaxMemory == Long.MAX_VALUE) {
            ckv = activityManager.getMemoryClass();
        } else {
            ckv = (int) (jMaxMemory / Config.DEFAULT_MAX_FILE_LENGTH);
        }
        d.i("DeviceLevel", "getTotalMemory cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + ", total_mem:" + cks + ", LowMemoryThresold:" + cku + ", Memory Class:" + ckv);
        return cks;
    }

    public static int YJ() throws Throwable {
        int iJt;
        if (Build.VERSION.SDK_INT <= 10) {
            return 1;
        }
        int i = ckt;
        if (i != 0) {
            return i;
        }
        try {
            iJt = jt("/sys/devices/system/cpu/possible");
            if (iJt == 0) {
                iJt = jt("/sys/devices/system/cpu/present");
            }
            if (iJt == 0) {
                iJt = js("/sys/devices/system/cpu/");
            }
        } catch (Exception unused) {
            iJt = 0;
        }
        if (iJt == 0) {
            iJt = 1;
        }
        ckt = iJt;
        return iJt;
    }

    private static int js(String str) {
        File[] fileArrListFiles = new File(str).listFiles(ckx);
        if (fileArrListFiles == null) {
            return 0;
        }
        return fileArrListFiles.length;
    }

    private static int jt(String str) throws Throwable {
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream2, "UTF-8"));
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    if (line != null && line.matches("0-[\\d]+$")) {
                        int i = Integer.parseInt(line.substring(2)) + 1;
                        try {
                            fileInputStream2.close();
                        } catch (IOException e) {
                            d.i("DeviceLevel", "[getCoresFromFile] error! " + e.toString());
                        }
                        return i;
                    }
                    try {
                        fileInputStream2.close();
                    } catch (IOException e2) {
                        d.i("DeviceLevel", "[getCoresFromFile] error! " + e2.toString());
                    }
                    return 0;
                } catch (IOException e3) {
                    e = e3;
                    fileInputStream = fileInputStream2;
                    d.i("DeviceLevel", "[getCoresFromFile] error! " + e.toString());
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e4) {
                            d.i("DeviceLevel", "[getCoresFromFile] error! " + e4.toString());
                        }
                    }
                    return 0;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e5) {
                            d.i("DeviceLevel", "[getCoresFromFile] error! " + e5.toString());
                        }
                    }
                    throw th;
                }
            } catch (IOException e6) {
                e = e6;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
