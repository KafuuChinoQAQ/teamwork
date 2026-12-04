package com.ss.android.socialbase.downloader.downloader;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class DownloadService extends Service {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f3274b = "DownloadService";
    protected p bfB;

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        b.a(this);
        this.bfB = b.DJ();
        this.bfB.b(new WeakReference(this));
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        String str = f3274b;
        StringBuilder sb = new StringBuilder();
        sb.append("onBind downloadServiceHandler != null:");
        sb.append(this.bfB != null);
        com.ss.android.socialbase.downloader.e.a.b(str, sb.toString());
        p pVar = this.bfB;
        if (pVar != null) {
            return pVar.j(intent);
        }
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(final Intent intent, final int i, final int i2) {
        if (com.ss.android.socialbase.downloader.e.a.a()) {
            com.ss.android.socialbase.downloader.e.a.b(f3274b, "DownloadService onStartCommand");
        }
        ExecutorService executorServiceDD = b.DD();
        if (executorServiceDD == null) {
            return 3;
        }
        executorServiceDD.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.DownloadService.1
            @Override // java.lang.Runnable
            public void run() {
                if (DownloadService.this.bfB != null) {
                    DownloadService.this.bfB.a(intent, i, i2);
                }
            }
        });
        return 3;
    }

    @Override // android.app.Service
    public void onDestroy() {
        if (com.ss.android.socialbase.downloader.e.a.a()) {
            com.ss.android.socialbase.downloader.e.a.b(f3274b, "Service onDestroy");
        }
        p pVar = this.bfB;
        if (pVar != null) {
            pVar.a();
            this.bfB = null;
        }
        super.onDestroy();
    }
}
