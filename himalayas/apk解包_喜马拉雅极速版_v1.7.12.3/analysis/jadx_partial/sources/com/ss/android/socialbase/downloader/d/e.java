package com.ss.android.socialbase.downloader.d;

/* JADX INFO: loaded from: classes.dex */
public class e extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3270b;

    public e(long j, long j2) {
        super(1006, String.format("space is not enough required space is : %s but available space is :%s", String.valueOf(j2), String.valueOf(j)));
        this.f3269a = j;
        this.f3270b = j2;
    }

    public long c() {
        return this.f3269a;
    }

    public long d() {
        return this.f3270b;
    }
}
