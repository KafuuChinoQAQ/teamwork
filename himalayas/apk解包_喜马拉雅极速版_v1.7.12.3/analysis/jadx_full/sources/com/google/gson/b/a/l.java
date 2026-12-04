package com.google.gson.b.a;

import com.google.gson.Gson;
import com.google.gson.r;
import com.google.gson.s;
import com.google.gson.v;
import com.google.gson.w;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class l<T> extends v<T> {
    private v<T> aQx;
    final Gson aSf;
    private final s<T> aSs;
    private final com.google.gson.j<T> aSt;
    private final com.google.gson.c.a<T> aSu;
    private final w aSv;
    private final l<T>.a aSw = new a();

    public l(s<T> sVar, com.google.gson.j<T> jVar, Gson gson, com.google.gson.c.a<T> aVar, w wVar) {
        this.aSs = sVar;
        this.aSt = jVar;
        this.aSf = gson;
        this.aSu = aVar;
        this.aSv = wVar;
    }

    @Override // com.google.gson.v
    public T b(com.google.gson.d.a aVar) throws IOException {
        if (this.aSt == null) {
            return zo().b(aVar);
        }
        com.google.gson.k kVarH = com.google.gson.b.l.h(aVar);
        if (kVarH.zb()) {
            return null;
        }
        return this.aSt.a(kVarH, this.aSu.getType(), this.aSw);
    }

    @Override // com.google.gson.v
    public void a(com.google.gson.d.c cVar, T t) throws IOException {
        s<T> sVar = this.aSs;
        if (sVar == null) {
            zo().a(cVar, t);
        } else if (t == null) {
            cVar.zH();
        } else {
            com.google.gson.b.l.a(sVar.a(t, this.aSu.getType(), this.aSw), cVar);
        }
    }

    private v<T> zo() {
        v<T> vVar = this.aQx;
        if (vVar != null) {
            return vVar;
        }
        v<T> delegateAdapter = this.aSf.getDelegateAdapter(this.aSv, this.aSu);
        this.aQx = delegateAdapter;
        return delegateAdapter;
    }

    private final class a implements com.google.gson.i, r {
        private a() {
        }
    }
}
