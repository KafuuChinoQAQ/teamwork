package com.pgl.sys.ces.a;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.os.Environment;

/* JADX INFO: loaded from: classes.dex */
public class a {
    @SuppressLint({"PrivateApi"})
    public static Application a() {
        try {
            return (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, (Object[]) null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String a(Context context) {
        String packageName = "";
        try {
            packageName = context.getPackageName();
        } catch (Throwable unused) {
        }
        return packageName == null ? "" : packageName.trim();
    }

    public static int b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static String b() {
        String absolutePath;
        try {
            absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        } catch (Throwable unused) {
            absolutePath = null;
        }
        return absolutePath == null ? "" : absolutePath.trim();
    }

    public static String c() {
        String path;
        try {
            path = Environment.getDataDirectory().getPath();
        } catch (Throwable unused) {
            path = null;
        }
        return path == null ? "" : path.trim();
    }

    public static String c(Context context) {
        String absolutePath = "";
        try {
            absolutePath = context.getFilesDir().getAbsolutePath();
        } catch (Throwable unused) {
        }
        return absolutePath == null ? "" : absolutePath.trim();
    }

    public static String d(Context context) {
        String str = "";
        try {
            str = context.getApplicationInfo().sourceDir;
        } catch (Throwable unused) {
        }
        return str == null ? "" : str.trim();
    }
}
