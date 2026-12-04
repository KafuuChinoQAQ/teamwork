package com.bytedance.sdk.a.b;

import android.os.SystemClock;
import com.bytedance.sdk.a.d.p;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class i<T> implements p.a<T>, Future<p<T>> {
    private com.bytedance.sdk.a.d.c<?> aEY;
    private p<T> aFd;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1254b = false;

    public static <E> i<E> uU() {
        return new i<>();
    }

    private i() {
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean cancel(boolean z) {
        if (this.aEY == null) {
            return false;
        }
        if (isDone()) {
            return false;
        }
        this.aEY.cancel();
        return true;
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: uT, reason: merged with bridge method [inline-methods] */
    public p<T> get() throws InterruptedException {
        try {
            return a((Long) null);
        } catch (TimeoutException e) {
            throw new AssertionError(e);
        }
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public p<T> get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        return a(Long.valueOf(TimeUnit.MILLISECONDS.convert(j, timeUnit)));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private synchronized p<T> a(Long l) throws InterruptedException, TimeoutException {
        if (this.f1254b) {
            return this.aFd;
        }
        if (l == null) {
            while (!isDone()) {
                wait(0L);
            }
        } else if (l.longValue() > 0) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long jLongValue = l.longValue() + jUptimeMillis;
            while (!isDone() && jUptimeMillis < jLongValue) {
                wait(jLongValue - jUptimeMillis);
                jUptimeMillis = SystemClock.uptimeMillis();
            }
        }
        if (!this.f1254b) {
            throw new TimeoutException();
        }
        return this.aFd;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        com.bytedance.sdk.a.d.c<?> cVar = this.aEY;
        if (cVar == null) {
            return false;
        }
        return cVar.isCanceled();
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        return this.f1254b || isCancelled();
    }

    @Override // com.bytedance.sdk.a.d.p.a
    public synchronized void a(p<T> pVar) {
        this.f1254b = true;
        this.aFd = pVar;
        notifyAll();
    }

    @Override // com.bytedance.sdk.a.d.p.a
    public synchronized void b(p<T> pVar) {
        this.f1254b = true;
        this.aFd = pVar;
        notifyAll();
    }
}
