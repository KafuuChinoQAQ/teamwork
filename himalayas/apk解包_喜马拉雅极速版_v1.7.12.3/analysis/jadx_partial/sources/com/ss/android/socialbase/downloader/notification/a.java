package com.ss.android.socialbase.downloader.notification;

import android.app.Notification;
import com.ss.android.socialbase.downloader.f.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3333b;
    private long c;
    private String d;
    private int e = 0;
    private long f;

    protected abstract void a(com.ss.android.socialbase.downloader.d.a aVar, boolean z);

    public a(int i, String str) {
        this.f3332a = i;
        this.d = str;
    }

    public void a(c cVar) {
        if (cVar == null) {
            return;
        }
        this.f3332a = cVar.g();
        this.d = cVar.i();
    }

    public int a() {
        return this.f3332a;
    }

    public long b() {
        return this.f3333b;
    }

    public void a(long j) {
        this.f3333b = j;
    }

    public long c() {
        return this.c;
    }

    public void b(long j) {
        this.c = j;
    }

    public String d() {
        return this.d;
    }

    public int e() {
        return this.e;
    }

    public void a(int i, com.ss.android.socialbase.downloader.d.a aVar, boolean z) {
        if (this.e == i) {
            return;
        }
        this.e = i;
        a(aVar, z);
    }

    public long f() {
        if (this.f == 0) {
            this.f = System.currentTimeMillis();
        }
        return this.f;
    }

    public void a(long j, long j2) {
        this.f3333b = j;
        this.c = j2;
        this.e = 4;
        a((com.ss.android.socialbase.downloader.d.a) null, false);
    }

    public void d(Notification notification) {
        if (this.f3332a == 0 || notification == null) {
            return;
        }
        b.FL().a(this.f3332a, this.e, notification);
    }
}
