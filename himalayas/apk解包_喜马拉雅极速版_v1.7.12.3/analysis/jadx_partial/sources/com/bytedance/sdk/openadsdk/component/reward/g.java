package com.bytedance.sdk.openadsdk.component.reward;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.e.r;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile g f1529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1530b;
    private AtomicBoolean d = new AtomicBoolean(false);
    private List<a> e = Collections.synchronizedList(new ArrayList());
    private ExecutorService f = Executors.newSingleThreadExecutor();
    private final BroadcastReceiver g = new BroadcastReceiver() { // from class: com.bytedance.sdk.openadsdk.component.reward.g.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) || w.c(g.this.f1530b) == 0) {
                return;
            }
            Iterator it = g.this.e.iterator();
            while (it.hasNext()) {
                g.this.f.execute((Runnable) it.next());
                it.remove();
            }
        }
    };
    private final o c = n.f();

    public static g a(Context context) {
        if (f1529a == null) {
            synchronized (g.class) {
                if (f1529a == null) {
                    f1529a = new g(context);
                }
            }
        }
        return f1529a;
    }

    private g(Context context) {
        this.f1530b = context == null ? n.a() : context.getApplicationContext();
        c();
    }

    public void a() {
        AdSlot adSlotB = e.a(this.f1530b).b();
        if (adSlotB == null || TextUtils.isEmpty(adSlotB.getCodeId()) || e.a(this.f1530b).c(adSlotB.getCodeId()) != null) {
            return;
        }
        b(adSlotB);
    }

    public void a(AdSlot adSlot) {
        e.a(this.f1530b).b(adSlot);
    }

    public void b() {
        try {
            e.a(this.f1530b).a();
        } catch (Throwable unused) {
        }
    }

    public void a(AdSlot adSlot, TTAdNative.RewardVideoAdListener rewardVideoAdListener) {
        t.b("RewardVideoLoadManager", "load reward vide: " + String.valueOf(adSlot));
        e.a(this.f1530b).a(adSlot);
        a(adSlot, false, rewardVideoAdListener);
    }

    public void b(AdSlot adSlot) {
        t.b("RewardVideoLoadManager", "preload reward video: " + String.valueOf(adSlot));
        a(adSlot, true, null);
    }

    private void a(AdSlot adSlot, boolean z, TTAdNative.RewardVideoAdListener rewardVideoAdListener) {
        if (z) {
            b(adSlot, true, rewardVideoAdListener);
            return;
        }
        k kVarC = e.a(this.f1530b).c(adSlot.getCodeId());
        if (kVarC != null) {
            r rVarW = kVarC.w();
            if (rVarW != null && !TextUtils.isEmpty(rVarW.i())) {
                com.bytedance.sdk.openadsdk.core.h.a.a().b(kVarC);
            }
            j jVar = new j(this.f1530b, kVarC, adSlot);
            jVar.a(e.a(this.f1530b).a(kVarC));
            com.bytedance.sdk.openadsdk.c.d.a(kVarC);
            if (rewardVideoAdListener != null) {
                rewardVideoAdListener.onRewardVideoAdLoad(jVar);
                rewardVideoAdListener.onRewardVideoCached();
            }
            t.b("RewardVideoLoadManager", "get cache data success");
            return;
        }
        b(adSlot, false, rewardVideoAdListener);
    }

    private void b(final AdSlot adSlot, final boolean z, final TTAdNative.RewardVideoAdListener rewardVideoAdListener) {
        l lVar = new l();
        lVar.f1677b = z ? 2 : 1;
        if (n.h().i(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f) {
            lVar.e = 2;
        }
        this.c.a(adSlot, lVar, 7, new o.b() { // from class: com.bytedance.sdk.openadsdk.component.reward.g.1
            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(int i, String str) {
                TTAdNative.RewardVideoAdListener rewardVideoAdListener2;
                if (z || (rewardVideoAdListener2 = rewardVideoAdListener) == null) {
                    return;
                }
                rewardVideoAdListener2.onError(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                TTAdNative.RewardVideoAdListener rewardVideoAdListener2;
                TTAdNative.RewardVideoAdListener rewardVideoAdListener3;
                TTAdNative.RewardVideoAdListener rewardVideoAdListener4;
                if (aVar.c() != null && !aVar.c().isEmpty()) {
                    t.b("RewardVideoLoadManager", "get material data success: " + z);
                    final k kVar = aVar.c().get(0);
                    try {
                        if (kVar.z() != null && !TextUtils.isEmpty(kVar.z().a())) {
                            String strA = kVar.z().a();
                            com.bytedance.sdk.openadsdk.g.b bVar = new com.bytedance.sdk.openadsdk.g.b(true);
                            bVar.a(adSlot.getCodeId());
                            bVar.a(7);
                            bVar.c(kVar.J());
                            bVar.d(kVar.M());
                            bVar.b(ah.h(kVar.M()));
                            com.bytedance.sdk.openadsdk.g.e.a(g.this.f1530b).g().a(strA, bVar);
                        }
                        r rVarW = kVar.w();
                        if (rVarW != null && !TextUtils.isEmpty(rVarW.i())) {
                            com.bytedance.sdk.openadsdk.core.h.a.a().b(kVar);
                        }
                    } catch (Throwable unused) {
                    }
                    final j jVar = new j(g.this.f1530b, kVar, adSlot);
                    if (!z && (rewardVideoAdListener4 = rewardVideoAdListener) != null) {
                        rewardVideoAdListener4.onRewardVideoAdLoad(jVar);
                        if (kVar != null && kVar.o() && kVar.c() == 1) {
                            rewardVideoAdListener.onRewardVideoCached();
                        }
                    }
                    if (kVar.W()) {
                        if (!z || n.h().r(adSlot.getCodeId()).d != 1) {
                            e.a(g.this.f1530b).a(kVar, new e.a<Object>() { // from class: com.bytedance.sdk.openadsdk.component.reward.g.1.1
                                @Override // com.bytedance.sdk.openadsdk.component.reward.e.a
                                public void a(boolean z2, Object obj) {
                                    t.b("RewardVideoLoadManager", "download video file: " + z2 + ", preload: " + z);
                                    if (z2) {
                                        jVar.a(e.a(g.this.f1530b).a(kVar));
                                    }
                                    if (z) {
                                        if (z2) {
                                            e.a(g.this.f1530b).a(adSlot, kVar);
                                        }
                                    } else {
                                        com.bytedance.sdk.openadsdk.c.d.a(kVar);
                                        if (!z2 || rewardVideoAdListener == null) {
                                            return;
                                        }
                                        rewardVideoAdListener.onRewardVideoCached();
                                    }
                                }
                            });
                            return;
                        } else {
                            if (w.d(g.this.f1530b)) {
                                return;
                            }
                            g gVar = g.this;
                            gVar.a(gVar.new a(kVar, adSlot));
                            return;
                        }
                    }
                    if (z || (rewardVideoAdListener3 = rewardVideoAdListener) == null) {
                        return;
                    }
                    rewardVideoAdListener3.onError(-4, com.bytedance.sdk.openadsdk.core.g.a(-4));
                    return;
                }
                if (z || (rewardVideoAdListener2 = rewardVideoAdListener) == null) {
                    return;
                }
                rewardVideoAdListener2.onError(-3, com.bytedance.sdk.openadsdk.core.g.a(-3));
            }
        });
    }

    public void a(String str) {
        e.a(this.f1530b).a(str);
    }

    public AdSlot b(String str) {
        return e.a(this.f1530b).b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(a aVar) {
        if (aVar == null) {
            return;
        }
        if (this.e.size() >= 1) {
            this.e.remove(0);
        }
        this.e.add(aVar);
    }

    private void c() {
        if (this.d.get()) {
            return;
        }
        this.d.set(true);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        try {
            this.f1530b.registerReceiver(this.g, intentFilter);
        } catch (Exception unused) {
        }
    }

    private void d() {
        if (this.d.get()) {
            this.d.set(false);
            try {
                this.f1530b.unregisterReceiver(this.g);
            } catch (Exception unused) {
            }
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        d();
    }

    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        k f1536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        AdSlot f1537b;

        a(k kVar, AdSlot adSlot) {
            this.f1536a = kVar;
            this.f1537b = adSlot;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.a(g.this.f1530b).a(this.f1536a, new e.a<Object>() { // from class: com.bytedance.sdk.openadsdk.component.reward.g.a.1
                @Override // com.bytedance.sdk.openadsdk.component.reward.e.a
                public void a(boolean z, Object obj) {
                    if (z) {
                        e.a(g.this.f1530b).a(a.this.f1537b, a.this.f1536a);
                    }
                }
            });
        }
    }
}
