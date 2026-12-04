package com.bytedance.sdk.openadsdk.c;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class c extends b<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AtomicBoolean f1437a = new AtomicBoolean(false);

    @Override // com.bytedance.sdk.openadsdk.c.b
    public void b() {
    }

    @Override // com.bytedance.sdk.openadsdk.c.b
    public void a() {
        if (this.f1437a.getAndSet(true)) {
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.c.a.c();
    }

    @Override // com.bytedance.sdk.openadsdk.c.b
    public void a(a aVar) {
        if (this.f1437a.get()) {
            com.bytedance.sdk.openadsdk.multipro.c.a.a(aVar.a());
        }
    }
}
