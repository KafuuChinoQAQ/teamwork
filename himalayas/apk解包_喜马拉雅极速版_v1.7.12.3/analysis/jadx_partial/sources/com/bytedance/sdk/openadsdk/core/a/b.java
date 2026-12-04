package com.bytedance.sdk.openadsdk.core.a;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.y;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Context f1622b;
    protected final k c;
    protected final String d;
    protected final int e;
    protected WeakReference<View> f;
    protected WeakReference<View> g;
    protected com.bytedance.sdk.openadsdk.core.e.e h;
    protected a i;
    protected TTNativeAd j;
    protected com.bytedance.sdk.openadsdk.core.video.nativevideo.c k;
    protected boolean l = false;
    protected com.bytedance.sdk.openadsdk.downloadnew.core.a m;
    protected Map<String, Object> n;
    protected TTNativeExpressAd o;

    public interface a {
        void a(View view, int i);
    }

    public void a(com.bytedance.sdk.openadsdk.downloadnew.core.a aVar) {
        this.m = aVar;
    }

    public void a(TTNativeAd tTNativeAd) {
        this.j = tTNativeAd;
    }

    public void a(TTNativeExpressAd tTNativeExpressAd) {
        this.o = tTNativeExpressAd;
    }

    public void c(boolean z) {
        this.l = z;
    }

    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar) {
        this.k = cVar;
    }

    public b(Context context, k kVar, String str, int i) {
        this.f1622b = context;
        this.c = kVar;
        this.d = str;
        this.e = i;
    }

    public void a(a aVar) {
        this.i = aVar;
    }

    public void a(View view) {
        this.f = new WeakReference<>(view);
    }

    public void b(View view) {
        this.g = new WeakReference<>(view);
    }

    public void a(Map<String, Object> map) {
        this.n = map;
    }

    @Override // com.bytedance.sdk.openadsdk.core.a.c
    public void a(View view, int i, int i2, int i3, int i4) {
        k kVar;
        if (this.f1622b == null) {
            this.f1622b = n.a();
        }
        if (this.f1622b == null) {
            return;
        }
        long j = this.t;
        long j2 = this.u;
        WeakReference<View> weakReference = this.f;
        View view2 = weakReference == null ? null : weakReference.get();
        WeakReference<View> weakReference2 = this.g;
        this.h = a(i, i2, i3, i4, j, j2, view2, weakReference2 == null ? null : weakReference2.get());
        a aVar = this.i;
        if (aVar != null) {
            aVar.a(view, -1);
        }
        boolean zO = this.c.o();
        boolean zA = y.a(this.f1622b, this.c, this.e, this.j, this.o, zO ? this.d : ah.a(this.e), this.m, zO);
        if (zA || (kVar = this.c) == null || kVar.L() == null || this.c.L().c() != 2) {
            com.bytedance.sdk.openadsdk.c.d.a(this.f1622b, com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK, this.c, this.h, this.d, zA, this.n);
        }
    }

    protected com.bytedance.sdk.openadsdk.core.e.e a(int i, int i2, int i3, int i4, long j, long j2, View view, View view2) {
        return new com.bytedance.sdk.openadsdk.core.e.e.a().d(i).c(i2).b(i3).a(i4).b(j).a(j2).b(ai.a(view)).a(ai.a(view2)).c(ai.b(view)).d(ai.b(view2)).e(this.v).f(this.w).g(this.x).a();
    }
}
