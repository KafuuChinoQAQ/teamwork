package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.bugly.Bugly;
import com.tencent.smtt.utils.TbsLog;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public class TbsShareManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f3648a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f3649b = false;
    private static String c = null;
    private static String d = null;
    private static int e = 0;
    private static String f = null;
    private static boolean g = false;
    private static boolean h = false;
    private static boolean i = false;
    private static String j = null;
    private static boolean k = false;
    private static boolean l = false;
    public static boolean mHasQueryed = false;

    static int a(Context context, boolean z) {
        b(context, z);
        return e;
    }

    static String a() {
        return d;
    }

    static void a(Context context) {
        TbsLog.i("TbsShareManager", "shareTbsCore #1");
        try {
            TbsLinuxToolsJni tbsLinuxToolsJni = new TbsLinuxToolsJni(context);
            a(context, tbsLinuxToolsJni, aq.a().q(context));
            File fileR = aq.a().r(context);
            TbsLog.i("TbsShareManager", "shareTbsCore tbsShareDir is " + fileR.getAbsolutePath());
            tbsLinuxToolsJni.a(fileR.getAbsolutePath(), "755");
        } catch (Throwable th) {
            TbsLog.i("TbsShareManager", "shareTbsCore tbsShareDir error is " + th.getMessage() + " ## " + th.getCause());
            th.printStackTrace();
        }
    }

    private static void a(Context context, int i2) {
        File backupDecoupleCoreFile;
        String str;
        StringBuilder sb;
        String str2;
        if (TbsPVConfig.getInstance(f3648a).isDisableHostBackupCore()) {
            return;
        }
        String[] strArr = {TbsConfig.APP_DEMO, "com.tencent.mm", TbsConfig.APP_QQ, TbsConfig.APP_QZONE, context.getPackageName()};
        TbsLog.i("TbsShareManager", "find host backup core to unzip #1" + Log.getStackTraceString(new Throwable()));
        for (String str3 : strArr) {
            if (i2 == getBackupCoreVersion(context, str3)) {
                if (aq.a().f(getPackageContext(context, str3, false))) {
                    backupDecoupleCoreFile = getBackupCoreFile(context, str3);
                    if (com.tencent.smtt.utils.a.a(context, backupDecoupleCoreFile, 0L, i2)) {
                        str = "TbsShareManager";
                        sb = new StringBuilder();
                        str2 = "find host backup core to unzip normal coreVersion is ";
                        sb.append(str2);
                        sb.append(i2);
                        sb.append(" packageName is ");
                        sb.append(str3);
                        TbsLog.i(str, sb.toString());
                        aq.a().b(context, backupDecoupleCoreFile, i2);
                        return;
                    }
                } else {
                    continue;
                }
            } else {
                if (i2 == getBackupDecoupleCoreVersion(context, str3) && aq.a().f(getPackageContext(context, str3, false))) {
                    backupDecoupleCoreFile = getBackupDecoupleCoreFile(context, str3);
                    if (com.tencent.smtt.utils.a.a(context, backupDecoupleCoreFile, 0L, i2)) {
                        str = "TbsShareManager";
                        sb = new StringBuilder();
                        str2 = "find host backup core to unzip decouple coreVersion is ";
                        sb.append(str2);
                        sb.append(i2);
                        sb.append(" packageName is ");
                        sb.append(str3);
                        TbsLog.i(str, sb.toString());
                        aq.a().b(context, backupDecoupleCoreFile, i2);
                        return;
                    }
                }
            }
        }
    }

    private static void a(Context context, TbsLinuxToolsJni tbsLinuxToolsJni, File file) {
        String absolutePath;
        String str;
        TbsLog.i("TbsShareManager", "shareAllDirsAndFiles #1");
        if (file != null && file.exists() && file.isDirectory()) {
            TbsLog.i("TbsShareManager", "shareAllDirsAndFiles dir is " + file.getAbsolutePath());
            tbsLinuxToolsJni.a(file.getAbsolutePath(), "755");
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    if (file2.getAbsolutePath().indexOf(".so") > 0) {
                        absolutePath = file2.getAbsolutePath();
                        str = "755";
                    } else {
                        absolutePath = file2.getAbsolutePath();
                        str = "644";
                    }
                    tbsLinuxToolsJni.a(absolutePath, str);
                } else if (file2.isDirectory()) {
                    a(context, tbsLinuxToolsJni, file2);
                } else {
                    TbsLog.e("TbsShareManager", "unknown file type.", true);
                }
            }
        }
    }

    static void b(Context context) {
        try {
            a(context, new TbsLinuxToolsJni(context), aq.a().p(context));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    static boolean b(Context context, boolean z) {
        if (i(context)) {
            return true;
        }
        if (!z) {
            return false;
        }
        QbSdk.a(context, "TbsShareManager::isShareTbsCoreAvailable forceSysWebViewInner!");
        return false;
    }

    static String c(Context context) {
        j(context);
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static void c(Context context, boolean z) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        bufferedOutputStream = null;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            File tbsShareFile = getTbsShareFile(context, "core_info");
            if (tbsShareFile == null) {
                return;
            }
            bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                properties.setProperty("core_disabled", String.valueOf(false));
                if (z) {
                    String absolutePath = aq.a().q(context).getAbsolutePath();
                    String packageName = context.getApplicationContext().getPackageName();
                    int iB = com.tencent.smtt.utils.b.b(context);
                    properties.setProperty("core_packagename", packageName);
                    properties.setProperty("core_path", absolutePath);
                    properties.setProperty("app_version", String.valueOf(iB));
                }
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(tbsShareFile));
                try {
                    properties.store(bufferedOutputStream, (String) null);
                    try {
                        bufferedInputStream.close();
                    } catch (Exception unused) {
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream2 = bufferedInputStream;
                    try {
                        th.printStackTrace();
                        if (bufferedInputStream2 != null) {
                            try {
                                bufferedInputStream2.close();
                            } catch (Exception unused2) {
                            }
                        }
                        if (bufferedOutputStream == null) {
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedInputStream = bufferedInputStream2;
                        bufferedOutputStream2 = bufferedOutputStream;
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        if (bufferedOutputStream2 == null) {
                            throw th;
                        }
                        bufferedOutputStream2.close();
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                bufferedOutputStream.close();
                return;
            } catch (Exception unused3) {
                return;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedOutputStream = null;
        }
        if (bufferedInputStream != null) {
            bufferedInputStream.close();
        }
        if (bufferedOutputStream2 == null) {
            throw th;
        }
        bufferedOutputStream2.close();
        throw th;
    }

    static int d(Context context) {
        return a(context, true);
    }

    private static String[] d(Context context, boolean z) {
        if (QbSdk.getOnlyDownload()) {
            return new String[]{context.getApplicationContext().getPackageName()};
        }
        return z ? new String[]{context.getApplicationContext().getPackageName()} : getCoreProviderAppList();
    }

    static Context e(Context context) {
        j(context);
        String str = f;
        Context context2 = null;
        if (str != null) {
            Context packageContext = getPackageContext(context, str, true);
            if (aq.a().f(packageContext)) {
                context2 = packageContext;
            }
        }
        return c != null ? f3648a : context2;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3 */
    static synchronized String f(Context context) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        try {
            try {
                try {
                    File tbsShareFile = getTbsShareFile(context, "core_info");
                    if (tbsShareFile == null) {
                        return null;
                    }
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                    try {
                        Properties properties = new Properties();
                        properties.load(bufferedInputStream);
                        String property = properties.getProperty("core_packagename", "");
                        if ("".equals(property)) {
                            try {
                                bufferedInputStream.close();
                            } catch (Exception unused) {
                            }
                            return null;
                        }
                        try {
                            bufferedInputStream.close();
                        } catch (Exception unused2) {
                        }
                        return property;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (context != 0) {
                        try {
                            context.close();
                        } catch (Exception unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                context = 0;
                if (context != 0) {
                    context.close();
                }
                throw th;
            }
            th.printStackTrace();
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (Exception unused4) {
                }
            }
            return null;
        } catch (Throwable th5) {
            throw th5;
        }
    }

    public static int findCoreForThirdPartyApp(Context context) {
        String str;
        String str2;
        n(context);
        TbsLog.i("TbsShareManager", "core_info mAvailableCoreVersion is " + e + " mAvailableCorePath is " + d + " mSrcPackageName is " + f);
        if (f == null) {
            TbsLog.e("TbsShareManager", "mSrcPackageName is null !!!");
        }
        String str3 = f;
        if (str3 == null || !str3.equals("AppDefined")) {
            if (!k(context) && !l(context)) {
                e = 0;
                d = null;
                f = null;
                str = "TbsShareManager";
                str2 = "core_info error checkCoreInfo is false and checkCoreInOthers is false ";
                TbsLog.i(str, str2);
            }
        } else if (e != aq.a().a(c)) {
            e = 0;
            d = null;
            f = null;
            str = "TbsShareManager";
            str2 = "check AppDefined core is error src is " + e + " dest is " + aq.a().a(c);
            TbsLog.i(str, str2);
        }
        if (e > 0) {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if ((!("com.tencent.android.qqdownloader".equals(applicationInfo.packageName) || "com.jd.jrapp".equals(applicationInfo.packageName)) ? QbSdk.a(context, e) : false) || g) {
                e = 0;
                d = null;
                f = null;
                TbsLog.i("TbsShareManager", "core_info error QbSdk.isX5Disabled ");
            }
        }
        return e;
    }

    public static boolean forceLoadX5FromTBSDemo(Context context) throws Throwable {
        int sharedTbsCoreVersion;
        if (context == null || aq.a().a(context, (File[]) null) || (sharedTbsCoreVersion = getSharedTbsCoreVersion(context, TbsConfig.APP_DEMO)) <= 0) {
            return false;
        }
        writeProperties(context, Integer.toString(sharedTbsCoreVersion), TbsConfig.APP_DEMO, aq.a().q(getPackageContext(context, TbsConfig.APP_DEMO, true)).getAbsolutePath(), "1");
        return true;
    }

    public static void forceToLoadX5ForThirdApp(Context context, boolean z) throws Throwable {
        File fileR;
        int iA;
        try {
            if (QbSdk.isNeedInitX5FirstTime() && isThirdPartyApp(context) && !QbSdk.getOnlyDownload() && (fileR = aq.a().r(context)) != null) {
                if (z && new File(fileR, "core_info").exists()) {
                    return;
                }
                if (c != null && (iA = aq.a().a(c)) > 0) {
                    d = c;
                    f = "AppDefined";
                    e = iA;
                    TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #1 -- mAvailableCoreVersion: " + e + " " + Log.getStackTraceString(new Throwable("#")));
                    writeProperties(context, Integer.toString(e), f, d, Integer.toString(1));
                    return;
                }
                TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #1");
                int iH = h(context);
                int i2 = aq.a().i(context);
                TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromConfig is " + iH);
                TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromCoreShare is " + i2);
                String[] coreProviderAppList = getCoreProviderAppList();
                for (String str : coreProviderAppList) {
                    int coreShareDecoupleCoreVersion = getCoreShareDecoupleCoreVersion(context, str);
                    if (coreShareDecoupleCoreVersion >= iH && coreShareDecoupleCoreVersion >= i2 && coreShareDecoupleCoreVersion > 0) {
                        d = aq.a().c(context, getPackageContext(context, str, true)).getAbsolutePath();
                        f = str;
                        e = coreShareDecoupleCoreVersion;
                        TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #2 -- mAvailableCoreVersion: " + e + " " + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            int iB = com.tencent.smtt.utils.b.b(context);
                            TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #2");
                            writeProperties(context, Integer.toString(e), f, d, Integer.toString(iB));
                            return;
                        } else {
                            e = 0;
                            d = null;
                            f = null;
                        }
                    }
                }
                for (String str2 : coreProviderAppList) {
                    int sharedTbsCoreVersion = getSharedTbsCoreVersion(context, str2);
                    if (sharedTbsCoreVersion >= iH && sharedTbsCoreVersion >= i2 && sharedTbsCoreVersion > 0) {
                        d = aq.a().b(context, getPackageContext(context, str2, true)).getAbsolutePath();
                        f = str2;
                        e = sharedTbsCoreVersion;
                        TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #3 -- mAvailableCoreVersion: " + e + " " + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            writeProperties(context, Integer.toString(e), f, d, Integer.toString(com.tencent.smtt.utils.b.b(context)));
                            return;
                        } else {
                            e = 0;
                            d = null;
                            f = null;
                        }
                    }
                }
                if (TbsPVConfig.getInstance(f3648a).isDisableHostBackupCore()) {
                    return;
                }
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    TbsLog.i("TbsShareManager", "in mainthread so do not find host backup core to install ");
                    return;
                }
                for (String str3 : coreProviderAppList) {
                    int backupCoreVersion = getBackupCoreVersion(context, str3);
                    if (backupCoreVersion >= iH && backupCoreVersion >= i2 && backupCoreVersion > 0) {
                        TbsLog.i("TbsShareManager", "find host backup core to unzip forceload coreVersion is " + backupCoreVersion + " packageName is " + str3);
                        aq.a().a(context, getBackupCoreFile(context, str3), backupCoreVersion);
                        TbsLog.i("TbsShareManager", "find host backup core to unzip forceload after unzip ");
                        return;
                    }
                    int backupDecoupleCoreVersion = getBackupDecoupleCoreVersion(context, str3);
                    if (backupDecoupleCoreVersion >= iH && backupDecoupleCoreVersion >= i2 && backupDecoupleCoreVersion > 0) {
                        TbsLog.i("TbsShareManager", "find host backup core to unzip forceload decouple coreVersion is " + backupDecoupleCoreVersion + " packageName is " + str3);
                        aq.a().a(context, getBackupCoreFile(context, str3), backupDecoupleCoreVersion);
                        TbsLog.i("TbsShareManager", "find host backup decouple core to unzip forceload after unzip ");
                        return;
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    static String g(Context context) {
        try {
            n(context);
            if (d != null && !TextUtils.isEmpty(d)) {
                return d + File.separator + "res.apk";
            }
            return null;
        } catch (Throwable th) {
            Log.e("", "getTbsResourcesPath exception: " + Log.getStackTraceString(th));
            return null;
        }
    }

    public static File getBackupCoreFile(Context context, String str) {
        try {
            File file = new File(new File(com.tencent.smtt.utils.k.a(getPackageContext(context, str, false), 4)), "x5.tbs.org");
            if (file.exists()) {
                return file;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int getBackupCoreVersion(Context context, String str) {
        try {
            File file = new File(new File(com.tencent.smtt.utils.k.a(getPackageContext(context, str, false), 4)), "x5.tbs.org");
            if (file.exists()) {
                return com.tencent.smtt.utils.a.b(file);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static File getBackupDecoupleCoreFile(Context context, String str) {
        try {
            File file = new File(new File(com.tencent.smtt.utils.k.a(getPackageContext(context, str, true), 4)), "x5.tbs.decouple");
            if (file.exists()) {
                return file;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int getBackupDecoupleCoreVersion(Context context, String str) {
        try {
            File file = new File(new File(com.tencent.smtt.utils.k.a(getPackageContext(context, str, false), 4)), "x5.tbs.decouple");
            if (file.exists()) {
                return com.tencent.smtt.utils.a.b(file);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static boolean getCoreDisabled() {
        return g;
    }

    public static boolean getCoreFormOwn() {
        return k;
    }

    public static String[] getCoreProviderAppList() {
        return new String[]{TbsConfig.APP_DEMO, "com.tencent.mm", TbsConfig.APP_QQ, TbsConfig.APP_QZONE};
    }

    public static int getCoreShareDecoupleCoreVersion(Context context, String str) {
        Context packageContext = getPackageContext(context, str, true);
        if (packageContext != null) {
            return aq.a().h(packageContext);
        }
        return 0;
    }

    public static String getHostCorePathAppDefined() {
        return c;
    }

    public static long getHostCoreVersions(Context context) {
        long sharedTbsCoreVersion;
        long sharedTbsCoreVersion2;
        long j2;
        long j3 = 0;
        for (String str : getCoreProviderAppList()) {
            if (str.equalsIgnoreCase("com.tencent.mm")) {
                sharedTbsCoreVersion2 = getSharedTbsCoreVersion(context, str);
                j2 = 10000000000L;
            } else {
                if (str.equalsIgnoreCase(TbsConfig.APP_QQ)) {
                    sharedTbsCoreVersion2 = getSharedTbsCoreVersion(context, str);
                    j2 = 100000;
                } else if (str.equalsIgnoreCase(TbsConfig.APP_QZONE)) {
                    sharedTbsCoreVersion = getSharedTbsCoreVersion(context, str);
                    j3 += sharedTbsCoreVersion;
                }
            }
            sharedTbsCoreVersion = sharedTbsCoreVersion2 * j2;
            j3 += sharedTbsCoreVersion;
        }
        return j3;
    }

    public static Context getPackageContext(Context context, String str, boolean z) {
        if (z) {
            try {
                if (!context.getPackageName().equals(str) && TbsPVConfig.getInstance(context).isEnableNoCoreGray()) {
                    TbsLog.i("TbsShareManager", "gray no core app,skip get context");
                    return null;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            } catch (Exception e2) {
                e2.printStackTrace();
                return null;
            }
        }
        return context.createPackageContext(str, 2);
    }

    public static int getSharedTbsCoreVersion(Context context, String str) {
        Context packageContext = getPackageContext(context, str, true);
        if (packageContext != null) {
            return aq.a().i(packageContext);
        }
        return 0;
    }

    public static File getTbsShareFile(Context context, String str) {
        File fileR = aq.a().r(context);
        if (fileR == null) {
            return null;
        }
        File file = new File(fileR, str);
        if (file.exists()) {
            return file;
        }
        try {
            file.createNewFile();
            return file;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3 */
    static synchronized int h(Context context) {
        Throwable th;
        Throwable th2;
        BufferedInputStream bufferedInputStream;
        TbsLog.i("TbsShareManager", "readCoreVersionFromConfig #1");
        try {
            try {
                File tbsShareFile = getTbsShareFile(context, "core_info");
                if (tbsShareFile == null) {
                    TbsLog.i("TbsShareManager", "readCoreVersionFromConfig #2");
                    return 0;
                }
                bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    String property = properties.getProperty("core_version", "");
                    if ("".equals(property)) {
                        TbsLog.i("TbsShareManager", "readCoreVersionFromConfig #4");
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        return 0;
                    }
                    TbsLog.i("TbsShareManager", "readCoreVersionFromConfig #3");
                    int iMax = Math.max(Integer.parseInt(property), 0);
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    return iMax;
                } catch (Throwable th3) {
                    th2 = th3;
                    th2.printStackTrace();
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    }
                    TbsLog.i("TbsShareManager", "readCoreVersionFromConfig #5");
                    return -2;
                }
                throw th;
            } catch (Throwable th4) {
                th = th4;
                if (context != 0) {
                    try {
                        context.close();
                    } catch (Exception e5) {
                        e5.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            context = 0;
            if (context != 0) {
                context.close();
            }
            throw th;
        }
    }

    static boolean i(Context context) {
        try {
            if (e == 0) {
                findCoreForThirdPartyApp(context);
            }
            if (e == 0) {
                TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_NO_SHARE_X5CORE, null, new Object[0]);
                return false;
            }
            if (c == null) {
                if (e != 0 && getSharedTbsCoreVersion(context, f) == e) {
                    return true;
                }
            } else if (e != 0 && aq.a().a(c) == e) {
                return true;
            }
            if (l(context)) {
                return true;
            }
            TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_CORE_EXIST_NOT_LOAD, new Throwable("mAvailableCoreVersion=" + e + "; mSrcPackageName=" + f + "; getSharedTbsCoreVersion(ctx, mSrcPackageName) is " + getSharedTbsCoreVersion(context, f) + "; getHostCoreVersions is " + getHostCoreVersions(context)));
            d = null;
            e = 0;
            TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_CONFLICT_X5CORE, null, new Object[0]);
            QbSdk.a(context, "TbsShareManager::isShareTbsCoreAvailableInner forceSysWebViewInner!");
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_UNAVAIL_X5CORE, null, new Object[0]);
            return false;
        }
    }

    public static boolean isThirdPartyApp(Context context) {
        try {
            if (f3648a != null && f3648a.equals(context.getApplicationContext())) {
                return f3649b;
            }
            f3648a = context.getApplicationContext();
            String packageName = f3648a.getPackageName();
            for (String str : getCoreProviderAppList()) {
                if (packageName.equals(str)) {
                    f3649b = false;
                    return false;
                }
            }
            f3649b = true;
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    static boolean j(Context context) {
        return b(context, true);
    }

    private static boolean k(Context context) {
        String str = f;
        if (str == null) {
            return false;
        }
        return e == getSharedTbsCoreVersion(context, str) || e == getCoreShareDecoupleCoreVersion(context, f);
    }

    private static boolean l(Context context) {
        File fileC;
        if (QbSdk.getOnlyDownload()) {
            return false;
        }
        String[] coreProviderAppList = getCoreProviderAppList();
        for (String str : coreProviderAppList) {
            int i2 = e;
            if (i2 > 0 && i2 == getSharedTbsCoreVersion(context, str)) {
                Context packageContext = getPackageContext(context, str, true);
                if (aq.a().f(context)) {
                    fileC = aq.a().b(context, packageContext);
                    d = fileC.getAbsolutePath();
                    f = str;
                    return true;
                }
            }
        }
        for (String str2 : coreProviderAppList) {
            int i3 = e;
            if (i3 > 0 && i3 == getCoreShareDecoupleCoreVersion(context, str2)) {
                Context packageContext2 = getPackageContext(context, str2, true);
                if (aq.a().f(context)) {
                    fileC = aq.a().c(context, packageContext2);
                    d = fileC.getAbsolutePath();
                    f = str2;
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean m(Context context) throws Throwable {
        if (context == null) {
            return false;
        }
        writeProperties(context, Integer.toString(0), "", "", Integer.toString(0));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static void n(Context context) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        Throwable th2;
        if (l) {
            return;
        }
        synchronized (TbsShareManager.class) {
            if (l) {
                return;
            }
            try {
                File tbsShareFile = getTbsShareFile(context, "core_info");
                if (tbsShareFile == null) {
                    return;
                }
                bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                try {
                    try {
                        Properties properties = new Properties();
                        properties.load(bufferedInputStream);
                        String property = properties.getProperty("core_version", "");
                        if (!"".equals(property)) {
                            e = Math.max(Integer.parseInt(property), 0);
                            TbsLog.i("TbsShareManager", "loadProperties -- mAvailableCoreVersion: " + e + " " + Log.getStackTraceString(new Throwable("#")));
                        }
                        String property2 = properties.getProperty("core_packagename", "");
                        if (!"".equals(property2)) {
                            f = property2;
                        }
                        if (f != null && f3648a != null) {
                            if (f.equals(f3648a.getPackageName())) {
                                k = true;
                            } else {
                                k = false;
                            }
                        }
                        String property3 = properties.getProperty("core_path", "");
                        if (!"".equals(property3)) {
                            d = property3;
                        }
                        String property4 = properties.getProperty("app_version", "");
                        if (!"".equals(property4)) {
                            j = property4;
                        }
                        g = Boolean.parseBoolean(properties.getProperty("core_disabled", Bugly.SDK_IS_DEV));
                        l = true;
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e2) {
                            e = e2;
                            e.printStackTrace();
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        th2.printStackTrace();
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e3) {
                                e = e3;
                                e.printStackTrace();
                            }
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                bufferedInputStream = null;
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
                throw th;
            }
            th2.printStackTrace();
            if (bufferedInputStream != null) {
                bufferedInputStream.close();
            }
        }
    }

    public static void setHostCorePathAppDefined(String str) {
        c = str;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void writeCoreInfoForThirdPartyApp(Context context, int i2, boolean z) {
        try {
            TbsLog.i("TbsShareManager", "writeCoreInfoForThirdPartyApp coreVersion is " + i2);
            if (i2 == 0) {
                m(context);
                TbsDownloadConfig.getInstance(f3648a).setDownloadInterruptCode(-401);
                return;
            }
            int iH = h(context);
            TbsLog.i("TbsShareManager", "writeCoreInfoForThirdPartyApp coreVersionFromConfig is " + iH);
            if (iH < 0) {
                TbsDownloadConfig.getInstance(f3648a).setDownloadInterruptCode(-402);
                return;
            }
            if (i2 == iH) {
                if (d(context) == 0 && !z) {
                    a(context, i2);
                }
                c(context, z);
                TbsDownloadConfig.getInstance(f3648a).setDownloadInterruptCode(-403);
                return;
            }
            if (i2 < iH) {
                m(context);
                TbsDownloadConfig.getInstance(f3648a).setDownloadInterruptCode(-404);
                return;
            }
            int i3 = aq.a().i(context);
            TbsLog.i("TbsShareManager", "writeCoreInfoForThirdPartyApp coreVersionFromCoreShare is " + i3);
            if (i2 < i3) {
                m(context);
                TbsDownloadConfig.getInstance(f3648a).setDownloadInterruptCode(-404);
                return;
            }
            String[] strArrD = d(context, z);
            boolean z2 = true;
            if (c != null) {
                if (i2 == aq.a().a(c)) {
                    writeProperties(context, Integer.toString(i2), "AppDefined", c, Integer.toString(1));
                    try {
                        File tbsShareFile = getTbsShareFile(context, "core_info");
                        if (!i && tbsShareFile != null) {
                            TbsLinuxToolsJni tbsLinuxToolsJni = new TbsLinuxToolsJni(f3648a);
                            tbsLinuxToolsJni.a(tbsShareFile.getAbsolutePath(), "644");
                            tbsLinuxToolsJni.a(aq.a().r(context).getAbsolutePath(), "755");
                            i = true;
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    return;
                }
                if (i2 > aq.a().a(c)) {
                    for (String str : strArrD) {
                        if (i2 == getSharedTbsCoreVersion(context, str)) {
                            Context packageContext = getPackageContext(context, str, true);
                            String absolutePath = aq.a().q(packageContext).getAbsolutePath();
                            com.tencent.smtt.utils.b.b(context);
                            if (aq.a().f(packageContext)) {
                                try {
                                    com.tencent.smtt.utils.k.a(new File(absolutePath), new File(c), new bh());
                                    writeProperties(context, Integer.toString(i2), "AppDefined", c, Integer.toString(1));
                                    File tbsShareFile2 = getTbsShareFile(context, "core_info");
                                    if (!i && tbsShareFile2 != null) {
                                        TbsLinuxToolsJni tbsLinuxToolsJni2 = new TbsLinuxToolsJni(f3648a);
                                        tbsLinuxToolsJni2.a(tbsShareFile2.getAbsolutePath(), "644");
                                        tbsLinuxToolsJni2.a(aq.a().r(context).getAbsolutePath(), "755");
                                        i = true;
                                    }
                                } catch (Throwable th2) {
                                    th2.printStackTrace();
                                }
                                return;
                            }
                        }
                    }
                }
                throw th;
            }
            int length = strArrD.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    z2 = false;
                    break;
                }
                String str2 = strArrD[i4];
                if (i2 == getSharedTbsCoreVersion(context, str2)) {
                    Context packageContext2 = getPackageContext(context, str2, true);
                    String absolutePath2 = aq.a().q(packageContext2).getAbsolutePath();
                    int iB = com.tencent.smtt.utils.b.b(context);
                    if (aq.a().f(packageContext2)) {
                        if (!str2.equals(context.getApplicationContext().getPackageName())) {
                            TbsLog.i("TbsShareManager", "thirdAPP pre--> delete old core_share Directory:" + i2);
                            try {
                                com.tencent.smtt.utils.k.b(aq.a().q(context));
                                TbsLog.i("TbsShareManager", "thirdAPP success--> delete old core_share Directory");
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                        writeProperties(context, Integer.toString(i2), str2, absolutePath2, Integer.toString(iB));
                        try {
                            File tbsShareFile3 = getTbsShareFile(context, "core_info");
                            if (!i && tbsShareFile3 != null) {
                                TbsLinuxToolsJni tbsLinuxToolsJni3 = new TbsLinuxToolsJni(f3648a);
                                tbsLinuxToolsJni3.a(tbsShareFile3.getAbsolutePath(), "644");
                                tbsLinuxToolsJni3.a(aq.a().r(context).getAbsolutePath(), "755");
                                i = true;
                                break;
                            }
                            break;
                            break;
                        } catch (Throwable th4) {
                            th = th4;
                            th.printStackTrace();
                        }
                    } else {
                        i4++;
                    }
                } else {
                    if (i2 == getCoreShareDecoupleCoreVersion(context, str2)) {
                        Context packageContext3 = getPackageContext(context, str2, true);
                        String absolutePath3 = aq.a().p(packageContext3).getAbsolutePath();
                        int iB2 = com.tencent.smtt.utils.b.b(context);
                        if (aq.a().f(packageContext3)) {
                            if (!str2.equals(context.getApplicationContext().getPackageName())) {
                                TbsLog.i("TbsShareManager", "thirdAPP pre--> delete old core_share Directory:" + i2);
                                try {
                                    com.tencent.smtt.utils.k.b(aq.a().q(context));
                                    TbsLog.i("TbsShareManager", "thirdAPP success--> delete old core_share Directory");
                                } catch (Throwable th5) {
                                    th5.printStackTrace();
                                }
                            }
                            writeProperties(context, Integer.toString(i2), str2, absolutePath3, Integer.toString(iB2));
                            try {
                                File tbsShareFile4 = getTbsShareFile(context, "core_info");
                                if (!i && tbsShareFile4 != null) {
                                    TbsLinuxToolsJni tbsLinuxToolsJni4 = new TbsLinuxToolsJni(f3648a);
                                    tbsLinuxToolsJni4.a(tbsShareFile4.getAbsolutePath(), "644");
                                    tbsLinuxToolsJni4.a(aq.a().r(context).getAbsolutePath(), "755");
                                    i = true;
                                    break;
                                }
                                break;
                                break;
                            } catch (Throwable th6) {
                                th = th6;
                                th.printStackTrace();
                            }
                        }
                    } else {
                        continue;
                    }
                    i4++;
                }
            }
            if (!z2 && !z) {
                a(context, i2);
            }
        } catch (Throwable th7) {
            throw th7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[SYNTHETIC] */
    public static void writeProperties(Context context, String str, String str2, String str3, String str4) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        int i2;
        TbsLog.i("TbsShareManager", "writeProperties coreVersion is " + str + " corePackageName is " + str2 + " corePath is " + str3);
        StringBuilder sb = new StringBuilder();
        sb.append("writeProperties -- stack: ");
        sb.append(Log.getStackTraceString(new Throwable("#")));
        TbsLog.i("TbsShareManager", sb.toString());
        BufferedInputStream bufferedInputStream2 = null;
        bufferedOutputStream = null;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                File tbsShareFile = getTbsShareFile(context, "core_info");
                if (tbsShareFile == null) {
                    TbsDownloadConfig.getInstance(f3648a).setDownloadInterruptCode(-405);
                    return;
                }
                bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    try {
                        i2 = Integer.parseInt(str);
                    } catch (Exception unused) {
                        i2 = 0;
                    }
                    if (i2 != 0) {
                        properties.setProperty("core_version", str);
                        properties.setProperty("core_disabled", String.valueOf(false));
                        properties.setProperty("core_packagename", str2);
                        properties.setProperty("core_path", str3);
                        properties.setProperty("app_version", str4);
                    } else {
                        properties.setProperty("core_disabled", String.valueOf(true));
                    }
                    BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(new FileOutputStream(tbsShareFile));
                    try {
                        properties.store(bufferedOutputStream3, (String) null);
                        l = false;
                        TbsDownloadConfig.getInstance(f3648a).setDownloadInterruptCode(-406);
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        bufferedOutputStream3.close();
                    } catch (Throwable th) {
                        bufferedInputStream2 = bufferedInputStream;
                        bufferedOutputStream = bufferedOutputStream3;
                        th = th;
                        try {
                            th.printStackTrace();
                            if (bufferedInputStream2 != null) {
                                try {
                                    bufferedInputStream2.close();
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                            }
                            if (bufferedOutputStream == null) {
                            } else {
                                bufferedOutputStream.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedInputStream = bufferedInputStream2;
                            bufferedOutputStream2 = bufferedOutputStream;
                            if (bufferedInputStream != null) {
                                bufferedInputStream.close();
                            }
                            if (bufferedOutputStream2 != null) {
                                throw th;
                            }
                            bufferedOutputStream2.close();
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedOutputStream = null;
                    bufferedInputStream2 = bufferedInputStream;
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedOutputStream = null;
        }
    }
}
