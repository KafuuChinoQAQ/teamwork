package com.bytedance.tea.crash.f;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f2393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f2394b;
    private final long c;

    a(Handler handler, long j, long j2) {
        this.f2393a = handler;
        this.f2394b = j;
        this.c = j2;
    }

    void a() {
        if (b() > 0) {
            this.f2393a.postDelayed(this, b());
        } else {
            this.f2393a.post(this);
        }
    }

    void a(long j) {
        if (j > 0) {
            this.f2393a.postDelayed(this, j);
        } else {
            this.f2393a.post(this);
        }
    }

    long b() {
        return this.f2394b;
    }

    long c() {
        return this.c;
    }
}
