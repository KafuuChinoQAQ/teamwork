package com.ss.android.socialbase.downloader.impls;

/* JADX INFO: loaded from: classes.dex */
public class c implements com.ss.android.socialbase.downloader.downloader.i {
    @Override // com.ss.android.socialbase.downloader.downloader.i
    public int a(long j) {
        if (j < 10485760) {
            return 1;
        }
        if (j < 52428800) {
            return 2;
        }
        return j < 104857600 ? 3 : 4;
    }
}
