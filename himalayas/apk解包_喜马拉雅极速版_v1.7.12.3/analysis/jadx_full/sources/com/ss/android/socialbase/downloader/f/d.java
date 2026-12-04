package com.ss.android.socialbase.downloader.f;

import android.util.SparseArray;
import com.ss.android.socialbase.downloader.a.g;
import com.ss.android.socialbase.downloader.a.h;
import com.ss.android.socialbase.downloader.c.aa;
import com.ss.android.socialbase.downloader.c.ac;
import com.ss.android.socialbase.downloader.c.ae;
import com.ss.android.socialbase.downloader.c.ag;
import com.ss.android.socialbase.downloader.c.t;
import com.ss.android.socialbase.downloader.c.v;
import com.ss.android.socialbase.downloader.c.w;
import com.ss.android.socialbase.downloader.c.z;
import com.ss.android.socialbase.downloader.downloader.i;
import com.ss.android.socialbase.downloader.downloader.r;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private SparseArray<ac> aGQ;
    private c bcH;
    private i bgD;
    private SparseArray<h> bgE;
    private SparseArray<ac> bgF;
    private ag bgG;
    private aa bgH;
    private t bgI;
    private ae bgJ;
    private c.a bgK;
    private z bgL;
    private v bgM;
    private r bgN;
    private com.ss.android.socialbase.downloader.c.c bgO;
    private w bgP;
    private SparseArray<ac> bgl;
    private Map<h, ac> c;
    private boolean q;

    public c Ed() {
        return this.bcH;
    }

    public d() {
        this.c = new ConcurrentHashMap();
        this.bgE = new SparseArray<>();
        this.q = false;
        this.bgK = new c.a();
        this.bgF = new SparseArray<>();
        this.bgl = new SparseArray<>();
        this.aGQ = new SparseArray<>();
    }

    public d(c cVar) {
        this();
        this.bcH = cVar;
    }

    public boolean b() {
        return this.q;
    }

    public void a(boolean z) {
        this.q = z;
    }

    public aa Fs() {
        return this.bgH;
    }

    public t Ft() {
        return this.bgI;
    }

    public ae Fu() {
        return this.bgJ;
    }

    public i Fv() {
        return this.bgD;
    }

    public r Fw() {
        return this.bgN;
    }

    public z Fx() {
        return this.bgL;
    }

    public v Fy() {
        return this.bgM;
    }

    public ag Fz() {
        return this.bgG;
    }

    public com.ss.android.socialbase.downloader.c.c FA() {
        return this.bgO;
    }

    public w FB() {
        return this.bgP;
    }

    public boolean m() {
        c cVar = this.bcH;
        if (cVar != null) {
            return cVar.EG();
        }
        return false;
    }

    public d c(i iVar) {
        this.bgD = iVar;
        return this;
    }

    public d a(r rVar) {
        this.bgN = rVar;
        return this;
    }

    public d b(ac acVar) {
        return acVar == null ? this : b(acVar.hashCode(), acVar);
    }

    public d b(int i, ac acVar) {
        if (acVar != null) {
            synchronized (this.bgF) {
                this.bgF.put(i, acVar);
            }
            this.c.put(h.MAIN, acVar);
            synchronized (this.bgE) {
                this.bgE.put(i, h.MAIN);
            }
        }
        return this;
    }

    public d c(int i, ac acVar) {
        if (acVar != null) {
            synchronized (this.bgl) {
                this.bgl.put(i, acVar);
            }
            this.c.put(h.SUB, acVar);
            synchronized (this.bgE) {
                this.bgE.put(i, h.SUB);
            }
        }
        return this;
    }

    public d c(ac acVar) {
        return acVar == null ? this : d(acVar.hashCode(), acVar);
    }

    public d d(int i, ac acVar) {
        if (acVar != null) {
            synchronized (this.aGQ) {
                this.aGQ.put(i, acVar);
            }
            this.c.put(h.NOTIFICATION, acVar);
            synchronized (this.bgE) {
                this.bgE.put(i, h.NOTIFICATION);
            }
        }
        return this;
    }

    public d a(ag agVar) {
        this.bgG = agVar;
        return this;
    }

    public d a(aa aaVar) {
        this.bgH = aaVar;
        return this;
    }

    public d a(t tVar) {
        this.bgI = tVar;
        return this;
    }

    public d a(ae aeVar) {
        this.bgJ = aeVar;
        return this;
    }

    public d a(com.ss.android.socialbase.downloader.c.c cVar) {
        this.bgO = cVar;
        return this;
    }

    public d a(z zVar) {
        this.bgL = zVar;
        return this;
    }

    public d a(v vVar) {
        this.bgM = vVar;
        return this;
    }

    public d el(String str) {
        this.bgK.ed(str);
        return this;
    }

    public d em(String str) {
        this.bgK.ee(str);
        return this;
    }

    public d en(String str) {
        this.bgK.ef(str);
        return this;
    }

    public d eo(String str) {
        this.bgK.eg(str);
        return this;
    }

    public d ep(String str) {
        this.bgK.eh(str);
        return this;
    }

    public d co(boolean z) {
        this.bgK.cc(z);
        return this;
    }

    public d D(List<e> list) {
        this.bgK.C(list);
        return this;
    }

    public d hu(int i) {
        this.bgK.hr(i);
        return this;
    }

    public d cp(boolean z) {
        this.bgK.cd(z);
        return this;
    }

    public d hv(int i) {
        this.bgK.hs(i);
        return this;
    }

    public d hw(int i) {
        this.bgK.ht(i);
        return this;
    }

    public d eq(String str) {
        this.bgK.ei(str);
        return this;
    }

    public d cq(boolean z) {
        this.bgK.cf(z);
        return this;
    }

    public d cr(boolean z) {
        this.bgK.ce(z);
        return this;
    }

    public d cs(boolean z) {
        this.bgK.cg(z);
        return this;
    }

    public d ct(boolean z) {
        this.bgK.ch(z);
        return this;
    }

    public d er(String str) {
        this.bgK.ej(str);
        return this;
    }

    public d es(String str) {
        this.bgK.ek(str);
        return this;
    }

    public d cu(boolean z) {
        this.bgK.ck(z);
        return this;
    }

    public d cv(boolean z) {
        this.bgK.ci(z);
        return this;
    }

    public d cw(boolean z) {
        this.bgK.cl(z);
        return this;
    }

    public d cx(boolean z) {
        this.bgK.cj(z);
        return this;
    }

    public d cy(boolean z) {
        this.bgK.cm(z);
        return this;
    }

    public d c(g gVar) {
        this.bgK.b(gVar);
        return this;
    }

    public d cz(boolean z) {
        this.bgK.cn(z);
        return this;
    }

    public d b(w wVar) {
        this.bgP = wVar;
        return this;
    }

    public int n() {
        this.bcH = this.bgK.Ed();
        com.ss.android.socialbase.downloader.downloader.c.DR().a(this);
        c cVar = this.bcH;
        if (cVar == null) {
            return 0;
        }
        return cVar.g();
    }

    public int o() {
        c cVar = this.bcH;
        if (cVar == null) {
            return 0;
        }
        return cVar.g();
    }

    public void p() {
        com.ss.android.socialbase.downloader.e.a.b("DownloadTask", "same task just tryDownloading, so add listener in last task instead of tryDownload");
        a(h.MAIN);
        a(h.SUB);
        com.ss.android.socialbase.downloader.g.a.a(this.bgJ, this.bcH, new com.ss.android.socialbase.downloader.d.a(1003, "has another same task, add Listener to old task"), 0);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void a(h hVar) {
        SparseArray<ac> sparseArrayB = b(hVar);
        synchronized (sparseArrayB) {
            for (int i = 0; i < sparseArrayB.size(); i++) {
                ac acVar = sparseArrayB.get(sparseArrayB.keyAt(i));
                if (acVar != null) {
                    com.ss.android.socialbase.downloader.downloader.c.DR().b(o(), acVar, hVar, false);
                }
            }
        }
    }

    public SparseArray<ac> b(h hVar) {
        if (hVar == h.MAIN) {
            return this.bgF;
        }
        if (hVar == h.SUB) {
            return this.bgl;
        }
        if (hVar == h.NOTIFICATION) {
            return this.aGQ;
        }
        return null;
    }

    public int c(h hVar) {
        int size;
        SparseArray<ac> sparseArrayB = b(hVar);
        if (sparseArrayB == null) {
            return 0;
        }
        synchronized (sparseArrayB) {
            size = sparseArrayB.size();
        }
        return size;
    }

    public ac a(h hVar, int i) {
        SparseArray<ac> sparseArrayB = b(hVar);
        if (sparseArrayB == null || i < 0) {
            return null;
        }
        synchronized (sparseArrayB) {
            if (i >= sparseArrayB.size()) {
                return null;
            }
            return sparseArrayB.get(sparseArrayB.keyAt(i));
        }
    }

    public ac d(h hVar) {
        return this.c.get(hVar);
    }

    public void a(int i, ac acVar, h hVar, boolean z) {
        int iIndexOfValue;
        SparseArray<ac> sparseArrayB = b(hVar);
        if (sparseArrayB == null) {
            if (z && this.c.containsKey(hVar)) {
                this.c.remove(hVar);
                return;
            }
            return;
        }
        synchronized (sparseArrayB) {
            try {
                if (z) {
                    if (this.c.containsKey(hVar)) {
                        acVar = this.c.get(hVar);
                        this.c.remove(hVar);
                    }
                    if (acVar != null && (iIndexOfValue = sparseArrayB.indexOfValue(acVar)) >= 0 && iIndexOfValue < sparseArrayB.size()) {
                        sparseArrayB.removeAt(iIndexOfValue);
                    }
                } else {
                    sparseArrayB.remove(i);
                    synchronized (this.bgE) {
                        h hVar2 = this.bgE.get(i);
                        if (hVar2 != null && this.c.containsKey(hVar2)) {
                            this.c.remove(hVar2);
                            this.bgE.remove(i);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(int i, ac acVar, h hVar, boolean z) {
        Map<h, ac> map;
        if (acVar == null) {
            return;
        }
        if (z && (map = this.c) != null) {
            map.put(hVar, acVar);
            synchronized (this.bgE) {
                this.bgE.put(i, hVar);
            }
        }
        SparseArray<ac> sparseArrayB = b(hVar);
        if (sparseArrayB == null) {
            return;
        }
        synchronized (sparseArrayB) {
            sparseArrayB.put(i, acVar);
        }
    }

    private void a(SparseArray<ac> sparseArray, SparseArray<ac> sparseArray2) {
        sparseArray.clear();
        for (int i = 0; i < sparseArray2.size(); i++) {
            int iKeyAt = sparseArray2.keyAt(i);
            ac acVar = sparseArray2.get(iKeyAt);
            if (acVar != null) {
                sparseArray.put(iKeyAt, acVar);
            }
        }
    }

    public void a(SparseArray<ac> sparseArray, h hVar) {
        if (sparseArray == null) {
            return;
        }
        try {
            if (hVar == h.MAIN) {
                synchronized (this.bgF) {
                    a(this.bgF, sparseArray);
                }
                return;
            } else if (hVar == h.SUB) {
                synchronized (this.bgl) {
                    a(this.bgl, sparseArray);
                }
                return;
            } else {
                if (hVar == h.NOTIFICATION) {
                    synchronized (this.aGQ) {
                        a(this.aGQ, sparseArray);
                    }
                    return;
                }
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        th.printStackTrace();
    }

    public void b(ag agVar) {
        this.bgG = agVar;
    }
}
