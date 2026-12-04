package com.bytedance.sdk.openadsdk.h.e;

import com.bytedance.sdk.a.d.h;
import com.bytedance.sdk.a.d.k;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.bytedance.sdk.a.g.a f2150a;

    public d() {
        this.f2150a = com.bytedance.sdk.openadsdk.g.e.a();
        if (this.f2150a == null) {
            this.f2150a = new k();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.h.e.b
    public a a(f fVar) throws IOException, com.bytedance.sdk.a.f.a {
        e eVar = new e(fVar.f2151a, fVar.f2152b);
        if (fVar.c != -1) {
            eVar.setRetryPolicy(new h().fh((int) fVar.c));
        }
        return new g(this.f2150a.performRequest(eVar, fVar.e), fVar);
    }
}
