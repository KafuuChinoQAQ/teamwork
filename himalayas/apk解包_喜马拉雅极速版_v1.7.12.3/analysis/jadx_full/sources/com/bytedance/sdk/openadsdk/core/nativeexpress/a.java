package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.e.p;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ak;
import com.bytedance.sdk.openadsdk.utils.t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class a implements ak.a {
    private static Set<a> k = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AdSlot f1791a;
    private Context c;
    private ak d;
    private TTAdNative.NativeExpressAdListener e;
    private List<k> g;
    private List<k> h;
    private InterfaceC0062a i;
    private final AtomicBoolean f = new AtomicBoolean(false);
    private int j = 5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f1792b = n.f();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.a$a, reason: collision with other inner class name */
    public interface InterfaceC0062a {
        void a();

        void a(List<k> list);
    }

    private a(Context context) {
        if (context != null) {
            this.c = context.getApplicationContext();
        } else {
            this.c = n.a();
        }
        try {
            HandlerThread handlerThread = new HandlerThread("tt-express-load");
            handlerThread.start();
            this.d = new ak(handlerThread.getLooper(), this);
        } catch (Throwable unused) {
            this.d = new ak(Looper.getMainLooper(), this);
        }
        k.add(this);
    }

    public static a a(Context context) {
        return new a(context);
    }

    public void a(AdSlot adSlot, int i, TTAdNative.NativeExpressAdListener nativeExpressAdListener, int i2) {
        a(adSlot, i, nativeExpressAdListener, null, i2);
    }

    public void a(AdSlot adSlot, int i, TTAdNative.NativeExpressAdListener nativeExpressAdListener, InterfaceC0062a interfaceC0062a, int i2) {
        if (this.f.get()) {
            t.e("ExpressAdLoadManager", "express ad is loading...");
            return;
        }
        this.j = i;
        this.f.set(true);
        this.f1791a = adSlot;
        this.e = nativeExpressAdListener;
        this.i = interfaceC0062a;
        if (i2 <= 0) {
            i2 = 5000;
        }
        this.d.sendEmptyMessageDelayed(1, i2);
        a(this.f1791a, this.e);
    }

    private void a(AdSlot adSlot, TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
        if (adSlot == null) {
            return;
        }
        l lVar = new l();
        lVar.e = 2;
        this.f1792b.a(adSlot, lVar, this.j, new o.b() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.a.1
            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(int i, String str) {
                a.this.a(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                if (aVar.c() == null || aVar.c().isEmpty()) {
                    a.this.a(-3, com.bytedance.sdk.openadsdk.core.g.a(-3));
                    return;
                }
                a.this.g = aVar.c();
                a.this.a();
                a.this.b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        List<k> list = this.g;
        if (list == null) {
            return;
        }
        for (k kVar : list) {
            if (kVar.W() && kVar.C() != null && !kVar.C().isEmpty()) {
                for (com.bytedance.sdk.openadsdk.core.e.j jVar : kVar.C()) {
                    if (!TextUtils.isEmpty(jVar.a())) {
                        com.bytedance.sdk.openadsdk.g.e.a(this.c).f().a(jVar.a(), com.bytedance.sdk.openadsdk.g.a.b.a(), jVar.b(), jVar.c());
                    }
                }
            }
            if (kVar.N() == 5 || kVar.N() == 15) {
                if (kVar.w() != null && kVar.w().g() != null) {
                    int iD = ah.d(kVar.M());
                    if (n.h().a(String.valueOf(iD)) && n.h().q(String.valueOf(iD))) {
                        com.bytedance.sdk.openadsdk.h.f.a.a().a(new com.bytedance.sdk.openadsdk.h.f.b().a(kVar.w().g()).a(204800).b(kVar.w().j()));
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.g == null || !this.f.get()) {
            return;
        }
        List<k> listD = d();
        if (listD == null || listD.size() == 0) {
            this.d.sendEmptyMessageDelayed(3, 0L);
        } else {
            this.d.sendEmptyMessageDelayed(2, 500L);
        }
    }

    private void c() {
        if (this.f.getAndSet(false)) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.a.2
                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.h == null || a.this.h.size() <= 0) {
                        if (a.this.e != null) {
                            a.this.e.onError(108, com.bytedance.sdk.openadsdk.core.g.a(108));
                            a.this.a(108);
                        }
                        if (a.this.i != null) {
                            a.this.i.a();
                        }
                    } else {
                        if (a.this.e != null) {
                            ArrayList arrayList = new ArrayList(a.this.h.size());
                            Iterator it = a.this.h.iterator();
                            while (it.hasNext()) {
                                arrayList.add(a.this.a((k) it.next()));
                            }
                            if (!arrayList.isEmpty()) {
                                a.this.e.onNativeExpressAdLoad(arrayList);
                            } else {
                                a.this.e.onError(103, com.bytedance.sdk.openadsdk.core.g.a(103));
                                a.this.a(103);
                            }
                        }
                        if (a.this.i != null) {
                            a.this.i.a(a.this.h);
                        }
                    }
                    a.this.e();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        String strH = "";
        List<k> list = this.g;
        if (list != null && list.size() > 0) {
            strH = ah.h(this.g.get(0).M());
        }
        com.bytedance.sdk.openadsdk.f.a.d dVarF = com.bytedance.sdk.openadsdk.f.a.d.b().a(this.j).c(this.f1791a.getCodeId()).f(strH);
        dVarF.b(i).g(com.bytedance.sdk.openadsdk.core.g.a(i));
        com.bytedance.sdk.openadsdk.f.a.a().h(dVarF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str) {
        if (this.f.getAndSet(false)) {
            TTAdNative.NativeExpressAdListener nativeExpressAdListener = this.e;
            if (nativeExpressAdListener != null) {
                nativeExpressAdListener.onError(i, str);
            }
            InterfaceC0062a interfaceC0062a = this.i;
            if (interfaceC0062a != null) {
                interfaceC0062a.a();
            }
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TTNativeExpressAd a(k kVar) {
        int i = this.j;
        if (i == 5) {
            if (kVar.w() != null) {
                return new j(this.c, kVar, this.f1791a);
            }
            return new g(this.c, kVar, this.f1791a);
        }
        if (i == 9) {
            return new i(this.c, kVar, this.f1791a);
        }
        switch (i) {
            case 1:
                return new com.bytedance.sdk.openadsdk.core.b.b(this.c, kVar, this.f1791a);
            case 2:
                return new com.bytedance.sdk.openadsdk.core.d.a(this.c, kVar, this.f1791a);
            default:
                return null;
        }
    }

    private boolean b(k kVar) {
        p pVarB = com.bytedance.sdk.openadsdk.core.widget.webview.a.a.b(kVar);
        boolean z = (pVarB == null || TextUtils.isEmpty(pVarB.e())) ? false : true;
        if (kVar.u() == null || TextUtils.isEmpty(kVar.u().e())) {
            return z;
        }
        return true;
    }

    private List<k> d() {
        ArrayList arrayList = new ArrayList();
        List<k> list = this.g;
        if (list == null || list.size() == 0) {
            return arrayList;
        }
        for (k kVar : this.g) {
            if (kVar.W()) {
                if (this.h == null) {
                    this.h = new ArrayList();
                }
                if (!this.h.contains(kVar)) {
                    if (b(kVar)) {
                        this.h.add(kVar);
                    } else {
                        arrayList.add(kVar);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        List<k> list = this.g;
        if (list != null) {
            list.clear();
        }
        List<k> list2 = this.h;
        if (list2 != null) {
            list2.clear();
        }
        f();
        g();
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ak.a
    public void a(Message message) {
        if (message.what == 1) {
            this.d.removeCallbacksAndMessages(null);
            c();
        }
        if (message.what == 2) {
            b();
        }
        if (message.what == 3) {
            this.d.removeCallbacksAndMessages(null);
            c();
        }
    }

    private void f() {
        ak akVar = this.d;
        if (akVar == null || akVar.getLooper() == null || this.d.getLooper() == Looper.getMainLooper()) {
            return;
        }
        try {
            t.b("ExpressAdLoadManager", "mLoadAdTimeOutHandler onLooperQuit............");
            this.d.getLooper().quit();
        } catch (Throwable th) {
            t.a("ExpressAdLoadManager", "mLoadAdTimeOutHandler onLooperQuit error: ", th);
        }
    }

    private void g() {
        k.remove(this);
    }
}
