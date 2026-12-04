package com.vivo.push.util;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.tencent.smtt.sdk.TbsListener;
import com.vivo.push.z;
import com.xiaomi.mipush.sdk.Constants;
import java.security.PublicKey;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class y {
    private static Boolean c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String[] f4384a = {"com.vivo.push.sdk.RegistrationReceiver", "com.vivo.push.sdk.service.PushService", "com.vivo.push.sdk.service.CommonJobService"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String[] f4385b = {"android.permission.INTERNET", "android.permission.READ_PHONE_STATE", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WRITE_SETTINGS", "android.permission.VIBRATE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.ACCESS_WIFI_STATE", "android.permission.WAKE_LOCK", "android.permission.GET_ACCOUNTS", "com.bbk.account.permission.READ_ACCOUNTINFO", "android.permission.AUTHENTICATE_ACCOUNTS", "android.permission.MOUNT_UNMOUNT_FILESYSTEMS", "android.permission.GET_TASKS"};
    private static String[] d = {"com.vivo.push.sdk.service.CommandService", "com.vivo.push.sdk.service.CommonJobService"};
    private static String[] e = {"com.vivo.push.sdk.RegistrationReceiver"};
    private static String[] f = {"com.vivo.push.sdk.service.LinkProxyActivity"};

    public static boolean a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Boolean bool = c;
        if (bool != null) {
            return bool.booleanValue();
        }
        String strB = r.b(context);
        if (context != null && context.getPackageName().equals(strB)) {
            Boolean bool2 = true;
            c = bool2;
            return bool2.booleanValue();
        }
        if (context == null) {
            o.d("Utility", "isPushProcess context is null");
            return false;
        }
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        String str = null;
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null && runningAppProcesses.size() != 0) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    str = runningAppProcessInfo.processName;
                    break;
                }
            }
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Boolean boolValueOf = Boolean.valueOf(str.contains(":pushservice"));
        c = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public static long b(Context context) {
        String strB = r.b(context);
        if (TextUtils.isEmpty(strB)) {
            o.a("Utility", "systemPushPkgName is null");
            return -1L;
        }
        return a(context, strB);
    }

    public static long a(Context context, String str) {
        Object objB = b(context, str, "com.vivo.push.sdk_version");
        if (objB == null) {
            objB = b(context, str, "sdk_version");
        }
        if (objB != null) {
            try {
                return Long.parseLong(objB.toString());
            } catch (Exception e2) {
                e2.printStackTrace();
                o.a("Utility", "getSdkVersionCode error ", e2);
                return -1L;
            }
        }
        o.a("Utility", "getSdkVersionCode sdk version is null");
        return -1L;
    }

    public static String b(Context context, String str) {
        Object objB = b(context, str, "com.vivo.push.app_id");
        if (objB != null) {
            return objB.toString();
        }
        Object objB2 = b(context, str, Constants.APP_ID);
        return objB2 != null ? objB2.toString() : "";
    }

    private static Object b(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            Bundle bundle = applicationInfo != null ? applicationInfo.metaData : null;
            if (bundle != null) {
                return bundle.get(str2);
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static Object a(String str, String str2) throws Exception {
        Class<?> cls = Class.forName(str);
        return cls.getField(str2).get(cls);
    }

    public static void c(Context context) throws VivoPushException {
        String string;
        o.d("Utility", "check PushService AndroidManifest declearation !");
        String strB = r.b(context);
        boolean zC = r.c(context, context.getPackageName());
        boolean zD = r.d(context, context.getPackageName());
        boolean zB = r.b(context, context.getPackageName());
        if (zD) {
            f4384a = new String[]{"com.vivo.push.sdk.RegistrationReceiver", "com.vivo.push.sdk.service.PushService", "com.vivo.push.sdk.service.CommonJobService"};
            f4385b = new String[]{"android.permission.INTERNET", "android.permission.READ_PHONE_STATE", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WRITE_SETTINGS", "android.permission.VIBRATE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.ACCESS_WIFI_STATE", "android.permission.WAKE_LOCK", "android.permission.GET_ACCOUNTS", "com.bbk.account.permission.READ_ACCOUNTINFO", "android.permission.AUTHENTICATE_ACCOUNTS", "android.permission.MOUNT_UNMOUNT_FILESYSTEMS", "android.permission.GET_TASKS"};
            d = new String[]{"com.vivo.push.sdk.service.CommandService", "com.vivo.push.sdk.service.CommonJobService"};
            e = new String[]{"com.vivo.push.sdk.RegistrationReceiver"};
            f = new String[]{"com.vivo.push.sdk.service.LinkProxyActivity"};
        } else {
            if (!zB && !zC) {
                throw new VivoPushException("AndroidManifest.xml中receiver配置项错误，详见接入文档");
            }
            if (zB) {
                d = new String[]{"com.vivo.push.sdk.service.CommandClientService"};
                f = new String[]{"com.vivo.push.sdk.LinkProxyClientActivity"};
            } else {
                d = new String[]{"com.vivo.push.sdk.service.CommandService"};
                f = new String[]{"com.vivo.push.sdk.service.LinkProxyActivity"};
            }
            e = new String[0];
            f4384a = new String[0];
            if (zC) {
                f4385b = new String[]{"android.permission.INTERNET", "android.permission.WRITE_SETTINGS"};
            } else {
                f4385b = new String[]{"android.permission.INTERNET"};
            }
        }
        if (zC || zD) {
            long jA = a(context, context.getPackageName());
            long j = context.getPackageName().equals(strB) ? 1270L : 270L;
            if (jA == -1) {
                throw new VivoPushException("AndroidManifest.xml中未配置sdk_version");
            }
            if (jA != j) {
                throw new VivoPushException("AndroidManifest.xml中sdk_version配置项错误，请配置当前sdk_version版本为:" + j);
            }
        }
        g(context);
        f(context, strB);
        d(context, strB);
        e(context, strB);
        String packageName = context.getPackageName();
        Object objB = b(context, packageName, "com.vivo.push.api_key");
        if (objB != null) {
            string = objB.toString();
        } else {
            Object objB2 = b(context, packageName, "api_key");
            string = objB2 != null ? objB2.toString() : "";
        }
        if (TextUtils.isEmpty(string)) {
            throw new VivoPushException("com.vivo.push.api_key is null");
        }
        if (TextUtils.isEmpty(b(context, context.getPackageName()))) {
            throw new VivoPushException("com.vivo.push.app_id is null");
        }
        if ((zC || zD) && a(context, context.getPackageName()) == -1) {
            throw new VivoPushException("sdkversion is null");
        }
        if (zD) {
            a(context, "com.vivo.pushservice.action.METHOD", "com.vivo.push.sdk.RegistrationReceiver", true);
            a(context, "com.vivo.pushservice.action.PUSH_SERVICE", "com.vivo.push.sdk.service.PushService", false);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static void d(Context context, String str) throws VivoPushException {
        try {
            if (context.getPackageManager() == null) {
                throw new VivoPushException("localPackageManager is null");
            }
            ServiceInfo[] serviceInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4).services;
            if (serviceInfoArr == null) {
                throw new VivoPushException("serviceInfos is null");
            }
            for (String str2 : d) {
                a(str2, serviceInfoArr, str);
            }
        } catch (Exception e2) {
            throw new VivoPushException("error " + e2.getMessage());
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static void e(Context context, String str) throws VivoPushException {
        try {
            if (context.getPackageManager() == null) {
                throw new VivoPushException("localPackageManager is null");
            }
            ActivityInfo[] activityInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 1).activities;
            if (activityInfoArr == null) {
                throw new VivoPushException("activityInfos is null");
            }
            for (String str2 : f) {
                a(str2, activityInfoArr, str);
            }
        } catch (Exception e2) {
            throw new VivoPushException("error " + e2.getMessage());
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static void g(Context context) throws VivoPushException {
        int i;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                throw new VivoPushException("localPackageManager is null");
            }
            String[] strArr = packageManager.getPackageInfo(context.getPackageName(), Message.MESSAGE_BASE).requestedPermissions;
            if (strArr == null) {
                throw new VivoPushException("Permissions is null!");
            }
            for (String str : f4385b) {
                int length = strArr.length;
                while (true) {
                    if (i < length) {
                        i = str.equals(strArr[i]) ? 0 : i + 1;
                    } else {
                        throw new VivoPushException("permission : " + str + "  check fail : " + Arrays.toString(strArr));
                    }
                }
            }
        } catch (Exception e2) {
            throw new VivoPushException(e2.getMessage());
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static void a(String str, ComponentInfo[] componentInfoArr, String str2) throws VivoPushException {
        for (ComponentInfo componentInfo : componentInfoArr) {
            if (str.equals(componentInfo.name)) {
                if (!componentInfo.enabled) {
                    throw new VivoPushException(componentInfo.name + " module Push-SDK need is illegitmacy !");
                }
                a(componentInfo, str2);
                return;
            }
        }
        throw new VivoPushException(str + " module Push-SDK need is not exist");
    }

    private static void a(ComponentInfo componentInfo, String str) throws VivoPushException {
        if (componentInfo.applicationInfo.packageName.equals(str)) {
            return;
        }
        for (String str2 : f4384a) {
            if (str2.equals(componentInfo.name) && !componentInfo.processName.contains(":pushservice")) {
                throw new VivoPushException("module : " + componentInfo.name + " process :" + componentInfo.processName + "  check process fail");
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static void f(Context context, String str) throws VivoPushException {
        try {
            if (context.getPackageManager() == null) {
                throw new VivoPushException("localPackageManager is null");
            }
            ActivityInfo[] activityInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 2).receivers;
            if (activityInfoArr == null) {
                throw new VivoPushException("receivers is null");
            }
            for (String str2 : e) {
                a(str2, activityInfoArr, str);
            }
        } catch (Exception e2) {
            throw new VivoPushException(e2.getMessage());
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static void a(Context context, String str, String str2, boolean z) throws VivoPushException {
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                throw new VivoPushException("localPackageManager is null");
            }
            if (z) {
                List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 576);
                if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.size() <= 0) {
                    throw new VivoPushException("checkModule " + intent + " has no receivers");
                }
                Iterator<ResolveInfo> it = listQueryBroadcastReceivers.iterator();
                while (it.hasNext()) {
                    if (str2.equals(it.next().activityInfo.name)) {
                        return;
                    }
                }
                throw new VivoPushException(str2 + " is missing");
            }
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 576);
            if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
                throw new VivoPushException("checkModule " + intent + " has no services");
            }
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (str2.equals(resolveInfo.serviceInfo.name)) {
                    if (resolveInfo.serviceInfo.exported) {
                        return;
                    }
                    throw new VivoPushException(resolveInfo.serviceInfo.name + " exported is false");
                }
            }
            throw new VivoPushException(str2 + " is missing");
        } catch (Exception e2) {
            o.a("Utility", "error  " + e2.getMessage());
            throw new VivoPushException("checkModule error" + e2.getMessage());
        }
    }

    public static String b(String str, String str2) {
        String str3;
        try {
            str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Exception e2) {
            e2.printStackTrace();
            str3 = str2;
        }
        return (str3 == null || str3.length() == 0) ? str2 : str3;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static PublicKey d(Context context) {
        Cursor cursorQuery = context.getContentResolver().query(z.f4392a, null, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        while (cursorQuery.moveToNext()) {
            try {
                try {
                    if ("pushkey".equals(cursorQuery.getString(cursorQuery.getColumnIndex("name")))) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                        o.d("Utility", "result key : " + string);
                        PublicKey publicKeyA = s.a(string);
                        try {
                            cursorQuery.close();
                        } catch (Exception unused) {
                        }
                        return publicKeyA;
                    }
                } catch (Throwable th) {
                    try {
                        cursorQuery.close();
                    } catch (Exception unused2) {
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        try {
            cursorQuery.close();
        } catch (Exception unused3) {
        }
        return null;
    }

    public static boolean c(Context context, String str) {
        PackageManager packageManager;
        List<ApplicationInfo> installedApplications;
        if (context == null || (packageManager = context.getPackageManager()) == null || (installedApplications = packageManager.getInstalledApplications(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT)) == null) {
            return false;
        }
        String packageName = context.getPackageName();
        for (ApplicationInfo applicationInfo : installedApplications) {
            String str2 = applicationInfo.packageName;
            if (packageName.equals(str2) || str.equals(str2)) {
                if ((applicationInfo.flags & 129) != 0) {
                    o.d("Utility", " matching " + str2 + " is system app");
                    return true;
                }
            }
        }
        return false;
    }

    public static void a(Context context, Intent intent) {
        String strB = r.b(context);
        String stringExtra = intent.getStringExtra("client_pkgname");
        if (TextUtils.isEmpty(strB)) {
            o.a("Utility", "illegality abe adapter : push pkg is null");
            return;
        }
        if (TextUtils.isEmpty(stringExtra)) {
            o.a("Utility", "illegality abe adapter : src pkg is null");
            return;
        }
        if (strB.equals(context.getPackageName())) {
            o.a("Utility", "illegality abe adapter : abe is not pushservice");
            return;
        }
        if (!strB.equals(stringExtra)) {
            o.d("Utility", "proxy to core : intent pkg : " + intent.getPackage() + " ; src pkg : " + stringExtra + " ; push pkg : " + strB);
            intent.setPackage(strB);
            intent.setClassName(strB, "com.vivo.push.sdk.service.PushService");
            context.startService(intent);
            return;
        }
        o.a("Utility", "illegality abe adapter : pushPkg = " + strB + " ; srcPkg = " + stringExtra);
    }

    public static boolean e(Context context) {
        Cursor cursor = null;
        try {
            try {
                try {
                    if (context == null) {
                        o.a("Utility", "context is null");
                        return false;
                    }
                    String packageName = context.getPackageName();
                    Cursor cursorQuery = context.getContentResolver().query(z.f4393b, null, "pushVersion = ? and appPkgName = ? and appCode = ? ", new String[]{"270", packageName, String.valueOf(context.getPackageManager().getPackageInfo(packageName, 0).versionCode)}, null);
                    if (cursorQuery == null) {
                        o.a("Utility", "cursor is null");
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Exception e2) {
                                o.a("Utility", "close", e2);
                            }
                        }
                        return false;
                    }
                    if (!cursorQuery.moveToFirst() || (cursorQuery.getInt(cursorQuery.getColumnIndex("permission")) & 1) == 0) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return false;
                    }
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Exception e3) {
                            o.a("Utility", "close", e3);
                        }
                    }
                    return true;
                } catch (Exception e4) {
                    o.a("Utility", "isSupport", e4);
                    if (0 != 0) {
                        cursor.close();
                    }
                }
            } catch (Exception e5) {
                o.a("Utility", "close", e5);
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    cursor.close();
                } catch (Exception e6) {
                    o.a("Utility", "close", e6);
                }
            }
            throw th;
        }
    }

    public static boolean a(Context context, String str, String str2) {
        Cursor cursor = null;
        try {
            try {
                try {
                    if (context == null) {
                        o.a("Utility", "context is null");
                        return false;
                    }
                    Cursor cursorQuery = context.getContentResolver().query(z.c, null, "appPkgName = ? and regId = ? ", new String[]{str, str2}, null);
                    if (cursorQuery == null) {
                        o.a("Utility", "cursor is null");
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Exception e2) {
                                o.a("Utility", "close", e2);
                            }
                        }
                        return false;
                    }
                    if (!cursorQuery.moveToFirst()) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return false;
                    }
                    boolean z = Boolean.parseBoolean(cursorQuery.getString(cursorQuery.getColumnIndex("clientState")));
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Exception e3) {
                            o.a("Utility", "close", e3);
                        }
                    }
                    return z;
                } catch (Exception e4) {
                    o.a("Utility", "isOverdue", e4);
                    if (0 != 0) {
                        cursor.close();
                    }
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        cursor.close();
                    } catch (Exception e5) {
                        o.a("Utility", "close", e5);
                    }
                }
                throw th;
            }
        } catch (Exception e6) {
            o.a("Utility", "close", e6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.database.Cursor] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Map<String, String> f(Context context) throws Throwable {
        Throwable th;
        Exception e2;
        Cursor cursorQuery;
        try {
            try {
                if (context == 0) {
                    o.a("Utility", "getDebugInfo error : context is null");
                    return null;
                }
                cursorQuery = context.getContentResolver().query(z.d, null, null, null, null);
                try {
                    if (cursorQuery == null) {
                        o.a("Utility", "cursor is null");
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Exception e3) {
                                o.a("Utility", "close", e3);
                            }
                        }
                        return null;
                    }
                    HashMap map = new HashMap();
                    while (cursorQuery.moveToNext()) {
                        int columnCount = cursorQuery.getColumnCount();
                        for (int i = 0; i < columnCount; i++) {
                            map.put(cursorQuery.getColumnName(i), cursorQuery.getString(i));
                        }
                    }
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Exception e4) {
                            o.a("Utility", "close", e4);
                        }
                    }
                    return map;
                } catch (Exception e5) {
                    e2 = e5;
                    o.a("Utility", "isOverdue", e2);
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Exception e6) {
                            o.a("Utility", "close", e6);
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                if (context != 0) {
                    try {
                        context.close();
                    } catch (Exception e7) {
                        o.a("Utility", "close", e7);
                    }
                }
                throw th;
            }
        } catch (Exception e8) {
            e2 = e8;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            context = 0;
            if (context != 0) {
                context.close();
            }
            throw th;
        }
    }
}
