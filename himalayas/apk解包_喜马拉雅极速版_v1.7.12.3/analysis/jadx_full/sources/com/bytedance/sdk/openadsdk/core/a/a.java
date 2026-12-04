package com.bytedance.sdk.openadsdk.core.a;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.y;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.w;

/* JADX INFO: loaded from: classes.dex */
public class a extends b {
    private int A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f1621a;
    private boolean y;
    private TTDrawFeedAd.DrawVideoListener z;

    public boolean b() {
        return false;
    }

    public boolean c() {
        return false;
    }

    public void a(TTDrawFeedAd.DrawVideoListener drawVideoListener) {
        this.z = drawVideoListener;
    }

    public a(Context context, k kVar, String str, int i) {
        super(context, kVar, str, i);
        this.f1621a = true;
        this.y = false;
    }

    public void a(boolean z) {
        this.f1621a = z;
    }

    public void b(boolean z) {
        this.y = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.a.b, com.bytedance.sdk.openadsdk.core.a.c
    public void a(View view, int i, int i2, int i3, int i4) {
        TTDrawFeedAd.DrawVideoListener drawVideoListener;
        if (f() && c(view)) {
            t.b("ClickCreativeListener", "拦截原生视频view走普通点击事件.....");
            super.a(view, i, i2, i3, i4);
            return;
        }
        t.b("ClickCreativeListener", "走创意区域点击事件.....");
        if (this.f1622b == null) {
            this.f1622b = n.a();
        }
        if (this.f1622b == null) {
            return;
        }
        this.h = a(i, i2, i3, i4, this.t, this.u, this.f == null ? null : this.f.get(), this.g == null ? null : this.g.get());
        int iY = this.c.y();
        switch (iY) {
            case 2:
            case 3:
                if (this.j != null || this.y) {
                    com.bytedance.sdk.openadsdk.c.d.a(this.f1622b, "click_button", this.c, this.h, this.d, true, this.n);
                }
                y.a(true);
                boolean zA = y.a(this.f1622b, this.c, this.e, this.j, this.o, ah.a(this.e), this.m, true);
                if (this.f1621a) {
                    com.bytedance.sdk.openadsdk.c.d.a(this.f1622b, com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK, this.c, this.h, this.d, zA, this.n);
                }
                break;
            case 4:
                if (this.c.o() && (this.j != null || this.o != null)) {
                    boolean zA2 = y.a(this.f1622b, this.c, this.e, this.j, this.o, this.d, this.m, true);
                    if (this.f1621a) {
                        com.bytedance.sdk.openadsdk.c.d.a(this.f1622b, com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK, this.c, this.h, this.d, zA2, this.n);
                    }
                } else if (this.m != null) {
                    this.m.h();
                    if (this.f1621a && this.m.e()) {
                        com.bytedance.sdk.openadsdk.c.d.a(this.f1622b, com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK, this.c, this.h, this.d, true, this.n);
                    }
                }
                break;
            case 5:
                String strA = a(this.d);
                if (!TextUtils.isEmpty(strA)) {
                    com.bytedance.sdk.openadsdk.c.d.a(this.f1622b, "click_call", this.c, this.h, strA, true, this.n);
                }
                com.bytedance.sdk.openadsdk.c.d.a(this.f1622b, com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK, this.c, this.h, this.d, ah.e(view.getContext(), this.c.D()), this.n);
                break;
            default:
                iY = -1;
                break;
        }
        if (this.i != null) {
            this.i.a(view, iY);
        }
        if (!ah.a(this.c) || (drawVideoListener = this.z) == null) {
            return;
        }
        drawVideoListener.onClick();
    }

    protected boolean a() {
        if (this.c == null) {
            return true;
        }
        switch (n.h().c(ah.d(this.c.M()))) {
            case 1:
                return w.d(this.f1622b);
            case 2:
                return w.e(this.f1622b) || w.d(this.f1622b);
            case 3:
                return false;
            case 4:
                return true;
            default:
                return true;
        }
    }

    private boolean d() {
        return this.c != null && this.c.e() == 1 && (this.c.N() == 5 || this.c.N() == 15);
    }

    private boolean c(View view) {
        if (view == null) {
            return false;
        }
        if (view instanceof NativeVideoTsView) {
            t.c("ClickCreativeListener", "NativeVideoTsView....");
            return true;
        }
        if (view.getId() == ab.e(this.f1622b, "tt_video_ad_cover_center_layout") || view.getId() == ab.e(this.f1622b, "tt_video_ad_logo_image") || view.getId() == ab.e(this.f1622b, "tt_video_btn_ad_image_tv") || view.getId() == ab.e(this.f1622b, "tt_video_ad_name") || view.getId() == ab.e(this.f1622b, "tt_video_ad_button")) {
            t.c("ClickCreativeListener", "tt_video_ad_cover_center_layout....");
            return true;
        }
        if (view.getId() == ab.e(this.f1622b, "tt_root_view") || view.getId() == ab.e(this.f1622b, "tt_video_play")) {
            t.c("ClickCreativeListener", "tt_root_view....");
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return false;
            }
            if (c(viewGroup.getChildAt(i))) {
                return true;
            }
            i++;
        }
    }

    private boolean e() {
        return this instanceof com.bytedance.sdk.openadsdk.core.nativeexpress.b;
    }

    private boolean f() {
        if (this.c == null || e()) {
            return false;
        }
        if (this.c.N() != 5 && this.c.N() != 15) {
            return false;
        }
        if (this.A == 0) {
            this.A = ah.c(this.c.M());
        }
        StringBuilder sb = new StringBuilder();
        sb.append("!isViewVisibility()=");
        sb.append(!b());
        sb.append(",isAutoPlay()=");
        sb.append(a());
        sb.append(",!isCoverPageVisibility()=");
        sb.append(!c());
        t.b("ClickCreativeListener", sb.toString());
        if (this.A == 5 && d() && a() && !b() && !c()) {
            return false;
        }
        int i = this.A;
        return i == 1 || i == 2 || i == 5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    private String a(String str) {
        switch (str) {
            case "embeded_ad":
            case "draw_ad":
                return "feed_call";
            case "banner_ad":
                return "banner_call";
            case "slide_banner_ad":
                return "banner_call";
            case "interaction":
                return "interaction_call";
            case "splash_ad":
                return "splash_ad";
            default:
                return "";
        }
    }
}
