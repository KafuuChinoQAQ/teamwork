package com.xiaomi.push;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f4767a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static volatile boolean f606a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f4768b = "";
    private static String c;
    private static String d;
    private static String e;

    @TargetApi(17)
    public static int a() {
        Object objA;
        if (Build.VERSION.SDK_INT >= 17 && (objA = at.a("android.os.UserHandle", "myUserId", new Object[0])) != null) {
            return ((Integer) Integer.class.cast(objA)).intValue();
        }
        return -1;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m416a() {
        if (Build.VERSION.SDK_INT > 8 && Build.VERSION.SDK_INT < 26) {
            return Build.SERIAL;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return (String) at.a("android.os.Build", "getSerial", (Object[]) null);
        }
        return null;
    }

    public static String a(Context context) {
        return "a-" + ay.b(((String) null) + e(context) + ((String) null));
    }

    public static String a(Context context, boolean z) {
        if (c == null) {
            String strF = "";
            if (!l.d()) {
                strF = z ? f(context) : o(context);
            }
            String strE = e(context);
            String strM416a = m416a();
            StringBuilder sb = new StringBuilder();
            sb.append("a-");
            sb.append(ay.b(strF + strE + strM416a));
            c = sb.toString();
        }
        return c;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(Context context, String str) {
        com.xiaomi.channel.commonutils.logger.b.c("update vdevid = " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        e = str;
        u uVarA = null;
        try {
            if (m417a(context)) {
                File file = new File(Environment.getExternalStorageDirectory(), "/Xiaomi/");
                if (file.exists() && file.isFile()) {
                    file.delete();
                }
                File file2 = new File(file, ".vdevid");
                uVarA = u.a(context, file2);
                y.m594a(file2);
                y.a(file2, e);
            }
            y.a(new File(context.getFilesDir(), ".vdevid"), e);
        } catch (IOException e2) {
            com.xiaomi.channel.commonutils.logger.b.m17a("update vdevid failure :" + e2.getMessage());
        } finally {
            if (uVarA != null) {
                uVarA.a();
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m417a(Context context) {
        if (!m.a(context, "android.permission.WRITE_EXTERNAL_STORAGE") || l.m511a()) {
            return false;
        }
        boolean z = Build.VERSION.SDK_INT >= 26;
        return !z ? t.m592a(context) : z;
    }

    private static boolean a(String str) {
        return !TextUtils.isEmpty(str) && str.length() <= 15 && str.length() >= 14 && ay.m112b(str) && !ay.c(str);
    }

    public static String b(Context context) {
        try {
            return j.a(context).a();
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m17a("failure to get gaid:" + e2.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private static boolean m418b(Context context) {
        return context.getPackageManager().checkPermission("android.permission.READ_PHONE_STATE", context.getPackageName()) == 0;
    }

    public static String c(Context context) {
        u uVarA = null;
        if (!m417a(context)) {
            return null;
        }
        if (!TextUtils.isEmpty(e)) {
            return e;
        }
        e = y.a(new File(context.getFilesDir(), ".vdevid"));
        try {
            if (!TextUtils.isEmpty(e)) {
                return e;
            }
            File file = new File(new File(Environment.getExternalStorageDirectory(), "/Xiaomi/"), ".vdevid");
            uVarA = u.a(context, file);
            e = "";
            String strA = y.a(file);
            if (strA != null) {
                e = strA;
            }
            return e;
        } catch (IOException e2) {
            com.xiaomi.channel.commonutils.logger.b.m17a("getVDevID failure :" + e2.getMessage());
            return e;
        } finally {
            if (uVarA != null) {
                uVarA.a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
    public static String d(Context context) throws Throwable {
        u uVarA;
        String strA;
        if (!m417a(context) || f606a) {
            return null;
        }
        f606a = true;
        u filesDir = context.getFilesDir();
        String strA2 = y.a(new File((File) filesDir, ".vdevid"));
        try {
            try {
                File file = new File(new File(Environment.getExternalStorageDirectory(), "/Xiaomi/"), ".vdevid");
                uVarA = u.a(context, file);
                try {
                    strA = y.a(file);
                    if (uVarA != null) {
                        uVarA.a();
                    }
                } catch (IOException e2) {
                    e = e2;
                    com.xiaomi.channel.commonutils.logger.b.m17a("check id failure :" + e.getMessage());
                    if (uVarA != null) {
                        uVarA.a();
                    }
                    strA = null;
                }
            } catch (Throwable th) {
                th = th;
                if (filesDir != 0) {
                    filesDir.a();
                }
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            uVarA = null;
        } catch (Throwable th2) {
            th = th2;
            filesDir = 0;
            if (filesDir != 0) {
                filesDir.a();
            }
            throw th;
        }
        filesDir = TextUtils.isEmpty(strA2);
        if (filesDir != 0) {
            com.xiaomi.channel.commonutils.logger.b.m17a("empty local vid");
            return "F*";
        }
        e = strA2;
        if (TextUtils.isEmpty(strA) || strA.length() > 128) {
            com.xiaomi.channel.commonutils.logger.b.m17a("recover vid :" + strA);
            a(context, strA2);
        } else if (!TextUtils.equals(strA2, strA)) {
            com.xiaomi.channel.commonutils.logger.b.m17a("vid changed, need sync");
            return strA;
        }
        com.xiaomi.channel.commonutils.logger.b.c("vdevid = " + e + " " + strA);
        return null;
    }

    public static String e(Context context) {
        try {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a(th);
            return null;
        }
    }

    public static String f(Context context) {
        String strG = g(context);
        int i = 10;
        while (strG == null) {
            int i2 = i - 1;
            if (i <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            strG = g(context);
            i = i2;
        }
        return strG;
    }

    public static String g(Context context) {
        Object objA;
        Object objA2;
        Object objA3;
        if (l.d()) {
            return "";
        }
        String str = f4767a;
        if (str != null) {
            return str;
        }
        try {
            String deviceId = (!l.m511a() || (objA2 = at.a("miui.telephony.TelephonyManager", "getDefault", new Object[0])) == null || (objA3 = at.a(objA2, "getMiuiDeviceId", new Object[0])) == null || !(objA3 instanceof String)) ? null : (String) String.class.cast(objA3);
            if (deviceId == null && m418b(context)) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (Build.VERSION.SDK_INT < 26) {
                    deviceId = telephonyManager.getDeviceId();
                } else {
                    if (1 == telephonyManager.getPhoneType()) {
                        objA = at.a(telephonyManager, "getImei", (Object[]) null);
                    } else if (2 == telephonyManager.getPhoneType()) {
                        objA = at.a(telephonyManager, "getMeid", (Object[]) null);
                    }
                    deviceId = (String) objA;
                }
            }
            if (!a(deviceId)) {
                return "";
            }
            f4767a = deviceId;
            return deviceId;
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a(th);
            return null;
        }
    }

    public static String h(Context context) {
        String strJ = j(context);
        int i = 10;
        while (strJ == null) {
            int i2 = i - 1;
            if (i <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            strJ = j(context);
            i = i2;
        }
        return strJ;
    }

    public static String i(Context context) {
        Object objA;
        if (l.d() || Build.VERSION.SDK_INT < 22) {
            return "";
        }
        if (!TextUtils.isEmpty(f4768b)) {
            return f4768b;
        }
        if (!m418b(context)) {
            return "";
        }
        g(context);
        if (TextUtils.isEmpty(f4767a)) {
            return "";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            Integer num = (Integer) at.a(telephonyManager, "getPhoneCount", new Object[0]);
            if (num == null || num.intValue() <= 1) {
                return "";
            }
            String str = null;
            for (int i = 0; i < num.intValue(); i++) {
                if (Build.VERSION.SDK_INT < 26) {
                    objA = at.a(telephonyManager, "getDeviceId", Integer.valueOf(i));
                } else if (1 == telephonyManager.getPhoneType()) {
                    objA = at.a(telephonyManager, "getImei", Integer.valueOf(i));
                } else {
                    if (2 == telephonyManager.getPhoneType()) {
                        objA = at.a(telephonyManager, "getMeid", Integer.valueOf(i));
                    }
                    if (TextUtils.isEmpty(str) && !TextUtils.equals(f4767a, str) && a(str)) {
                        f4768b += str + Constants.ACCEPT_TIME_SEPARATOR_SP;
                    }
                }
                str = (String) objA;
                if (TextUtils.isEmpty(str)) {
                }
            }
            int length = f4768b.length();
            if (length > 0) {
                f4768b = f4768b.substring(0, length - 1);
            }
            return f4768b;
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.d(e2.toString());
            return "";
        }
    }

    public static String j(Context context) {
        i(context);
        if (TextUtils.isEmpty(f4768b)) {
            return "";
        }
        String str = "";
        for (String str2 : f4768b.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            if (a(str2)) {
                str = str + ay.a(str2) + Constants.ACCEPT_TIME_SEPARATOR_SP;
            }
        }
        int length = str.length();
        return length > 0 ? str.substring(0, length - 1) : str;
    }

    public static synchronized String k(Context context) {
        if (d != null) {
            return d;
        }
        d = ay.b(e(context) + m416a());
        return d;
    }

    public static synchronized String l(Context context) {
        return ay.b(e(context) + ((String) null));
    }

    public static String m(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getSimOperatorName();
    }

    public static String n(Context context) {
        return "";
    }

    private static String o(Context context) {
        String strG = g(context);
        int i = 10;
        while (TextUtils.isEmpty(strG)) {
            int i2 = i - 1;
            if (i <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            strG = g(context);
            i = i2;
        }
        return strG;
    }
}
