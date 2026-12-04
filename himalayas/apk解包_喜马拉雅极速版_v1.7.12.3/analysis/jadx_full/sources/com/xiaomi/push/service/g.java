package com.xiaomi.push.service;

import android.os.SystemClock;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f4920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f4921b;
    private static long c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final a f926a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final c f927a;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f4922a;

        a(c cVar) {
            this.f4922a = cVar;
        }

        protected void finalize() throws Throwable {
            try {
                synchronized (this.f4922a) {
                    this.f4922a.c = true;
                    this.f4922a.notify();
                }
                super.finalize();
            } catch (Throwable th) {
                super.finalize();
                throw th;
            }
        }
    }

    public static abstract class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int f4923a;

        public b(int i) {
            this.f4923a = i;
        }
    }

    private static final class c extends Thread {

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f930b;
        private boolean c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile long f4924a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private volatile boolean f929a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f4925b = 50;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private a f928a = new a();

        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f4926a;

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            private d[] f931a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f4927b;
            private int c;

            private a() {
                this.f4926a = 256;
                this.f931a = new d[this.f4926a];
                this.f4927b = 0;
                this.c = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public int a(d dVar) {
                int i = 0;
                while (true) {
                    d[] dVarArr = this.f931a;
                    if (i >= dVarArr.length) {
                        return -1;
                    }
                    if (dVarArr[i] == dVar) {
                        return i;
                    }
                    i++;
                }
            }

            private void c() {
                int i = this.f4927b - 1;
                int i2 = (i - 1) / 2;
                while (this.f931a[i].f932a < this.f931a[i2].f932a) {
                    d[] dVarArr = this.f931a;
                    d dVar = dVarArr[i];
                    dVarArr[i] = dVarArr[i2];
                    dVarArr[i2] = dVar;
                    int i3 = i2;
                    i2 = (i2 - 1) / 2;
                    i = i3;
                }
            }

            private void c(int i) {
                int i2 = (i * 2) + 1;
                while (true) {
                    int i3 = this.f4927b;
                    if (i2 >= i3 || i3 <= 0) {
                        return;
                    }
                    int i4 = i2 + 1;
                    if (i4 < i3 && this.f931a[i4].f932a < this.f931a[i2].f932a) {
                        i2 = i4;
                    }
                    if (this.f931a[i].f932a < this.f931a[i2].f932a) {
                        return;
                    }
                    d[] dVarArr = this.f931a;
                    d dVar = dVarArr[i];
                    dVarArr[i] = dVarArr[i2];
                    dVarArr[i2] = dVar;
                    int i5 = i2;
                    i2 = (i2 * 2) + 1;
                    i = i5;
                }
            }

            public d a() {
                return this.f931a[0];
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public void m567a() {
                this.f931a = new d[this.f4926a];
                this.f4927b = 0;
            }

            public void a(int i) {
                for (int i2 = 0; i2 < this.f4927b; i2++) {
                    if (this.f931a[i2].f4928a == i) {
                        this.f931a[i2].a();
                    }
                }
                b();
            }

            public void a(int i, b bVar) {
                for (int i2 = 0; i2 < this.f4927b; i2++) {
                    if (this.f931a[i2].f933a == bVar) {
                        this.f931a[i2].a();
                    }
                }
                b();
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public void m568a(d dVar) {
                d[] dVarArr = this.f931a;
                int length = dVarArr.length;
                int i = this.f4927b;
                if (length == i) {
                    d[] dVarArr2 = new d[i * 2];
                    System.arraycopy(dVarArr, 0, dVarArr2, 0, i);
                    this.f931a = dVarArr2;
                }
                d[] dVarArr3 = this.f931a;
                int i2 = this.f4927b;
                this.f4927b = i2 + 1;
                dVarArr3[i2] = dVar;
                c();
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public boolean m569a() {
                return this.f4927b == 0;
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public boolean m570a(int i) {
                for (int i2 = 0; i2 < this.f4927b; i2++) {
                    if (this.f931a[i2].f4928a == i) {
                        return true;
                    }
                }
                return false;
            }

            public void b() {
                int i = 0;
                while (i < this.f4927b) {
                    if (this.f931a[i].f935a) {
                        this.c++;
                        b(i);
                        i--;
                    }
                    i++;
                }
            }

            public void b(int i) {
                int i2;
                if (i < 0 || i >= (i2 = this.f4927b)) {
                    return;
                }
                d[] dVarArr = this.f931a;
                int i3 = i2 - 1;
                this.f4927b = i3;
                dVarArr[i] = dVarArr[i3];
                dVarArr[this.f4927b] = null;
                c(i);
            }
        }

        c(String str, boolean z) {
            setName(str);
            setDaemon(z);
            start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(d dVar) {
            this.f928a.m568a(dVar);
            notify();
        }

        public synchronized void a() {
            this.f930b = true;
            this.f928a.m567a();
            notify();
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m566a() {
            return this.f929a && SystemClock.uptimeMillis() - this.f4924a > 600000;
        }

        /* JADX WARN: Code restructure failed: missing block: B:50:0x0095, code lost:
        
            r10.f4924a = android.os.SystemClock.uptimeMillis();
            r10.f929a = true;
            r2.f933a.run();
            r10.f929a = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00a6, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00a7, code lost:
        
            monitor-enter(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00a8, code lost:
        
            r10.f930b = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00ab, code lost:
        
            throw r1;
         */
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r10 = this;
            L0:
                monitor-enter(r10)
                boolean r0 = r10.f930b     // Catch: java.lang.Throwable -> Lb5
                if (r0 == 0) goto L7
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lb5
                return
            L7:
                com.xiaomi.push.service.g$c$a r0 = r10.f928a     // Catch: java.lang.Throwable -> Lb5
                boolean r0 = r0.m569a()     // Catch: java.lang.Throwable -> Lb5
                if (r0 == 0) goto L1a
                boolean r0 = r10.c     // Catch: java.lang.Throwable -> Lb5
                if (r0 == 0) goto L15
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lb5
                return
            L15:
                r10.wait()     // Catch: java.lang.InterruptedException -> L18 java.lang.Throwable -> Lb5
            L18:
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lb5
                goto L0
            L1a:
                long r0 = com.xiaomi.push.service.g.a()     // Catch: java.lang.Throwable -> Lb5
                com.xiaomi.push.service.g$c$a r2 = r10.f928a     // Catch: java.lang.Throwable -> Lb5
                com.xiaomi.push.service.g$d r2 = r2.a()     // Catch: java.lang.Throwable -> Lb5
                java.lang.Object r3 = r2.f934a     // Catch: java.lang.Throwable -> Lb5
                monitor-enter(r3)     // Catch: java.lang.Throwable -> Lb5
                boolean r4 = r2.f935a     // Catch: java.lang.Throwable -> Lb2
                r5 = 0
                if (r4 == 0) goto L33
                com.xiaomi.push.service.g$c$a r0 = r10.f928a     // Catch: java.lang.Throwable -> Lb2
                r0.b(r5)     // Catch: java.lang.Throwable -> Lb2
                monitor-exit(r3)     // Catch: java.lang.Throwable -> Lb2
                goto L18
            L33:
                long r6 = r2.f932a     // Catch: java.lang.Throwable -> Lb2
                long r6 = r6 - r0
                monitor-exit(r3)     // Catch: java.lang.Throwable -> Lb2
                r0 = 50
                r3 = 0
                int r8 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r8 <= 0) goto L5a
                long r2 = r10.f4925b     // Catch: java.lang.Throwable -> Lb5
                int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
                if (r4 <= 0) goto L47
                long r6 = r10.f4925b     // Catch: java.lang.Throwable -> Lb5
            L47:
                long r2 = r10.f4925b     // Catch: java.lang.Throwable -> Lb5
                long r2 = r2 + r0
                r10.f4925b = r2     // Catch: java.lang.Throwable -> Lb5
                long r0 = r10.f4925b     // Catch: java.lang.Throwable -> Lb5
                r2 = 500(0x1f4, double:2.47E-321)
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 <= 0) goto L56
                r10.f4925b = r2     // Catch: java.lang.Throwable -> Lb5
            L56:
                r10.wait(r6)     // Catch: java.lang.InterruptedException -> L18 java.lang.Throwable -> Lb5
                goto L18
            L5a:
                r10.f4925b = r0     // Catch: java.lang.Throwable -> Lb5
                java.lang.Object r0 = r2.f934a     // Catch: java.lang.Throwable -> Lb5
                monitor-enter(r0)     // Catch: java.lang.Throwable -> Lb5
                com.xiaomi.push.service.g$c$a r1 = r10.f928a     // Catch: java.lang.Throwable -> Laf
                com.xiaomi.push.service.g$d r1 = r1.a()     // Catch: java.lang.Throwable -> Laf
                long r6 = r1.f932a     // Catch: java.lang.Throwable -> Laf
                long r8 = r2.f932a     // Catch: java.lang.Throwable -> Laf
                int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r1 == 0) goto L74
                com.xiaomi.push.service.g$c$a r1 = r10.f928a     // Catch: java.lang.Throwable -> Laf
                int r1 = com.xiaomi.push.service.g.c.a.a(r1, r2)     // Catch: java.lang.Throwable -> Laf
                goto L75
            L74:
                r1 = 0
            L75:
                boolean r6 = r2.f935a     // Catch: java.lang.Throwable -> Laf
                if (r6 == 0) goto L86
                com.xiaomi.push.service.g$c$a r1 = r10.f928a     // Catch: java.lang.Throwable -> Laf
                com.xiaomi.push.service.g$c$a r3 = r10.f928a     // Catch: java.lang.Throwable -> Laf
                int r2 = com.xiaomi.push.service.g.c.a.a(r3, r2)     // Catch: java.lang.Throwable -> Laf
                r1.b(r2)     // Catch: java.lang.Throwable -> Laf
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Laf
                goto L18
            L86:
                long r6 = r2.f932a     // Catch: java.lang.Throwable -> Laf
                r2.a(r6)     // Catch: java.lang.Throwable -> Laf
                com.xiaomi.push.service.g$c$a r6 = r10.f928a     // Catch: java.lang.Throwable -> Laf
                r6.b(r1)     // Catch: java.lang.Throwable -> Laf
                r2.f932a = r3     // Catch: java.lang.Throwable -> Laf
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Laf
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lb5
                r0 = 1
                long r3 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Throwable -> La6
                r10.f4924a = r3     // Catch: java.lang.Throwable -> La6
                r10.f929a = r0     // Catch: java.lang.Throwable -> La6
                com.xiaomi.push.service.g$b r1 = r2.f933a     // Catch: java.lang.Throwable -> La6
                r1.run()     // Catch: java.lang.Throwable -> La6
                r10.f929a = r5     // Catch: java.lang.Throwable -> La6
                goto L0
            La6:
                r1 = move-exception
                monitor-enter(r10)
                r10.f930b = r0     // Catch: java.lang.Throwable -> Lac
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lac
                throw r1
            Lac:
                r0 = move-exception
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lac
                throw r0
            Laf:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Laf
                throw r1     // Catch: java.lang.Throwable -> Lb5
            Lb2:
                r0 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> Lb2
                throw r0     // Catch: java.lang.Throwable -> Lb5
            Lb5:
                r0 = move-exception
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lb5
                throw r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.g.c.run():void");
        }
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f4928a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        long f932a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        b f933a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        final Object f934a = new Object();

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        boolean f935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f4929b;

        d() {
        }

        void a(long j) {
            synchronized (this.f934a) {
                this.f4929b = j;
            }
        }

        public boolean a() {
            boolean z;
            synchronized (this.f934a) {
                z = !this.f935a && this.f932a > 0;
                this.f935a = true;
            }
            return z;
        }
    }

    static {
        f4920a = SystemClock.elapsedRealtime() > 0 ? SystemClock.elapsedRealtime() : 0L;
        f4921b = f4920a;
    }

    public g() {
        this(false);
    }

    public g(String str) {
        this(str, false);
    }

    public g(String str, boolean z) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        this.f927a = new c(str, z);
        this.f926a = new a(this.f927a);
    }

    public g(boolean z) {
        this("Timer-" + b(), z);
    }

    static synchronized long a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime > f4921b) {
            f4920a += jElapsedRealtime - f4921b;
        }
        f4921b = jElapsedRealtime;
        return f4920a;
    }

    private static synchronized long b() {
        long j;
        j = c;
        c = 1 + j;
        return j;
    }

    private void b(b bVar, long j) {
        synchronized (this.f927a) {
            if (this.f927a.f930b) {
                throw new IllegalStateException("Timer was canceled");
            }
            long jA = j + a();
            if (jA < 0) {
                throw new IllegalArgumentException("Illegal delay to start the TimerTask: " + jA);
            }
            d dVar = new d();
            dVar.f4928a = bVar.f4923a;
            dVar.f933a = bVar;
            dVar.f932a = jA;
            this.f927a.a(dVar);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m561a() {
        this.f927a.a();
    }

    public void a(int i) {
        synchronized (this.f927a) {
            this.f927a.f928a.a(i);
        }
    }

    public void a(int i, b bVar) {
        synchronized (this.f927a) {
            this.f927a.f928a.a(i, bVar);
        }
    }

    public void a(b bVar) {
        if (com.xiaomi.channel.commonutils.logger.b.a() >= 1 || Thread.currentThread() == this.f927a) {
            bVar.run();
        } else {
            com.xiaomi.channel.commonutils.logger.b.d("run job outside job job thread");
            throw new RejectedExecutionException("Run job outside job thread");
        }
    }

    public void a(b bVar, long j) {
        if (j >= 0) {
            b(bVar, j);
            return;
        }
        throw new IllegalArgumentException("delay < 0: " + j);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m562a() {
        return this.f927a.m566a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m563a(int i) {
        boolean zM570a;
        synchronized (this.f927a) {
            zM570a = this.f927a.f928a.m570a(i);
        }
        return zM570a;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m564b() {
        synchronized (this.f927a) {
            this.f927a.f928a.m567a();
        }
    }
}
