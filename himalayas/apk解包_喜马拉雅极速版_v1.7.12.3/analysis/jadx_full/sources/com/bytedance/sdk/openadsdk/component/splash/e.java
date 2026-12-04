package com.bytedance.sdk.openadsdk.component.splash;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.TTSplashAd;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.widget.TTCountdownView;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.n;
import com.bytedance.sdk.openadsdk.utils.t;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class e implements TTSplashAd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AtomicBoolean f1608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1609b;
    private final Context c;
    private final k d;
    private TsView e;
    private TTSplashAd.AdInteractionListener f;
    private boolean g;
    private long h;
    private com.bytedance.sdk.openadsdk.downloadnew.core.a i;
    private d j;
    private String k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private int p;
    private NativeExpressView q;
    private String r;
    private AdSlot s;
    private TTNativeExpressAd.ExpressAdInteractionListener t;
    private AtomicBoolean u;
    private AtomicBoolean v;

    e(Context context, k kVar, AdSlot adSlot, String str) {
        this.f1609b = 3;
        this.h = 0L;
        this.k = null;
        this.l = false;
        this.m = false;
        this.o = true;
        this.p = -1;
        this.u = new AtomicBoolean(false);
        this.v = new AtomicBoolean(false);
        this.f1608a = new AtomicBoolean(false);
        this.c = context;
        this.d = kVar;
        this.m = kVar.T();
        this.s = adSlot;
        this.r = str;
        b();
    }

    e(Context context, k kVar, String str, AdSlot adSlot, String str2) {
        this.f1609b = 3;
        this.h = 0L;
        this.k = null;
        this.l = false;
        this.m = false;
        this.o = true;
        this.p = -1;
        this.u = new AtomicBoolean(false);
        this.v = new AtomicBoolean(false);
        this.f1608a = new AtomicBoolean(false);
        this.c = context;
        this.d = kVar;
        this.m = kVar.T();
        this.k = str;
        this.s = adSlot;
        this.r = str2;
        b();
    }

    private void b() {
        this.e = new TsView(this.c);
        com.bytedance.sdk.openadsdk.c.d.a(this.d);
        if (this.d.w() != null && this.m) {
            this.e.setVideoViewVisibility(0);
            this.e.setImageViewVisibility(8);
            this.e.setVoiceViewListener(new AnonymousClass1());
        }
        if (!this.m) {
            this.e.setVideoViewVisibility(8);
            this.e.setImageViewVisibility(0);
        }
        if (this.d.g() == 0) {
            TsView tsView = this.e;
            if (tsView != null) {
                tsView.setAdlogoViewVisibility(8);
            }
        } else {
            TsView tsView2 = this.e;
            if (tsView2 != null) {
                tsView2.setAdlogoViewVisibility(0);
            }
        }
        if (this.d.Q() <= 0) {
            a(3);
        } else {
            this.f1609b = this.d.Q();
            a(this.f1609b);
        }
        e();
        d();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.splash.e$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.splash.e$1$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass1.onClick_aroundBody0((AnonymousClass1) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("TTSplashAdImpl.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.component.splash.e$1", "android.view.View", "arg0", "", "void"), 107);
        }

        AnonymousClass1() {
        }

        static final void onClick_aroundBody0(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            e.this.e.setVoiceViewImageResource(e.this.o ? ab.d(e.this.c, "tt_splash_unmute") : ab.d(e.this.c, "tt_splash_mute"));
            e eVar = e.this;
            eVar.o = !eVar.o;
            if (e.this.j != null) {
                e.this.j.c(e.this.o);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private boolean c() {
        this.j = new d(this.c, this.e.getVideoContainer(), this.d);
        t.e("wzj", "mVideoCachePath:" + this.k);
        this.j.a(new com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a() { // from class: com.bytedance.sdk.openadsdk.component.splash.e.2
            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j, int i) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j, long j2) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void b(long j, int i) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a() {
                if (e.this.j != null) {
                    e.this.j.l();
                }
                if (e.this.f != null) {
                    e.this.f.onAdTimeOver();
                }
            }
        });
        boolean zA = this.j.a(this.k, this.d.J(), this.e.getVideoContainer().getWidth(), this.e.getVideoContainer().getHeight(), null, this.d.M(), 0L, this.o);
        this.n = zA;
        return zA;
    }

    @Override // com.bytedance.sdk.openadsdk.TTSplashAd
    public void renderExpressAd(TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener) {
        NativeExpressView nativeExpressView;
        if (expressAdInteractionListener == null || (nativeExpressView = this.q) == null) {
            return;
        }
        this.t = expressAdInteractionListener;
        nativeExpressView.h();
    }

    private void d() {
        k kVar = this.d;
        if (kVar == null || kVar.u() == null) {
            return;
        }
        if (this.d.w() == null) {
            this.q = new NativeExpressView(this.c, this.d, this.s, this.r);
        } else if (!TextUtils.isEmpty(this.k)) {
            this.q = new NativeExpressVideoView(this.c, this.d, this.s, this.r);
        }
        NativeExpressView nativeExpressView = this.q;
        if (nativeExpressView == null) {
            return;
        }
        a(nativeExpressView, this.d);
        this.q.setExpressInteractionListener(new TTNativeExpressAd.ExpressAdInteractionListener() { // from class: com.bytedance.sdk.openadsdk.component.splash.e.3
            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onAdShow(View view, int i) {
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onAdClicked(View view, int i) {
                if (e.this.t != null) {
                    e.this.t.onAdClicked(view, i);
                }
                if (e.this.f != null) {
                    e.this.f.onAdClicked(view, i);
                }
                if (i == 4 || i == -1) {
                    return;
                }
                TTCountdownView countDownView = e.this.e.getCountDownView();
                if (countDownView != null) {
                    countDownView.setCountdownListener(null);
                    if (!e.this.o) {
                        e.this.e.setVoiceViewImageResource(ab.d(e.this.c, "tt_splash_mute"));
                        e eVar = e.this;
                        eVar.o = !eVar.o;
                    }
                }
                e.this.f1609b = 0;
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onRenderFail(View view, String str, int i) {
                t.e("splash", "onRenderFail:" + str);
                if (e.this.t != null) {
                    e.this.t.onRenderFail(view, str, i);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onRenderSuccess(View view, float f, float f2) {
                if (view == null || f <= 0.0f || f2 <= 0.0f || e.this.u.get()) {
                    return;
                }
                e.this.e.setExpressView(e.this.q);
                if (e.this.t != null) {
                    e.this.t.onRenderSuccess(view, f, f2);
                }
                e.this.v.set(true);
            }
        });
    }

    private void a(NativeExpressView nativeExpressView, k kVar) {
        this.i = a(kVar);
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.i;
        if (aVar != null) {
            aVar.b();
            if (nativeExpressView.getContext() != null && (nativeExpressView.getContext() instanceof Activity)) {
                this.i.a((Activity) nativeExpressView.getContext());
            }
        }
        com.bytedance.sdk.openadsdk.c.d.a(kVar);
        EmptyView emptyView = new EmptyView(this.c, nativeExpressView);
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar2 = this.i;
        if (aVar2 != null) {
            aVar2.a(emptyView);
        }
        emptyView.setCallback(new EmptyView.a() { // from class: com.bytedance.sdk.openadsdk.component.splash.e.4
            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(boolean z) {
                if (e.this.i != null) {
                    if (z) {
                        if (e.this.i != null) {
                            e.this.i.b();
                        }
                    } else if (e.this.i != null) {
                        e.this.i.c();
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a() {
                if (e.this.i != null) {
                    e.this.i.a();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void b() {
                if (e.this.i != null) {
                    e.this.i.d();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(View view) {
                if (e.this.q != null) {
                    e.this.q.g();
                }
            }
        });
        HashMap map = new HashMap();
        map.put("splash_show_type", 3);
        Context context = this.c;
        String str = this.r;
        com.bytedance.sdk.openadsdk.core.nativeexpress.c cVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.c(context, kVar, str, ah.a(str));
        cVar.a(nativeExpressView);
        cVar.a(this.i);
        cVar.a(map);
        this.q.setClickListener(cVar);
        Context context2 = this.c;
        String str2 = this.r;
        com.bytedance.sdk.openadsdk.core.nativeexpress.b bVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.b(context2, kVar, str2, ah.a(str2));
        bVar.a(nativeExpressView);
        bVar.a(this.i);
        bVar.a(map);
        this.q.setClickCreativeListener(bVar);
        emptyView.setNeedCheckingShow(true);
    }

    void a(byte[] bArr) {
        if (b(bArr)) {
            this.e.setGifView(bArr);
        } else {
            if (this.d.C() == null || this.d.C().get(0) == null) {
                return;
            }
            this.e.setDrawable(n.a(bArr, this.d.C().get(0).b()));
        }
    }

    private boolean b(byte[] bArr) {
        return bArr != null && bArr.length >= 3 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70;
    }

    private void e() {
        if (this.d.w() != null) {
            if (this.k != null) {
                this.p = 1;
            } else {
                this.p = 2;
            }
        } else {
            this.p = 0;
        }
        this.i = a(this.d);
        EmptyView emptyView = new EmptyView(this.c, this.e);
        emptyView.setAdType(3);
        this.e.addView(emptyView);
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.i;
        if (aVar != null) {
            aVar.a(emptyView);
        }
        emptyView.setCallback(new EmptyView.a() { // from class: com.bytedance.sdk.openadsdk.component.splash.e.5
            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(boolean z) {
                if (e.this.i != null) {
                    if (z) {
                        e.this.i.b();
                    } else {
                        e.this.i.c();
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a() {
                e.this.u.set(true);
                if (e.this.i != null) {
                    e.this.i.a();
                }
                if (e.this.i == null || e.this.e == null || e.this.e.getParent() == null) {
                    return;
                }
                Context context = null;
                try {
                    context = ((View) e.this.e.getParent()).getContext();
                } catch (Exception unused) {
                }
                if (context == null || !(context instanceof Activity)) {
                    return;
                }
                e.this.i.a((Activity) context);
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void b() {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.splash.e.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (e.this.i != null) {
                            e.this.i.d();
                        }
                    }
                }, 1000L);
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(View view) {
                TTCountdownView countDownView;
                e.this.u.set(true);
                e.this.h = System.currentTimeMillis();
                HashMap map = new HashMap();
                if (e.this.d != null) {
                    if (e.this.d.w() != null) {
                        if (e.this.k != null) {
                            map.put("splash_show_type", 1);
                        } else {
                            map.put("splash_show_type", 2);
                        }
                    } else {
                        map.put("splash_show_type", 0);
                    }
                }
                if (e.this.v.get()) {
                    map.put("splash_show_type", 3);
                    if (!e.this.f1608a.getAndSet(true) && e.this.q != null) {
                        ai.a(e.this.c, e.this.d, e.this.r, e.this.q.getWebView());
                    }
                }
                com.bytedance.sdk.openadsdk.c.d.a(e.this.c, e.this.d, e.this.r, map);
                if (!e.this.g && e.this.e != null && (countDownView = e.this.e.getCountDownView()) != null) {
                    countDownView.setCountdownListener(new TTCountdownView.a() { // from class: com.bytedance.sdk.openadsdk.component.splash.e.5.2
                        @Override // com.bytedance.sdk.openadsdk.core.widget.TTCountdownView.a
                        public void a() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.widget.TTCountdownView.a
                        public void b() {
                            if (e.this.f != null) {
                                e.this.f.onAdTimeOver();
                            }
                            try {
                                if (e.this.j != null) {
                                    if (e.this.j.z()) {
                                        e.this.j.c(true);
                                    }
                                    if (!e.this.v.get()) {
                                        e.this.j.b();
                                    }
                                    e.this.j.l();
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    });
                    countDownView.a();
                }
                if (e.this.f != null) {
                    e.this.f.onAdShow(e.this.e, e.this.d.y());
                }
                if (e.this.d.R()) {
                    ah.a(e.this.d, view);
                }
                t.b("TTSplashAdImpl", "bindViewInteraction 开屏广告展示");
            }
        });
        emptyView.setNeedCheckingShow(true);
        HashMap map = new HashMap();
        map.put("splash_show_type", Integer.valueOf(this.p));
        com.bytedance.sdk.openadsdk.core.a.a aVar2 = new com.bytedance.sdk.openadsdk.core.a.a(this.c, this.d, this.r, 4);
        aVar2.a(map);
        aVar2.a(this.e);
        aVar2.b(this.e.getDislikeView());
        aVar2.a(this.i);
        aVar2.a(new com.bytedance.sdk.openadsdk.core.a.b.a() { // from class: com.bytedance.sdk.openadsdk.component.splash.e.6
            @Override // com.bytedance.sdk.openadsdk.core.a.b.a
            public void a(View view, int i) {
                if (e.this.f != null) {
                    e.this.f.onAdClicked(view, i);
                }
                if (i == 4 || i == -1) {
                    return;
                }
                TTCountdownView countDownView = e.this.e.getCountDownView();
                if (countDownView != null) {
                    countDownView.setCountdownListener(null);
                    if (e.this.j != null && !e.this.o) {
                        e.this.e.setVoiceViewImageResource(ab.d(e.this.c, "tt_splash_mute"));
                        e eVar = e.this;
                        eVar.o = !eVar.o;
                        e.this.j.c(true);
                    }
                }
                e.this.f1609b = 0;
            }
        });
        this.e.setOnClickListenerInternal(aVar2);
        this.e.setOnTouchListenerInternal(aVar2);
        this.e.setSkipListener(new AnonymousClass7());
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.splash.e$7, reason: invalid class name */
    class AnonymousClass7 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.splash.e$7$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass7.onClick_aroundBody0((AnonymousClass7) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("TTSplashAdImpl.java", AnonymousClass7.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.component.splash.e$7", "android.view.View", "arg0", "", "void"), 538);
        }

        AnonymousClass7() {
        }

        static final void onClick_aroundBody0(AnonymousClass7 anonymousClass7, View view, org.a.a.a aVar) {
            if (e.this.d != null && e.this.d.w() != null && e.this.n && e.this.j != null) {
                e.this.j.l();
                if (!e.this.v.get()) {
                    e eVar = e.this;
                    eVar.a(eVar.r, "feed_break");
                }
            }
            if (!TextUtils.isEmpty(e.this.d.M())) {
                com.bytedance.sdk.openadsdk.c.d.a(e.this.c, e.this.h > 0 ? System.currentTimeMillis() - e.this.h : 0L, e.this.d);
            }
            if (e.this.f != null) {
                e.this.f1609b = 0;
                e.this.f.onAdSkip();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        d dVar = this.j;
        if (dVar != null) {
            com.bytedance.sdk.openadsdk.c.d.a(this.c, this.d, str, str2, this.j.o(), this.j.q(), ah.a(this.d, dVar.n(), this.j.t()));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTSplashAd
    public View getSplashView() {
        k kVar = this.d;
        if (kVar == null || kVar.w() == null || this.e.getVideoContainer() == null || this.k == null || c()) {
            return this.e;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTSplashAd
    public int getInteractionType() {
        k kVar = this.d;
        if (kVar == null) {
            return -1;
        }
        return kVar.y();
    }

    @Override // com.bytedance.sdk.openadsdk.TTSplashAd
    public void setSplashInteractionListener(TTSplashAd.AdInteractionListener adInteractionListener) {
        this.f = adInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.TTSplashAd
    public void setDownloadListener(TTAppDownloadListener tTAppDownloadListener) {
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.i;
        if (aVar != null) {
            aVar.a(tTAppDownloadListener);
        }
    }

    private com.bytedance.sdk.openadsdk.downloadnew.core.a a(k kVar) {
        if (kVar.y() == 4) {
            return com.bytedance.sdk.openadsdk.downloadnew.a.a(this.c, kVar, this.r);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTSplashAd
    public void setNotAllowSdkCountdown() {
        this.g = true;
        TsView tsView = this.e;
        if (tsView != null) {
            tsView.setSkipIconVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTSplashAd
    public Map<String, Object> getMediaExtraInfo() {
        k kVar = this.d;
        if (kVar != null) {
            return kVar.U();
        }
        return null;
    }

    public boolean a() {
        k kVar = this.d;
        return (kVar == null || kVar.u() == null) ? false : true;
    }

    private void a(int i) {
        TsView tsView = this.e;
        if (tsView != null) {
            tsView.setCountDownTime(i);
        }
    }
}
