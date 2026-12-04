package com.ss.android.socialbase.downloader.impls;

import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d implements com.ss.android.socialbase.downloader.downloader.k {
    private com.ss.android.socialbase.downloader.i.f bhO;
    private com.ss.android.socialbase.downloader.i.f.a bhN = new com.ss.android.socialbase.downloader.i.f.a() { // from class: com.ss.android.socialbase.downloader.impls.d.1
        @Override // com.ss.android.socialbase.downloader.i.f.a
        public void a(Message message) {
            if (message.what == 1) {
                com.ss.android.socialbase.downloader.downloader.b.DE().execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.d.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            d.this.g();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }
        }
    };
    private final k bhM = new k();
    private final com.ss.android.socialbase.downloader.b.c bfr = new com.ss.android.socialbase.downloader.b.c();
    private volatile boolean c = false;

    public d() {
        this.bhO = null;
        this.bhO = new com.ss.android.socialbase.downloader.i.f(Looper.getMainLooper(), this.bhN);
        e();
    }

    public k FG() {
        return this.bhM;
    }

    public com.ss.android.socialbase.downloader.b.c FH() {
        return this.bfr;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c gE(int i) {
        com.ss.android.socialbase.downloader.f.c cVarGE = this.bhM.gE(i);
        h(cVarGE);
        return cVarGE;
    }

    public void e() {
        com.ss.android.socialbase.downloader.downloader.b.a(com.ss.android.socialbase.downloader.a.d.SYNC_START);
        this.bfr.a(this.bhM.FI(), this.bhM.FJ(), new com.ss.android.socialbase.downloader.b.b() { // from class: com.ss.android.socialbase.downloader.impls.d.2
            @Override // com.ss.android.socialbase.downloader.b.b
            public void a() {
                d.this.c = true;
                d.this.f();
                com.ss.android.socialbase.downloader.downloader.b.a(com.ss.android.socialbase.downloader.a.d.SYNC_SUCCESS);
            }
        });
    }

    public void f() {
        if (Build.VERSION.SDK_INT >= 23) {
            this.bhO.sendMessageDelayed(this.bhO.obtainMessage(1), 1000L);
        } else {
            this.bhO.sendMessageDelayed(this.bhO.obtainMessage(1), 5000L);
        }
    }

    public void g() {
        com.ss.android.socialbase.downloader.downloader.m mVarDH;
        List<String> listA;
        SparseArray<com.ss.android.socialbase.downloader.f.c> sparseArrayFI;
        com.ss.android.socialbase.downloader.f.c cVar;
        if (!this.c || (mVarDH = com.ss.android.socialbase.downloader.downloader.b.DH()) == null || (listA = mVarDH.a()) == null || listA.isEmpty() || (sparseArrayFI = this.bhM.FI()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        synchronized (sparseArrayFI) {
            for (int i = 0; i < sparseArrayFI.size(); i++) {
                int iKeyAt = sparseArrayFI.keyAt(i);
                if (iKeyAt != 0 && (cVar = sparseArrayFI.get(iKeyAt)) != null && listA.contains(cVar.EH()) && cVar.w() != -2) {
                    arrayList.add(cVar);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        mVarDH.a(arrayList);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c gF(int i) {
        return this.bhM.gF(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.c> a(String str) {
        return this.bhM.a(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.c> ea(String str) {
        return this.bhM.ea(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.c> eb(String str) {
        return this.bhM.eb(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.b> gG(int i) {
        return this.bhM.gG(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void e(int i) {
        this.bhM.e(i);
        if (com.ss.android.socialbase.downloader.j.d.c()) {
            com.ss.android.socialbase.downloader.downloader.n nVarCA = l.cA(true);
            if (nVarCA != null) {
                nVarCA.he(i);
                return;
            } else {
                this.bfr.e(i);
                return;
            }
        }
        this.bfr.e(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(com.ss.android.socialbase.downloader.f.b bVar) {
        this.bhM.a(bVar);
        if (com.ss.android.socialbase.downloader.j.d.c()) {
            com.ss.android.socialbase.downloader.downloader.n nVarCA = l.cA(true);
            if (nVarCA != null) {
                nVarCA.a(bVar);
                return;
            } else {
                this.bfr.a(bVar);
                return;
            }
        }
        this.bfr.a(bVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b(com.ss.android.socialbase.downloader.f.b bVar) {
        if (com.ss.android.socialbase.downloader.j.d.c()) {
            com.ss.android.socialbase.downloader.downloader.n nVarCA = l.cA(true);
            if (nVarCA != null) {
                nVarCA.a(bVar);
                return;
            } else {
                this.bfr.a(bVar);
                return;
            }
        }
        this.bfr.a(bVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i, int i2, long j) {
        this.bhM.a(i, i2, j);
        if (com.ss.android.socialbase.downloader.j.d.c()) {
            com.ss.android.socialbase.downloader.downloader.n nVarCA = l.cA(true);
            if (nVarCA != null) {
                nVarCA.a(i, i2, j);
                return;
            } else {
                this.bfr.a(i, i2, j);
                return;
            }
        }
        this.bfr.a(i, i2, j);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i, int i2, int i3, long j) {
        if (com.ss.android.socialbase.downloader.j.d.c()) {
            com.ss.android.socialbase.downloader.downloader.n nVarCA = l.cA(true);
            if (nVarCA != null) {
                nVarCA.a(i, i2, i3, j);
                return;
            } else {
                this.bfr.a(i, i2, i3, j);
                return;
            }
        }
        this.bfr.a(i, i2, i3, j);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i, int i2, int i3, int i4) {
        if (com.ss.android.socialbase.downloader.j.d.c()) {
            com.ss.android.socialbase.downloader.downloader.n nVarCA = l.cA(true);
            if (nVarCA != null) {
                nVarCA.a(i, i2, i3, i4);
                return;
            } else {
                this.bfr.a(i, i2, i3, i4);
                return;
            }
        }
        this.bfr.a(i, i2, i3, i4);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c bh(int i, int i2) {
        com.ss.android.socialbase.downloader.f.c cVarBh = this.bhM.bh(i, i2);
        h(cVarBh);
        return cVarBh;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean c(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar == null) {
            return false;
        }
        boolean zC = this.bhM.c(cVar);
        h(cVar);
        return zC;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean gD(int i) {
        com.ss.android.socialbase.downloader.downloader.n nVarCA;
        try {
            if (com.ss.android.socialbase.downloader.j.d.c() && (nVarCA = l.cA(true)) != null) {
                nVarCA.hd(i);
            } else {
                this.bfr.gD(i);
            }
        } catch (SQLiteException e) {
            e.printStackTrace();
        }
        return this.bhM.gD(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean gH(int i) {
        com.ss.android.socialbase.downloader.downloader.n nVarCA;
        if (com.ss.android.socialbase.downloader.j.d.c() && (nVarCA = l.cA(true)) != null) {
            nVarCA.hf(i);
        } else {
            this.bfr.gH(i);
        }
        return this.bhM.gH(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b() {
        try {
            this.bhM.b();
        } catch (SQLiteException e) {
            e.printStackTrace();
        }
        if (com.ss.android.socialbase.downloader.j.d.c()) {
            com.ss.android.socialbase.downloader.downloader.n nVarCA = l.cA(true);
            if (nVarCA != null) {
                nVarCA.e();
                return;
            } else {
                this.bfr.b();
                return;
            }
        }
        this.bfr.b();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c a(int i, long j, String str, String str2) {
        com.ss.android.socialbase.downloader.f.c cVarA = this.bhM.a(i, j, str, str2);
        h(cVarA);
        return cVarA;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c i(int i, long j) {
        com.ss.android.socialbase.downloader.f.c cVarI = this.bhM.i(i, j);
        a(cVarI, false);
        return cVarI;
    }

    private void h(com.ss.android.socialbase.downloader.f.c cVar) {
        a(cVar, true);
    }

    private void a(com.ss.android.socialbase.downloader.f.c cVar, boolean z) {
        if (cVar == null) {
            return;
        }
        if (!com.ss.android.socialbase.downloader.j.d.c()) {
            this.bfr.c(cVar);
            return;
        }
        if (z) {
            com.ss.android.socialbase.downloader.downloader.n nVarCA = l.cA(true);
            if (nVarCA != null) {
                nVarCA.t(cVar);
            } else {
                this.bfr.c(cVar);
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c j(int i, long j) {
        com.ss.android.socialbase.downloader.f.c cVarJ = this.bhM.j(i, j);
        b(i, null);
        return cVarJ;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c gI(int i) {
        com.ss.android.socialbase.downloader.f.c cVarGI = this.bhM.gI(i);
        h(cVarGI);
        return cVarGI;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c k(int i, long j) {
        com.ss.android.socialbase.downloader.f.c cVarK = this.bhM.k(i, j);
        b(i, null);
        return cVarK;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c l(int i, long j) {
        com.ss.android.socialbase.downloader.f.c cVarL = this.bhM.l(i, j);
        b(i, null);
        return cVarL;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c gJ(int i) {
        com.ss.android.socialbase.downloader.f.c cVarGJ = this.bhM.gJ(i);
        h(cVarGJ);
        return cVarGJ;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c gK(int i) {
        com.ss.android.socialbase.downloader.f.c cVarGK = this.bhM.gK(i);
        h(cVarGK);
        return cVarGK;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean c() {
        return this.c;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar == null) {
            return;
        }
        this.bhM.c(cVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i, List<com.ss.android.socialbase.downloader.f.b> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        this.bhM.a(i, list);
        if (com.ss.android.socialbase.downloader.j.d.d()) {
            this.bfr.b(i, list);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b(int i, List<com.ss.android.socialbase.downloader.f.b> list) {
        try {
            c(this.bhM.gF(i));
            if (list == null) {
                list = this.bhM.gG(i);
            }
            if (com.ss.android.socialbase.downloader.j.d.c()) {
                com.ss.android.socialbase.downloader.downloader.n nVarCA = l.cA(true);
                if (nVarCA != null) {
                    nVarCA.b(i, list);
                    return;
                } else {
                    this.bfr.b(i, list);
                    return;
                }
            }
            this.bfr.b(i, list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
