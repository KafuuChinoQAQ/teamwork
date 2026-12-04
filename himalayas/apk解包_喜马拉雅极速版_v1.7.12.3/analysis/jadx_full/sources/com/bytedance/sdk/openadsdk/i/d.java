package com.bytedance.sdk.openadsdk.i;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile d f2205a;

    @Override // com.bytedance.sdk.openadsdk.i.a
    public void a() {
    }

    @Override // com.bytedance.sdk.openadsdk.i.a
    public void a(String str) {
    }

    @Override // com.bytedance.sdk.openadsdk.i.a
    public void a(String str, List<String> list, boolean z) {
    }

    public static d b() {
        if (f2205a == null) {
            synchronized (d.class) {
                if (f2205a == null) {
                    f2205a = new d();
                }
            }
        }
        return f2205a;
    }

    private d() {
    }
}
