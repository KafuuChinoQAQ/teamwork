package okhttp3;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class z implements e {
    final x dLV;
    final okhttp3.internal.c.j dLW;
    final b.a dLX = new b.a() { // from class: okhttp3.z.1
        @Override // b.a
        protected void aDr() {
            z.this.cancel();
        }
    };

    @Nullable
    private p dLY;
    final aa dLZ;
    final boolean dMa;
    private boolean dMb;

    private z(x xVar, aa aaVar, boolean z) {
        this.dLV = xVar;
        this.dLZ = aaVar;
        this.dMa = z;
        this.dLW = new okhttp3.internal.c.j(xVar, z);
        this.dLX.e(xVar.aCW(), TimeUnit.MILLISECONDS);
    }

    static z a(x xVar, aa aaVar, boolean z) {
        z zVar = new z(xVar, aaVar, z);
        zVar.dLY = xVar.aDj().h(zVar);
        return zVar;
    }

    @Override // okhttp3.e
    public aa aCa() {
        return this.dLZ;
    }

    @Override // okhttp3.e
    public ac aCb() throws IOException {
        synchronized (this) {
            if (this.dMb) {
                throw new IllegalStateException("Already Executed");
            }
            this.dMb = true;
        }
        aDm();
        this.dLX.enter();
        this.dLY.a(this);
        try {
            try {
                this.dLV.aDg().a(this);
                ac acVarADq = aDq();
                if (acVarADq == null) {
                    throw new IOException("Canceled");
                }
                this.dLV.aDg().b(this);
                return acVarADq;
            } catch (IOException e) {
                IOException iOExceptionC = c(e);
                this.dLY.b(this, iOExceptionC);
                throw iOExceptionC;
            }
        } catch (Throwable th) {
            this.dLV.aDg().b(this);
            throw th;
        }
        this.dLV.aDg().b(this);
        throw th;
    }

    @Nullable
    IOException c(@Nullable IOException iOException) {
        if (!this.dLX.aFD()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    private void aDm() {
        this.dLW.bI(okhttp3.internal.h.f.aFx().oV("response.body().close()"));
    }

    @Override // okhttp3.e
    public void a(f fVar) {
        synchronized (this) {
            if (this.dMb) {
                throw new IllegalStateException("Already Executed");
            }
            this.dMb = true;
        }
        aDm();
        this.dLY.a(this);
        this.dLV.aDg().a(new a(fVar));
    }

    @Override // okhttp3.e
    public void cancel() {
        this.dLW.cancel();
    }

    @Override // okhttp3.e
    public boolean isCanceled() {
        return this.dLW.isCanceled();
    }

    /* JADX INFO: renamed from: aDn, reason: merged with bridge method [inline-methods] */
    public z clone() {
        return a(this.dLV, this.dLZ, this.dMa);
    }

    /* JADX INFO: loaded from: classes2.dex */
    final class a extends okhttp3.internal.c {
        static final /* synthetic */ boolean XH = !z.class.desiredAssertionStatus();
        private final f dMd;

        a(f fVar) {
            super("OkHttp %s", z.this.aDp());
            this.dMd = fVar;
        }

        String aCE() {
            return z.this.dLZ.aBA().aCE();
        }

        z aDs() {
            return z.this;
        }

        void e(ExecutorService executorService) {
            if (!XH && Thread.holdsLock(z.this.dLV.aDg())) {
                throw new AssertionError();
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    z.this.dLY.b(z.this, interruptedIOException);
                    this.dMd.a(z.this, interruptedIOException);
                    z.this.dLV.aDg().c(this);
                }
            } catch (Throwable th) {
                z.this.dLV.aDg().c(this);
                throw th;
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // okhttp3.internal.c
        protected void execute() {
            IOException e;
            z.this.dLX.enter();
            boolean z = true;
            try {
                try {
                    ac acVarADq = z.this.aDq();
                    try {
                        if (z.this.dLW.isCanceled()) {
                            this.dMd.a(z.this, new IOException("Canceled"));
                        } else {
                            this.dMd.a(z.this, acVarADq);
                        }
                    } catch (IOException e2) {
                        e = e2;
                        IOException iOExceptionC = z.this.c(e);
                        if (!z) {
                            z.this.dLY.b(z.this, iOExceptionC);
                            this.dMd.a(z.this, iOExceptionC);
                        } else {
                            okhttp3.internal.h.f.aFx().b(4, "Callback failure for " + z.this.aDo(), iOExceptionC);
                        }
                    }
                } catch (IOException e3) {
                    e = e3;
                    z = false;
                }
            } finally {
                z.this.dLV.aDg().c(this);
            }
        }
    }

    String aDo() {
        StringBuilder sb = new StringBuilder();
        sb.append(isCanceled() ? "canceled " : "");
        sb.append(this.dMa ? "web socket" : "call");
        sb.append(" to ");
        sb.append(aDp());
        return sb.toString();
    }

    String aDp() {
        return this.dLZ.aBA().aCL();
    }

    ac aDq() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.dLV.aDh());
        arrayList.add(this.dLW);
        arrayList.add(new okhttp3.internal.c.a(this.dLV.aCY()));
        arrayList.add(new okhttp3.internal.a.a(this.dLV.aDa()));
        arrayList.add(new okhttp3.internal.b.a(this.dLV));
        if (!this.dMa) {
            arrayList.addAll(this.dLV.aDi());
        }
        arrayList.add(new okhttp3.internal.c.b(this.dMa));
        return new okhttp3.internal.c.g(arrayList, null, null, null, 0, this.dLZ, this, this.dLY, this.dLV.aCS(), this.dLV.aCT(), this.dLV.aCU()).h(this.dLZ);
    }
}
