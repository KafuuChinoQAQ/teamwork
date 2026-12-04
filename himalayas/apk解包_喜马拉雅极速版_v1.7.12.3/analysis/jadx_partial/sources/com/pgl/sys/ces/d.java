package com.pgl.sys.ces;

import android.content.Context;
import com.pgl.a.b.f;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f2970a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f2971b = 3600;
    public static long c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void a(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (jCurrentTimeMillis - c >= f2971b) {
            int i = 0;
            b.h = false;
            f2970a = 0;
            c = jCurrentTimeMillis;
            while (i < 3) {
                if (!b.h && f2970a < 3) {
                    b(context);
                    f2970a++;
                }
                i++;
                f.a(i * 5000);
                if (b.h) {
                    break;
                }
            }
        }
    }

    private static void b(Context context) {
        new com.pgl.sys.ces.c.b(context, b.d()).b(2, 2, null);
    }
}
