package com.huawei.hms.support.api.push.a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f2869a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f2870b = new Object();

    private static boolean c(Context context) {
        if (com.huawei.hms.support.log.a.a()) {
            com.huawei.hms.support.log.a.a("CommFun", "existFrameworkPush:" + f2869a);
        }
        try {
            if (!new File("/system/framework/hwpush.jar").isFile()) {
                return false;
            }
            if (com.huawei.hms.support.log.a.a()) {
                com.huawei.hms.support.log.a.a("CommFun", "push jarFile is exist");
            }
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent().setClassName("android", "com.huawei.android.pushagentproxy.PushService"), TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            if (listQueryIntentServices != null && !listQueryIntentServices.isEmpty()) {
                if (!com.huawei.hms.support.log.a.b()) {
                    return true;
                }
                com.huawei.hms.support.log.a.b("CommFun", "framework push exist, use framework push first");
                return true;
            }
            if (com.huawei.hms.support.log.a.b()) {
                com.huawei.hms.support.log.a.b("CommFun", "framework push not exist, need vote apk or sdk to support pushservice");
            }
            return false;
        } catch (Exception e) {
            if (com.huawei.hms.support.log.a.a()) {
                com.huawei.hms.support.log.a.d("CommFun", "get Apk version faild ,Exception e= " + e.toString());
            }
            return false;
        }
    }

    public static boolean a(Context context) {
        if (com.huawei.hms.support.log.a.a()) {
            com.huawei.hms.support.log.a.a("CommFun", "existFrameworkPush:" + f2869a);
        }
        synchronized (f2870b) {
            if (-1 != f2869a) {
                return 1 == f2869a;
            }
            if (c(context)) {
                f2869a = 1;
            } else {
                f2869a = 0;
            }
            return 1 == f2869a;
        }
    }

    public static boolean a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (context.getPackageManager().getApplicationInfo(str, 0) == null) {
                return false;
            }
            if (!com.huawei.hms.support.log.a.a()) {
                return true;
            }
            com.huawei.hms.support.log.a.a("CommFun", str + " is installed");
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static String b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            if (!com.huawei.hms.support.log.a.a()) {
                return "0.0";
            }
            com.huawei.hms.support.log.a.a("CommFun", "package not exist");
            return "0.0";
        } catch (Exception e) {
            if (!com.huawei.hms.support.log.a.a()) {
                return "0.0";
            }
            com.huawei.hms.support.log.a.d("CommFun", "getApkVersionName error" + e.getMessage());
            return "0.0";
        }
    }
}
