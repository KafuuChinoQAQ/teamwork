package com.ss.android.socialbase.downloader.impls;

import android.app.Notification;
import android.os.IBinder;
import android.os.RemoteException;
import com.ss.android.socialbase.downloader.c.ac;
import com.ss.android.socialbase.downloader.c.ag;
import com.ss.android.socialbase.downloader.c.w;
import com.ss.android.socialbase.downloader.downloader.IndependentProcessDownloadService;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class o implements com.ss.android.socialbase.downloader.downloader.n, com.ss.android.socialbase.downloader.downloader.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3321a = "o";
    private volatile com.ss.android.socialbase.downloader.downloader.j bic;
    private com.ss.android.socialbase.downloader.downloader.n bif = new p();
    private com.ss.android.socialbase.downloader.downloader.p<IndependentProcessDownloadService> bie = com.ss.android.socialbase.downloader.downloader.b.DK();

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void b(com.ss.android.socialbase.downloader.f.c cVar) {
    }

    public o() {
        this.bie.a(this);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i) {
        if (this.bic == null) {
            return;
        }
        try {
            this.bic.a(i);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void b(int i) {
        if (this.bic == null) {
            this.bif.b(i);
            return;
        }
        try {
            this.bic.b(i);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean c(int i) {
        if (this.bic == null) {
            return false;
        }
        try {
            return this.bic.c(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void d(int i) {
        if (this.bic == null) {
            return;
        }
        try {
            this.bic.d(i);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void e(int i) {
        if (this.bic == null) {
            return;
        }
        try {
            this.bic.e(i);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a() {
        if (this.bic == null) {
            return;
        }
        try {
            this.bic.a();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public long gY(int i) {
        if (this.bic == null) {
            return 0L;
        }
        try {
            return this.bic.gY(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public int g(int i) {
        if (this.bic == null) {
            return 0;
        }
        try {
            return this.bic.g(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean gZ(int i) {
        if (this.bic == null) {
            return false;
        }
        try {
            return this.bic.gZ(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public com.ss.android.socialbase.downloader.f.c gJ(int i) {
        if (this.bic == null) {
            return this.bif.gJ(i);
        }
        try {
            return this.bic.gJ(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<com.ss.android.socialbase.downloader.f.b> ha(int i) {
        if (this.bic == null) {
            return this.bif.ha(i);
        }
        try {
            return this.bic.ha(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public int a(String str, String str2) {
        return com.ss.android.socialbase.downloader.downloader.b.a(str, str2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public com.ss.android.socialbase.downloader.f.c C(String str, String str2) {
        return gJ(a(str, str2));
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<com.ss.android.socialbase.downloader.f.c> a(String str) {
        if (this.bic == null) {
            return this.bif.a(str);
        }
        try {
            return this.bic.a(str);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<com.ss.android.socialbase.downloader.f.c> ea(String str) {
        if (this.bic == null) {
            return this.bif.ea(str);
        }
        try {
            return this.bic.ea(str);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(List<String> list) {
        if (this.bic == null) {
            this.bif.a(list);
            return;
        }
        try {
            this.bic.a(list);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void k(int i) {
        if (this.bic == null) {
            this.bif.k(i);
            return;
        }
        try {
            this.bic.k(i);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void l(int i) {
        if (this.bic == null) {
            this.bif.l(i);
            return;
        }
        try {
            this.bic.l(i);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i, int i2, ac acVar, com.ss.android.socialbase.downloader.a.h hVar, boolean z) {
        if (this.bic == null) {
            return;
        }
        try {
            this.bic.b(i, i2, com.ss.android.socialbase.downloader.j.e.a(acVar, hVar != com.ss.android.socialbase.downloader.a.h.SUB), hVar.ordinal(), z);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void b(int i, int i2, ac acVar, com.ss.android.socialbase.downloader.a.h hVar, boolean z) {
        if (this.bic == null) {
            return;
        }
        try {
            this.bic.a(i, i2, com.ss.android.socialbase.downloader.j.e.a(acVar, hVar != com.ss.android.socialbase.downloader.a.h.SUB), hVar.ordinal(), z);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean c(com.ss.android.socialbase.downloader.f.c cVar) {
        if (this.bic == null) {
            return this.bif.c(cVar);
        }
        try {
            this.bic.c(cVar);
            return false;
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i, Notification notification) {
        if (this.bic == null) {
            this.bif.a(i, notification);
            return;
        }
        try {
            this.bic.a(i, notification);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(boolean z, boolean z2) {
        if (this.bic == null) {
            this.bif.a(z, z2);
            return;
        }
        try {
            this.bic.a(z2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean b() {
        return com.ss.android.socialbase.downloader.downloader.b.y();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<com.ss.android.socialbase.downloader.f.c> eb(String str) {
        if (this.bic == null) {
            return this.bif.eb(str);
        }
        try {
            return this.bic.ec(str);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<com.ss.android.socialbase.downloader.f.c> ec(String str) {
        if (this.bic == null) {
            return null;
        }
        try {
            return this.bic.eb(str);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(com.ss.android.socialbase.downloader.f.d dVar) {
        com.ss.android.socialbase.downloader.downloader.p<IndependentProcessDownloadService> pVar;
        if (dVar == null || (pVar = this.bie) == null) {
            return;
        }
        pVar.b(dVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void b(com.ss.android.socialbase.downloader.f.d dVar) {
        com.ss.android.socialbase.downloader.downloader.p<IndependentProcessDownloadService> pVar;
        if (dVar == null || (pVar = this.bie) == null) {
            return;
        }
        pVar.c(dVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean hj(int i) {
        if (this.bic == null) {
            return false;
        }
        try {
            return this.bic.hb(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void gQ(int i) {
        com.ss.android.socialbase.downloader.downloader.p<IndependentProcessDownloadService> pVar = this.bie;
        if (pVar != null) {
            pVar.a(i);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void c() {
        com.ss.android.socialbase.downloader.downloader.p<IndependentProcessDownloadService> pVar = this.bie;
        if (pVar != null) {
            pVar.c();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean d() {
        if (this.bic == null) {
            return this.bif.d();
        }
        try {
            return this.bic.c();
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i, List<com.ss.android.socialbase.downloader.f.b> list) {
        if (this.bic == null) {
            return;
        }
        try {
            this.bic.b(i, list);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i, boolean z) {
        if (this.bic == null) {
            return;
        }
        try {
            this.bic.a(i, z);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public int hc(int i) {
        if (this.bic == null) {
            return com.ss.android.socialbase.downloader.downloader.c.DR().b(i);
        }
        try {
            return this.bic.hc(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(com.ss.android.socialbase.downloader.f.b bVar) {
        if (this.bic == null) {
            this.bif.a(bVar);
            return;
        }
        try {
            this.bic.a(bVar);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean t(com.ss.android.socialbase.downloader.f.c cVar) {
        if (this.bic == null) {
            return this.bif.t(cVar);
        }
        try {
            return this.bic.d(cVar);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean hd(int i) {
        if (this.bic == null) {
            return this.bif.hd(i);
        }
        try {
            return this.bic.hd(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void he(int i) {
        if (this.bic == null) {
            this.bif.he(i);
            return;
        }
        try {
            this.bic.he(i);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i, int i2, long j) {
        if (this.bic == null) {
            this.bif.a(i, i2, j);
            return;
        }
        try {
            this.bic.a(i, i2, j);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i, int i2, int i3, long j) {
        if (this.bic == null) {
            this.bif.a(i, i2, i3, j);
            return;
        }
        try {
            this.bic.a(i, i2, i3, j);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i, int i2, int i3, int i4) {
        if (this.bic == null) {
            this.bif.a(i, i2, i3, i4);
            return;
        }
        try {
            this.bic.a(i, i2, i3, i4);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean hf(int i) {
        if (this.bic == null) {
            return this.bif.hf(i);
        }
        try {
            return this.bic.hf(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void e() {
        if (this.bic == null) {
            this.bif.e();
            return;
        }
        try {
            this.bic.d();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void b(int i, List<com.ss.android.socialbase.downloader.f.b> list) {
        if (this.bic == null) {
            this.bif.b(i, list);
            return;
        }
        try {
            this.bic.a(i, list);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean f() {
        return this.bic != null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(com.ss.android.socialbase.downloader.c.k kVar) {
        if (this.bic != null) {
            try {
                this.bic.a(com.ss.android.socialbase.downloader.j.e.b(kVar));
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i, int i2) {
        if (this.bic != null) {
            try {
                this.bic.a(i, i2);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public ag hk(int i) {
        if (this.bic == null) {
            return null;
        }
        try {
            return com.ss.android.socialbase.downloader.j.e.a(this.bic.hg(i));
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public com.ss.android.socialbase.downloader.c.c hl(int i) {
        if (this.bic == null) {
            return null;
        }
        try {
            return com.ss.android.socialbase.downloader.j.e.a(this.bic.hh(i));
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i, ag agVar) {
        if (this.bic != null) {
            try {
                this.bic.a(i, com.ss.android.socialbase.downloader.j.e.c(agVar));
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public w hm(int i) {
        if (this.bic == null) {
            return null;
        }
        try {
            return com.ss.android.socialbase.downloader.j.e.a(this.bic.hi(i));
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.o
    public void u(IBinder iBinder) {
        this.bic = com.ss.android.socialbase.downloader.downloader.j.a.t(iBinder);
        if (com.ss.android.socialbase.downloader.j.d.b()) {
            a(new com.ss.android.socialbase.downloader.c.k() { // from class: com.ss.android.socialbase.downloader.impls.o.1
                @Override // com.ss.android.socialbase.downloader.c.k
                public void a(int i, int i2) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            com.ss.android.socialbase.downloader.downloader.f.bq(com.ss.android.socialbase.downloader.downloader.b.DQ()).b(i);
                        }
                    } else {
                        com.ss.android.socialbase.downloader.downloader.f.bq(com.ss.android.socialbase.downloader.downloader.b.DQ()).a(i);
                        List<com.ss.android.socialbase.downloader.f.b> listHa = l.cA(false).ha(i);
                        if (listHa != null) {
                            l.cA(true).a(i, com.ss.android.socialbase.downloader.j.d.a(listHa));
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.o
    public void g() {
        this.bic = null;
    }
}
