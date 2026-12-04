package com.bytedance.sdk.openadsdk.component.splash;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.utils.ah;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d extends com.bytedance.sdk.openadsdk.core.video.b.a {
    private boolean i;

    @Override // com.bytedance.sdk.openadsdk.core.video.b.a
    protected int a() {
        return 3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.a
    protected void c() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.a
    protected void d() {
    }

    d(Context context, ViewGroup viewGroup, k kVar) {
        super(context, viewGroup, kVar);
        this.i = false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.a
    protected void a(int i, int i2) {
        if (this.f1833b == null || i == 308) {
            return;
        }
        boolean z = z();
        String str = z ? "play_error" : "play_start_error";
        Map<String, Object> mapA = ah.a(this.f1833b, i, i2, t());
        if (z) {
            mapA.put("duration", Long.valueOf(o()));
            mapA.put("percent", Integer.valueOf(q()));
            mapA.put("buffers_time", Long.valueOf(n()));
        }
        com.bytedance.sdk.openadsdk.c.d.k(this.f1832a.get(), this.f1833b, "splash_ad", str, mapA);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.a
    protected void b() {
        if (this.i) {
            return;
        }
        this.i = true;
        com.bytedance.sdk.openadsdk.c.d.a(this.f1832a.get(), this.f1833b, "splash_ad", "feed_over", this.c, 100, B());
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.a
    protected void e() {
        com.bytedance.sdk.openadsdk.c.d.j(this.f1832a.get(), this.f1833b, "splash_ad", "feed_play", A());
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.a
    protected void f() {
        com.bytedance.sdk.openadsdk.c.d.j(this.f1832a.get(), this.f1833b, "splash_ad", "feed_play", A());
    }
}
