package okhttp3.internal.e;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements Closeable {
    static final /* synthetic */ boolean XH = !g.class.desiredAssertionStatus();
    private static final ExecutorService dPE = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), okhttp3.internal.e.o("OkHttp Http2Connection", true));
    boolean baP;
    final Socket dNS;
    final boolean dPF;
    final b dPG;
    int dPI;
    int dPJ;
    private final ScheduledExecutorService dPK;
    private final ExecutorService dPL;
    final l dPM;
    private boolean dPN;
    long dPP;
    final j dPT;
    final d dPU;
    final String hostname;
    final Map<Integer, i> dPH = new LinkedHashMap();
    long dPO = 0;
    m dPQ = new m();
    final m dPR = new m();
    boolean dPS = false;
    final Set<Integer> dPV = new LinkedHashSet();

    /* JADX INFO: loaded from: classes.dex */
    public static abstract class b {
        public static final b dQe = new b() { // from class: okhttp3.internal.e.g.b.1
            @Override // okhttp3.internal.e.g.b
            public void a(i iVar) throws IOException {
                iVar.b(okhttp3.internal.e.b.REFUSED_STREAM);
            }
        };

        public void a(g gVar) {
        }

        public abstract void a(i iVar) throws IOException;
    }

    boolean oK(int i) {
        return i != 0 && (i & 1) == 0;
    }

    g(a aVar) {
        this.dPM = aVar.dPM;
        this.dPF = aVar.dPF;
        this.dPG = aVar.dPG;
        this.dPJ = aVar.dPF ? 1 : 2;
        if (aVar.dPF) {
            this.dPJ += 2;
        }
        if (aVar.dPF) {
            this.dPQ.cN(7, 16777216);
        }
        this.hostname = aVar.hostname;
        this.dPK = new ScheduledThreadPoolExecutor(1, okhttp3.internal.e.o(okhttp3.internal.e.format("OkHttp %s Writer", this.hostname), false));
        if (aVar.dQd != 0) {
            this.dPK.scheduleAtFixedRate(new c(false, 0, 0), aVar.dQd, aVar.dQd, TimeUnit.MILLISECONDS);
        }
        this.dPL = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), okhttp3.internal.e.o(okhttp3.internal.e.format("OkHttp %s Push Observer", this.hostname), true));
        this.dPR.cN(7, 65535);
        this.dPR.cN(5, 16384);
        this.dPP = this.dPR.aFm();
        this.dNS = aVar.dNS;
        this.dPT = new j(aVar.dNV, this.dPF);
        this.dPU = new d(new h(aVar.dNU, this.dPF));
    }

    synchronized i oI(int i) {
        return this.dPH.get(Integer.valueOf(i));
    }

    synchronized i oJ(int i) {
        i iVarRemove;
        iVarRemove = this.dPH.remove(Integer.valueOf(i));
        notifyAll();
        return iVarRemove;
    }

    public synchronized int aEQ() {
        return this.dPR.oM(Integer.MAX_VALUE);
    }

    synchronized void ca(long j) {
        this.dPO += j;
        if (this.dPO >= this.dPQ.aFm() / 2) {
            q(0, this.dPO);
            this.dPO = 0L;
        }
    }

    public i l(List<okhttp3.internal.e.c> list, boolean z) throws IOException {
        return a(0, list, z);
    }

    private i a(int i, List<okhttp3.internal.e.c> list, boolean z) throws IOException {
        int i2;
        i iVar;
        boolean z2;
        boolean z3 = !z;
        synchronized (this.dPT) {
            synchronized (this) {
                if (this.dPJ > 1073741823) {
                    a(okhttp3.internal.e.b.REFUSED_STREAM);
                }
                if (this.baP) {
                    throw new okhttp3.internal.e.a();
                }
                i2 = this.dPJ;
                this.dPJ += 2;
                iVar = new i(i2, this, z3, false, null);
                z2 = !z || this.dPP == 0 || iVar.dPP == 0;
                if (iVar.isOpen()) {
                    this.dPH.put(Integer.valueOf(i2), iVar);
                }
            }
            if (i == 0) {
                this.dPT.b(z3, i2, i, list);
            } else {
                if (this.dPF) {
                    throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                }
                this.dPT.a(i, i2, list);
            }
        }
        if (z2) {
            this.dPT.flush();
        }
        return iVar;
    }

    public void a(int i, boolean z, b.c cVar, long j) throws IOException {
        int iMin;
        long j2;
        if (j == 0) {
            this.dPT.a(z, i, cVar, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (this.dPP <= 0) {
                    try {
                        if (!this.dPH.containsKey(Integer.valueOf(i))) {
                            throw new IOException("stream closed");
                        }
                        wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                iMin = Math.min((int) Math.min(j, this.dPP), this.dPT.aFi());
                j2 = iMin;
                this.dPP -= j2;
            }
            j -= j2;
            this.dPT.a(z && j == 0, i, cVar, iMin);
        }
    }

    void a(final int i, final okhttp3.internal.e.b bVar) {
        try {
            this.dPK.execute(new okhttp3.internal.c("OkHttp %s stream %d", new Object[]{this.hostname, Integer.valueOf(i)}) { // from class: okhttp3.internal.e.g.1
                @Override // okhttp3.internal.c
                public void execute() {
                    try {
                        g.this.b(i, bVar);
                    } catch (IOException unused) {
                        g.this.aER();
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    void b(int i, okhttp3.internal.e.b bVar) throws IOException {
        this.dPT.d(i, bVar);
    }

    void q(final int i, final long j) {
        try {
            this.dPK.execute(new okhttp3.internal.c("OkHttp Window Update %s stream %d", new Object[]{this.hostname, Integer.valueOf(i)}) { // from class: okhttp3.internal.e.g.2
                @Override // okhttp3.internal.c
                public void execute() {
                    try {
                        g.this.dPT.r(i, j);
                    } catch (IOException unused) {
                        g.this.aER();
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    final class c extends okhttp3.internal.c {
        final boolean dQf;
        final int dQg;
        final int dQh;

        c(boolean z, int i, int i2) {
            super("OkHttp %s ping %08x%08x", g.this.hostname, Integer.valueOf(i), Integer.valueOf(i2));
            this.dQf = z;
            this.dQg = i;
            this.dQh = i2;
        }

        @Override // okhttp3.internal.c
        public void execute() {
            g.this.b(this.dQf, this.dQg, this.dQh);
        }
    }

    void b(boolean z, int i, int i2) {
        boolean z2;
        if (!z) {
            synchronized (this) {
                z2 = this.dPN;
                this.dPN = true;
            }
            if (z2) {
                aER();
                return;
            }
        }
        try {
            this.dPT.c(z, i, i2);
        } catch (IOException unused) {
            aER();
        }
    }

    public void flush() throws IOException {
        this.dPT.flush();
    }

    public void a(okhttp3.internal.e.b bVar) throws IOException {
        synchronized (this.dPT) {
            synchronized (this) {
                if (this.baP) {
                    return;
                }
                this.baP = true;
                this.dPT.a(this.dPI, bVar, okhttp3.internal.e.dMD);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        a(okhttp3.internal.e.b.NO_ERROR, okhttp3.internal.e.b.CANCEL);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    void a(okhttp3.internal.e.b bVar, okhttp3.internal.e.b bVar2) throws IOException {
        if (!XH && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        i[] iVarArr = null;
        try {
            a(bVar);
            e = null;
        } catch (IOException e) {
            e = e;
        }
        synchronized (this) {
            if (!this.dPH.isEmpty()) {
                iVarArr = (i[]) this.dPH.values().toArray(new i[this.dPH.size()]);
                this.dPH.clear();
            }
        }
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                try {
                    iVar.b(bVar2);
                } catch (IOException e2) {
                    if (e != null) {
                        e = e2;
                    }
                }
            }
        }
        try {
            this.dPT.close();
        } catch (IOException e3) {
            if (e == null) {
                e = e3;
            }
        }
        try {
            this.dNS.close();
        } catch (IOException e4) {
            e = e4;
        }
        this.dPK.shutdown();
        this.dPL.shutdown();
        if (e != null) {
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aER() {
        try {
            a(okhttp3.internal.e.b.PROTOCOL_ERROR, okhttp3.internal.e.b.PROTOCOL_ERROR);
        } catch (IOException unused) {
        }
    }

    public void start() throws IOException {
        gE(true);
    }

    void gE(boolean z) throws IOException {
        if (z) {
            this.dPT.aFh();
            this.dPT.b(this.dPQ);
            int iAFm = this.dPQ.aFm();
            if (iAFm != 65535) {
                this.dPT.r(0, iAFm - 65535);
            }
        }
        new Thread(this.dPU).start();
    }

    public synchronized boolean isShutdown() {
        return this.baP;
    }

    public static class a {
        Socket dNS;
        b.e dNU;
        b.d dNV;
        boolean dPF;
        b dPG = b.dQe;
        l dPM = l.dQP;
        int dQd;
        String hostname;

        public a(boolean z) {
            this.dPF = z;
        }

        public a a(Socket socket, String str, b.e eVar, b.d dVar) {
            this.dNS = socket;
            this.hostname = str;
            this.dNU = eVar;
            this.dNV = dVar;
            return this;
        }

        public a a(b bVar) {
            this.dPG = bVar;
            return this;
        }

        public a oL(int i) {
            this.dQd = i;
            return this;
        }

        public g aET() {
            return new g(this);
        }
    }

    class d extends okhttp3.internal.c implements h.b {
        final h dQi;

        @Override // okhttp3.internal.e.h.b
        public void aEU() {
        }

        @Override // okhttp3.internal.e.h.b
        public void c(int i, int i2, int i3, boolean z) {
        }

        d(h hVar) {
            super("OkHttp %s", g.this.hostname);
            this.dQi = hVar;
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // okhttp3.internal.c
        protected void execute() {
            g gVar;
            okhttp3.internal.e.b bVar = okhttp3.internal.e.b.INTERNAL_ERROR;
            okhttp3.internal.e.b bVar2 = okhttp3.internal.e.b.INTERNAL_ERROR;
            try {
                try {
                    try {
                        this.dQi.a(this);
                        while (this.dQi.a(false, (h.b) this)) {
                        }
                        bVar = okhttp3.internal.e.b.NO_ERROR;
                        bVar2 = okhttp3.internal.e.b.CANCEL;
                        gVar = g.this;
                    } catch (IOException unused) {
                    }
                } catch (IOException unused2) {
                    bVar = okhttp3.internal.e.b.PROTOCOL_ERROR;
                    bVar2 = okhttp3.internal.e.b.PROTOCOL_ERROR;
                    gVar = g.this;
                }
                gVar.a(bVar, bVar2);
            } finally {
                try {
                    g.this.a(bVar, bVar2);
                } catch (IOException unused3) {
                }
                okhttp3.internal.e.b(this.dQi);
            }
        }

        @Override // okhttp3.internal.e.h.b
        public void a(boolean z, int i, b.e eVar, int i2) throws IOException {
            if (g.this.oK(i)) {
                g.this.a(i, eVar, i2, z);
                return;
            }
            i iVarOI = g.this.oI(i);
            if (iVarOI == null) {
                g.this.a(i, okhttp3.internal.e.b.PROTOCOL_ERROR);
                long j = i2;
                g.this.ca(j);
                eVar.ck(j);
                return;
            }
            iVarOI.a(eVar, i2);
            if (z) {
                iVarOI.aFc();
            }
        }

        @Override // okhttp3.internal.e.h.b
        public void a(boolean z, int i, int i2, List<okhttp3.internal.e.c> list) {
            if (g.this.oK(i)) {
                g.this.b(i, list, z);
                return;
            }
            synchronized (g.this) {
                i iVarOI = g.this.oI(i);
                if (iVarOI == null) {
                    if (g.this.baP) {
                        return;
                    }
                    if (i <= g.this.dPI) {
                        return;
                    }
                    if (i % 2 == g.this.dPJ % 2) {
                        return;
                    }
                    final i iVar = new i(i, g.this, false, z, okhttp3.internal.e.ba(list));
                    g.this.dPI = i;
                    g.this.dPH.put(Integer.valueOf(i), iVar);
                    g.dPE.execute(new okhttp3.internal.c("OkHttp %s stream %d", new Object[]{g.this.hostname, Integer.valueOf(i)}) { // from class: okhttp3.internal.e.g.d.1
                        @Override // okhttp3.internal.c
                        public void execute() {
                            try {
                                g.this.dPG.a(iVar);
                            } catch (IOException e) {
                                okhttp3.internal.h.f.aFx().b(4, "Http2Connection.Listener failure for " + g.this.hostname, e);
                                try {
                                    iVar.b(okhttp3.internal.e.b.PROTOCOL_ERROR);
                                } catch (IOException unused) {
                                }
                            }
                        }
                    });
                    return;
                }
                iVarOI.bd(list);
                if (z) {
                    iVarOI.aFc();
                }
            }
        }

        @Override // okhttp3.internal.e.h.b
        public void d(int i, okhttp3.internal.e.b bVar) {
            if (g.this.oK(i)) {
                g.this.c(i, bVar);
                return;
            }
            i iVarOJ = g.this.oJ(i);
            if (iVarOJ != null) {
                iVarOJ.e(bVar);
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // okhttp3.internal.e.h.b
        public void a(boolean z, m mVar) {
            i[] iVarArr;
            long j;
            int i;
            synchronized (g.this) {
                int iAFm = g.this.dPR.aFm();
                if (z) {
                    g.this.dPR.clear();
                }
                g.this.dPR.c(mVar);
                a(mVar);
                int iAFm2 = g.this.dPR.aFm();
                iVarArr = null;
                if (iAFm2 == -1 || iAFm2 == iAFm) {
                    j = 0;
                } else {
                    j = iAFm2 - iAFm;
                    if (!g.this.dPS) {
                        g.this.dPS = true;
                    }
                    if (!g.this.dPH.isEmpty()) {
                        iVarArr = (i[]) g.this.dPH.values().toArray(new i[g.this.dPH.size()]);
                    }
                }
                g.dPE.execute(new okhttp3.internal.c("OkHttp %s settings", g.this.hostname) { // from class: okhttp3.internal.e.g.d.2
                    @Override // okhttp3.internal.c
                    public void execute() {
                        g.this.dPG.a(g.this);
                    }
                });
            }
            if (iVarArr == null || j == 0) {
                return;
            }
            for (i iVar : iVarArr) {
                synchronized (iVar) {
                    iVar.cb(j);
                }
            }
        }

        private void a(final m mVar) {
            try {
                g.this.dPK.execute(new okhttp3.internal.c("OkHttp %s ACK Settings", new Object[]{g.this.hostname}) { // from class: okhttp3.internal.e.g.d.3
                    @Override // okhttp3.internal.c
                    public void execute() {
                        try {
                            g.this.dPT.a(mVar);
                        } catch (IOException unused) {
                            g.this.aER();
                        }
                    }
                });
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // okhttp3.internal.e.h.b
        public void c(boolean z, int i, int i2) {
            if (!z) {
                try {
                    g.this.dPK.execute(g.this.new c(true, i, i2));
                } catch (RejectedExecutionException unused) {
                }
            } else {
                synchronized (g.this) {
                    g.this.dPN = false;
                    g.this.notifyAll();
                }
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // okhttp3.internal.e.h.b
        public void a(int i, okhttp3.internal.e.b bVar, b.f fVar) {
            i[] iVarArr;
            fVar.size();
            synchronized (g.this) {
                iVarArr = (i[]) g.this.dPH.values().toArray(new i[g.this.dPH.size()]);
                g.this.baP = true;
            }
            for (i iVar : iVarArr) {
                if (iVar.getId() > i && iVar.aEW()) {
                    iVar.e(okhttp3.internal.e.b.REFUSED_STREAM);
                    g.this.oJ(iVar.getId());
                }
            }
        }

        @Override // okhttp3.internal.e.h.b
        public void r(int i, long j) {
            if (i == 0) {
                synchronized (g.this) {
                    g.this.dPP += j;
                    g.this.notifyAll();
                }
                return;
            }
            i iVarOI = g.this.oI(i);
            if (iVarOI != null) {
                synchronized (iVarOI) {
                    iVarOI.cb(j);
                }
            }
        }

        @Override // okhttp3.internal.e.h.b
        public void a(int i, int i2, List<okhttp3.internal.e.c> list) {
            g.this.g(i2, list);
        }
    }

    void g(final int i, final List<okhttp3.internal.e.c> list) {
        synchronized (this) {
            if (this.dPV.contains(Integer.valueOf(i))) {
                a(i, okhttp3.internal.e.b.PROTOCOL_ERROR);
                return;
            }
            this.dPV.add(Integer.valueOf(i));
            try {
                a(new okhttp3.internal.c("OkHttp %s Push Request[%s]", new Object[]{this.hostname, Integer.valueOf(i)}) { // from class: okhttp3.internal.e.g.3
                    @Override // okhttp3.internal.c
                    public void execute() {
                        if (g.this.dPM.h(i, list)) {
                            try {
                                g.this.dPT.d(i, okhttp3.internal.e.b.CANCEL);
                                synchronized (g.this) {
                                    try {
                                        g.this.dPV.remove(Integer.valueOf(i));
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            } catch (IOException unused) {
                            }
                        }
                    }
                });
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    void b(final int i, final List<okhttp3.internal.e.c> list, final boolean z) {
        try {
            a(new okhttp3.internal.c("OkHttp %s Push Headers[%s]", new Object[]{this.hostname, Integer.valueOf(i)}) { // from class: okhttp3.internal.e.g.4
                @Override // okhttp3.internal.c
                public void execute() {
                    boolean zC = g.this.dPM.c(i, list, z);
                    if (zC) {
                        try {
                            g.this.dPT.d(i, okhttp3.internal.e.b.CANCEL);
                        } catch (IOException unused) {
                            return;
                        }
                    }
                    if (zC || z) {
                        synchronized (g.this) {
                            try {
                                g.this.dPV.remove(Integer.valueOf(i));
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    void a(final int i, b.e eVar, final int i2, final boolean z) throws IOException {
        final b.c cVar = new b.c();
        long j = i2;
        eVar.cd(j);
        eVar.a(cVar, j);
        if (cVar.size() != j) {
            throw new IOException(cVar.size() + " != " + i2);
        }
        a(new okhttp3.internal.c("OkHttp %s Push Data[%s]", new Object[]{this.hostname, Integer.valueOf(i)}) { // from class: okhttp3.internal.e.g.5
            @Override // okhttp3.internal.c
            public void execute() {
                try {
                    boolean zB = g.this.dPM.b(i, cVar, i2, z);
                    if (zB) {
                        g.this.dPT.d(i, okhttp3.internal.e.b.CANCEL);
                    }
                    if (zB || z) {
                        synchronized (g.this) {
                            g.this.dPV.remove(Integer.valueOf(i));
                        }
                    }
                } catch (IOException unused) {
                }
            }
        });
    }

    void c(final int i, final okhttp3.internal.e.b bVar) {
        a(new okhttp3.internal.c("OkHttp %s Push Reset[%s]", new Object[]{this.hostname, Integer.valueOf(i)}) { // from class: okhttp3.internal.e.g.6
            @Override // okhttp3.internal.c
            public void execute() {
                g.this.dPM.e(i, bVar);
                synchronized (g.this) {
                    g.this.dPV.remove(Integer.valueOf(i));
                }
            }
        });
    }

    private synchronized void a(okhttp3.internal.c cVar) {
        if (!isShutdown()) {
            this.dPL.execute(cVar);
        }
    }
}
