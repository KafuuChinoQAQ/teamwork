package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.ak;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.w;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.WebView;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f implements c, d, ak.a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private WeakReference<c.InterfaceC0066c> C;
    private WeakReference<a> D;
    private int E;
    private int F;
    private long R;
    private int T;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f1869b;
    private final WeakReference<ViewGroup> c;
    private com.bytedance.sdk.openadsdk.core.video.c.d g;
    private c.a h;
    private long k;
    private List<Runnable> l;
    private boolean m;
    private final WeakReference<Context> n;
    private final boolean o;
    private final k r;
    private String u;
    private WeakReference<e> v;
    private final ak d = new ak(this);
    private long e = 0;
    private long f = 0;
    private long i = 0;
    private long j = 0;
    private boolean p = false;
    private boolean q = false;
    private boolean s = true;
    private boolean t = false;
    private long w = 0;
    private boolean x = false;
    private boolean y = false;
    private boolean z = false;
    private boolean A = false;
    private boolean B = true;
    private int G = 0;
    private boolean H = false;
    private boolean I = true;
    private final Runnable J = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.f.2
        @Override // java.lang.Runnable
        public void run() {
            if (f.this.g != null) {
                f.this.g.e();
            }
        }
    };
    private final Runnable K = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.f.3
        @Override // java.lang.Runnable
        public void run() {
            if (f.this.h != null) {
                f.this.h.a();
            }
        }
    };
    private final Runnable L = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.f.4
        @Override // java.lang.Runnable
        public void run() {
            if (f.this.g != null) {
                if (f.this.k <= 0) {
                    f.this.g.e();
                }
                f.this.g.f();
            }
            f.this.d.postDelayed(this, 200L);
        }
    };
    private int M = 0;
    private long N = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Runnable f1868a = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.f.5
        @Override // java.lang.Runnable
        public void run() {
            if (f.this.f1869b != null) {
                f.this.f1869b.a(f.this.r, f.this.n, false);
                f.this.f1869b.w();
                f.this.d(true);
                t.e("NativeVideoController", "出错后展示结果页、、、、、、、showAdCard");
            }
        }
    };
    private long O = 0;
    private long P = 0;
    private boolean Q = false;
    private final BroadcastReceiver S = new BroadcastReceiver() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.f.6
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.intent.action.SCREEN_OFF".equals(action)) {
                f.this.h();
            } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                f.this.d(context);
            }
        }
    };
    private boolean U = false;

    public class AjcClosure1 extends org.a.b.a.a {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.a.b.a.a
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            return f.inflate_aroundBody0((f) objArr2[0], (LayoutInflater) objArr2[1], org.a.b.a.b.bM(objArr2[2]), (ViewGroup) objArr2[3], org.a.b.a.b.bO(objArr2[4]), (org.a.a.a) objArr2[5]);
        }
    }

    public interface a {
        void a(int i);

        void e();
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("NativeVideoController.java", f.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 157);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(Map<String, Object> map) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void f(b bVar, View view) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long p() {
        return 0L;
    }

    public void a(TTDrawFeedAd.DrawVideoListener drawVideoListener) {
        h hVar = this.f1869b;
        if (hVar != null) {
            hVar.a(drawVideoListener);
        }
    }

    public void a(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return;
        }
        this.E = i;
        this.F = i2;
        t.b("NativeVideoController", "width=" + i + "height=" + i2);
    }

    private boolean z() {
        t.b("NativeVideoController", "retryCount=" + this.G);
        int i = this.G;
        if (1 <= i) {
            h hVar = this.f1869b;
            if (hVar != null) {
                hVar.w();
                this.f1869b.a(this.r, this.n, false);
            }
            return false;
        }
        if (this.g == null) {
            return false;
        }
        this.G = i + 1;
        t.b("NativeVideoController", "isPlaying=" + this.g.g() + ",isPaused=" + this.g.i() + ",isPrepared=" + this.g.k() + ",isStarted=" + this.g.h());
        return (this.g.g() && this.g.i() && this.g.k() && this.g.h()) ? false : true;
    }

    @SuppressLint({"InflateParams"})
    private void b(Context context) {
        View viewC;
        EnumSet enumSetNoneOf = EnumSet.noneOf(b.a.class);
        enumSetNoneOf.add(b.a.hideCloseBtn);
        enumSetNoneOf.add(b.a.hideBackBtn);
        if (this.s) {
            viewC = c(context);
        } else {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context.getApplicationContext());
            int iF = ab.f(context, "tt_video_detail_layout");
            viewC = (View) com.ximalaya.a.c.Hm().a(new AjcClosure1(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(iF), null, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(iF), null, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        }
        if (viewC == null) {
            return;
        }
        if (this.s) {
            this.f1869b = new h(context, viewC, true, enumSetNoneOf, this.r, this, a());
        } else {
            this.f1869b = new g(context, viewC, true, enumSetNoneOf, this.r, this, false);
        }
        this.f1869b.a(this);
    }

    static final View inflate_aroundBody0(f fVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    private View c(Context context) {
        Resources resources = context.getResources();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setId(ab.e(context, "tt_root_view"));
        relativeLayout.setBackgroundColor(WebView.NIGHT_MODE_COLOR);
        RelativeLayout relativeLayout2 = new RelativeLayout(context);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        relativeLayout2.setId(ab.e(context, "tt_video_loading_retry_layout"));
        relativeLayout2.setBackgroundColor(0);
        relativeLayout2.setGravity(17);
        relativeLayout2.setLayoutParams(layoutParams);
        relativeLayout.addView(relativeLayout2);
        ImageView imageView = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        imageView.setId(ab.e(context, "tt_video_loading_cover_image"));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setLayoutParams(layoutParams2);
        relativeLayout2.addView(imageView);
        ProgressBar progressBar = new ProgressBar(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()));
        progressBar.setId(ab.e(context, "tt_video_loading_progress"));
        layoutParams3.addRule(13, -1);
        progressBar.setLayoutParams(layoutParams3);
        progressBar.setIndeterminateDrawable(ab.c(context, "tt_video_loading_progress_bar"));
        relativeLayout2.addView(progressBar);
        ImageView imageView2 = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        imageView2.setId(ab.e(context, "tt_video_play"));
        layoutParams4.addRule(13, -1);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(ab.d(context, "tt_play_movebar_textpage"));
        imageView2.setVisibility(8);
        imageView2.setLayoutParams(layoutParams4);
        relativeLayout.addView(imageView2);
        ProgressBar progressBar2 = new ProgressBar(context, null, ab.g(context, "tt_Widget_ProgressBar_Horizontal"));
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 1.5f, resources.getDisplayMetrics()));
        progressBar2.setMax(100);
        progressBar2.setId(ab.e(context, "tt_video_progress"));
        progressBar2.setBackgroundColor(0);
        progressBar2.setIndeterminateDrawable(null);
        progressBar2.setProgressDrawable(ab.c(context, "tt_video_progress_drawable"));
        progressBar2.setVisibility(8);
        layoutParams5.addRule(12, -1);
        progressBar2.setLayoutParams(layoutParams5);
        relativeLayout.addView(progressBar2);
        ViewStub viewStub = new ViewStub(context);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -1);
        viewStub.setId(ab.e(context, "tt_video_ad_cover"));
        viewStub.setLayoutParams(layoutParams6);
        viewStub.setLayoutResource(ab.f(context, "tt_video_ad_cover_layout"));
        relativeLayout.addView(viewStub);
        ViewStub viewStub2 = new ViewStub(context);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(13, -1);
        viewStub2.setId(ab.e(context, "tt_video_draw_layout_viewStub"));
        viewStub2.setLayoutParams(layoutParams7);
        viewStub2.setLayoutResource(ab.f(context, "tt_video_draw_btn_layout"));
        relativeLayout.addView(viewStub2);
        return relativeLayout;
    }

    public f(Context context, ViewGroup viewGroup, k kVar, String str, boolean z) {
        this.u = "embeded_ad";
        this.E = 0;
        this.F = 0;
        this.T = 1;
        this.T = w.c(context);
        b(z);
        this.u = str;
        try {
            this.E = viewGroup.getWidth();
            this.F = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        this.c = new WeakReference<>(viewGroup);
        this.n = new WeakReference<>(context);
        this.r = kVar;
        b(context);
        this.o = Build.VERSION.SDK_INT >= 17;
    }

    public f(Context context, ViewGroup viewGroup, k kVar, String str) {
        this.u = "embeded_ad";
        this.E = 0;
        this.F = 0;
        this.T = 1;
        this.T = w.c(context);
        try {
            this.E = viewGroup.getWidth();
            this.F = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        this.c = new WeakReference<>(viewGroup);
        this.u = str;
        this.n = new WeakReference<>(context);
        this.r = kVar;
        b(context);
        this.o = Build.VERSION.SDK_INT >= 17;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public h u() {
        return this.f1869b;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(c.InterfaceC0066c interfaceC0066c) {
        this.C = new WeakReference<>(interfaceC0066c);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean a(String str, String str2, int i, int i2, List<String> list, String str3, long j, boolean z) {
        t.b("tag_video_play", "[video] start NativeVideoController#playVideoUrl and video url is :\r\n" + str);
        if (TextUtils.isEmpty(str)) {
            t.e("tag_video_play", "[video] play video stop , because no video info");
            return false;
        }
        this.t = z;
        this.i = j;
        if (j <= 0) {
            this.q = false;
            this.p = false;
        }
        if (j > 0) {
            this.i = j;
            long j2 = this.j;
            long j3 = this.i;
            if (j2 <= j3) {
                j2 = j3;
            }
            this.j = j2;
        }
        h hVar = this.f1869b;
        if (hVar != null) {
            hVar.e();
            if (this.M == 0) {
                this.f1869b.d();
            }
            this.f1869b.c(i, i2);
            this.f1869b.c(this.c.get());
            this.f1869b.a(i, i2);
        }
        if (this.g == null) {
            this.g = new com.bytedance.sdk.openadsdk.core.video.c.d(this.d);
        }
        t.b("tag_video_play", "[video] new MediaPlayer");
        this.f = 0L;
        try {
            a(str);
            return true;
        } catch (Exception e) {
            t.e("tag_video_play", "[video] invoke NativeVideoController#playVideo cause exception :" + e.toString());
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public com.bytedance.sdk.openadsdk.core.video.c.d t() {
        return this.g;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long m() {
        return this.i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(long j) {
        this.i = j;
        long j2 = this.j;
        long j3 = this.i;
        if (j2 <= j3) {
            j2 = j3;
        }
        this.j = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void b(boolean z) {
        this.s = z;
        h hVar = this.f1869b;
        if (hVar != null) {
            hVar.c(z);
        }
    }

    public boolean a() {
        return this.s;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean s() {
        return this.x;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void b(long j) {
        this.w = j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long r() {
        return this.k;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void c(long j) {
        this.k = j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long o() {
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.g;
        if (dVar == null) {
            return 0L;
        }
        return dVar.o() + this.w;
    }

    public boolean b() {
        return this.t;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void c(boolean z) {
        this.t = z;
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.g;
        if (dVar != null) {
            dVar.a(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean v() {
        return this.z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public int q() {
        return com.bytedance.sdk.openadsdk.core.video.d.a.a(this.j, this.k);
    }

    private void a(String str) {
        t.b("tag_video_play", "[video] NativeVideoController#playVideo has invoke !");
        if (this.g != null) {
            com.bytedance.sdk.openadsdk.core.video.a.a aVar = new com.bytedance.sdk.openadsdk.core.video.a.a();
            aVar.f1830a = str;
            k kVar = this.r;
            if (kVar != null) {
                if (kVar.w() != null) {
                    aVar.d = this.r.w().j();
                }
                aVar.f1831b = String.valueOf(ah.d(this.r.M()));
            }
            aVar.c = 0;
            this.g.a(aVar);
            t.b("tag_video_play", "[video] MediaPlayerProxy has setDataSource !");
        }
        this.e = System.currentTimeMillis();
        if (!TextUtils.isEmpty(str)) {
            this.f1869b.d(8);
            this.f1869b.d(0);
            a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.f.1
                @Override // java.lang.Runnable
                public void run() {
                    f.this.e = System.currentTimeMillis();
                    f.this.f1869b.c(0);
                    if (f.this.g == null || f.this.i != 0) {
                        if (f.this.g != null) {
                            f.this.g.a(true, f.this.i, !f.this.t);
                        }
                    } else {
                        f.this.g.a(true, 0L, !f.this.t);
                    }
                    if (f.this.d != null) {
                        f.this.d.postDelayed(f.this.J, 100L);
                    }
                    f.this.A();
                }
            });
        }
        if (this.s) {
            x();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        B();
        this.d.postDelayed(this.L, 800L);
    }

    private void B() {
        this.d.removeCallbacks(this.L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(e eVar) {
        this.v = new WeakReference<>(eVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long n() {
        if (t() == null) {
            return 0L;
        }
        return t().n();
    }

    private void b(int i) {
        h hVar;
        this.M++;
        if (C() && (hVar = this.f1869b) != null) {
            hVar.w();
            c.a aVar = this.h;
            if (aVar != null) {
                aVar.a(this.f, com.bytedance.sdk.openadsdk.core.video.d.a.a(this.i, this.k));
            }
            this.f = System.currentTimeMillis() - this.e;
            if (!ah.a(this.r) || this.M >= 2) {
                this.f1869b.a(this.r, this.n, true);
            }
            if (!this.q) {
                com.bytedance.sdk.openadsdk.c.d.a(this.n.get(), this.r, this.u, "feed_over", o(), 100, c());
                this.q = true;
                long j = this.k;
                a(j, j);
                long j2 = this.k;
                this.i = j2;
                this.j = j2;
            }
            if (!this.s && this.Q) {
                e(this.f1869b, null);
            }
            this.z = true;
            if (!ah.a(this.r) || this.M >= 2) {
                return;
            }
            g();
        }
    }

    private boolean C() {
        WeakReference<Context> weakReference = this.n;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    private void a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (this.f1869b.k() && this.m) {
            runnable.run();
        } else {
            b(runnable);
        }
    }

    private void b(Runnable runnable) {
        if (this.l == null) {
            this.l = Collections.synchronizedList(new ArrayList());
        }
        this.l.add(runnable);
    }

    private void D() {
        List<Runnable> list = this.l;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = new ArrayList(this.l).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.l.clear();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(c.a aVar) {
        this.h = aVar;
    }

    protected Map<String, Object> c() {
        return ah.a(this.r, n(), t());
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void h() {
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.g;
        if (dVar != null) {
            dVar.b();
        }
        if (this.q || !this.p) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            if (com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_single_app_data_class", "IsCanLoadPauseLog", true)) {
                com.bytedance.sdk.openadsdk.c.d.a(this.n.get(), this.r, this.u, "feed_pause", o(), q(), c());
            }
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_single_app_data_class", "IsCanLoadPauseLog", (Boolean) true);
        } else {
            if (com.bytedance.sdk.openadsdk.core.t.a().b()) {
                com.bytedance.sdk.openadsdk.c.d.a(this.n.get(), this.r, this.u, "feed_pause", o(), q(), c());
            }
            com.bytedance.sdk.openadsdk.core.t.a().a(true);
        }
    }

    public void d() {
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.g;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void i() {
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.g;
        if (dVar != null) {
            dVar.d();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void j() {
        h hVar = this.f1869b;
        if (hVar != null) {
            hVar.e();
        }
        h hVar2 = this.f1869b;
        if (hVar2 != null) {
            hVar2.u();
        }
        E();
    }

    public void g(boolean z) {
        h hVar = this.f1869b;
        if (hVar != null) {
            hVar.e();
        }
        h hVar2 = this.f1869b;
        if (hVar2 != null && z) {
            hVar2.u();
        }
        E();
    }

    private void E() {
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.g;
        if (dVar != null) {
            dVar.a(false, this.i, !this.t);
            A();
        }
        if (this.p) {
            com.bytedance.sdk.openadsdk.c.d.a(this.n.get(), this.r, this.u, "feed_continue", o(), q(), c());
        }
    }

    public void d(long j) {
        this.i = j;
        long j2 = this.j;
        long j3 = this.i;
        if (j2 <= j3) {
            j2 = j3;
        }
        this.j = j2;
        h hVar = this.f1869b;
        if (hVar != null) {
            hVar.e();
        }
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.g;
        if (dVar != null) {
            dVar.a(true, this.i, !this.t);
            A();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void k() {
        a(true);
    }

    public void e(long j) {
        this.N = j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(boolean z) {
        if (this.s) {
            this.N = o();
        }
        if (!this.q && this.p) {
            if (z) {
                com.bytedance.sdk.openadsdk.c.d.a(this.n.get(), this.r, this.u, "feed_break", this.N, q(), c());
                this.q = false;
            } else {
                com.bytedance.sdk.openadsdk.c.d.a(this.n.get(), this.r, this.u, "feed_pause", this.N, q(), c());
            }
        }
        l();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void l() {
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.g;
        if (dVar != null) {
            dVar.c();
            this.g = null;
        }
        if (!ah.a(this.r) || this.M == 2) {
            this.f1869b.a(this.r, this.n, true);
        }
        ak akVar = this.d;
        if (akVar != null) {
            akVar.removeCallbacks(this.L);
            this.d.removeCallbacks(this.K);
            this.d.removeCallbacks(this.J);
            this.d.removeCallbacksAndMessages(null);
        }
        B();
        List<Runnable> list = this.l;
        if (list != null) {
            list.clear();
        }
        if (this.s) {
            y();
        }
    }

    private void F() {
        this.P = SystemClock.elapsedRealtime() - this.O;
        if (this.p) {
            return;
        }
        Map<String, Object> mapA = ah.a(this.P, this.r, t());
        if (this.B) {
            com.bytedance.sdk.openadsdk.c.d.j(this.n.get(), this.r, this.u, "feed_auto_play", mapA);
        } else if (this.i <= 0) {
            com.bytedance.sdk.openadsdk.c.d.j(this.n.get(), this.r, this.u, "feed_play", mapA);
        }
        this.p = true;
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ak.a
    public void a(Message message) {
        WeakReference<Context> weakReference;
        WeakReference<a> weakReference2;
        if (this.f1869b == null || message == null || (weakReference = this.n) == null || weakReference.get() == null) {
            return;
        }
        int i = message.what;
        switch (i) {
            case 108:
                if ((message.obj instanceof Long) && ((Long) message.obj).longValue() > 0) {
                    this.k = ((Long) message.obj).longValue();
                    break;
                }
                break;
            case 109:
                if (message.obj instanceof Long) {
                    this.i = ((Long) message.obj).longValue();
                    long j = this.j;
                    long j2 = this.i;
                    if (j <= j2) {
                        j = j2;
                    }
                    this.j = j;
                    a(this.i, this.k);
                }
                break;
            default:
                switch (i) {
                    case TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY /* 302 */:
                        b(message.what);
                        break;
                    case TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER /* 303 */:
                        int i2 = message.arg1;
                        int i3 = message.arg2;
                        b(i2, i3);
                        t.e("NativeVideoController", "CALLBACK_ON_ERROR、、before isVideoPlaying、、、、、");
                        if (!f() || i3 == -1004) {
                            t.e("NativeVideoController", "出错后 errorcode,extra、、、、、、、" + i2 + Constants.ACCEPT_TIME_SEPARATOR_SP + i3);
                            if (c(i2, i3)) {
                                t.e("NativeVideoController", "出错后展示结果页、、、、、、、");
                                this.f1869b.a(this.r, this.n, false);
                                d(true);
                                l();
                            }
                            h hVar = this.f1869b;
                            if (hVar != null) {
                                hVar.w();
                            }
                            c.a aVar = this.h;
                            if (aVar != null) {
                                aVar.b(this.f, com.bytedance.sdk.openadsdk.core.video.d.a.a(this.i, this.k));
                            }
                            WeakReference<c.InterfaceC0066c> weakReference3 = this.C;
                            if (weakReference3 != null && weakReference3.get() != null && !f()) {
                                this.C.get().a(i2, i3);
                                break;
                            }
                        }
                        break;
                    case TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE /* 304 */:
                        int i4 = message.arg1;
                        h hVar2 = this.f1869b;
                        if (hVar2 != null) {
                            if (i4 == 3 || i4 == 702) {
                                this.f1869b.w();
                                this.d.removeCallbacks(this.f1868a);
                                this.H = false;
                            } else if (i4 == 701) {
                                hVar2.t();
                                this.d.postDelayed(this.f1868a, 8000L);
                                this.H = true;
                            }
                        }
                        if (this.o && i4 == 3) {
                            if (this.s && (weakReference2 = this.D) != null && weakReference2.get() != null) {
                                this.D.get().e();
                            }
                            this.d.removeCallbacks(this.f1868a);
                        }
                        if (this.o && i4 == 3) {
                            F();
                            break;
                        }
                        break;
                    case 305:
                        WeakReference<c.InterfaceC0066c> weakReference4 = this.C;
                        if (weakReference4 != null && weakReference4.get() != null) {
                            this.C.get().f();
                        }
                        ak akVar = this.d;
                        if (akVar != null) {
                            akVar.removeCallbacks(this.K);
                        }
                        if (!this.o) {
                            F();
                        }
                        h hVar3 = this.f1869b;
                        if (hVar3 != null) {
                            hVar3.w();
                        }
                        this.d.removeCallbacks(this.f1868a);
                        break;
                    case TbsListener.ErrorCode.THROWABLE_QBSDK_INIT /* 306 */:
                        h hVar4 = this.f1869b;
                        if (hVar4 != null) {
                            hVar4.w();
                        }
                        break;
                    default:
                        switch (i) {
                            case TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_NULL /* 308 */:
                                t.e("NativeVideoController", "播放器状态出错 STAT_ERROR 200 、、、、、、、");
                                G();
                                b(TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_NULL, 0);
                                break;
                            case 309:
                                t.c("NativeVideoController", "SSMediaPlayerWrapper 释放了。。。。。");
                                break;
                            default:
                                switch (i) {
                                    case 311:
                                        I();
                                        break;
                                    case TbsListener.ErrorCode.ERROR_TBSCORE_SHARE_DIR /* 312 */:
                                        if (z()) {
                                            t.e("NativeVideoController", "CALLBACK_ON_RETRY_VIDEO_TIME-....重试....");
                                            l();
                                            this.g = null;
                                            a(this.r.w().g(), this.r.J(), this.E, this.F, null, this.r.M(), 0L, b());
                                        } else {
                                            t.c("NativeVideoController", "不满足条件，无法重试");
                                        }
                                        break;
                                    case TbsListener.ErrorCode.ERROR_CANLOADVIDEO_RETURN_FALSE /* 313 */:
                                        H();
                                        break;
                                    case TbsListener.ErrorCode.ERROR_CANLOADVIDEO_RETURN_NULL /* 314 */:
                                        try {
                                            ((Boolean) message.obj).booleanValue();
                                            break;
                                        } catch (Throwable unused) {
                                        }
                                        this.O = SystemClock.elapsedRealtime();
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    private void b(int i, int i2) {
        if (this.r == null) {
            return;
        }
        boolean zF = f();
        String str = zF ? "play_error" : "play_start_error";
        Map<String, Object> mapA = ah.a(this.r, i, i2, t());
        if (zF) {
            mapA.put("duration", Long.valueOf(o()));
            mapA.put("percent", Integer.valueOf(q()));
            mapA.put("buffers_time", Long.valueOf(n()));
        }
        com.bytedance.sdk.openadsdk.c.d.k(this.n.get(), this.r, this.u, str, mapA);
    }

    private void G() {
        if (this.c.get() == null || x.a(this.c.get(), 20, 0)) {
            return;
        }
        t.e("NativeVideoController", "onStateError 出错后展示结果页、、、、、、、");
        this.f1869b.a(this.r, this.n, false);
        d(true);
        l();
    }

    private void H() {
        t.b("NativeVideoController", "before auseWhenInvisible、、、、、、、");
        if (this.c.get() == null || x.a(this.c.get(), 20, 0)) {
            return;
        }
        t.b("NativeVideoController", "in pauseWhenInvisible、、、、、、、");
        d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void I() {
        t.b("ChangeVideoSize", "[step-0]  TAG is 'ChangeVideoSize' ....... start  changeVideoSize >>>>>>>>>>>>>>>>>>>>>>>");
        try {
            RelativeLayout.LayoutParams layoutParams = null;
            boolean z = false;
            if (this.n != null && this.n.get() != null && J() != null && this.g != null && this.g.a() != null) {
                boolean z2 = this.n.get().getResources().getConfiguration().orientation == 1;
                t.b("ChangeVideoSize", "[step-2] >>>>> isVectical=" + z2);
                float fC = (float) ai.c(this.n.get());
                t.b("ChangeVideoSize", "[step-3] >>>>> screenWidth=" + fC + ",screenHeight=" + ((float) ai.d(this.n.get())));
                MediaPlayer mediaPlayerA = this.g.a();
                float videoWidth = (float) mediaPlayerA.getVideoWidth();
                float videoHeight = (float) mediaPlayerA.getVideoHeight();
                t.b("ChangeVideoSize", "[step-4] Get the videoWidth and videoHeight from mediaPlayer , videoHeight=" + videoHeight + ",videoWidth=" + videoWidth);
                if (videoWidth >= videoHeight) {
                    if (videoHeight > 0.0f && videoWidth > 0.0f) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("[step-5] >>  videoWidth < videoHeight ->value:>>");
                        sb.append(videoWidth < videoHeight);
                        sb.append(">>, if value is false: continue to perform ....");
                        t.b("ChangeVideoSize", sb.toString());
                        float f = z2 ? (videoHeight * fC) / videoWidth : 0.0f;
                        t.b("ChangeVideoSize", "[step-6] >>>>> vHeight = (videoHeight * screenWidth) / videoWidth --> calculate the adaptive height , vHeight=" + f);
                        if (Float.valueOf(f).isNaN()) {
                            return;
                        }
                        t.b("ChangeVideoSize", "[step-7]  >>>>> vHeight check pass !");
                        if (z2) {
                            layoutParams = new RelativeLayout.LayoutParams((int) fC, (int) f);
                            layoutParams.addRule(13);
                        }
                        if (layoutParams == null) {
                            return;
                        }
                        t.b("ChangeVideoSize", "[step-8] >>>>> create LayoutParams finish ! >> screenWidth = " + fC + "，vHeight =" + f);
                        if (J() instanceof TextureView) {
                            ((TextureView) J()).setLayoutParams(layoutParams);
                            t.b("ChangeVideoSize", "[step-9] >>>>> setLayoutParams to TextureView complete ! >>>>>>>");
                        } else if (J() instanceof SurfaceView) {
                            ((SurfaceView) J()).setLayoutParams(layoutParams);
                            t.b("ChangeVideoSize", "[step-9] >>>>> setLayoutParams to SurfaceView complete !>>>>>>>");
                        }
                        t.b("ChangeVideoSize", "[step-10] end : changeVideoSize has complete ! >>>>>>>>>>>>>>>>>>>>>>>>>>>>> ");
                        return;
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("[step-5] >> (videoWidth < videoHeight || videoHeight <= 0 || videoWidth <= 0) ->value:>>");
                sb2.append(videoWidth < videoHeight);
                sb2.append(">>, if value is false: continue to perform ....");
                t.b("ChangeVideoSize", sb2.toString());
                return;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append("[step-1] >>>>> mContextRef=");
            sb3.append(this.n);
            sb3.append(",mContextRef.get()=");
            sb3.append(this.n != null ? this.n.get() : null);
            sb3.append(",getIRenderView() =");
            sb3.append(J());
            t.b("ChangeVideoSize", sb3.toString());
            StringBuilder sb4 = new StringBuilder();
            sb4.append("[step-1] >>>>> mMediaPlayerProxy == null:");
            sb4.append(this.g == null);
            sb4.append(",mMediaPlayerProxy.getMediaPlayer() == null:");
            if (this.g != null && this.g.a() == null) {
                z = true;
            }
            sb4.append(z);
            t.b("ChangeVideoSize", sb4.toString());
        } catch (Throwable th) {
            t.b("ChangeVideoSize", "[step-11] >>>>> changeVideoSize error !!!!! ：" + th.toString());
        }
    }

    private com.bytedance.sdk.openadsdk.core.video.renderview.b J() {
        h hVar;
        WeakReference<Context> weakReference = this.n;
        if (weakReference == null || weakReference.get() == null || this.n.get().getResources().getConfiguration().orientation != 1 || (hVar = this.f1869b) == null) {
            return null;
        }
        return hVar.o();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, View view) {
        if (this.g == null || !C()) {
            return;
        }
        if (this.g.g()) {
            h();
            this.f1869b.b(true, false);
            this.f1869b.c();
            return;
        }
        if (!this.g.i()) {
            h hVar = this.f1869b;
            if (hVar != null) {
                hVar.c(this.c.get());
            }
            d(this.i);
            h hVar2 = this.f1869b;
            if (hVar2 != null) {
                hVar2.b(false, false);
                return;
            }
            return;
        }
        g(false);
        h hVar3 = this.f1869b;
        if (hVar3 != null) {
            hVar3.b(false, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, int i) {
        if (this.g == null) {
            return;
        }
        A();
        a(this.R, c(i));
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(b bVar, int i) {
        if (this.g != null) {
            B();
        }
        h hVar = this.f1869b;
        if (hVar != null) {
            hVar.c();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, int i, boolean z) {
        if (C()) {
            long jL = (long) (((((long) i) * this.k) * 1.0f) / ab.l(this.n.get(), "tt_video_progress_max"));
            if (this.k > 0) {
                this.R = (int) jL;
            } else {
                this.R = 0L;
            }
            h hVar = this.f1869b;
            if (hVar != null) {
                hVar.a(this.R);
            }
        }
    }

    private void a(long j, long j2) {
        this.i = j;
        this.k = j2;
        this.f1869b.a(j, j2);
        this.f1869b.a(com.bytedance.sdk.openadsdk.core.video.d.a.a(j, j2));
        try {
            if (this.h != null) {
                this.h.a(j, j2);
            }
        } catch (Throwable th) {
            t.c("NativeVideoController", "onProgressUpdate error: ", th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(b bVar, View view) {
        b(bVar, view, false, false);
    }

    public void b(b bVar, View view, boolean z, boolean z2) {
        if (C()) {
            h(!this.Q);
            if (!(this.n.get() instanceof Activity)) {
                t.b("NativeVideoController", "context is not activity, not support this function.");
                return;
            }
            if (this.Q) {
                a(z ? 8 : 0);
                h hVar = this.f1869b;
                if (hVar != null) {
                    hVar.a(this.c.get());
                    this.f1869b.b(false);
                }
            } else {
                a(1);
                h hVar2 = this.f1869b;
                if (hVar2 != null) {
                    hVar2.b(this.c.get());
                    this.f1869b.b(false);
                }
            }
            WeakReference<e> weakReference = this.v;
            e eVar = weakReference != null ? weakReference.get() : null;
            if (eVar != null) {
                eVar.a(this.Q);
            }
        }
    }

    public void a(int i) {
        if (C()) {
            boolean z = i == 0 || i == 8;
            Context context = this.n.get();
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                try {
                    activity.setRequestedOrientation(i);
                } catch (Throwable unused) {
                }
                if (!z) {
                    activity.getWindow().setFlags(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
                } else {
                    activity.getWindow().clearFlags(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void c(b bVar, View view) {
        h hVar = this.f1869b;
        if (hVar != null) {
            hVar.g();
        }
        a(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, View view, boolean z, boolean z2) {
        if (this.s) {
            h();
        }
        if (z && !this.s && !e()) {
            this.f1869b.b(!f(), false);
            this.f1869b.a(z2, true, false);
        }
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.g;
        if (dVar != null && dVar.g()) {
            this.f1869b.c();
            this.f1869b.b();
        } else {
            this.f1869b.c();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void d(b bVar, View view) {
        if (this.Q) {
            h(false);
            h hVar = this.f1869b;
            if (hVar != null) {
                hVar.b(this.c.get());
            }
            a(1);
            return;
        }
        a(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void e(b bVar, View view) {
        a(bVar, view, false);
    }

    public void a(b bVar, View view, boolean z) {
        K();
    }

    private void K() {
        if (C()) {
            h(!this.Q);
            if (!(this.n.get() instanceof Activity)) {
                t.b("NativeVideoController", "context is not activity, not support this function.");
                return;
            }
            h hVar = this.f1869b;
            if (hVar != null) {
                hVar.b(this.c.get());
                this.f1869b.b(false);
            }
            a(1);
            WeakReference<e> weakReference = this.v;
            e eVar = weakReference != null ? weakReference.get() : null;
            if (eVar != null) {
                eVar.a(this.Q);
            }
        }
    }

    private void h(boolean z) {
        this.Q = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, SurfaceHolder surfaceHolder) {
        this.m = true;
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.g;
        if (dVar == null) {
            return;
        }
        dVar.a(surfaceHolder);
        D();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(b bVar, SurfaceHolder surfaceHolder) {
        this.m = false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, SurfaceTexture surfaceTexture) {
        this.m = true;
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.g;
        if (dVar == null) {
            return;
        }
        dVar.a(surfaceTexture);
        D();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(b bVar, SurfaceTexture surfaceTexture) {
        this.m = false;
    }

    public boolean e() {
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.g;
        return dVar == null || dVar.l();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void g() {
        if (w.c(n.a()) == 0) {
            return;
        }
        l();
        a(this.r.w().g(), this.r.J(), this.E, this.F, null, this.r.M(), 0L, b());
        d(false);
    }

    public boolean f() {
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.g;
        return dVar != null && dVar.g();
    }

    private void a(long j, boolean z) {
        if (this.g == null) {
            return;
        }
        if (z) {
            L();
        }
        this.g.a(j);
    }

    private boolean c(int i) {
        return this.f1869b.b(i);
    }

    private void L() {
        h hVar = this.f1869b;
        if (hVar != null) {
            hVar.c(0);
            this.f1869b.a(false, false);
            this.f1869b.b(false);
            this.f1869b.b();
            this.f1869b.d();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.d
    public void a(com.bytedance.sdk.openadsdk.core.widget.e.a aVar, String str) {
        switch (aVar) {
            case PAUSE_VIDEO:
                h();
                break;
            case RELEASE_VIDEO:
                a(true);
                break;
            case START_VIDEO:
                j();
                this.x = false;
                this.y = true;
                break;
        }
    }

    private boolean d(int i) {
        k kVar;
        int iC = w.c(n.a());
        if (iC == 0) {
            h();
            this.x = true;
            h hVar = this.f1869b;
            if (hVar != null) {
                hVar.a(this.r, this.n, false);
            }
        }
        if (iC != 4 && iC != 0) {
            h hVar2 = this.f1869b;
            if (hVar2 != null) {
                hVar2.e();
            }
            h();
            this.x = true;
            this.y = false;
            h hVar3 = this.f1869b;
            if (hVar3 != null && (kVar = this.r) != null) {
                return hVar3.a(i, kVar.w());
            }
        } else if (iC == 4) {
            this.x = false;
            h hVar4 = this.f1869b;
            if (hVar4 != null) {
                hVar4.q();
            }
        }
        return true;
    }

    private void a(Context context, int i) {
        if (!C() || context == null || this.T == i) {
            return;
        }
        this.T = i;
        if (i != 4 && i != 0) {
            this.y = false;
        }
        if (!this.y && !v()) {
            d(2);
        }
        WeakReference<a> weakReference = this.D;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.D.get().a(this.T);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Context context) {
        int iC = w.c(context);
        a(context, iC);
        if (iC == 4) {
            this.x = false;
        }
    }

    public void a(Context context) {
        int iC = w.c(context);
        a(context, iC);
        if (iC == 4) {
            this.x = false;
            j();
        }
    }

    public void x() {
        if (this.U || !this.I) {
            return;
        }
        Context applicationContext = n.a().getApplicationContext();
        this.U = true;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        try {
            applicationContext.registerReceiver(this.S, intentFilter);
        } catch (Exception unused) {
        }
    }

    public void y() {
        if (this.U && this.I) {
            Context applicationContext = n.a().getApplicationContext();
            this.U = false;
            try {
                applicationContext.unregisterReceiver(this.S);
            } catch (Exception unused) {
            }
        }
    }

    public void a(a aVar) {
        this.D = new WeakReference<>(aVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void d(boolean z) {
        this.z = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void e(boolean z) {
        this.B = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean w() {
        return this.H;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void f(boolean z) {
        this.I = z;
    }

    private boolean c(int i, int i2) {
        t.b("TTVideoLandingPageActivity", "OnError - Error code: " + i + " Extra code: " + i2);
        boolean z = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z;
    }
}
