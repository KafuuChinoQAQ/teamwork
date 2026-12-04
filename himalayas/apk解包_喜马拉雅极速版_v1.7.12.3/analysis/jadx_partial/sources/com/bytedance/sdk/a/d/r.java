package com.bytedance.sdk.a.d;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f1296b = "VNetLog";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f1295a = Log.isLoggable(f1296b, 2);

    public static void f(String str, Object... objArr) {
        if (f1295a) {
            Log.v(f1296b, j(str, objArr));
        }
    }

    public static void g(String str, Object... objArr) {
        Log.d(f1296b, j(str, objArr));
    }

    public static void h(String str, Object... objArr) {
        Log.e(f1296b, j(str, objArr));
    }

    public static void a(Throwable th, String str, Object... objArr) {
        Log.e(f1296b, j(str, objArr), th);
    }

    public static void d(String str, Object... objArr) {
        Log.wtf(f1296b, j(str, objArr));
    }

    private static String j(String str, Object... objArr) {
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        String str2 = "<unknown>";
        for (int i = 2; i < stackTrace.length; i++) {
            if (!stackTrace[i].getClassName().equals("com.bytedance.sdk.adnet.VNetLog")) {
                String className = stackTrace[i].getClassName();
                String strSubstring = className.substring(className.lastIndexOf(46) + 1);
                str2 = strSubstring.substring(strSubstring.lastIndexOf(36) + 1) + "." + stackTrace[i].getMethodName();
                break;
            }
        }
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str2, str);
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final boolean f1297a = r.f1295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<C0052a> f1298b = new ArrayList();
        private boolean c = false;

        a() {
        }

        /* JADX INFO: renamed from: com.bytedance.sdk.a.d.r$a$a, reason: collision with other inner class name */
        private static class C0052a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f1299a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final long f1300b;
            public final long c;

            public C0052a(String str, long j, long j2) {
                this.f1299a = str;
                this.f1300b = j;
                this.c = j2;
            }
        }

        public synchronized void a(String str, long j) {
            if (this.c) {
                throw new IllegalStateException("Marker added to finished log");
            }
            this.f1298b.add(new C0052a(str, j, SystemClock.elapsedRealtime()));
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        public synchronized void a(String str) {
            this.c = true;
            long jA = a();
            if (jA <= 0) {
                return;
            }
            long j = this.f1298b.get(0).c;
            r.g("(%-4d ms) %s", Long.valueOf(jA), str);
            for (C0052a c0052a : this.f1298b) {
                long j2 = c0052a.c;
                r.g("(+%-4d) [%2d] %s", Long.valueOf(j2 - j), Long.valueOf(c0052a.f1300b), c0052a.f1299a);
                j = j2;
            }
        }

        protected void finalize() throws Throwable {
            if (this.c) {
                return;
            }
            a("Request on the loose");
            r.h("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
        }

        private long a() {
            if (this.f1298b.size() == 0) {
                return 0L;
            }
            long j = this.f1298b.get(0).c;
            List<C0052a> list = this.f1298b;
            return list.get(list.size() - 1).c - j;
        }
    }
}
