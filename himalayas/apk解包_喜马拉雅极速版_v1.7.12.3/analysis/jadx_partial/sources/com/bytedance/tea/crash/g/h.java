package com.bytedance.tea.crash.g;

import android.annotation.SuppressLint;
import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class h {
    public static File a(Context context) {
        return new File(c(context), "CrashLogJava");
    }

    public static File b(Context context) {
        return new File(c(context), "crash_history");
    }

    public static String a() {
        return String.format("java_%s.npth", String.valueOf(System.nanoTime()));
    }

    public static String b() {
        return String.format("anr_%s.npth", String.valueOf(System.nanoTime()));
    }

    @SuppressLint({"SdCardPath"})
    private static String c(Context context) {
        String path;
        try {
            if (context.getFilesDir() != null) {
                path = context.getFilesDir().getPath();
            } else {
                File dir = context.getDir("/data/data/" + context.getPackageName() + "/files/", 0);
                path = dir != null ? dir.getPath() : null;
            }
            return path != null ? path : "/sdcard/";
        } catch (Exception e) {
            e.printStackTrace();
            return "/sdcard/";
        }
    }
}
