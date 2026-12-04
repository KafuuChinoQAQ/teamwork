package com.ximalaya.ting.android.framework.g;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class u {
    private static String bwQ;
    private static String mAndroidId;
    private static final Uri bwP = Uri.parse("content://com.google.android.gsf.gservices");
    private static AtomicBoolean bwR = new AtomicBoolean(false);
    private static String deviceId = null;
    private static String bwS = null;
    private static String mVersion = "";
    private static int bwT = 0;
    public static String mUserAgent = "";

    public static String getAndroidId(Context context) {
        if (!TextUtils.isEmpty(mAndroidId)) {
            return mAndroidId;
        }
        if (context != null) {
            try {
                mAndroidId = Settings.Secure.getString(context.getContentResolver(), "android_id");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        String str = mAndroidId;
        if (str == null || str.equalsIgnoreCase("android_id") || mAndroidId.equalsIgnoreCase("9774d56d682e549c")) {
            mAndroidId = "undefined";
        }
        return mAndroidId;
    }

    public static String getIMEI(Context context) {
        try {
            return cz(context);
        } catch (Exception e) {
            e.printStackTrace();
            return "undefined";
        }
    }

    public static String cz(final Context context) throws Exception {
        Runnable runnable = new Runnable() { // from class: com.ximalaya.ting.android.framework.g.u.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    if (Build.VERSION.SDK_INT >= 26) {
                        String unused = u.bwQ = telephonyManager.getImei();
                    } else {
                        String unused2 = u.bwQ = telephonyManager.getDeviceId();
                    }
                } catch (Exception unused3) {
                    String unused4 = u.bwQ = null;
                }
                u.bwR.set(false);
            }
        };
        if (!TextUtils.isEmpty(bwQ)) {
            if (!bwR.get()) {
                bwR.set(true);
                com.ximalaya.ting.android.opensdk.util.j.b(runnable, true);
            }
            return bwQ;
        }
        runnable.run();
        if (TextUtils.isEmpty(bwQ)) {
            throw new Exception("未获取到imei");
        }
        return bwQ;
    }

    public static String cA(Context context) {
        PackageInfo packageInfo;
        if (!TextUtils.isEmpty(mVersion)) {
            return mVersion;
        }
        if (context == null) {
            return mVersion;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0)) != null) {
                mVersion = packageInfo.versionName;
            }
        } catch (Exception e) {
            e.printStackTrace();
            mVersion = "";
        }
        return mVersion;
    }

    public static int cB(Context context) {
        int i = bwT;
        if (i != 0 || context == null) {
            return i;
        }
        try {
            bwT = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            bwT = 0;
        } catch (Exception e2) {
            e2.printStackTrace();
            bwT = 0;
        }
        return bwT;
    }

    public static String KG() {
        return "Android-" + Build.VERSION.SDK;
    }

    public static String KH() {
        return Build.MODEL;
    }

    public static void b(Context context, Object[] objArr) {
        if (context == null || objArr == null || objArr.length < 3) {
            throw new RuntimeException(com.umeng.commonsdk.proguard.e.ar + com.ximalaya.ting.android.player.n.jr("attr num enough") + com.umeng.commonsdk.proguard.e.ar);
        }
        if (objArr.length > 3) {
            a(context, (String) objArr[0], (String) objArr[1], ((Boolean) objArr[2]).booleanValue(), ((Boolean) objArr[3]).booleanValue(), ((Boolean) objArr[4]).booleanValue());
        } else {
            c(context, (String) objArr[0], (String) objArr[1], ((Boolean) objArr[2]).booleanValue());
        }
    }

    public static void c(Context context, String str, String str2, boolean z) {
        a(context, str, str2, z, true, true);
    }

    public static void a(Context context, String str, String str2, boolean z, boolean z2, boolean z3) {
        if (z2 && !com.ximalaya.ting.android.player.n.jr(context.getPackageName()).equals(str)) {
            throw new RuntimeException(com.umeng.commonsdk.proguard.e.ar + com.ximalaya.ting.android.player.n.jr("second package") + com.umeng.commonsdk.proguard.e.ar);
        }
        if (!z3 || cC(context).equals(str2)) {
            return;
        }
        throw new RuntimeException(com.umeng.commonsdk.proguard.e.ar + com.ximalaya.ting.android.player.n.jr("second sign") + com.umeng.commonsdk.proguard.e.ar);
    }

    public static String cC(Context context) {
        try {
            return com.ximalaya.ting.android.player.n.t(context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray());
        } catch (Exception unused) {
            return "";
        }
    }

    public static String cD(Context context) {
        if (context != null && TextUtils.isEmpty(mUserAgent)) {
            StringBuilder sb = new StringBuilder();
            sb.append("ting_");
            sb.append(cA(context));
            sb.append("(");
            try {
                sb.append(URLEncoder.encode(Build.MODEL, "utf-8"));
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append("Android" + Build.VERSION.SDK_INT);
            sb.append(")");
            mUserAgent = sb.toString();
        }
        return mUserAgent;
    }
}
