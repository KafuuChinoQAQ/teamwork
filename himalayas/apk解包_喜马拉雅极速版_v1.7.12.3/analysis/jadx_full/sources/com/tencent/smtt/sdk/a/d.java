package com.tencent.smtt.sdk.a;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.utils.FileProvider;
import java.io.File;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class d {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3684a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3685b = -1;
        public String c = "";
        public String d = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
        public String e = null;
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f3686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f3687b;

        private b() {
            this.f3686a = "";
            this.f3687b = "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0080 A[PHI: r0 r2
      0x0080: PHI (r0v13 com.tencent.smtt.sdk.a.d$b) = (r0v4 com.tencent.smtt.sdk.a.d$b), (r0v8 com.tencent.smtt.sdk.a.d$b), (r0v24 com.tencent.smtt.sdk.a.d$b) binds: [B:66:0x00e1, B:61:0x00cb, B:38:0x007e] A[DONT_GENERATE, DONT_INLINE]
      0x0080: PHI (r2v5 android.content.Intent) = (r2v3 android.content.Intent), (r2v4 android.content.Intent), (r2v7 android.content.Intent) binds: [B:66:0x00e1, B:61:0x00cb, B:38:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    public static int a(Context context, String str, HashMap<String, String> map, WebView webView) {
        b bVarA;
        String str2;
        String str3;
        Set<String> setKeySet;
        if (context == null) {
            return 3;
        }
        if (!a(str)) {
            str = "http://" + str;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return 2;
            }
            a aVarA = a(context);
            if (aVarA.f3684a == -1) {
                return 4;
            }
            if (aVarA.f3684a == 2 && aVarA.f3685b < 33) {
                return 5;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            if (aVarA.f3684a == 2) {
                if (aVarA.f3685b >= 33 && aVarA.f3685b <= 39) {
                    str2 = TbsConfig.APP_QB;
                    str3 = "com.tencent.mtt.MainActivity";
                } else if (aVarA.f3685b >= 40 && aVarA.f3685b <= 45) {
                    str2 = TbsConfig.APP_QB;
                    str3 = "com.tencent.mtt.SplashActivity";
                } else if (aVarA.f3685b >= 46) {
                    intent = new Intent("com.tencent.QQBrowser.action.VIEW");
                    bVarA = a(context, uri);
                    if (bVarA != null && !TextUtils.isEmpty(bVarA.f3686a)) {
                        intent.setClassName(bVarA.f3687b, bVarA.f3686a);
                    }
                }
                intent.setClassName(str2, str3);
            } else if (aVarA.f3684a == 1) {
                if (aVarA.f3685b == 1) {
                    str2 = "com.tencent.qbx5";
                    str3 = "com.tencent.qbx5.MainActivity";
                } else if (aVarA.f3685b == 2) {
                    str2 = "com.tencent.qbx5";
                    str3 = "com.tencent.qbx5.SplashActivity";
                }
                intent.setClassName(str2, str3);
            } else if (aVarA.f3684a != 0) {
                intent = new Intent("com.tencent.QQBrowser.action.VIEW");
                bVarA = a(context, uri);
                if (bVarA != null && !TextUtils.isEmpty(bVarA.f3686a)) {
                    intent.setClassName(bVarA.f3687b, bVarA.f3686a);
                }
            } else if (aVarA.f3685b >= 4 && aVarA.f3685b <= 6) {
                str2 = "com.tencent.qbx";
                str3 = "com.tencent.qbx.SplashActivity";
                intent.setClassName(str2, str3);
            } else if (aVarA.f3685b > 6) {
                intent = new Intent("com.tencent.QQBrowser.action.VIEW");
                bVarA = a(context, uri);
                if (bVarA != null && !TextUtils.isEmpty(bVarA.f3686a)) {
                    intent.setClassName(bVarA.f3687b, bVarA.f3686a);
                }
            }
            intent.setData(uri);
            if (map != null && (setKeySet = map.keySet()) != null) {
                for (String str4 : setKeySet) {
                    String str5 = map.get(str4);
                    if (!TextUtils.isEmpty(str5)) {
                        intent.putExtra(str4, str5);
                    }
                }
            }
            try {
                intent.putExtra("loginType", d(context));
                intent.addFlags(268435456);
                if (webView != null) {
                    intent.putExtra("AnchorPoint", new Point(webView.getScrollX(), webView.getScrollY()));
                    intent.putExtra("ContentSize", new Point(webView.getContentWidth(), webView.getContentHeight()));
                }
                context.startActivity(intent);
                return 0;
            } catch (ActivityNotFoundException unused) {
                return 4;
            }
        } catch (Exception unused2) {
            return 2;
        }
    }

    public static int a(Context context, String str, HashMap<String, String> map, String str2, WebView webView) {
        boolean z;
        PackageInfo packageInfo;
        StringBuilder sb = new StringBuilder();
        boolean z2 = false;
        try {
            PackageManager packageManager = context.getPackageManager();
            z = (packageManager == null || (packageInfo = packageManager.getPackageInfo(TbsConfig.APP_QB, 0)) == null || packageInfo.versionCode <= 601000) ? false : true;
        } catch (Throwable unused) {
        }
        try {
            String strEncode = URLEncoder.encode(str, "UTF-8");
            if (z) {
                str = strEncode;
            }
            z2 = z;
        } catch (Exception unused2) {
        }
        String str3 = z2 ? ",encoded=1" : "";
        sb.append("mttbrowser://url=");
        sb.append(str);
        sb.append(",product=");
        sb.append("TBS");
        sb.append(",packagename=");
        sb.append(context.getPackageName());
        sb.append(",from=");
        sb.append(str2);
        sb.append(",version=");
        sb.append(TbsConfig.TBS_SDK_VERSIONNAME);
        sb.append(str3);
        return a(context, sb.toString(), map, webView);
    }

    private static Uri a(Context context, String str) {
        return FileProvider.a(context, str);
    }

    public static a a(Context context) {
        boolean z = context.getApplicationContext().getSharedPreferences("x5_proxy_setting", 0).getBoolean("qb_install_status", false);
        a aVar = new a();
        if (z) {
            return aVar;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            PackageInfo packageInfo = null;
            try {
                packageInfo = packageManager.getPackageInfo(TbsConfig.APP_QB, 0);
                aVar.f3684a = 2;
                aVar.e = TbsConfig.APP_QB;
                aVar.c = "ADRQB_";
                if (packageInfo != null && packageInfo.versionCode > 420000) {
                    aVar.f3685b = packageInfo.versionCode;
                    aVar.c += packageInfo.versionName.replaceAll("\\.", "");
                    aVar.d = packageInfo.versionName.replaceAll("\\.", "");
                    return aVar;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            try {
                try {
                    try {
                        try {
                            try {
                                packageInfo = packageManager.getPackageInfo("com.tencent.qbx", 0);
                                aVar.f3684a = 0;
                                aVar.e = "com.tencent.qbx";
                                aVar.c = "ADRQBX_";
                            } catch (PackageManager.NameNotFoundException unused2) {
                                packageInfo = packageManager.getPackageInfo("com.tencent.mtt.x86", 0);
                                aVar.e = "com.tencent.mtt.x86";
                                aVar.f3684a = 2;
                                aVar.c = "ADRQB_";
                            }
                        } catch (PackageManager.NameNotFoundException unused3) {
                            packageInfo = packageManager.getPackageInfo(TbsConfig.APP_QB, 0);
                            aVar.e = TbsConfig.APP_QB;
                            aVar.f3684a = 2;
                            aVar.c = "ADRQB_";
                        }
                    } catch (PackageManager.NameNotFoundException unused4) {
                        packageInfo = packageManager.getPackageInfo("com.tencent.qbx5", 0);
                        aVar.f3684a = 1;
                        aVar.e = "com.tencent.qbx5";
                        aVar.c = "ADRQBX5_";
                    }
                } catch (Exception unused5) {
                    b bVarA = a(context, Uri.parse("http://mdc.html5.qq.com/mh?channel_id=50079&u="));
                    if (bVarA != null && !TextUtils.isEmpty(bVarA.f3687b)) {
                        PackageInfo packageInfo2 = packageManager.getPackageInfo(bVarA.f3687b, 0);
                        try {
                            aVar.e = bVarA.f3687b;
                            aVar.f3684a = 2;
                            aVar.c = "ADRQB_";
                        } catch (Exception unused6) {
                        }
                        packageInfo = packageInfo2;
                    }
                }
            } catch (Exception unused7) {
            }
            if (packageInfo != null) {
                aVar.f3685b = packageInfo.versionCode;
                aVar.c += packageInfo.versionName.replaceAll("\\.", "");
                aVar.d = packageInfo.versionName.replaceAll("\\.", "");
            }
        } catch (Exception unused8) {
        }
        return aVar;
    }

    private static b a(Context context, Uri uri) {
        Intent intent = new Intent("com.tencent.QQBrowser.action.VIEW");
        intent.setData(uri);
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities.size() <= 0) {
            return null;
        }
        b bVar = new b();
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            String str = resolveInfo.activityInfo.packageName;
            if (str.contains(TbsConfig.APP_QB)) {
                bVar.f3686a = resolveInfo.activityInfo.name;
                bVar.f3687b = resolveInfo.activityInfo.packageName;
                return bVar;
            }
            if (str.contains("com.tencent.qbx")) {
                bVar.f3686a = resolveInfo.activityInfo.name;
                bVar.f3687b = resolveInfo.activityInfo.packageName;
            }
        }
        return bVar;
    }

    public static boolean a(Context context, long j, long j2) {
        a aVarA = a(context);
        boolean z = false;
        try {
            if (Long.valueOf(aVarA.d).longValue() >= j) {
                z = true;
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        if (aVarA.f3685b >= j2) {
            return true;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d A[Catch: Exception -> 0x0099, TryCatch #0 {Exception -> 0x0099, blocks: (B:3:0x0001, B:5:0x000a, B:7:0x0010, B:8:0x0014, B:10:0x001a, B:12:0x002c, B:13:0x0030, B:16:0x0045, B:19:0x004e, B:21:0x0055, B:23:0x005f, B:25:0x0063, B:26:0x0066, B:29:0x006d, B:31:0x0090, B:32:0x0095), top: B:37:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0090 A[Catch: Exception -> 0x0099, TryCatch #0 {Exception -> 0x0099, blocks: (B:3:0x0001, B:5:0x000a, B:7:0x0010, B:8:0x0014, B:10:0x001a, B:12:0x002c, B:13:0x0030, B:16:0x0045, B:19:0x004e, B:21:0x0055, B:23:0x005f, B:25:0x0063, B:26:0x0066, B:29:0x006d, B:31:0x0090, B:32:0x0095), top: B:37:0x0001 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x006d, please report this as an issue */
    public static boolean a(Context context, String str, int i, String str2, HashMap<String, String> map, Bundle bundle) {
        Uri uriA;
        String str3;
        Set<String> setKeySet;
        try {
            Intent intent = new Intent("com.tencent.QQBrowser.action.sdk.document");
            if (map != null && (setKeySet = map.keySet()) != null) {
                for (String str4 : setKeySet) {
                    String str5 = map.get(str4);
                    if (!TextUtils.isEmpty(str5)) {
                        intent.putExtra(str4, str5);
                    }
                }
            }
            new File(str);
            intent.putExtra("key_reader_sdk_id", 3);
            intent.putExtra("key_reader_sdk_type", i);
            if (i != 0) {
                str3 = i == 1 ? "key_reader_sdk_url" : "key_reader_sdk_path";
                intent.putExtra("key_reader_sdk_format", str2);
                if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                    intent.addFlags(1);
                }
                uriA = a(context, str);
                if (uriA == null) {
                    return false;
                }
                intent.setDataAndType(uriA, "mtt/" + str2);
                intent.putExtra("loginType", d(context.getApplicationContext()));
                if (bundle != null) {
                    intent.putExtra("key_reader_sdk_extrals", bundle);
                }
                context.startActivity(intent);
                return true;
            }
            intent.putExtra(str3, str);
            intent.putExtra("key_reader_sdk_format", str2);
            if (context != null) {
                intent.addFlags(1);
            }
            uriA = a(context, str);
            if (uriA == null) {
                return false;
            }
            intent.setDataAndType(uriA, "mtt/" + str2);
            intent.putExtra("loginType", d(context.getApplicationContext()));
            if (bundle != null) {
                intent.putExtra("key_reader_sdk_extrals", bundle);
            }
            context.startActivity(intent);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean a(Context context, String str, HashMap<String, String> map) {
        boolean z;
        Set<String> setKeySet;
        Uri uri = Uri.parse(str);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setFlags(268435456);
        intent.setDataAndType(uri, "video/*");
        if (map != null && (setKeySet = map.keySet()) != null) {
            for (String str2 : setKeySet) {
                String str3 = map.get(str2);
                if (!TextUtils.isEmpty(str3)) {
                    intent.putExtra(str2, str3);
                }
            }
        }
        try {
            intent.putExtra("loginType", d(context));
            intent.setComponent(new ComponentName(TbsConfig.APP_QB, "com.tencent.mtt.browser.video.H5VideoThrdcallActivity"));
            context.startActivity(intent);
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        if (!z) {
            try {
                intent.setComponent(null);
                context.startActivity(intent);
            } catch (Throwable th) {
                th.printStackTrace();
                return false;
            }
        }
        return true;
    }

    private static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        String strTrim = str.trim();
        int iIndexOf = strTrim.toLowerCase().indexOf("://");
        int iIndexOf2 = strTrim.toLowerCase().indexOf(46);
        if (iIndexOf <= 0 || iIndexOf2 <= 0 || iIndexOf <= iIndexOf2) {
            return strTrim.toLowerCase().contains("://");
        }
        return false;
    }

    public static boolean b(Context context) {
        return a(context).f3684a != -1;
    }

    public static boolean c(Context context) {
        a aVarA = a(context);
        boolean z = false;
        try {
            if (Long.valueOf(aVarA.d).longValue() >= 6001500) {
                z = true;
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        if (aVarA.f3685b >= 601500) {
            return true;
        }
        return z;
    }

    private static int d(Context context) {
        String str = context.getApplicationInfo().processName;
        if (str.equals(TbsConfig.APP_QQ)) {
            return 13;
        }
        if (str.equals(TbsConfig.APP_QZONE)) {
            return 14;
        }
        if (str.equals("com.tencent.WBlog")) {
            return 15;
        }
        return str.equals("com.tencent.mm") ? 24 : 26;
    }
}
