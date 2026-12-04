package com.ss.android.socialbase.downloader.downloader;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.ss.android.socialbase.downloader.c.ac;
import com.ss.android.socialbase.downloader.c.ag;
import com.ss.android.socialbase.downloader.c.w;
import com.ss.android.socialbase.downloader.impls.DownloadHandleService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static volatile c bfX;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile SparseArray<Boolean> f3281b = new SparseArray<>();
    private Handler c = new Handler(Looper.getMainLooper());
    private volatile List<com.ss.android.socialbase.downloader.c.b> d = new ArrayList();

    public static c DR() {
        if (bfX == null) {
            synchronized (c.class) {
                bfX = new c();
            }
        }
        return bfX;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void b() {
        synchronized (this.d) {
            for (com.ss.android.socialbase.downloader.c.b bVar : this.d) {
                if (bVar != null) {
                    bVar.a();
                }
            }
        }
    }

    public void a(int i, boolean z) {
        u(i, z);
        if (!com.ss.android.socialbase.downloader.j.d.d() && com.ss.android.socialbase.downloader.impls.l.cA(true).f()) {
            com.ss.android.socialbase.downloader.impls.l.cA(true).a(i, z);
        }
        if (b.b() || com.ss.android.socialbase.downloader.j.d.d() || com.ss.android.socialbase.downloader.j.d.b()) {
            return;
        }
        try {
            Intent intent = new Intent(b.DQ(), (Class<?>) DownloadHandleService.class);
            intent.setAction("com.ss.android.downloader.action.PROCESS_NOTIFY");
            intent.putExtra("extra_download_id", i);
            b.DQ().startService(intent);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public synchronized void u(int i, boolean z) {
        this.f3281b.put(i, z ? Boolean.TRUE : Boolean.FALSE);
    }

    public int a(int i) {
        if (!com.ss.android.socialbase.downloader.j.d.d() && com.ss.android.socialbase.downloader.impls.l.cA(true).f()) {
            return com.ss.android.socialbase.downloader.impls.l.cA(true).hc(i);
        }
        return b(i);
    }

    public synchronized int b(int i) {
        if (this.f3281b.get(i) == null) {
            return -1;
        }
        return this.f3281b.get(i).booleanValue() ? 1 : 0;
    }

    public n gM(int i) {
        return com.ss.android.socialbase.downloader.impls.l.cA(a(i) == 1 && !com.ss.android.socialbase.downloader.j.d.d());
    }

    private n d(com.ss.android.socialbase.downloader.f.d dVar) {
        com.ss.android.socialbase.downloader.f.c cVarEd;
        List<com.ss.android.socialbase.downloader.f.b> listHa;
        if (dVar == null || (cVarEd = dVar.Ed()) == null) {
            return null;
        }
        boolean zEx = cVarEd.Ex();
        if (com.ss.android.socialbase.downloader.j.d.d() || !com.ss.android.socialbase.downloader.j.d.b()) {
            zEx = true;
        }
        int iA = a(cVarEd.g());
        if (iA >= 0 && iA != zEx) {
            try {
                if (iA == 1) {
                    if (com.ss.android.socialbase.downloader.j.d.b()) {
                        com.ss.android.socialbase.downloader.impls.l.cA(true).a(cVarEd.g());
                        com.ss.android.socialbase.downloader.f.c cVarGJ = com.ss.android.socialbase.downloader.impls.l.cA(true).gJ(cVarEd.g());
                        if (cVarGJ != null) {
                            com.ss.android.socialbase.downloader.impls.l.cA(false).b(cVarGJ);
                        }
                        if (cVarGJ.Fr() > 1 && (listHa = com.ss.android.socialbase.downloader.impls.l.cA(true).ha(cVarEd.g())) != null) {
                            com.ss.android.socialbase.downloader.impls.l.cA(false).a(cVarEd.g(), com.ss.android.socialbase.downloader.j.d.a(listHa));
                        }
                    }
                } else if (com.ss.android.socialbase.downloader.j.d.b()) {
                    com.ss.android.socialbase.downloader.impls.l.cA(false).a(cVarEd.g());
                    List<com.ss.android.socialbase.downloader.f.b> listHa2 = com.ss.android.socialbase.downloader.impls.l.cA(false).ha(cVarEd.g());
                    if (listHa2 != null) {
                        com.ss.android.socialbase.downloader.impls.l.cA(true).a(cVarEd.g(), com.ss.android.socialbase.downloader.j.d.a(listHa2));
                    }
                } else {
                    dVar.a(true);
                    com.ss.android.socialbase.downloader.impls.l.cA(true).a(1, cVarEd.g());
                }
            } catch (Throwable unused) {
            }
        }
        a(cVarEd.g(), zEx);
        return com.ss.android.socialbase.downloader.impls.l.cA(zEx);
    }

    public void d(int i) {
        n nVarGM = gM(i);
        if (nVarGM == null) {
            return;
        }
        nVarGM.a(i);
    }

    public void e(int i) {
        if (com.ss.android.socialbase.downloader.j.d.b()) {
            n nVarCA = com.ss.android.socialbase.downloader.impls.l.cA(false);
            if (nVarCA != null) {
                nVarCA.b(i);
            }
            n nVarCA2 = com.ss.android.socialbase.downloader.impls.l.cA(true);
            if (nVarCA2 != null) {
                nVarCA2.b(i);
                return;
            }
            return;
        }
        n nVarGM = gM(i);
        if (nVarGM != null) {
            nVarGM.b(i);
        }
        com.ss.android.socialbase.downloader.impls.l.cA(true).a(2, i);
    }

    public boolean gD(int i) {
        n nVarGM = gM(i);
        if (nVarGM == null) {
            return false;
        }
        return nVarGM.c(i);
    }

    public void g(int i) {
        n nVarGM = gM(i);
        if (nVarGM == null) {
            return;
        }
        nVarGM.d(i);
    }

    public void h(int i) {
        n nVarGM = gM(i);
        if (nVarGM == null) {
            return;
        }
        nVarGM.e(i);
    }

    public void c() {
        n nVarCA = com.ss.android.socialbase.downloader.impls.l.cA(false);
        if (nVarCA != null) {
            nVarCA.a();
        }
        n nVarCA2 = com.ss.android.socialbase.downloader.impls.l.cA(true);
        if (nVarCA2 != null) {
            nVarCA2.a();
        }
    }

    public boolean gN(int i) {
        n nVarGM = gM(i);
        if (nVarGM == null) {
            return false;
        }
        return nVarGM.gZ(i);
    }

    public com.ss.android.socialbase.downloader.f.c gK(int i) {
        n nVarGM = gM(i);
        if (nVarGM == null) {
            return null;
        }
        return nVarGM.gJ(i);
    }

    public int a(String str, String str2) {
        return b.a(str, str2);
    }

    public com.ss.android.socialbase.downloader.f.c C(String str, String str2) {
        int iA = a(str, str2);
        n nVarGM = gM(iA);
        if (nVarGM == null) {
            return null;
        }
        return nVarGM.gJ(iA);
    }

    public ag gO(int i) {
        n nVarGM = gM(i);
        if (nVarGM == null) {
            return null;
        }
        return nVarGM.hk(i);
    }

    public com.ss.android.socialbase.downloader.c.c gP(int i) {
        n nVarGM = gM(i);
        if (nVarGM == null) {
            return null;
        }
        return nVarGM.hl(i);
    }

    private List<com.ss.android.socialbase.downloader.f.c> a(List<com.ss.android.socialbase.downloader.f.c> list, List<com.ss.android.socialbase.downloader.f.c> list2, SparseArray<com.ss.android.socialbase.downloader.f.c> sparseArray) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (com.ss.android.socialbase.downloader.f.c cVar : list) {
                if (cVar != null && sparseArray.get(cVar.g()) == null) {
                    sparseArray.put(cVar.g(), cVar);
                }
            }
        }
        if (list2 != null) {
            for (com.ss.android.socialbase.downloader.f.c cVar2 : list2) {
                if (cVar2 != null && sparseArray.get(cVar2.g()) == null) {
                    sparseArray.put(cVar2.g(), cVar2);
                }
            }
        }
        for (int i = 0; i < sparseArray.size(); i++) {
            arrayList.add(sparseArray.get(sparseArray.keyAt(i)));
        }
        return arrayList;
    }

    public List<com.ss.android.socialbase.downloader.f.c> a(String str) {
        SparseArray<com.ss.android.socialbase.downloader.f.c> sparseArray = new SparseArray<>();
        n nVarCA = com.ss.android.socialbase.downloader.impls.l.cA(false);
        List<com.ss.android.socialbase.downloader.f.c> listEa = nVarCA != null ? nVarCA.ea(str) : null;
        n nVarCA2 = com.ss.android.socialbase.downloader.impls.l.cA(true);
        return a(listEa, nVarCA2 != null ? nVarCA2.ea(str) : null, sparseArray);
    }

    public void a(List<String> list) {
        n nVarCA = com.ss.android.socialbase.downloader.impls.l.cA(false);
        if (nVarCA != null) {
            nVarCA.a(list);
        }
        n nVarCA2 = com.ss.android.socialbase.downloader.impls.l.cA(true);
        if (nVarCA2 != null) {
            nVarCA2.a(list);
        }
    }

    public void gQ(int i) {
        n nVarGM = gM(i);
        if (nVarGM == null) {
            return;
        }
        nVarGM.k(i);
    }

    public void gR(int i) {
        n nVarGM = gM(i);
        if (nVarGM == null) {
            return;
        }
        nVarGM.l(i);
    }

    public void a(int i, ac acVar, com.ss.android.socialbase.downloader.a.h hVar, boolean z) {
        n nVarGM = gM(i);
        if (nVarGM == null) {
            return;
        }
        nVarGM.b(i, acVar == null ? 0 : acVar.hashCode(), acVar, hVar, z);
    }

    public void b(int i, ac acVar, com.ss.android.socialbase.downloader.a.h hVar, boolean z) {
        n nVarGM = gM(i);
        if (nVarGM == null) {
            return;
        }
        nVarGM.a(i, acVar.hashCode(), acVar, hVar, z);
    }

    public boolean c(com.ss.android.socialbase.downloader.f.c cVar) {
        n nVarGM;
        if (cVar == null || (nVarGM = gM(cVar.g())) == null) {
            return false;
        }
        return nVarGM.c(cVar);
    }

    public List<com.ss.android.socialbase.downloader.f.c> ea(String str) {
        SparseArray<com.ss.android.socialbase.downloader.f.c> sparseArray = new SparseArray<>();
        n nVarCA = com.ss.android.socialbase.downloader.impls.l.cA(false);
        List<com.ss.android.socialbase.downloader.f.c> listEb = nVarCA != null ? nVarCA.eb(str) : null;
        n nVarCA2 = com.ss.android.socialbase.downloader.impls.l.cA(true);
        return a(listEb, nVarCA2 != null ? nVarCA2.eb(str) : null, sparseArray);
    }

    public List<com.ss.android.socialbase.downloader.f.c> eb(String str) {
        SparseArray<com.ss.android.socialbase.downloader.f.c> sparseArray = new SparseArray<>();
        n nVarCA = com.ss.android.socialbase.downloader.impls.l.cA(false);
        List<com.ss.android.socialbase.downloader.f.c> listEc = nVarCA != null ? nVarCA.ec(str) : null;
        n nVarCA2 = com.ss.android.socialbase.downloader.impls.l.cA(true);
        return a(listEc, nVarCA2 != null ? nVarCA2.ec(str) : null, sparseArray);
    }

    public void a(final com.ss.android.socialbase.downloader.f.d dVar) {
        final n nVarD = d(dVar);
        if (nVarD == null) {
            if (dVar != null) {
                com.ss.android.socialbase.downloader.g.a.a(dVar.Fu(), dVar.Ed(), new com.ss.android.socialbase.downloader.d.a(1003, "tryDownload but getDownloadHandler failed"), dVar.Ed() != null ? dVar.Ed().q() : 0);
            }
        } else if (dVar.b()) {
            this.c.postDelayed(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.c.1
                @Override // java.lang.Runnable
                public void run() {
                    nVarD.a(dVar);
                }
            }, 500L);
        } else {
            nVarD.a(dVar);
        }
    }

    public boolean gS(int i) {
        n nVarGM = gM(i);
        if (nVarGM == null) {
            return false;
        }
        return nVarGM.hj(i);
    }

    public void gT(int i) {
        if (i == 0) {
            return;
        }
        u(i, Boolean.TRUE.booleanValue());
        n nVarCA = com.ss.android.socialbase.downloader.impls.l.cA(true);
        if (nVarCA == null) {
            return;
        }
        nVarCA.c();
    }

    public w gU(int i) {
        n nVarGM = gM(i);
        if (nVarGM == null) {
            return null;
        }
        return nVarGM.hm(i);
    }
}
