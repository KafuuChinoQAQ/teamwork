package com.alipay.sdk.i;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.webkit.WebView;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLDecoder;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPublicKey;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class o {
    private static final String[] f = {"10.1.5.1013151", "10.1.5.1013148"};

    public static String g(Context context) {
        return "-1;-1";
    }

    static String a() {
        if (com.alipay.sdk.app.a.uc()) {
            return "com.eg.android.AlipayGphoneRC";
        }
        try {
            return com.alipay.sdk.app.j.f1143a.get(0).f1147a;
        } catch (Throwable unused) {
            return "com.eg.android.AlipayGphone";
        }
    }

    static String a(String str) {
        return (com.alipay.sdk.app.a.uc() && TextUtils.equals(str, "com.eg.android.AlipayGphoneRC")) ? "com.eg.android.AlipayGphoneRC.IAlixPay" : "com.eg.android.AlipayGphone.IAlixPay";
    }

    public static Map<String, String> aK(String str) {
        HashMap map = new HashMap();
        for (String str2 : str.split("&")) {
            int iIndexOf = str2.indexOf("=", 1);
            if (-1 != iIndexOf) {
                map.put(str2.substring(0, iIndexOf), URLDecoder.decode(str2.substring(iIndexOf + 1)));
            }
        }
        return map;
    }

    public static Map<String, String> c(String str) {
        HashMap map = new HashMap(4);
        int iIndexOf = str.indexOf(63);
        if (iIndexOf != -1 && iIndexOf < str.length() - 1) {
            for (String str2 : str.substring(iIndexOf + 1).split("&")) {
                int iIndexOf2 = str2.indexOf(61, 1);
                if (iIndexOf2 != -1 && iIndexOf2 < str2.length() - 1) {
                    map.put(str2.substring(0, iIndexOf2), e(str2.substring(iIndexOf2 + 1)));
                }
            }
        }
        return map;
    }

    public static JSONObject aL(String str) {
        try {
            return new JSONObject(str);
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    public static String e(String str) {
        try {
            return URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e) {
            com.alipay.sdk.app.a.a.a("biz", "H5PayDataAnalysisError", e);
            return "";
        }
    }

    public static String a(String str, String str2, String str3) {
        try {
            int iIndexOf = str3.indexOf(str) + str.length();
            if (iIndexOf <= str.length()) {
                return "";
            }
            int iIndexOf2 = TextUtils.isEmpty(str2) ? 0 : str3.indexOf(str2, iIndexOf);
            if (iIndexOf2 < 1) {
                return str3.substring(iIndexOf);
            }
            return str3.substring(iIndexOf, iIndexOf2);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(byte[] bArr) {
        BigInteger modulus;
        try {
            PublicKey publicKey = ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr))).getPublicKey();
            if (!(publicKey instanceof RSAPublicKey) || (modulus = ((RSAPublicKey) publicKey).getModulus()) == null) {
                return null;
            }
            return modulus.toString(16);
        } catch (Exception e) {
            com.alipay.sdk.app.a.a.a("auth", "GetPublicKeyFromSignEx", e);
            return null;
        }
    }

    public static a c(Context context, List<com.alipay.sdk.b.a.C0043a> list) {
        a aVarD;
        if (list == null) {
            return null;
        }
        for (com.alipay.sdk.b.a.C0043a c0043a : list) {
            if (c0043a != null && (aVarD = d(context, c0043a.f1147a, c0043a.f1148b, c0043a.c)) != null && !aVarD.a() && !aVarD.b()) {
                return aVarD;
            }
        }
        return null;
    }

    private static a d(Context context, String str, int i, String str2) {
        PackageInfo packageInfoX;
        if (com.alipay.sdk.app.a.uc() && "com.eg.android.AlipayGphone".equals(str)) {
            str = "com.eg.android.AlipayGphoneRC";
        }
        try {
            packageInfoX = x(context, str);
        } catch (Throwable th) {
            com.alipay.sdk.app.a.a.a("auth", "GetPackageInfoEx", th);
            packageInfoX = null;
        }
        if (b(packageInfoX)) {
            return a(packageInfoX, i, str2);
        }
        return null;
    }

    private static boolean b(PackageInfo packageInfo) {
        String str = "";
        boolean z = false;
        if (packageInfo == null) {
            str = "info == null";
        } else if (packageInfo.signatures == null) {
            str = "info.signatures == null";
        } else if (packageInfo.signatures.length <= 0) {
            str = "info.signatures.length <= 0";
        } else {
            z = true;
        }
        if (!z) {
            com.alipay.sdk.app.a.a.a("auth", "NotIncludeSignatures", str);
        }
        return z;
    }

    private static PackageInfo x(Context context, String str) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getPackageInfo(str, 192);
    }

    private static a a(PackageInfo packageInfo, int i, String str) {
        if (packageInfo == null) {
            return null;
        }
        return new a(packageInfo, i, str);
    }

    public static final class a {
        public final PackageInfo aCt;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1168b;
        public final String c;

        public a(PackageInfo packageInfo, int i, String str) {
            this.aCt = packageInfo;
            this.f1168b = i;
            this.c = str;
        }

        public boolean a() {
            Signature[] signatureArr = this.aCt.signatures;
            if (signatureArr == null || signatureArr.length == 0) {
                return false;
            }
            for (Signature signature : signatureArr) {
                String strB = o.b(signature.toByteArray());
                if (strB != null && !TextUtils.equals(strB, this.c)) {
                    com.alipay.sdk.app.a.a.a("biz", "PublicKeyUnmatch", String.format("Got %s, expected %s", strB, this.c));
                    return true;
                }
            }
            return false;
        }

        public boolean b() {
            return this.aCt.versionCode < this.f1168b;
        }
    }

    public static boolean a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.alipay.android.app", TbsListener.ErrorCode.DOWNLOAD_INTERRUPT) != null;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static boolean d(Context context, List<com.alipay.sdk.b.a.C0043a> list) {
        try {
            for (com.alipay.sdk.b.a.C0043a c0043a : list) {
                if (c0043a != null) {
                    String str = c0043a.f1147a;
                    if (com.alipay.sdk.app.a.uc() && "com.eg.android.AlipayGphone".equals(str)) {
                        str = "com.eg.android.AlipayGphoneRC";
                    }
                    try {
                        if (context.getPackageManager().getPackageInfo(str, TbsListener.ErrorCode.DOWNLOAD_INTERRUPT) != null) {
                            return true;
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        continue;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            com.alipay.sdk.app.a.a.a("biz", "CheckLaunchAppExistEx", th);
            return false;
        }
    }

    static boolean c(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        try {
            String str = packageInfo.versionName;
            return TextUtils.equals(str, f[0]) || TextUtils.equals(str, f[1]);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean b(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(a(), TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            return packageInfo != null && packageInfo.versionCode < 99;
        } catch (Throwable th) {
            d.a(th);
            return false;
        }
    }

    public static String c(Context context) {
        return " (" + b() + ";" + c() + ";" + d(context) + ";;" + e(context) + ")(sdk android)";
    }

    public static String b() {
        return "Android " + Build.VERSION.RELEASE;
    }

    public static String c() {
        String strD = d();
        int iIndexOf = strD.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        if (iIndexOf != -1) {
            strD = strD.substring(0, iIndexOf);
        }
        int iIndexOf2 = strD.indexOf("\n");
        if (iIndexOf2 != -1) {
            strD = strD.substring(0, iIndexOf2);
        }
        return "Linux " + strD;
    }

    private static String d() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/version"), 256);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                Matcher matcher = Pattern.compile("\\w+\\s+\\w+\\s+([^\\s]+)\\s+\\(([^\\s@]+(?:@[^\\s.]+)?)[^)]*\\)\\s+\\((?:[^(]*\\([^)]*\\))?[^)]*\\)\\s+([^\\s]+)\\s+(?:PREEMPT\\s+)?(.+)").matcher(line);
                if (!matcher.matches() || matcher.groupCount() < 4) {
                    return "Unavailable";
                }
                return matcher.group(1) + "\n" + matcher.group(2) + " " + matcher.group(3) + "\n" + matcher.group(4);
            } catch (Throwable th) {
                bufferedReader.close();
                throw th;
            }
        } catch (IOException unused) {
            return "Unavailable";
        }
    }

    public static String d(Context context) {
        return context.getResources().getConfiguration().locale.toString();
    }

    public static String e(Context context) {
        DisplayMetrics displayMetricsAj = aj(context);
        return displayMetricsAj.widthPixels + "*" + displayMetricsAj.heightPixels;
    }

    private static DisplayMetrics aj(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    public static String f(Context context) {
        String strA = n.a(context);
        return strA.substring(0, strA.indexOf("://"));
    }

    public static String a(int i) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            switch (random.nextInt(3)) {
                case 0:
                    sb.append(String.valueOf((char) Math.round((Math.random() * 25.0d) + 65.0d)));
                    break;
                case 1:
                    sb.append(String.valueOf((char) Math.round((Math.random() * 25.0d) + 97.0d)));
                    break;
                case 2:
                    sb.append(String.valueOf(new Random().nextInt(10)));
                    break;
            }
        }
        return sb.toString();
    }

    public static boolean aM(String str) {
        return Pattern.compile("^http(s)?://([a-z0-9_\\-]+\\.)*(alipaydev|alipay|taobao)\\.(com|net)(:\\d+)?(/.*)?$").matcher(str).matches();
    }

    static String a(Context context, String str) {
        String strSubstring = "";
        try {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getApplicationContext().getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.processName.equals(str)) {
                    strSubstring = strSubstring + "#M";
                } else {
                    if (runningAppProcessInfo.processName.startsWith(str + Constants.COLON_SEPARATOR)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(strSubstring);
                        sb.append("#");
                        sb.append(runningAppProcessInfo.processName.replace(str + Constants.COLON_SEPARATOR, ""));
                        strSubstring = sb.toString();
                    }
                }
            }
        } catch (Throwable unused) {
            strSubstring = "";
        }
        if (strSubstring.length() > 0) {
            strSubstring = strSubstring.substring(1);
        }
        return strSubstring.length() == 0 ? "N" : strSubstring;
    }

    public static boolean a(WebView webView, String str, Activity activity) {
        String strSubstring;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (activity == null) {
            return false;
        }
        if (str.toLowerCase().startsWith("alipays://platformapi/startApp?".toLowerCase()) || str.toLowerCase().startsWith("intent://platformapi/startapp?".toLowerCase())) {
            try {
                a aVarC = c(activity, com.alipay.sdk.app.j.f1143a);
                if (aVarC != null && !aVarC.b() && !aVarC.a()) {
                    if (str.startsWith("intent://platformapi/startapp")) {
                        str = str.replaceFirst("intent://platformapi/startapp\\?", "alipays://platformapi/startApp?");
                    }
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    return true;
                }
                return true;
            } catch (Throwable unused) {
            }
        } else {
            if (TextUtils.equals(str, "sdklite://h5quit") || TextUtils.equals(str, "http://m.alipay.com/?action=h5quit")) {
                com.alipay.sdk.app.k.a(com.alipay.sdk.app.k.c());
                activity.finish();
                return true;
            }
            if (!str.startsWith("sdklite://h5quit?result=")) {
                return false;
            }
            try {
                String strSubstring2 = str.substring(str.indexOf("sdklite://h5quit?result=") + 24);
                int i = Integer.parseInt(strSubstring2.substring(strSubstring2.lastIndexOf("&end_code=") + 10));
                if (i == com.alipay.sdk.app.l.SUCCEEDED.a() || i == com.alipay.sdk.app.l.PAY_WAITTING.a()) {
                    if (com.alipay.sdk.a.a.s) {
                        StringBuilder sb = new StringBuilder();
                        String strDecode = URLDecoder.decode(str);
                        String strDecode2 = URLDecoder.decode(strDecode);
                        String str2 = strDecode2.substring(strDecode2.indexOf("sdklite://h5quit?result=") + 24, strDecode2.lastIndexOf("&end_code=")).split("&return_url=")[0];
                        int iIndexOf = strDecode.indexOf("&return_url=") + 12;
                        sb.append(str2);
                        sb.append("&return_url=");
                        sb.append(strDecode.substring(iIndexOf, strDecode.indexOf("&", iIndexOf)));
                        sb.append(strDecode.substring(strDecode.indexOf("&", iIndexOf)));
                        strSubstring = sb.toString();
                    } else {
                        String strDecode3 = URLDecoder.decode(str);
                        strSubstring = strDecode3.substring(strDecode3.indexOf("sdklite://h5quit?result=") + 24, strDecode3.lastIndexOf("&end_code="));
                    }
                    com.alipay.sdk.app.l lVarFe = com.alipay.sdk.app.l.fe(i);
                    com.alipay.sdk.app.k.a(com.alipay.sdk.app.k.a(lVarFe.a(), lVarFe.b(), strSubstring));
                } else {
                    com.alipay.sdk.app.l lVarFe2 = com.alipay.sdk.app.l.fe(com.alipay.sdk.app.l.FAILED.a());
                    com.alipay.sdk.app.k.a(com.alipay.sdk.app.k.a(lVarFe2.a(), lVarFe2.b(), ""));
                }
            } catch (Exception unused2) {
                com.alipay.sdk.app.k.a(com.alipay.sdk.app.k.e());
            }
            activity.runOnUiThread(new p(activity));
            return true;
        }
    }

    public static String h(Context context) {
        return c(context, context.getPackageName());
    }

    private static String c(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, TbsListener.ErrorCode.DOWNLOAD_INTERRUPT).versionName;
        } catch (Throwable th) {
            com.alipay.sdk.app.a.a.a("biz", "GetPackageInfoEx", th);
            return "";
        }
    }
}
