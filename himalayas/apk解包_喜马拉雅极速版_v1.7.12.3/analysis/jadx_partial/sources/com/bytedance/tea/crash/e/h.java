package com.bytedance.tea.crash.e;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile HandlerThread f2388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Handler f2389b;
    private static volatile Handler c;

    public static HandlerThread vt() {
        if (f2388a == null) {
            synchronized (h.class) {
                if (f2388a == null) {
                    f2388a = new HandlerThread("default_npth_thread");
                    f2388a.start();
                    f2389b = new Handler(f2388a.getLooper());
                }
            }
        }
        return f2388a;
    }

    public static Handler b() {
        if (f2389b == null) {
            vt();
        }
        return f2389b;
    }
}
