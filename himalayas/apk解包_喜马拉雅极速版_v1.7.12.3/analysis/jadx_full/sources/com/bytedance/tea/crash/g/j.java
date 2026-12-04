package com.bytedance.tea.crash.g;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static void a(String str) {
        if (com.bytedance.tea.crash.h.vy().d()) {
            Log.i("npth", str);
        }
    }

    public static void a(Throwable th) {
        if (com.bytedance.tea.crash.h.vy().d()) {
            Log.e("npth", "NPTH Catch Error", th);
        }
    }

    public static void h(Throwable th) {
        if (com.bytedance.tea.crash.h.vy().d()) {
            Log.w("npth", "NPTH Catch Error", th);
        }
    }
}
