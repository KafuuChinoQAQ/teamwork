package com.ximalaya.ting.lite.b;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c<T> {
    protected WeakReference<T> bOP;

    public c(T t) {
        this.bOP = new WeakReference<>(t);
    }

    public T aBj() {
        WeakReference<T> weakReference = this.bOP;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }
}
