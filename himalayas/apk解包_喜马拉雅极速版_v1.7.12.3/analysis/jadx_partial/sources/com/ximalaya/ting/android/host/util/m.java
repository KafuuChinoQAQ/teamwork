package com.ximalaya.ting.android.host.util;

import android.content.Context;
import android.os.Build;
import android.support.v4.app.z;

/* JADX INFO: loaded from: classes.dex */
public class m {
    public static boolean cF(Context context) {
        if (Build.VERSION.SDK_INT >= 19) {
            return z.K(context).areNotificationsEnabled();
        }
        return true;
    }
}
