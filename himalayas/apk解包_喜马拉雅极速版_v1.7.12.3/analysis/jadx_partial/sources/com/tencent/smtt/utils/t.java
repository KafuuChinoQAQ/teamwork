package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class t {
    public static boolean a(Context context) {
        File fileB;
        try {
            if (Build.VERSION.SDK_INT < 21 || (fileB = b(context)) == null) {
                return true;
            }
            for (File file : fileB.listFiles(new u())) {
                if (file.isFile() && file.exists()) {
                    if (a(file)) {
                        TbsLog.w("TbsCheckUtils", "" + file + " is invalid --> check failed!");
                        file.delete();
                        return false;
                    }
                    TbsLog.i("TbsCheckUtils", "" + file + " #4 check success!");
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        TbsLog.i("TbsCheckUtils", "checkTbsValidity -->#5 check ok!");
        return true;
    }

    private static boolean a(File file) {
        try {
            return !j.b(file);
        } catch (Throwable th) {
            Log.e("TbsCheckUtils", "isOatFileBroken exception: " + th);
            return false;
        }
    }

    private static File b(Context context) {
        File file = new File(context.getDir("tbs", 0), "core_share");
        if (file.isDirectory() && file.exists()) {
            return file;
        }
        return null;
    }
}
