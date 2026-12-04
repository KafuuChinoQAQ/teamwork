package com.ss.android.socialbase.downloader.i;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ss.android.socialbase.downloader.a.j;
import com.ss.android.socialbase.downloader.c.aa;
import com.ss.android.socialbase.downloader.c.ae;
import com.ss.android.socialbase.downloader.c.u;
import com.ss.android.socialbase.downloader.c.v;
import com.ss.android.socialbase.downloader.c.z;
import com.ss.android.socialbase.downloader.downloader.h;
import com.ss.android.socialbase.downloader.downloader.i;
import com.ss.android.socialbase.downloader.downloader.k;
import com.ss.android.socialbase.downloader.downloader.r;
import com.ss.android.socialbase.downloader.h.g;
import com.ss.android.socialbase.downloader.impls.DownloadHandleService;
import com.tencent.bugly.CrashModule;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLHandshakeException;

/* JADX INFO: loaded from: classes.dex */
public class c implements e, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3305a = "c";
    private String D;
    private final com.ss.android.socialbase.downloader.f.d bdU;
    private r bec;
    private z bhA;
    private v bhB;
    private com.ss.android.socialbase.downloader.downloader.d bho;
    private final k bhq;
    private com.ss.android.socialbase.downloader.f.c bhr;
    private final i bhs;
    private final h bht;
    private final com.ss.android.socialbase.downloader.downloader.e bhu;
    private AlarmManager bhv;
    private volatile com.ss.android.socialbase.downloader.d.a bhw;
    private i bhx;
    private com.ss.android.socialbase.downloader.h.e bhy;
    private com.ss.android.socialbase.downloader.h.c bhz;
    private AtomicInteger d;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private final AtomicBoolean l;
    private volatile boolean c = false;
    private final ArrayList<b> e = new ArrayList<>();
    private volatile com.ss.android.socialbase.downloader.a.k bhp = com.ss.android.socialbase.downloader.a.k.RUN_STATUS_NONE;
    private volatile int A = 5;
    private boolean B = false;
    private boolean C = false;

    public c(com.ss.android.socialbase.downloader.f.d dVar, Handler handler) {
        this.bdU = dVar;
        if (dVar != null) {
            this.bhr = dVar.Ed();
            this.bhx = dVar.Fv();
            this.bhA = dVar.Fx();
            this.bhB = dVar.Fy();
            if (dVar.Fw() != null) {
                this.bec = dVar.Fw();
            } else {
                this.bec = com.ss.android.socialbase.downloader.downloader.b.DP();
            }
        }
        g();
        this.bhq = com.ss.android.socialbase.downloader.downloader.b.DI();
        this.bhs = com.ss.android.socialbase.downloader.downloader.b.DN();
        this.bht = com.ss.android.socialbase.downloader.downloader.b.DO();
        this.bhu = new com.ss.android.socialbase.downloader.downloader.e(dVar, handler);
        this.bhv = com.ss.android.socialbase.downloader.downloader.b.DB();
        this.l = new AtomicBoolean(true);
    }

    private void g() {
        com.ss.android.socialbase.downloader.f.c cVar = this.bhr;
        if (cVar == null) {
            return;
        }
        int iD = cVar.D() - this.bhr.EK();
        if (iD < 0) {
            iD = 0;
        }
        AtomicInteger atomicInteger = this.d;
        if (atomicInteger == null) {
            this.d = new AtomicInteger(iD);
        } else {
            atomicInteger.set(iD);
        }
    }

    public void a() {
        this.bhp = com.ss.android.socialbase.downloader.a.k.RUN_STATUS_PAUSE;
        com.ss.android.socialbase.downloader.downloader.d dVar = this.bho;
        if (dVar != null) {
            dVar.b();
        } else {
            n();
            this.bhp = com.ss.android.socialbase.downloader.a.k.RUN_STATUS_PAUSE;
            k();
        }
        try {
            for (b bVar : (ArrayList) this.e.clone()) {
                if (bVar != null) {
                    bVar.a();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void b() {
        this.bhp = com.ss.android.socialbase.downloader.a.k.RUN_STATUS_CANCELED;
        com.ss.android.socialbase.downloader.downloader.d dVar = this.bho;
        if (dVar != null) {
            dVar.c();
        } else {
            n();
            this.bhp = com.ss.android.socialbase.downloader.a.k.RUN_STATUS_CANCELED;
            k();
        }
        try {
            for (b bVar : (ArrayList) this.e.clone()) {
                if (bVar != null) {
                    bVar.b();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public com.ss.android.socialbase.downloader.f.d FF() {
        return this.bdU;
    }

    private int a(long j, List<com.ss.android.socialbase.downloader.f.b> list) {
        int iA;
        if (w()) {
            if (!this.h) {
                i iVar = this.bhx;
                if (iVar != null) {
                    iA = iVar.a(j);
                } else {
                    iA = this.bhs.a(j);
                }
                com.ss.android.socialbase.downloader.h.h hVarFE = g.FD().FE();
                com.ss.android.socialbase.downloader.e.a.b(f3305a, String.format("NetworkQuality is : %s", hVarFE.name()));
                this.bhr.d(hVarFE.name());
                h hVar = this.bht;
                if (hVar != null) {
                    iA = hVar.a(iA, hVarFE);
                }
            } else if (list != null) {
                iA = list.size();
            } else {
                iA = this.bhr.Fr();
            }
            if (iA <= 0) {
                iA = 1;
            }
        } else {
            iA = 1;
        }
        if (com.ss.android.socialbase.downloader.e.a.a()) {
            com.ss.android.socialbase.downloader.e.a.b(f3305a, String.format("chunk count : %s for %s contentLen:%s", String.valueOf(iA), this.bhr.h(), String.valueOf(j)));
        }
        return iA;
    }

    private boolean h() {
        int iQ = this.bhr.q();
        if (iQ == 1 || this.bhr.EP()) {
            return true;
        }
        if (iQ == -2 || iQ == -4) {
            return false;
        }
        c(new com.ss.android.socialbase.downloader.d.a(1000, "The download Task can't start, because its status is not prepare:" + iQ));
        return false;
    }

    private void i() throws com.ss.android.socialbase.downloader.d.b {
        try {
            int iG = this.bhr.g();
            if (this.bhq != null) {
                com.ss.android.socialbase.downloader.f.c cVarGF = this.bhq.gF(iG);
                boolean z = true;
                if ((cVarGF != null && cVarGF.Fq()) || cVarGF == null) {
                    this.bhr.Fi();
                } else {
                    String strK = this.bhr.k();
                    String strA = this.bhr.A();
                    this.bhr.a(cVarGF, true);
                    if (strK.equals(cVarGF.k()) && com.ss.android.socialbase.downloader.j.d.a(cVarGF, false, strA)) {
                        throw new com.ss.android.socialbase.downloader.d.b(cVarGF.h());
                    }
                    if (com.ss.android.socialbase.downloader.downloader.b.s(cVarGF) != iG) {
                        try {
                            this.bhq.gH(iG);
                        } catch (SQLiteException e) {
                            e.printStackTrace();
                        }
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    try {
                        this.bhq.c(this.bhr);
                    } catch (SQLiteException e2) {
                        e2.printStackTrace();
                    }
                }
            }
            g();
        } catch (com.ss.android.socialbase.downloader.d.b e3) {
            throw e3;
        } catch (Throwable th) {
            com.ss.android.socialbase.downloader.f.d dVar = this.bdU;
            if (dVar == null || this.bhr == null) {
                return;
            }
            com.ss.android.socialbase.downloader.g.a.a(dVar.Fu(), this.bhr, new com.ss.android.socialbase.downloader.d.a(1003, com.ss.android.socialbase.downloader.j.d.b(th, "checkTaskCache")), this.bhr.q());
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        try {
            aa aaVarFs = this.bdU.Fs();
            if (aaVarFs != null && aaVarFs.a()) {
                this.bhu.e();
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!h()) {
            ae aeVarFu = this.bdU.Fu();
            com.ss.android.socialbase.downloader.f.c cVar = this.bhr;
            com.ss.android.socialbase.downloader.d.a aVar = new com.ss.android.socialbase.downloader.d.a(1003, "task status is invalid");
            com.ss.android.socialbase.downloader.f.c cVar2 = this.bhr;
            com.ss.android.socialbase.downloader.g.a.a(aeVarFu, cVar, aVar, cVar2 != null ? cVar2.q() : 0);
            return;
        }
        while (true) {
            j();
            if (!this.B) {
                return;
            }
            if (this.A > 0) {
                this.A--;
            } else {
                if (this.bhr.Q() != this.bhr.ED()) {
                    com.ss.android.socialbase.downloader.e.a.b(f3305a, this.bhr.d());
                    this.bhu.b(new com.ss.android.socialbase.downloader.d.g(1027, "current bytes is not equals to total bytes, bytes invalid retry status is : " + this.bhr.EC()));
                    return;
                }
                if (this.bhr.Q() <= 0) {
                    com.ss.android.socialbase.downloader.e.a.b(f3305a, this.bhr.d());
                    this.bhu.b(new com.ss.android.socialbase.downloader.d.g(1026, "curBytes is 0, bytes invalid retry status is : " + this.bhr.EC()));
                    return;
                }
                if (this.bhr.ED() <= 0) {
                    com.ss.android.socialbase.downloader.e.a.b(f3305a, this.bhr.d());
                    this.bhu.b(new com.ss.android.socialbase.downloader.d.g(1044, "TotalBytes is 0, bytes invalid retry status is : " + this.bhr.EC()));
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ce  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void j() {
        boolean z;
        long jE;
        try {
            this.bhp = com.ss.android.socialbase.downloader.a.k.RUN_STATUS_NONE;
            this.bhr.H();
            try {
                i();
                z = false;
            } catch (com.ss.android.socialbase.downloader.d.b e) {
                com.ss.android.socialbase.downloader.e.a.b(f3305a, "file exist " + e.c());
                this.D = e.c();
                z = true;
            }
            if (!this.B) {
                this.bhu.b();
            }
            this.B = false;
            if (q()) {
                k();
                return;
            }
            if (!TextUtils.isEmpty(this.D) && z) {
                if (this.D.equals(this.bhr.n())) {
                    this.bhp = com.ss.android.socialbase.downloader.a.k.RUN_STATUS_END_RIGHT_NOW;
                } else {
                    this.bhp = com.ss.android.socialbase.downloader.a.k.RUN_STATUS_END_FOR_FILE_EXIST;
                }
                k();
                return;
            }
            com.ss.android.socialbase.downloader.h.a.FC().b();
            while (true) {
                if (q()) {
                    k();
                    return;
                }
                try {
                    try {
                        try {
                            y();
                            v();
                            x();
                            List<com.ss.android.socialbase.downloader.f.b> listGG = this.bhq.gG(this.bhr.g());
                            b(listGG);
                            String strEv = this.bhr.Ev();
                            if (q()) {
                                n();
                                k();
                                return;
                            }
                            if (!this.h) {
                                jE = 0;
                            } else if (this.bhr.Fr() == 1) {
                                jE = this.bhr.Q();
                            } else if (listGG == null || listGG.size() <= 1) {
                                jE = 0;
                            } else {
                                jE = E(listGG);
                                if (jE < 0) {
                                    jE = 0;
                                }
                            }
                            com.ss.android.socialbase.downloader.f.b bVarAb = ab(jE);
                            List<com.ss.android.socialbase.downloader.f.e> listE = e(bVarAb);
                            if (!this.C && this.bhr.Ey()) {
                                try {
                                    this.bhz = com.ss.android.socialbase.downloader.downloader.b.d(strEv, listE);
                                } catch (Throwable th) {
                                    this.bhr.a(com.ss.android.socialbase.downloader.j.d.p(th));
                                }
                            }
                            if (this.bhz == null) {
                                e(strEv, listE);
                                a(this.bhy, jE);
                            } else {
                                try {
                                    a(this.bhz, jE);
                                } catch (Throwable unused) {
                                    this.C = true;
                                    e(strEv, listE);
                                    a(this.bhy, jE);
                                }
                            }
                            if (q()) {
                                n();
                                k();
                                return;
                            }
                            long jED = this.bhr.ED();
                            a(jED, this.bhr.l(), this.bhr.m());
                            int iA = a(jED, listGG);
                            if (q()) {
                                n();
                                k();
                                return;
                            }
                            if (iA <= 0) {
                                throw new com.ss.android.socialbase.downloader.d.a(1032, "chunkCount is 0");
                            }
                            this.g = iA == 1;
                            if (!this.g) {
                                m();
                                if (!q()) {
                                    if (!this.h) {
                                        a(jED, iA);
                                        break;
                                    } else {
                                        a(iA, listGG);
                                        break;
                                    }
                                }
                                n();
                                k();
                                return;
                            }
                            e(strEv, listE);
                            if (!q()) {
                                a(bVarAb, this.bhy);
                                break;
                            } else {
                                n();
                                k();
                                return;
                            }
                        } catch (a e2) {
                            try {
                                com.ss.android.socialbase.downloader.e.a.b(f3305a, "retry throwable for " + e2.a());
                                if (this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_PAUSE) {
                                    break;
                                }
                                if (this.d != null && this.d.get() > 0) {
                                    this.bhr.e(this.d.decrementAndGet());
                                    this.bhr.a(5);
                                } else {
                                    if (this.d == null) {
                                        c(new com.ss.android.socialbase.downloader.d.a(1043, "retry for Throwable, but retain retry time is NULL, last error is" + e2.a()));
                                        break;
                                    }
                                    if (!this.bhr.Ff()) {
                                        c(new com.ss.android.socialbase.downloader.d.a(1018, String.format("retry for Throwable, but retry Time %s all used, last error is %s", String.valueOf(this.bhr.D()), e2.a())));
                                        break;
                                    } else {
                                        this.bhr.a(5);
                                        this.d.set(this.bhr.D());
                                    }
                                }
                                n();
                            } catch (Throwable th2) {
                                n();
                                throw th2;
                            }
                        }
                    } catch (com.ss.android.socialbase.downloader.d.a e3) {
                        if (this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_PAUSE) {
                            break;
                        }
                        if (e3.a() != 1025 && e3.a() != 1009) {
                            if (!a(e3)) {
                                c(e3);
                                break;
                            }
                            if (com.ss.android.socialbase.downloader.j.d.a(e3)) {
                                z();
                            }
                            if (a(e3, 0L) == com.ss.android.socialbase.downloader.d.h.RETURN) {
                                n();
                                k();
                                return;
                            }
                            n();
                        }
                        this.bhp = com.ss.android.socialbase.downloader.a.k.RUN_STATUS_END_RIGHT_NOW;
                        n();
                        k();
                        return;
                    }
                } catch (Throwable th3) {
                    if (this.bhp != com.ss.android.socialbase.downloader.a.k.RUN_STATUS_PAUSE) {
                        c(new com.ss.android.socialbase.downloader.d.a(1045, th3));
                    }
                }
                n();
            }
            n();
            k();
        } catch (Throwable th4) {
            k();
            throw th4;
        }
    }

    private void k() {
        boolean zR;
        boolean z;
        boolean z2 = (this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_PAUSE || this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_CANCELED) ? false : true;
        try {
            zR = r();
            z = false;
        } catch (Exception e) {
            if (e instanceof com.ss.android.socialbase.downloader.d.a) {
                this.bhu.b((com.ss.android.socialbase.downloader.d.a) e);
            } else {
                this.bhu.b(new com.ss.android.socialbase.downloader.d.a(1046, e));
            }
            zR = true;
            z = true;
        }
        if (zR || z) {
            this.l.set(false);
            if (z2) {
                try {
                    com.ss.android.socialbase.downloader.impls.a aVarDM = com.ss.android.socialbase.downloader.downloader.b.DM();
                    if (aVarDM != null) {
                        aVarDM.d(this.bhr.g());
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    th.printStackTrace();
                    ae aeVarFu = this.bdU.Fu();
                    com.ss.android.socialbase.downloader.f.c cVar = this.bhr;
                    com.ss.android.socialbase.downloader.d.a aVar = new com.ss.android.socialbase.downloader.d.a(1014, com.ss.android.socialbase.downloader.j.d.b(th, "removeDownloadRunnable"));
                    com.ss.android.socialbase.downloader.f.c cVar2 = this.bhr;
                    com.ss.android.socialbase.downloader.g.a.a(aeVarFu, cVar, aVar, cVar2 != null ? cVar2.q() : 0);
                    return;
                }
            }
            return;
        }
        this.B = true;
        com.ss.android.socialbase.downloader.e.a.b(f3305a, "jump to restart");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void e(String str, List<com.ss.android.socialbase.downloader.f.e> list) throws a, com.ss.android.socialbase.downloader.d.a {
        try {
            if (this.bhy != null) {
                return;
            }
            try {
                this.bhy = com.ss.android.socialbase.downloader.downloader.b.a(this.bhr.o(), this.bhr.C(), str, list);
            } catch (com.ss.android.socialbase.downloader.d.a e) {
                throw e;
            } catch (Throwable th) {
                if (com.ss.android.socialbase.downloader.j.d.n(th)) {
                    a("", "http code 416");
                } else if (com.ss.android.socialbase.downloader.j.d.m(th)) {
                    a("", "http code 412");
                } else {
                    com.ss.android.socialbase.downloader.j.d.a(th, "CreateFirstConnection");
                }
            }
            a(this.bhy);
            if (this.bhy == null) {
                throw new com.ss.android.socialbase.downloader.d.a(1022, new IOException("download can't continue, firstConnection is null"));
            }
        } catch (Throwable th2) {
            a(this.bhy);
            throw th2;
        }
    }

    private void l() {
        com.ss.android.socialbase.downloader.h.c cVar = this.bhz;
        if (cVar != null) {
            cVar.c();
            this.bhz = null;
        }
    }

    private void m() {
        com.ss.android.socialbase.downloader.h.e eVar = this.bhy;
        if (eVar != null) {
            eVar.d();
            this.bhy = null;
        }
    }

    private void n() {
        l();
        m();
    }

    private com.ss.android.socialbase.downloader.f.b ab(long j) {
        return new com.ss.android.socialbase.downloader.f.b.a(this.bhr.g()).hp(-1).W(0L).aa(j).X(j).Y(0L).Z(this.bhr.ED() - j).Er();
    }

    private List<com.ss.android.socialbase.downloader.f.e> e(com.ss.android.socialbase.downloader.f.b bVar) {
        return com.ss.android.socialbase.downloader.j.d.a(this.bhr.Eu(), this.bhr.T(), bVar);
    }

    private void o() throws com.ss.android.socialbase.downloader.d.a {
        if (this.bho != null) {
            if (this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_CANCELED) {
                this.bhr.a(-4);
                this.bho.c();
            } else if (this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_PAUSE) {
                this.bhr.a(-2);
                this.bho.b();
            } else {
                this.bho.d();
            }
        }
    }

    private long E(List<com.ss.android.socialbase.downloader.f.b> list) {
        if (!this.h || list == null || list.isEmpty()) {
            return -1L;
        }
        long jO = -1;
        for (com.ss.android.socialbase.downloader.f.b bVar : list) {
            if (bVar != null && (bVar.o() <= bVar.q() || bVar.q() == 0)) {
                if (jO == -1 || jO > bVar.o()) {
                    jO = bVar.o();
                }
            }
        }
        return jO;
    }

    private boolean p() {
        return this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_CANCELED || this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_PAUSE;
    }

    private boolean q() {
        if (!p() && this.bhr.q() != -2) {
            return false;
        }
        if (p()) {
            return true;
        }
        if (this.bhr.q() == -2) {
            this.bhp = com.ss.android.socialbase.downloader.a.k.RUN_STATUS_PAUSE;
            return true;
        }
        if (this.bhr.q() != -4) {
            return true;
        }
        this.bhp = com.ss.android.socialbase.downloader.a.k.RUN_STATUS_CANCELED;
        return true;
    }

    private boolean r() {
        com.ss.android.socialbase.downloader.h.a.FC().c();
        if (this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_ERROR) {
            this.bhu.b(this.bhw);
        } else if (this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_CANCELED) {
            this.bhu.c();
        } else if (this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_PAUSE) {
            this.bhu.d();
        } else if (this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_END_RIGHT_NOW) {
            this.bhu.g();
        } else if (this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_END_FOR_FILE_EXIST) {
            try {
                this.bhu.a(this.D);
            } catch (com.ss.android.socialbase.downloader.d.a e) {
                this.bhu.b(e);
            }
        } else {
            if (this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_ALL_CHUNK_RETRY_WITH_RESET) {
                this.bhu.a(this.bhw, false);
                return false;
            }
            if (this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_WAITING_ASYNC_HANDLER) {
                return true;
            }
            if (this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_RETRY_DELAY && !s()) {
                com.ss.android.socialbase.downloader.e.a.b(f3305a, "doTaskStatusHandle retryDelay");
                u();
                return this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_RETRY_DELAY;
            }
            try {
                if (!t()) {
                    return false;
                }
                this.bhu.f();
            } catch (Throwable th) {
                c(new com.ss.android.socialbase.downloader.d.a(1008, com.ss.android.socialbase.downloader.j.d.b(th, "doTaskStatusHandle onComplete")));
            }
        }
        return true;
    }

    private boolean s() {
        if (this.bhr.Fr() <= 1) {
            return this.bhr.Q() > 0 && this.bhr.Q() == this.bhr.ED();
        }
        List<com.ss.android.socialbase.downloader.f.b> listGG = this.bhq.gG(this.bhr.g());
        if (listGG == null || listGG.size() <= 1) {
            return false;
        }
        for (com.ss.android.socialbase.downloader.f.b bVar : listGG) {
            if (bVar == null || !bVar.j()) {
                return false;
            }
        }
        return true;
    }

    private boolean t() {
        if (this.bhr.EZ()) {
            com.ss.android.socialbase.downloader.f.c cVar = this.bhr;
            cVar.c(cVar.Q());
        }
        if (this.bhr.Q() > 0) {
            if (this.bhr.M()) {
                return true;
            }
            if (this.bhr.ED() > 0 && this.bhr.Q() == this.bhr.ED()) {
                return true;
            }
        }
        this.bhr.a(com.ss.android.socialbase.downloader.a.b.BYTE_INVALID_RETRY_STATUS_RESTART);
        this.bhr.Fi();
        this.bhq.c(this.bhr);
        this.bhq.e(this.bhr.g());
        com.ss.android.socialbase.downloader.j.d.a(this.bhr);
        return false;
    }

    private void u() {
        long jBi = this.bec.bi(this.bhr.EK(), this.bhr.D());
        try {
            try {
                Intent intent = new Intent("com.ss.android.downloader.action.DOWNLOAD_WAKEUP");
                intent.putExtra("extra_download_id", this.bhr.g());
                intent.setClass(com.ss.android.socialbase.downloader.downloader.b.DQ(), DownloadHandleService.class);
                if (Build.VERSION.SDK_INT >= 19) {
                    this.bhv.setExact(2, SystemClock.elapsedRealtime() + jBi, PendingIntent.getService(com.ss.android.socialbase.downloader.downloader.b.DQ(), this.bhr.g(), intent, 1073741824));
                } else {
                    this.bhv.set(2, SystemClock.elapsedRealtime() + jBi, PendingIntent.getService(com.ss.android.socialbase.downloader.downloader.b.DQ(), this.bhr.g(), intent, 1073741824));
                }
            } catch (Throwable th) {
                boolean z = false;
                if (th instanceof NoSuchMethodError) {
                    try {
                        Intent intent2 = new Intent("com.ss.android.downloader.action.DOWNLOAD_WAKEUP");
                        intent2.setClass(com.ss.android.socialbase.downloader.downloader.b.DQ(), DownloadHandleService.class);
                        intent2.putExtra("extra_download_id", this.bhr.g());
                        this.bhv.set(2, SystemClock.elapsedRealtime() + jBi, PendingIntent.getService(com.ss.android.socialbase.downloader.downloader.b.DQ(), this.bhr.g(), intent2, 1073741824));
                        z = true;
                    } catch (Throwable unused) {
                    }
                }
                if (!z) {
                    this.bhp = com.ss.android.socialbase.downloader.a.k.RUN_STATUS_NONE;
                }
            }
        } finally {
            this.bhp = com.ss.android.socialbase.downloader.a.k.RUN_STATUS_RETRY_DELAY;
            this.bhr.a(j.DELAY_RETRY_WAITING);
            this.bhq.c(this.bhr);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void v() throws a, com.ss.android.socialbase.downloader.d.a {
        com.ss.android.socialbase.downloader.impls.a aVarDM;
        int iG = this.bhr.g();
        int iS = com.ss.android.socialbase.downloader.downloader.b.s(this.bhr);
        if (this.bhr.Fe()) {
            throw new com.ss.android.socialbase.downloader.d.a(1009, "file has downloaded");
        }
        com.ss.android.socialbase.downloader.f.c cVarGF = this.bhq.gF(iS);
        if (cVarGF == null || (aVarDM = com.ss.android.socialbase.downloader.downloader.b.DM()) == null || cVarGF.g() == iG || !cVarGF.c(this.bhr)) {
            return;
        }
        if (aVarDM.a(cVarGF.g())) {
            this.bhq.gH(iG);
            throw new com.ss.android.socialbase.downloader.d.a(1025, "another same task is downloading");
        }
        List<com.ss.android.socialbase.downloader.f.b> listGG = this.bhq.gG(iS);
        com.ss.android.socialbase.downloader.j.d.a(this.bhr);
        this.bhq.gH(iS);
        if (cVarGF == null || !cVarGF.Fm()) {
            return;
        }
        this.bhr.a(cVarGF, false);
        this.bhq.c(this.bhr);
        if (listGG != null) {
            for (com.ss.android.socialbase.downloader.f.b bVar : listGG) {
                bVar.b(iG);
                this.bhq.a(bVar);
            }
        }
        throw new a("retry task because id generator changed");
    }

    private void a(int i, List<com.ss.android.socialbase.downloader.f.b> list) throws com.ss.android.socialbase.downloader.d.a {
        if (list.size() != i) {
            throw new com.ss.android.socialbase.downloader.d.a(1033, new IllegalArgumentException());
        }
        a(list, this.bhr.ED());
    }

    private void a(long j, int i) throws com.ss.android.socialbase.downloader.d.a {
        long j2 = j / ((long) i);
        int iG = this.bhr.g();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        long j3 = 0;
        while (i2 < i) {
            com.ss.android.socialbase.downloader.f.b bVarEr = new com.ss.android.socialbase.downloader.f.b.a(iG).hp(i2).W(j3).aa(j3).X(j3).Y(i2 == i + (-1) ? 0L : (j3 + j2) - 1).Er();
            arrayList.add(bVarEr);
            this.bhq.a(bVarEr);
            j3 += j2;
            i2++;
        }
        this.bhr.b(i);
        this.bhq.bh(iG, i);
        a(arrayList, j);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void a(List<com.ss.android.socialbase.downloader.f.b> list, long j) throws com.ss.android.socialbase.downloader.d.a {
        long jQ;
        for (com.ss.android.socialbase.downloader.f.b bVar : list) {
            if (bVar != null) {
                if (bVar.q() == 0) {
                    jQ = j - bVar.o();
                } else {
                    jQ = (bVar.q() - bVar.o()) + 1;
                }
                if (jQ > 0) {
                    bVar.a(jQ);
                    if (this.bhr.J() && this.bhy != null && !this.bhr.Ey()) {
                        if (bVar.t() == 0) {
                            this.e.add(new b(bVar, this.bdU, this.bhy, this));
                        } else if (bVar.t() > 0) {
                            this.e.add(new b(bVar, this.bdU, this));
                        }
                    } else {
                        this.e.add(new b(bVar, this.bdU, this));
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList(this.e.size());
        for (b bVar2 : this.e) {
            if (this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_CANCELED) {
                bVar2.b();
            } else if (this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_PAUSE) {
                bVar2.a();
            } else {
                arrayList.add(Executors.callable(bVar2));
            }
        }
        if (q()) {
            return;
        }
        try {
            com.ss.android.socialbase.downloader.impls.e.b(arrayList);
        } catch (InterruptedException e) {
            throw new com.ss.android.socialbase.downloader.d.a(1020, e);
        }
    }

    private void a(com.ss.android.socialbase.downloader.f.b bVar, com.ss.android.socialbase.downloader.h.e eVar) throws com.ss.android.socialbase.downloader.d.a {
        bVar.a(this.bhr.ED() - bVar.o());
        this.bhr.b(1);
        this.bhq.bh(this.bhr.g(), 1);
        this.bho = new com.ss.android.socialbase.downloader.downloader.d(this.bhr, eVar, bVar, this);
        o();
    }

    private class a extends Throwable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3307b;

        public a(String str) {
            super(str);
            this.f3307b = str;
        }

        public String a() {
            return this.f3307b;
        }
    }

    private boolean w() {
        com.ss.android.socialbase.downloader.f.c cVar = this.bhr;
        return cVar != null && (!this.h || cVar.Fr() > 1) && this.i && !this.k;
    }

    private void a(long j, String str, String str2) throws com.ss.android.socialbase.downloader.d.a {
        if (com.ss.android.socialbase.downloader.j.d.a(j)) {
            return;
        }
        com.ss.android.socialbase.downloader.f.f fVarE = com.ss.android.socialbase.downloader.j.d.E(str, str2);
        try {
            long length = j - new File(str, str2).length();
            long jB = com.ss.android.socialbase.downloader.j.d.b(str);
            if (jB < length) {
                throw new com.ss.android.socialbase.downloader.d.e(jB, length);
            }
            if (!this.bhr.W() && length > com.ss.android.socialbase.downloader.j.d.a()) {
                throw new com.ss.android.socialbase.downloader.d.f(com.ss.android.socialbase.downloader.j.d.a(), length);
            }
            try {
                fVarE.b(j);
                if (fVarE != null) {
                    try {
                        fVarE.b();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            } catch (IOException e2) {
                throw new com.ss.android.socialbase.downloader.d.a(1040, e2);
            }
        } catch (Throwable th) {
            if (fVarE != null) {
                try {
                    fVarE.b();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            throw th;
        }
    }

    private void x() throws com.ss.android.socialbase.downloader.d.g {
        if (this.bhr.x() && !com.ss.android.socialbase.downloader.j.d.a(com.ss.android.socialbase.downloader.downloader.b.DQ(), "android.permission.ACCESS_NETWORK_STATE")) {
            throw new com.ss.android.socialbase.downloader.d.g(1019, String.format("download task need permission:%s", "android.permission.ACCESS_NETWORK_STATE"));
        }
        if (!this.bhr.EW()) {
            throw new com.ss.android.socialbase.downloader.d.d();
        }
    }

    private void y() throws com.ss.android.socialbase.downloader.d.a {
        if (TextUtils.isEmpty(this.bhr.k())) {
            throw new com.ss.android.socialbase.downloader.d.a(1028, "download savePath can not be empty");
        }
        if (TextUtils.isEmpty(this.bhr.h())) {
            throw new com.ss.android.socialbase.downloader.d.a(1029, "download name can not be empty");
        }
        File file = new File(this.bhr.k());
        if (!file.exists()) {
            if (!file.mkdirs()) {
                throw new com.ss.android.socialbase.downloader.d.a(1030, "download savePath directory can not created");
            }
        } else if (!file.isDirectory()) {
            throw new com.ss.android.socialbase.downloader.d.a(1031, "download savePath is not a directory");
        }
    }

    private boolean e(int i, String str, String str2) {
        if (i == 412) {
            return true;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.equals(str2) || !(this.j || this.i)) {
            return (i == 201 || i == 416) && this.bhr.Q() > 0;
        }
        return true;
    }

    private void a(String str, String str2) throws a {
        this.bhq.e(this.bhr.g());
        com.ss.android.socialbase.downloader.j.d.a(this.bhr);
        this.h = false;
        this.bhr.f(str);
        this.bhq.c(this.bhr);
        throw new a(str2);
    }

    private void a(com.ss.android.socialbase.downloader.h.c cVar, long j) throws a, com.ss.android.socialbase.downloader.d.a {
        if (cVar == null) {
            return;
        }
        try {
            int iB = cVar.b();
            this.i = com.ss.android.socialbase.downloader.j.d.a(iB);
            this.j = com.ss.android.socialbase.downloader.j.d.b(iB);
            String strT = this.bhr.T();
            String strA = cVar.a("Etag");
            if (e(iB, strT, strA)) {
                if (cVar instanceof com.ss.android.socialbase.downloader.h.e) {
                    if (!TextUtils.isEmpty(strT) && strT.equals(strA)) {
                        strA = "";
                    }
                    a(strA, "eTag of server file changed");
                } else {
                    throw new com.ss.android.socialbase.downloader.d.c(1002, iB, "");
                }
            }
            if (!this.i && !this.j) {
                if (iB == 403) {
                    throw new com.ss.android.socialbase.downloader.d.a(1047, "response code error : 403");
                }
                throw new com.ss.android.socialbase.downloader.d.c(CrashModule.MODULE_ID, iB, "response code error : " + iB);
            }
            if (this.j && j > 0) {
                if (cVar instanceof com.ss.android.socialbase.downloader.h.e) {
                    a("", "http head request not support");
                } else {
                    throw new com.ss.android.socialbase.downloader.d.a(CrashModule.MODULE_ID, "isResponseFromBegin but firstOffset > 0");
                }
            }
            long jB = com.ss.android.socialbase.downloader.j.d.b(cVar);
            String strA2 = TextUtils.isEmpty(this.bhr.h()) ? com.ss.android.socialbase.downloader.j.d.a(cVar, this.bhr.j()) : "";
            this.k = com.ss.android.socialbase.downloader.j.d.a(jB);
            if (!this.k && jB == 0 && !(cVar instanceof com.ss.android.socialbase.downloader.h.e)) {
                throw new com.ss.android.socialbase.downloader.d.a(CrashModule.MODULE_ID, "");
            }
            if (!this.k) {
                jB += j;
            }
            if (q()) {
                return;
            }
            this.bhu.a(jB, strA, strA2);
        } catch (com.ss.android.socialbase.downloader.d.a e) {
            throw e;
        } catch (a e2) {
            throw e2;
        } catch (Throwable th) {
            com.ss.android.socialbase.downloader.j.d.a(th, "HandleFirstConnection");
        }
    }

    public boolean d() {
        return this.l.get();
    }

    public int e() {
        return this.bhr.g();
    }

    public void f() {
        this.bhu.a();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    private void b(List<com.ss.android.socialbase.downloader.f.b> list) {
        long jQ;
        com.ss.android.socialbase.downloader.f.c cVar = this.bhr;
        if (cVar == null) {
            return;
        }
        int iFr = cVar.Fr();
        boolean z = iFr > 1;
        if (!this.bhr.Fm()) {
            jQ = 0;
        } else if (z) {
            if (list == null || iFr != list.size()) {
                jQ = 0;
            } else {
                jQ = com.ss.android.socialbase.downloader.j.d.b(list);
            }
        } else {
            jQ = this.bhr.Q();
        }
        this.bhr.a(jQ);
        this.h = jQ > 0;
        if (this.h) {
            return;
        }
        this.bhq.e(this.bhr.g());
        com.ss.android.socialbase.downloader.j.d.a(this.bhr);
    }

    @Override // com.ss.android.socialbase.downloader.i.e
    public boolean a(long j) {
        return this.bhu.a(j);
    }

    @Override // com.ss.android.socialbase.downloader.i.e
    public void a(b bVar) {
        if (this.g) {
            return;
        }
        synchronized (this) {
            this.e.remove(bVar);
        }
    }

    @Override // com.ss.android.socialbase.downloader.i.e
    public boolean a(com.ss.android.socialbase.downloader.d.a aVar) {
        if (com.ss.android.socialbase.downloader.j.d.e(aVar)) {
            if (this.g && !this.c) {
                com.ss.android.socialbase.downloader.j.d.a(this.bhr);
                this.c = true;
            }
            return true;
        }
        AtomicInteger atomicInteger = this.d;
        return ((atomicInteger != null && atomicInteger.get() > 0) || this.bhr.Fg() || (aVar != null && aVar.getCause() != null && (aVar.getCause() instanceof SSLHandshakeException) && this.bhr.Fh())) && (aVar == null || !(aVar instanceof com.ss.android.socialbase.downloader.d.g));
    }

    @Override // com.ss.android.socialbase.downloader.i.e
    public void c(com.ss.android.socialbase.downloader.d.a aVar) {
        com.ss.android.socialbase.downloader.e.a.b(f3305a, "onError:" + aVar.getMessage());
        this.bhp = com.ss.android.socialbase.downloader.a.k.RUN_STATUS_ERROR;
        this.bhw = aVar;
        try {
            for (b bVar : (ArrayList) this.e.clone()) {
                if (bVar != null) {
                    bVar.b();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void z() {
        try {
            this.bhq.e(this.bhr.g());
            com.ss.android.socialbase.downloader.j.d.a(this.bhr);
            this.h = false;
            this.bhr.f("");
            this.bhq.c(this.bhr);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.i.e
    public void a(com.ss.android.socialbase.downloader.d.a aVar, boolean z) {
        com.ss.android.socialbase.downloader.e.a.b(f3305a, "onAllChunkRetryWithReset");
        this.bhp = com.ss.android.socialbase.downloader.a.k.RUN_STATUS_ALL_CHUNK_RETRY_WITH_RESET;
        this.bhw = aVar;
        try {
            for (b bVar : (ArrayList) this.e.clone()) {
                if (bVar != null) {
                    bVar.b();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (z ? d(aVar) : false) {
            return;
        }
        z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.bhr.a(list);
        com.ss.android.socialbase.downloader.impls.a aVarDM = com.ss.android.socialbase.downloader.downloader.b.DM();
        if (aVarDM != null) {
            aVarDM.hj(this.bhr.g());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        com.ss.android.socialbase.downloader.impls.a aVarDM;
        if (q() || (aVarDM = com.ss.android.socialbase.downloader.downloader.b.DM()) == null) {
            return;
        }
        aVarDM.hj(this.bhr.g());
    }

    @Override // com.ss.android.socialbase.downloader.i.e
    public com.ss.android.socialbase.downloader.d.h a(com.ss.android.socialbase.downloader.d.a aVar, long j) {
        long jD;
        boolean z;
        this.bhw = aVar;
        this.bhr.b(-j);
        this.bhq.c(this.bhr);
        if (p()) {
            return com.ss.android.socialbase.downloader.d.h.RETURN;
        }
        if (aVar != null && aVar.a() == 1047) {
            if (this.bhA == null || this.bhr.EL()) {
                if (d(aVar)) {
                    return com.ss.android.socialbase.downloader.d.h.RETURN;
                }
                z = false;
            } else {
                com.ss.android.socialbase.downloader.c.a aVar2 = new com.ss.android.socialbase.downloader.c.a() { // from class: com.ss.android.socialbase.downloader.i.c.1
                    @Override // com.ss.android.socialbase.downloader.c.a, com.ss.android.socialbase.downloader.c.x
                    public void a(List<String> list) {
                        super.a(list);
                        c.this.c(list);
                    }
                };
                boolean zA = this.bhA.a(aVar2);
                this.bhr.EM();
                if (!zA) {
                    z = false;
                } else {
                    if (!aVar2.a()) {
                        this.bhu.h();
                        this.bhp = com.ss.android.socialbase.downloader.a.k.RUN_STATUS_WAITING_ASYNC_HANDLER;
                        return com.ss.android.socialbase.downloader.d.h.RETURN;
                    }
                    z = true;
                }
            }
        } else if (aVar.a() == 1006 || (aVar.a() == 1023 && aVar.b() != null && aVar.b().contains("ENOSPC"))) {
            if (this.bhB == null) {
                c(aVar);
                return com.ss.android.socialbase.downloader.d.h.RETURN;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            u uVar = new u() { // from class: com.ss.android.socialbase.downloader.i.c.2
                @Override // com.ss.android.socialbase.downloader.c.u
                public void a() {
                    synchronized (c.this) {
                        atomicBoolean.set(true);
                        c.this.A();
                    }
                }
            };
            long jC = -1;
            if (aVar instanceof com.ss.android.socialbase.downloader.d.e) {
                com.ss.android.socialbase.downloader.d.e eVar = (com.ss.android.socialbase.downloader.d.e) aVar;
                jC = eVar.c();
                jD = eVar.d();
            } else {
                jD = -1;
            }
            synchronized (this) {
                if (this.bhB.a(jC, jD, uVar)) {
                    t();
                    if (!atomicBoolean.get()) {
                        if (this.bhp != com.ss.android.socialbase.downloader.a.k.RUN_STATUS_WAITING_ASYNC_HANDLER) {
                            this.bhp = com.ss.android.socialbase.downloader.a.k.RUN_STATUS_WAITING_ASYNC_HANDLER;
                            this.bhu.h();
                        }
                        return com.ss.android.socialbase.downloader.d.h.RETURN;
                    }
                    z = true;
                } else {
                    if (this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_WAITING_ASYNC_HANDLER) {
                        return com.ss.android.socialbase.downloader.d.h.RETURN;
                    }
                    z = false;
                }
                if (d(aVar)) {
                    return com.ss.android.socialbase.downloader.d.h.RETURN;
                }
            }
        } else {
            if (d(aVar)) {
                return com.ss.android.socialbase.downloader.d.h.RETURN;
            }
            z = false;
        }
        if (!z) {
            B();
        }
        this.bhu.a(aVar, this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_RETRY_DELAY);
        return this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_RETRY_DELAY ? com.ss.android.socialbase.downloader.d.h.RETURN : com.ss.android.socialbase.downloader.d.h.CONTINUE;
    }

    private boolean d(com.ss.android.socialbase.downloader.d.a aVar) {
        AtomicInteger atomicInteger = this.d;
        boolean z = true;
        if (atomicInteger != null) {
            if (atomicInteger.get() <= 0) {
                if (this.bhr.Ff()) {
                    this.d.set(this.bhr.D());
                } else if (aVar != null && aVar.getCause() != null && (aVar.getCause() instanceof SSLHandshakeException) && this.bhr.Fh()) {
                    this.d.set(this.bhr.D());
                    this.bhr.f(true);
                } else {
                    c(new com.ss.android.socialbase.downloader.d.a(aVar.a(), String.format("retry for exception, but current retry time : %s , retry Time %s all used, last error is %s", String.valueOf(this.d), String.valueOf(this.bhr.D()), aVar.b())));
                    return true;
                }
                z = false;
            }
            if (this.bhp != com.ss.android.socialbase.downloader.a.k.RUN_STATUS_RETRY_DELAY && z) {
                this.bhr.e(this.d.decrementAndGet());
            }
            return false;
        }
        c(new com.ss.android.socialbase.downloader.d.a(1043, "retry for exception, but retain retry time is null, last error is :" + aVar.b()));
        return true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ss.android.socialbase.downloader.i.e
    public synchronized com.ss.android.socialbase.downloader.f.b hy(int i) {
        com.ss.android.socialbase.downloader.f.b bVarA;
        if (this.bhr.Fr() < 2) {
            return null;
        }
        List<com.ss.android.socialbase.downloader.f.b> listGG = this.bhq.gG(this.bhr.g());
        if (listGG != null && !listGG.isEmpty()) {
            for (int i2 = 0; i2 < listGG.size(); i2++) {
                com.ss.android.socialbase.downloader.f.b bVar = listGG.get(i2);
                if (bVar != null && (bVarA = a(bVar, i)) != null) {
                    return bVarA;
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.i.e
    public void a(com.ss.android.socialbase.downloader.h.c cVar) {
        if (cVar != null) {
            try {
                int iB = cVar.b();
                this.bhr.d(iB);
                this.bhr.e(com.ss.android.socialbase.downloader.j.b.a(iB));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private com.ss.android.socialbase.downloader.f.b a(com.ss.android.socialbase.downloader.f.b bVar, int i) {
        com.ss.android.socialbase.downloader.f.b bVar2 = null;
        if (!bVar.e()) {
            return null;
        }
        long jCb = bVar.cb(true);
        com.ss.android.socialbase.downloader.e.a.b(f3305a, "reuseChunk retainLen:" + jCb + " chunkIndex:" + i);
        boolean z = false;
        if (!bVar.g() && jCb > com.ss.android.socialbase.downloader.a.e.f3234a && this.bhr.p()) {
            List<com.ss.android.socialbase.downloader.f.b> listM = bVar.m(this.bhr.Fr(), this.bhr.ED());
            if (listM != null) {
                Iterator<com.ss.android.socialbase.downloader.f.b> it = listM.iterator();
                while (it.hasNext()) {
                    this.bhq.b(it.next());
                }
            }
            z = true;
        } else if (bVar.g()) {
            z = true;
        }
        if (!z || !bVar.g()) {
            return null;
        }
        for (int i2 = 1; i2 < bVar.h().size(); i2++) {
            com.ss.android.socialbase.downloader.f.b bVar3 = bVar.h().get(i2);
            if (bVar3 != null) {
                com.ss.android.socialbase.downloader.e.a.b(f3305a, "check can checkUnCompletedChunk -- chunkIndex:" + bVar3.t() + " currentOffset:" + bVar3.o() + "  startOffset:" + bVar3.m() + " contentLen:" + bVar3.r());
                if (bVar3.t() < 0 || (!bVar3.j() && !bVar3.c())) {
                    bVar2 = bVar3;
                    break;
                }
            }
        }
        if (bVar2 != null) {
            long jO = bVar.o();
            com.ss.android.socialbase.downloader.e.a.b(f3305a, "unComplete chunk " + bVar.t() + " curOffset:" + jO + " reuseChunk chunkIndex:" + i + " for subChunk:" + bVar2.t());
            this.bhq.a(bVar2.l(), bVar2.t(), bVar2.b(), i);
            bVar2.c(i);
            bVar2.a(true);
        }
        return bVar2;
    }

    private void B() {
        if (this.bhp == com.ss.android.socialbase.downloader.a.k.RUN_STATUS_RETRY_DELAY || this.bhv == null || !this.bhr.EJ() || this.bec.bi(this.bhr.EK(), this.bhr.D()) <= 0) {
            return;
        }
        this.bhp = com.ss.android.socialbase.downloader.a.k.RUN_STATUS_RETRY_DELAY;
    }
}
