package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.nio.channels.FileLock;
import java.security.SecureRandom;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f1729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f1730b;
    private static String c;
    private static String d;
    private static String e;
    private static String f;
    private static String g;
    private static String h;
    private static String i;
    private static String j;
    private static boolean k;

    private static Context k(Context context) {
        return context == null ? n.a() : context;
    }

    public static String a(Context context) {
        if (TextUtils.isEmpty(f1729a) && !k) {
            synchronized (i.class) {
                if (!k) {
                    l(context);
                }
            }
        }
        try {
            if (TextUtils.isEmpty(f1729a) && com.bytedance.sdk.openadsdk.multipro.b.b()) {
                f1729a = d.a(k(context)).b("did", (String) null);
            }
        } catch (Exception unused) {
        }
        return f1729a;
    }

    public static String b(Context context) {
        if (h == null && !k) {
            synchronized (i.class) {
                if (!k) {
                    l(context);
                }
            }
        }
        return h;
    }

    public static String c(Context context) {
        if (TextUtils.isEmpty(f1730b) && !k) {
            synchronized (i.class) {
                if (!k) {
                    l(context);
                }
            }
        }
        return f1730b;
    }

    public static String d(Context context) {
        TTCustomController tTCustomControllerC = h.b().c();
        if (tTCustomControllerC != null && !tTCustomControllerC.isCanUsePhoneState()) {
            return tTCustomControllerC.getDevImei();
        }
        if (TextUtils.isEmpty(c) && !k) {
            synchronized (i.class) {
                if (!k) {
                    l(context);
                }
            }
        }
        return c;
    }

    public static String e(Context context) {
        if (TextUtils.isEmpty(i) && !k) {
            synchronized (i.class) {
                if (!k) {
                    l(context);
                }
            }
        }
        return i;
    }

    public static String f(Context context) {
        TTCustomController tTCustomControllerC = h.b().c();
        if (tTCustomControllerC != null && !tTCustomControllerC.isCanUsePhoneState()) {
            return null;
        }
        if (TextUtils.isEmpty(f) && !k) {
            synchronized (i.class) {
                if (!k) {
                    l(context);
                }
            }
        }
        return f;
    }

    public static String g(Context context) {
        TTCustomController tTCustomControllerC = h.b().c();
        if (tTCustomControllerC != null && !tTCustomControllerC.isCanUseWifiState()) {
            return null;
        }
        if (TextUtils.isEmpty(d) && !k) {
            synchronized (i.class) {
                if (!k) {
                    l(context);
                }
            }
        }
        return d;
    }

    public static String h(Context context) {
        TTCustomController tTCustomControllerC = h.b().c();
        if (tTCustomControllerC != null && !tTCustomControllerC.isCanUseWifiState()) {
            return null;
        }
        if (TextUtils.isEmpty(e) && !k) {
            synchronized (i.class) {
                if (!k) {
                    l(context);
                }
            }
        }
        return e;
    }

    public static String i(Context context) {
        TTCustomController tTCustomControllerC;
        if (Build.VERSION.SDK_INT >= 28 && (tTCustomControllerC = h.b().c()) != null && !tTCustomControllerC.isCanUsePhoneState()) {
            return null;
        }
        if (TextUtils.isEmpty(j) && !k) {
            synchronized (i.class) {
                if (!k) {
                    l(context);
                }
            }
        }
        return j;
    }

    public static void a(Context context, String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(f1729a)) {
            d.a(context).a("did", str);
            f1729a = str;
        }
        if (TextUtils.isEmpty(f1729a)) {
            return;
        }
        r.b(f1729a).a(f1729a);
    }

    @SuppressLint({"HardwareIds"})
    private static void l(Context context) {
        Context contextK;
        if (k || (contextK = k(context)) == null) {
            return;
        }
        try {
            m(contextK);
        } catch (Exception unused) {
        }
        try {
            TTCustomController tTCustomControllerC = h.b().c();
            if (tTCustomControllerC != null && tTCustomControllerC.isCanUseWifiState() && tTCustomControllerC.isCanUseLocation()) {
                try {
                    WifiManager wifiManager = (WifiManager) contextK.getSystemService("wifi");
                    WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                    if (connectionInfo != null) {
                        d = connectionInfo.getSSID();
                    }
                    e = a(wifiManager);
                } catch (Throwable unused2) {
                }
            }
            if (Build.VERSION.SDK_INT >= 28) {
                j = Build.getSerial();
            } else {
                j = Build.SERIAL;
            }
        } catch (Exception unused3) {
        }
        f1730b = a(contextK, true);
        f1729a = d.a(contextK).b("did", (String) null);
        g = a();
        h = String.valueOf(Build.TIME);
        i = d.a(contextK).b("uuid", (String) null);
        k = true;
    }

    public static String a(WifiManager wifiManager) {
        String str = "02:00:00:00:00:00";
        if (wifiManager == null) {
            return "02:00:00:00:00:00";
        }
        try {
            List<ScanResult> scanResults = wifiManager.getScanResults();
            WifiInfo connectionInfo = wifiManager.getConnectionInfo();
            if (scanResults != null && connectionInfo != null && connectionInfo.getBSSID() != null) {
                for (int i2 = 0; i2 < scanResults.size(); i2++) {
                    ScanResult scanResult = scanResults.get(i2);
                    if (connectionInfo.getBSSID().equals(scanResult.BSSID)) {
                        str = scanResult.BSSID;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return str;
    }

    public static void j(Context context) {
        Context contextK;
        if (TextUtils.isEmpty(c) && (contextK = k(context)) != null) {
            try {
                m(contextK);
            } catch (Exception unused) {
            }
        }
    }

    @SuppressLint({"HardwareIds"})
    private static void m(Context context) {
        TelephonyManager telephonyManager;
        TTCustomController tTCustomControllerC = h.b().c();
        if ((tTCustomControllerC == null || tTCustomControllerC.isCanUsePhoneState()) && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            c = telephonyManager.getDeviceId();
            f = telephonyManager.getSubscriberId();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a A[Catch: Exception -> 0x008f, all -> 0x0091, TryCatch #0 {Exception -> 0x008f, blocks: (B:14:0x001c, B:16:0x0024, B:18:0x002a, B:20:0x003a, B:22:0x0055, B:23:0x005a, B:25:0x0061, B:27:0x0068, B:28:0x0070, B:30:0x0079, B:34:0x0087), top: B:44:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:20:0x003a A[Catch: Exception -> 0x008f, all -> 0x0091, TryCatch #0 {Exception -> 0x008f, blocks: (B:14:0x001c, B:16:0x0024, B:18:0x002a, B:20:0x003a, B:22:0x0055, B:23:0x005a, B:25:0x0061, B:27:0x0068, B:28:0x0070, B:30:0x0079, B:34:0x0087), top: B:44:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0055 A[Catch: Exception -> 0x008f, all -> 0x0091, TryCatch #0 {Exception -> 0x008f, blocks: (B:14:0x001c, B:16:0x0024, B:18:0x002a, B:20:0x003a, B:22:0x0055, B:23:0x005a, B:25:0x0061, B:27:0x0068, B:28:0x0070, B:30:0x0079, B:34:0x0087), top: B:44:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061 A[Catch: Exception -> 0x008f, all -> 0x0091, TryCatch #0 {Exception -> 0x008f, blocks: (B:14:0x001c, B:16:0x0024, B:18:0x002a, B:20:0x003a, B:22:0x0055, B:23:0x005a, B:25:0x0061, B:27:0x0068, B:28:0x0070, B:30:0x0079, B:34:0x0087), top: B:44:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0068 A[Catch: Exception -> 0x008f, all -> 0x0091, LOOP:0: B:26:0x0066->B:27:0x0068, LOOP_END, TryCatch #0 {Exception -> 0x008f, blocks: (B:14:0x001c, B:16:0x0024, B:18:0x002a, B:20:0x003a, B:22:0x0055, B:23:0x005a, B:25:0x0061, B:27:0x0068, B:28:0x0070, B:30:0x0079, B:34:0x0087), top: B:44:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0079 A[Catch: Exception -> 0x008f, all -> 0x0091, TryCatch #0 {Exception -> 0x008f, blocks: (B:14:0x001c, B:16:0x0024, B:18:0x002a, B:20:0x003a, B:22:0x0055, B:23:0x005a, B:25:0x0061, B:27:0x0068, B:28:0x0070, B:30:0x0079, B:34:0x0087), top: B:44:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0085  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @SuppressLint({"TrulyRandom", "HardwareIds"})
    private static synchronized String a(Context context, boolean z) {
        String string;
        d dVarA;
        String strB;
        String string2;
        int length;
        String strA;
        StringBuilder sb;
        Context contextK = k(context);
        if (contextK == null) {
            return null;
        }
        try {
            string = Settings.Secure.getString(contextK.getContentResolver(), "android_id");
        } catch (Exception unused) {
            string = null;
        }
        if (string != null) {
            try {
                if (string.equals("9774d56d682e549c") || string.length() < 13) {
                    dVarA = d.a(contextK);
                    strB = dVarA.b("openudid", (String) null);
                    if (a(strB)) {
                        string = strB;
                    } else {
                        string2 = new BigInteger(64, new SecureRandom()).toString(16);
                        if (string2.charAt(0) == '-') {
                            string2 = string2.substring(1);
                        }
                        length = 13 - string2.length();
                        if (length > 0) {
                            sb = new StringBuilder();
                            while (length > 0) {
                                sb.append('F');
                                length--;
                            }
                            sb.append(string2);
                            string2 = sb.toString();
                        }
                        if (z) {
                            strA = a("openudid.dat", string2);
                            if (a(strA)) {
                                strA = string2;
                            }
                        } else {
                            strA = string2;
                        }
                        dVarA.a("openudid", strA);
                        string = strA;
                    }
                }
            } catch (Exception unused2) {
            }
        } else {
            dVarA = d.a(contextK);
            strB = dVarA.b("openudid", (String) null);
            if (a(strB)) {
                string2 = new BigInteger(64, new SecureRandom()).toString(16);
                if (string2.charAt(0) == '-') {
                    string2 = string2.substring(1);
                }
                length = 13 - string2.length();
                if (length > 0) {
                    sb = new StringBuilder();
                    while (length > 0) {
                        sb.append('F');
                        length--;
                    }
                    sb.append(string2);
                    string2 = sb.toString();
                }
                if (z) {
                    strA = a("openudid.dat", string2);
                    if (a(strA)) {
                        strA = string2;
                    }
                } else {
                    strA = string2;
                }
                dVarA.a("openudid", strA);
                string = strA;
            } else {
                string = strB;
            }
        }
        return string;
    }

    private static String a(String str, String str2) throws Throwable {
        Throwable th;
        RandomAccessFile randomAccessFile;
        byte[] bArr;
        int i2;
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            return str2;
        }
        String str3 = Environment.getExternalStorageDirectory().getPath() + "/Android/data/com.snssdk.api/cache";
        String str4 = str3 + "/" + str;
        FileLock fileLockLock = null;
        try {
            File file = new File(str3);
            if (!file.exists() && !file.mkdirs()) {
                return str2;
            }
            File file2 = new File(str4);
            randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                fileLockLock = randomAccessFile.getChannel().lock();
                if (file2.isFile() && (i2 = randomAccessFile.read((bArr = new byte[129]), 0, 129)) > 0 && i2 < 129) {
                    String str5 = new String(bArr, 0, i2, "UTF-8");
                    if (a(str5)) {
                        if (fileLockLock != null) {
                            try {
                                fileLockLock.release();
                            } catch (Exception unused) {
                            }
                        }
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused2) {
                        }
                        return str5;
                    }
                }
                byte[] bytes = str2.getBytes("UTF-8");
                randomAccessFile.setLength(0L);
                randomAccessFile.write(bytes);
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (Exception unused3) {
                    }
                }
                try {
                    randomAccessFile.close();
                } catch (Exception unused4) {
                }
                return str2;
            } catch (Exception unused5) {
            } catch (Throwable th2) {
                th = th2;
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (Exception unused6) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (Exception unused7) {
                    throw th;
                }
            }
        } catch (Exception unused8) {
            randomAccessFile = null;
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
        }
        if (fileLockLock != null) {
            try {
                fileLockLock.release();
            } catch (Exception unused9) {
            }
        }
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Exception unused10) {
            }
        }
        return str2;
    }

    private static boolean a(String str) {
        int length;
        if (str == null || (length = str.length()) < 13 || length > 128) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if ((cCharAt < '0' || cCharAt > '9') && ((cCharAt < 'a' || cCharAt > 'f') && ((cCharAt < 'A' || cCharAt > 'F') && cCharAt != '-'))) {
                return false;
            }
        }
        return true;
    }

    private static String a() {
        StringBuilder sb = new StringBuilder();
        try {
            if (ac.e()) {
                sb.append("MIUI-");
            } else if (ac.b()) {
                sb.append("FLYME-");
            } else {
                String strN = ac.n();
                if (ac.a(strN)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(strN)) {
                    sb.append(strN);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Exception unused) {
        }
        return sb.toString();
    }
}
