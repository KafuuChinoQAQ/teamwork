package com.ximalaya.ting.android.xmlog.manager;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.FileInputStream;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Util {
    static String TAG = Util.class.getCanonicalName();

    public static long getTotalSizeOfFilesInDir(File file) {
        if (file.isFile()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        long totalSizeOfFilesInDir = 0;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                totalSizeOfFilesInDir += getTotalSizeOfFilesInDir(file2);
            }
        }
        return totalSizeOfFilesInDir;
    }

    public static String getProcessName(Context context) {
        return getProcessNameInternal(context);
    }

    private static String getProcessNameInternal(Context context) throws Throwable {
        ActivityManager.RunningAppProcessInfo next;
        int i;
        int iMyPid = Process.myPid();
        if (context == null || iMyPid <= 0) {
            return "";
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        FileInputStream fileInputStream = null;
        if (activityManager != null) {
            try {
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
                if (runningAppProcesses != null) {
                    Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (next.pid != iMyPid);
                    if (next != null) {
                        return next.processName;
                    }
                }
            } catch (Exception e) {
                android.util.Log.e(TAG, "getProcessNameInternal exception:" + e.getMessage());
            }
        }
        byte[] bArr = new byte[TbsListener.ErrorCode.DOWNLOAD_INTERRUPT];
        try {
            try {
                try {
                    FileInputStream fileInputStream2 = new FileInputStream("/proc/" + iMyPid + "/cmdline");
                    try {
                        int i2 = fileInputStream2.read(bArr);
                        if (i2 > 0) {
                            while (i < i2) {
                                i = ((bArr[i] & 255) <= 128 && bArr[i] > 0) ? i + 1 : 0;
                                i2 = i;
                                break;
                            }
                            String str = new String(bArr, 0, i2);
                            try {
                                fileInputStream2.close();
                            } catch (Exception unused) {
                            }
                            return str;
                        }
                        fileInputStream2.close();
                    } catch (Exception e2) {
                        e = e2;
                        fileInputStream = fileInputStream2;
                        android.util.Log.e(TAG, "getProcessNameInternal exception:" + e.getMessage());
                        if (fileInputStream == null) {
                            return "";
                        }
                        fileInputStream.close();
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception unused3) {
                    return "";
                }
            } catch (Exception e3) {
                e = e3;
            }
            return "";
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
