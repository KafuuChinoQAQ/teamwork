package com.ss.android.socialbase.downloader.impls;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.ss.android.socialbase.downloader.c.ac;
import com.ss.android.socialbase.downloader.c.ag;
import com.ss.android.socialbase.downloader.c.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements com.ss.android.socialbase.downloader.i.f.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<com.ss.android.socialbase.downloader.f.d> f3313b = new SparseArray<>();
    private final SparseArray<com.ss.android.socialbase.downloader.f.d> bhF = new SparseArray<>();
    private final SparseArray<com.ss.android.socialbase.downloader.f.d> bgE = new SparseArray<>();
    private final SparseArray<com.ss.android.socialbase.downloader.f.d> bgF = new SparseArray<>();
    private final SparseArray<com.ss.android.socialbase.downloader.f.d> bgl = new SparseArray<>();
    private final SparseArray<Long> aGQ = new SparseArray<>();
    private final LinkedBlockingDeque<com.ss.android.socialbase.downloader.f.d> bhG = new LinkedBlockingDeque<>();
    protected final com.ss.android.socialbase.downloader.i.f bhH = new com.ss.android.socialbase.downloader.i.f(Looper.getMainLooper(), this);
    private final com.ss.android.socialbase.downloader.downloader.k bhn = com.ss.android.socialbase.downloader.downloader.b.DI();

    protected abstract List<Integer> a();

    protected abstract void a(int i, com.ss.android.socialbase.downloader.f.d dVar);

    public abstract boolean a(int i);

    protected abstract void b(int i);

    protected abstract void c(int i);

    public abstract void d(int i);

    protected a() {
    }

    /* JADX WARN: Code duplicated, block: B:76:0x011e A[Catch: all -> 0x0192, TryCatch #0 {, blocks: (B:58:0x00df, B:60:0x00e9, B:62:0x00f0, B:64:0x00fc, B:66:0x0106, B:68:0x010c, B:70:0x0112, B:76:0x011e, B:80:0x0139, B:90:0x0190, B:81:0x013d, B:83:0x0143, B:84:0x0147, B:86:0x0154, B:87:0x0158, B:88:0x016d, B:89:0x017f), top: B:107:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0154 A[Catch: all -> 0x0192, TryCatch #0 {, blocks: (B:58:0x00df, B:60:0x00e9, B:62:0x00f0, B:64:0x00fc, B:66:0x0106, B:68:0x010c, B:70:0x0112, B:76:0x011e, B:80:0x0139, B:90:0x0190, B:81:0x013d, B:83:0x0143, B:84:0x0147, B:86:0x0154, B:87:0x0158, B:88:0x016d, B:89:0x017f), top: B:107:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:88:0x016d A[Catch: all -> 0x0192, TryCatch #0 {, blocks: (B:58:0x00df, B:60:0x00e9, B:62:0x00f0, B:64:0x00fc, B:66:0x0106, B:68:0x010c, B:70:0x0112, B:76:0x011e, B:80:0x0139, B:90:0x0190, B:81:0x013d, B:83:0x0143, B:84:0x0147, B:86:0x0154, B:87:0x0158, B:88:0x016d, B:89:0x017f), top: B:107:0x00df }] */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x011e, please report this as an issue */
    private void a(com.ss.android.socialbase.downloader.f.d dVar, boolean z) {
        com.ss.android.socialbase.downloader.f.c cVarEd;
        int iQ;
        boolean z2;
        com.ss.android.socialbase.downloader.f.c cVarEd2;
        if (dVar == null || (cVarEd = dVar.Ed()) == null) {
            return;
        }
        if (cVarEd.Fd()) {
            com.ss.android.socialbase.downloader.g.a.a(dVar.Fu(), cVarEd, new com.ss.android.socialbase.downloader.d.a(1003, "downloadInfo is Invalid, url is " + cVarEd.j() + " name is " + cVarEd.h() + " savePath is " + cVarEd.k()), cVarEd != null ? cVarEd.q() : 0);
            return;
        }
        int iG = cVarEd.g();
        if (z) {
            a(cVarEd);
        }
        synchronized (this.bgE) {
            if (this.bgE.get(iG) != null) {
                this.bgE.remove(iG);
            }
        }
        synchronized (this.bhF) {
            if (this.bhF.get(iG) != null) {
                this.bhF.remove(iG);
            }
        }
        synchronized (this.bgF) {
            if (this.bgF.get(iG) != null) {
                this.bgF.remove(iG);
            }
        }
        synchronized (this.bgl) {
            if (this.bgl.get(iG) != null) {
                this.bgl.remove(iG);
            }
        }
        if (a(iG) && !cVarEd.ES()) {
            com.ss.android.socialbase.downloader.e.a.b("AbsDownloadEngine", "another task with same id is downloading when tryDownload");
            if (cVarEd.EA()) {
                dVar.p();
            }
            com.ss.android.socialbase.downloader.g.a.a(dVar.Fu(), cVarEd, new com.ss.android.socialbase.downloader.d.a(1003, "downloadInfo is isDownloading and addListenerToSameTask is false"), cVarEd != null ? cVarEd.q() : 0);
            return;
        }
        if (cVarEd.ES()) {
            cVarEd.a(com.ss.android.socialbase.downloader.a.a.ASYNC_HANDLE_RESTART);
        }
        synchronized (this.f3313b) {
            Long l = this.aGQ.get(iG);
            long jLongValue = l != null ? l.longValue() : 0L;
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - jLongValue < 50) {
                com.ss.android.socialbase.downloader.f.d dVar2 = this.f3313b.get(iG);
                if (dVar2 == null || (cVarEd2 = dVar2.Ed()) == null) {
                    iQ = 0;
                } else {
                    iQ = cVarEd2.q();
                    if (iQ == 0 && com.ss.android.socialbase.downloader.a.f.b(iQ)) {
                        z2 = true;
                    }
                    if (z2) {
                        com.ss.android.socialbase.downloader.e.a.b("AbsDownloadEngine", "can add listener, oldTaskStatus is :" + iQ);
                        if ((iQ < 0 && iQ < 2) || cVarEd.EA()) {
                            dVar.p();
                        } else {
                            com.ss.android.socialbase.downloader.g.a.a(dVar.Fu(), cVarEd, new com.ss.android.socialbase.downloader.d.a(1003, "has another same task within 50 milliseconds and addListenerToSameTask is false"), cVarEd != null ? cVarEd.q() : 0);
                            this.f3313b.put(iG, dVar);
                            this.aGQ.put(iG, Long.valueOf(jUptimeMillis));
                            a(iG, dVar);
                        }
                    } else {
                        this.f3313b.put(iG, dVar);
                        this.aGQ.put(iG, Long.valueOf(jUptimeMillis));
                        a(iG, dVar);
                    }
                }
                z2 = false;
                if (z2) {
                    com.ss.android.socialbase.downloader.e.a.b("AbsDownloadEngine", "can add listener, oldTaskStatus is :" + iQ);
                    if (iQ < 0) {
                        com.ss.android.socialbase.downloader.g.a.a(dVar.Fu(), cVarEd, new com.ss.android.socialbase.downloader.d.a(1003, "has another same task within 50 milliseconds and addListenerToSameTask is false"), cVarEd != null ? cVarEd.q() : 0);
                        this.f3313b.put(iG, dVar);
                        this.aGQ.put(iG, Long.valueOf(jUptimeMillis));
                        a(iG, dVar);
                    } else {
                        com.ss.android.socialbase.downloader.g.a.a(dVar.Fu(), cVarEd, new com.ss.android.socialbase.downloader.d.a(1003, "has another same task within 50 milliseconds and addListenerToSameTask is false"), cVarEd != null ? cVarEd.q() : 0);
                        this.f3313b.put(iG, dVar);
                        this.aGQ.put(iG, Long.valueOf(jUptimeMillis));
                        a(iG, dVar);
                    }
                } else {
                    this.f3313b.put(iG, dVar);
                    this.aGQ.put(iG, Long.valueOf(jUptimeMillis));
                    a(iG, dVar);
                }
            } else {
                this.f3313b.put(iG, dVar);
                this.aGQ.put(iG, Long.valueOf(jUptimeMillis));
                a(iG, dVar);
            }
        }
    }

    public void a(com.ss.android.socialbase.downloader.f.d dVar) {
        com.ss.android.socialbase.downloader.f.c cVarEd;
        if (dVar == null || (cVarEd = dVar.Ed()) == null) {
            return;
        }
        if (cVarEd.Et() != com.ss.android.socialbase.downloader.a.g.ENQUEUE_NONE) {
            b(dVar);
        } else {
            a(dVar, true);
        }
    }

    private void b(com.ss.android.socialbase.downloader.f.d dVar) {
        com.ss.android.socialbase.downloader.f.c cVarEd;
        if (dVar == null || (cVarEd = dVar.Ed()) == null) {
            return;
        }
        try {
            synchronized (this.bhG) {
                if (this.bhG.isEmpty()) {
                    a(dVar, true);
                    this.bhG.put(dVar);
                } else if (cVarEd.Et() == com.ss.android.socialbase.downloader.a.g.ENQUEUE_TAIL) {
                    if (this.bhG.getFirst().o() == dVar.o() && a(dVar.o())) {
                        return;
                    }
                    Iterator<com.ss.android.socialbase.downloader.f.d> it = this.bhG.iterator();
                    while (it.hasNext()) {
                        com.ss.android.socialbase.downloader.f.d next = it.next();
                        if (next != null && next.o() == dVar.o()) {
                            it.remove();
                            break;
                        }
                    }
                    this.bhG.put(dVar);
                    new com.ss.android.socialbase.downloader.downloader.e(dVar, this.bhH).a();
                } else {
                    com.ss.android.socialbase.downloader.f.d first = this.bhG.getFirst();
                    if (first.o() == dVar.o() && a(dVar.o())) {
                        return;
                    }
                    gD(first.o());
                    a(dVar, true);
                    if (first.o() != dVar.o()) {
                        this.bhG.putFirst(dVar);
                    }
                }
            }
        } catch (InterruptedException unused) {
        }
    }

    public com.ss.android.socialbase.downloader.f.c hz(int i) {
        com.ss.android.socialbase.downloader.f.c cVarGF = this.bhn.gF(i);
        if (cVarGF == null) {
            synchronized (this.f3313b) {
                com.ss.android.socialbase.downloader.f.d dVar = this.f3313b.get(i);
                if (dVar != null) {
                    cVarGF = dVar.Ed();
                }
            }
        }
        return cVarGF;
    }

    public boolean gD(int i) {
        com.ss.android.socialbase.downloader.e.a.b("AbsDownloadEngine", "pause id");
        b(i);
        com.ss.android.socialbase.downloader.f.c cVarGF = this.bhn.gF(i);
        if (cVarGF == null) {
            synchronized (this.f3313b) {
                com.ss.android.socialbase.downloader.f.d dVar = this.f3313b.get(i);
                if (dVar == null) {
                    return false;
                }
                new com.ss.android.socialbase.downloader.downloader.e(dVar, this.bhH).d();
                return true;
            }
        }
        a(cVarGF);
        if (cVarGF.q() == 1) {
            synchronized (this.f3313b) {
                com.ss.android.socialbase.downloader.f.d dVar2 = this.f3313b.get(i);
                if (dVar2 == null) {
                    return false;
                }
                new com.ss.android.socialbase.downloader.downloader.e(dVar2, this.bhH).d();
                return true;
            }
        }
        if (!com.ss.android.socialbase.downloader.a.f.b(cVarGF.q())) {
            return false;
        }
        cVarGF.a(-2);
        return true;
    }

    public boolean gH(int i) {
        synchronized (this.f3313b) {
            com.ss.android.socialbase.downloader.f.d dVar = this.f3313b.get(i);
            if (dVar != null) {
                new com.ss.android.socialbase.downloader.downloader.e(dVar, this.bhH).c();
                final com.ss.android.socialbase.downloader.f.c cVarEd = dVar.Ed();
                final SparseArray<ac> sparseArrayB = dVar.b(com.ss.android.socialbase.downloader.a.h.MAIN);
                final SparseArray<ac> sparseArrayB2 = dVar.b(com.ss.android.socialbase.downloader.a.h.NOTIFICATION);
                this.bhH.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SparseArray sparseArray;
                        SparseArray sparseArray2 = sparseArrayB;
                        if (sparseArray2 != null) {
                            synchronized (sparseArray2) {
                                for (int i2 = 0; i2 < sparseArrayB.size(); i2++) {
                                    ac acVar = (ac) sparseArrayB.get(sparseArrayB.keyAt(i2));
                                    if (acVar != null) {
                                        acVar.k(cVarEd);
                                    }
                                }
                            }
                        }
                        com.ss.android.socialbase.downloader.f.c cVar = cVarEd;
                        if (cVar == null || !cVar.EG() || (sparseArray = sparseArrayB2) == null) {
                            return;
                        }
                        synchronized (sparseArray) {
                            for (int i3 = 0; i3 < sparseArrayB2.size(); i3++) {
                                ac acVar2 = (ac) sparseArrayB2.get(sparseArrayB2.keyAt(i3));
                                if (acVar2 != null) {
                                    acVar2.k(cVarEd);
                                }
                            }
                        }
                    }
                });
                if (cVarEd != null && com.ss.android.socialbase.downloader.a.f.b(cVarEd.q())) {
                    cVarEd.a(-4);
                }
                hB(i);
            }
        }
        return true;
    }

    public synchronized boolean gZ(int i) {
        com.ss.android.socialbase.downloader.f.d dVar = this.f3313b.get(i);
        if (dVar != null) {
            a(dVar);
        } else {
            gN(i);
        }
        return true;
    }

    public synchronized boolean gN(int i) {
        com.ss.android.socialbase.downloader.f.d dVar = this.bgE.get(i);
        if (dVar != null) {
            a(dVar);
        } else {
            com.ss.android.socialbase.downloader.f.d dVar2 = this.bgF.get(i);
            if (dVar2 == null) {
                return false;
            }
            a(dVar2);
        }
        return true;
    }

    private void a(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar != null) {
            try {
                if (cVar.q() == 7 || cVar.EN() != com.ss.android.socialbase.downloader.a.j.DELAY_RETRY_NONE) {
                    cVar.a(5);
                    cVar.a(com.ss.android.socialbase.downloader.a.j.DELAY_RETRY_NONE);
                    AlarmManager alarmManagerDB = com.ss.android.socialbase.downloader.downloader.b.DB();
                    Intent intent = new Intent("com.ss.android.downloader.action.DOWNLOAD_WAKEUP");
                    intent.putExtra("extra_download_id", cVar.g());
                    intent.setClass(com.ss.android.socialbase.downloader.downloader.b.DQ(), DownloadHandleService.class);
                    alarmManagerDB.cancel(PendingIntent.getService(com.ss.android.socialbase.downloader.downloader.b.DQ(), cVar.g(), intent, 1073741824));
                    com.ss.android.socialbase.downloader.e.a.b("AbsDownloadEngine", "cancelAlarm");
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public void a(int i, ag agVar) {
        synchronized (this.f3313b) {
            com.ss.android.socialbase.downloader.f.d dVar = this.f3313b.get(i);
            if (dVar != null) {
                dVar.b(agVar);
            }
        }
    }

    public synchronized com.ss.android.socialbase.downloader.c.c hA(int i) {
        com.ss.android.socialbase.downloader.f.d dVar = this.f3313b.get(i);
        if (dVar != null) {
            return dVar.FA();
        }
        com.ss.android.socialbase.downloader.f.d dVar2 = this.bhF.get(i);
        if (dVar2 != null) {
            return dVar2.FA();
        }
        com.ss.android.socialbase.downloader.f.d dVar3 = this.bgE.get(i);
        if (dVar3 != null) {
            return dVar3.FA();
        }
        com.ss.android.socialbase.downloader.f.d dVar4 = this.bgF.get(i);
        if (dVar4 != null) {
            return dVar4.FA();
        }
        com.ss.android.socialbase.downloader.f.d dVar5 = this.bgl.get(i);
        if (dVar5 == null) {
            return null;
        }
        return dVar5.FA();
    }

    public synchronized ag gO(int i) {
        com.ss.android.socialbase.downloader.f.d dVar = this.f3313b.get(i);
        if (dVar != null) {
            return dVar.Fz();
        }
        com.ss.android.socialbase.downloader.f.d dVar2 = this.bhF.get(i);
        if (dVar2 != null) {
            return dVar2.Fz();
        }
        com.ss.android.socialbase.downloader.f.d dVar3 = this.bgE.get(i);
        if (dVar3 != null) {
            return dVar3.Fz();
        }
        com.ss.android.socialbase.downloader.f.d dVar4 = this.bgF.get(i);
        if (dVar4 != null) {
            return dVar4.Fz();
        }
        com.ss.android.socialbase.downloader.f.d dVar5 = this.bgl.get(i);
        if (dVar5 == null) {
            return null;
        }
        return dVar5.Fz();
    }

    public synchronized w gX(int i) {
        com.ss.android.socialbase.downloader.f.d dVar = this.f3313b.get(i);
        if (dVar != null) {
            return dVar.FB();
        }
        com.ss.android.socialbase.downloader.f.d dVar2 = this.bhF.get(i);
        if (dVar2 != null) {
            return dVar2.FB();
        }
        com.ss.android.socialbase.downloader.f.d dVar3 = this.bgE.get(i);
        if (dVar3 != null) {
            return dVar3.FB();
        }
        com.ss.android.socialbase.downloader.f.d dVar4 = this.bgF.get(i);
        if (dVar4 != null) {
            return dVar4.FB();
        }
        com.ss.android.socialbase.downloader.f.d dVar5 = this.bgl.get(i);
        if (dVar5 == null) {
            return null;
        }
        return dVar5.FB();
    }

    public synchronized boolean hb(int i) {
        com.ss.android.socialbase.downloader.f.c cVarEd;
        com.ss.android.socialbase.downloader.f.d dVar = this.bgF.get(i);
        if (dVar != null && (cVarEd = dVar.Ed()) != null) {
            if (cVarEd.ER()) {
                a(dVar, false);
            }
            return true;
        }
        com.ss.android.socialbase.downloader.f.c cVarGF = this.bhn.gF(i);
        if (cVarGF != null && cVarGF.ER()) {
            a(new com.ss.android.socialbase.downloader.f.d(cVarGF), false);
        }
        return false;
    }

    public synchronized boolean hj(int i) {
        com.ss.android.socialbase.downloader.f.c cVarEd;
        com.ss.android.socialbase.downloader.f.d dVar = this.bgl.get(i);
        if (dVar == null || (cVarEd = dVar.Ed()) == null) {
            return false;
        }
        if (cVarEd.ES()) {
            a(dVar);
        }
        return true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void a(List<String> list) {
        com.ss.android.socialbase.downloader.f.c cVarEd;
        for (int i = 0; i < this.bgE.size(); i++) {
            try {
                com.ss.android.socialbase.downloader.f.d dVar = this.bgE.get(this.bgE.keyAt(i));
                if (dVar != null && (cVarEd = dVar.Ed()) != null && list.contains(cVarEd.EH())) {
                    cVarEd.a(true);
                    cVarEd.b(true);
                    a(dVar);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void b() {
        List<Integer> listA = a();
        if (listA == null) {
            return;
        }
        Iterator<Integer> it = listA.iterator();
        while (it.hasNext()) {
            gD(it.next().intValue());
        }
    }

    public void hB(final int i) {
        com.ss.android.socialbase.downloader.f.c cVarGF = this.bhn.gF(i);
        if (cVarGF != null) {
            a(cVarGF);
        }
        c(i);
        this.bhH.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.a.2
            @Override // java.lang.Runnable
            public void run() {
                com.ss.android.socialbase.downloader.notification.b.FL().f(i);
            }
        });
        if (com.ss.android.socialbase.downloader.j.d.e()) {
            Runnable runnable = new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.a.3
                @Override // java.lang.Runnable
                public void run() {
                    a.this.hC(i);
                }
            };
            ExecutorService executorServiceDE = com.ss.android.socialbase.downloader.downloader.b.DE();
            if (executorServiceDE != null) {
                executorServiceDE.execute(runnable);
                return;
            }
            return;
        }
        hC(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void hC(int i) {
        try {
            com.ss.android.socialbase.downloader.f.c cVarGF = this.bhn.gF(i);
            if (cVarGF != null) {
                com.ss.android.socialbase.downloader.j.d.a(cVarGF);
            }
            try {
                this.bhn.gH(i);
            } catch (SQLiteException e) {
                e.printStackTrace();
            }
            a(i, -4);
            if (this.bgE.get(i) != null) {
                this.bgE.remove(i);
            }
            if (this.bhF.get(i) != null) {
                this.bhF.remove(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public synchronized void gT(int i) {
        com.ss.android.socialbase.downloader.f.c cVarEd;
        com.ss.android.socialbase.downloader.f.d dVar = this.f3313b.get(i);
        if (dVar != null && (cVarEd = dVar.Ed()) != null) {
            cVarEd.e(true);
            a(dVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0020  */
    public synchronized boolean hD(int i) {
        boolean z;
        if (i == 0) {
            z = false;
        } else if ((this.f3313b == null || this.f3313b.get(i) == null) && (this.bgE == null || this.bgE.get(i) == null)) {
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    public synchronized void a(int i, int i2, ac acVar, com.ss.android.socialbase.downloader.a.h hVar, boolean z) {
        com.ss.android.socialbase.downloader.f.d dVar = this.f3313b.get(i);
        if (dVar != null) {
            dVar.a(i2, acVar, hVar, z);
        }
    }

    public synchronized void b(int i, int i2, final ac acVar, com.ss.android.socialbase.downloader.a.h hVar, boolean z) {
        com.ss.android.socialbase.downloader.f.d dVar = this.f3313b.get(i);
        if (dVar != null) {
            dVar.b(i2, acVar, hVar, z);
            final com.ss.android.socialbase.downloader.f.c cVarEd = dVar.Ed();
            if (cVarEd != null && !a(i) && (hVar == com.ss.android.socialbase.downloader.a.h.MAIN || hVar == com.ss.android.socialbase.downloader.a.h.NOTIFICATION)) {
                boolean z2 = true;
                if (hVar == com.ss.android.socialbase.downloader.a.h.NOTIFICATION && !cVarEd.EG()) {
                    z2 = false;
                }
                if (z2) {
                    this.bhH.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.a.4
                        @Override // java.lang.Runnable
                        public void run() {
                            com.ss.android.socialbase.downloader.f.c cVar = cVarEd;
                            if (cVar == null || acVar == null) {
                                return;
                            }
                            if (cVar.q() == -3) {
                                acVar.j(cVarEd);
                            } else if (cVarEd.q() == -1) {
                                acVar.a(cVarEd, null);
                            }
                        }
                    });
                }
            }
        }
    }

    public List<com.ss.android.socialbase.downloader.f.c> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator<Integer> it = a().iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            com.ss.android.socialbase.downloader.f.c cVarHz = hz(it.next().intValue());
            if (cVarHz != null && str.equals(cVarHz.EH())) {
                arrayList.add(cVarHz);
            }
        }
        return arrayList;
    }

    private void a(int i, com.ss.android.socialbase.downloader.d.a aVar, com.ss.android.socialbase.downloader.f.d dVar) {
        if (dVar != null) {
            com.ss.android.socialbase.downloader.f.c cVarEd = dVar.Ed();
            SparseArray<ac> sparseArrayB = dVar.b(com.ss.android.socialbase.downloader.a.h.MAIN);
            SparseArray<ac> sparseArrayB2 = dVar.b(com.ss.android.socialbase.downloader.a.h.NOTIFICATION);
            boolean zM = dVar.m();
            com.ss.android.socialbase.downloader.j.c.a(i, sparseArrayB, true, cVarEd, aVar);
            com.ss.android.socialbase.downloader.j.c.a(i, sparseArrayB2, zM, cVarEd, aVar);
        }
    }

    private void hE(int i) {
        if (this.bhG.isEmpty()) {
            return;
        }
        synchronized (this.bhG) {
            com.ss.android.socialbase.downloader.f.d first = this.bhG.getFirst();
            if (first != null && first.o() == i) {
                this.bhG.poll();
            }
            if (this.bhG.isEmpty()) {
                return;
            }
            com.ss.android.socialbase.downloader.f.d first2 = this.bhG.getFirst();
            if (first2 != null) {
                a(first2, true);
            }
        }
    }

    public synchronized void a(int i, int i2) {
        try {
            switch (i2) {
                case -7:
                case -1:
                    com.ss.android.socialbase.downloader.f.d dVar = this.f3313b.get(i);
                    if (dVar != null) {
                        if (this.bgE.get(i) == null) {
                            this.bgE.put(i, dVar);
                        }
                        this.f3313b.remove(i);
                    }
                    hE(i);
                    break;
                case -6:
                    this.bhF.put(i, this.f3313b.get(i));
                    this.f3313b.remove(i);
                    break;
                case -4:
                    this.f3313b.remove(i);
                    hE(i);
                    break;
                case -3:
                    this.bhF.put(i, this.f3313b.get(i));
                    this.f3313b.remove(i);
                    hE(i);
                    break;
                case 7:
                    com.ss.android.socialbase.downloader.f.d dVar2 = this.f3313b.get(i);
                    if (dVar2 != null) {
                        if (this.bgF.get(i) == null) {
                            this.bgF.put(i, dVar2);
                        }
                        this.f3313b.remove(i);
                    }
                    hE(i);
                    break;
                case 8:
                    com.ss.android.socialbase.downloader.f.d dVar3 = this.f3313b.get(i);
                    if (dVar3 != null && this.bgl.get(i) == null) {
                        this.bgl.put(i, dVar3);
                    }
                    hE(i);
                    break;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.ss.android.socialbase.downloader.i.f.a
    public void a(Message message) {
        int i = message.arg1;
        com.ss.android.socialbase.downloader.d.a aVar = message.obj instanceof Exception ? (com.ss.android.socialbase.downloader.d.a) message.obj : null;
        synchronized (a.class) {
            com.ss.android.socialbase.downloader.f.d dVar = this.f3313b.get(i);
            if (dVar == null) {
                return;
            }
            a(message.what, aVar, dVar);
            a(i, message.what);
        }
    }
}
