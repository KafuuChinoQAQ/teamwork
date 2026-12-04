package com.xiaomi.push;

/* JADX INFO: loaded from: classes.dex */
class bx extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bw f4545a;

    bx(bw bwVar) {
        this.f4545a = bwVar;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public int mo127a() {
        return 100957;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f4545a.f183a) {
            if (this.f4545a.f183a.size() > 0) {
                if (this.f4545a.f183a.size() > 1) {
                    this.f4545a.a(this.f4545a.f183a);
                } else {
                    this.f4545a.b((bw.a) this.f4545a.f183a.get(0));
                }
                this.f4545a.f183a.clear();
                System.gc();
            }
        }
    }
}
