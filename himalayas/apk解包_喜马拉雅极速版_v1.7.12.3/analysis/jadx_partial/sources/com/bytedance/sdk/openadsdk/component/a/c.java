package com.bytedance.sdk.openadsdk.component.a;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.w;

/* JADX INFO: loaded from: classes.dex */
class c extends com.bytedance.sdk.openadsdk.core.f.a implements TTFeedAd, com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b, com.bytedance.sdk.openadsdk.core.video.nativevideo.c.InterfaceC0066c, com.bytedance.sdk.openadsdk.multipro.b.a.InterfaceC0075a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.bytedance.sdk.openadsdk.multipro.b.a f1467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f1468b;
    boolean c;
    int d;
    AdSlot e;
    int f;
    private TTFeedAd.VideoAdListener m;

    c(Context context, k kVar, int i) {
        super(context, kVar, i);
        this.f1468b = false;
        this.c = true;
        this.f = i;
        this.f1467a = new com.bytedance.sdk.openadsdk.multipro.b.a();
        this.d = ah.d(this.h.M());
        a(this.d);
    }

    c(Context context, k kVar, int i, AdSlot adSlot) {
        super(context, kVar, i);
        this.f1468b = false;
        this.c = true;
        this.f = i;
        this.e = adSlot;
        this.f1467a = new com.bytedance.sdk.openadsdk.multipro.b.a();
        this.d = ah.d(this.h.M());
        a(this.d);
    }

    @Override // com.bytedance.sdk.openadsdk.core.f.a, com.bytedance.sdk.openadsdk.TTNativeAd
    public View getAdView() {
        NativeVideoTsView nativeVideoTsView;
        if (this.h == null || this.i == null) {
            return null;
        }
        if (g()) {
            try {
                nativeVideoTsView = new NativeVideoTsView(this.i, this.h);
                nativeVideoTsView.setControllerStatusCallBack(new NativeVideoTsView.a() { // from class: com.bytedance.sdk.openadsdk.component.a.c.1
                    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.a
                    public void a(boolean z, long j, long j2, long j3, boolean z2) {
                        c.this.f1467a.f2268a = z;
                        c.this.f1467a.e = j;
                        c.this.f1467a.f = j2;
                        c.this.f1467a.g = j3;
                        c.this.f1467a.d = z2;
                    }
                });
                nativeVideoTsView.setVideoAdLoadListener(this);
                nativeVideoTsView.setVideoAdInteractionListener(this);
                if (5 == this.f) {
                    nativeVideoTsView.setIsAutoPlay(this.f1468b ? this.e.isAutoPlay() : this.c);
                } else {
                    nativeVideoTsView.setIsAutoPlay(this.c);
                }
                nativeVideoTsView.setIsQuiet(n.h().a(this.d));
            } catch (Exception unused) {
                nativeVideoTsView = null;
            }
        } else {
            nativeVideoTsView = null;
        }
        if (g() && nativeVideoTsView != null && nativeVideoTsView.a(0L, true, false)) {
            return nativeVideoTsView;
        }
        return null;
    }

    boolean g() {
        return getImageMode() == 5 || getImageMode() == 15;
    }

    private void a(int i) {
        int iC = n.h().c(i);
        if (3 == iC) {
            this.f1468b = false;
            this.c = false;
            return;
        }
        if (1 == iC && w.d(this.i)) {
            this.f1468b = false;
            this.c = true;
        } else if (2 != iC) {
            if (4 == iC) {
                this.f1468b = true;
            }
        } else if (w.e(this.i) || w.d(this.i)) {
            this.f1468b = false;
            this.c = true;
        }
    }

    public void setVideoAdListener(TTFeedAd.VideoAdListener videoAdListener) {
        this.m = videoAdListener;
    }

    public double getVideoDuration() {
        if (this.h == null || this.h.w() == null) {
            return 0.0d;
        }
        return this.h.w().d();
    }

    public void f() {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onVideoLoad(this);
        }
    }

    public void a(int i, int i2) {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onVideoError(i, i2);
        }
    }

    public void e() {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onVideoAdStartPlay(this);
        }
    }

    public void d() {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onVideoAdPaused(this);
        }
    }

    public void c() {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onVideoAdContinuePlay(this);
        }
    }

    public void a(long j, long j2) {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onProgressUpdate(j, j2);
        }
    }

    public void a_() {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onVideoAdComplete(this);
        }
    }

    public com.bytedance.sdk.openadsdk.multipro.b.a a() {
        return this.f1467a;
    }
}
