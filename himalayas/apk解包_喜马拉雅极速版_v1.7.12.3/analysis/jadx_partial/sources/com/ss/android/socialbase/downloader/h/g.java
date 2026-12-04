package com.ss.android.socialbase.downloader.h;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3301a = "g";
    private final com.ss.android.socialbase.downloader.h.b bgX;
    private final AtomicReference<h> bgY;
    private AtomicReference<h> bgZ;
    private volatile boolean c;
    private final ArrayList<b> f;
    private int g;

    private static class a {
        public static final g bha = new g();
    }

    public interface b {
        void a(h hVar);
    }

    public static g FD() {
        return a.bha;
    }

    private g() {
        this.bgX = new com.ss.android.socialbase.downloader.h.b(0.05d);
        this.c = false;
        this.bgY = new AtomicReference<>(h.UNKNOWN);
        this.f = new ArrayList<>();
    }

    public synchronized void a(long j, long j2) {
        double d = j;
        Double.isNaN(d);
        double d2 = j2;
        Double.isNaN(d2);
        double d3 = ((d * 1.0d) / d2) * 8.0d;
        if (j2 == 0 || d3 < 3.0d) {
            return;
        }
        try {
            this.bgX.a(d3);
            h hVarFE = FE();
            if (this.c) {
                this.g++;
                if (hVarFE != this.bgZ.get()) {
                    this.c = false;
                    this.g = 1;
                }
                if (this.g >= 5.0d && c()) {
                    this.c = false;
                    this.g = 1;
                    this.bgY.set(this.bgZ.get());
                    d();
                }
                return;
            }
            if (this.bgY.get() != hVarFE) {
                this.c = true;
                this.bgZ = new AtomicReference<>(hVarFE);
            }
        } catch (Throwable unused) {
        }
    }

    private boolean c() {
        if (this.bgX == null) {
            return false;
        }
        try {
            double d = 2000.0d;
            double d2 = 550.0d;
            switch (this.bgY.get()) {
                case POOR:
                    d = 0.0d;
                    d2 = 150.0d;
                    break;
                case MODERATE:
                    d = 150.0d;
                    break;
                case GOOD:
                    d = 550.0d;
                    d2 = 2000.0d;
                    break;
                case EXCELLENT:
                    d2 = 3.4028234663852886E38d;
                    break;
                default:
                    return true;
            }
            double dA = this.bgX.a();
            if (dA > d2) {
                if (dA > d2 * 1.25d) {
                    return true;
                }
            } else if (dA < d * 0.8d) {
                return true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    public synchronized h FE() {
        if (this.bgX == null) {
            return h.UNKNOWN;
        }
        try {
            return g(this.bgX.a());
        } catch (Throwable th) {
            th.printStackTrace();
            return h.UNKNOWN;
        }
    }

    private h g(double d) {
        if (d < 0.0d) {
            return h.UNKNOWN;
        }
        if (d < 150.0d) {
            return h.POOR;
        }
        if (d < 550.0d) {
            return h.MODERATE;
        }
        if (d < 2000.0d) {
            return h.GOOD;
        }
        return h.EXCELLENT;
    }

    private void d() {
        try {
            int size = this.f.size();
            for (int i = 0; i < size; i++) {
                this.f.get(i).a(this.bgY.get());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
