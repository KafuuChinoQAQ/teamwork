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
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile c f1512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1513b;
    private AtomicBoolean d = new AtomicBoolean(false);
    private List<a> e = Collections.synchronizedList(new ArrayList());
    private ExecutorService f = Executors.newSingleThreadExecutor();
    private final BroadcastReceiver g = new BroadcastReceiver() { // from class: com.bytedance.sdk.openadsdk.component.reward.c.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) || w.c(c.this.f1513b) == 0) {
                return;
            }
            Iterator it = c.this.e.iterator();
            while (it.hasNext()) {
                c.this.f.execute((Runnable) it.next());
                it.remove();
            }
        }
    };
    private final o c = n.f();

    public static c a(Context context) {
        if (f1512a == null) {
            synchronized (c.class) {
                if (f1512a == null) {
                    f1512a = new c(context);
                }
            }
        }
        return f1512a;
    }

    private c(Context context) {
        this.f1513b = context == null ? n.a() : context.getApplicationContext();
        c();
    }

    public void a() {
        try {
            com.bytedance.sdk.openadsdk.component.reward.a.a(this.f1513b).a();
        } catch (Throwable unused) {
        }
    }

    public void b() {
        AdSlot adSlotB = com.bytedance.sdk.openadsdk.component.reward.a.a(this.f1513b).b();
        if (adSlotB == null || TextUtils.isEmpty(adSlotB.getCodeId()) || com.bytedance.sdk.openadsdk.component.reward.a.a(this.f1513b).c(adSlotB.getCodeId()) != null) {
            return;
        }
        b(adSlotB);
    }

    public void a(AdSlot adSlot) {
        com.bytedance.sdk.openadsdk.component.reward.a.a(this.f1513b).b(adSlot);
    }

    public void a(AdSlot adSlot, TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener) {
        t.b("FullScreenVideoLoadManager", "load full screen video: " + String.valueOf(adSlot));
        com.bytedance.sdk.openadsdk.component.reward.a.a(this.f1513b).a(adSlot);
        a(adSlot, false, fullScreenVideoAdListener);
    }

    public void b(AdSlot adSlot) {
        t.b("FullScreenVideoLoadManager", "preload full screen video: " + String.valueOf(adSlot));
        a(adSlot, true, null);
    }

    private void a(AdSlot adSlot, boolean z, TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener) {
        if (z) {
            b(adSlot, true, fullScreenVideoAdListener);
            return;
        }
        k kVarC = com.bytedance.sdk.openadsdk.component.reward.a.a(this.f1513b).c(adSlot.getCodeId());
        if (kVarC != null) {
            r rVarW = kVarC.w();
            if (rVarW != null && !TextUtils.isEmpty(rVarW.i())) {
                com.bytedance.sdk.openadsdk.core.h.a.a().b(kVarC);
            }
            i iVar = new i(this.f1513b, kVarC, adSlot);
            iVar.a(com.bytedance.sdk.openadsdk.component.reward.a.a(this.f1513b).a(kVarC));
            com.bytedance.sdk.openadsdk.c.d.a(kVarC);
            if (fullScreenVideoAdListener != null) {
                fullScreenVideoAdListener.onFullScreenVideoAdLoad(iVar);
                fullScreenVideoAdListener.onFullScreenVideoCached();
            }
            t.b("FullScreenVideoLoadManager", "get cache data success");
            return;
        }
        b(adSlot, false, fullScreenVideoAdListener);
    }

    private void b(final AdSlot adSlot, final boolean z, final TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener) {
        l lVar = new l();
        lVar.c = z ? 2 : 1;
        if (n.h().i(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f) {
            lVar.e = 2;
        }
        this.c.a(adSlot, lVar, 8, new o.b() { // from class: com.bytedance.sdk.openadsdk.component.reward.c.1
            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(int i, String str) {
                TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener2;
                if (z || (fullScreenVideoAdListener2 = fullScreenVideoAdListener) == null) {
                    return;
                }
                fullScreenVideoAdListener2.onError(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener2;
                TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener3;
                TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener4;
                if (aVar.c() != null && !aVar.c().isEmpty()) {
                    t.b("FullScreenVideoLoadManager", "get material data success: " + z);
                    final k kVar = aVar.c().get(0);
                    try {
                        if (kVar.z() != null && !TextUtils.isEmpty(kVar.z().a())) {
                            String strA = kVar.z().a();
                            com.bytedance.sdk.openadsdk.g.b bVar = new com.bytedance.sdk.openadsdk.g.b(true);
                            bVar.a(adSlot.getCodeId());
                            bVar.a(8);
                            bVar.c(kVar.J());
                            bVar.d(kVar.M());
                            bVar.b(ah.h(kVar.M()));
                            com.bytedance.sdk.openadsdk.g.e.a(c.this.f1513b).g().a(strA, bVar);
                        }
                        r rVarW = kVar.w();
                        if (rVarW != null && !TextUtils.isEmpty(rVarW.i())) {
                            com.bytedance.sdk.openadsdk.core.h.a.a().b(kVar);
                        }
                    } catch (Throwable unused) {
                    }
                    final i iVar = new i(c.this.f1513b, kVar, adSlot);
                    if (!z && (fullScreenVideoAdListener4 = fullScreenVideoAdListener) != null) {
                        fullScreenVideoAdListener4.onFullScreenVideoAdLoad(iVar);
                        if (kVar != null && kVar.c() == 1 && kVar.o()) {
                            fullScreenVideoAdListener.onFullScreenVideoCached();
                        }
                    }
                    if (kVar.W()) {
                        if (!z || n.h().r(adSlot.getCodeId()).d != 1) {
                            com.bytedance.sdk.openadsdk.component.reward.a.a(c.this.f1513b).a(kVar, new com.bytedance.sdk.openadsdk.component.reward.a.InterfaceC0055a<Object>() { // from class: com.bytedance.sdk.openadsdk.component.reward.c.1.1
                                @Override // com.bytedance.sdk.openadsdk.component.reward.a.InterfaceC0055a
                                public void a(boolean z2, Object obj) {
                                    t.b("FullScreenVideoLoadManager", "download video file: " + z2 + ", preload: " + z);
                                    if (z2) {
                                        iVar.a(com.bytedance.sdk.openadsdk.component.reward.a.a(c.this.f1513b).a(kVar));
                                    }
                                    if (z) {
                                        if (z2) {
                                            com.bytedance.sdk.openadsdk.component.reward.a.a(c.this.f1513b).a(adSlot, kVar);
                                        }
                                    } else {
                                        com.bytedance.sdk.openadsdk.c.d.a(kVar);
                                        if (!z2 || fullScreenVideoAdListener == null) {
                                            return;
                                        }
                                        fullScreenVideoAdListener.onFullScreenVideoCached();
                                    }
                                }
                            });
                            return;
                        } else {
                            if (w.d(c.this.f1513b)) {
                                return;
                            }
                            c cVar = c.this;
                            cVar.a(cVar.new a(kVar, adSlot));
                            return;
                        }
                    }
                    if (z || (fullScreenVideoAdListener3 = fullScreenVideoAdListener) == null) {
                        return;
                    }
                    fullScreenVideoAdListener3.onError(-4, com.bytedance.sdk.openadsdk.core.g.a(-4));
                    return;
                }
                if (z || (fullScreenVideoAdListener2 = fullScreenVideoAdListener) == null) {
                    return;
                }
                fullScreenVideoAdListener2.onError(-3, com.bytedance.sdk.openadsdk.core.g.a(-3));
            }
        });
    }

    public void a(String str) {
        com.bytedance.sdk.openadsdk.component.reward.a.a(this.f1513b).a(str);
    }

    public AdSlot b(String str) {
        return com.bytedance.sdk.openadsdk.component.reward.a.a(this.f1513b).b(str);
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
            this.f1513b.registerReceiver(this.g, intentFilter);
        } catch (Exception unused) {
        }
    }

    private void d() {
        if (this.d.get()) {
            this.d.set(false);
            try {
                this.f1513b.unregisterReceiver(this.g);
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
        k f1519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        AdSlot f1520b;

        a(k kVar, AdSlot adSlot) {
            this.f1519a = kVar;
            this.f1520b = adSlot;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.component.reward.a.a(c.this.f1513b).a(this.f1519a, new com.bytedance.sdk.openadsdk.component.reward.a.InterfaceC0055a<Object>() { // from class: com.bytedance.sdk.openadsdk.component.reward.c.a.1
                @Override // com.bytedance.sdk.openadsdk.component.reward.a.InterfaceC0055a
                public void a(boolean z, Object obj) {
                    if (z) {
                        com.bytedance.sdk.openadsdk.component.reward.a.a(c.this.f1513b).a(a.this.f1520b, a.this.f1519a);
                    }
                }
            });
        }
    }
}
