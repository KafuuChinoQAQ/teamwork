package b;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class j extends w {
    private w dSs;

    public j(w wVar) {
        if (wVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.dSs = wVar;
    }

    public final w aGd() {
        return this.dSs;
    }

    public final j a(w wVar) {
        if (wVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.dSs = wVar;
        return this;
    }

    @Override // b.w
    public w e(long j, TimeUnit timeUnit) {
        return this.dSs.e(j, timeUnit);
    }

    @Override // b.w
    public long aGe() {
        return this.dSs.aGe();
    }

    @Override // b.w
    public boolean aGf() {
        return this.dSs.aGf();
    }

    @Override // b.w
    public long aGg() {
        return this.dSs.aGg();
    }

    @Override // b.w
    public w cp(long j) {
        return this.dSs.cp(j);
    }

    @Override // b.w
    public w aGh() {
        return this.dSs.aGh();
    }

    @Override // b.w
    public w aGi() {
        return this.dSs.aGi();
    }

    @Override // b.w
    public void aGj() throws IOException {
        this.dSs.aGj();
    }
}
