package com.ss.android.socialbase.downloader.downloader;

import android.os.SystemClock;
import com.tencent.bugly.CrashModule;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f3282a = "d";
    private long aEy;
    private final com.ss.android.socialbase.downloader.f.c bga;
    private final com.ss.android.socialbase.downloader.f.b bgb;
    private final com.ss.android.socialbase.downloader.h.e bgc;
    private com.ss.android.socialbase.downloader.impls.k bge;
    private com.ss.android.socialbase.downloader.b.c bgf;
    private com.ss.android.socialbase.downloader.f.f bgg;
    private final com.ss.android.socialbase.downloader.i.e bgh;
    private volatile boolean i;
    private volatile boolean j;
    private long l;
    private int m;
    private volatile long o;
    private volatile long p;
    private volatile long q = 0;
    private volatile long r = 0;
    private k bgd = b.DI();

    public d(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.h.e eVar, com.ss.android.socialbase.downloader.f.b bVar, com.ss.android.socialbase.downloader.i.e eVar2) {
        this.bga = cVar;
        k kVar = this.bgd;
        if (kVar instanceof com.ss.android.socialbase.downloader.impls.d) {
            com.ss.android.socialbase.downloader.impls.d dVar = (com.ss.android.socialbase.downloader.impls.d) kVar;
            this.bge = dVar.FG();
            this.bgf = dVar.FH();
        }
        this.bgc = eVar;
        this.bgb = bVar;
        this.bgh = eVar2;
        this.m = b.t();
        this.l = bVar.o();
        this.aEy = this.l;
        String str = f3282a;
        StringBuilder sb = new StringBuilder();
        sb.append("DownloadResponseHandler isHostChunk():");
        sb.append(bVar.e());
        sb.append(" downloadChunk!=null:");
        sb.append(bVar.Ep() != null);
        com.ss.android.socialbase.downloader.e.a.b(str, sb.toString());
        if (bVar.e()) {
            this.p = bVar.r();
        } else {
            this.p = bVar.cb(false);
        }
        this.o = bVar.q();
    }

    public long a() {
        return this.l;
    }

    private boolean e() {
        return this.i || this.j;
    }

    public void b() {
        if (this.i) {
            return;
        }
        this.i = true;
        f();
    }

    public void c() {
        if (this.j) {
            return;
        }
        this.j = true;
        f();
    }

    private void f() {
        ExecutorService executorServiceDE;
        if (this.bgc == null || (executorServiceDE = b.DE()) == null) {
            return;
        }
        executorServiceDE.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.d.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    d.this.bgc.d();
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void a(long j, long j2, long j3) {
        this.l = j;
        this.aEy = j;
        this.o = j2;
        this.p = j3;
    }

    public synchronized void a(long j, long j2) {
        this.o = j;
        this.p = j2;
    }

    public void d() throws com.ss.android.socialbase.downloader.d.a {
        com.ss.android.socialbase.downloader.f.f fVar;
        com.ss.android.socialbase.downloader.f.f fVar2;
        com.ss.android.socialbase.downloader.f.f fVar3;
        com.ss.android.socialbase.downloader.f.f fVar4;
        com.ss.android.socialbase.downloader.f.f fVar5;
        if (e() || this.bgb == null) {
            return;
        }
        long jB = com.ss.android.socialbase.downloader.j.d.b(this.bgc);
        if (jB == 0) {
            throw new com.ss.android.socialbase.downloader.d.g(CrashModule.MODULE_ID, "the content-length is 0");
        }
        long jM = this.bgb.m();
        InputStream inputStream = null;
        try {
            try {
                try {
                    try {
                        this.bgg = com.ss.android.socialbase.downloader.j.d.E(this.bga.l(), this.bga.m());
                        this.bgg.a(this.l);
                        InputStream inputStreamA = this.bgc.a();
                        if (inputStreamA == null) {
                            throw new com.ss.android.socialbase.downloader.d.a(1042, new IOException("inputStream is null"));
                        }
                        byte[] bArr = new byte[this.m];
                        if (e()) {
                            if (inputStreamA != null) {
                                try {
                                    inputStreamA.close();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                            try {
                                a(this.bge);
                                if (this.bgg != null) {
                                    g();
                                }
                                if (fVar5 != null) {
                                    try {
                                        return;
                                    } catch (IOException e2) {
                                        return;
                                    }
                                }
                                return;
                            } finally {
                                fVar5 = this.bgg;
                                if (fVar5 != null) {
                                    try {
                                        fVar5.b();
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                    }
                                }
                            }
                        }
                        while (true) {
                            if (!e()) {
                                int i = inputStreamA.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                if (!this.bga.M() && this.p > this.l - this.aEy && this.p < (this.l - this.aEy) + ((long) i)) {
                                    i = (int) (this.p - (this.l - this.aEy));
                                }
                                this.bgg.a(bArr, 0, i);
                                long j = i;
                                this.l += j;
                                boolean zA = this.bgh.a(j);
                                a(this.bge);
                                a(zA);
                                if (e()) {
                                    if (inputStreamA != null) {
                                        try {
                                            inputStreamA.close();
                                        } catch (IOException e4) {
                                            e4.printStackTrace();
                                        }
                                    }
                                    try {
                                        a(this.bge);
                                        if (this.bgg != null) {
                                            g();
                                        }
                                        if (fVar4 != null) {
                                            try {
                                                return;
                                            } catch (IOException e5) {
                                                return;
                                            }
                                        }
                                        return;
                                    } finally {
                                        fVar4 = this.bgg;
                                        if (fVar4 != null) {
                                            try {
                                                fVar4.b();
                                            } catch (IOException e6) {
                                                e6.printStackTrace();
                                            }
                                        }
                                    }
                                }
                                if (!this.bga.EW()) {
                                    throw new com.ss.android.socialbase.downloader.d.d();
                                }
                                if (!this.bga.M() && this.p >= 0 && this.p <= this.l - this.aEy) {
                                    break;
                                }
                            } else {
                                if (inputStreamA != null) {
                                    try {
                                        inputStreamA.close();
                                    } catch (IOException e7) {
                                        e7.printStackTrace();
                                    }
                                }
                                try {
                                    a(this.bge);
                                    if (this.bgg != null) {
                                        g();
                                    }
                                    if (fVar3 != null) {
                                        try {
                                            return;
                                        } catch (IOException e8) {
                                            return;
                                        }
                                    }
                                    return;
                                } finally {
                                    fVar3 = this.bgg;
                                    if (fVar3 != null) {
                                        try {
                                            fVar3.b();
                                        } catch (IOException e9) {
                                            e9.printStackTrace();
                                        }
                                    }
                                }
                            }
                        }
                        if (inputStreamA != null) {
                            try {
                                inputStreamA.close();
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        }
                        try {
                            a(this.bge);
                            if (this.bgg != null) {
                                g();
                            }
                            com.ss.android.socialbase.downloader.f.f fVar6 = this.bgg;
                            if (fVar6 != null) {
                                fVar6.b();
                            }
                            if (this.bga.M()) {
                                return;
                            }
                            long j2 = this.l - this.aEy;
                            if (j2 >= 0 && this.p >= 0 && this.p != j2) {
                                throw new com.ss.android.socialbase.downloader.d.a(1051, String.format("handle data length[%d] != content length[%d] downloadChunkContentLen[%d], range[%d, %d) , current offset[%d] , handle start from %d", Long.valueOf(j2), Long.valueOf(jB), Long.valueOf(this.p), Long.valueOf(jM), Long.valueOf(this.o), Long.valueOf(this.l), Long.valueOf(this.aEy)));
                            }
                        } catch (Throwable th) {
                            com.ss.android.socialbase.downloader.f.f fVar7 = this.bgg;
                            if (fVar7 == null) {
                                throw th;
                            }
                            try {
                                fVar7.b();
                                throw th;
                            } catch (IOException e11) {
                                e11.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                } catch (com.ss.android.socialbase.downloader.d.a e13) {
                    throw e13;
                }
            } catch (Throwable th2) {
                if (e()) {
                    if (0 != 0) {
                        try {
                            inputStream.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                    }
                    try {
                        a(this.bge);
                        if (this.bgg != null) {
                            g();
                        }
                        if (fVar2 != null) {
                            try {
                                return;
                            } catch (IOException e15) {
                                return;
                            }
                        }
                        return;
                    } finally {
                        fVar2 = this.bgg;
                        if (fVar2 != null) {
                            try {
                                fVar2.b();
                            } catch (IOException e16) {
                                e16.printStackTrace();
                            }
                        }
                    }
                }
                com.ss.android.socialbase.downloader.j.d.a(th2, "DownloadResponseHandler");
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException e17) {
                        e17.printStackTrace();
                    }
                }
                try {
                    a(this.bge);
                    if (this.bgg != null) {
                        g();
                    }
                    com.ss.android.socialbase.downloader.f.f fVar8 = this.bgg;
                    if (fVar8 != null) {
                        fVar8.b();
                    }
                } catch (Throwable th3) {
                    com.ss.android.socialbase.downloader.f.f fVar9 = this.bgg;
                    if (fVar9 == null) {
                        throw th3;
                    }
                    try {
                        fVar9.b();
                        throw th3;
                    } catch (IOException e18) {
                        e18.printStackTrace();
                        throw th3;
                    }
                }
            }
        } catch (Throwable th4) {
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException e19) {
                    e19.printStackTrace();
                }
            }
            try {
                a(this.bge);
                if (this.bgg != null) {
                    g();
                }
                if (fVar == null) {
                    throw th4;
                }
                try {
                    throw th4;
                } catch (IOException e20) {
                    throw th4;
                }
            } finally {
                fVar = this.bgg;
                if (fVar != null) {
                    try {
                        fVar.b();
                    } catch (IOException e21) {
                        e21.printStackTrace();
                    }
                }
            }
        }
    }

    private void a(boolean z) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.l - this.q;
        long j2 = jUptimeMillis - this.r;
        if (z || com.ss.android.socialbase.downloader.j.d.a(j, j2)) {
            g();
            this.q = this.l;
            this.r = jUptimeMillis;
        }
    }

    private synchronized void g() {
        boolean z;
        try {
            this.bgg.a();
            z = true;
        } catch (IOException unused) {
            z = false;
        }
        if (z) {
            boolean z2 = this.bga.Fr() > 1;
            n nVarCA = com.ss.android.socialbase.downloader.impls.l.cA(com.ss.android.socialbase.downloader.j.d.c());
            if (z2) {
                a(this.bgf);
                if (nVarCA != null) {
                    nVarCA.t(this.bga);
                } else {
                    this.bgf.i(this.bga.g(), this.bga.Q());
                }
            } else if (nVarCA != null) {
                nVarCA.t(this.bga);
            } else {
                this.bgf.i(this.bgb.l(), this.l);
            }
        }
    }

    private void a(k kVar) {
        n nVar;
        com.ss.android.socialbase.downloader.f.b bVarEq;
        if (kVar == null) {
            return;
        }
        boolean z = kVar instanceof com.ss.android.socialbase.downloader.b.c;
        if (z) {
            n nVarCA = com.ss.android.socialbase.downloader.impls.l.cA(com.ss.android.socialbase.downloader.j.d.c());
            if (nVarCA == null) {
                return;
            } else {
                nVar = nVarCA;
            }
        } else {
            nVar = null;
        }
        if (this.bgb.e()) {
            bVarEq = this.bgb.Eq();
        } else {
            bVarEq = this.bgb;
        }
        if (bVarEq != null) {
            bVarEq.b(this.l);
            if (z && nVar != null) {
                nVar.a(bVarEq.l(), bVarEq.t(), bVarEq.b(), this.l);
            } else {
                kVar.a(bVarEq.l(), bVarEq.t(), bVarEq.b(), this.l);
            }
            if (bVarEq.i()) {
                boolean z2 = false;
                if (bVarEq.j()) {
                    long jK = bVarEq.k();
                    if (jK > this.l) {
                        if (z && nVar != null) {
                            nVar.a(bVarEq.l(), bVarEq.b(), jK);
                        } else {
                            kVar.a(bVarEq.l(), bVarEq.b(), jK);
                        }
                        z2 = true;
                    }
                }
                if (z2) {
                    return;
                }
                if (z && nVar != null) {
                    nVar.a(bVarEq.l(), bVarEq.b(), this.l);
                    return;
                } else {
                    kVar.a(bVarEq.l(), bVarEq.b(), this.l);
                    return;
                }
            }
            return;
        }
        if (this.bgb.e()) {
            if (z && nVar != null) {
                nVar.a(this.bgb.l(), this.bgb.t(), this.l);
            } else {
                kVar.a(this.bgb.l(), this.bgb.t(), this.l);
            }
        }
    }
}
