package com.ss.android.socialbase.downloader.downloader;

import android.app.Notification;
import android.content.Intent;
import android.os.IBinder;
import com.ss.android.socialbase.downloader.downloader.DownloadService;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public interface p<T extends DownloadService> {
    void a();

    void a(int i);

    void a(int i, Notification notification);

    void a(Intent intent, int i, int i2);

    void a(o oVar);

    void a(boolean z);

    void b(com.ss.android.socialbase.downloader.f.d dVar);

    void b(WeakReference<T> weakReference);

    void c();

    void c(com.ss.android.socialbase.downloader.f.d dVar);

    IBinder j(Intent intent);
}
