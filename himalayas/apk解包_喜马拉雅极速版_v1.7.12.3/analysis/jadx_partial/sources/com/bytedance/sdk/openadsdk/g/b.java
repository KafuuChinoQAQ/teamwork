package com.bytedance.sdk.openadsdk.g;

import android.graphics.Bitmap;
import com.bytedance.sdk.a.d.p;
import com.bytedance.sdk.openadsdk.core.g;
import com.tencent.smtt.sdk.TbsListener;

/* JADX INFO: loaded from: classes.dex */
public class b implements com.bytedance.sdk.a.b.d.InterfaceC0051d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.f.a.d f2094b;

    @Override // com.bytedance.sdk.a.b.d.InterfaceC0051d
    public void a() {
    }

    @Override // com.bytedance.sdk.a.d.p.a
    public void a(p<Bitmap> pVar) {
    }

    @Override // com.bytedance.sdk.a.b.d.InterfaceC0051d
    public void b() {
    }

    public void a(String str) {
        com.bytedance.sdk.openadsdk.f.a.d dVar;
        if (!this.f2093a || (dVar = this.f2094b) == null) {
            return;
        }
        dVar.c(str);
    }

    public void a(int i) {
        com.bytedance.sdk.openadsdk.f.a.d dVar;
        if (!this.f2093a || (dVar = this.f2094b) == null) {
            return;
        }
        dVar.a(i);
    }

    public void b(String str) {
        com.bytedance.sdk.openadsdk.f.a.d dVar;
        if (!this.f2093a || (dVar = this.f2094b) == null) {
            return;
        }
        dVar.f(str);
    }

    public void c(String str) {
        com.bytedance.sdk.openadsdk.f.a.d dVar;
        if (!this.f2093a || (dVar = this.f2094b) == null) {
            return;
        }
        dVar.d(str);
    }

    public void d(String str) {
        com.bytedance.sdk.openadsdk.f.a.d dVar;
        if (!this.f2093a || (dVar = this.f2094b) == null) {
            return;
        }
        dVar.h(str);
    }

    public b(boolean z) {
        this.f2093a = z;
        if (this.f2093a) {
            this.f2094b = com.bytedance.sdk.openadsdk.f.a.d.b();
        }
    }

    @Override // com.bytedance.sdk.a.b.d.InterfaceC0051d
    public void a(com.bytedance.sdk.a.b.d.c cVar, boolean z) {
        if (!this.f2093a || this.f2094b == null) {
            return;
        }
        if (cVar == null || cVar.a() == null) {
            this.f2094b.b(TbsListener.ErrorCode.APK_PATH_ERROR).g(g.a(TbsListener.ErrorCode.APK_PATH_ERROR));
            com.bytedance.sdk.openadsdk.f.a.a().k(this.f2094b);
        }
    }

    @Override // com.bytedance.sdk.a.d.p.a
    public void b(p<Bitmap> pVar) {
        com.bytedance.sdk.openadsdk.f.a.d dVar;
        if (!this.f2093a || (dVar = this.f2094b) == null) {
            return;
        }
        dVar.b(TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM).g(g.a(TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM));
        com.bytedance.sdk.openadsdk.f.a.a().k(this.f2094b);
    }
}
