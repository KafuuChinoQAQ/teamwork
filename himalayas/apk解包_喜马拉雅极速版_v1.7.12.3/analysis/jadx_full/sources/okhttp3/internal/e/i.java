package okhttp3.internal.e;

import b.u;
import b.v;
import b.w;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;
import okhttp3.s;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    static final /* synthetic */ boolean XH = !i.class.desiredAssertionStatus();
    final g dPA;
    long dPP;
    private okhttp3.internal.e.c.a dQs;
    private boolean dQt;
    private final b dQu;
    final a dQv;
    final int id;
    long dPO = 0;
    private final Deque<s> dQr = new ArrayDeque();
    final c dQw = new c();
    final c dQx = new c();
    okhttp3.internal.e.b dQy = null;

    i(int i, g gVar, boolean z, boolean z2, @Nullable s sVar) {
        if (gVar == null) {
            throw new NullPointerException("connection == null");
        }
        this.id = i;
        this.dPA = gVar;
        this.dPP = gVar.dPR.aFm();
        this.dQu = new b(gVar.dPQ.aFm());
        this.dQv = new a();
        this.dQu.dQA = z2;
        this.dQv.dQA = z;
        if (sVar != null) {
            this.dQr.add(sVar);
        }
        if (aEW() && sVar != null) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        }
        if (!aEW() && sVar == null) {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    public int getId() {
        return this.id;
    }

    public synchronized boolean isOpen() {
        if (this.dQy != null) {
            return false;
        }
        return ((this.dQu.dQA || this.dQu.closed) && (this.dQv.dQA || this.dQv.closed) && this.dQt) ? false : true;
    }

    public boolean aEW() {
        return this.dPA.dPF == ((this.id & 1) == 1);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized s aEX() throws IOException {
        this.dQw.enter();
        while (this.dQr.isEmpty() && this.dQy == null) {
            try {
                aFf();
            } catch (Throwable th) {
                this.dQw.aFg();
                throw th;
            }
        }
        this.dQw.aFg();
        if (!this.dQr.isEmpty()) {
        } else {
            throw new n(this.dQy);
        }
        return this.dQr.removeFirst();
    }

    public w aEY() {
        return this.dQw;
    }

    public w aEZ() {
        return this.dQx;
    }

    public v aFa() {
        return this.dQu;
    }

    public u aFb() {
        synchronized (this) {
            if (!this.dQt && !aEW()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.dQv;
    }

    public void b(okhttp3.internal.e.b bVar) throws IOException {
        if (d(bVar)) {
            this.dPA.b(this.id, bVar);
        }
    }

    public void c(okhttp3.internal.e.b bVar) {
        if (d(bVar)) {
            this.dPA.a(this.id, bVar);
        }
    }

    private boolean d(okhttp3.internal.e.b bVar) {
        if (!XH && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            if (this.dQy != null) {
                return false;
            }
            if (this.dQu.dQA && this.dQv.dQA) {
                return false;
            }
            this.dQy = bVar;
            notifyAll();
            this.dPA.oJ(this.id);
            return true;
        }
    }

    void bd(List<okhttp3.internal.e.c> list) {
        boolean zIsOpen;
        if (!XH && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            this.dQt = true;
            this.dQr.add(okhttp3.internal.e.ba(list));
            zIsOpen = isOpen();
            notifyAll();
        }
        if (zIsOpen) {
            return;
        }
        this.dPA.oJ(this.id);
    }

    void a(b.e eVar, int i) throws IOException {
        if (!XH && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        this.dQu.a(eVar, i);
    }

    void aFc() {
        boolean zIsOpen;
        if (!XH && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            this.dQu.dQA = true;
            zIsOpen = isOpen();
            notifyAll();
        }
        if (zIsOpen) {
            return;
        }
        this.dPA.oJ(this.id);
    }

    synchronized void e(okhttp3.internal.e.b bVar) {
        if (this.dQy == null) {
            this.dQy = bVar;
            notifyAll();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private final class b implements v {
        static final /* synthetic */ boolean XH = !i.class.desiredAssertionStatus();
        boolean closed;
        boolean dQA;
        private final b.c dQC = new b.c();
        private final b.c dQD = new b.c();
        private final long dQE;

        b(long j) {
            this.dQE = j;
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // b.v
        public long a(b.c cVar, long j) throws IOException {
            long jA;
            s sVar;
            okhttp3.internal.e.c.a aVar;
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            while (true) {
                synchronized (i.this) {
                    i.this.dQw.enter();
                    try {
                        okhttp3.internal.e.b bVar = i.this.dQy != null ? i.this.dQy : null;
                        if (!this.closed) {
                            if (i.this.dQr.isEmpty() || i.this.dQs == null) {
                                if (this.dQD.size() > 0) {
                                    jA = this.dQD.a(cVar, Math.min(j, this.dQD.size()));
                                    i.this.dPO += jA;
                                    if (bVar == null && i.this.dPO >= i.this.dPA.dPQ.aFm() / 2) {
                                        i.this.dPA.q(i.this.id, i.this.dPO);
                                        i.this.dPO = 0L;
                                    }
                                } else if (this.dQA || bVar != null) {
                                    jA = -1;
                                } else {
                                    i.this.aFf();
                                    i.this.dQw.aFg();
                                }
                                sVar = null;
                                aVar = null;
                            } else {
                                sVar = (s) i.this.dQr.removeFirst();
                                aVar = i.this.dQs;
                                jA = -1;
                            }
                            i.this.dQw.aFg();
                            if (sVar == null || aVar == null) {
                                if (jA != -1) {
                                    ca(jA);
                                    return jA;
                                }
                                if (bVar == null) {
                                    return -1L;
                                }
                                throw new n(bVar);
                            }
                            aVar.g(sVar);
                        } else {
                            throw new IOException("stream closed");
                        }
                    } catch (Throwable th) {
                        i.this.dQw.aFg();
                        throw th;
                    }
                    throw th;
                }
            }
        }

        private void ca(long j) {
            if (!XH && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            i.this.dPA.ca(j);
        }

        void a(b.e eVar, long j) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            if (!XH && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            while (j > 0) {
                synchronized (i.this) {
                    z = this.dQA;
                    z2 = true;
                    z3 = this.dQD.size() + j > this.dQE;
                }
                if (z3) {
                    eVar.ck(j);
                    i.this.c(okhttp3.internal.e.b.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z) {
                    eVar.ck(j);
                    return;
                }
                long jA = eVar.a(this.dQC, j);
                if (jA == -1) {
                    throw new EOFException();
                }
                j -= jA;
                synchronized (i.this) {
                    if (this.dQD.size() != 0) {
                        z2 = false;
                    }
                    this.dQD.b(this.dQC);
                    if (z2) {
                        i.this.notifyAll();
                    }
                }
            }
        }

        @Override // b.v
        public w aDS() {
            return i.this.dQw;
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // b.v, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            long size;
            ArrayList arrayList;
            okhttp3.internal.e.c.a aVar;
            synchronized (i.this) {
                this.closed = true;
                size = this.dQD.size();
                this.dQD.clear();
                arrayList = null;
                if (i.this.dQr.isEmpty() || i.this.dQs == null) {
                    aVar = null;
                } else {
                    arrayList = new ArrayList(i.this.dQr);
                    i.this.dQr.clear();
                    aVar = i.this.dQs;
                }
                i.this.notifyAll();
            }
            if (size > 0) {
                ca(size);
            }
            i.this.aFd();
            if (aVar != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    aVar.g((s) it.next());
                }
            }
        }
    }

    void aFd() throws IOException {
        boolean z;
        boolean zIsOpen;
        if (!XH && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            z = !this.dQu.dQA && this.dQu.closed && (this.dQv.dQA || this.dQv.closed);
            zIsOpen = isOpen();
        }
        if (z) {
            b(okhttp3.internal.e.b.CANCEL);
        } else {
            if (zIsOpen) {
                return;
            }
            this.dPA.oJ(this.id);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    final class a implements u {
        static final /* synthetic */ boolean XH = !i.class.desiredAssertionStatus();
        boolean closed;
        boolean dQA;
        private final b.c dQz = new b.c();

        a() {
        }

        @Override // b.u
        public void b(b.c cVar, long j) throws IOException {
            if (!XH && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            this.dQz.b(cVar, j);
            while (this.dQz.size() >= 16384) {
                gF(false);
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        private void gF(boolean z) throws IOException {
            long jMin;
            synchronized (i.this) {
                i.this.dQx.enter();
                while (i.this.dPP <= 0 && !this.dQA && !this.closed && i.this.dQy == null) {
                    try {
                        i.this.aFf();
                    } catch (Throwable th) {
                        i.this.dQx.aFg();
                        throw th;
                    }
                }
                i.this.dQx.aFg();
                i.this.aFe();
                jMin = Math.min(i.this.dPP, this.dQz.size());
                i.this.dPP -= jMin;
            }
            i.this.dQx.enter();
            try {
                i.this.dPA.a(i.this.id, z && jMin == this.dQz.size(), this.dQz, jMin);
            } finally {
                i.this.dQx.aFg();
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // b.u, java.io.Flushable
        public void flush() throws IOException {
            if (!XH && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            synchronized (i.this) {
                i.this.aFe();
            }
            while (this.dQz.size() > 0) {
                gF(false);
                i.this.dPA.flush();
            }
        }

        @Override // b.u
        public w aDS() {
            return i.this.dQx;
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // b.u, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!XH && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            synchronized (i.this) {
                if (this.closed) {
                    return;
                }
                if (!i.this.dQv.dQA) {
                    if (this.dQz.size() > 0) {
                        while (this.dQz.size() > 0) {
                            gF(true);
                        }
                    } else {
                        i.this.dPA.a(i.this.id, true, (b.c) null, 0L);
                    }
                }
                synchronized (i.this) {
                    this.closed = true;
                }
                i.this.dPA.flush();
                i.this.aFd();
            }
        }
    }

    void cb(long j) {
        this.dPP += j;
        if (j > 0) {
            notifyAll();
        }
    }

    void aFe() throws IOException {
        if (this.dQv.closed) {
            throw new IOException("stream closed");
        }
        if (this.dQv.dQA) {
            throw new IOException("stream finished");
        }
        okhttp3.internal.e.b bVar = this.dQy;
        if (bVar != null) {
            throw new n(bVar);
        }
    }

    void aFf() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class c extends b.a {
        c() {
        }

        @Override // b.a
        protected void aDr() {
            i.this.c(okhttp3.internal.e.b.CANCEL);
        }

        @Override // b.a
        protected IOException i(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        public void aFg() throws IOException {
            if (aFD()) {
                throw i(null);
            }
        }
    }
}
