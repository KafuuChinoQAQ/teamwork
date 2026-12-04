package com.bytedance.sdk.openadsdk.component.a;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ah;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile a f1460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f1461b = n.f();

    public static a a() {
        if (f1460a == null) {
            synchronized (a.class) {
                if (f1460a == null) {
                    f1460a = new a();
                }
            }
        }
        return f1460a;
    }

    private a() {
    }

    public void a(final Context context, final AdSlot adSlot, final TTAdNative.FeedAdListener feedAdListener) {
        this.f1461b.a(adSlot, (l) null, 5, new o.b() { // from class: com.bytedance.sdk.openadsdk.component.a.a.1
            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(int i, String str) {
                feedAdListener.onError(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                if (aVar.c() != null && !aVar.c().isEmpty()) {
                    List<k> listC = aVar.c();
                    ArrayList arrayList = new ArrayList(listC.size());
                    for (k kVar : listC) {
                        if (kVar.W()) {
                            arrayList.add(new c(context, kVar, 5, adSlot));
                        }
                        if (kVar.N() == 5 && kVar.w() != null && kVar.w().g() != null) {
                            int iD = ah.d(kVar.M());
                            if (n.h().a(String.valueOf(iD)) && n.h().q(String.valueOf(iD))) {
                                com.bytedance.sdk.openadsdk.h.f.a.a().a(new com.bytedance.sdk.openadsdk.h.f.b().a(kVar.w().g()).a(204800).b(kVar.w().j()));
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        feedAdListener.onFeedAdLoad(arrayList);
                        return;
                    } else {
                        feedAdListener.onError(-4, g.a(-4));
                        return;
                    }
                }
                feedAdListener.onError(-3, g.a(-3));
            }
        });
    }

    public void a(final Context context, AdSlot adSlot, final TTAdNative.DrawFeedAdListener drawFeedAdListener) {
        this.f1461b.a(adSlot, (l) null, 9, new o.b() { // from class: com.bytedance.sdk.openadsdk.component.a.a.2
            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(int i, String str) {
                drawFeedAdListener.onError(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                if (aVar.c() != null && !aVar.c().isEmpty()) {
                    List<k> listC = aVar.c();
                    ArrayList arrayList = new ArrayList(listC.size());
                    for (k kVar : listC) {
                        if (kVar.W()) {
                            arrayList.add(new b(context, kVar, 9));
                        }
                        if (kVar.N() == 5 || kVar.N() == 15) {
                            if (kVar.w() != null && kVar.w().g() != null) {
                                int iD = ah.d(kVar.M());
                                if (n.h().a(String.valueOf(iD)) && n.h().q(String.valueOf(iD))) {
                                    com.bytedance.sdk.openadsdk.h.f.a.a().a(new com.bytedance.sdk.openadsdk.h.f.b().a(kVar.w().g()).a(512000).b(kVar.w().j()));
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        drawFeedAdListener.onDrawFeedAdLoad(arrayList);
                        return;
                    } else {
                        drawFeedAdListener.onError(-4, g.a(-4));
                        return;
                    }
                }
                drawFeedAdListener.onError(-3, g.a(-3));
            }
        });
    }
}
