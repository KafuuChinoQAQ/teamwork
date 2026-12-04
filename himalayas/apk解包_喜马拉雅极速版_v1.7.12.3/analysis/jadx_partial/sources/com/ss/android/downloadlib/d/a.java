package com.ss.android.downloadlib.d;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import com.ss.android.downloadlib.a.k;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (file.exists() && file.length() <= 70000000) {
            return h.a(file);
        }
        return null;
    }

    public static String b(String str) {
        return a(c(str));
    }

    public static String c(String str) {
        List<ApplicationInfo> installedApplications;
        if (TextUtils.isEmpty(str) || (installedApplications = k.a().getPackageManager().getInstalledApplications(0)) == null || installedApplications.isEmpty()) {
            return null;
        }
        for (ApplicationInfo applicationInfo : installedApplications) {
            if (applicationInfo != null && str.equals(applicationInfo.packageName)) {
                return applicationInfo.sourceDir;
            }
        }
        return null;
    }

    public static void a() {
        Field declaredField;
        Class<?> cls;
        try {
            if (Build.VERSION.SDK_INT < 26) {
                declaredField = Class.forName("android.app.ActivityManagerNative").getDeclaredField("gDefault");
            } else {
                declaredField = Class.forName("android.app.ActivityManager").getDeclaredField("IActivityManagerSingleton");
            }
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Field declaredField2 = Class.forName("android.util.Singleton").getDeclaredField("mInstance");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (obj2 == null || (cls = Class.forName("android.app.IActivityManager")) == null) {
                return;
            }
            declaredField2.set(obj, Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls}, new C0129a(obj2)));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: com.ss.android.downloadlib.d.a$a, reason: collision with other inner class name */
    private static class C0129a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f3198a;

        private C0129a(Object obj) {
            this.f3198a = obj;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                if ("startActivity".contains(method.getName())) {
                    boolean z = true;
                    if ((objArr[1] instanceof String) && (objArr[2] instanceof Intent)) {
                        Intent intent = (Intent) objArr[2];
                        if ("android.intent.action.VIEW".equals(intent.getAction()) && "application/vnd.android.package-archive".equals(intent.getType())) {
                            if (f.b()) {
                                String strOptString = k.h().optString("hook_vivo_arg", "com.android.settings");
                                if (!"null".equals(strOptString)) {
                                    objArr[1] = strOptString;
                                }
                            } else if (f.c()) {
                                String strOptString2 = k.h().optString("hook_oppo_arg1", "com.android.settings");
                                if (!"null".equals(strOptString2)) {
                                    objArr[1] = strOptString2;
                                }
                                String strOptString3 = k.h().optString("hook_oppo_arg2", "com.android.browser");
                                String strOptString4 = k.h().optString("hook_oppo_arg3", "m.store.oppomobile.com");
                                intent.putExtra("oppo_extra_pkg_name", strOptString3);
                                intent.putExtra("refererHost", strOptString4);
                                if (k.h().optInt("hook_oppo_arg4", 0) != 1) {
                                    z = false;
                                }
                                if (z) {
                                    Intent intent2 = new Intent();
                                    intent2.putExtra("oppo_extra_pkg_name", strOptString3);
                                    intent2.putExtra("refererHost", strOptString4);
                                    intent.putExtra("android.intent.extra.INTENT", intent2);
                                }
                            } else if (f.a()) {
                                String strOptString5 = k.h().optString("hook_huawei_arg1", "com.android.settings");
                                if (!"null".equals(strOptString5)) {
                                    objArr[1] = strOptString5;
                                }
                                intent.putExtra("caller_package", k.h().optString("hook_huawei_arg2", "com.huawei.appmarket"));
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
            try {
                return method.invoke(this.f3198a, objArr);
            } catch (Throwable th) {
                throw k(th);
            }
        }

        private Throwable k(Throwable th) {
            try {
                StackTraceElement[] stackTrace = th.getStackTrace();
                if (th instanceof InvocationTargetException) {
                    InvocationTargetException invocationTargetException = (InvocationTargetException) th;
                    if (invocationTargetException.getTargetException() != null) {
                        th = invocationTargetException.getTargetException();
                        stackTrace = th.getStackTrace();
                    } else {
                        th = new RuntimeException();
                    }
                } else if (th instanceof UndeclaredThrowableException) {
                    UndeclaredThrowableException undeclaredThrowableException = (UndeclaredThrowableException) th;
                    if (undeclaredThrowableException.getUndeclaredThrowable() != null) {
                        th = undeclaredThrowableException.getUndeclaredThrowable();
                        stackTrace = th.getStackTrace();
                    } else {
                        th = new RuntimeException();
                    }
                }
                ArrayList arrayList = new ArrayList();
                for (StackTraceElement stackTraceElement : stackTrace) {
                    if (stackTraceElement != null) {
                        String className = stackTraceElement.getClassName();
                        if (TextUtils.isEmpty(className) || (!className.contains("com.ss.android.downloadlib") && !className.equals(Proxy.class.getName()) && !className.equals(Method.class.getName()))) {
                            arrayList.add(stackTraceElement);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return th;
                }
                StackTraceElement[] stackTraceElementArr = new StackTraceElement[arrayList.size()];
                for (int i = 0; i < stackTraceElementArr.length; i++) {
                    stackTraceElementArr[i] = (StackTraceElement) arrayList.get(i);
                }
                th.setStackTrace(stackTraceElementArr);
                return th;
            } catch (Throwable unused) {
                return th;
            }
        }
    }
}
