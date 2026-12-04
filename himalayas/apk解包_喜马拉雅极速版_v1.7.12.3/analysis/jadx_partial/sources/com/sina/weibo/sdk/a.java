package com.sina.weibo.sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import com.sina.weibo.sdk.b.e;
import com.sina.weibo.sdk.b.f;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final String TAG = "com.sina.weibo.sdk.a";

    public static boolean G(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return a(context.getPackageManager().getPackageInfo(str, 64).signatures, "18da2bf10352443a00a5e046d9fca6bd");
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    private static boolean a(Signature[] signatureArr, String str) {
        if (signatureArr == null || str == null) {
            return false;
        }
        for (Signature signature : signatureArr) {
            if (str.equals(f.i(signature.toByteArray()))) {
                e.d(TAG, "check pass");
                return true;
            }
        }
        return false;
    }
}
