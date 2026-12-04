package com.ximalaya.ting.android.opensdk.b;

import b.h;
import b.n;
import b.u;
import java.io.IOException;
import okhttp3.ab;
import okhttp3.v;

/* JADX INFO: loaded from: classes2.dex */
public class a extends ab {
    private final ab cJE;
    private b.d cJF;
    private d cJG;

    private a(ab abVar) {
        this.cJE = abVar;
    }

    public a(ab abVar, d dVar) {
        this(abVar);
        this.cJG = dVar;
    }

    @Override // okhttp3.ab
    public v Jy() {
        return this.cJE.Jy();
    }

    @Override // okhttp3.ab
    public long contentLength() throws IOException {
        return this.cJE.contentLength();
    }

    @Override // okhttp3.ab
    public void a(b.d dVar) throws IOException {
        if (this.cJF == null) {
            this.cJF = n.b(b(dVar));
        }
        this.cJE.a(this.cJF);
        this.cJF.flush();
        d dVar2 = this.cJG;
        if (dVar2 != null) {
            dVar2.onSuccess();
        }
    }

    private u b(b.d dVar) {
        return new h(dVar) { // from class: com.ximalaya.ting.android.opensdk.b.a.1
            long cJH = 0;
            long cJI = 0;

            @Override // b.h, b.u
            public void b(b.c cVar, long j) throws IOException {
                super.b(cVar, j);
                if (this.cJI == 0) {
                    this.cJI = a.this.contentLength();
                }
                this.cJH += j;
                if (a.this.cJG != null) {
                    a.this.cJG.f(this.cJH, this.cJI);
                }
            }
        };
    }
}
