package com.ss.android.socialbase.downloader.downloader;

import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.ss.android.socialbase.downloader.c.ac;
import com.ss.android.socialbase.downloader.c.ae;
import com.ss.android.socialbase.downloader.c.t;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3283a = "e";
    private long aEy;
    private SparseArray<ac> aGQ;
    private com.ss.android.socialbase.downloader.f.c bga;
    private final k bgj;
    private com.ss.android.socialbase.downloader.f.d bgk;
    private SparseArray<ac> bgl;
    private SparseArray<ac> bgm;
    private t bgo;
    private ae bgp;
    private final Handler d;
    private int m;
    private boolean i = false;
    private volatile long j = 0;
    private final AtomicLong bgn = new AtomicLong();
    private boolean l = false;

    public e(com.ss.android.socialbase.downloader.f.d dVar, Handler handler) {
        this.bgk = dVar;
        j();
        this.d = handler;
        this.bgj = b.DI();
    }

    private void j() {
        com.ss.android.socialbase.downloader.f.d dVar = this.bgk;
        if (dVar != null) {
            this.bga = dVar.Ed();
            this.bgl = this.bgk.b(com.ss.android.socialbase.downloader.a.h.MAIN);
            this.bgm = this.bgk.b(com.ss.android.socialbase.downloader.a.h.NOTIFICATION);
            this.aGQ = this.bgk.b(com.ss.android.socialbase.downloader.a.h.SUB);
            this.bgo = this.bgk.Ft();
            this.bgp = this.bgk.Fu();
        }
    }

    public void a() {
        if (this.bga.EP()) {
            return;
        }
        this.bga.a(1);
        k();
    }

    private void k() {
        ExecutorService executorServiceDE = b.DE();
        if (executorServiceDE != null) {
            executorServiceDE.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.e.1
                @Override // java.lang.Runnable
                public void run() {
                    e.this.bgj.gJ(e.this.bga.g());
                    e.this.a(1, (com.ss.android.socialbase.downloader.d.a) null);
                }
            });
        }
    }

    public void b() {
        if (this.bga.EP()) {
            this.bga.EQ();
            return;
        }
        this.bgj.gE(this.bga.g());
        if (this.bga.Fn()) {
            a(6, (com.ss.android.socialbase.downloader.d.a) null);
        }
        a(2, (com.ss.android.socialbase.downloader.d.a) null);
    }

    public void a(long j, String str, String str2) {
        this.bga.c(j);
        this.bga.b(str);
        if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(this.bga.h())) {
            this.bga.c(str2);
        }
        try {
            this.bgj.a(this.bga.g(), j, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        a(3, (com.ss.android.socialbase.downloader.d.a) null);
        this.aEy = this.bga.d(j);
        this.m = this.bga.Fc();
        this.i = true;
    }

    public synchronized boolean a(long j) {
        long jUptimeMillis;
        this.bgn.addAndGet(j);
        this.bga.b(j);
        jUptimeMillis = SystemClock.uptimeMillis();
        return a(jUptimeMillis, V(jUptimeMillis));
    }

    public void c() {
        a(-4, (com.ss.android.socialbase.downloader.d.a) null);
    }

    public void d() {
        this.bga.a(-2);
        try {
            this.bgj.l(this.bga.g(), this.bga.Q());
        } catch (SQLiteException e) {
            e.printStackTrace();
        }
        a(-2, (com.ss.android.socialbase.downloader.d.a) null);
    }

    public void e() {
        this.bga.a(-7);
        try {
            this.bgj.gK(this.bga.g());
        } catch (SQLiteException e) {
            e.printStackTrace();
        }
        a(-7, (com.ss.android.socialbase.downloader.d.a) null);
    }

    public void a(com.ss.android.socialbase.downloader.d.a aVar, boolean z) {
        this.bga.c(false);
        this.bgn.set(0L);
        c(aVar, z);
    }

    public void b(com.ss.android.socialbase.downloader.d.a aVar) {
        this.bga.c(false);
        c(aVar);
    }

    private void c(com.ss.android.socialbase.downloader.d.a aVar) {
        if (aVar != null && aVar.getCause() != null && (aVar.getCause() instanceof SQLiteFullException)) {
            try {
                this.bgj.gH(this.bga.g());
            } catch (SQLiteException e) {
                e.printStackTrace();
            }
        } else {
            try {
                try {
                    this.bgj.j(this.bga.g(), this.bga.Q());
                } catch (SQLiteException unused) {
                    this.bgj.gH(this.bga.g());
                }
            } catch (SQLiteException e2) {
                e2.printStackTrace();
            }
        }
        a(-1, aVar);
    }

    public void f() {
        this.bga.c(false);
        if (!this.bga.M() && this.bga.Q() != this.bga.ED()) {
            com.ss.android.socialbase.downloader.e.a.b(f3283a, this.bga.d());
            b(new com.ss.android.socialbase.downloader.d.g(1027, "current bytes is not equals to total bytes, bytes changed with process : " + this.bga.EC()));
            return;
        }
        if (this.bga.Q() <= 0) {
            com.ss.android.socialbase.downloader.e.a.b(f3283a, this.bga.d());
            b(new com.ss.android.socialbase.downloader.d.g(1026, "curBytes is 0, bytes changed with process : " + this.bga.EC()));
            return;
        }
        if (!this.bga.M() && this.bga.ED() <= 0) {
            com.ss.android.socialbase.downloader.e.a.b(f3283a, this.bga.d());
            b(new com.ss.android.socialbase.downloader.d.g(1044, "TotalBytes is 0, bytes changed with process : " + this.bga.EC()));
            return;
        }
        com.ss.android.socialbase.downloader.e.a.b(f3283a, "" + this.bga.h() + " onCompleted start save file as target name");
        ae aeVarFu = this.bgp;
        com.ss.android.socialbase.downloader.f.d dVar = this.bgk;
        if (dVar != null) {
            aeVarFu = dVar.Fu();
        }
        if (this.bga.Ez()) {
            com.ss.android.socialbase.downloader.j.d.a(this.bga, aeVarFu, new com.ss.android.socialbase.downloader.c.d() { // from class: com.ss.android.socialbase.downloader.downloader.e.2
                @Override // com.ss.android.socialbase.downloader.c.d
                public void a() {
                    e.this.l();
                }

                @Override // com.ss.android.socialbase.downloader.c.d
                public void b(com.ss.android.socialbase.downloader.d.a aVar) {
                    String str = e.f3283a;
                    StringBuilder sb = new StringBuilder();
                    sb.append("saveFileAsTargetName onFailed : ");
                    sb.append(aVar != null ? aVar.b() : "");
                    com.ss.android.socialbase.downloader.e.a.b(str, sb.toString());
                    e.this.b(aVar);
                }
            });
        } else {
            com.ss.android.socialbase.downloader.j.d.a(this.bga, new com.ss.android.socialbase.downloader.c.d() { // from class: com.ss.android.socialbase.downloader.downloader.e.3
                @Override // com.ss.android.socialbase.downloader.c.d
                public void a() {
                    e.this.l();
                }

                @Override // com.ss.android.socialbase.downloader.c.d
                public void b(com.ss.android.socialbase.downloader.d.a aVar) {
                    String str = e.f3283a;
                    StringBuilder sb = new StringBuilder();
                    sb.append("saveFileAsTargetName onFailed : ");
                    sb.append(aVar != null ? aVar.b() : "");
                    com.ss.android.socialbase.downloader.e.a.b(str, sb.toString());
                    e.this.b(aVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        try {
            com.ss.android.socialbase.downloader.e.a.b(f3283a, "saveFileAsTargetName onSuccess");
            com.ss.android.socialbase.downloader.a.i iVarFo = this.bga.Fo();
            if (iVarFo != com.ss.android.socialbase.downloader.a.i.VALID) {
                String str = "";
                if (iVarFo == com.ss.android.socialbase.downloader.a.i.INVALID_FILE_NO_EXIST) {
                    str = "md5 invalid because of file not exist";
                } else if (iVarFo == com.ss.android.socialbase.downloader.a.i.INVALID_FILE_MD5_EMPTY) {
                    str = "md5 invalid because of file md5 is empty";
                } else if (iVarFo == com.ss.android.socialbase.downloader.a.i.INVALID_MD5_NOT_EQUALS) {
                    str = "md5 invalid because of file md5 is not equals to task md5";
                }
                b(new com.ss.android.socialbase.downloader.d.a(1034, str));
                com.ss.android.socialbase.downloader.j.d.a(this.bga);
                return;
            }
            this.bga.d(false);
            a(-3, (com.ss.android.socialbase.downloader.d.a) null);
            this.bgj.k(this.bga.g(), this.bga.ED());
            this.bgj.e(this.bga.g());
        } catch (Throwable th) {
            b(new com.ss.android.socialbase.downloader.d.a(1008, com.ss.android.socialbase.downloader.j.d.b(th, "onCompleted")));
        }
    }

    public void g() {
        com.ss.android.socialbase.downloader.e.a.b(f3283a, "onCompleteForFileExist");
        a(-3, (com.ss.android.socialbase.downloader.d.a) null);
        this.bgj.k(this.bga.g(), this.bga.ED());
        this.bgj.e(this.bga.g());
    }

    public void a(String str) throws com.ss.android.socialbase.downloader.d.a {
        com.ss.android.socialbase.downloader.e.a.b(f3283a, "onCompleteForFileExist existTargetFileName is " + str + " but curName is " + this.bga.h());
        this.bgj.c(this.bga);
        com.ss.android.socialbase.downloader.j.d.a(this.bga, str);
        a(-3, (com.ss.android.socialbase.downloader.d.a) null);
    }

    private boolean a(long j, boolean z) {
        boolean z2 = false;
        if (this.bga.Q() == this.bga.ED()) {
            try {
                this.bgj.i(this.bga.g(), this.bga.Q());
            } catch (Exception e) {
                e.printStackTrace();
            }
            return false;
        }
        if (this.i) {
            this.i = false;
            this.bga.a(4);
        }
        if (this.bga.Fa() && z) {
            z2 = true;
        }
        a(4, (com.ss.android.socialbase.downloader.d.a) null, z2);
        return z;
    }

    private boolean V(long j) {
        boolean z = true;
        if (!this.l) {
            this.l = true;
            return true;
        }
        long j2 = j - this.j;
        if (this.bgn.get() < this.aEy && j2 < this.m) {
            z = false;
        }
        if (z) {
            this.j = j;
            this.bgn.set(0L);
        }
        return z;
    }

    private void c(com.ss.android.socialbase.downloader.d.a aVar, boolean z) {
        this.bgj.gI(this.bga.g());
        a(z ? 7 : 5, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, com.ss.android.socialbase.downloader.d.a aVar) {
        a(i, aVar, true);
    }

    public void h() {
        this.bga.a(8);
        this.bga.a(com.ss.android.socialbase.downloader.a.a.ASYNC_HANDLE_WAITING);
        com.ss.android.socialbase.downloader.impls.a aVarDM = b.DM();
        if (aVarDM != null) {
            aVarDM.a(this.bga.g(), 8);
        }
    }

    private void a(int i, com.ss.android.socialbase.downloader.d.a aVar, boolean z) {
        boolean z2;
        SparseArray<ac> sparseArray;
        SparseArray<ac> sparseArray2;
        Handler handler;
        int[] iArrYo;
        if (this.bga.q() == -3 && i == 4) {
            return;
        }
        j();
        if (com.ss.android.socialbase.downloader.a.f.d(i)) {
            this.bga.I();
        }
        ae aeVar = this.bgp;
        if (aeVar != null && (aeVar instanceof com.ss.android.socialbase.downloader.c.o) && (iArrYo = ((com.ss.android.socialbase.downloader.c.o) aeVar).yo()) != null && iArrYo.length > 0) {
            int i2 = 0;
            while (true) {
                if (i2 >= iArrYo.length) {
                    z2 = false;
                    break;
                } else {
                    if (i == iArrYo[i2]) {
                        z2 = true;
                        break;
                    }
                    i2++;
                }
            }
        } else {
            z2 = false;
            break;
        }
        if (com.ss.android.socialbase.downloader.a.f.c(i) || z2) {
            try {
                if (this.bgo != null) {
                    this.bgo.a(this.bga, aVar, i);
                }
            } catch (Throwable unused) {
            }
            com.ss.android.socialbase.downloader.g.a.a(this.bgp, this.bga, aVar, i);
        }
        if (i == 6) {
            this.bga.a(2);
        } else if (i == -6) {
            this.bga.a(-3);
        } else {
            this.bga.a(i);
        }
        if (this.bga.q() == -3 || this.bga.q() == -1) {
            if (this.bga.EN() == com.ss.android.socialbase.downloader.a.j.DELAY_RETRY_DOWNLOADING) {
                this.bga.a(com.ss.android.socialbase.downloader.a.j.DELAY_RETRY_DOWNLOADED);
            }
            if (this.bga.EO() == com.ss.android.socialbase.downloader.a.a.ASYNC_HANDLE_DOWNLOADING) {
                this.bga.a(com.ss.android.socialbase.downloader.a.a.ASYNC_HANDLE_DOWNLOADED);
            }
            if (this.bga.EC() == com.ss.android.socialbase.downloader.a.b.BYTE_INVALID_RETRY_STATUS_DOWNLOADING) {
                this.bga.a(com.ss.android.socialbase.downloader.a.b.BYTE_INVALID_RETRY_STATUS_DOWNLOADED);
            }
        }
        com.ss.android.socialbase.downloader.j.c.a(i, this.aGQ, true, this.bga, aVar);
        if (i == -4) {
            return;
        }
        if (z && ((((sparseArray = this.bgl) != null && sparseArray.size() > 0) || ((sparseArray2 = this.bgm) != null && sparseArray2.size() > 0 && this.bga.EG())) && (handler = this.d) != null)) {
            handler.obtainMessage(i, this.bga.g(), 0, aVar).sendToTarget();
            return;
        }
        com.ss.android.socialbase.downloader.impls.a aVarDM = b.DM();
        if (aVarDM != null) {
            aVarDM.a(this.bga.g(), i);
        }
    }
}
