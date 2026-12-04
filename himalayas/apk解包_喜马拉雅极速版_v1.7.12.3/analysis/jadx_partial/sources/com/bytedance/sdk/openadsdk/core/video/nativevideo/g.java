package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.ak;
import com.bytedance.sdk.openadsdk.utils.t;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.EnumSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class g extends h {
    private TextView J;
    private ImageView K;
    private View L;
    private TextView M;
    private TextView N;
    private TextView O;
    private ImageView P;
    private View Q;
    private ImageView R;
    private TextView S;
    private View T;
    private SeekBar U;
    private TextView V;
    private TextView W;
    private ImageView X;
    private final ak Y;
    private boolean Z;
    private boolean aA;
    private boolean aB;
    private boolean aa;
    private int ab;
    private int ac;
    private int ad;
    private int ae;
    private int af;
    private final Rect ag;
    private ColorStateList ah;
    private float ai;
    private final Rect aj;
    private int ak;
    private boolean al;
    private int am;
    private int an;
    private com.bytedance.sdk.openadsdk.core.widget.d ao;
    private boolean ap;
    private final View.OnTouchListener aq;
    private float ar;
    private ColorStateList as;
    private float at;
    private final Rect au;
    private float av;
    private ColorStateList aw;
    private float ax;
    private final Rect ay;
    private final Rect az;

    public g(Context context, View view, boolean z, EnumSet<b.a> enumSet, k kVar, c cVar, boolean z2) throws Throwable {
        super(context, view, z, enumSet, kVar, cVar, z2);
        this.Y = new ak(this);
        this.Z = false;
        this.aa = false;
        this.ab = 0;
        this.ac = 0;
        this.ad = 0;
        this.ae = 0;
        this.af = 0;
        this.ag = new Rect();
        this.aj = new Rect();
        this.ak = 0;
        this.am = 0;
        this.an = 0;
        this.ao = null;
        this.ap = false;
        this.aq = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.g.7

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private float f1884b;

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                float x = motionEvent.getX();
                switch (motionEvent.getActionMasked()) {
                    case 0:
                        this.f1884b = x;
                        return false;
                    case 1:
                        g.this.ap = Math.abs(this.f1884b - motionEvent.getX()) < 10.0f;
                        return false;
                    case 2:
                        view2.getParent().requestDisallowInterceptTouchEvent(true);
                        return false;
                    case 3:
                        view2.getParent().requestDisallowInterceptTouchEvent(false);
                        return false;
                    default:
                        return false;
                }
            }
        };
        this.au = new Rect();
        this.ay = new Rect();
        this.az = new Rect();
        this.z = n.a().getApplicationContext();
        c(z2);
        this.f1885a = view;
        this.u = z;
        this.ao = new com.bytedance.sdk.openadsdk.core.widget.d(this);
        this.ao.a(this.u);
        DisplayMetrics displayMetrics = this.z.getResources().getDisplayMetrics();
        this.am = displayMetrics.widthPixels;
        this.an = displayMetrics.heightPixels;
        this.x = enumSet == null ? EnumSet.noneOf(b.a.class) : enumSet;
        this.E = cVar;
        this.y = kVar;
        c(8);
        a(context, this.f1885a);
        a();
        n();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    protected void a(Context context, View view) throws Throwable {
        super.a(context, view);
        this.J = (TextView) view.findViewById(ab.e(context, "tt_video_back"));
        this.K = (ImageView) view.findViewById(ab.e(context, "tt_video_close"));
        this.L = view.findViewById(ab.e(context, "tt_video_top_layout"));
        this.P = (ImageView) view.findViewById(ab.e(context, "tt_video_fullscreen_back"));
        this.M = (TextView) view.findViewById(ab.e(context, "tt_video_title"));
        this.N = (TextView) view.findViewById(ab.e(context, "tt_video_top_title"));
        this.O = (TextView) view.findViewById(ab.e(context, "tt_video_current_time"));
        this.Q = view.findViewById(ab.e(context, "tt_video_loading_retry"));
        this.R = (ImageView) view.findViewById(ab.e(context, "tt_video_retry"));
        this.S = (TextView) view.findViewById(ab.e(context, "tt_video_retry_des"));
        this.U = (SeekBar) view.findViewById(ab.e(context, "tt_video_seekbar"));
        this.V = (TextView) view.findViewById(ab.e(context, "tt_video_time_left_time"));
        this.W = (TextView) view.findViewById(ab.e(context, "tt_video_time_play"));
        this.T = view.findViewById(ab.e(context, "tt_video_ad_bottom_layout"));
        this.X = (ImageView) view.findViewById(ab.e(context, "tt_video_ad_full_screen"));
        this.g = (ViewStub) view.findViewById(ab.e(context, "tt_video_ad_cover"));
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    protected void a() {
        super.a();
        this.ao.a(this.f1885a);
        ai.a(this.K, (this.u || this.x.contains(b.a.hideCloseBtn)) ? 8 : 0);
        this.K.setOnClickListener(new AnonymousClass1());
        ai.a(this.J, (!this.u || this.x.contains(b.a.alwayShowBackBtn)) ? 0 : 8);
        this.J.setOnClickListener(new AnonymousClass2());
        this.P.setOnClickListener(new AnonymousClass3());
        this.R.setOnClickListener(new AnonymousClass4());
        this.X.setOnClickListener(new AnonymousClass5());
        this.U.setThumbOffset(0);
        this.U.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.g.6
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("NativeVideoDetailLayout.java", AnonymousClass6.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onStopTrackingTouch", "com.bytedance.sdk.openadsdk.core.video.nativevideo.g$6", "android.widget.SeekBar", "arg0", "", "void"), TbsListener.ErrorCode.INCR_ERROR_DETAIL);
                ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onStartTrackingTouch", "com.bytedance.sdk.openadsdk.core.video.nativevideo.g$6", "android.widget.SeekBar", "arg0", "", "void"), 239);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                PluginAgent.aspectOf().seekBarStopTrack(org.a.b.b.b.a(ajc$tjp_0, this, this, seekBar));
                if (!g.this.Z && g.this.z != null) {
                    seekBar.setThumb(ab.c(n.a(), "tt_seek_thumb_normal"));
                }
                if (g.this.r()) {
                    seekBar.setThumbOffset(0);
                    g.this.B.a(g.this, seekBar.getProgress());
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                PluginAgent.aspectOf().seekBarStartTrack(org.a.b.b.b.a(ajc$tjp_1, this, this, seekBar));
                if (!g.this.Z && g.this.z != null) {
                    seekBar.setThumb(ab.c(n.a(), "tt_seek_thumb_press"));
                }
                if (g.this.r()) {
                    seekBar.setThumbOffset(0);
                    g.this.B.b(g.this, seekBar.getProgress());
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (g.this.r()) {
                    g.this.B.a(g.this, i, z);
                }
            }
        });
        this.U.setOnTouchListener(this.aq);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.g$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.g$1$AjcClosure1 */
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
            org.a.b.b.b bVar = new org.a.b.b.b("NativeVideoDetailLayout.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.core.video.nativevideo.g$1", "android.view.View", "arg0", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4);
        }

        AnonymousClass1() {
        }

        static final void onClick_aroundBody0(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (g.this.r()) {
                g.this.B.c(g.this, view);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.g$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.g$2$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass2.onClick_aroundBody0((AnonymousClass2) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("NativeVideoDetailLayout.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.core.video.nativevideo.g$2", "android.view.View", "arg0", "", "void"), 185);
        }

        AnonymousClass2() {
        }

        static final void onClick_aroundBody0(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (g.this.r()) {
                g.this.B.d(g.this, view);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.g$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.g$3$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass3.onClick_aroundBody0((AnonymousClass3) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("NativeVideoDetailLayout.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.core.video.nativevideo.g$3", "android.view.View", "arg0", "", "void"), 194);
        }

        AnonymousClass3() {
        }

        static final void onClick_aroundBody0(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            if (g.this.r()) {
                g.this.B.e(g.this, view);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.g$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.g$4$AjcClosure1 */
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
            org.a.b.b.b bVar = new org.a.b.b.b("NativeVideoDetailLayout.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.core.video.nativevideo.g$4", "android.view.View", "arg0", "", "void"), TbsListener.ErrorCode.APK_INVALID);
        }

        AnonymousClass4() {
        }

        static final void onClick_aroundBody0(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            g.this.b(false, true);
            g.this.f();
            g.this.d();
            if (g.this.r()) {
                g.this.B.f(g.this, view);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.g$5, reason: invalid class name */
    class AnonymousClass5 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.g$5$AjcClosure1 */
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
            org.a.b.b.b bVar = new org.a.b.b.b("NativeVideoDetailLayout.java", AnonymousClass5.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.core.video.nativevideo.g$5", "android.view.View", "arg0", "", "void"), TbsListener.ErrorCode.INCR_UPDATE_FAIL);
        }

        AnonymousClass5() {
        }

        static final void onClick_aroundBody0(AnonymousClass5 anonymousClass5, View view, org.a.a.a aVar) {
            if (g.this.r()) {
                g.this.B.b(g.this, view);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void b() {
        this.Y.removeMessages(1);
        this.Y.sendMessageDelayed(this.Y.obtainMessage(1), 2000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void c() {
        this.Y.removeMessages(1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void a(boolean z) {
        int i = h() ? this.an : this.q;
        int dimensionPixelSize = h() ? this.am : this.r;
        if (this.t <= 0 || this.s <= 0 || i <= 0) {
            return;
        }
        if (!i() && !h() && !this.x.contains(b.a.fixedSize)) {
            dimensionPixelSize = this.z.getResources().getDimensionPixelSize(ab.h(this.z, "tt_video_container_maxheight"));
        }
        int i2 = (int) (this.t * ((i * 1.0f) / this.s));
        if (i2 > dimensionPixelSize) {
            i = (int) (this.s * ((dimensionPixelSize * 1.0f) / this.t));
        } else {
            dimensionPixelSize = i2;
        }
        if (!z && !h()) {
            i = this.q;
            dimensionPixelSize = this.r;
        }
        this.f1886b.a(i, dimensionPixelSize);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void a(String str) {
        TextView textView = this.M;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.N;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void a(int i) {
        View view = this.T;
        if (view != null && view.getVisibility() == 0) {
            ai.a(this.o, 8);
            return;
        }
        ai.a(this.o, 0);
        this.U.setProgress(i);
        this.o.setProgress(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void a(long j, long j2) {
        this.V.setText(com.bytedance.sdk.openadsdk.core.video.d.a.a(j2));
        this.W.setText(com.bytedance.sdk.openadsdk.core.video.d.a.a(j));
        this.U.setProgress(com.bytedance.sdk.openadsdk.core.video.d.a.a(j, j2));
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void d() {
        ai.e(this.d);
        ai.e(this.e);
        ai.d(this.Q);
        if (this.f != null && this.y != null && this.y.w() != null && this.y.w().f() != null) {
            ai.e(this.f);
            com.bytedance.sdk.openadsdk.g.e.a(this.z).a(this.y.w().f(), this.f);
        }
        if (this.c.getVisibility() == 0) {
            ai.a(this.c, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void e() {
        a(false, this.u);
        v();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void a(long j) {
        this.W.setText(com.bytedance.sdk.openadsdk.core.video.d.a.a(j));
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    @SuppressLint({"ClickableViewAccessibility"})
    public void a(k kVar, WeakReference<Context> weakReference, boolean z) {
        String strA;
        if (kVar == null) {
            return;
        }
        a(this.f1885a, n.a());
        a(false, this.u);
        ai.a(this.h, 0);
        ai.a(this.i, 0);
        ai.a(this.j, 0);
        if (this.i != null && this.y != null && this.y.w() != null && this.y.w().f() != null) {
            com.bytedance.sdk.openadsdk.g.e.a(this.z).a(this.y.w().f(), this.i);
        }
        String strH = "";
        if (!TextUtils.isEmpty(kVar.x())) {
            strH = kVar.x();
        } else if (!TextUtils.isEmpty(kVar.G())) {
            strH = kVar.G();
        } else if (!TextUtils.isEmpty(kVar.H())) {
            strH = kVar.H();
        }
        if (this.y != null && this.y.z() != null && this.y.z().a() != null) {
            ai.a(this.k, 0);
            ai.a(this.l, 4);
            if (this.k != null) {
                com.bytedance.sdk.openadsdk.g.e.a(this.z).a(this.y.z().a(), this.k);
                this.k.setOnClickListener(this.F);
                this.k.setOnTouchListener(this.F);
            }
        } else if (!TextUtils.isEmpty(strH)) {
            ai.a(this.k, 4);
            ai.a(this.l, 0);
            if (this.l != null) {
                this.l.setText(strH.substring(0, 1));
                this.l.setOnClickListener(this.F);
                this.l.setOnTouchListener(this.F);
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
        if (this.n != null) {
            this.n.setText(strA);
            this.n.setOnClickListener(this.F);
            this.n.setOnTouchListener(this.F);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void f() {
        ai.d(this.d);
        ai.d(this.Q);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void g() {
        this.U.setProgress(0);
        this.U.setSecondaryProgress(0);
        this.o.setProgress(0);
        this.o.setSecondaryProgress(0);
        this.V.setText(ab.b(this.z, "tt_00_00"));
        this.W.setText(ab.b(this.z, "tt_00_00"));
        c(8);
        if (x()) {
            this.f1886b.setVisibility(8);
        }
        if (this.f != null) {
            this.f.setImageDrawable(null);
        }
        c(8);
        ai.a(this.T, 8);
        ai.a(this.h, 8);
        ai.a(this.i, 8);
        ai.a(this.j, 8);
        ai.a(this.k, 8);
        ai.a(this.l, 8);
        ai.a(this.m, 8);
        if (this.A != null) {
            this.A.a(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h, com.bytedance.sdk.openadsdk.core.widget.e.b
    public boolean h() {
        return this.Z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public boolean i() {
        return this.u;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void a(ViewGroup viewGroup) {
        if (viewGroup != null && (this.f1885a.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            this.Z = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1885a.getLayoutParams();
            this.ac = marginLayoutParams.leftMargin;
            this.ab = marginLayoutParams.topMargin;
            this.ad = marginLayoutParams.width;
            this.ae = marginLayoutParams.height;
            marginLayoutParams.width = -1;
            marginLayoutParams.height = -1;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            this.f1885a.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                int[] rules = layoutParams2.getRules();
                this.af = rules.length > 0 ? rules[3] : 0;
                layoutParams2.addRule(3, 0);
                viewGroup.setLayoutParams(layoutParams2);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                this.ag.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                ai.b(viewGroup, 0, 0, 0, 0);
            }
            a(true);
            this.X.setImageDrawable(ab.c(this.z, "tt_shrink_video"));
            this.U.setThumb(ab.c(this.z, "tt_seek_thumb_fullscreen_selector"));
            this.U.setThumbOffset(0);
            com.bytedance.sdk.openadsdk.core.video.d.a.a(this.f1885a, false);
            e(this.Z);
            ai.a(this.L, 8);
            if (!this.u) {
                ai.a(this.K, 8);
                ai.a(this.J, 8);
            } else if (this.x.contains(b.a.hideCloseBtn)) {
                ai.a(this.K, 8);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void b(ViewGroup viewGroup) {
        t.e("FullScreen", "Detail exitFullScreen.....");
        if (viewGroup == null || this.f1885a == null || !(this.f1885a.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        this.Z = false;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1885a.getLayoutParams();
        marginLayoutParams.width = this.ad;
        marginLayoutParams.height = this.ae;
        marginLayoutParams.leftMargin = this.ac;
        marginLayoutParams.topMargin = this.ab;
        this.f1885a.setLayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(3, this.af);
            viewGroup.setLayoutParams(layoutParams2);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ai.b(viewGroup, this.ag.left, this.ag.top, this.ag.right, this.ag.bottom);
        }
        a(true);
        this.X.setImageDrawable(ab.c(this.z, "tt_enlarge_video"));
        this.U.setThumb(ab.c(this.z, "tt_seek_thumb_normal"));
        this.U.setThumbOffset(0);
        com.bytedance.sdk.openadsdk.core.video.d.a.a(this.f1885a, true);
        e(this.Z);
        ai.a(this.L, 8);
        if (this.x.contains(b.a.alwayShowBackBtn)) {
            ai.a(this.J, 0);
        }
    }

    private void e(boolean z) {
        if (z) {
            y();
        } else {
            z();
        }
    }

    private void y() {
        DisplayMetrics displayMetrics = this.z.getResources().getDisplayMetrics();
        TextView textView = this.W;
        if (textView != null) {
            this.ar = textView.getTextSize();
            this.W.setTextSize(2, 14.0f);
            this.as = this.W.getTextColors();
            if (this.as != null) {
                this.W.setTextColor(ab.i(this.z, "tt_ssxinzi15"));
            }
            this.at = this.W.getAlpha();
            this.W.setAlpha(0.85f);
            this.W.setShadowLayer(0.0f, ai.a(this.z, 0.5f), ai.a(this.z, 0.5f), ab.i(this.z, "tt_video_shaoow_color_fullscreen"));
            ViewGroup.LayoutParams layoutParams = this.W.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.au.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                ai.b(this.W, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.au.top, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), this.au.bottom);
            }
        }
        TextView textView2 = this.V;
        if (textView2 != null) {
            this.av = textView2.getTextSize();
            this.V.setTextSize(2, 14.0f);
            this.aw = this.V.getTextColors();
            if (this.aw != null) {
                this.V.setTextColor(ab.i(this.z, "tt_ssxinzi15"));
            }
            this.ax = this.V.getAlpha();
            this.V.setAlpha(0.85f);
            this.V.setShadowLayer(0.0f, ai.a(this.z, 0.5f), ai.a(this.z, 0.5f), ab.i(this.z, "tt_video_shaoow_color_fullscreen"));
            ViewGroup.LayoutParams layoutParams2 = this.V.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                this.ay.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                ai.b(this.V, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), this.ay.top, this.ay.right, this.ay.bottom);
            }
        }
        ImageView imageView = this.X;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                this.az.set(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
                ai.b(this.X, this.az.left, this.az.top, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.az.bottom);
            }
        }
        ImageView imageView2 = this.X;
        if (imageView2 != null) {
            imageView2.setImageDrawable(ab.c(this.z, "tt_shrink_fullscreen"));
        }
        TextView textView3 = this.N;
        if (textView3 != null) {
            this.ah = textView3.getTextColors();
            if (this.ah != null) {
                this.N.setTextColor(ab.i(this.z, "tt_ssxinzi15"));
            }
            this.ai = this.N.getAlpha();
            this.N.setAlpha(0.85f);
            ViewGroup.LayoutParams layoutParams4 = this.N.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                this.aj.set(marginLayoutParams4.leftMargin, marginLayoutParams4.topMargin, marginLayoutParams4.rightMargin, marginLayoutParams4.bottomMargin);
                ai.b(this.N, (int) TypedValue.applyDimension(1, 1.0f, displayMetrics), this.ay.top, this.ay.right, this.ay.bottom);
            }
        }
        View view = this.L;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            this.ak = layoutParams5.height;
            layoutParams5.height = (int) TypedValue.applyDimension(1, 49.0f, displayMetrics);
            this.L.setLayoutParams(layoutParams5);
            this.L.setBackgroundResource(ab.d(this.z, "tt_shadow_fullscreen_top"));
        }
        b(this.al, true);
    }

    private void z() {
        TextView textView = this.W;
        if (textView != null) {
            textView.setTextSize(0, this.ar);
            ColorStateList colorStateList = this.as;
            if (colorStateList != null) {
                this.W.setTextColor(colorStateList);
            }
            this.W.setAlpha(this.at);
            this.W.setShadowLayer(ai.a(this.z, 1.0f), 0.0f, 0.0f, ab.i(this.z, "tt_video_shadow_color"));
            ai.b(this.W, this.au.left, this.au.top, this.au.right, this.au.bottom);
        }
        TextView textView2 = this.V;
        if (textView2 != null) {
            textView2.setTextSize(0, this.av);
            ColorStateList colorStateList2 = this.aw;
            if (colorStateList2 != null) {
                this.V.setTextColor(colorStateList2);
            }
            this.V.setAlpha(this.ax);
            this.V.setShadowLayer(ai.a(this.z, 1.0f), 0.0f, 0.0f, ab.i(this.z, "tt_video_shadow_color"));
            ai.b(this.V, this.ay.left, this.ay.top, this.ay.right, this.ay.bottom);
        }
        ImageView imageView = this.X;
        if (imageView != null) {
            ai.b(imageView, this.az.left, this.az.top, this.az.right, this.az.bottom);
        }
        ImageView imageView2 = this.X;
        if (imageView2 != null) {
            imageView2.setImageDrawable(ab.c(this.z, "tt_enlarge_video"));
        }
        TextView textView3 = this.N;
        if (textView3 != null) {
            ColorStateList colorStateList3 = this.ah;
            if (colorStateList3 != null) {
                textView3.setTextColor(colorStateList3);
            }
            this.N.setAlpha(this.ai);
            ai.b(this.N, this.ay.left, this.ay.top, this.ay.right, this.ay.bottom);
        }
        View view = this.L;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = this.ak;
            this.L.setLayoutParams(layoutParams);
            this.L.setBackgroundResource(ab.d(this.z, "tt_video_black_desc_gradient"));
        }
        b(this.al, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h, com.bytedance.sdk.openadsdk.utils.ak.a
    public void a(Message message) {
        if (message.what != 1) {
            return;
        }
        j();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void a(boolean z, boolean z2, boolean z3) {
        ai.a(this.T, 0);
        ai.a(this.o, 0);
        if (this.Z) {
            ai.a(this.L, 0);
            ai.a(this.N, 0);
        } else if (z3) {
            ai.a(this.L, 8);
        }
        ai.a(this.c, (!z || this.d.getVisibility() == 0) ? 8 : 0);
        if (!this.u && !this.Z) {
            if (!this.x.contains(b.a.hideCloseBtn) && !z3) {
                ai.a(this.K, 0);
            }
            ai.a(this.J, z3 ? 8 : 0);
        }
        ai.a(this.V, 0);
        ai.a(this.W, 0);
        ai.a(this.U, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void a(boolean z, boolean z2) {
        ai.a(this.T, 8);
        ai.a(this.L, 8);
        ai.a(this.o, z ? 0 : 8);
        ai.a(this.c, 8);
        if (!this.u && !this.Z) {
            ai.a(this.K, 8);
            if (!this.x.contains(b.a.alwayShowBackBtn)) {
                ai.a(this.J, 8);
            }
        } else if (this.x.contains(b.a.hideCloseBtn)) {
            ai.a(this.K, 8);
        }
        if (z2) {
            ai.a(this.K, 8);
            ai.a(this.J, 8);
        }
        b(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h, com.bytedance.sdk.openadsdk.core.widget.e.b
    public void j() {
        a(true, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public boolean b(int i) {
        SeekBar seekBar = this.U;
        return seekBar != null && i > seekBar.getSecondaryProgress();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void b(boolean z) {
        if (this.M != null) {
            if (this.u) {
                ai.a(this.M, 8);
            } else {
                ai.a(this.M, z ? 0 : 8);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public boolean k() {
        return this.v;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void c(int i) {
        this.w = i;
        ai.a(this.f1885a, i);
        if (i != 0) {
            this.aB = false;
        } else if (this.aA) {
            this.aB = true;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h, com.bytedance.sdk.openadsdk.core.widget.d.a
    public void a(View view, boolean z) {
        if (h()) {
            String str = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
            if (this.y != null && !TextUtils.isEmpty(this.y.G())) {
                a(this.y.G());
            }
            this.O.setText(str);
        } else {
            a("");
            this.O.setText("");
        }
        if (this.C) {
            return;
        }
        b(this.u && !this.Z);
        if (r()) {
            this.B.a(this, view, true, this.d.getVisibility() != 0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h, com.bytedance.sdk.openadsdk.core.widget.d.a
    public void l() {
        j();
        b(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h, com.bytedance.sdk.openadsdk.core.widget.d.a
    public boolean m() {
        return this.A != null && this.A.a();
    }
}
