package com.sdk.base.framework.c;

import com.sdk.base.framework.b.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3020a = 1000;

    public final int a() {
        int i = this.f3020a;
        if (i < 200) {
            return 200;
        }
        return i;
    }

    public abstract void a(int i, Object obj);

    public abstract void a(m<T> mVar);
}
