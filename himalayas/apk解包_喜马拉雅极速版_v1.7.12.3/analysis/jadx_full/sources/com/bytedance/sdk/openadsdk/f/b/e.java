package com.bytedance.sdk.openadsdk.f.b;

/* JADX INFO: loaded from: classes.dex */
class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile e f2069a;

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void a() {
    }

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void a(com.bytedance.sdk.openadsdk.f.a.b bVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void a(com.bytedance.sdk.openadsdk.f.a.b bVar, boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void b() {
    }

    public static e c() {
        if (f2069a == null) {
            synchronized (e.class) {
                if (f2069a == null) {
                    f2069a = new e();
                }
            }
        }
        return f2069a;
    }

    private e() {
    }
}
