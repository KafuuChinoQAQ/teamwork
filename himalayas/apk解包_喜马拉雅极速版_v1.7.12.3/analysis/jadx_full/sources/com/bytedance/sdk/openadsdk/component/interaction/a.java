package com.bytedance.sdk.openadsdk.component.interaction;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.j;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f1494a = n.f();

    public static a a() {
        return new a();
    }

    private a() {
    }

    public void a(final Context context, AdSlot adSlot, final TTAdNative.InteractionAdListener interactionAdListener) {
        this.f1494a.a(adSlot, (l) null, 2, new o.b() { // from class: com.bytedance.sdk.openadsdk.component.interaction.a.1
            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(int i, String str) {
                interactionAdListener.onError(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                if (aVar.c() != null && !aVar.c().isEmpty()) {
                    k kVar = aVar.c().get(0);
                    if (kVar.W()) {
                        final b bVar = new b(context, kVar);
                        bVar.a(new j() { // from class: com.bytedance.sdk.openadsdk.component.interaction.a.1.1
                            @Override // com.bytedance.sdk.openadsdk.core.j
                            public void a() {
                                interactionAdListener.onInteractionAdLoad(bVar);
                            }

                            @Override // com.bytedance.sdk.openadsdk.core.j
                            public void b() {
                                interactionAdListener.onError(-6, g.a(-6));
                            }
                        });
                        return;
                    } else {
                        interactionAdListener.onError(-4, g.a(-4));
                        return;
                    }
                }
                interactionAdListener.onError(-3, g.a(-3));
            }
        });
    }
}
