package com.ss.android.socialbase.downloader.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class l implements ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3259a = "l";

    @Override // com.ss.android.socialbase.downloader.c.ac
    public void a(com.ss.android.socialbase.downloader.f.c cVar) {
        if (!com.ss.android.socialbase.downloader.e.a.a() || cVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.e.a.b(f3259a, " onPrepare -- " + cVar.h());
    }

    @Override // com.ss.android.socialbase.downloader.c.ac
    public void b(com.ss.android.socialbase.downloader.f.c cVar) {
        if (!com.ss.android.socialbase.downloader.e.a.a() || cVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.e.a.b(f3259a, " onStart -- " + cVar.h());
    }

    @Override // com.ss.android.socialbase.downloader.c.ac
    public void h(com.ss.android.socialbase.downloader.f.c cVar) {
        if (!com.ss.android.socialbase.downloader.e.a.a() || cVar == null || cVar.ED() == 0) {
            return;
        }
        int iQ = (int) ((cVar.Q() / cVar.ED()) * 100.0f);
        com.ss.android.socialbase.downloader.e.a.b(f3259a, cVar.h() + " onProgress -- %" + iQ);
    }

    @Override // com.ss.android.socialbase.downloader.c.ac
    public void i(com.ss.android.socialbase.downloader.f.c cVar) {
        if (!com.ss.android.socialbase.downloader.e.a.a() || cVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.e.a.b(f3259a, " onPause -- " + cVar.h());
    }

    @Override // com.ss.android.socialbase.downloader.c.ac
    public void j(com.ss.android.socialbase.downloader.f.c cVar) {
        if (!com.ss.android.socialbase.downloader.e.a.a() || cVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.e.a.b(f3259a, " onSuccessed -- " + cVar.h());
    }

    @Override // com.ss.android.socialbase.downloader.c.ac
    public void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
        if (!com.ss.android.socialbase.downloader.e.a.a() || cVar == null) {
            return;
        }
        String str = f3259a;
        Object[] objArr = new Object[2];
        objArr[0] = cVar.h();
        objArr[1] = aVar != null ? aVar.b() : "unkown";
        com.ss.android.socialbase.downloader.e.a.b(str, String.format("onFailed on %s because of : %s", objArr));
    }

    @Override // com.ss.android.socialbase.downloader.c.ac
    public void k(com.ss.android.socialbase.downloader.f.c cVar) {
        if (!com.ss.android.socialbase.downloader.e.a.a() || cVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.e.a.b(f3259a, " onCanceled -- " + cVar.h());
    }

    @Override // com.ss.android.socialbase.downloader.c.ac
    public void o(com.ss.android.socialbase.downloader.f.c cVar) {
        if (!com.ss.android.socialbase.downloader.e.a.a() || cVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.e.a.b(f3259a, " onFirstStart -- " + cVar.h());
    }

    @Override // com.ss.android.socialbase.downloader.c.ac
    public void p(com.ss.android.socialbase.downloader.f.c cVar) {
        if (!com.ss.android.socialbase.downloader.e.a.a() || cVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.e.a.b(f3259a, " onFirstSuccess -- " + cVar.h());
    }

    @Override // com.ss.android.socialbase.downloader.c.ac
    public void b(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
        if (!com.ss.android.socialbase.downloader.e.a.a() || cVar == null) {
            return;
        }
        String str = f3259a;
        Object[] objArr = new Object[2];
        objArr[0] = cVar.h();
        objArr[1] = aVar != null ? aVar.b() : "unkown";
        com.ss.android.socialbase.downloader.e.a.b(str, String.format("onRetry on %s because of : %s", objArr));
    }

    @Override // com.ss.android.socialbase.downloader.c.ac
    public void c(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
        if (!com.ss.android.socialbase.downloader.e.a.a() || cVar == null) {
            return;
        }
        String str = f3259a;
        Object[] objArr = new Object[2];
        objArr[0] = cVar.h();
        objArr[1] = aVar != null ? aVar.b() : "unkown";
        com.ss.android.socialbase.downloader.e.a.b(str, String.format("onRetryDelay on %s because of : %s", objArr));
    }

    public void q(com.ss.android.socialbase.downloader.f.c cVar) {
        if (!com.ss.android.socialbase.downloader.e.a.a() || cVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.e.a.b(f3259a, " onIntercept -- " + cVar.h());
    }
}
