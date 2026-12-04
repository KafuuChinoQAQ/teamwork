package com.tencent.open.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile int f3540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f3541b;
    private h bkg;

    protected abstract void a(int i, Thread thread, long j, String str, String str2, Throwable th);

    public i() {
        this(c.f3535a, true, h.bkf);
    }

    public i(int i, boolean z, h hVar) {
        this.f3540a = c.f3535a;
        this.f3541b = true;
        this.bkg = h.bkf;
        a(i);
        a(z);
        a(hVar);
    }

    public void c(int i, Thread thread, long j, String str, String str2, Throwable th) {
        if (d() && d.a.a(this.f3540a, i)) {
            a(i, thread, j, str, str2, th);
        }
    }

    public void a(int i) {
        this.f3540a = i;
    }

    public boolean d() {
        return this.f3541b;
    }

    public void a(boolean z) {
        this.f3541b = z;
    }

    public h FU() {
        return this.bkg;
    }

    public void a(h hVar) {
        this.bkg = hVar;
    }
}
