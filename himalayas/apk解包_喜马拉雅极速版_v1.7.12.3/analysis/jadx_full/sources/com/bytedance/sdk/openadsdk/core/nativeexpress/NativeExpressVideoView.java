package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.m;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.w;

/* JADX INFO: loaded from: classes.dex */
public class NativeExpressVideoView extends NativeExpressView implements e, com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b, com.bytedance.sdk.openadsdk.core.video.nativevideo.c.InterfaceC0066c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f1783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f1784b;
    boolean c;
    int d;
    private ExpressVideoView p;
    private com.bytedance.sdk.openadsdk.multipro.b.a q;
    private long r;
    private long s;

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void K() {
    }

    public NativeExpressVideoView(Context context, k kVar, AdSlot adSlot, String str) {
        super(context, kVar, adSlot, str);
        this.f1783a = 1;
        this.f1784b = false;
        this.c = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    protected void a() {
        this.m = new FrameLayout(this.f);
        this.d = ah.d(this.k.M());
        a(this.d);
        k();
        addView(this.m, new FrameLayout.LayoutParams(-1, -1));
        super.a();
        this.g.setBackgroundColor(0);
    }

    private void k() {
        try {
            this.q = new com.bytedance.sdk.openadsdk.multipro.b.a();
            this.p = new ExpressVideoView(this.f, this.k, this.i);
            this.p.setShouldCheckNetChange(false);
            this.p.setControllerStatusCallBack(new NativeVideoTsView.a() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView.1
                @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.a
                public void a(boolean z, long j, long j2, long j3, boolean z2) {
                    NativeExpressVideoView.this.q.f2268a = z;
                    NativeExpressVideoView.this.q.e = j;
                    NativeExpressVideoView.this.q.f = j2;
                    NativeExpressVideoView.this.q.g = j3;
                    NativeExpressVideoView.this.q.d = z2;
                }
            });
            this.p.setVideoAdLoadListener(this);
            this.p.setVideoAdInteractionListener(this);
            if ("embeded_ad".equals(this.i)) {
                this.p.setIsAutoPlay(this.f1784b ? this.j.isAutoPlay() : this.c);
            } else if ("splash_ad".equals(this.i)) {
                this.p.setIsAutoPlay(true);
            } else {
                this.p.setIsAutoPlay(this.c);
            }
            if ("splash_ad".equals(this.i)) {
                this.p.setIsQuiet(true);
            } else {
                this.p.setIsQuiet(n.h().a(this.d));
            }
            this.p.d();
        } catch (Exception unused) {
            this.p = null;
        }
    }

    void a(int i) {
        int iC = n.h().c(i);
        if (3 == iC) {
            this.f1784b = false;
            this.c = false;
            return;
        }
        if (1 == iC && w.d(this.f)) {
            this.f1784b = false;
            this.c = true;
        } else if (2 != iC) {
            if (4 == iC) {
                this.f1784b = true;
            }
        } else if (w.e(this.f) || w.d(this.f)) {
            this.f1784b = false;
            this.c = true;
        }
    }

    public com.bytedance.sdk.openadsdk.multipro.b.a getVideoModel() {
        return this.q;
    }

    public void setCanInterruptVideoPlay(boolean z) {
        ExpressVideoView expressVideoView = this.p;
        if (expressVideoView != null) {
            expressVideoView.setCanInterruptVideoPlay(z);
        }
    }

    private void setShowAdInteractionView(boolean z) {
        ExpressVideoView expressVideoView = this.p;
        if (expressVideoView != null) {
            expressVideoView.setShowAdInteractionView(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    protected void b() {
        super.b();
        this.h.a((e) this);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.f
    public void a(m mVar) {
        if (mVar != null && mVar.a()) {
            double d = mVar.d();
            double dE = mVar.e();
            double dF = mVar.f();
            double dG = mVar.g();
            int iA = (int) ai.a(this.f, (float) d);
            int iA2 = (int) ai.a(this.f, (float) dE);
            int iA3 = (int) ai.a(this.f, (float) dF);
            int iA4 = (int) ai.a(this.f, (float) dG);
            t.b("ExpressView", "videoWidth:" + dF);
            t.b("ExpressView", "videoHeight:" + dG);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.m.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(iA3, iA4);
            }
            layoutParams.width = iA3;
            layoutParams.height = iA4;
            layoutParams.topMargin = iA2;
            layoutParams.leftMargin = iA;
            this.m.setLayoutParams(layoutParams);
            this.m.removeAllViews();
            this.m.addView(this.p);
            this.p.a(0L, true, false);
            setShowAdInteractionView(false);
        }
        super.a(mVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void d(boolean z) {
        t.b("NativeExpressVideoView", "onMuteVideo,mute:" + z);
        ExpressVideoView expressVideoView = this.p;
        if (expressVideoView == null || expressVideoView.getNativeVideoController() == null) {
            return;
        }
        this.p.getNativeVideoController().c(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void H() {
        t.b("NativeExpressVideoView", "onSkipVideo");
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void d(int i) {
        t.b("NativeExpressVideoView", "onChangeVideoState,stateType:" + i);
        switch (i) {
            case 1:
                this.p.a(0L, true, false);
                break;
            case 2:
            case 3:
                this.p.setCanInterruptVideoPlay(true);
                this.p.performClick();
                break;
            case 4:
                this.p.getNativeVideoController().l();
                break;
            case 5:
                this.p.a(0L, true, false);
                break;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.f
    public void a(int i, com.bytedance.sdk.openadsdk.core.e.i iVar) {
        if (i == -1 || iVar == null) {
            return;
        }
        if (i == 4 && this.i == "draw_ad") {
            ExpressVideoView expressVideoView = this.p;
            if (expressVideoView != null) {
                expressVideoView.performClick();
                return;
            }
            return;
        }
        super.a(i, iVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public long I() {
        return this.r;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public int J() {
        if (this.p.getNativeVideoController().w()) {
            return 1;
        }
        return this.f1783a;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public void e() {
        t.b("NativeExpressVideoView", "onVideoAdStartPlay");
        if (this.l != null) {
            this.l.onVideoAdStartPlay();
        }
        this.f1783a = 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public void d() {
        t.b("NativeExpressVideoView", "onVideoAdPaused");
        if (this.l != null) {
            this.l.onVideoAdPaused();
        }
        this.n = true;
        this.f1783a = 3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public void c() {
        t.b("NativeExpressVideoView", "onVideoAdContinuePlay");
        if (this.l != null) {
            this.l.onVideoAdContinuePlay();
        }
        this.n = false;
        this.f1783a = 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public void a(long j, long j2) {
        if (this.l != null) {
            this.l.onProgressUpdate(j, j2);
        }
        int i = this.f1783a;
        if (i != 5 && i != 3 && j > this.r) {
            this.f1783a = 2;
        }
        this.r = j;
        this.s = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public void a_() {
        t.b("NativeExpressVideoView", "onVideoComplete");
        if (this.l != null) {
            this.l.onVideoAdComplete();
        }
        this.f1783a = 5;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.InterfaceC0066c
    public void f() {
        t.b("NativeExpressVideoView", "onVideoLoad");
        if (this.l != null) {
            this.l.onVideoLoad();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.InterfaceC0066c
    public void a(int i, int i2) {
        t.b("NativeExpressVideoView", "onVideoError,errorCode:" + i + ",extraCode:" + i2);
        if (this.l != null) {
            this.l.onVideoError(i, i2);
        }
        this.r = this.s;
        this.f1783a = 4;
    }
}
