package com.bytedance.tea.crash;

import android.annotation.SuppressLint;
import android.content.Context;
import com.bytedance.tea.crash.e.j;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f2403a = null;

    @SuppressLint({"StaticFieldLeak"})
    private static com.bytedance.tea.crash.e.a aHa = null;
    private static volatile ConcurrentHashMap<Integer, String> aHd = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f2404b = 0;
    private static String c = "default";
    private static boolean d = false;
    private static volatile int j;
    private static volatile String k;
    private static com.bytedance.tea.crash.e.b aHb = new com.bytedance.tea.crash.e.b();
    private static b aHc = new b();
    private static j aHe = null;

    public static com.bytedance.tea.crash.e.a vv() {
        return aHa;
    }

    public static b vw() {
        return aHc;
    }

    public static j vx() {
        if (aHe == null) {
            synchronized (h.class) {
                aHe = new j(f2403a);
            }
        }
        return aHe;
    }

    static void a(Context context, d dVar) {
        f2404b = System.currentTimeMillis();
        f2403a = context;
        aHa = new com.bytedance.tea.crash.e.a(f2403a, dVar);
    }

    public static Context d() {
        return f2403a;
    }

    public static com.bytedance.tea.crash.e.b vy() {
        return aHb;
    }

    public static long f() {
        return f2404b;
    }

    public static String g() {
        return c;
    }

    public static boolean h() {
        return d;
    }

    public static ConcurrentHashMap<Integer, String> vz() {
        return aHd;
    }

    public static int j() {
        return j;
    }

    public static String k() {
        return k;
    }
}
