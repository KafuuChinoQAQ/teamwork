package com.ss.android.socialbase.downloader.impls;

import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class k implements com.ss.android.socialbase.downloader.downloader.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray<com.ss.android.socialbase.downloader.f.c> f3318a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<List<com.ss.android.socialbase.downloader.f.b>> f3319b = new SparseArray<>();

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i, int i2, int i3, int i4) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b(int i, List<com.ss.android.socialbase.downloader.f.b> list) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b(com.ss.android.socialbase.downloader.f.b bVar) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean c() {
        return false;
    }

    public SparseArray<com.ss.android.socialbase.downloader.f.c> FI() {
        return this.f3318a;
    }

    public SparseArray<List<com.ss.android.socialbase.downloader.f.b>> FJ() {
        return this.f3319b;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c gE(int i) {
        com.ss.android.socialbase.downloader.f.c cVarGF = gF(i);
        if (cVarGF != null) {
            cVarGF.a(2);
        }
        return cVarGF;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c gF(int i) {
        com.ss.android.socialbase.downloader.f.c cVar;
        synchronized (this.f3318a) {
            try {
                cVar = this.f3318a.get(i);
            } catch (Exception e) {
                e.printStackTrace();
                cVar = null;
            }
        }
        return cVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.c> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.f3318a) {
            if (this.f3318a.size() == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.f3318a.size(); i++) {
                com.ss.android.socialbase.downloader.f.c cVar = this.f3318a.get(this.f3318a.keyAt(i));
                if (cVar != null && !TextUtils.isEmpty(cVar.EH()) && cVar.EH().equals(str) && com.ss.android.socialbase.downloader.a.f.gD(cVar.q())) {
                    arrayList.add(cVar);
                }
            }
            return arrayList;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.c> ea(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.f3318a) {
            if (this.f3318a.size() == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.f3318a.size(); i++) {
                com.ss.android.socialbase.downloader.f.c cVar = this.f3318a.get(this.f3318a.keyAt(i));
                if (cVar != null && !TextUtils.isEmpty(cVar.EH()) && cVar.EH().equals(str) && cVar.q() == -3) {
                    arrayList.add(cVar);
                }
            }
            return arrayList;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.c> eb(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.f3318a) {
            if (this.f3318a.size() == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.f3318a.size(); i++) {
                com.ss.android.socialbase.downloader.f.c cVar = this.f3318a.get(this.f3318a.keyAt(i));
                if (cVar != null && !TextUtils.isEmpty(cVar.EH()) && cVar.EH().equals(str) && com.ss.android.socialbase.downloader.a.f.gC(cVar.q())) {
                    arrayList.add(cVar);
                }
            }
            return arrayList;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.b> gG(int i) {
        return this.f3319b.get(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public synchronized void e(int i) {
        this.f3319b.remove(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public synchronized void a(com.ss.android.socialbase.downloader.f.b bVar) {
        int iL = bVar.l();
        List<com.ss.android.socialbase.downloader.f.b> arrayList = this.f3319b.get(iL);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f3319b.put(iL, arrayList);
        }
        arrayList.add(bVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i, int i2, long j) {
        List<com.ss.android.socialbase.downloader.f.b> listGG = gG(i);
        if (listGG == null) {
            return;
        }
        for (com.ss.android.socialbase.downloader.f.b bVar : listGG) {
            if (bVar != null && bVar.t() == i2) {
                bVar.b(j);
                return;
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i, int i2, int i3, long j) {
        List<com.ss.android.socialbase.downloader.f.b> listGG = gG(i);
        if (listGG == null) {
            return;
        }
        for (com.ss.android.socialbase.downloader.f.b bVar : listGG) {
            if (bVar != null && bVar.t() == i3 && !bVar.g()) {
                if (bVar.h() == null) {
                    return;
                }
                for (com.ss.android.socialbase.downloader.f.b bVar2 : bVar.h()) {
                    if (bVar2 != null && bVar2.t() == i2) {
                        bVar2.b(j);
                        return;
                    }
                }
                return;
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c bh(int i, int i2) {
        com.ss.android.socialbase.downloader.f.c cVarGF = gF(i);
        if (cVarGF != null) {
            cVarGF.b(i2);
        }
        return cVarGF;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean c(com.ss.android.socialbase.downloader.f.c cVar) {
        boolean z = true;
        if (cVar == null) {
            return true;
        }
        synchronized (this.f3318a) {
            if (this.f3318a.get(cVar.g()) == null) {
                z = false;
            }
            this.f3318a.put(cVar.g(), cVar);
        }
        return z;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean gD(int i) {
        synchronized (this.f3318a) {
            this.f3318a.remove(i);
        }
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean gH(int i) {
        gD(i);
        e(i);
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b() {
        synchronized (this.f3318a) {
            this.f3318a.clear();
            this.f3319b.clear();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c a(int i, long j, String str, String str2) {
        com.ss.android.socialbase.downloader.f.c cVarGF = gF(i);
        if (cVarGF != null) {
            cVarGF.c(j);
            cVarGF.b(str);
            if (TextUtils.isEmpty(cVarGF.h()) && !TextUtils.isEmpty(str2)) {
                cVarGF.c(str2);
            }
            cVarGF.a(3);
        }
        return cVarGF;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c i(int i, long j) {
        com.ss.android.socialbase.downloader.f.c cVarGF = gF(i);
        if (cVarGF != null) {
            cVarGF.a(j, false);
            if (cVarGF.q() != -3 && cVarGF.q() != -2 && !com.ss.android.socialbase.downloader.a.f.gD(cVarGF.q()) && cVarGF.q() != -4) {
                cVarGF.a(4);
            }
        }
        return cVarGF;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c j(int i, long j) {
        com.ss.android.socialbase.downloader.f.c cVarGF = gF(i);
        if (cVarGF != null) {
            cVarGF.a(j, false);
            cVarGF.a(-1);
            cVarGF.c(false);
        }
        return cVarGF;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c gI(int i) {
        com.ss.android.socialbase.downloader.f.c cVarGF = gF(i);
        if (cVarGF != null) {
            cVarGF.a(5);
            cVarGF.c(false);
        }
        return cVarGF;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c k(int i, long j) {
        com.ss.android.socialbase.downloader.f.c cVarGF = gF(i);
        if (cVarGF != null) {
            cVarGF.a(j, false);
            cVarGF.a(-3);
            cVarGF.c(false);
            cVarGF.d(false);
        }
        return cVarGF;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c l(int i, long j) {
        com.ss.android.socialbase.downloader.f.c cVarGF = gF(i);
        if (cVarGF != null) {
            cVarGF.a(j, false);
            cVarGF.a(-2);
        }
        return cVarGF;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c gJ(int i) {
        com.ss.android.socialbase.downloader.f.c cVarGF = gF(i);
        if (cVarGF != null) {
            cVarGF.a(1);
        }
        return cVarGF;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c gK(int i) {
        com.ss.android.socialbase.downloader.f.c cVarGF = gF(i);
        if (cVarGF != null) {
            cVarGF.a(-7);
        }
        return cVarGF;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b(com.ss.android.socialbase.downloader.f.c cVar) {
        c(cVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i, List<com.ss.android.socialbase.downloader.f.b> list) {
        if (list == null) {
            return;
        }
        e(i);
        for (com.ss.android.socialbase.downloader.f.b bVar : list) {
            if (bVar != null) {
                a(bVar);
                if (bVar.g()) {
                    Iterator<com.ss.android.socialbase.downloader.f.b> it = bVar.h().iterator();
                    while (it.hasNext()) {
                        a(it.next());
                    }
                }
            }
        }
    }
}
