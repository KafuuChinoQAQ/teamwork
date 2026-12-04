package com.sdk.base.framework.g.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.Keep;
import com.sdk.base.framework.b.a.c;
import com.sdk.base.framework.d.f;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.security.MessageDigest;
import java.util.Enumeration;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class a extends com.sdk.base.framework.g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3040a = "com.sdk.base.framework.g.a.a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f3041b = f.f3030b;

    static {
        new Stack();
    }

    public static String a() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                        return inetAddressNextElement.getHostAddress().toString();
                    }
                }
            }
            return "null";
        } catch (SocketException unused) {
            return "null";
        }
    }

    public static String a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            if (packageInfo != null) {
                return packageInfo.versionName;
            }
            return null;
        } catch (Exception e) {
            c.b(f3040a, e.getMessage(), Boolean.valueOf(f3041b));
            return null;
        }
    }

    public static String a(Context context, String str) {
        String str2 = (String) b(context, str);
        return c.a(str2).booleanValue() ? com.sdk.base.framework.g.b.a.a(context, "api_key") : str2;
    }

    @SuppressLint({"NewApi"})
    public static int b() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (Exception e) {
            c.b(f3040a, e.getMessage(), Boolean.valueOf(f3041b));
            return -1;
        }
    }

    public static int b(Context context) {
        if (context == null) {
            return -1;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(c(context), 1);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return -1;
        } catch (Exception e) {
            c.b(f3040a, e.getMessage(), Boolean.valueOf(f3041b));
            return -1;
        }
    }

    private static <T> T b(Context context, String str) {
        Bundle bundle;
        if (context == null || c.a(str).booleanValue()) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(c(context), TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                return null;
            }
            return (T) bundle.get(str);
        } catch (Exception e) {
            c.a(f3040a, e.getMessage(), Boolean.valueOf(f3041b));
            return null;
        }
    }

    public static String c(Context context) {
        if (context == null) {
            c.c(f3040a, "mContext 为空", Boolean.valueOf(f3041b));
            return null;
        }
        try {
            return context.getPackageName();
        } catch (Exception e) {
            c.b(f3040a, e.getMessage(), Boolean.valueOf(f3041b));
            return null;
        }
    }

    public static boolean c() {
        return false;
    }

    public static String d(Context context) {
        if (context == null) {
            a(f3040a, "getAppLable", "mContext 为空", f3041b);
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), TbsListener.ErrorCode.DOWNLOAD_INTERRUPT)).toString();
        } catch (Exception e) {
            c.b(f3040a, e.getMessage(), Boolean.valueOf(f3041b));
            return null;
        }
    }

    public static String e(Context context) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
        } catch (PackageManager.NameNotFoundException e) {
            c.b(f3040a, e.getMessage(), Boolean.valueOf(f3041b));
            packageInfo = null;
        }
        if (packageInfo == null) {
            return null;
        }
        int i = packageInfo.applicationInfo.flags;
        try {
            byte[] byteArray = packageInfo.signatures[0].toByteArray();
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(byteArray);
            byte[] bArrDigest = messageDigest.digest();
            String str = "";
            for (int i2 = 0; i2 < bArrDigest.length; i2++) {
                if (i2 != 0) {
                    str = str + Constants.COLON_SEPARATOR;
                }
                String hexString = Integer.toHexString(bArrDigest[i2] & 255);
                if (hexString.length() == 1) {
                    str = str + com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                }
                str = str + hexString;
            }
            return str;
        } catch (Exception e2) {
            c.b(f3040a, e2.getMessage(), Boolean.valueOf(f3041b));
            return null;
        }
    }
}
