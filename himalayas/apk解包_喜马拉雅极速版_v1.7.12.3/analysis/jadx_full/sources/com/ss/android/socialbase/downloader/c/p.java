package com.ss.android.socialbase.downloader.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class p extends l {
    protected abstract com.ss.android.socialbase.downloader.notification.a Dp();

    @Override // com.ss.android.socialbase.downloader.c.l, com.ss.android.socialbase.downloader.c.ac
    public void a(com.ss.android.socialbase.downloader.f.c cVar) {
        super.a(cVar);
        l(cVar);
        a(1, cVar, null, true);
    }

    @Override // com.ss.android.socialbase.downloader.c.l, com.ss.android.socialbase.downloader.c.ac
    public void b(com.ss.android.socialbase.downloader.f.c cVar) {
        super.b(cVar);
        a(2, cVar, null, false);
    }

    @Override // com.ss.android.socialbase.downloader.c.l, com.ss.android.socialbase.downloader.c.ac
    public void h(com.ss.android.socialbase.downloader.f.c cVar) {
        super.h(cVar);
        r(cVar);
    }

    @Override // com.ss.android.socialbase.downloader.c.l, com.ss.android.socialbase.downloader.c.ac
    public void i(com.ss.android.socialbase.downloader.f.c cVar) {
        super.i(cVar);
        a(-2, cVar, null, false);
    }

    @Override // com.ss.android.socialbase.downloader.c.l, com.ss.android.socialbase.downloader.c.ac
    public void j(com.ss.android.socialbase.downloader.f.c cVar) {
        super.j(cVar);
        a(-3, cVar, null, false);
    }

    @Override // com.ss.android.socialbase.downloader.c.l, com.ss.android.socialbase.downloader.c.ac
    public void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
        super.a(cVar, aVar);
        a(-1, cVar, aVar, false);
    }

    private void l(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar == null || !cVar.EG()) {
            return;
        }
        com.ss.android.socialbase.downloader.notification.a aVarHH = com.ss.android.socialbase.downloader.notification.b.FL().hH(cVar.g());
        if (aVarHH == null) {
            com.ss.android.socialbase.downloader.notification.b.FL().a(Dp());
        } else {
            aVarHH.a(cVar);
        }
    }

    private void a(int i, com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar, boolean z) {
        if (cVar == null || !cVar.EG() || i == 4) {
            return;
        }
        com.ss.android.socialbase.downloader.notification.a aVarHH = com.ss.android.socialbase.downloader.notification.b.FL().hH(cVar.g());
        if (aVarHH == null) {
            aVarHH = Dp();
        }
        aVarHH.b(cVar.ED());
        if (i == -3) {
            aVarHH.a(cVar.ED());
        } else {
            aVarHH.a(cVar.Q());
        }
        aVarHH.a(i, aVar, z);
    }

    private void r(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar != null && cVar.EG() && cVar.q() == 4) {
            com.ss.android.socialbase.downloader.notification.a aVarHH = com.ss.android.socialbase.downloader.notification.b.FL().hH(cVar.g());
            if (aVarHH == null) {
                aVarHH = Dp();
            }
            aVarHH.a(cVar.Q(), cVar.ED());
        }
    }
}
