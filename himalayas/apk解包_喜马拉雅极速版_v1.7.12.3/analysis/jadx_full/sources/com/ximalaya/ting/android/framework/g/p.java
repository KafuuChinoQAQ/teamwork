package com.ximalaya.ting.android.framework.g;

import android.os.Build;
import android.view.View;
import android.view.Window;
import com.coloros.mcssdk.mode.Message;

/* JADX INFO: loaded from: classes2.dex */
public class p {
    public static void h(Window window, boolean z) {
        View decorView;
        int i;
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        int systemUiVisibility = decorView.getSystemUiVisibility();
        if (z) {
            i = systemUiVisibility | 2;
            if (Build.VERSION.SDK_INT >= 19) {
                i |= Message.MESSAGE_BASE;
            }
        } else {
            i = systemUiVisibility & (-3);
            if (Build.VERSION.SDK_INT >= 19) {
                i &= -4097;
            }
        }
        decorView.setSystemUiVisibility(i);
    }
}
