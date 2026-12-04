package com.bytedance.embedapplog.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
class g extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1210b;

    g(Context context, com.bytedance.embedapplog.d.b bVar, com.bytedance.embedapplog.b.h hVar, com.bytedance.embedapplog.b.i iVar) {
        super(context, bVar, hVar, iVar);
    }

    @Override // com.bytedance.embedapplog.a.j, com.bytedance.embedapplog.a.c
    long b() {
        return this.f1210b ? Long.MAX_VALUE : 0L;
    }

    @Override // com.bytedance.embedapplog.a.j, com.bytedance.embedapplog.a.c
    public boolean d() {
        boolean zD = super.d();
        this.f1210b = zD;
        return zD;
    }
}
