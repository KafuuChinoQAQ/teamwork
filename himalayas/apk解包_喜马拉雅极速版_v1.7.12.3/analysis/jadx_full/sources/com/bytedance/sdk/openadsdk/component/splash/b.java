package com.bytedance.sdk.openadsdk.component.splash;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.TTSplashAd;
import com.bytedance.sdk.openadsdk.core.e.j;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ak;
import com.bytedance.sdk.openadsdk.utils.t;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b implements ak.a {
    private static Set<b> j = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AdSlot f1588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f1589b;
    private final o d;
    private Context e;
    private final ak f;
    private e h;
    private e i;
    private com.bytedance.sdk.openadsdk.component.splash.a k;
    private boolean o;
    private long p;
    private long q;
    private a w;
    private TTAdNative.SplashAdListener c = null;
    private final AtomicBoolean g = new AtomicBoolean(false);
    private AtomicBoolean l = new AtomicBoolean(false);
    private AtomicBoolean m = new AtomicBoolean(false);
    private AtomicBoolean n = new AtomicBoolean(false);
    private long r = 0;
    private final AtomicBoolean s = new AtomicBoolean(false);
    private final AtomicBoolean t = new AtomicBoolean(false);
    private AtomicBoolean u = new AtomicBoolean(false);
    private AtomicBoolean v = new AtomicBoolean(false);

    public static b a(Context context) {
        return new b(context);
    }

    private b(Context context) {
        if (context != null) {
            this.e = context.getApplicationContext();
        }
        this.d = n.f();
        this.f = new ak(Looper.myLooper(), this);
        Context context2 = this.e;
        this.k = com.bytedance.sdk.openadsdk.component.splash.a.a(context2 == null ? n.a() : context2);
        this.o = n.h().s();
        j.add(this);
    }

    public void a(AdSlot adSlot, TTAdNative.SplashAdListener splashAdListener, int i) {
        this.f1588a = adSlot;
        this.c = splashAdListener;
        this.g.set(false);
        this.h = null;
        this.i = null;
        if (i <= 0) {
            i = 3000;
        }
        this.f.sendEmptyMessageDelayed(2, i);
        int i2 = i - 300;
        if (i2 <= 0) {
            i2 = i;
        }
        this.f.sendEmptyMessageDelayed(3, i2);
        this.f1589b = new l();
        this.f1589b.f = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.f.a.a().b(com.bytedance.sdk.openadsdk.f.a.d.b().a(3).c(this.f1588a.getCodeId()).f(this.f1589b.f1676a));
        a();
    }

    private void a() {
        if (this.c == null) {
        }
        switch (n.h().p()) {
            case 0:
                this.s.set(false);
                this.t.set(false);
                t.b("splashLoadAd", "splash_type_real_time=====只走实时");
                a(this.f1588a);
                break;
            case 1:
                this.s.set(false);
                this.t.set(false);
                t.b("splashLoadAd", "splash_type_priorrity_cache_defualt=====优先缓存");
                if (!b()) {
                    t.c("splashLoadAd", "splash_type_priorrity_cache_defualt=====优先缓存--->执行缓存失败，进行网络请求");
                    a(this.f1588a);
                } else {
                    t.c("splashLoadAd", "splash_type_priorrity_cache_defualt=====优先缓存--->执行缓存成功！！");
                }
                break;
            case 2:
                t.b("splashLoadAd", "splash_type_concurrent_priority_real_time=====并发请求广告和check缓存，优先使用实时");
                this.s.set(true);
                this.t.set(false);
                a(this.f1588a);
                b();
                break;
            case 3:
                this.s.set(false);
                this.t.set(true);
                t.b("splashLoadAd", "splash_type_concurrent_first_come_first_use=====并发请求广告和check缓存，谁先到用谁");
                a(this.f1588a);
                b();
                break;
        }
    }

    private boolean b() {
        t.e("splashLoadAd", "try checkSpashAdCacheIsValidAndTryShowAd......");
        com.bytedance.sdk.openadsdk.f.a.d dVarA = a(15001, (com.bytedance.sdk.openadsdk.core.e.n) null);
        if (!this.k.b() && !this.k.a()) {
            t.e("splashLoadAd", "没有缓存数据..........");
            if (this.s.get() || this.t.get()) {
                a(15001, new a(2, -12, g.a(-12), null, dVarA), (com.bytedance.sdk.openadsdk.core.e.n) null, (e) null, (String) null);
            }
            return false;
        }
        if (this.k.a(this.f1588a, true)) {
            c.a(this.e);
            t.b("splashLoadAd", "======== 缓存过期 ========");
            if (this.s.get() || this.t.get()) {
                a(15001, new a(2, -11, g.a(-11), null, dVarA), (com.bytedance.sdk.openadsdk.core.e.n) null, (e) null, (String) null);
            }
            return false;
        }
        d();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c() {
        int iP = n.h().p();
        return (2 == iP || 3 == iP) ? false : true;
    }

    private void d() {
        if (this.k.b()) {
            this.k.a(new com.bytedance.sdk.openadsdk.component.splash.a.b() { // from class: com.bytedance.sdk.openadsdk.component.splash.b.1
                @Override // com.bytedance.sdk.openadsdk.component.splash.a.b
                public void a(com.bytedance.sdk.openadsdk.core.e.n nVar) {
                    if (nVar.a() == null || nVar.a().w() == null || nVar.a().w().g() == null) {
                        b.this.e();
                        return;
                    }
                    String strA = b.this.k.a(nVar.a());
                    if (strA == null) {
                        b.this.e();
                        return;
                    }
                    com.bytedance.sdk.openadsdk.f.a.d dVarA = b.this.a(4, nVar);
                    e eVarA = b.this.a(nVar, strA);
                    b.this.n.set(nVar.a().u() == null);
                    if (b.this.o) {
                        b.this.a(nVar, eVarA, strA);
                    } else {
                        b.this.m.set(true);
                        t.c("splashLoadAd", "不检测直接返回缓存....splashAd=" + eVarA);
                        b bVar = b.this;
                        bVar.a(15001, bVar.new a(1, 0, null, eVarA, dVarA), nVar, eVarA, strA);
                    }
                    if (nVar.a().u() != null) {
                        b.this.a(nVar, eVarA, strA, dVarA);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.component.splash.a.b
                public void a() {
                    b.this.e();
                }
            });
        } else {
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.f.a.d a(int i, com.bytedance.sdk.openadsdk.core.e.n nVar) {
        String strM;
        String strJ;
        String string = null;
        if (nVar == null || nVar.a() == null) {
            strM = null;
            strJ = null;
        } else {
            strJ = nVar.a().J();
            strM = nVar.a().M();
            if (!TextUtils.isEmpty(strM)) {
                try {
                    string = new JSONObject(strM).getString("req_id");
                } catch (Throwable unused) {
                }
            }
        }
        if (string == null) {
            string = this.f1589b.f1676a;
        }
        com.bytedance.sdk.openadsdk.f.a.d dVarC = com.bytedance.sdk.openadsdk.f.a.d.b().f(string).a(i).c(this.f1588a.getCodeId());
        if (strJ != null) {
            dVarC.d(strJ);
        }
        if (strM != null) {
            dVarC.h(strM);
        }
        return dVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.k.b(new com.bytedance.sdk.openadsdk.component.splash.a.b() { // from class: com.bytedance.sdk.openadsdk.component.splash.b.2
            @Override // com.bytedance.sdk.openadsdk.component.splash.a.b
            public void a(com.bytedance.sdk.openadsdk.core.e.n nVar) {
                com.bytedance.sdk.openadsdk.f.a.d dVarA = b.this.a(4, nVar);
                if (!c.b(nVar)) {
                    if (b.this.c()) {
                        t.b("SplashAdLoadManager", "缓存广告素材解析出错");
                        b bVar = b.this;
                        bVar.a(bVar.f1588a);
                        return;
                    } else {
                        b bVar2 = b.this;
                        bVar2.a(15001, bVar2.new a(2, 0, null, null, dVarA), nVar, (e) null, (String) null);
                        return;
                    }
                }
                nVar.a().c(true);
                nVar.a().d(false);
                b.this.n.set(nVar.a().u() == null);
                e eVarA = b.this.a(nVar, (String) null);
                if (b.this.o) {
                    b.this.a(nVar, eVarA, (String) null);
                } else {
                    t.c("splashLoadAd", ".....不检测直接返回缓存....");
                    b.this.m.set(true);
                    b bVar3 = b.this;
                    bVar3.a(15001, bVar3.new a(1, 0, null, eVarA, dVarA), nVar, eVarA, (String) null);
                }
                if (nVar.a().u() != null) {
                    b.this.a(nVar, eVarA, (String) null, dVarA);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.splash.a.b
            public void a() {
                t.b("splashLoadAd", "缓存广告对象解析出错");
                if (!b.this.c()) {
                    com.bytedance.sdk.openadsdk.f.a.d dVarA = b.this.a(4, (com.bytedance.sdk.openadsdk.core.e.n) null);
                    b bVar = b.this;
                    bVar.a(15001, bVar.new a(2, 0, null, null, dVarA), (com.bytedance.sdk.openadsdk.core.e.n) null, (e) null, (String) null);
                } else {
                    b bVar2 = b.this;
                    bVar2.a(bVar2.f1588a);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AdSlot adSlot) {
        t.e("splashLoadAd", "try LoadSplashAdFromNetwork......");
        final com.bytedance.sdk.openadsdk.f.a.d dVarA = a(3, (com.bytedance.sdk.openadsdk.core.e.n) null);
        if (n.h().i(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f) {
            this.f1589b.e = 2;
        }
        this.d.a(adSlot, this.f1589b, 3, new o.b() { // from class: com.bytedance.sdk.openadsdk.component.splash.b.3
            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(int i, String str) {
                dVarA.b(i).g(str);
                b bVar = b.this;
                bVar.a(15000, bVar.new a(2, i, str, null, dVarA), (com.bytedance.sdk.openadsdk.core.e.n) null, (e) null, (String) null);
                t.b("splashLoadAd", str + i);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                if (aVar != null) {
                    dVarA.f(aVar.a());
                }
                if (c.b(aVar)) {
                    k kVar = aVar.c().get(0);
                    String strM = kVar.M();
                    String strJ = kVar.J();
                    if (!TextUtils.isEmpty(strM)) {
                        dVarA.h(strM).d(strJ);
                        try {
                            dVarA.f(new JSONObject(strM).getString("req_id"));
                        } catch (Throwable unused) {
                        }
                    }
                    if (kVar.W()) {
                        b.this.p = 0L;
                        b bVar = b.this;
                        bVar.a(aVar, bVar.e, dVarA);
                        return;
                    } else {
                        dVarA.b(-3).g(g.a(-3));
                        b.this.a(15000, b.this.new a(2, -3, g.a(-3), null, dVarA), (com.bytedance.sdk.openadsdk.core.e.n) null, (e) null, (String) null);
                        t.b("SplashAdLoadManager", "网络请求的广告解析失败");
                        return;
                    }
                }
                dVarA.b(-3).g(g.a(-3));
                b.this.a(15000, b.this.new a(2, -3, g.a(-3), null, dVarA), (com.bytedance.sdk.openadsdk.core.e.n) null, (e) null, (String) null);
                t.b("SplashAdLoadManager", "网络请求的广告解析失败");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.bytedance.sdk.openadsdk.core.e.a aVar, Context context, final com.bytedance.sdk.openadsdk.f.a.d dVar) {
        if (!c.b(aVar) || context == null) {
            return;
        }
        final k kVar = aVar.c().get(0);
        j jVarA = kVar.A();
        if (jVarA == null) {
            jVarA = kVar.C().get(0);
        }
        final String strA = jVarA.a();
        int iB = jVarA.b();
        final boolean z = kVar.w() != null;
        this.q = System.currentTimeMillis();
        this.r = SystemClock.elapsedRealtime();
        c.a(kVar, z ? 2 : 0);
        com.bytedance.sdk.openadsdk.utils.n.a(context, strA, iB, new com.bytedance.sdk.openadsdk.utils.n.a() { // from class: com.bytedance.sdk.openadsdk.component.splash.b.4
            @Override // com.bytedance.sdk.openadsdk.utils.n.a
            public void a(byte[] bArr) {
                c.a(aVar);
                c.a(kVar);
                if (!z) {
                    com.bytedance.sdk.openadsdk.c.d.a(kVar, "splash_ad", "download_creative_duration", System.currentTimeMillis() - b.this.q);
                }
                if (bArr != null) {
                    kVar.d(false);
                    e eVar = new e(b.this.e, kVar, b.this.f1588a, "splash_ad");
                    b.this.i = eVar;
                    eVar.a(bArr);
                    b.this.n.set(kVar.u() == null);
                    b.this.a(15000, b.this.new a(1, 0, null, eVar, dVar), (com.bytedance.sdk.openadsdk.core.e.n) null, eVar, (String) null);
                    b.this.a((com.bytedance.sdk.openadsdk.core.e.n) null, eVar, (String) null, dVar);
                    if (z) {
                        c.a(b.this.r, false, true, kVar, 0L, null);
                        return;
                    }
                    return;
                }
                c.a(dVar, strA);
                dVar.b(-7).g(g.a(-7));
                b.this.a(15000, b.this.new a(2, -7, g.a(-7), null, dVar), (com.bytedance.sdk.openadsdk.core.e.n) null, (e) null, (String) null);
                if (z) {
                    c.a(b.this.r, false, false, kVar, -7, null);
                }
                t.b("SplashAdLoadManager", "图片加载失败");
            }

            @Override // com.bytedance.sdk.openadsdk.utils.n.a
            public void a() {
                c.a(aVar);
                c.a(dVar, strA);
                dVar.b(-7).g(g.a(-7));
                t.b("splashLoadAd", "splashLoad----5-LoadImageBytes-onFailed-code=-7,msg=" + g.a(-7));
                b bVar = b.this;
                bVar.a(15000, bVar.new a(2, -7, g.a(-7), null, dVar), (com.bytedance.sdk.openadsdk.core.e.n) null, (e) null, (String) null);
                if (z) {
                    c.a(b.this.r, false, false, kVar, -7L, null);
                }
                t.b("SplashAdLoadManager", "图片加载失败");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.bytedance.sdk.openadsdk.core.e.n nVar, final e eVar, final String str, final com.bytedance.sdk.openadsdk.f.a.d dVar) {
        if (this.l.getAndSet(true) || eVar == null) {
            return;
        }
        eVar.renderExpressAd(new TTNativeExpressAd.ExpressAdInteractionListener() { // from class: com.bytedance.sdk.openadsdk.component.splash.b.5
            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onAdClicked(View view, int i) {
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onAdShow(View view, int i) {
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onRenderFail(View view, String str2, int i) {
                b.this.n.set(true);
                t.b("splashLoadAd", "渲染--》onRenderFail start....splashAd=" + eVar);
                int i2 = nVar == null ? 15000 : 15001;
                b bVar = b.this;
                bVar.a(i2, bVar.new a(1, 0, null, eVar, dVar), nVar, eVar, str);
                c.a(b.this.e);
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onRenderSuccess(View view, float f, float f2) {
                b.this.n.set(true);
                int i = nVar == null ? 15000 : 15001;
                StringBuilder sb = new StringBuilder();
                sb.append("渲染--》onRenderSuccess start....=");
                sb.append(i == 15000 ? "实时" : "缓存");
                t.b("splashLoadAd", sb.toString());
                b bVar = b.this;
                bVar.a(i, bVar.new a(1, 0, null, eVar, dVar), nVar, eVar, str);
                c.a(b.this.e);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.bytedance.sdk.openadsdk.core.e.n nVar, final e eVar, final String str) {
        t.c("splashLoadAd", "执行 checkAdFromServer 检测缓存....");
        if (c.a(nVar)) {
            k kVarA = nVar.a();
            final com.bytedance.sdk.openadsdk.f.a.d dVarA = a(4, nVar);
            n.f().a(kVarA.J(), kVarA.M(), new o.a() { // from class: com.bytedance.sdk.openadsdk.component.splash.b.6
                @Override // com.bytedance.sdk.openadsdk.core.o.a
                public void a(boolean z, long j2, long j3) {
                    c.a(b.this.f1588a, z, j2, j3);
                    if (!z || b.this.g.get()) {
                        if (b.this.c()) {
                            t.b("SplashAdLoadManager", "开屏视频缓存广告不在投放期或本次调用已回调出去");
                            b bVar = b.this;
                            bVar.a(bVar.f1588a);
                        } else {
                            t.b("splashLoadAd", "并发请求开屏视频check 失败 无需再网络请求");
                            int i = (int) j2;
                            dVarA.b(i).g(g.a(i));
                            b bVar2 = b.this;
                            bVar2.a(15001, bVar2.new a(2, 0, null, null, dVarA), nVar, (e) null, (String) null);
                        }
                    } else {
                        t.b("splashLoadAd", "check 成功回调.......");
                        b.this.m.set(true);
                        b bVar3 = b.this;
                        bVar3.a(15001, bVar3.new a(1, 0, null, eVar, dVarA), nVar, eVar, str);
                    }
                    c.a(b.this.e);
                }
            });
            return;
        }
        t.b("splashLoadAd", "checkAdFromServer check fail !!!!");
        if (c()) {
            t.b("splashLoadAd", "checkAdFromServer check fail !!!! ---> tryLoadSplashAdFromNetwork !!!");
            a(this.f1588a);
        } else {
            com.bytedance.sdk.openadsdk.f.a.d dVarA2 = a(4, (com.bytedance.sdk.openadsdk.core.e.n) null);
            t.b("splashLoadAd", "checkAdFromServer check fail !!!! ---> return callback !!!");
            a(15001, new a(2, 0, null, null, dVarA2), nVar, (e) null, (String) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(int i, a aVar, com.bytedance.sdk.openadsdk.core.e.n nVar, e eVar, String str) {
        try {
            if (i == 15000) {
                t.e("splashLoadAd", "splashAdTryCallback start....实时请求来了！=" + eVar);
                this.u.set(true);
            } else if (i == 15001) {
                t.e("splashLoadAd", "splashAdTryCallback start....缓存请求来了！=" + eVar);
                this.v.set(true);
            } else if (i == 15004) {
                t.e("splashLoadAd", "splashAdTryCallback start....超时请求来了！=" + eVar);
            } else if (i == 15003) {
                t.e("splashLoadAd", "splashAdTryCallback start....渲染超时请求来了！=" + eVar);
            }
            if (this.g.get()) {
                t.e("splashLoadAd", "splashAdTryCallback mSplashAdHasLoad==true 已成功回调，不再执行回调操作！！！");
                return;
            }
            if (eVar == null) {
                if (!this.s.get() && !this.t.get()) {
                    t.d("splashLoadAd", "普通类型走这，直接失败回调");
                } else if (i == 15000) {
                    if (!this.v.get()) {
                        t.d("splashLoadAd", "splashAdTryCallback 实时请求失败（实时先回，缓存还没回）...等待缓存");
                        return;
                    }
                    t.d("splashLoadAd", "splashAdTryCallback 实时请求失败（缓存先回，实时后回）....");
                    if (this.m.get() && this.n.get() && this.w != null) {
                        t.d("splashLoadAd", "splashAdTryCallback 实时请求失败（缓存先回，实时后回）....尝试回调缓存成功！");
                        a(this.w);
                        return;
                    }
                    t.d("splashLoadAd", "splashAdTryCallback 实时请求失败（缓存先回，实时后回）....尝试回调缓存失败！");
                } else if (i == 15001) {
                    if (!this.u.get()) {
                        t.d("splashLoadAd", "splashAdTryCallback 缓存请求失败(缓存先回来)，实时还没有回调....等待...！");
                        return;
                    }
                    t.d("splashLoadAd", "splashAdTryCallback 缓存请求失败(缓存先回来)，实时也失败....直接回调出去！");
                } else if (this.s.get() && i == 15004) {
                    t.d("splashLoadAd", "如果实时已超时，REQUEST_TYPE_TIMEOUT--->>>>");
                    if (this.v.get()) {
                        if (!this.u.get()) {
                            if (this.m.get() && this.n.get()) {
                                t.d("splashLoadAd", "如果实时已超时，缓存成功直接回调");
                                a(this.w);
                                return;
                            }
                            t.d("splashLoadAd", "如果实时已超时，直接失败回调");
                        }
                    } else {
                        t.d("splashLoadAd", "如果实时已超时，缓存也失败直接回调，直接失败回调");
                    }
                }
                a(aVar);
                return;
            }
            if (str == null && nVar != null && eVar != null) {
                eVar.a(nVar.b());
            }
            if (this.s.get() && i == 15001) {
                if (this.v.get() && !this.u.get() && this.m.get() && this.n.get()) {
                    t.d("splashLoadAd", "缓存赋值给resultTemp");
                    this.w = aVar;
                    t.d("splashLoadAd", "如果缓存先回来,实时还没有回来，等待实时回来");
                    return;
                } else if (this.u.get() && this.i != null && this.i.a()) {
                    t.d("splashLoadAd", "此时实时可能在渲染，避免缓存的渲染成功后直接被回调");
                    return;
                }
            }
            if (i == 15000) {
                t.d("splashLoadAd", "splashAdTryCallback 实时或渲染成功回调......！");
            }
            StringBuilder sb = new StringBuilder();
            sb.append("splashAdTryCallback..（ 是否缓存已check成功：");
            sb.append(this.m.get());
            sb.append(" || 是否渲染超时：");
            sb.append(i == 15003);
            sb.append(" || 是否为实时请求");
            sb.append(i == 15000);
            sb.append("） && 是否渲染成功：");
            sb.append(this.n.get());
            t.b("splashLoadAd", sb.toString());
            if ((this.m.get() || i == 15000 || i == 15003) && this.n.get()) {
                a(aVar);
                c.a(this.e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e a(com.bytedance.sdk.openadsdk.core.e.n nVar, String str) {
        if (!c.a(nVar)) {
            return null;
        }
        if (str != null) {
            nVar.a().d(true);
        }
        e eVar = new e(this.e, nVar.a(), str, this.f1588a, "splash_ad");
        this.h = eVar;
        return eVar;
    }

    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1605b;
        public String c;
        public TTSplashAd d;
        public com.bytedance.sdk.openadsdk.f.a.d e;

        public a(int i, int i2, String str, TTSplashAd tTSplashAd, com.bytedance.sdk.openadsdk.f.a.d dVar) {
            this.f1604a = i;
            this.f1605b = i2;
            this.c = str;
            this.d = tTSplashAd;
            this.e = dVar;
        }
    }

    private void f() {
        com.bytedance.sdk.openadsdk.component.splash.a aVar = this.k;
        if (aVar != null) {
            aVar.a(this.f1588a, this.f1589b);
        }
    }

    private synchronized void a(a aVar) {
        t.e("splashLoadAd", "onCallback ......");
        f();
        if (aVar == null) {
            t.a("splashAdListener is null, then return");
            j.remove(this);
            return;
        }
        if (this.c == null) {
            t.a("splashAdListener is null, then return");
            if (aVar.f1604a == 3) {
                a(aVar.e);
            }
            j.remove(this);
            return;
        }
        if (!this.g.get()) {
            this.g.set(true);
            switch (aVar.f1604a) {
                case 1:
                    com.bytedance.sdk.openadsdk.f.a.a().c(aVar.e);
                    this.c.onSplashAdLoad(aVar.d);
                    break;
                case 2:
                    com.bytedance.sdk.openadsdk.f.a.a().d(aVar.e);
                    this.c.onError(aVar.f1605b, aVar.c);
                    break;
                case 3:
                    a(aVar.e);
                    this.c.onTimeout();
                    break;
                default:
                    this.c.onError(-2, g.a(-2));
                    break;
            }
            if (this.f != null) {
                this.f.removeMessages(2);
                this.f.removeMessages(3);
            }
            this.c = null;
            j.remove(this);
            return;
        }
        this.c = null;
        if (aVar.f1604a == 3) {
            a(aVar.e);
        }
        j.remove(this);
    }

    private void a(com.bytedance.sdk.openadsdk.f.a.d dVar) {
        com.bytedance.sdk.openadsdk.f.a.a().d(dVar);
        com.bytedance.sdk.openadsdk.f.a.a().g(dVar);
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ak.a
    public void a(Message message) {
        final e eVar;
        if (message.what == 1) {
            if (!this.g.get()) {
                this.g.set(true);
                a();
                t.b("SplashAdLoadManager", "尝试从缓存中取");
            } else {
                f();
                t.b("SplashAdLoadManager", "开始预加载");
            }
            this.f.removeCallbacksAndMessages(null);
        }
        if (message.what == 2) {
            this.f.removeCallbacksAndMessages(null);
            if (this.g.get()) {
                return;
            }
            t.b("splashLoadAd", "MSG_USER_TIME_OUT----7-");
            final com.bytedance.sdk.openadsdk.f.a.d dVarA = a(0, (com.bytedance.sdk.openadsdk.core.e.n) null);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.splash.b.7
                @Override // java.lang.Runnable
                public void run() {
                    b bVar = b.this;
                    bVar.a(15004, bVar.new a(3, 0, null, null, dVarA), (com.bytedance.sdk.openadsdk.core.e.n) null, (e) null, (String) null);
                }
            });
        }
        int i = 3;
        if (message.what == 3) {
            this.f.removeMessages(3);
            if (this.g.get()) {
                return;
            }
            this.n.set(true);
            switch (n.h().p()) {
                case 0:
                    eVar = this.i;
                    break;
                case 1:
                    if (this.h != null && this.m.get()) {
                        eVar = this.h;
                        i = 4;
                    } else {
                        eVar = this.i;
                        if (eVar == null) {
                            eVar = null;
                        }
                    }
                    break;
                case 2:
                    eVar = this.i;
                    if (eVar != null) {
                        t.b("splashLoadAd", "超时使用实时--mRealNetWorkTTSplashAd");
                    } else if (this.h != null && this.m.get()) {
                        t.b("splashLoadAd", "超时使用实时//--mCacheTTSplashAd");
                        eVar = this.h;
                        i = 4;
                    } else {
                        eVar = null;
                    }
                    break;
                case 3:
                    if (this.h == null || !this.m.get()) {
                        eVar = null;
                    } else {
                        t.b("splashLoadAd", "谁回来用谁//--mCacheTTSplashAd");
                        eVar = this.h;
                        i = 4;
                    }
                    if (this.i != null) {
                        t.b("splashLoadAd", "谁回来用谁//--mRealNetWorkTTSplashAd");
                        eVar = this.i;
                    }
                    break;
                default:
                    eVar = null;
                    break;
            }
            if (eVar == null || !eVar.a()) {
                return;
            }
            final com.bytedance.sdk.openadsdk.f.a.d dVarA2 = a(i, (com.bytedance.sdk.openadsdk.core.e.n) null);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.splash.b.8
                @Override // java.lang.Runnable
                public void run() {
                    b bVar = b.this;
                    bVar.a(15003, bVar.new a(1, 0, null, eVar, dVarA2), (com.bytedance.sdk.openadsdk.core.e.n) null, eVar, (String) null);
                }
            });
        }
    }
}
