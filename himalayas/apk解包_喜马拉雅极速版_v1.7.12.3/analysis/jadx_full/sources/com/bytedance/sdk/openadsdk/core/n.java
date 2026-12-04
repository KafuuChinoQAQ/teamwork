package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile com.bytedance.sdk.openadsdk.c.b<com.bytedance.sdk.openadsdk.c.a> f1779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.bytedance.sdk.openadsdk.c.b<com.bytedance.sdk.openadsdk.f.b.c.a> f1780b;
    private static volatile com.bytedance.sdk.openadsdk.c.b<com.bytedance.sdk.openadsdk.f.b.c.a> c;
    private static volatile o<com.bytedance.sdk.openadsdk.c.a> d;
    private static volatile com.bytedance.sdk.openadsdk.i.a e;
    private static volatile com.bytedance.sdk.openadsdk.f.b.a f;

    @SuppressLint({"StaticFieldLeak"})
    private static volatile Context g;
    private static volatile com.bytedance.sdk.openadsdk.core.i.l h;
    private static volatile com.bytedance.sdk.openadsdk.core.i.k i;

    public static Context a() {
        if (g == null) {
            a(null);
        }
        return g;
    }

    public static synchronized void a(Context context) {
        if (g == null) {
            if (a.a() != null) {
                try {
                    g = a.a();
                    if (g != null) {
                        return;
                    }
                } catch (Throwable unused) {
                }
            }
            if (context != null) {
                g = context.getApplicationContext();
            }
        }
    }

    public static void b() {
        f1779a = null;
        e = null;
        f = null;
    }

    public static com.bytedance.sdk.openadsdk.c.b<com.bytedance.sdk.openadsdk.c.a> c() {
        if (!com.bytedance.sdk.openadsdk.core.i.j.a()) {
            return com.bytedance.sdk.openadsdk.c.b.c();
        }
        if (f1779a == null) {
            synchronized (n.class) {
                if (f1779a == null) {
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        f1779a = new com.bytedance.sdk.openadsdk.c.c();
                    } else {
                        f1779a = new com.bytedance.sdk.openadsdk.c.b<>(new com.bytedance.sdk.openadsdk.c.f(g), f(), k(), b(g));
                    }
                }
            }
        }
        return f1779a;
    }

    public static com.bytedance.sdk.openadsdk.c.b<com.bytedance.sdk.openadsdk.f.b.c.a> d() {
        if (!com.bytedance.sdk.openadsdk.core.i.j.a()) {
            return com.bytedance.sdk.openadsdk.c.b.d();
        }
        if (c == null) {
            synchronized (n.class) {
                if (c == null) {
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        c = new com.bytedance.sdk.openadsdk.c.m(false);
                    } else {
                        c = a("ttad_bk_batch_stats", "AdStatsEventBatchThread", false);
                    }
                }
            }
        }
        return c;
    }

    public static com.bytedance.sdk.openadsdk.c.b<com.bytedance.sdk.openadsdk.f.b.c.a> e() {
        if (!com.bytedance.sdk.openadsdk.core.i.j.a()) {
            return com.bytedance.sdk.openadsdk.c.b.d();
        }
        if (f1780b == null) {
            synchronized (n.class) {
                if (f1780b == null) {
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        f1780b = new com.bytedance.sdk.openadsdk.c.m(true);
                    } else {
                        f1780b = a("ttad_bk_stats", "AdStatsEventThread", true);
                    }
                }
            }
        }
        return f1780b;
    }

    public static o<com.bytedance.sdk.openadsdk.c.a> f() {
        if (d == null) {
            synchronized (n.class) {
                if (d == null) {
                    d = new p(g);
                }
            }
        }
        return d;
    }

    public static com.bytedance.sdk.openadsdk.i.a g() {
        if (!com.bytedance.sdk.openadsdk.core.i.j.a()) {
            return com.bytedance.sdk.openadsdk.i.b.c();
        }
        if (e == null) {
            synchronized (com.bytedance.sdk.openadsdk.i.a.class) {
                if (e == null) {
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        e = new com.bytedance.sdk.openadsdk.i.c();
                    } else {
                        e = new com.bytedance.sdk.openadsdk.i.b(g, new com.bytedance.sdk.openadsdk.i.g(g));
                    }
                }
            }
        }
        return e;
    }

    private static com.bytedance.sdk.openadsdk.c.g.b k() {
        return com.bytedance.sdk.openadsdk.c.g.b.a();
    }

    public static com.bytedance.sdk.openadsdk.c.b<com.bytedance.sdk.openadsdk.f.b.c.a> a(String str, String str2, boolean z) {
        com.bytedance.sdk.openadsdk.c.g.b bVarB;
        com.bytedance.sdk.openadsdk.c.e lVar;
        if (z) {
            lVar = new com.bytedance.sdk.openadsdk.c.n(g);
            bVarB = com.bytedance.sdk.openadsdk.c.g.b.a();
        } else {
            bVarB = com.bytedance.sdk.openadsdk.c.g.b.b();
            lVar = new com.bytedance.sdk.openadsdk.c.l(g);
        }
        com.bytedance.sdk.openadsdk.c.g.a aVarB = b(g);
        return new com.bytedance.sdk.openadsdk.c.b<>(lVar, null, bVarB, aVarB, new com.bytedance.sdk.openadsdk.c.o(str, str2, lVar, null, bVarB, aVarB));
    }

    private static com.bytedance.sdk.openadsdk.c.g.a b(final Context context) {
        return new com.bytedance.sdk.openadsdk.c.g.a() { // from class: com.bytedance.sdk.openadsdk.core.n.1
            @Override // com.bytedance.sdk.openadsdk.c.g.a
            public boolean a() {
                Context contextA = context;
                if (contextA == null) {
                    contextA = n.a();
                }
                return com.bytedance.sdk.openadsdk.utils.w.a(contextA);
            }
        };
    }

    public static com.bytedance.sdk.openadsdk.core.i.l h() {
        if (h == null) {
            synchronized (com.bytedance.sdk.openadsdk.core.i.l.class) {
                if (h == null) {
                    h = new com.bytedance.sdk.openadsdk.core.i.l();
                }
            }
        }
        return h;
    }

    public static com.bytedance.sdk.openadsdk.core.i.k i() {
        if (i == null) {
            synchronized (com.bytedance.sdk.openadsdk.core.i.l.class) {
                if (i == null) {
                    i = new com.bytedance.sdk.openadsdk.core.i.k();
                    i.b();
                }
            }
        }
        return i;
    }

    public static com.bytedance.sdk.openadsdk.f.b.a j() {
        if (!com.bytedance.sdk.openadsdk.core.i.j.a()) {
            return com.bytedance.sdk.openadsdk.f.b.c.c();
        }
        if (f == null) {
            synchronized (com.bytedance.sdk.openadsdk.f.b.c.class) {
                if (f == null) {
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        f = new com.bytedance.sdk.openadsdk.f.b.d();
                    } else {
                        f = new com.bytedance.sdk.openadsdk.f.b.c();
                    }
                }
            }
        }
        return f;
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SuppressLint({"StaticFieldLeak"})
        private static volatile Application f1782a;

        public static Application a() {
            return f1782a;
        }

        static {
            try {
                Object objB = b();
                f1782a = (Application) objB.getClass().getMethod("getApplication", new Class[0]).invoke(objB, new Object[0]);
                com.bytedance.sdk.openadsdk.utils.t.e("MyApplication", "application get success");
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.utils.t.c("MyApplication", "application get failed", th);
            }
        }

        private static Object b() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
                method.setAccessible(true);
                return method.invoke(null, new Object[0]);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.utils.t.c("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }
    }
}
