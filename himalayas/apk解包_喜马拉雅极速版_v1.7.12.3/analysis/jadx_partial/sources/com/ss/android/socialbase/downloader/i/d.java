package com.ss.android.socialbase.downloader.i;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3309b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile SparseArray<c> f3308a = new SparseArray<>();

    public void a(c cVar) {
        cVar.f();
        synchronized (d.class) {
            if (this.f3309b >= 500) {
                b();
                this.f3309b = 0;
            } else {
                this.f3309b++;
            }
            this.f3308a.put(cVar.e(), cVar);
        }
        com.ss.android.socialbase.downloader.f.d dVarFF = cVar.FF();
        try {
            ExecutorService executorServiceDD = com.ss.android.socialbase.downloader.downloader.b.DD();
            if (executorServiceDD != null) {
                executorServiceDD.execute(cVar);
            } else {
                com.ss.android.socialbase.downloader.g.a.a(dVarFF.Fu(), dVarFF.Ed(), new com.ss.android.socialbase.downloader.d.a(1003, "execute failed cpu thread executor service is null"), dVarFF.Ed() != null ? dVarFF.Ed().q() : 0);
            }
        } catch (Exception e) {
            if (dVarFF != null) {
                com.ss.android.socialbase.downloader.g.a.a(dVarFF.Fu(), dVarFF.Ed(), new com.ss.android.socialbase.downloader.d.a(1003, com.ss.android.socialbase.downloader.j.d.b(e, "DownloadThreadPoolExecute")), dVarFF.Ed() != null ? dVarFF.Ed().q() : 0);
            }
            e.printStackTrace();
        } catch (OutOfMemoryError e2) {
            if (dVarFF != null) {
                com.ss.android.socialbase.downloader.g.a.a(dVarFF.Fu(), dVarFF.Ed(), new com.ss.android.socialbase.downloader.d.a(1003, "execute OOM"), dVarFF.Ed() != null ? dVarFF.Ed().q() : 0);
            }
            e2.printStackTrace();
        }
    }

    private void b() {
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.f3308a.size(); i++) {
                int iKeyAt = this.f3308a.keyAt(i);
                if (!this.f3308a.get(iKeyAt).d()) {
                    arrayList.add(Integer.valueOf(iKeyAt));
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                try {
                    Integer num = (Integer) arrayList.get(i2);
                    if (num != null) {
                        this.f3308a.remove(num.intValue());
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void a(int i) {
        synchronized (d.class) {
            try {
                this.f3308a.remove(i);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public boolean b(int i) {
        synchronized (d.class) {
            boolean z = false;
            if (this.f3308a != null && this.f3308a.size() > 0) {
                c cVar = this.f3308a.get(i);
                if (cVar != null && cVar.d()) {
                    z = true;
                }
                return z;
            }
            return false;
        }
    }

    public void c(int i) {
        synchronized (d.class) {
            b();
            c cVar = this.f3308a.get(i);
            if (cVar != null) {
                cVar.b();
                b(cVar);
                this.f3308a.remove(i);
            }
        }
    }

    public void d(int i) {
        synchronized (d.class) {
            b();
            c cVar = this.f3308a.get(i);
            if (cVar != null) {
                cVar.a();
                b(cVar);
                this.f3308a.remove(i);
            }
        }
    }

    private void b(c cVar) {
        try {
            ExecutorService executorServiceDD = com.ss.android.socialbase.downloader.downloader.b.DD();
            if (executorServiceDD == null || !(executorServiceDD instanceof ThreadPoolExecutor)) {
                return;
            }
            ((ThreadPoolExecutor) executorServiceDD).remove(cVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public List<Integer> a() {
        ArrayList arrayList;
        synchronized (d.class) {
            b();
            arrayList = new ArrayList();
            for (int i = 0; i < this.f3308a.size(); i++) {
                c cVar = this.f3308a.get(this.f3308a.keyAt(i));
                if (cVar != null) {
                    arrayList.add(Integer.valueOf(cVar.e()));
                }
            }
        }
        return arrayList;
    }
}
