package com.ss.android.socialbase.downloader.impls;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.SparseArray;
import com.ss.android.socialbase.downloader.downloader.IndependentProcessDownloadService;

/* JADX INFO: loaded from: classes.dex */
public class n extends com.ss.android.socialbase.downloader.downloader.a implements ServiceConnection {
    private static final String c = "n";
    private com.ss.android.socialbase.downloader.downloader.j bia;
    private com.ss.android.socialbase.downloader.downloader.o bib;
    private int f = -1;

    @Override // com.ss.android.socialbase.downloader.downloader.a
    public void a(Context context, ServiceConnection serviceConnection) {
        try {
            com.ss.android.socialbase.downloader.e.a.b(c, "bindService");
            Intent intent = new Intent(context, (Class<?>) IndependentProcessDownloadService.class);
            if (serviceConnection != null) {
                context.bindService(intent, serviceConnection, 1);
            }
            context.startService(intent);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.a, com.ss.android.socialbase.downloader.downloader.p
    public IBinder j(Intent intent) {
        com.ss.android.socialbase.downloader.e.a.b(c, "onBind IndependentDownloadBinder");
        return new m();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ss.android.socialbase.downloader.downloader.a, com.ss.android.socialbase.downloader.downloader.p
    public void b(com.ss.android.socialbase.downloader.f.d dVar) {
        if (dVar == null) {
            return;
        }
        String str = c;
        StringBuilder sb = new StringBuilder();
        sb.append("tryDownload aidlService == null:");
        sb.append(this.bia == null);
        com.ss.android.socialbase.downloader.e.a.b(str, sb.toString());
        if (this.bia == null) {
            a(dVar);
            a(com.ss.android.socialbase.downloader.downloader.b.DQ(), this);
            return;
        }
        if (this.f3278a.get(dVar.o()) != null) {
            synchronized (this.f3278a) {
                if (this.f3278a.get(dVar.o()) != null) {
                    this.f3278a.remove(dVar.o());
                }
            }
        }
        try {
            this.bia.a(com.ss.android.socialbase.downloader.j.e.e(dVar));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        synchronized (this.f3278a) {
            SparseArray<com.ss.android.socialbase.downloader.f.d> sparseArrayClone = this.f3278a.clone();
            this.f3278a.clear();
            if (com.ss.android.socialbase.downloader.downloader.b.DM() != null) {
                for (int i = 0; i < sparseArrayClone.size(); i++) {
                    if (sparseArrayClone.get(sparseArrayClone.keyAt(i)) != null) {
                        try {
                            this.bia.a(com.ss.android.socialbase.downloader.j.e.e(dVar));
                        } catch (RemoteException e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.a, com.ss.android.socialbase.downloader.downloader.p
    public void c(com.ss.android.socialbase.downloader.f.d dVar) {
        if (dVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.downloader.c.DR().a(dVar.o(), true);
        a aVarDM = com.ss.android.socialbase.downloader.downloader.b.DM();
        if (aVarDM != null) {
            aVarDM.a(dVar);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.ss.android.socialbase.downloader.e.a.b(c, "onServiceConnected IBinder");
        this.bia = com.ss.android.socialbase.downloader.downloader.j.a.t(iBinder);
        com.ss.android.socialbase.downloader.downloader.o oVar = this.bib;
        if (oVar != null) {
            oVar.u(iBinder);
        }
        String str = c;
        StringBuilder sb = new StringBuilder();
        sb.append("onServiceConnected aidlService!=null");
        sb.append(this.bia != null);
        sb.append(" pendingTasks.size:");
        sb.append(this.f3278a.size());
        com.ss.android.socialbase.downloader.e.a.b(str, sb.toString());
        if (this.bia != null) {
            com.ss.android.socialbase.downloader.downloader.c.DR().b();
            this.f3279b = true;
            int i = this.f;
            if (i != -1) {
                try {
                    this.bia.gR(i);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
            synchronized (this.f3278a) {
                if (this.bia != null) {
                    SparseArray<com.ss.android.socialbase.downloader.f.d> sparseArrayClone = this.f3278a.clone();
                    this.f3278a.clear();
                    for (int i2 = 0; i2 < sparseArrayClone.size(); i2++) {
                        com.ss.android.socialbase.downloader.f.d dVar = sparseArrayClone.get(sparseArrayClone.keyAt(i2));
                        if (dVar != null) {
                            try {
                                this.bia.a(com.ss.android.socialbase.downloader.j.e.e(dVar));
                            } catch (RemoteException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        com.ss.android.socialbase.downloader.e.a.b(c, "onServiceDisconnected");
        this.bia = null;
        this.f3279b = false;
        com.ss.android.socialbase.downloader.downloader.o oVar = this.bib;
        if (oVar != null) {
            oVar.g();
        }
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        this.bia = null;
        com.ss.android.socialbase.downloader.downloader.o oVar = this.bib;
        if (oVar != null) {
            oVar.g();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.a, com.ss.android.socialbase.downloader.downloader.p
    public void a(com.ss.android.socialbase.downloader.downloader.o oVar) {
        this.bib = oVar;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.a, com.ss.android.socialbase.downloader.downloader.p
    public void a(int i) {
        com.ss.android.socialbase.downloader.downloader.j jVar = this.bia;
        if (jVar == null) {
            this.f = i;
            a(com.ss.android.socialbase.downloader.downloader.b.DQ(), this);
        } else {
            try {
                jVar.gR(i);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.a, com.ss.android.socialbase.downloader.downloader.p
    public void c() {
        if (this.bia == null) {
            a(com.ss.android.socialbase.downloader.downloader.b.DQ(), this);
        }
    }
}
