package com.xiaomi.channel.commonutils.logger;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f4395a = 2;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static LoggerInterface f26a = new a();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final HashMap<Integer, Long> f28a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap<Integer, String> f4396b = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Integer f27a = -1;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static AtomicInteger f29a = new AtomicInteger(1);

    public static int a() {
        return f4395a;
    }

    public static Integer a(String str) {
        if (f4395a > 1) {
            return f27a;
        }
        Integer numValueOf = Integer.valueOf(f29a.incrementAndGet());
        f28a.put(numValueOf, Long.valueOf(System.currentTimeMillis()));
        f4396b.put(numValueOf, str);
        f26a.log(str + " starts");
        return numValueOf;
    }

    public static void a(int i) {
        if (i < 0 || i > 5) {
            a(2, "set log level as " + i);
        }
        f4395a = i;
    }

    public static void a(int i, String str) {
        if (i >= f4395a) {
            f26a.log(str);
        }
    }

    public static void a(int i, String str, Throwable th) {
        if (i >= f4395a) {
            f26a.log(str, th);
        }
    }

    public static void a(int i, Throwable th) {
        if (i >= f4395a) {
            f26a.log("", th);
        }
    }

    public static void a(LoggerInterface loggerInterface) {
        f26a = loggerInterface;
    }

    public static void a(Integer num) {
        if (f4395a > 1 || !f28a.containsKey(num)) {
            return;
        }
        long jLongValue = f28a.remove(num).longValue();
        String strRemove = f4396b.remove(num);
        long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
        f26a.log(strRemove + " ends in " + jCurrentTimeMillis + " ms");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m17a(String str) {
        a(2, "[Thread:" + Thread.currentThread().getId() + "] " + str);
    }

    public static void a(String str, Throwable th) {
        a(4, str, th);
    }

    public static void a(Throwable th) {
        a(4, th);
    }

    public static void b(String str) {
        a(0, str);
    }

    public static void c(String str) {
        a(1, "[Thread:" + Thread.currentThread().getId() + "] " + str);
    }

    public static void d(String str) {
        a(4, str);
    }
}
