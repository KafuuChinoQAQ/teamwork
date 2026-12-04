package com.ss.android.socialbase.downloader.downloader;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class IndependentProcessDownloadService extends DownloadService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f3277b = "IndependentProcessDownloadService";

    @Override // com.ss.android.socialbase.downloader.downloader.DownloadService, android.app.Service
    public void onCreate() {
        super.onCreate();
        b.a(this);
        this.bfB = b.DK();
        this.bfB.b(new WeakReference(this));
    }
}
