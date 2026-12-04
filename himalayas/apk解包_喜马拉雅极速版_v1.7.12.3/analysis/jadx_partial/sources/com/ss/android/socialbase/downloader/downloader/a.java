package com.ss.android.socialbase.downloader.downloader;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.SparseArray;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements p {
    private static final String c = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final SparseArray<com.ss.android.socialbase.downloader.f.d> f3278a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected volatile boolean f3279b = false;
    private WeakReference<Service> d;

    protected void a(Context context, ServiceConnection serviceConnection) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void a(Intent intent, int i, int i2) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void a(o oVar) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void c(com.ss.android.socialbase.downloader.f.d dVar) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void b(WeakReference weakReference) {
        this.d = weakReference;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public IBinder j(Intent intent) {
        com.ss.android.socialbase.downloader.e.a.b(c, "onBind Abs");
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void a(int i, Notification notification) {
        if (!this.f3279b) {
            if (com.ss.android.socialbase.downloader.e.a.a()) {
                com.ss.android.socialbase.downloader.e.a.b(c, "startForeground but serive is not alive");
            }
        } else {
            WeakReference<Service> weakReference = this.d;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.d.get().startForeground(i, notification);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void a(boolean z) {
        if (!this.f3279b) {
            if (com.ss.android.socialbase.downloader.e.a.a()) {
                com.ss.android.socialbase.downloader.e.a.b(c, "stopForeground but serive is not alive");
            }
        } else {
            WeakReference<Service> weakReference = this.d;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.d.get().stopForeground(z);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void a() {
        this.f3279b = false;
    }

    public void a(com.ss.android.socialbase.downloader.f.d dVar) {
        if (dVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.e.a.b(c, "pendDownloadTask pendingTasks.size:" + this.f3278a.size() + " downloadTask.getDownloadId():" + dVar.o());
        if (this.f3278a.get(dVar.o()) == null) {
            synchronized (this.f3278a) {
                if (this.f3278a.get(dVar.o()) == null) {
                    this.f3278a.put(dVar.o(), dVar);
                }
            }
        }
        com.ss.android.socialbase.downloader.e.a.b(c, "after pendDownloadTask pendingTasks.size:" + this.f3278a.size());
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void b(com.ss.android.socialbase.downloader.f.d dVar) {
        if (dVar == null) {
            return;
        }
        if (!this.f3279b) {
            if (com.ss.android.socialbase.downloader.e.a.a()) {
                com.ss.android.socialbase.downloader.e.a.b(c, "tryDownload but service is not alive");
            }
            a(dVar);
            a(b.DQ(), (ServiceConnection) null);
            return;
        }
        if (this.f3278a.get(dVar.o()) != null) {
            synchronized (this.f3278a) {
                if (this.f3278a.get(dVar.o()) != null) {
                    this.f3278a.remove(dVar.o());
                }
            }
        }
        com.ss.android.socialbase.downloader.impls.a aVarDM = b.DM();
        if (aVarDM != null) {
            aVarDM.a(dVar);
        }
        b();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    protected void b() {
        com.ss.android.socialbase.downloader.e.a.b(c, "resumePendingTask pendingTasks.size:" + this.f3278a.size());
        synchronized (this.f3278a) {
            SparseArray<com.ss.android.socialbase.downloader.f.d> sparseArrayClone = this.f3278a.clone();
            this.f3278a.clear();
            com.ss.android.socialbase.downloader.impls.a aVarDM = b.DM();
            if (aVarDM != null) {
                for (int i = 0; i < sparseArrayClone.size(); i++) {
                    com.ss.android.socialbase.downloader.f.d dVar = sparseArrayClone.get(sparseArrayClone.keyAt(i));
                    if (dVar != null) {
                        aVarDM.a(dVar);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void a(int i) {
        com.ss.android.socialbase.downloader.e.a.a(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.p
    public void c() {
        if (this.f3279b) {
            return;
        }
        if (com.ss.android.socialbase.downloader.e.a.a()) {
            com.ss.android.socialbase.downloader.e.a.b(c, "startService");
        }
        a(b.DQ(), (ServiceConnection) null);
    }
}
