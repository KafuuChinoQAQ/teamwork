package com.huawei.hms.c;

import android.content.Context;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public static boolean a() {
        String str = "";
        String str2 = "";
        try {
            Object objA = a("android.os.SystemProperties", "get", new Class[]{String.class}, new Object[]{"ro.product.locale.language"});
            Object objA2 = a("android.os.SystemProperties", "get", new Class[]{String.class}, new Object[]{"ro.product.locale.region"});
            str = objA != null ? (String) objA : "";
            if (objA2 != null) {
                str2 = (String) objA2;
            }
        } catch (Exception e) {
            com.huawei.hms.support.log.a.d("Util", "can not get language and region:" + e.getMessage());
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return b();
        }
        return "zh".equalsIgnoreCase(str) && "cn".equalsIgnoreCase(str2);
    }

    public static boolean b() {
        return "cn".equalsIgnoreCase(Locale.getDefault().getCountry());
    }

    public static Object a(String str, String str2, Class<?>[] clsArr, Object[] objArr) {
        Class<?> cls;
        Method method;
        if (clsArr == null || objArr == null || clsArr.length != objArr.length) {
            com.huawei.hms.support.log.a.a("Util", "invokeFun params invalid");
            return null;
        }
        Object objA = a(str);
        if (objA == null) {
            return null;
        }
        try {
            cls = Class.forName(str);
        } catch (ClassNotFoundException unused) {
            com.huawei.hms.support.log.a.d("Util", "can not find class:" + str);
            cls = null;
        }
        if (cls != null) {
            try {
                method = cls.getMethod(str2, clsArr);
            } catch (NoSuchMethodException unused2) {
                com.huawei.hms.support.log.a.d("Util", "can not find method:" + str2);
                method = null;
            }
        } else {
            method = null;
        }
        if (method != null) {
            try {
                return method.invoke(objA, objArr);
            } catch (IllegalAccessException e) {
                com.huawei.hms.support.log.a.d("Util", "method can not invoke:" + e.getMessage());
            } catch (IllegalArgumentException e2) {
                com.huawei.hms.support.log.a.d("Util", "method can not invoke:" + e2.getMessage());
            } catch (InvocationTargetException e3) {
                com.huawei.hms.support.log.a.d("Util", "method can not invoke:" + e3.getMessage());
            }
        }
        return null;
    }

    public static Object a(String str) {
        Class<?> cls;
        try {
            cls = Class.forName(str);
        } catch (ClassNotFoundException unused) {
            com.huawei.hms.support.log.a.d("Util", "can not find class:" + str);
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e) {
            com.huawei.hms.support.log.a.d("Util", "class creat instance error :" + e.getMessage());
            return null;
        } catch (InstantiationException e2) {
            com.huawei.hms.support.log.a.d("Util", "class creat instance error :" + e2.getMessage());
            return null;
        }
    }

    public static String a(Context context) {
        Object obj;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            com.huawei.hms.support.log.a.d("Util", "In getMetaDataAppId, Failed to get 'PackageManager' instance.");
            return "";
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            if (applicationInfo != null && applicationInfo.metaData != null && (obj = applicationInfo.metaData.get(Constants.HUAWEI_HMS_CLIENT_APPID)) != null) {
                return String.valueOf(obj);
            }
            com.huawei.hms.support.log.a.d("Util", "In getMetaDataAppId, Failed to read meta data for the AppID.");
            return "";
        } catch (PackageManager.NameNotFoundException unused) {
            com.huawei.hms.support.log.a.d("Util", "In getMetaDataAppId, Failed to read meta data for the AppID.");
            return "";
        }
    }

    public static String a(Context context, String str) {
        if (context == null) {
            com.huawei.hms.support.log.a.d("Util", "In getAppName, context is null.");
            return "";
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            com.huawei.hms.support.log.a.d("Util", "In getAppName, Failed to get 'PackageManager' instance.");
            return "";
        }
        try {
            if (TextUtils.isEmpty(str)) {
                str = context.getPackageName();
            }
            CharSequence applicationLabel = packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 0));
            return applicationLabel == null ? "" : applicationLabel.toString();
        } catch (PackageManager.NameNotFoundException | Resources.NotFoundException unused) {
            com.huawei.hms.support.log.a.d("Util", "In getAppName, Failed to get app name.");
            return "";
        }
    }

    public static void a(Context context, ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
        } catch (Exception e) {
            com.huawei.hms.support.log.a.d("Util", "On unBindServiceException:" + e.getMessage());
        }
    }
}
