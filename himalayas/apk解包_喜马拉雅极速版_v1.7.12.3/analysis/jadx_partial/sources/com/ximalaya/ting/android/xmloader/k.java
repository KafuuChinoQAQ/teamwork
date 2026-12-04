package com.ximalaya.ting.android.xmloader;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class k {
    private static final String TAG = "k";
    private static final boolean cSJ = lO(System.getProperty("java.vm.version"));
    private static String processName;

    public static boolean lS(String str) {
        String[] strArrSplit;
        try {
            if (!TextUtils.isEmpty(str) && (strArrSplit = str.split("\\.")) != null && strArrSplit.length == 2) {
                Integer.parseInt(strArrSplit[0]);
                Integer.parseInt(strArrSplit[1]);
                return true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    public static int aS(String str, String str2) {
        if (!lS(str) || !lS(str2)) {
            return 2;
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        if (Integer.parseInt(strArrSplit[0]) < Integer.parseInt(strArrSplit2[0])) {
            return 2;
        }
        if (Integer.parseInt(strArrSplit[0]) == Integer.parseInt(strArrSplit2[0])) {
            return Integer.parseInt(strArrSplit[1]) < Integer.parseInt(strArrSplit2[1]) ? 1 : 3;
        }
        return Integer.parseInt(strArrSplit[0]) > Integer.parseInt(strArrSplit2[0]) ? 3 : 3;
    }

    public static String getProcessName(Context context) {
        String str = processName;
        if (str != null) {
            return str;
        }
        processName = getProcessNameInternal(context);
        return processName;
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
                Log.e(TAG, "getProcessNameInternal exception:" + e.getMessage());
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
                        Log.e(TAG, "getProcessNameInternal exception:" + e.getMessage());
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

    private static boolean lO(String str) {
        if (str == null) {
            return false;
        }
        Matcher matcher = Pattern.compile("(\\d+)\\.(\\d+)(\\.\\d+)?").matcher(str);
        if (!matcher.matches()) {
            return false;
        }
        try {
            int i = Integer.parseInt(matcher.group(1));
            return i > 2 || (i == 2 && Integer.parseInt(matcher.group(2)) >= 1);
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean arT() {
        return cSJ || Build.VERSION.SDK_INT >= 21;
    }

    public static boolean mD(String str) {
        String str2 = Build.FINGERPRINT;
        if (str == null || str.equals("") || str2 == null || str2.equals("")) {
            Log.d(TAG, "fingerprint empty:" + str + ",current:" + str2);
            return false;
        }
        if (str.equals(str2)) {
            Log.d(TAG, "same fingerprint:" + str2);
            return false;
        }
        Log.d(TAG, "system OTA,fingerprint not equal:" + str + Constants.ACCEPT_TIME_SEPARATOR_SP + str2);
        return true;
    }

    public static boolean arU() {
        return Build.VERSION.SDK_INT > 25;
    }

    public static boolean fz(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String packageName = applicationInfo != null ? applicationInfo.processName : null;
        if (mE(packageName)) {
            packageName = context.getPackageName();
        }
        String processName2 = getProcessName(context);
        if (processName2 == null || processName2.length() == 0) {
            processName2 = "";
        }
        return packageName.equals(processName2);
    }

    public static boolean mE(String str) {
        return str == null || str.length() <= 0;
    }

    public static void fu(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.uid == Process.myUid() && runningAppProcessInfo.pid != Process.myPid()) {
                Process.killProcess(runningAppProcessInfo.pid);
            }
        }
    }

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

    public static long N(File file) {
        long length = 0;
        if (file == null || !file.exists() || file.isFile()) {
            return 0L;
        }
        for (File file2 : file.listFiles()) {
            if (file2.isFile()) {
                length += file2.length();
            }
        }
        return length;
    }
}
