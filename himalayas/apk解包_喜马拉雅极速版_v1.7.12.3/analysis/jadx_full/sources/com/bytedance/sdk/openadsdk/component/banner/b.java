package com.bytedance.sdk.openadsdk.component.banner;

import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.sdk.a.d.p;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.t;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile b f1472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WeakReference<Context> f1473b;
    private final o c = n.f();

    public interface a {
        void a();

        void a(com.bytedance.sdk.openadsdk.component.banner.a aVar);
    }

    private b(Context context) {
        this.f1473b = new WeakReference<>(context);
    }

    private void b(Context context) {
        this.f1473b = new WeakReference<>(context);
    }

    public static b a(Context context) {
        if (f1472a == null) {
            synchronized (b.class) {
                if (f1472a == null) {
                    f1472a = new b(context);
                }
            }
        } else {
            f1472a.b(context);
        }
        return f1472a;
    }

    void a(AdSlot adSlot, final a aVar) {
        this.c.a(adSlot, (l) null, 1, new o.b() { // from class: com.bytedance.sdk.openadsdk.component.banner.b.1
            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(int i, String str) {
                t.b("BannerAdManager", str + "  " + i);
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar2) {
                if (aVar2.c() == null || aVar2.c().isEmpty()) {
                    return;
                }
                k kVar = aVar2.c().get(0);
                if (kVar.W()) {
                    b.this.a(kVar, aVar);
                    return;
                }
                t.b("BannerAdManager", "Banner广告解析失败/广告为空");
                a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.a();
                }
            }
        });
    }

    public void a(final AdSlot adSlot, final TTAdNative.BannerAdListener bannerAdListener) {
        this.c.a(adSlot, (l) null, 1, new o.b() { // from class: com.bytedance.sdk.openadsdk.component.banner.b.2
            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(int i, String str) {
                bannerAdListener.onError(i, str);
                t.b("BannerAdManager", str + " " + i);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                if (aVar.c() != null && !aVar.c().isEmpty()) {
                    k kVar = aVar.c().get(0);
                    if (kVar.W()) {
                        b.this.a(kVar, new a() { // from class: com.bytedance.sdk.openadsdk.component.banner.b.2.1
                            @Override // com.bytedance.sdk.openadsdk.component.banner.b.a
                            public void a(com.bytedance.sdk.openadsdk.component.banner.a aVar2) {
                                if (b.this.f1473b.get() != null) {
                                    bannerAdListener.onBannerAdLoad(new e((Context) b.this.f1473b.get(), aVar2, adSlot));
                                }
                            }

                            @Override // com.bytedance.sdk.openadsdk.component.banner.b.a
                            public void a() {
                                bannerAdListener.onError(-5, g.a(-5));
                            }
                        });
                        return;
                    } else {
                        t.b("BannerAdManager", "Banner广告解析失败");
                        bannerAdListener.onError(-4, g.a(-4));
                        return;
                    }
                }
                t.b("BannerAdManager", "Banner广告解析失败/广告为空");
                bannerAdListener.onError(-4, g.a(-4));
            }
        });
    }

    private Context a() {
        WeakReference<Context> weakReference = this.f1473b;
        return (weakReference == null || weakReference.get() == null) ? n.a() : this.f1473b.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final k kVar, final a aVar) {
        com.bytedance.sdk.openadsdk.g.e.a(a()).g().a(kVar.C().get(0).a(), new com.bytedance.sdk.a.b.d.InterfaceC0051d() { // from class: com.bytedance.sdk.openadsdk.component.banner.b.3
            @Override // com.bytedance.sdk.a.b.d.InterfaceC0051d
            public void a() {
            }

            @Override // com.bytedance.sdk.a.d.p.a
            public void a(p<Bitmap> pVar) {
            }

            @Override // com.bytedance.sdk.a.b.d.InterfaceC0051d
            public void b() {
            }

            @Override // com.bytedance.sdk.a.b.d.InterfaceC0051d
            public void a(com.bytedance.sdk.a.b.d.c cVar, boolean z) {
                if (cVar != null && cVar.a() != null) {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.a(new com.bytedance.sdk.openadsdk.component.banner.a(cVar.a(), kVar));
                        return;
                    }
                    return;
                }
                a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.a();
                }
            }

            @Override // com.bytedance.sdk.a.d.p.a
            public void b(p<Bitmap> pVar) {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a();
                }
            }
        });
    }
}
