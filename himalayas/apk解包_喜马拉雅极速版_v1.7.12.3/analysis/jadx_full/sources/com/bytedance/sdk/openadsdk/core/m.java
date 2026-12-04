package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.bytedance.sdk.openadsdk.utils.ah;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.core.e.k f1771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.downloadnew.core.a f1772b;
    private final Context c;
    private final TTNativeAd d;
    private String e;

    public m(Context context, TTNativeAd tTNativeAd, com.bytedance.sdk.openadsdk.core.e.k kVar, String str) {
        this.e = "embeded_ad";
        this.d = tTNativeAd;
        this.f1771a = kVar;
        this.c = context;
        this.e = str;
        if (this.f1771a.y() == 4) {
            this.f1772b = com.bytedance.sdk.openadsdk.downloadnew.a.a(this.c, this.f1771a, this.e);
        }
    }

    public void a(Activity activity) {
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.f1772b;
        if (aVar != null) {
            aVar.a(activity);
        }
    }

    public com.bytedance.sdk.openadsdk.downloadnew.core.a a() {
        return this.f1772b;
    }

    public void a(ViewGroup viewGroup, List<View> list, List<View> list2, View view, final TTNativeAd.AdInteractionListener adInteractionListener) {
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.f1772b;
        if (aVar != null) {
            aVar.b();
        }
        com.bytedance.sdk.openadsdk.c.d.a(this.f1771a);
        EmptyView emptyViewA = a(viewGroup);
        if (emptyViewA == null) {
            emptyViewA = new EmptyView(this.c, viewGroup);
            viewGroup.addView(emptyViewA);
        }
        emptyViewA.a();
        emptyViewA.setRefClickViews(list);
        emptyViewA.setRefCreativeViews(list2);
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar2 = this.f1772b;
        if (aVar2 != null) {
            aVar2.a(emptyViewA);
        }
        Context context = this.c;
        com.bytedance.sdk.openadsdk.core.e.k kVar = this.f1771a;
        String str = this.e;
        com.bytedance.sdk.openadsdk.core.a.b bVar = new com.bytedance.sdk.openadsdk.core.a.b(context, kVar, str, ah.a(str));
        bVar.a(viewGroup);
        bVar.b(view);
        bVar.a(this.f1772b);
        bVar.a(this.d);
        bVar.a(new com.bytedance.sdk.openadsdk.core.a.b.a() { // from class: com.bytedance.sdk.openadsdk.core.m.1
            @Override // com.bytedance.sdk.openadsdk.core.a.b.a
            public void a(View view2, int i) {
                TTNativeAd.AdInteractionListener adInteractionListener2 = adInteractionListener;
                if (adInteractionListener2 != null) {
                    adInteractionListener2.onAdClicked(view2, m.this.d);
                }
            }
        });
        Context context2 = this.c;
        com.bytedance.sdk.openadsdk.core.e.k kVar2 = this.f1771a;
        String str2 = this.e;
        com.bytedance.sdk.openadsdk.core.a.a aVar3 = new com.bytedance.sdk.openadsdk.core.a.a(context2, kVar2, str2, ah.a(str2));
        aVar3.a(viewGroup);
        aVar3.b(view);
        aVar3.a(this.f1772b);
        aVar3.a(this.d);
        aVar3.a(new com.bytedance.sdk.openadsdk.core.a.b.a() { // from class: com.bytedance.sdk.openadsdk.core.m.2
            @Override // com.bytedance.sdk.openadsdk.core.a.b.a
            public void a(View view2, int i) {
                TTNativeAd.AdInteractionListener adInteractionListener2 = adInteractionListener;
                if (adInteractionListener2 != null) {
                    adInteractionListener2.onAdCreativeClick(view2, m.this.d);
                }
            }
        });
        emptyViewA.a(list, bVar);
        emptyViewA.a(list2, aVar3);
        emptyViewA.setCallback(new EmptyView.a() { // from class: com.bytedance.sdk.openadsdk.core.m.3
            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(boolean z) {
                if (m.this.f1772b != null) {
                    if (z) {
                        m.this.f1772b.b();
                    } else {
                        m.this.f1772b.c();
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a() {
                if (m.this.f1772b != null) {
                    m.this.f1772b.a();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void b() {
                if (m.this.f1772b != null) {
                    m.this.f1772b.d();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(View view2) {
                com.bytedance.sdk.openadsdk.c.d.a(m.this.c, m.this.f1771a, m.this.e, (Map<String, Object>) null);
                TTNativeAd.AdInteractionListener adInteractionListener2 = adInteractionListener;
                if (adInteractionListener2 != null) {
                    adInteractionListener2.onAdShow(m.this.d);
                }
                if (m.this.f1771a.R()) {
                    ah.a(m.this.f1771a, view2);
                }
            }
        });
        emptyViewA.setNeedCheckingShow(true);
    }

    private EmptyView a(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof EmptyView) {
                return (EmptyView) childAt;
            }
        }
        return null;
    }

    public void a(TTAppDownloadListener tTAppDownloadListener) {
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.f1772b;
        if (aVar != null) {
            aVar.a(tTAppDownloadListener);
        }
    }
}
