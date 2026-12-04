package com.alipay.b.a.a.c;

/* JADX INFO: loaded from: classes.dex */
final class c implements Runnable {
    final /* synthetic */ b aCQ;

    c(b bVar) {
        this.aCQ = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.aCQ.b();
        } catch (Exception e) {
            d.a(e);
        }
    }
}
