package com.ximalaya.ting.android.hybridview.h;

import android.os.Build;
import com.tencent.bugly.Bugly;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    public static void akD() {
        if (Build.VERSION.SDK_INT < 8) {
            System.setProperty("http.keepAlive", Bugly.SDK_IS_DEV);
        }
    }
}
