package com.bytedance.sdk.openadsdk.h.f;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.h.a.c;
import com.bytedance.sdk.openadsdk.h.d;
import com.bytedance.sdk.openadsdk.h.e;
import com.bytedance.sdk.openadsdk.h.f;
import com.bytedance.sdk.openadsdk.utils.t;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f2160a = t.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<String, Boolean> f2161b;
    private C0072a c;

    private a() {
        this.f2161b = new HashMap<>();
        b();
    }

    public static a a() {
        return b.f2166a;
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f2166a = new a();
    }

    public boolean b() {
        if (this.c != null) {
            return true;
        }
        c cVarC = c();
        if (cVarC == null) {
            return false;
        }
        e.a(true);
        e.b(true);
        e.a(1);
        f.a().d();
        try {
            this.c = new C0072a();
            this.c.start();
            e.a(cVarC, n.a());
            d.c().a(com.umeng.commonsdk.proguard.c.d, com.umeng.commonsdk.proguard.c.d, com.umeng.commonsdk.proguard.c.d);
            d.c().a(10485759);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean a(com.bytedance.sdk.openadsdk.h.f.b bVar) {
        if (!b()) {
            return false;
        }
        this.c.a(bVar);
        return true;
    }

    public String b(com.bytedance.sdk.openadsdk.h.f.b bVar) {
        if (bVar == null) {
            return null;
        }
        boolean z = !TextUtils.isEmpty(bVar.c);
        return f.a().a(false, z, z ? bVar.c : bVar.f2167a, bVar.f2167a);
    }

    private static c c() {
        c cVar = null;
        if (!com.bytedance.sdk.openadsdk.h.g.a.d()) {
            return null;
        }
        File file = new File(com.bytedance.sdk.openadsdk.h.g.a.a(com.bytedance.sdk.openadsdk.h.g.a.b(), "cache").getPath());
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            c cVar2 = new c(file);
            try {
                cVar2.a(104857600L);
                return cVar2;
            } catch (IOException e) {
                e = e;
                cVar = cVar2;
                e.printStackTrace();
                return cVar;
            }
        } catch (IOException e2) {
            e = e2;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.h.f.a$a, reason: collision with other inner class name */
    class C0072a extends Thread {
        private final Queue<C0073a> d = new ArrayBlockingQueue(10);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Queue<C0073a> f2163b = new LinkedBlockingQueue();
        private boolean c = true;
        private Queue<C0073a> e = new LinkedBlockingQueue();

        private void a() {
        }

        private void b() {
        }

        public C0072a() {
        }

        private C0073a a(int i, com.bytedance.sdk.openadsdk.h.f.b bVar) {
            b();
            t.b("VideoCachePreloader", "pool: " + this.d.size());
            C0073a c0073aPoll = this.d.poll();
            if (c0073aPoll == null) {
                c0073aPoll = new C0073a();
            }
            c0073aPoll.f2164a = i;
            c0073aPoll.f = bVar;
            return c0073aPoll;
        }

        private void a(C0073a c0073a) {
            a();
            c0073a.c = null;
            c0073a.f2165b = null;
            c0073a.f2164a = -1;
            c0073a.f = null;
            this.d.offer(c0073a);
        }

        private synchronized void b(C0073a c0073a) {
            b();
            this.e.add(c0073a);
            notify();
        }

        private void c(C0073a c0073a) {
            a();
            if (c0073a == null) {
                return;
            }
            this.f2163b.offer(c0073a);
            notify();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.c) {
                synchronized (this) {
                    if (!this.e.isEmpty()) {
                        c();
                    }
                    while (!this.f2163b.isEmpty()) {
                        C0073a c0073aPoll = this.f2163b.poll();
                        if (c0073aPoll != null) {
                            switch (c0073aPoll.f2164a) {
                                case 0:
                                    if (c0073aPoll.c != null && c0073aPoll.c.length > 0) {
                                        ArrayList arrayList = new ArrayList();
                                        for (String str : c0073aPoll.c) {
                                            if (com.bytedance.sdk.openadsdk.h.g.d.a(str)) {
                                                arrayList.add(str);
                                            }
                                        }
                                        d.c().a(false, !TextUtils.isEmpty(c0073aPoll.e), c0073aPoll.d, c0073aPoll.f2165b, (String[]) arrayList.toArray(new String[arrayList.size()]));
                                    }
                                    break;
                                case 1:
                                    d.c().a(c0073aPoll.f2165b);
                                    break;
                                case 2:
                                    d.c().d();
                                    break;
                                case 3:
                                    d.c().d();
                                    if (e.c() != null) {
                                        e.c().a();
                                    }
                                    if (e.b() != null) {
                                        e.b().a();
                                    }
                                    break;
                                case 4:
                                    d.c().d();
                                    this.c = false;
                                    break;
                            }
                            a(c0073aPoll);
                        }
                    }
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private void c() {
            a();
            while (true) {
                C0073a c0073aPoll = this.e.poll();
                if (c0073aPoll == null) {
                    return;
                }
                c0073aPoll.f2165b = c0073aPoll.f.f2167a;
                c0073aPoll.c = new String[]{c0073aPoll.f.f2167a};
                c0073aPoll.d = c0073aPoll.f.f2168b;
                c0073aPoll.e = c0073aPoll.f.c;
                if (!TextUtils.isEmpty(c0073aPoll.f.c)) {
                    c0073aPoll.f2165b = c0073aPoll.f.c;
                }
                c0073aPoll.f = null;
                c(c0073aPoll);
            }
        }

        public void a(com.bytedance.sdk.openadsdk.h.f.b bVar) {
            b(a(0, bVar));
        }

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.h.f.a$a$a, reason: collision with other inner class name */
        private class C0073a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f2164a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f2165b;
            public String[] c;
            public int d;
            public String e;
            public com.bytedance.sdk.openadsdk.h.f.b f;

            public C0073a() {
            }
        }
    }
}
