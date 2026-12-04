package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.utils.ah;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f extends com.bytedance.sdk.openadsdk.core.video.b.a {
    @Override // com.bytedance.sdk.openadsdk.core.video.b.a
    protected int a() {
        return 1;
    }

    public f(Context context, ViewGroup viewGroup, k kVar) {
        super(context, viewGroup, kVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.a
    protected void a(int i, int i2) {
        if (this.f1833b == null) {
            return;
        }
        boolean z = z();
        String str = z ? "play_error" : "play_start_error";
        Map<String, Object> mapA = ah.a(this.f1833b, i, i2, t());
        mapA.put("play_type", Integer.valueOf(ah.a(this, this.g)));
        if (z) {
            mapA.put("duration", Long.valueOf(o()));
            mapA.put("percent", Integer.valueOf(q()));
            mapA.put("buffers_time", Long.valueOf(n()));
        }
        com.bytedance.sdk.openadsdk.c.d.k(this.f1832a.get(), this.f1833b, "rewarded_video", str, mapA);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.a
    protected void b() {
        Map<String, Object> mapB = B();
        mapB.put("play_type", Integer.valueOf(ah.a(this, this.g)));
        com.bytedance.sdk.openadsdk.c.d.a(this.f1832a.get(), this.f1833b, "rewarded_video", "feed_over", this.c, 100, mapB);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.a
    protected void c() {
        Map<String, Object> mapB = B();
        mapB.put("play_type", Integer.valueOf(ah.a(this, this.g)));
        com.bytedance.sdk.openadsdk.c.d.a(this.f1832a.get(), this.f1833b, "rewarded_video", "play_pause", o(), q(), mapB);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.a
    protected void d() {
        Map<String, Object> mapB = B();
        mapB.put("play_type", Integer.valueOf(ah.a(this, this.g)));
        com.bytedance.sdk.openadsdk.c.d.a(this.f1832a.get(), this.f1833b, "rewarded_video", "continue_play", this.h, q(), mapB);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.a
    protected void e() {
        Map<String, Object> mapA = A();
        mapA.put("play_type", Integer.valueOf(ah.a(this, this.g)));
        com.bytedance.sdk.openadsdk.c.d.j(this.f1832a.get(), this.f1833b, "rewarded_video", "feed_play", mapA);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.a
    protected void f() {
        Map<String, Object> mapA = A();
        mapA.put("play_type", Integer.valueOf(ah.a(this, this.g)));
        com.bytedance.sdk.openadsdk.c.d.j(this.f1832a.get(), this.f1833b, "rewarded_video", "feed_play", mapA);
    }
}
