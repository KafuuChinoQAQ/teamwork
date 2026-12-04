package com.ss.android.socialbase.downloader.impls;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class e extends a {
    private static com.ss.android.socialbase.downloader.i.d bhR;

    public static void b(List<Callable<Object>> list) throws InterruptedException {
        ExecutorService executorServiceDE = com.ss.android.socialbase.downloader.downloader.b.DE();
        if (executorServiceDE != null) {
            executorServiceDE.invokeAll(list);
        }
    }

    public e() {
        bhR = new com.ss.android.socialbase.downloader.i.d();
    }

    @Override // com.ss.android.socialbase.downloader.impls.a
    public boolean a(int i) {
        com.ss.android.socialbase.downloader.f.c cVarHz;
        com.ss.android.socialbase.downloader.i.d dVar = bhR;
        if (dVar == null || !dVar.b(i) || (cVarHz = hz(i)) == null) {
            return false;
        }
        if (com.ss.android.socialbase.downloader.a.f.b(cVarHz.q())) {
            return true;
        }
        b(i);
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.impls.a
    public void d(int i) {
        com.ss.android.socialbase.downloader.i.d dVar = bhR;
        if (dVar == null || i == 0) {
            return;
        }
        dVar.a(i);
    }

    @Override // com.ss.android.socialbase.downloader.impls.a
    public void a(int i, com.ss.android.socialbase.downloader.f.d dVar) {
        if (dVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.e.a.b("DownloadTask", "start doDownload for task : " + i);
        bhR.a(new com.ss.android.socialbase.downloader.i.c(dVar, this.bhH));
    }

    @Override // com.ss.android.socialbase.downloader.impls.a
    public void b(int i) {
        com.ss.android.socialbase.downloader.i.d dVar = bhR;
        if (dVar == null) {
            return;
        }
        dVar.d(i);
    }

    @Override // com.ss.android.socialbase.downloader.impls.a
    protected void c(int i) {
        com.ss.android.socialbase.downloader.i.d dVar = bhR;
        if (dVar == null) {
            return;
        }
        dVar.c(i);
    }

    @Override // com.ss.android.socialbase.downloader.impls.a
    public List<Integer> a() {
        return bhR.a();
    }
}
