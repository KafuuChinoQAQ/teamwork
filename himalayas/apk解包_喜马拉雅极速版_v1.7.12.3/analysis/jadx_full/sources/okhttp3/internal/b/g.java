package okhttp3.internal.b;

import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;
import okhttp3.ae;
import okhttp3.internal.e.n;
import okhttp3.j;
import okhttp3.p;
import okhttp3.u;
import okhttp3.x;

/* JADX INFO: loaded from: classes2.dex */
public final class g {
    static final /* synthetic */ boolean XH = !g.class.desiredAssertionStatus();
    private final j dLG;
    public final p dLY;
    public final okhttp3.a dMt;
    private ae dNQ;
    private f.a dOk;
    private final Object dOl;
    private final f dOm;
    private int dOn;
    private c dOo;
    private boolean dOp;
    private boolean dOq;
    private boolean dOr;
    private okhttp3.internal.c.c dOs;
    public final okhttp3.e dcx;

    public g(j jVar, okhttp3.a aVar, okhttp3.e eVar, p pVar, Object obj) {
        this.dLG = jVar;
        this.dMt = aVar;
        this.dcx = eVar;
        this.dLY = pVar;
        this.dOm = new f(aVar, aEr(), eVar, pVar);
        this.dOl = obj;
    }

    public okhttp3.internal.c.c a(x xVar, u.a aVar, boolean z) {
        try {
            okhttp3.internal.c.c cVarA = b(aVar.aCS(), aVar.aCT(), aVar.aCU(), xVar.aCX(), xVar.aDf(), z).a(xVar, aVar, this);
            synchronized (this.dLG) {
                this.dOs = cVarA;
            }
            return cVarA;
        } catch (IOException e) {
            throw new e(e);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private c b(int i, int i2, int i3, int i4, boolean z, boolean z2) throws Throwable {
        while (true) {
            c cVarB = b(i, i2, i3, i4, z);
            synchronized (this.dLG) {
                if (cVarB.dNX == 0) {
                    return cVarB;
                }
                if (cVarB.gC(z2)) {
                    return cVarB;
                }
                aEt();
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private c b(int i, int i2, int i3, int i4, boolean z) throws Throwable {
        Socket socketAEp;
        Socket socketA;
        c cVar;
        c cVar2;
        c cVar3;
        ae aeVarAEn;
        boolean z2;
        boolean z3;
        f.a aVar;
        synchronized (this.dLG) {
            if (this.dOq) {
                throw new IllegalStateException("released");
            }
            if (this.dOs != null) {
                throw new IllegalStateException("codec != null");
            }
            if (this.dOr) {
                throw new IOException("Canceled");
            }
            c cVar4 = this.dOo;
            socketAEp = aEp();
            socketA = null;
            if (this.dOo != null) {
                cVar2 = this.dOo;
                cVar = null;
            } else {
                cVar = cVar4;
                cVar2 = null;
            }
            if (!this.dOp) {
                cVar = null;
            }
            if (cVar2 == null) {
                okhttp3.internal.a.dMB.a(this.dLG, this.dMt, this, null);
                if (this.dOo != null) {
                    cVar3 = this.dOo;
                    aeVarAEn = null;
                    z2 = true;
                } else {
                    aeVarAEn = this.dNQ;
                    cVar3 = cVar2;
                    z2 = false;
                }
            } else {
                cVar3 = cVar2;
                aeVarAEn = null;
                z2 = false;
            }
        }
        okhttp3.internal.e.b(socketAEp);
        if (cVar != null) {
            this.dLY.b(this.dcx, cVar);
        }
        if (z2) {
            this.dLY.a(this.dcx, cVar3);
        }
        if (cVar3 != null) {
            return cVar3;
        }
        if (aeVarAEn != null || ((aVar = this.dOk) != null && aVar.hasNext())) {
            z3 = false;
        } else {
            this.dOk = this.dOm.aEk();
            z3 = true;
        }
        synchronized (this.dLG) {
            if (this.dOr) {
                throw new IOException("Canceled");
            }
            if (z3) {
                List<ae> listAEo = this.dOk.aEo();
                int size = listAEo.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ae aeVar = listAEo.get(i5);
                    okhttp3.internal.a.dMB.a(this.dLG, this.dMt, this, aeVar);
                    if (this.dOo != null) {
                        cVar3 = this.dOo;
                        this.dNQ = aeVar;
                        z2 = true;
                        break;
                    }
                }
            }
            if (!z2) {
                if (aeVarAEn == null) {
                    aeVarAEn = this.dOk.aEn();
                }
                this.dNQ = aeVarAEn;
                this.dOn = 0;
                cVar3 = new c(this.dLG, aeVarAEn);
                a(cVar3, false);
            }
        }
        if (z2) {
            this.dLY.a(this.dcx, cVar3);
            return cVar3;
        }
        cVar3.a(i, i2, i3, i4, z, this.dcx, this.dLY);
        aEr().b(cVar3.aCe());
        synchronized (this.dLG) {
            this.dOp = true;
            okhttp3.internal.a.dMB.b(this.dLG, cVar3);
            if (cVar3.aEh()) {
                socketA = okhttp3.internal.a.dMB.a(this.dLG, this.dMt, this);
                cVar3 = this.dOo;
            }
        }
        okhttp3.internal.e.b(socketA);
        this.dLY.a(this.dcx, cVar3);
        return cVar3;
    }

    private Socket aEp() {
        if (!XH && !Thread.holdsLock(this.dLG)) {
            throw new AssertionError();
        }
        c cVar = this.dOo;
        if (cVar == null || !cVar.dNW) {
            return null;
        }
        return e(false, false, true);
    }

    public void a(boolean z, okhttp3.internal.c.c cVar, long j, IOException iOException) {
        c cVar2;
        Socket socketE;
        boolean z2;
        this.dLY.b(this.dcx, j);
        synchronized (this.dLG) {
            if (cVar != null) {
                if (cVar == this.dOs) {
                    if (!z) {
                        this.dOo.dNX++;
                    }
                    cVar2 = this.dOo;
                    socketE = e(z, false, true);
                    if (this.dOo != null) {
                        cVar2 = null;
                    }
                    z2 = this.dOq;
                }
            }
            throw new IllegalStateException("expected " + this.dOs + " but was " + cVar);
        }
        okhttp3.internal.e.b(socketE);
        if (cVar2 != null) {
            this.dLY.b(this.dcx, cVar2);
        }
        if (iOException != null) {
            this.dLY.b(this.dcx, okhttp3.internal.a.dMB.c(this.dcx, iOException));
        } else if (z2) {
            okhttp3.internal.a.dMB.c(this.dcx, null);
            this.dLY.g(this.dcx);
        }
    }

    public okhttp3.internal.c.c aEq() {
        okhttp3.internal.c.c cVar;
        synchronized (this.dLG) {
            cVar = this.dOs;
        }
        return cVar;
    }

    private d aEr() {
        return okhttp3.internal.a.dMB.a(this.dLG);
    }

    public ae aCe() {
        return this.dNQ;
    }

    public synchronized c aEs() {
        return this.dOo;
    }

    public void release() {
        c cVar;
        Socket socketE;
        synchronized (this.dLG) {
            cVar = this.dOo;
            socketE = e(false, true, false);
            if (this.dOo != null) {
                cVar = null;
            }
        }
        okhttp3.internal.e.b(socketE);
        if (cVar != null) {
            okhttp3.internal.a.dMB.c(this.dcx, null);
            this.dLY.b(this.dcx, cVar);
            this.dLY.g(this.dcx);
        }
    }

    public void aEt() {
        c cVar;
        Socket socketE;
        synchronized (this.dLG) {
            cVar = this.dOo;
            socketE = e(true, false, false);
            if (this.dOo != null) {
                cVar = null;
            }
        }
        okhttp3.internal.e.b(socketE);
        if (cVar != null) {
            this.dLY.b(this.dcx, cVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    private Socket e(boolean z, boolean z2, boolean z3) {
        Socket socket;
        if (!XH && !Thread.holdsLock(this.dLG)) {
            throw new AssertionError();
        }
        if (z3) {
            this.dOs = null;
        }
        if (z2) {
            this.dOq = true;
        }
        c cVar = this.dOo;
        if (cVar != null) {
            if (z) {
                cVar.dNW = true;
            }
            if (this.dOs == null && (this.dOq || this.dOo.dNW)) {
                c(this.dOo);
                if (this.dOo.dNZ.isEmpty()) {
                    this.dOo.dOa = System.nanoTime();
                    if (okhttp3.internal.a.dMB.a(this.dLG, this.dOo)) {
                        socket = this.dOo.socket();
                    } else {
                        socket = null;
                    }
                } else {
                    socket = null;
                }
                this.dOo = null;
                return socket;
            }
        }
        return null;
    }

    public void cancel() {
        okhttp3.internal.c.c cVar;
        c cVar2;
        synchronized (this.dLG) {
            this.dOr = true;
            cVar = this.dOs;
            cVar2 = this.dOo;
        }
        if (cVar != null) {
            cVar.cancel();
        } else if (cVar2 != null) {
            cVar2.cancel();
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    public void g(IOException iOException) {
        boolean z;
        c cVar;
        Socket socketE;
        synchronized (this.dLG) {
            if (iOException instanceof n) {
                okhttp3.internal.e.b bVar = ((n) iOException).dQy;
                if (bVar == okhttp3.internal.e.b.REFUSED_STREAM) {
                    this.dOn++;
                    if (this.dOn > 1) {
                        this.dNQ = null;
                        z = true;
                    } else {
                        z = false;
                    }
                } else if (bVar != okhttp3.internal.e.b.CANCEL) {
                    this.dNQ = null;
                    z = true;
                } else {
                    z = false;
                }
            } else if (this.dOo == null || (this.dOo.aEh() && !(iOException instanceof okhttp3.internal.e.a))) {
                z = false;
            } else {
                if (this.dOo.dNX == 0) {
                    if (this.dNQ != null && iOException != null) {
                        this.dOm.a(this.dNQ, iOException);
                    }
                    this.dNQ = null;
                }
                z = true;
            }
            cVar = this.dOo;
            socketE = e(z, false, true);
            if (this.dOo != null || !this.dOp) {
                cVar = null;
            }
        }
        okhttp3.internal.e.b(socketE);
        if (cVar != null) {
            this.dLY.b(this.dcx, cVar);
        }
    }

    public void a(c cVar, boolean z) {
        if (!XH && !Thread.holdsLock(this.dLG)) {
            throw new AssertionError();
        }
        if (this.dOo != null) {
            throw new IllegalStateException();
        }
        this.dOo = cVar;
        this.dOp = z;
        cVar.dNZ.add(new a(this, this.dOl));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void c(c cVar) {
        int size = cVar.dNZ.size();
        for (int i = 0; i < size; i++) {
            if (cVar.dNZ.get(i).get() == this) {
                cVar.dNZ.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public Socket d(c cVar) {
        if (!XH && !Thread.holdsLock(this.dLG)) {
            throw new AssertionError();
        }
        if (this.dOs != null || this.dOo.dNZ.size() != 1) {
            throw new IllegalStateException();
        }
        Reference<g> reference = this.dOo.dNZ.get(0);
        Socket socketE = e(true, false, false);
        this.dOo = cVar;
        cVar.dNZ.add(reference);
        return socketE;
    }

    public boolean aEu() {
        f.a aVar;
        return this.dNQ != null || ((aVar = this.dOk) != null && aVar.hasNext()) || this.dOm.hasNext();
    }

    public String toString() {
        c cVarAEs = aEs();
        return cVarAEs != null ? cVarAEs.toString() : this.dMt.toString();
    }

    public static final class a extends WeakReference<g> {
        public final Object dOl;

        a(g gVar, Object obj) {
            super(gVar);
            this.dOl = obj;
        }
    }
}
