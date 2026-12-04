package com.bytedance.sdk.openadsdk.c;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class m extends b<com.bytedance.sdk.openadsdk.f.b.c.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AtomicBoolean f1456a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1457b;

    @Override // com.bytedance.sdk.openadsdk.c.b
    public void b() {
    }

    public m(boolean z) {
        this.f1457b = true;
        this.f1457b = z;
    }

    @Override // com.bytedance.sdk.openadsdk.c.b
    public void a() {
        if (this.f1456a.getAndSet(true)) {
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.c.a.a(this.f1457b);
    }

    @Override // com.bytedance.sdk.openadsdk.c.b
    public void a(com.bytedance.sdk.openadsdk.f.b.c.a aVar) {
        if (this.f1456a.get()) {
            com.bytedance.sdk.openadsdk.multipro.c.a.a(aVar.a(), this.f1457b);
        }
    }
}
