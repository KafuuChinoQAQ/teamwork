package okhttp3.internal.c;

import java.io.IOException;
import java.util.List;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.p;
import okhttp3.u;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements u.a {
    private final List<u> boX;
    private final int dLL;
    private final int dLM;
    private final p dLY;
    private final aa dMk;
    private final c dOA;
    private int dOB;
    private final okhttp3.internal.b.c dOo;
    private final okhttp3.internal.b.g dOz;
    private final okhttp3.e dcx;
    private final int index;
    private final int readTimeout;

    public g(List<u> list, okhttp3.internal.b.g gVar, c cVar, okhttp3.internal.b.c cVar2, int i, aa aaVar, okhttp3.e eVar, p pVar, int i2, int i3, int i4) {
        this.boX = list;
        this.dOo = cVar2;
        this.dOz = gVar;
        this.dOA = cVar;
        this.index = i;
        this.dMk = aaVar;
        this.dcx = eVar;
        this.dLY = pVar;
        this.dLL = i2;
        this.readTimeout = i3;
        this.dLM = i4;
    }

    @Override // okhttp3.u.a
    public okhttp3.i aCR() {
        return this.dOo;
    }

    @Override // okhttp3.u.a
    public int aCS() {
        return this.dLL;
    }

    @Override // okhttp3.u.a
    public int aCT() {
        return this.readTimeout;
    }

    @Override // okhttp3.u.a
    public int aCU() {
        return this.dLM;
    }

    public okhttp3.internal.b.g aEy() {
        return this.dOz;
    }

    public c aEz() {
        return this.dOA;
    }

    public okhttp3.e aEA() {
        return this.dcx;
    }

    public p aEB() {
        return this.dLY;
    }

    @Override // okhttp3.u.a
    public aa aCa() {
        return this.dMk;
    }

    @Override // okhttp3.u.a
    public ac h(aa aaVar) throws IOException {
        return a(aaVar, this.dOz, this.dOA, this.dOo);
    }

    public ac a(aa aaVar, okhttp3.internal.b.g gVar, c cVar, okhttp3.internal.b.c cVar2) throws IOException {
        if (this.index >= this.boX.size()) {
            throw new AssertionError();
        }
        this.dOB++;
        if (this.dOA != null && !this.dOo.d(aaVar.aBA())) {
            throw new IllegalStateException("network interceptor " + this.boX.get(this.index - 1) + " must retain the same host and port");
        }
        if (this.dOA != null && this.dOB > 1) {
            throw new IllegalStateException("network interceptor " + this.boX.get(this.index - 1) + " must call proceed() exactly once");
        }
        g gVar2 = new g(this.boX, gVar, cVar, cVar2, this.index + 1, aaVar, this.dcx, this.dLY, this.dLL, this.readTimeout, this.dLM);
        u uVar = this.boX.get(this.index);
        ac acVarA = uVar.a(gVar2);
        if (cVar != null && this.index + 1 < this.boX.size() && gVar2.dOB != 1) {
            throw new IllegalStateException("network interceptor " + uVar + " must call proceed() exactly once");
        }
        if (acVarA == null) {
            throw new NullPointerException("interceptor " + uVar + " returned null");
        }
        if (acVarA.aDE() != null) {
            return acVarA;
        }
        throw new IllegalStateException("interceptor " + uVar + " returned a response with no body");
    }
}
