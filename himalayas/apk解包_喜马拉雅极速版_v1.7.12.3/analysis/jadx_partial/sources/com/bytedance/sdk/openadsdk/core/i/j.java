package com.bytedance.sdk.openadsdk.core.i;

import android.util.Log;
import com.bytedance.sdk.openadsdk.core.n;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AtomicInteger f1756a = new AtomicInteger(1);

    public static boolean a() {
        return f1756a.get() == 1;
    }

    protected static void a(int i) {
        boolean z = true;
        if (i == 1 || i == 2) {
            try {
                if (f1756a.get() != i) {
                    try {
                        f1756a.set(i);
                    } catch (Throwable th) {
                        th = th;
                        th.printStackTrace();
                    }
                } else {
                    z = false;
                }
            } catch (Throwable th2) {
                th = th2;
                z = false;
            }
            if (z) {
                Log.e("SdkSwitch", "switch status changed: " + a());
                if (a()) {
                    n.b();
                    return;
                }
                try {
                    if (n.c() != null) {
                        n.c().b();
                    }
                    if (n.e() != null) {
                        n.e().b();
                    }
                    if (n.d() != null) {
                        n.d().b();
                    }
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
                try {
                    if (n.g() != null) {
                        n.g().a();
                    }
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
                try {
                    if (n.j() != null) {
                        n.j().b();
                    }
                } catch (Throwable th5) {
                    th5.printStackTrace();
                }
            }
        }
    }
}
