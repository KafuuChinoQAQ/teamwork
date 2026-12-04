package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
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
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public class NativeVideoTsView extends FrameLayout implements c.a, f.a, ak.a {
    private AtomicBoolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final k f1863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected c f1864b;
    protected FrameLayout c;
    protected boolean d;
    protected RelativeLayout e;
    protected ImageView f;
    protected ImageView g;
    protected ImageView h;
    protected String i;
    protected int j;
    AtomicBoolean k;
    boolean l;
    public a m;
    private final Context n;
    private ViewGroup o;
    private boolean p;
    private boolean q;
    private boolean r;
    private long s;
    private final ak t;
    private boolean u;
    private final String v;
    private ViewStub w;
    private c.b x;
    private final AtomicBoolean y;
    private boolean z;

    public interface a {
        void a(boolean z, long j, long j2, long j3, boolean z2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
    public void a() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
    public void b(long j, int i) {
    }

    public void setDrawVideoListener(TTDrawFeedAd.DrawVideoListener drawVideoListener) {
        c cVar = this.f1864b;
        if (cVar != null) {
            ((f) cVar).a(drawVideoListener);
        }
    }

    public void setControllerStatusCallBack(a aVar) {
        this.m = aVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
    public void a(long j, int i) {
        c.b bVar = this.x;
        if (bVar != null) {
            bVar.a_();
        }
    }

    private void d() {
        a(0L, 0);
        this.x = null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
    public void a(long j, long j2) {
        c.b bVar = this.x;
        if (bVar != null) {
            bVar.a(j, j2);
        }
    }

    public NativeVideoTsView(Context context, k kVar) {
        this(context, kVar, false);
    }

    public NativeVideoTsView(Context context, k kVar, boolean z) {
        this(context, kVar, z, "embeded_ad");
    }

    public NativeVideoTsView(Context context, k kVar, boolean z, String str) {
        super(context);
        this.p = true;
        this.d = true;
        this.q = false;
        this.i = "embeded_ad";
        this.j = 50;
        this.r = true;
        this.k = new AtomicBoolean(false);
        this.t = new ak(this);
        this.u = false;
        this.v = Build.MODEL;
        this.l = false;
        this.y = new AtomicBoolean(false);
        this.z = true;
        this.A = new AtomicBoolean(false);
        this.i = str;
        this.n = context;
        this.f1863a = kVar;
        this.q = z;
        setContentDescription("NativeVideoAdView");
        b();
        i();
    }

    protected void b() {
        k kVar = this.f1863a;
        if (kVar == null) {
            return;
        }
        int iD = ah.d(kVar.M());
        switch (n.h().c(iD)) {
            case 1:
                this.p = w.d(this.n);
                break;
            case 2:
                this.p = w.e(this.n) || w.d(this.n);
                break;
            case 3:
                this.p = false;
                break;
            case 4:
                this.l = true;
                break;
        }
        if (!this.q) {
            this.d = n.h().a(iD);
        } else {
            this.d = false;
        }
        if ("splash_ad".equals(this.i)) {
            this.p = true;
            this.d = true;
        }
        c cVar = this.f1864b;
        if (cVar != null) {
            cVar.e(this.p);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        c cVar;
        if (!this.q && (aVar = this.m) != null && (cVar = this.f1864b) != null) {
            aVar.a(cVar.v(), this.f1864b.r(), this.f1864b.o(), this.f1864b.m(), this.p);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    private View a(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        frameLayout.setId(ab.e(this.n, "tt_native_video_layout"));
        layoutParams.gravity = 17;
        frameLayout.setVisibility(8);
        this.o = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        frameLayout2.setId(ab.e(this.n, "tt_native_video_frame"));
        layoutParams2.gravity = 17;
        frameLayout2.setLayoutParams(layoutParams2);
        frameLayout.addView(frameLayout2);
        this.c = frameLayout2;
        ViewStub viewStub = new ViewStub(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        viewStub.setId(ab.e(this.n, "tt_native_video_img_cover_viewStub"));
        viewStub.setLayoutResource(ab.f(this.n, "tt_native_video_img_cover_layout"));
        viewStub.setLayoutParams(layoutParams3);
        frameLayout.addView(viewStub);
        this.w = viewStub;
        return frameLayout;
    }

    private void i() {
        addView(a(this.n));
        k();
    }

    public void f() {
        ViewStub viewStub;
        if (this.n == null || (viewStub = this.w) == null || viewStub.getParent() == null || this.f1863a == null || this.e != null) {
            return;
        }
        this.e = (RelativeLayout) this.w.inflate();
        if (this.f1863a.w() != null && this.f1863a.w().f() != null) {
            com.bytedance.sdk.openadsdk.g.e.a(this.n).a(this.f1863a.w().f(), this.f);
        }
        this.f = (ImageView) findViewById(ab.e(this.n, "tt_native_video_img_id"));
        this.h = (ImageView) findViewById(ab.e(this.n, "tt_native_video_play"));
        j();
    }

    private void j() {
        if (!(this instanceof NativeDrawVideoTsView) || this.k.get() || com.bytedance.sdk.openadsdk.core.h.b().r() == null) {
            return;
        }
        this.h.setImageBitmap(com.bytedance.sdk.openadsdk.core.h.b().r());
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.h.getLayoutParams();
        int iA = (int) ai.a(getContext(), this.j);
        layoutParams.width = iA;
        layoutParams.height = iA;
        this.h.setLayoutParams(layoutParams);
        this.k.set(true);
    }

    private void k() {
        this.f1864b = new f(this.n, this.c, this.f1863a, this.i, !v());
        l();
        this.o.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                ((f) NativeVideoTsView.this.f1864b).a(NativeVideoTsView.this.o.getWidth(), NativeVideoTsView.this.o.getHeight());
                NativeVideoTsView.this.o.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
        });
    }

    public void setVideoAdLoadListener(c.InterfaceC0066c interfaceC0066c) {
        c cVar = this.f1864b;
        if (cVar != null) {
            cVar.a(interfaceC0066c);
        }
    }

    public void setNativeVideoAdListener(c.a aVar) {
        c cVar = this.f1864b;
        if (cVar != null) {
            cVar.a(aVar);
        }
    }

    public boolean a(long j, boolean z, boolean z2) {
        long jO;
        int iQ;
        this.o.setVisibility(0);
        if (this.f1864b == null) {
            this.f1864b = new f(this.n, this.c, this.f1863a, this.i);
            l();
        }
        this.s = j;
        if (!v()) {
            return true;
        }
        this.f1864b.b(false);
        boolean zA = this.f1864b.a(this.f1863a.w().g(), this.f1863a.J(), this.o.getWidth(), this.o.getHeight(), null, this.f1863a.M(), j, u());
        if ((j > 0 && !z && !z2) || (j > 0 && z)) {
            c cVar = this.f1864b;
            if (cVar != null) {
                jO = cVar.o();
                iQ = this.f1864b.q();
            } else {
                jO = 0;
                iQ = 0;
            }
            com.bytedance.sdk.openadsdk.c.d.a(this.n, this.f1863a, this.i, "feed_continue", jO, iQ, ah.a(this.f1863a, this.f1864b.n(), this.f1864b.t()));
        }
        return zA;
    }

    private void l() {
        c cVar = this.f1864b;
        if (cVar == null) {
            return;
        }
        cVar.e(this.p);
        ((f) this.f1864b).a((f.a) this);
        this.f1864b.a(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        m();
    }

    private void m() {
        c cVar = this.f1864b;
        if (cVar == null) {
            k();
        } else if ((cVar instanceof f) && !v()) {
            ((f) this.f1864b).x();
        }
        if (this.f1864b == null || !this.y.get()) {
            return;
        }
        this.y.set(false);
        b();
        if (g()) {
            ai.a(this.e, 8);
            ImageView imageView = this.g;
            if (imageView != null) {
                ai.a(imageView, 8);
            }
            this.f1864b.a(this.f1863a.w().g(), this.f1863a.J(), this.o.getWidth(), this.o.getHeight(), null, this.f1863a.M(), 0L, u());
            this.f1864b.d(false);
            return;
        }
        if (this.f1864b.v()) {
            t.b("NativeVideoAdView", "attachTask-mNativeVideoController.isPlayComplete()=" + this.f1864b.v());
            b(true);
            return;
        }
        t.c("NativeVideoAdView", "attachTask.......mRlImgCover.....VISIBLE");
        f();
        ai.a(this.e, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        n();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        n();
    }

    private void n() {
        this.m = null;
        h();
        o();
    }

    private void o() {
        if (!this.y.get()) {
            this.y.set(true);
            c cVar = this.f1864b;
            if (cVar != null) {
                cVar.a(true);
            }
        }
        this.A.set(false);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 4 || i == 8) {
            o();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ak.a
    public void a(Message message) {
        if (message.what != 1) {
            return;
        }
        p();
    }

    private void p() {
        c(x.a(this, 50, 5));
        this.t.sendEmptyMessageDelayed(1, 500L);
    }

    private boolean q() {
        if (v()) {
            return false;
        }
        return com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_is_from_detail_page", false) || com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_isfromvideodetailpage", false);
    }

    private void r() {
        if (v()) {
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_isfromvideodetailpage", (Boolean) false);
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_is_from_detail_page", (Boolean) false);
    }

    private void c(boolean z) {
        if (this.f1863a == null || this.f1864b == null) {
            return;
        }
        boolean zQ = q();
        r();
        if (zQ && this.f1864b.v()) {
            t.b("NativeVideoAdView", "changeVideoStatus---isFromDetailPage()=" + zQ + "，mNativeVideoController.isPlayComplete()=" + this.f1864b.v());
            b(true);
            d();
            return;
        }
        if (z && !this.f1864b.v() && !this.f1864b.s()) {
            if (this.f1864b.t() != null && this.f1864b.t().i()) {
                if (this.p) {
                    if ("ALP-AL00".equals(this.v)) {
                        this.f1864b.j();
                    } else {
                        ((f) this.f1864b).g(zQ);
                    }
                    c.b bVar = this.x;
                    if (bVar != null) {
                        bVar.c();
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.p && this.f1864b.t() == null) {
                if (!this.y.get()) {
                    this.y.set(true);
                }
                this.A.set(false);
                m();
                return;
            }
            return;
        }
        if (this.f1864b.t() == null || !this.f1864b.t().g()) {
            return;
        }
        this.f1864b.h();
        c.b bVar2 = this.x;
        if (bVar2 != null) {
            bVar2.d();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4;
        super.onWindowFocusChanged(z);
        s();
        if (q() && (cVar4 = this.f1864b) != null && cVar4.v()) {
            r();
            ai.a(this.e, 8);
            b(true);
            d();
            return;
        }
        b();
        if (v() || !g() || (cVar2 = this.f1864b) == null || cVar2.s()) {
            if (g()) {
                return;
            }
            if (!z && (cVar = this.f1864b) != null && cVar.t() != null && this.f1864b.t().g()) {
                this.t.removeMessages(1);
                c(false);
                return;
            } else {
                if (z) {
                    this.t.obtainMessage(1).sendToTarget();
                    return;
                }
                return;
            }
        }
        if (this.t != null) {
            if (z && (cVar3 = this.f1864b) != null && !cVar3.v()) {
                this.t.obtainMessage(1).sendToTarget();
            } else {
                this.t.removeMessages(1);
                c(false);
            }
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        c cVar;
        c cVar2;
        c cVar3;
        super.onWindowVisibilityChanged(i);
        s();
        if (this.z) {
            this.z = i == 0;
        }
        if (q() && (cVar3 = this.f1864b) != null && cVar3.v()) {
            r();
            ai.a(this.e, 8);
            b(true);
            d();
            return;
        }
        b();
        if (v() || !g() || (cVar = this.f1864b) == null || cVar.s()) {
            return;
        }
        if (this.r) {
            this.f1864b.a(this.f1863a.w().g(), this.f1863a.J(), this.o.getWidth(), this.o.getHeight(), null, this.f1863a.M(), this.s, u());
            this.r = false;
            ai.a(this.e, 8);
        }
        if (i != 0 || this.t == null || (cVar2 = this.f1864b) == null || cVar2.v()) {
            return;
        }
        this.t.obtainMessage(1).sendToTarget();
    }

    private void s() {
        if (this.f1864b == null || v() || !com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_is_update_flag", false)) {
            return;
        }
        boolean zA = com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_native_video_complete", false);
        long jA = com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_current_play_position", 0L);
        long jA2 = com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_total_play_duration", this.f1864b.o());
        long jA3 = com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_duration", this.f1864b.r());
        this.f1864b.d(zA);
        this.f1864b.a(jA);
        this.f1864b.b(jA2);
        this.f1864b.c(jA3);
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_is_update_flag", (Boolean) false);
        t.e("MultiProcess", "onResumeFeedNativeVideoControllerData-isComplete=" + zA + ",position=" + jA + ",totalPlayDuration=" + jA2 + ",duration=" + jA3);
    }

    public void setNativeVideoController(c cVar) {
        this.f1864b = cVar;
    }

    public c getNativeVideoController() {
        return this.f1864b;
    }

    public boolean g() {
        return this.p;
    }

    public void setIsAutoPlay(boolean z) {
        if (this.u) {
            return;
        }
        int iC = n.h().c(ah.d(this.f1863a.M()));
        if (z && iC != 4) {
            if (w.e(this.n)) {
                if (!t()) {
                    z = false;
                }
            } else if (!w.d(this.n)) {
                z = false;
            }
        }
        this.p = z;
        c cVar = this.f1864b;
        if (cVar != null) {
            cVar.e(this.p);
        }
        if (!this.p) {
            f();
            RelativeLayout relativeLayout = this.e;
            if (relativeLayout != null) {
                ai.a(relativeLayout, 0);
                com.bytedance.sdk.openadsdk.g.e.a(this.n).a(this.f1863a.w().f(), this.f);
            }
        } else {
            ai.a(this.e, 8);
        }
        this.u = true;
    }

    private boolean t() {
        return 2 == n.h().c(ah.d(this.f1863a.M()));
    }

    private boolean u() {
        return this.d;
    }

    public void setIsQuiet(boolean z) {
        this.d = z;
        c cVar = this.f1864b;
        if (cVar != null) {
            cVar.c(z);
        }
    }

    private boolean v() {
        return this.q;
    }

    public void setVideoAdInteractionListener(c.b bVar) {
        this.x = bVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.f.a
    public void e() {
        c.b bVar = this.x;
        if (bVar != null) {
            bVar.e();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.f.a
    public void a(int i) {
        b();
    }

    protected void c() {
        if (w.c(n.a()) == 0) {
            return;
        }
        if (this.f1864b.t() != null) {
            if (this.f1864b.t().g()) {
                c(false);
                ak akVar = this.t;
                if (akVar != null) {
                    akVar.removeMessages(1);
                }
                a(true);
                return;
            }
            if (this.f1864b.t().i()) {
                c(true);
                ak akVar2 = this.t;
                if (akVar2 != null) {
                    akVar2.sendEmptyMessageDelayed(1, 500L);
                }
                a(false);
                return;
            }
        }
        if (g() || this.A.get()) {
            return;
        }
        this.A.set(true);
        w();
        this.f1864b.a(this.f1863a.w().g(), this.f1863a.J(), this.o.getWidth(), this.o.getHeight(), null, this.f1863a.M(), this.s, u());
        ak akVar3 = this.t;
        if (akVar3 != null) {
            akVar3.sendEmptyMessageDelayed(1, 500L);
        }
        a(false);
    }

    protected void a(boolean z) {
        if (this.g == null) {
            this.g = new ImageView(getContext());
            if (com.bytedance.sdk.openadsdk.core.h.b().r() != null) {
                this.g.setImageBitmap(com.bytedance.sdk.openadsdk.core.h.b().r());
            } else {
                this.g.setImageResource(ab.d(n.a(), "tt_new_play_video"));
            }
            this.g.setScaleType(ImageView.ScaleType.FIT_XY);
            int iA = (int) ai.a(getContext(), this.j);
            int iA2 = (int) ai.a(getContext(), 10.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iA, iA);
            layoutParams.gravity = 17;
            layoutParams.rightMargin = iA2;
            layoutParams.bottomMargin = iA2;
            this.o.addView(this.g, layoutParams);
        }
        if (z) {
            this.g.setVisibility(0);
        } else {
            this.g.setVisibility(8);
        }
    }

    public void b(boolean z) {
        c cVar = this.f1864b;
        if (cVar != null) {
            cVar.d(z);
            h hVarU = this.f1864b.u();
            if (hVarU != null) {
                hVarU.w();
                View viewS = hVarU.s();
                if (viewS != null) {
                    if (viewS.getParent() != null) {
                        ((ViewGroup) viewS.getParent()).removeView(viewS);
                    }
                    viewS.setVisibility(0);
                    addView(viewS);
                    hVarU.a(this.f1863a, new WeakReference<>(this.n), false);
                }
            }
        }
    }

    public void h() {
        h hVarU;
        c cVar = this.f1864b;
        if (cVar == null || (hVarU = cVar.u()) == null) {
            return;
        }
        hVarU.e();
        View viewS = hVarU.s();
        if (viewS != null) {
            viewS.setVisibility(8);
            if (viewS.getParent() != null) {
                ((ViewGroup) viewS.getParent()).removeView(viewS);
            }
        }
    }

    private void w() {
        ai.d(this.g);
        ai.d(this.e);
    }
}
