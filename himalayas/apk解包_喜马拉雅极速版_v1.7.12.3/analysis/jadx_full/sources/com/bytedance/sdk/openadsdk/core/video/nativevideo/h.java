package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.r;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.renderview.SSRenderSurfaceView;
import com.bytedance.sdk.openadsdk.core.video.renderview.SSRenderTextureView;
import com.bytedance.sdk.openadsdk.core.widget.RoundImageView;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.ak;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.w;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.lang.ref.WeakReference;
import java.util.EnumSet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h implements b, com.bytedance.sdk.openadsdk.core.video.renderview.a, com.bytedance.sdk.openadsdk.core.widget.d.a, com.bytedance.sdk.openadsdk.core.widget.e.b, ak.a {
    com.bytedance.sdk.openadsdk.core.widget.e A;
    d B;
    boolean C;
    com.bytedance.sdk.openadsdk.downloadnew.core.a D;
    c E;
    com.bytedance.sdk.openadsdk.core.a.a F;
    com.bytedance.sdk.openadsdk.core.a.a G;
    TTDrawFeedAd.DrawVideoListener H;
    boolean I;
    private View J;
    private TextView K;
    private TextView L;
    private final String M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    View f1885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.bytedance.sdk.openadsdk.core.video.renderview.b f1886b;
    ImageView c;
    View d;
    View e;
    ImageView f;
    ViewStub g;
    View h;
    ImageView i;
    View j;
    RoundImageView k;
    TextView l;
    TextView m;
    TextView n;
    ProgressBar o;
    ViewStub p;
    int q;
    int r;
    int s;
    int t;
    boolean u;
    boolean v;
    int w;
    EnumSet<b.a> x;
    k y;
    Context z;

    public void a(long j) {
    }

    public void a(long j, long j2) {
    }

    public void a(Message message) {
    }

    public void a(View view, boolean z) {
    }

    public void a(ViewGroup viewGroup) {
    }

    public void a(String str) {
    }

    public void a(boolean z) {
    }

    public void b() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public void b(SurfaceTexture surfaceTexture) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public void b(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    public void b(ViewGroup viewGroup) {
    }

    public void b(boolean z) {
    }

    public boolean b(int i) {
        return false;
    }

    public void c() {
    }

    public boolean h() {
        return false;
    }

    public void l() {
    }

    public h(Context context, View view, boolean z, EnumSet<b.a> enumSet, k kVar, c cVar, boolean z2) throws Throwable {
        this.u = true;
        this.C = true;
        this.I = true;
        this.M = Build.MODEL;
        if (this instanceof g) {
            return;
        }
        this.z = n.a().getApplicationContext();
        c(z2);
        this.f1885a = view;
        this.u = z;
        this.x = enumSet == null ? EnumSet.noneOf(b.a.class) : enumSet;
        this.E = cVar;
        this.y = kVar;
        c(8);
        a(context, this.f1885a);
        a();
        n();
    }

    public h(Context context, View view, boolean z, EnumSet<b.a> enumSet, k kVar, c cVar) {
        this(context, view, z, enumSet, kVar, cVar, true);
    }

    void n() {
        String str;
        int i;
        com.bytedance.sdk.openadsdk.core.a.a aVar;
        String str2 = this.C ? "embeded_ad" : "embeded_ad_landingpage";
        if (ah.a(this.y)) {
            str = this.C ? "draw_ad" : "draw_ad_landingpage";
            i = 6;
        } else if (ah.c(this.y)) {
            str = "rewarded_video";
            i = 7;
        } else if (ah.d(this.y)) {
            str = "fullscreen_interstitial_ad";
            i = 5;
        } else {
            str = str2;
            i = 1;
        }
        if (this.y.y() == 4) {
            this.D = com.bytedance.sdk.openadsdk.downloadnew.a.a(this.z, this.y, str);
            this.D.a(2, new com.bytedance.sdk.openadsdk.downloadnew.core.a.InterfaceC0068a() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.h.1
                @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a.InterfaceC0068a
                public boolean a(int i2, k kVar, String str3, String str4, Object obj) {
                    if (i2 != 2 || kVar == null || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                        return true;
                    }
                    if (str4.equals("click_start_play")) {
                        com.bytedance.sdk.openadsdk.c.d.a(h.this.z, h.this.y, str3, h.this.C ? "click_start" : "click_start_detail", (JSONObject) null);
                        return false;
                    }
                    if (!str4.equals("click_open")) {
                        return true;
                    }
                    if (h.this.C) {
                        com.bytedance.sdk.openadsdk.c.d.q(h.this.z, h.this.y, str3, ah.f(h.this.y), null);
                    } else {
                        com.bytedance.sdk.openadsdk.c.d.p(h.this.z, h.this.y, str3, "click_open_detail", null);
                    }
                    return false;
                }
            });
        }
        z();
        this.F = new com.bytedance.sdk.openadsdk.core.a.a(this.z, this.y, str, i);
        this.F.b(true);
        if (this.C) {
            this.F.a(true);
        } else {
            this.F.a(false);
        }
        this.F.a(this.E);
        this.F.c(true);
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar2 = this.D;
        if (aVar2 != null && (aVar = this.F) != null) {
            aVar.a(aVar2);
        }
        if (y()) {
            this.G = new com.bytedance.sdk.openadsdk.core.a.a(this.z, this.y, str, i) { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.h.2
                @Override // com.bytedance.sdk.openadsdk.core.a.a
                public boolean b() {
                    boolean zA = h.this.A != null ? h.this.A.a() : false;
                    StringBuilder sb = new StringBuilder();
                    sb.append("isVisible=");
                    sb.append(zA);
                    sb.append(",mPlayBtn.getVisibility() == VISIBLE->");
                    sb.append(h.this.c.getVisibility() == 0);
                    t.c("ClickCreativeListener", sb.toString());
                    return zA || h.this.c.getVisibility() == 0;
                }

                @Override // com.bytedance.sdk.openadsdk.core.a.a
                public boolean c() {
                    return (h.this.h != null && h.this.h.getVisibility() == 0) || (h.this.j != null && h.this.j.getVisibility() == 0) || ((h.this.k != null && h.this.k.getVisibility() == 0) || (h.this.l != null && h.this.l.getVisibility() == 0));
                }
            };
            this.G.b(true);
            if (this.C) {
                this.G.a(true);
            } else {
                this.G.a(false);
            }
            this.G.a(this.E);
            this.G.c(true);
            com.bytedance.sdk.openadsdk.downloadnew.core.a aVar3 = this.D;
            if (aVar3 != null) {
                this.G.a(aVar3);
            }
            View view = this.f1885a;
            if (view != null) {
                view.setOnClickListener(this.G);
                this.f1885a.setOnTouchListener(this.G);
            }
        }
    }

    private boolean y() {
        k kVar = this.y;
        return kVar != null && kVar.e() == 1 && (this.y.N() == 5 || this.y.N() == 15);
    }

    private void z() {
        Context context = this.z;
        if (context == null || this.f1885a == null) {
            return;
        }
        View view = new View(context) { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.h.3

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final AtomicBoolean f1890b = new AtomicBoolean(true);

            @Override // android.view.View
            protected void onMeasure(int i, int i2) {
                super.onMeasure(0, 0);
            }

            @Override // android.view.View
            public void onWindowFocusChanged(boolean z) {
                super.onWindowFocusChanged(z);
                if (h.this.D != null) {
                    if (z) {
                        h.this.D.b();
                    } else {
                        h.this.D.c();
                    }
                }
            }

            @Override // android.view.View
            protected void onAttachedToWindow() {
                super.onAttachedToWindow();
                a();
            }

            @Override // android.view.View
            public void onFinishTemporaryDetach() {
                super.onFinishTemporaryDetach();
                a();
            }

            private void a() {
                if (!this.f1890b.getAndSet(false) || h.this.D == null) {
                    return;
                }
                h.this.D.a();
            }

            private void b() {
                if (this.f1890b.getAndSet(true) || h.this.D == null) {
                    return;
                }
                h.this.D.d();
            }

            @Override // android.view.View
            protected void onDetachedFromWindow() {
                super.onDetachedFromWindow();
                b();
            }

            @Override // android.view.View
            public void onStartTemporaryDetach() {
                super.onStartTemporaryDetach();
                b();
            }
        };
        View view2 = this.f1885a;
        if (view2 instanceof ViewGroup) {
            ((ViewGroup) view2).addView(view, 0, new RelativeLayout.LayoutParams(0, 0));
        }
    }

    public com.bytedance.sdk.openadsdk.core.video.renderview.b o() {
        return this.f1886b;
    }

    private boolean A() {
        return "C8817D".equals(this.M) || "M5".equals(this.M) || "R7t".equals(this.M);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void a(Context context, View view) throws Throwable {
        View view2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strA = ah.a(context);
        if (strA == null) {
            strA = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
        }
        boolean z = Build.VERSION.SDK_INT != 20 || Integer.valueOf(strA).intValue() >= 1572864;
        if (!A() && z && com.bytedance.sdk.openadsdk.core.h.b().q() && Build.VERSION.SDK_INT >= 14) {
            SSRenderTextureView sSRenderTextureView = new SSRenderTextureView(this.z);
            t.b("NewLiveViewLayout", "use TextureView......");
            view2 = sSRenderTextureView;
        } else {
            SSRenderSurfaceView sSRenderSurfaceView = new SSRenderSurfaceView(this.z);
            t.b("NewLiveViewLayout", "use SurfaceView......");
            view2 = sSRenderSurfaceView;
        }
        if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((RelativeLayout) view).addView(view2, 0, layoutParams);
        }
        ai.a(view2, 8);
        this.f1886b = (com.bytedance.sdk.openadsdk.core.video.renderview.b) view2;
        this.c = (ImageView) view.findViewById(ab.e(context, "tt_video_play"));
        this.o = (ProgressBar) view.findViewById(ab.e(context, "tt_video_progress"));
        this.d = view.findViewById(ab.e(context, "tt_video_loading_retry_layout"));
        this.e = view.findViewById(ab.e(context, "tt_video_loading_progress"));
        this.f = (ImageView) view.findViewById(ab.e(context, "tt_video_loading_cover_image"));
        this.g = (ViewStub) view.findViewById(ab.e(context, "tt_video_ad_cover"));
        this.p = (ViewStub) view.findViewById(ab.e(context, "tt_video_draw_layout_viewStub"));
        t.b("useTime", "NativeVideoLayout**findViews use time :" + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    void a(View view, Context context) {
        ViewStub viewStub;
        if (view == null || context == null || (viewStub = this.g) == null || viewStub.getParent() == null || this.h != null) {
            return;
        }
        this.h = this.g.inflate();
        this.i = (ImageView) view.findViewById(ab.e(context, "tt_video_ad_finish_cover_image"));
        this.j = view.findViewById(ab.e(context, "tt_video_ad_cover_center_layout"));
        this.k = (RoundImageView) view.findViewById(ab.e(context, "tt_video_ad_logo_image"));
        this.l = (TextView) view.findViewById(ab.e(context, "tt_video_btn_ad_image_tv"));
        this.m = (TextView) view.findViewById(ab.e(context, "tt_video_ad_name"));
        this.n = (TextView) view.findViewById(ab.e(context, "tt_video_ad_button"));
    }

    private void b(View view, Context context) {
        ViewStub viewStub;
        if (view == null || context == null || (viewStub = this.p) == null || viewStub.getParent() == null || this.J != null) {
            return;
        }
        this.p.inflate();
        this.J = view.findViewById(ab.e(context, "tt_video_ad_cover_center_layout_draw"));
        this.K = (TextView) view.findViewById(ab.e(context, "tt_video_ad_button_draw"));
        this.L = (TextView) view.findViewById(ab.e(context, "tt_video_ad_replay"));
    }

    void p() {
        if (this.B == null || this.A != null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.A = new com.bytedance.sdk.openadsdk.core.widget.e();
        this.A.a(this.z, this.f1885a);
        this.A.a(this.B, this);
        t.b("useTime", "mVideoTrafficTipLayout use time :" + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public boolean a(int i, r rVar) {
        com.bytedance.sdk.openadsdk.core.widget.e eVar = this.A;
        return eVar == null || eVar.a(i, rVar);
    }

    public void q() {
        com.bytedance.sdk.openadsdk.core.widget.e eVar = this.A;
        if (eVar != null) {
            eVar.a(false);
        }
    }

    public void a(a aVar) {
        if (aVar instanceof d) {
            this.B = (d) aVar;
            p();
        }
    }

    boolean r() {
        if (this.B != null) {
            return true;
        }
        t.e("NewLiveViewLayout", "callback is null");
        return false;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.h$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.h$4$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass4.onClick_aroundBody0((AnonymousClass4) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("NativeVideoLayout.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.core.video.nativevideo.h$4", "android.view.View", "arg0", "", "void"), 462);
        }

        AnonymousClass4() {
        }

        static final void onClick_aroundBody0(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            if (h.this.r()) {
                if (h.this.n == null || h.this.n.getVisibility() != 0) {
                    h.this.B.a(h.this, view);
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    void a() {
        this.f1886b.a(this);
        this.c.setOnClickListener(new AnonymousClass4());
    }

    public void d(int i) {
        ai.a(this.f1885a, 0);
        com.bytedance.sdk.openadsdk.core.video.renderview.b bVar = this.f1886b;
        if (bVar != null) {
            bVar.setVisibility(i);
        }
    }

    public void c(boolean z) {
        this.C = z;
        if (this.C) {
            com.bytedance.sdk.openadsdk.core.a.a aVar = this.F;
            if (aVar != null) {
                aVar.a(true);
            }
            com.bytedance.sdk.openadsdk.core.a.a aVar2 = this.G;
            if (aVar2 != null) {
                aVar2.a(true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.a.a aVar3 = this.F;
        if (aVar3 != null) {
            aVar3.a(false);
        }
        com.bytedance.sdk.openadsdk.core.a.a aVar4 = this.G;
        if (aVar4 != null) {
            aVar4.a(false);
        }
    }

    public void a(int i, int i2) {
        if (i == -1) {
            i = ai.c(this.z);
        }
        if (i <= 0) {
            return;
        }
        this.q = i;
        if (i() || h() || this.x.contains(b.a.fixedSize)) {
            this.r = i2;
        } else {
            this.r = e(i);
        }
        b(this.q, this.r);
    }

    public void b(boolean z, boolean z2) {
        ImageView imageView = this.c;
        if (imageView != null) {
            if (z) {
                imageView.setImageResource(ab.d(this.z, "tt_play_movebar_textpage"));
            } else {
                imageView.setImageResource(ab.d(this.z, "tt_stop_movebar_textpage"));
            }
        }
    }

    public void b(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = this.f1885a.getLayoutParams();
        if (i == -1 || i == -2 || i > 0) {
            layoutParams.width = i;
        }
        if (i2 == -1 || i2 == -2 || i2 > 0) {
            layoutParams.height = i2;
        }
        this.f1885a.setLayoutParams(layoutParams);
    }

    private int e(int i) {
        if (this.s <= 0 || this.t <= 0) {
            return 0;
        }
        int dimensionPixelSize = this.z.getResources().getDimensionPixelSize(ab.h(this.z, "tt_video_container_maxheight"));
        int dimensionPixelSize2 = this.z.getResources().getDimensionPixelSize(ab.h(this.z, "tt_video_container_minheight"));
        int i2 = (int) (this.t * ((i * 1.0f) / this.s));
        if (i2 > dimensionPixelSize) {
            return dimensionPixelSize;
        }
        return i2 < dimensionPixelSize2 ? dimensionPixelSize2 : i2;
    }

    public void c(int i, int i2) {
        this.s = i;
        this.t = i2;
    }

    public void a(int i) {
        t.c("Progress", "setSeekProgress-percent=" + i);
        ai.a(this.o, 0);
        this.o.setProgress(i);
    }

    public void c(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.f1885a.getParent() != null) {
            ((ViewGroup) this.f1885a.getParent()).removeView(this.f1885a);
        }
        viewGroup.addView(this.f1885a);
        c(0);
    }

    public View s() {
        return this.f1885a;
    }

    public void d() {
        k kVar;
        ai.e(this.d);
        ai.e(this.e);
        if (this.f != null && (kVar = this.y) != null && kVar.w() != null && this.y.w().f() != null) {
            ai.e(this.f);
            com.bytedance.sdk.openadsdk.g.e.a(this.z).a(this.y.w().f(), this.f);
        }
        if (this.c.getVisibility() == 0) {
            ai.a(this.c, 8);
        }
    }

    public void t() {
        ai.e(this.d);
        ai.e(this.e);
        if (this.c.getVisibility() == 0) {
            ai.a(this.c, 8);
        }
    }

    public void e() {
        a(false, this.u);
        v();
    }

    @TargetApi(14)
    public void u() {
        ai.a(this.f1885a, 0);
        com.bytedance.sdk.openadsdk.core.video.renderview.b bVar = this.f1886b;
        if (bVar != null) {
            View view = bVar.getView();
            if (view instanceof TextureView) {
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    int iIndexOfChild = viewGroup.indexOfChild(view);
                    viewGroup.removeView(view);
                    viewGroup.addView(view, iIndexOfChild);
                }
            }
            ai.a(view, 8);
            ai.a(view, 0);
        }
    }

    void v() {
        ai.a(this.h, 8);
        ai.a(this.i, 8);
        ai.a(this.j, 8);
        ai.a(this.k, 8);
        ai.a(this.l, 8);
        ai.a(this.m, 8);
        ai.a(this.n, 8);
    }

    private void f(int i) {
        ai.a(this.j, i);
        ai.a(this.J, i);
    }

    public void d(boolean z) {
        this.I = z;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void a(k kVar, WeakReference<Context> weakReference, boolean z) {
        k kVar2;
        String strA;
        k kVar3;
        k kVar4;
        if (kVar == null) {
            return;
        }
        a(false, this.u);
        a(this.f1885a, n.a());
        View view = this.h;
        if (view != null) {
            ai.a(view, 0);
        }
        ImageView imageView = this.i;
        if (imageView != null) {
            ai.a(imageView, 0);
        }
        if (ah.a(this.y)) {
            b(this.f1885a, n.a());
            ai.a(this.j, 8);
            ai.a(this.i, 0);
            ai.a(this.J, 0);
            ai.a(this.K, 0);
            ai.a(this.L, 0);
            if (this.L != null && w.c(n.a()) == 0) {
                ai.a(this.L, 8);
            }
            View view2 = this.h;
            if (view2 != null) {
                view2.setOnClickListener(new AnonymousClass5());
            }
            if (this.i != null && (kVar4 = this.y) != null && kVar4.w() != null && this.y.w().f() != null) {
                com.bytedance.sdk.openadsdk.core.video.d.b.a((long) this.y.w().d(), this.y.w().g(), new com.bytedance.sdk.openadsdk.core.video.d.b.InterfaceC0065b() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.h.6
                    @Override // com.bytedance.sdk.openadsdk.core.video.d.b.InterfaceC0065b
                    public void a(Bitmap bitmap) {
                        if (bitmap != null) {
                            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) h.this.i.getLayoutParams();
                            if (bitmap.getWidth() > bitmap.getHeight()) {
                                float height = (bitmap.getHeight() * ai.c(n.a())) / bitmap.getWidth();
                                layoutParams.width = ai.c(n.a());
                                layoutParams.height = (int) height;
                                layoutParams.addRule(13);
                                h.this.i.setLayoutParams(layoutParams);
                            }
                            h.this.i.setImageBitmap(bitmap);
                            return;
                        }
                        com.bytedance.sdk.openadsdk.g.e.a(h.this.z).a(h.this.y.w().f(), h.this.i);
                    }
                });
            }
        } else {
            ai.a(this.j, 0);
            if (this.i != null && (kVar2 = this.y) != null && kVar2.w() != null && this.y.w().f() != null) {
                com.bytedance.sdk.openadsdk.g.e.a(this.z).a(this.y.w().f(), this.i);
            }
        }
        String strH = "";
        if (!TextUtils.isEmpty(kVar.x())) {
            strH = kVar.x();
        } else if (!TextUtils.isEmpty(kVar.G())) {
            strH = kVar.G();
        } else if (!TextUtils.isEmpty(kVar.H())) {
            strH = kVar.H();
        }
        if (this.k != null && (kVar3 = this.y) != null && kVar3.z() != null && this.y.z().a() != null) {
            ai.a(this.k, 0);
            ai.a(this.l, 4);
            com.bytedance.sdk.openadsdk.g.e.a(this.z).a(this.y.z().a(), this.k);
            if (y()) {
                this.k.setOnClickListener(this.G);
                this.k.setOnTouchListener(this.G);
            } else {
                this.k.setOnClickListener(this.F);
                this.k.setOnTouchListener(this.F);
            }
        } else if (!TextUtils.isEmpty(strH)) {
            ai.a(this.k, 4);
            ai.a(this.l, 0);
            TextView textView = this.l;
            if (textView != null) {
                textView.setText(strH.substring(0, 1));
                if (y()) {
                    this.l.setOnClickListener(this.G);
                    this.l.setOnTouchListener(this.G);
                } else {
                    this.l.setOnClickListener(this.F);
                    this.l.setOnTouchListener(this.F);
                }
            }
        }
        if (this.m != null && !TextUtils.isEmpty(strH)) {
            this.m.setText(strH);
        }
        ai.a(this.m, 0);
        ai.a(this.n, 0);
        switch (kVar.y()) {
            case 2:
            case 3:
                strA = ab.a(this.z, "tt_video_mobile_go_detail");
                break;
            case 4:
                strA = ab.a(this.z, "tt_video_download_apk");
                break;
            case 5:
                strA = ab.a(this.z, "tt_video_dial_phone");
                break;
            default:
                strA = ab.a(this.z, "tt_video_mobile_go_detail");
                break;
        }
        TextView textView2 = this.n;
        if (textView2 != null) {
            textView2.setText(strA);
            this.n.setOnClickListener(this.F);
            this.n.setOnTouchListener(this.F);
        }
        TextView textView3 = this.K;
        if (textView3 != null) {
            textView3.setText(strA);
            this.K.setOnClickListener(this.F);
            this.K.setOnTouchListener(this.F);
        }
        if (this.I) {
            return;
        }
        f(4);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.h$5, reason: invalid class name */
    class AnonymousClass5 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.h$5$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass5.onClick_aroundBody0((AnonymousClass5) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("NativeVideoLayout.java", AnonymousClass5.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.core.video.nativevideo.h$5", "android.view.View", "arg0", "", "void"), 733);
        }

        AnonymousClass5() {
        }

        static final void onClick_aroundBody0(AnonymousClass5 anonymousClass5, View view, org.a.a.a aVar) {
            if (h.this.E != null) {
                ((a) h.this.E).g();
                if (h.this.H != null) {
                    h.this.H.onClickRetry();
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public void w() {
        ai.d(this.d);
        ai.d(this.e);
        ImageView imageView = this.f;
        if (imageView != null) {
            ai.d(imageView);
        }
    }

    public void f() {
        ai.d(this.d);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public void a(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.f1886b.getHolder()) {
            return;
        }
        this.v = true;
        if (r()) {
            this.B.a(this, surfaceHolder);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public void a(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder == this.f1886b.getHolder() && r()) {
            this.B.a(this, surfaceHolder, i, i2, i3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public void b(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.f1886b.getHolder()) {
            return;
        }
        this.v = false;
        if (r()) {
            this.B.b(this, surfaceHolder);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public void a(SurfaceTexture surfaceTexture, int i, int i2) {
        this.v = true;
        if (r()) {
            this.B.a(this, surfaceTexture);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public boolean a(SurfaceTexture surfaceTexture) {
        this.v = false;
        if (!r()) {
            return true;
        }
        this.B.b(this, surfaceTexture);
        return true;
    }

    public void g() {
        this.o.setProgress(0);
        this.o.setSecondaryProgress(0);
        c(8);
        if (x()) {
            this.f1886b.setVisibility(8);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        c(8);
        ai.a(this.h, 8);
        ai.a(this.i, 8);
        ai.a(this.j, 8);
        ai.a(this.k, 8);
        ai.a(this.l, 8);
        ai.a(this.m, 8);
        com.bytedance.sdk.openadsdk.core.widget.e eVar = this.A;
        if (eVar != null) {
            eVar.a(true);
        }
    }

    public boolean i() {
        return this.u;
    }

    public void a(boolean z, boolean z2, boolean z3) {
        ai.a(this.o, 0);
        ai.a(this.c, (!z || this.d.getVisibility() == 0) ? 8 : 0);
    }

    public void a(boolean z, boolean z2) {
        ai.a(this.o, z ? 0 : 8);
        ai.a(this.c, 8);
    }

    public void j() {
        a(true, false);
    }

    public boolean k() {
        return this.v;
    }

    public void c(int i) {
        this.w = i;
        ai.a(this.f1885a, i);
    }

    public boolean m() {
        com.bytedance.sdk.openadsdk.core.widget.e eVar = this.A;
        return eVar != null && eVar.a();
    }

    boolean x() {
        return !this.x.contains(b.a.alwayShowMediaView) || this.u;
    }

    public void a(TTDrawFeedAd.DrawVideoListener drawVideoListener) {
        this.H = drawVideoListener;
        com.bytedance.sdk.openadsdk.core.a.a aVar = this.F;
        if (aVar != null) {
            aVar.a(drawVideoListener);
        }
    }
}
