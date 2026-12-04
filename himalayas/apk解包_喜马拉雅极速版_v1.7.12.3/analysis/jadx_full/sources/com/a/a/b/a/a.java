package com.a.a.b.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.commonsdk.proguard.ap;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.zip.DeflaterOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static Handler aDP = null;
    private static HandlerThread aUs = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f1029b = true;
    private static HandlerThread h;
    private static Handler j;
    private static Long aUo = 30L;
    private static Long aUp = 86400L;
    private static Long aUq = 1000L;
    private static Long aUr = 1800L;
    private static int g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final char[] f1028a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    static {
        HandlerThread handlerThread = new HandlerThread("HiAnalytics_messageThread");
        h = handlerThread;
        handlerThread.start();
        HandlerThread handlerThread2 = new HandlerThread("HiAnalytics_sessionThread");
        aUs = handlerThread2;
        handlerThread2.start();
    }

    public static Long Ab() {
        return aUo;
    }

    public static Long Ac() {
        return aUp;
    }

    public static Long Ad() {
        return aUr;
    }

    public static Handler Ae() {
        if (j == null) {
            Looper looper = h.getLooper();
            if (looper == null) {
                return null;
            }
            j = new Handler(looper);
        }
        return j;
    }

    public static Handler Af() {
        if (aDP == null) {
            Looper looper = aUs.getLooper();
            if (looper == null) {
                return null;
            }
            aDP = new Handler(looper);
        }
        return aDP;
    }

    public static long a(String str) {
        long time;
        try {
            Date date = new SimpleDateFormat("yyyyMMddHHmmss").parse(str);
            time = date != null ? date.getTime() : 0L;
        } catch (ParseException e) {
            e.toString();
        }
        return time / 1000;
    }

    public static String a(Context context) {
        Object obj;
        String string = "";
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            if (applicationInfo != null && (obj = applicationInfo.metaData.get("APPKEY")) != null) {
                string = obj.toString();
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return (string == null || string.trim().length() == 0) ? context.getPackageName() : string;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0040: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:29:0x0040 */
    public static byte[] a(byte[] bArr) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        DeflaterOutputStream deflaterOutputStream;
        DeflaterOutputStream deflaterOutputStream2;
        DeflaterOutputStream deflaterOutputStream3 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream);
                    try {
                        deflaterOutputStream.write(bArr);
                        deflaterOutputStream.close();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        try {
                            deflaterOutputStream.close();
                            byteArrayOutputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        return byteArray;
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        if (deflaterOutputStream != null) {
                            try {
                                deflaterOutputStream.close();
                                byteArrayOutputStream.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        return null;
                    }
                } catch (Exception e4) {
                    e = e4;
                    deflaterOutputStream = null;
                } catch (Throwable th) {
                    th = th;
                    if (deflaterOutputStream3 != null) {
                        try {
                            deflaterOutputStream3.close();
                            byteArrayOutputStream.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                deflaterOutputStream3 = deflaterOutputStream2;
            }
        } catch (Exception e6) {
            e = e6;
            byteArrayOutputStream = null;
            deflaterOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
    }

    public static String[] aK(Context context) {
        String[] strArr = {"Unknown", "Unknown"};
        if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
            strArr[0] = "Unknown";
            return strArr;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            strArr[0] = "Unknown";
            return strArr;
        }
        if (connectivityManager.getNetworkInfo(1).getState() == NetworkInfo.State.CONNECTED) {
            strArr[0] = "Wi-Fi";
            return strArr;
        }
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(0);
        if (networkInfo.getState() == NetworkInfo.State.CONNECTED) {
            strArr[0] = "2G/3G/4G";
            strArr[1] = networkInfo.getSubtypeName();
        }
        return strArr;
    }

    public static String b(Context context) {
        Object obj;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            return (applicationInfo == null || applicationInfo.metaData == null || (obj = applicationInfo.metaData.get("CHANNEL")) == null) ? "Unknown" : obj.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "Unknown";
        }
    }

    public static String b(String str) {
        return (str == null || str.equals("")) ? "000000000000000" : str;
    }

    public static String b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            sb.append(f1028a[(b2 & 240) >> 4]);
            sb.append(f1028a[b2 & ap.m]);
        }
        return sb.toString();
    }

    public static int d() {
        return g;
    }

    public static boolean d(Context context) {
        if (aUq.longValue() < 0) {
            return false;
        }
        String str = "hianalytics_state_" + context.getPackageName() + ".xml";
        File filesDir = context.getFilesDir();
        StringBuilder sb = new StringBuilder("../shared_prefs/");
        sb.append(str);
        return new File(filesDir, sb.toString()).length() > aUq.longValue();
    }

    public static String e(Context context) {
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName);
        } catch (PackageManager.NameNotFoundException unused) {
            return "unknown";
        }
    }

    public static boolean e() {
        return f1029b;
    }

    public static boolean f(Context context) {
        SharedPreferences sharedPreferencesC = c.C(context, "flag");
        String str = Build.DISPLAY;
        String string = sharedPreferencesC.getString("rom_version", "");
        return "".equals(string) || !string.equals(str);
    }

    public static void h() {
    }

    public static String i() {
        return "http://data.hicloud.com:8089/sdkv2";
    }
}
