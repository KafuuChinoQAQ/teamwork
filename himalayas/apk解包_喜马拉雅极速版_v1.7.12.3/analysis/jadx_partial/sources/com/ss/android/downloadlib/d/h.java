package com.ss.android.downloadlib.d;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.ss.android.a.a.a.j;
import com.ss.android.downloadlib.a.k;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Object[] f3203b = new Object[0];
    private static Object[] c = new Object[73];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final char[] f3202a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static String d = null;

    public static String a(File file) throws Throwable {
        FileInputStream fileInputStream;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            if (messageDigest == null) {
                return null;
            }
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = fileInputStream.read(bArr, 0, bArr.length);
                    if (i <= 0) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i);
                }
                String strA = a(messageDigest.digest());
                try {
                    fileInputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return strA;
            } catch (Exception unused) {
            } catch (Throwable th) {
                th = th;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception unused2) {
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        }
        return null;
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        return a(bArr, 0, bArr.length);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static String a(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        if (i < 0 || i + i2 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = i2 * 2;
        char[] cArr = new char[i3];
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = bArr[i5 + i] & 255;
            int i7 = i4 + 1;
            char[] cArr2 = f3202a;
            cArr[i4] = cArr2[i6 >> 4];
            i4 = i7 + 1;
            cArr[i7] = cArr2[i6 & 15];
        }
        return new String(cArr, 0, i3);
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    public static boolean b(String str) {
        return !TextUtils.isEmpty(str) && new File(str).exists();
    }

    public static long d(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return 0L;
        }
        try {
            return Long.valueOf(jSONObject.optString(str)).longValue();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static void d(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.get(next));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static boolean a(Context context, Intent intent) {
        try {
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
            return (listQueryIntentActivities == null || listQueryIntentActivities.isEmpty()) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static Drawable a(Context context, String str) {
        PackageManager packageManager;
        PackageInfo packageArchiveInfo;
        if (context != null && !TextUtils.isEmpty(str) && (packageArchiveInfo = (packageManager = context.getPackageManager()).getPackageArchiveInfo(str, 0)) != null) {
            ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
            applicationInfo.sourceDir = str;
            applicationInfo.publicSourceDir = str;
            try {
                return applicationInfo.loadIcon(packageManager);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static boolean b(Context context, String str) {
        if (context == null) {
            context = k.a();
        }
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    public static com.ss.android.downloadlib.a.c.d e(String str, int i, String str2) {
        com.ss.android.downloadlib.a.c.d dVar = new com.ss.android.downloadlib.a.c.d();
        if (TextUtils.isEmpty(str)) {
            return dVar;
        }
        try {
            PackageInfo packageInfo = k.a().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                dVar.gy(com.ss.android.downloadlib.a.c.d.f3173b);
                j jVarCK = k.CK();
                if (jVarCK != null && jVarCK.a() && !b(packageInfo.versionCode, i, packageInfo.versionName, str2)) {
                    dVar.gy(com.ss.android.downloadlib.a.c.d.c);
                }
            }
        } catch (Exception unused) {
        }
        return dVar;
    }

    private static boolean b(int i, int i2, String str, String str2) {
        if (i2 == 0 && TextUtils.isEmpty(str2)) {
            return true;
        }
        return (i2 > 0 && i >= i2) || a(str, str2) >= 0;
    }

    public static boolean d(com.ss.android.b.a.b.a aVar) {
        if (aVar == null) {
            return false;
        }
        return e(aVar.d(), aVar.i(), aVar.j()).a();
    }

    public static boolean a(com.ss.android.a.a.b.c cVar) {
        if (cVar == null) {
            return false;
        }
        return e(cVar.p(), cVar.l(), cVar.m()).a();
    }

    public static boolean i(Context context, Intent intent) {
        if (intent == null) {
            return false;
        }
        if (context == null) {
            context = k.a();
        }
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        return listQueryIntentActivities != null && listQueryIntentActivities.size() > 0;
    }

    public static boolean a(Context context, String str, String str2) {
        PackageInfo packageArchiveInfo;
        PackageInfo packageInfo;
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        try {
            File file = new File(str);
            if (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0)) == null || !packageArchiveInfo.packageName.equals(str2)) {
                return false;
            }
            int i = packageArchiveInfo.versionCode;
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str2, 0);
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            return packageInfo != null && i == packageInfo.versionCode;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean c(Context context, String str) {
        PackageInfo packageArchiveInfo;
        PackageInfo packageInfo;
        if (context == null || str == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            File file = new File(str);
            if (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0)) == null) {
                return false;
            }
            String str2 = packageArchiveInfo.packageName;
            int i = packageArchiveInfo.versionCode;
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str2, 0);
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            return packageInfo != null && i <= packageInfo.versionCode;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static Intent N(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        if (!launchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(268435456);
        return launchIntentForPackage;
    }

    public static void e(Context context, String str) throws com.ss.android.downloadlib.a.b.a {
        if (context == null || TextUtils.isEmpty(str)) {
            throw new com.ss.android.downloadlib.a.b.a(4);
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str));
            if (!a(context, intent)) {
                throw new com.ss.android.downloadlib.a.b.a(4, 1, str);
            }
            String strD = f.d();
            if (b(context, strD)) {
                intent.setPackage(strD);
            }
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            throw new com.ss.android.downloadlib.a.b.a(3, 0, str);
        } catch (Throwable unused) {
            throw new com.ss.android.downloadlib.a.b.a(4, 0, str);
        }
    }

    public static void a(Context context, String str, com.ss.android.a.a.b.c cVar) throws com.ss.android.downloadlib.a.b.a {
        if (context == null) {
            throw new com.ss.android.downloadlib.a.b.a(0);
        }
        if (TextUtils.isEmpty(str)) {
            a(context, cVar);
        } else {
            i(context, str, cVar.p());
        }
        throw new com.ss.android.downloadlib.a.b.a(0);
    }

    @Deprecated
    public static void b(Context context, String str, String str2) throws com.ss.android.downloadlib.a.b.a {
        if (context == null) {
            throw new com.ss.android.downloadlib.a.b.a(0);
        }
        if (TextUtils.isEmpty(str)) {
            f(context, str2);
        } else {
            i(context, str, str2);
        }
        throw new com.ss.android.downloadlib.a.b.a(0);
    }

    public static void a(Context context, com.ss.android.a.a.b.c cVar) throws com.ss.android.downloadlib.a.b.a {
        if (context == null) {
            throw new com.ss.android.downloadlib.a.b.a(0);
        }
        if (a(cVar)) {
            Intent intentN = N(context, cVar.p());
            if (intentN == null) {
                throw new com.ss.android.downloadlib.a.b.a(0);
            }
            intentN.putExtra("START_ONLY_FOR_ANDROID", true);
            try {
                context.startActivity(intentN);
                throw new com.ss.android.downloadlib.a.b.a(2, 0, cVar.p());
            } catch (Exception unused) {
                throw new com.ss.android.downloadlib.a.b.a(0);
            }
        }
        throw new com.ss.android.downloadlib.a.b.a(0);
    }

    @Deprecated
    public static void f(Context context, String str) throws com.ss.android.downloadlib.a.b.a {
        if (context == null) {
            throw new com.ss.android.downloadlib.a.b.a(0);
        }
        if (b(context, str)) {
            Intent intentN = N(context, str);
            if (intentN == null) {
                throw new com.ss.android.downloadlib.a.b.a(0);
            }
            intentN.putExtra("START_ONLY_FOR_ANDROID", true);
            try {
                context.startActivity(intentN);
                throw new com.ss.android.downloadlib.a.b.a(2, 0, str);
            } catch (Exception unused) {
                throw new com.ss.android.downloadlib.a.b.a(0);
            }
        }
        throw new com.ss.android.downloadlib.a.b.a(0);
    }

    public static void i(Context context, String str, String str2) throws com.ss.android.downloadlib.a.b.a {
        if (context == null) {
            throw new com.ss.android.downloadlib.a.b.a(0);
        }
        Uri uri = Uri.parse(str);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.addFlags(268435456);
        if (i(context, intent)) {
            if (Build.VERSION.SDK_INT >= 26 && Build.VERSION.SDK_INT < 29) {
                TTDelegateActivity.a(str);
            } else {
                intent.putExtra("open_url", str);
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent);
            }
            throw new com.ss.android.downloadlib.a.b.a(1, 0, str2);
        }
        throw new com.ss.android.downloadlib.a.b.a(0);
    }

    public static boolean O(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            intent.putExtra("open_url", str);
            context.startActivity(intent);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    public static int a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.targetSdkVersion;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static byte[] a(byte[] bArr, byte[] bArr2, String str) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, str);
        Mac mac = Mac.getInstance(str);
        mac.init(secretKeySpec);
        return mac.doFinal(bArr);
    }

    public static String a(String str, int i) {
        if (i == 0) {
            return "";
        }
        return (TextUtils.isEmpty(str) || str.length() <= i) ? str : str.substring(0, i);
    }

    public static boolean a(com.ss.android.socialbase.downloader.d.a aVar) {
        int iA = aVar.a();
        String message = aVar.getMessage();
        if (iA != 1006) {
            return (iA == 1023 || iA == 1039 || iA == 1040) && !TextUtils.isEmpty(message) && message.contains("ENOSPC (No space left on device)");
        }
        return true;
    }

    public static int a(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (str.equals(str2)) {
                    return 0;
                }
                String[] strArrSplit = str.split("\\.");
                String[] strArrSplit2 = str2.split("\\.");
                int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
                int i = 0;
                int i2 = 0;
                while (i < iMin) {
                    i2 = Integer.parseInt(strArrSplit[i]) - Integer.parseInt(strArrSplit2[i]);
                    if (i2 != 0) {
                        break;
                    }
                    i++;
                }
                if (i2 != 0) {
                    return i2 > 0 ? 1 : -1;
                }
                for (int i3 = i; i3 < strArrSplit.length; i3++) {
                    if (Integer.parseInt(strArrSplit[i3]) > 0) {
                        return 1;
                    }
                }
                while (i < strArrSplit2.length) {
                    if (Integer.parseInt(strArrSplit2[i]) > 0) {
                        return -1;
                    }
                    i++;
                }
                return 0;
            }
            return -2;
        } catch (Exception unused) {
            return -2;
        }
    }

    public static void a(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        activity.finish();
    }

    public static String P(Context context, String str) {
        PackageInfo packageArchiveInfo;
        if (context == null || TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            File file = new File(str);
            return (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0)) == null) ? "" : packageArchiveInfo.packageName;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static boolean a() {
        String[] strArrSplit;
        String str = Build.MODEL;
        String strOptString = k.h().optString("need_clear_task_reset_list", "");
        if (TextUtils.isEmpty(strOptString) || (strArrSplit = strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) == null) {
            return true;
        }
        for (String str2 : strArrSplit) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && str.equalsIgnoreCase(str2)) {
                return false;
            }
        }
        return true;
    }
}
