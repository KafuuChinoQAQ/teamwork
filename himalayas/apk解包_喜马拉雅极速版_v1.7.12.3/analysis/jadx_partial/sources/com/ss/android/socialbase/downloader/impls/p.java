package com.ss.android.socialbase.downloader.impls;

import android.app.Notification;
import com.ss.android.socialbase.downloader.c.ac;
import com.ss.android.socialbase.downloader.c.ag;
import com.ss.android.socialbase.downloader.c.w;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class p implements com.ss.android.socialbase.downloader.downloader.n {
    private final com.ss.android.socialbase.downloader.downloader.k bfD;
    private final com.ss.android.socialbase.downloader.downloader.p bie;
    private final a bih;

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void c() {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean f() {
        return false;
    }

    public p() {
        this(false);
    }

    public p(boolean z) {
        this.bih = com.ss.android.socialbase.downloader.downloader.b.DM();
        this.bfD = com.ss.android.socialbase.downloader.downloader.b.DI();
        if (!z) {
            this.bie = com.ss.android.socialbase.downloader.downloader.b.DJ();
        } else {
            this.bie = com.ss.android.socialbase.downloader.downloader.b.DK();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i) {
        a aVar = this.bih;
        if (aVar != null) {
            aVar.gD(i);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void b(int i) {
        a aVar = this.bih;
        if (aVar != null) {
            aVar.gH(i);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean c(int i) {
        a aVar = this.bih;
        if (aVar != null) {
            return aVar.hD(i);
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void d(int i) {
        a aVar = this.bih;
        if (aVar != null) {
            aVar.gZ(i);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void e(int i) {
        a aVar = this.bih;
        if (aVar != null) {
            aVar.gN(i);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a() {
        a aVar = this.bih;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<com.ss.android.socialbase.downloader.f.c> a(String str) {
        com.ss.android.socialbase.downloader.downloader.k kVar = this.bfD;
        if (kVar == null) {
            return null;
        }
        kVar.a(str);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(List<String> list) {
        a aVar = this.bih;
        if (aVar != null) {
            aVar.a(list);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public long gY(int i) {
        com.ss.android.socialbase.downloader.f.c cVarGF;
        com.ss.android.socialbase.downloader.downloader.k kVar = this.bfD;
        if (kVar == null || (cVarGF = kVar.gF(i)) == null) {
            return 0L;
        }
        int iFr = cVarGF.Fr();
        if (iFr <= 1) {
            return cVarGF.Q();
        }
        List<com.ss.android.socialbase.downloader.f.b> listGG = this.bfD.gG(i);
        if (listGG == null || listGG.size() != iFr) {
            return 0L;
        }
        return com.ss.android.socialbase.downloader.j.d.b(listGG);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public int g(int i) {
        com.ss.android.socialbase.downloader.f.c cVarHz;
        a aVar = this.bih;
        if (aVar == null || (cVarHz = aVar.hz(i)) == null) {
            return 0;
        }
        return cVarHz.q();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean gZ(int i) {
        a aVar = this.bih;
        if (aVar != null) {
            return aVar.a(i);
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public com.ss.android.socialbase.downloader.f.c gJ(int i) {
        a aVar = this.bih;
        if (aVar != null) {
            return aVar.hz(i);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<com.ss.android.socialbase.downloader.f.b> ha(int i) {
        return this.bfD.gG(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public com.ss.android.socialbase.downloader.f.c C(String str, String str2) {
        return gJ(com.ss.android.socialbase.downloader.downloader.b.a(str, str2));
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public int a(String str, String str2) {
        return com.ss.android.socialbase.downloader.downloader.b.a(str, str2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<com.ss.android.socialbase.downloader.f.c> ea(String str) {
        com.ss.android.socialbase.downloader.downloader.k kVar = this.bfD;
        if (kVar != null) {
            return kVar.ea(str);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void k(int i) {
        a aVar = this.bih;
        if (aVar != null) {
            aVar.hB(i);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void l(int i) {
        a aVar = this.bih;
        if (aVar != null) {
            aVar.gT(i);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i, int i2, ac acVar, com.ss.android.socialbase.downloader.a.h hVar, boolean z) {
        a aVar = this.bih;
        if (aVar != null) {
            aVar.b(i, i2, acVar, hVar, z);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void b(int i, int i2, ac acVar, com.ss.android.socialbase.downloader.a.h hVar, boolean z) {
        a aVar = this.bih;
        if (aVar != null) {
            aVar.a(i, i2, acVar, hVar, z);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean c(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar == null) {
            return false;
        }
        boolean zE = com.ss.android.socialbase.downloader.j.d.e(cVar.q(), cVar.k(), cVar.h());
        if (zE) {
            k(cVar.g());
        }
        return zE;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i, Notification notification) {
        com.ss.android.socialbase.downloader.downloader.p pVar = this.bie;
        if (pVar != null) {
            pVar.a(i, notification);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(boolean z, boolean z2) {
        com.ss.android.socialbase.downloader.downloader.p pVar = this.bie;
        if (pVar != null) {
            pVar.a(z2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean b() {
        return com.ss.android.socialbase.downloader.downloader.b.y();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<com.ss.android.socialbase.downloader.f.c> eb(String str) {
        com.ss.android.socialbase.downloader.downloader.k kVar = this.bfD;
        if (kVar != null) {
            return kVar.eb(str);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<com.ss.android.socialbase.downloader.f.c> ec(String str) {
        a aVar = this.bih;
        if (aVar != null) {
            return aVar.a(str);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(com.ss.android.socialbase.downloader.f.d dVar) {
        com.ss.android.socialbase.downloader.downloader.p pVar = this.bie;
        if (pVar != null) {
            pVar.b(dVar);
        } else if (dVar != null) {
            com.ss.android.socialbase.downloader.g.a.a(dVar.Fu(), dVar.Ed(), new com.ss.android.socialbase.downloader.d.a(1003, "downloadServiceHandler is null"), dVar.Ed() != null ? dVar.Ed().q() : 0);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void b(com.ss.android.socialbase.downloader.f.d dVar) {
        com.ss.android.socialbase.downloader.downloader.p pVar = this.bie;
        if (pVar != null) {
            pVar.c(dVar);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean hj(int i) {
        a aVar = this.bih;
        if (aVar != null) {
            return aVar.hb(i);
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void gQ(int i) {
        com.ss.android.socialbase.downloader.e.a.a(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean d() {
        return this.bfD.c();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void b(com.ss.android.socialbase.downloader.f.c cVar) {
        this.bfD.b(cVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i, List<com.ss.android.socialbase.downloader.f.b> list) {
        this.bfD.a(i, list);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i, boolean z) {
        com.ss.android.socialbase.downloader.downloader.c.DR().a(i, z);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public int hc(int i) {
        return com.ss.android.socialbase.downloader.downloader.c.DR().a(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(com.ss.android.socialbase.downloader.f.b bVar) {
        this.bfD.a(bVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean t(com.ss.android.socialbase.downloader.f.c cVar) {
        return this.bfD.c(cVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean hd(int i) {
        return this.bfD.gD(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void he(int i) {
        this.bfD.e(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i, int i2, long j) {
        this.bfD.a(i, i2, j);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i, int i2, int i3, long j) {
        this.bfD.a(i, i2, i3, j);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i, int i2, int i3, int i4) {
        this.bfD.a(i, i2, i3, i4);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean hf(int i) {
        return this.bfD.gH(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void e() {
        this.bfD.b();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void b(int i, List<com.ss.android.socialbase.downloader.f.b> list) {
        this.bfD.b(i, list);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(com.ss.android.socialbase.downloader.c.k kVar) {
        com.ss.android.socialbase.downloader.downloader.b.a(kVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i, int i2) {
        if (com.ss.android.socialbase.downloader.downloader.b.d() != null) {
            for (com.ss.android.socialbase.downloader.c.k kVar : com.ss.android.socialbase.downloader.downloader.b.d()) {
                if (kVar != null) {
                    kVar.a(i2, i);
                }
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public ag hk(int i) {
        a aVar = this.bih;
        if (aVar != null) {
            return aVar.gO(i);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public com.ss.android.socialbase.downloader.c.c hl(int i) {
        a aVar = this.bih;
        if (aVar != null) {
            return aVar.hA(i);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i, ag agVar) {
        a aVar = this.bih;
        if (aVar != null) {
            aVar.a(i, agVar);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public w hm(int i) {
        a aVar = this.bih;
        if (aVar != null) {
            return aVar.gX(i);
        }
        return null;
    }
}
