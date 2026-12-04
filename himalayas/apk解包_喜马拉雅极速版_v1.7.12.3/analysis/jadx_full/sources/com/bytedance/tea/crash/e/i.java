package com.bytedance.tea.crash.e;

import android.os.Build;
import android.system.Os;
import android.system.OsConstants;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f2390a = -1;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static long f2391a = -1;

        public static long a(long j) {
            long jC;
            long j2 = f2391a;
            if (j2 > 0) {
                return j2;
            }
            if (Build.VERSION.SDK_INT >= 21) {
                jC = Os.sysconf(OsConstants._SC_CLK_TCK);
            } else {
                jC = Build.VERSION.SDK_INT >= 14 ? c("_SC_CLK_TCK", j) : j;
            }
            if (jC > 0) {
                j = jC;
            }
            f2391a = j;
            return f2391a;
        }

        public static long a() {
            if (i.f2390a == -1) {
                long unused = i.f2390a = 1000 / b();
            }
            return i.f2390a;
        }

        public static long b() {
            return a(100L);
        }

        private static long c(String str, long j) {
            try {
                int i = Class.forName("libcore.io.OsConstants").getField(str).getInt(null);
                Class<?> cls = Class.forName("libcore.io.Libcore");
                Class<?> cls2 = Class.forName("libcore.io.Os");
                return ((Long) cls2.getMethod("sysconf", Integer.TYPE).invoke(cls.getField(com.umeng.commonsdk.proguard.e.w).get(null), Integer.valueOf(i))).longValue();
            } catch (Throwable th) {
                th.printStackTrace();
                return j;
            }
        }
    }
}
