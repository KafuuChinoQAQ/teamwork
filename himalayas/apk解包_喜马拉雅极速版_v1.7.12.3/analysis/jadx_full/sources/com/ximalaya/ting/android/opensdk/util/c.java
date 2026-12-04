package com.ximalaya.ting.android.opensdk.util;

import android.app.ActivityManager;
import android.content.Context;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static String cRU;
    static final Object[] bvo = new Object[0];
    static final Class<?>[] bvp = new Class[0];
    private static char cRV = 0;

    public static int lE(String str) throws IllegalArgumentException {
        if (TextUtils.isEmpty(str) || !str.contains(Constants.ACCEPT_TIME_SEPARATOR_SERVER) || !str.contains(Constants.COLON_SEPARATOR)) {
            if (!com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                return -2;
            }
            throw new IllegalArgumentException("Illegal Argument arg:" + str);
        }
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        boolean z = strArrSplit[0].split(Constants.COLON_SEPARATOR).length == 2;
        boolean z2 = strArrSplit[0].split(Constants.COLON_SEPARATOR).length == 3;
        boolean z3 = strArrSplit[0].split(Constants.COLON_SEPARATOR).length == 5;
        SimpleDateFormat simpleDateFormat = null;
        if (z2) {
            simpleDateFormat = new SimpleDateFormat("dd:HH:mm", Locale.getDefault());
        } else if (z3) {
            simpleDateFormat = new SimpleDateFormat("yy:MM:dd:HH:mm", Locale.getDefault());
        } else if (z) {
            simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
        }
        if (simpleDateFormat == null) {
            return -2;
        }
        try {
            long time = simpleDateFormat.parse(simpleDateFormat.format(new Date(System.currentTimeMillis()))).getTime();
            long time2 = simpleDateFormat.parse(strArrSplit[0]).getTime();
            if (strArrSplit[1].contains("00:00") && z2) {
                strArrSplit[1] = strArrSplit[1].split(Constants.COLON_SEPARATOR)[0] + ":23:59";
            } else if (strArrSplit[1].contains("00:00") && z3) {
                strArrSplit[1] = strArrSplit[1].split(Constants.COLON_SEPARATOR)[0] + Constants.COLON_SEPARATOR + strArrSplit[1].split(Constants.COLON_SEPARATOR)[1] + Constants.COLON_SEPARATOR + strArrSplit[1].split(Constants.COLON_SEPARATOR)[2] + ":23:59";
            } else if (strArrSplit[1].contains("00:00") && z) {
                strArrSplit[1] = "23:59";
            }
            long time3 = simpleDateFormat.parse(strArrSplit[1]).getTime();
            if (time >= time3) {
                return -1;
            }
            return (time < time2 || time >= time3) ? 1 : 0;
        } catch (ParseException e) {
            e.printStackTrace();
            if (!com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                return -2;
            }
            throw new IllegalArgumentException("Illegal Argument arg:" + str);
        }
    }

    public static String[] apy() {
        String[] strArr = new String[3];
        TimeZone.setDefault(TimeZone.getTimeZone("GMT+8"));
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yy:MM:dd");
        int i = -1;
        for (int i2 = 0; i2 < 3; i2++) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(5, i);
            strArr[i2] = simpleDateFormat.format(calendar.getTime());
            i++;
        }
        return strArr;
    }

    public static String fj(Context context) {
        if (context == null) {
            return "";
        }
        if (!TextUtils.isEmpty(cRU)) {
            return cRU;
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = null;
        try {
            runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    cRU = runningAppProcessInfo.processName;
                    break;
                }
            }
        }
        if (TextUtils.isEmpty(cRU)) {
            cRU = getProcessName();
        }
        if (TextUtils.isEmpty(cRU)) {
            cRU = context.getPackageName();
        }
        return cRU;
    }

    private static String getProcessName() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File("/proc/" + Process.myPid() + "/cmdline")));
            String strTrim = bufferedReader.readLine().trim();
            bufferedReader.close();
            return strTrim;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    static Class<?>[] a(Class<?>[] clsArr) {
        return (clsArr == null || clsArr.length == 0) ? bvp : clsArr;
    }

    static Object[] n(Object[] objArr) {
        return (objArr == null || objArr.length == 0) ? bvo : objArr;
    }

    public static boolean isMainProcess(Context context) {
        String strFj = fj(context);
        return !TextUtils.isEmpty(strFj) && strFj.equals(context.getPackageName());
    }

    public static boolean aI(Context context, String str) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        try {
            runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        } catch (Exception e) {
            e.printStackTrace();
            runningAppProcesses = null;
        }
        if (runningAppProcesses == null) {
            return false;
        }
        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
        while (it.hasNext()) {
            if (it.next().processName.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean fk(Context context) {
        String strFj = fj(context);
        return !TextUtils.isEmpty(strFj) && strFj.contains("player");
    }

    public static String chooseEnvironmentUrl(String str) {
        String host;
        if (1 == com.ximalaya.ting.android.opensdk.a.a.environmentId || TextUtils.isEmpty(str)) {
            return str;
        }
        String[] strArrSplit = null;
        try {
            host = Uri.parse(str).getHost();
            try {
                strArrSplit = host.split("\\.");
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e = e2;
            host = null;
        }
        if (strArrSplit != null) {
            if (strArrSplit.length == 2) {
                return str.replaceFirst(host, getCurrEnvironName() + "." + host);
            }
            if (strArrSplit.length >= 3) {
                String str2 = strArrSplit[strArrSplit.length - 2];
                return str.replaceFirst(host, host.replace(str2, getCurrEnvironName() + "." + str2));
            }
        }
        return str;
    }

    public static String chooseEnvironmentUrl(String str, String str2, String str3) {
        if (1 == com.ximalaya.ting.android.opensdk.a.a.environmentId) {
            return str;
        }
        if (4 == com.ximalaya.ting.android.opensdk.a.a.environmentId) {
            return str2;
        }
        return 6 == com.ximalaya.ting.android.opensdk.a.a.environmentId ? str3 : str;
    }

    public static String getCurrEnvironName() {
        if (1 == com.ximalaya.ting.android.opensdk.a.a.environmentId) {
            return "";
        }
        if (4 == com.ximalaya.ting.android.opensdk.a.a.environmentId) {
            return "test";
        }
        return 6 == com.ximalaya.ting.android.opensdk.a.a.environmentId ? "uat" : "";
    }

    public static boolean apz() throws Throwable {
        String str;
        int i;
        char c = cRV;
        if (c != 0) {
            return c == 1;
        }
        BufferedReader bufferedReader = null;
        String line = null;
        bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ro.miui.ui.version.name").getInputStream()), WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
                try {
                    line = bufferedReader2.readLine();
                    bufferedReader2.close();
                    try {
                        bufferedReader2.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                } catch (IOException e2) {
                    e = e2;
                    str = line;
                    bufferedReader = bufferedReader2;
                    e.printStackTrace();
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    line = str;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e5) {
                e = e5;
                str = null;
            }
            if (!TextUtils.isEmpty(line) && line.length() > 1) {
                try {
                    i = Integer.parseInt(line.substring(1));
                } catch (NumberFormatException e6) {
                    e6.printStackTrace();
                    i = 0;
                }
                if (i >= 10) {
                    cRV = (char) 1;
                    return true;
                }
            }
            cRV = (char) 2;
            return false;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean fl(Context context) {
        ActivityManager activityManager;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null || runningAppProcesses.isEmpty()) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.processName.equals(context.getPackageName()) && runningAppProcessInfo.importance == 100) {
                return true;
            }
        }
        return false;
    }
}
