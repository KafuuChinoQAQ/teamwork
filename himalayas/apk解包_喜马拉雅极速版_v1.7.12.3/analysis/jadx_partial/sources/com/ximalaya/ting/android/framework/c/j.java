package com.ximalaya.ting.android.framework.c;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    boolean btT;
    int bup;
    private WeakReference<h.a> buq;
    private WeakReference<h.j> bur;
    int resId;
    Object tag;
    String url;

    public h.a JI() {
        WeakReference<h.a> weakReference = this.buq;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public h.j JJ() {
        WeakReference<h.j> weakReference = this.bur;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public j(Object obj, String str, int i, boolean z, int i2, h.a aVar, h.j jVar) {
        this.tag = obj;
        this.url = str;
        this.resId = i;
        this.btT = z;
        this.bup = i2;
        a(aVar);
        a(jVar);
    }

    public void a(h.a aVar) {
        if (aVar != null) {
            this.buq = new WeakReference<>(aVar);
        }
    }

    public void a(h.j jVar) {
        if (jVar != null) {
            this.bur = new WeakReference<>(jVar);
        }
    }
}
