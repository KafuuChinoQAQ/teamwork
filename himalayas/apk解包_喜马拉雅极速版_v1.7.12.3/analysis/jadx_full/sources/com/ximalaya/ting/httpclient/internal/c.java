package com.ximalaya.ting.httpclient.internal;

import b.d;
import b.h;
import b.n;
import b.u;
import com.ximalaya.ting.httpclient.f;
import com.ximalaya.ting.httpclient.g;
import com.ximalaya.ting.httpclient.j;
import com.ximalaya.ting.httpclient.k;
import java.io.IOException;
import okhttp3.ab;
import okhttp3.v;

/* JADX INFO: loaded from: classes2.dex */
public class c extends ab {
    private final ab cJE;
    private d cJF;
    private final f dbW;
    private final g dcH;

    public c(ab abVar, f fVar, g gVar) {
        this.cJE = abVar;
        this.dbW = fVar;
        this.dcH = gVar;
    }

    @Override // okhttp3.ab
    public v Jy() {
        return this.cJE.Jy();
    }

    @Override // okhttp3.ab
    public long contentLength() {
        try {
            return this.cJE.contentLength();
        } catch (IOException e) {
            e.printStackTrace();
            return -1L;
        }
    }

    @Override // okhttp3.ab
    public void a(d dVar) {
        try {
            if (this.cJF == null) {
                this.cJF = n.b(new a(dVar));
            }
            this.cJE.a(this.cJF);
            this.cJF.flush();
        } catch (Exception unused) {
        }
    }

    private final class a extends h {
        private long dcS;
        private j dcT;

        public a(u uVar) {
            super(uVar);
        }

        @Override // b.h, b.u
        public void b(b.c cVar, long j) throws IOException {
            super.b(cVar, j);
            this.dcS += j;
            if (c.this.dcH != null) {
                if (this.dcT != null) {
                    k.atz().b(this.dcT);
                }
                this.dcT = new j(c.this.dbW, new Runnable() { // from class: com.ximalaya.ting.httpclient.internal.c.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        c.this.dcH.f(a.this.dcS, c.this.contentLength());
                    }
                });
                k.atz().a(this.dcT);
            }
        }
    }
}
