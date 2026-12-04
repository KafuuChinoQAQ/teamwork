package com.cmic.sso.sdk.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;

/* JADX INFO: loaded from: classes.dex */
public class r {
    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:22:0x004c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:? A[LOOP:0: B:14:0x0038->B:24:?, LOOP_END, SYNTHETIC] */
    public static byte[] a(Context context, String str) {
        Signature signature;
        PackageManager packageManager = context.getPackageManager();
        if (!context.getPackageName().equalsIgnoreCase(str)) {
            for (PackageInfo packageInfo : packageManager.getInstalledPackages(64)) {
                if (packageInfo.packageName.equals(str)) {
                    signature = packageInfo.signatures[0];
                }
            }
            return null;
        }
        try {
            PackageInfo packageInfo2 = packageManager.getPackageInfo(context.getPackageName(), 64);
            if (!packageInfo2.packageName.equals(str)) {
                while (r5.hasNext()) {
                    if (packageInfo.packageName.equals(str)) {
                        signature = packageInfo.signatures[0];
                    }
                }
                return null;
            }
            signature = packageInfo2.signatures[0];
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
        return signature.toByteArray();
    }
}
