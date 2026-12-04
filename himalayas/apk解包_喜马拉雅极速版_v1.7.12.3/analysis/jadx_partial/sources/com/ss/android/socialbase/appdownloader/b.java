package com.ss.android.socialbase.appdownloader;

import android.annotation.TargetApi;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.support.v4.content.FileProvider;
import android.text.TextUtils;
import com.coloros.mcssdk.PushManager;
import com.ss.android.socialbase.downloader.c.ag;
import com.ss.android.socialbase.downloader.c.w;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.xiaomi.clientreport.data.Config;
import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static NotificationChannel bdL;

    private static String b(long j, long j2, String str) {
        double d;
        if (j2 > 1) {
            double d2 = j;
            double d3 = j2;
            Double.isNaN(d2);
            Double.isNaN(d3);
            d = d2 / d3;
        } else {
            d = j;
        }
        return new DecimalFormat("#.##").format(d) + " " + str;
    }

    public static String a(long j) {
        long[] jArr = {1099511627776L, 1073741824, Config.DEFAULT_MAX_FILE_LENGTH, ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS, 1};
        String[] strArr = {"TB", "GB", "MB", "KB", "B"};
        if (j < 1) {
            return "0 " + strArr[strArr.length - 1];
        }
        for (int i = 0; i < jArr.length; i++) {
            long j2 = jArr[i];
            if (j >= j2) {
                return b(j, j2, strArr[i]);
            }
        }
        return null;
    }

    public static int d(Context context, int i, boolean z) {
        com.ss.android.socialbase.downloader.f.c cVarGV = com.ss.android.socialbase.downloader.downloader.f.bq(context).gV(i);
        if (cVarGV == null || TextUtils.isEmpty(cVarGV.EH()) || !cVarGV.EH().equals("application/vnd.android.package-archive")) {
            return 2;
        }
        int[] iArr = {0};
        Intent intentA = a(context, i, z, iArr);
        if (intentA == null) {
            return (iArr.length == 1 && iArr[0] == 1) ? 2 : 0;
        }
        com.ss.android.socialbase.appdownloader.b.c cVarCX = c.Da().CX();
        intentA.addFlags((cVarCX == null || !(cVarCX instanceof com.ss.android.socialbase.appdownloader.b.a)) ? true : ((com.ss.android.socialbase.appdownloader.b.a) cVarCX).b() ? 268959744 : 268435456);
        try {
            context.startActivity(intentA);
            return 1;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static int a() {
        return c.Da().e() ? 16384 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032 A[Catch: Throwable -> 0x0037, TRY_LEAVE, TryCatch #1 {Throwable -> 0x0037, blocks: (B:11:0x0021, B:13:0x0027, B:15:0x002d, B:16:0x0032), top: B:26:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0021 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static Uri a(int i, w wVar, Context context, String str, File file) {
        Uri uriFromFile;
        try {
            if (wVar != null) {
                uriFromFile = wVar.a(str, file.getAbsolutePath());
            } else {
                com.ss.android.socialbase.appdownloader.b.f fVarCZ = c.Da().CZ();
                if (fVarCZ != null) {
                    uriFromFile = fVarCZ.d(i, str, file.getAbsolutePath());
                } else {
                    uriFromFile = null;
                }
                if (uriFromFile == null) {
                    try {
                        if (Build.VERSION.SDK_INT < 24 && !TextUtils.isEmpty(str)) {
                            uriFromFile = FileProvider.getUriForFile(context, str, file);
                        } else {
                            uriFromFile = Uri.fromFile(file);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                return uriFromFile;
            }
        } catch (Throwable unused) {
        }
        if (uriFromFile == null) {
            if (Build.VERSION.SDK_INT < 24) {
                uriFromFile = Uri.fromFile(file);
            } else {
                uriFromFile = Uri.fromFile(file);
            }
        }
        return uriFromFile;
    }

    private static Intent a(Context context, int i, boolean z, int[] iArr) {
        Intent intent;
        boolean zA;
        com.ss.android.socialbase.downloader.f.c cVarGV = com.ss.android.socialbase.downloader.downloader.f.bq(context).gV(i);
        if (cVarGV == null || TextUtils.isEmpty(cVarGV.k()) || TextUtils.isEmpty(cVarGV.h())) {
            return null;
        }
        File file = new File(cVarGV.k(), cVarGV.h());
        if (file.exists() && file.getPath().startsWith(context.getCacheDir().toString())) {
            try {
                Runtime.getRuntime().exec("chmod 777 " + file.getAbsolutePath());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        PackageManager packageManager = context.getPackageManager();
        PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(file.getAbsolutePath(), a());
        if (!a(context, cVarGV.k(), cVarGV.h())) {
            Uri uriA = a(i, com.ss.android.socialbase.downloader.downloader.f.bq(context).gX(i), context, c.Da().c(), file);
            if (uriA == null || !file.exists()) {
                return null;
            }
            if (!TextUtils.isEmpty(cVarGV.z()) && packageArchiveInfo != null && !packageArchiveInfo.packageName.equals(cVarGV.z())) {
                com.ss.android.socialbase.appdownloader.b.d dVarCY = c.Da().CY();
                if (dVarCY != null) {
                    dVarCY.a(i, 8, cVarGV.z(), packageArchiveInfo.packageName, "");
                    if (dVarCY.a()) {
                        return null;
                    }
                }
                ag agVarGW = com.ss.android.socialbase.downloader.downloader.f.bq(context).gW(i);
                if (agVarGW != null) {
                    agVarGW.a(8, cVarGV, packageArchiveInfo.packageName, "");
                    com.ss.android.socialbase.appdownloader.b.c cVarCX = c.Da().CX();
                    if ((cVarCX instanceof com.ss.android.socialbase.appdownloader.b.a) && ((com.ss.android.socialbase.appdownloader.b.a) cVarCX).d()) {
                        return null;
                    }
                }
            }
            intent = new Intent("android.intent.action.VIEW");
            if (Build.VERSION.SDK_INT >= 24) {
                intent.addFlags(1);
            }
            intent.setDataAndType(uriA, "application/vnd.android.package-archive");
            com.ss.android.socialbase.appdownloader.b.d dVarCY2 = c.Da().CY();
            zA = dVarCY2 != null ? dVarCY2.a(i, z) : false;
            ag agVarGW2 = com.ss.android.socialbase.downloader.downloader.f.bq(context).gW(i);
            if (agVarGW2 != null) {
                zA = agVarGW2.a(z);
            }
        } else if (packageArchiveInfo != null) {
            intent = packageManager.getLaunchIntentForPackage(packageArchiveInfo.packageName);
            zA = false;
        } else {
            intent = null;
            zA = false;
        }
        iArr[0] = zA ? 1 : 0;
        if (zA) {
            return null;
        }
        return intent;
    }

    public static boolean c(com.ss.android.socialbase.downloader.f.c cVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (TextUtils.isEmpty(cVar.z()) || !str.equals(cVar.z())) {
            return !TextUtils.isEmpty(cVar.h()) && a(com.ss.android.socialbase.downloader.downloader.b.DQ(), cVar, str);
        }
        return true;
    }

    public static boolean a(Context context, com.ss.android.socialbase.downloader.f.c cVar, String str) {
        PackageInfo packageArchiveInfo;
        PackageInfo packageInfo;
        if (context == null) {
            return false;
        }
        try {
            File file = new File(cVar.k(), cVar.h());
            if (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), a())) == null || !packageArchiveInfo.packageName.equals(str)) {
                return false;
            }
            int i = packageArchiveInfo.versionCode;
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str, a());
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            return packageInfo != null && i == packageInfo.versionCode;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean a(Context context, String str, String str2) {
        PackageInfo packageArchiveInfo;
        PackageInfo packageInfo;
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        try {
            File file = new File(str, str2);
            if (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), a())) == null) {
                return false;
            }
            String str3 = packageArchiveInfo.packageName;
            int i = packageArchiveInfo.versionCode;
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str3, a());
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            return packageInfo != null && i <= packageInfo.versionCode;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static String a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        if (!TextUtils.isEmpty(lastPathSegment)) {
            str2 = lastPathSegment;
        } else if (TextUtils.isEmpty(str2)) {
            str2 = "default.apk";
        }
        if (!d(str3) || str2.endsWith(".apk")) {
            return str2;
        }
        return str2 + ".apk";
    }

    public static String a(Context context) {
        String externalStorageState;
        File filesDir;
        Context applicationContext = context.getApplicationContext();
        try {
            externalStorageState = Environment.getExternalStorageState();
        } catch (IncompatibleClassChangeError unused) {
            externalStorageState = "";
        } catch (NullPointerException unused2) {
            externalStorageState = "";
        }
        if ("mounted".equals(externalStorageState)) {
            filesDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        } else {
            filesDir = applicationContext.getFilesDir();
        }
        if (filesDir == null) {
            throw new IllegalStateException("Failed to get storage directory");
        }
        if (filesDir.exists()) {
            if (!filesDir.isDirectory()) {
                throw new IllegalStateException(filesDir.getAbsolutePath() + " already exists and is not a directory");
            }
        } else if (!filesDir.mkdirs()) {
            throw new IllegalStateException("Unable to create directory: " + filesDir.getAbsolutePath());
        }
        return filesDir.getAbsolutePath();
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return new JSONObject(str).optBoolean("bind_app", false);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return jSONObject.optBoolean("bind_app", false) || !jSONObject.optBoolean("auto_install_with_notification", true);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return new JSONObject(str).optBoolean("auto_install_without_notification", false);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static int a(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == -2) {
            return 2;
        }
        if (i == 1) {
            return 4;
        }
        if (com.ss.android.socialbase.downloader.a.f.b(i)) {
            return 1;
        }
        return com.ss.android.socialbase.downloader.a.f.a(i) ? 3 : 0;
    }

    public static boolean d(String str) {
        return !TextUtils.isEmpty(str) && str.equals("application/vnd.android.package-archive");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0049 A[EXC_TOP_SPLITTER, PHI: r0
      0x0049: PHI (r0v4 android.content.res.TypedArray) = (r0v3 android.content.res.TypedArray), (r0v5 android.content.res.TypedArray) binds: [B:19:0x0054, B:12:0x0047] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public static boolean b(Context context) {
        if (Build.VERSION.SDK_INT <= 20 || context == null) {
            return false;
        }
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            int color = context.getResources().getColor(i.e(context, "appdownloader_notification_title_color"));
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i.c(context, "appdownloader_style_notification_title"), new int[]{i.j(context, "textColor", "android"), i.j(context, "textSize", "android")});
            if (color == typedArrayObtainStyledAttributes.getColor(0, 0)) {
                if (typedArrayObtainStyledAttributes != null) {
                    try {
                        typedArrayObtainStyledAttributes.recycle();
                    } catch (Throwable unused) {
                    }
                }
                return true;
            }
            if (typedArrayObtainStyledAttributes != null) {
                try {
                    typedArrayObtainStyledAttributes.recycle();
                } catch (Throwable unused2) {
                }
            }
            return false;
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes != null) {
                try {
                    typedArrayObtainStyledAttributes.recycle();
                } catch (Throwable unused3) {
                }
            }
            throw th;
        }
    }

    @TargetApi(26)
    public static String c(Context context) {
        try {
            if (bdL != null) {
                return "111111";
            }
            bdL = new NotificationChannel("111111", "channel_appdownloader", 3);
            bdL.setSound(null, null);
            bdL.setShowBadge(false);
            ((NotificationManager) context.getSystemService(PushManager.MESSAGE_TYPE_NOTI)).createNotificationChannel(bdL);
            return "111111";
        } catch (Throwable th) {
            th.printStackTrace();
            return "111111";
        }
    }
}
