package com.cmcm.cmgame.utils;

import android.util.SparseArray;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SparseArray<okhttp3.x> f2614a;

    public interface a {
        void a(okhttp3.x.a aVar);
    }

    private static class b {
        private static final af aPG = new af();
    }

    private af() {
        this.f2614a = new SparseArray<>(4);
    }

    public static af yN() {
        return b.aPG;
    }

    public synchronized okhttp3.x yp() {
        if (this.f2614a.get(0) == null) {
            a(0, (a) null);
        }
        return this.f2614a.get(0);
    }

    private void a(int i, a aVar) {
        okhttp3.x.a aVarADk;
        if (i == 0) {
            aVarADk = new okhttp3.x.a().a(new okhttp3.c(m.a().getCacheDir(), 3145728L)).b(10L, TimeUnit.SECONDS);
        } else if (i == 3) {
            aVarADk = yp().aDk().b(100L, TimeUnit.SECONDS).d(5L, TimeUnit.MINUTES).c(5L, TimeUnit.MINUTES);
        } else {
            aVarADk = yp().aDk();
        }
        this.f2614a.put(i, a(aVarADk, aVar));
    }

    private okhttp3.x a(okhttp3.x.a aVar, a aVar2) {
        if (aVar2 != null) {
            aVar2.a(aVar);
        }
        return aVar.aDl();
    }
}
