package com.bytedance.sdk.openadsdk.core.g;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;
import com.bytedance.sdk.openadsdk.utils.t;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1704a = "a";

    public static boolean a(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 19) {
            return b(context, str);
        }
        return c(context, str);
    }

    private static boolean b(Context context, String str) {
        String lowerCase;
        t.e(f1704a, "checkPermissinKITKATNew，permission：" + str);
        boolean z = false;
        try {
            switch (str) {
                case "android.permission.ACCESS_COARSE_LOCATION":
                    lowerCase = "android:coarse_location";
                    break;
                case "android.permission.ACCESS_FINE_LOCATION":
                    lowerCase = "android:fine_location";
                    break;
                case "android.permission.READ_PHONE_STATE":
                    lowerCase = "android:read_phone_state";
                    break;
                default:
                    lowerCase = str.replaceFirst("android.permission.", "android:").toLowerCase();
                    break;
            }
            int iCheckOp = ((AppOpsManager) context.getSystemService("appops")).checkOp(lowerCase, Binder.getCallingUid(), context.getPackageName());
            t.e(f1704a, "checkPermissinKITKATNew，locationOp,permission：" + iCheckOp + Constants.ACCEPT_TIME_SEPARATOR_SP + lowerCase);
            if (iCheckOp == 0) {
                return true;
            }
            try {
                t.e(f1704a, "checkPermissinKITKATNew，false,permission：" + lowerCase);
                return false;
            } catch (Exception e) {
                e = e;
                t.e(f1704a, "权限检查出错时默认返回有权限，异常代码：" + e);
                return z;
            }
        } catch (Exception e2) {
            e = e2;
            z = true;
        }
    }

    private static boolean c(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }
}
