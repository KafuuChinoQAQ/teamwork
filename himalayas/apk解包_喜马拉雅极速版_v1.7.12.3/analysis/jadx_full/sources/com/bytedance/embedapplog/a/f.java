package com.bytedance.embedapplog.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
class f extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1209b;

    f(Context context, com.bytedance.embedapplog.b.i iVar, com.bytedance.embedapplog.d.b bVar) {
        super(context, iVar, bVar);
    }

    @Override // com.bytedance.embedapplog.a.h, com.bytedance.embedapplog.a.c
    long b() {
        return this.f1209b ? Long.MAX_VALUE : 0L;
    }

    @Override // com.bytedance.embedapplog.a.h, com.bytedance.embedapplog.a.c
    public boolean d() {
        boolean zD = super.d();
        this.f1209b = zD;
        return zD;
    }
}
