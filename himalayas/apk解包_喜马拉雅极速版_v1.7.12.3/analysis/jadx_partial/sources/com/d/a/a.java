package com.d.a;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
abstract class a<T> {
    final u aZc;
    final x aZd;
    final WeakReference<T> aZe;
    final boolean aZf;
    final int aZg;
    final int aZh;
    final int aZi;
    final Drawable aZj;
    boolean aZk;
    boolean aud;
    final String key;
    final Object tag;

    abstract void a(Bitmap bitmap, u.d dVar);

    abstract void error();

    /* JADX INFO: renamed from: com.d.a.a$a, reason: collision with other inner class name */
    static class C0105a<M> extends WeakReference<M> {
        final a aZl;

        public C0105a(a aVar, M m, ReferenceQueue<? super M> referenceQueue) {
            super(m, referenceQueue);
            this.aZl = aVar;
        }
    }

    a(u uVar, T t, x xVar, int i, int i2, int i3, Drawable drawable, String str, Object obj, boolean z) {
        this.aZc = uVar;
        this.aZd = xVar;
        this.aZe = t == null ? null : new C0105a(this, t, uVar.baL);
        this.aZg = i;
        this.aZh = i2;
        this.aZf = z;
        this.aZi = i3;
        this.aZj = drawable;
        this.key = str;
        this.tag = obj == null ? this : obj;
    }

    void cancel() {
        this.aud = true;
    }

    x Bl() {
        return this.aZd;
    }

    T getTarget() {
        WeakReference<T> weakReference = this.aZe;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    String getKey() {
        return this.key;
    }

    boolean isCancelled() {
        return this.aud;
    }

    boolean Bm() {
        return this.aZk;
    }

    int Bn() {
        return this.aZg;
    }

    int Bo() {
        return this.aZh;
    }

    u Bp() {
        return this.aZc;
    }

    u.e Bq() {
        return this.aZd.aZE;
    }

    Object getTag() {
        return this.tag;
    }
}
