package com.ss.android.socialbase.downloader.impls;

/* JADX INFO: loaded from: classes.dex */
public class b implements com.ss.android.socialbase.downloader.downloader.h {
    @Override // com.ss.android.socialbase.downloader.downloader.h
    public int a(int i, com.ss.android.socialbase.downloader.h.h hVar) {
        if (hVar.ordinal() <= com.ss.android.socialbase.downloader.h.h.MODERATE.ordinal()) {
            return 1;
        }
        return hVar == com.ss.android.socialbase.downloader.h.h.GOOD ? i - 1 : i;
    }
}
