package com.ximalaya.ting.lite.main.play.manager;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.ximalaya.ting.android.host.manager.c.p;
import com.ximalaya.ting.android.host.manager.c.t;
import com.ximalaya.ting.android.host.manager.c.w;
import com.ximalaya.ting.android.host.model.ad.i;
import com.ximalaya.ting.android.host.model.ad.o;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.lite.main.home.adapter.j;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private TTAdNative dtV;
    private WeakReference<Activity> dzA;
    private j dzB;
    private long dzz;
    private LayoutInflater lb;

    public void a(FrameLayout frameLayout, FrameLayout frameLayout2) {
    }

    public b(Activity activity) {
        this.lb = LayoutInflater.from(activity);
        this.dzA = new WeakReference<>(activity);
        this.dzB = new j(activity, com.ximalaya.ting.android.host.util.b.a.cnr);
        this.dtV = TTAdSdk.getAdManager().createAdNative(activity);
    }

    private void a(final FrameLayout frameLayout) {
        if (System.currentTimeMillis() - this.dzz < 500) {
            return;
        }
        this.dzz = System.currentTimeMillis();
        if (frameLayout == null) {
            return;
        }
        c(frameLayout);
        final long j = this.dzz;
        com.ximalaya.ting.android.host.manager.c.b.a(new t() { // from class: com.ximalaya.ting.lite.main.play.manager.b.1
            @Override // com.ximalaya.ting.android.host.manager.c.t
            public boolean Tk() {
                return (j != b.this.dzz || b.this.dtV == null || b.this.dzB == null || b.this.lb == null) ? false : true;
            }

            @Override // com.ximalaya.ting.android.host.manager.c.t
            public void a(int i, final w wVar) {
                b.this.dtV.loadFeedAd(new AdSlot.Builder().setCodeId(com.ximalaya.ting.android.host.manager.c.a.b.TM().s(com.ximalaya.ting.android.host.util.b.a.cnr, Advertis.AD_SOURCE_CSJ)).setSupportDeepLink(false).setImageAcceptedSize(640, 320).setAdCount(1).build(), new TTAdNative.FeedAdListener() { // from class: com.ximalaya.ting.lite.main.play.manager.b.1.1
                    @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener, com.bytedance.sdk.openadsdk.a.b
                    public void onError(int i2, String str) {
                        wVar.onError(i2, str);
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener
                    public void onFeedAdLoad(List<TTFeedAd> list) {
                        if (l.c(list)) {
                            wVar.onError(CommonCode.StatusCode.API_CLIENT_EXPIRED, "没有返回广告");
                        } else {
                            wVar.bj(list.get(0));
                        }
                    }
                });
            }

            @Override // com.ximalaya.ting.android.host.manager.c.t
            public boolean Tl() {
                return Tk();
            }

            @Override // com.ximalaya.ting.android.host.manager.c.t
            public List<i> f(int i, Object obj) {
                if (i == 10014) {
                    return p.bk(obj);
                }
                return null;
            }

            @Override // com.ximalaya.ting.android.host.manager.c.t
            public View a(Advertis advertis, Object obj) {
                if (!(obj instanceof TTFeedAd)) {
                    return null;
                }
                b.this.a(advertis, (TTFeedAd) obj, frameLayout);
                return frameLayout;
            }

            @Override // com.ximalaya.ting.android.host.manager.c.t
            public boolean Tm() {
                return (j != b.this.dzz || b.this.dzB == null || b.this.lb == null) ? false : true;
            }

            @Override // com.ximalaya.ting.android.host.manager.c.t
            public void e(Advertis advertis) {
                b.this.a(frameLayout, advertis);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(FrameLayout frameLayout, Advertis advertis) {
        a(frameLayout, new o(advertis));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Advertis advertis, TTFeedAd tTFeedAd, FrameLayout frameLayout) {
        o oVar = new o(advertis);
        oVar.setFeedAd(tTFeedAd);
        a(frameLayout, oVar);
    }

    private void a(FrameLayout frameLayout, o oVar) {
        j.a aVar;
        if (this.dzB == null || this.lb == null) {
            return;
        }
        View childAt = frameLayout.getChildAt(0);
        if (childAt != null && (childAt.getTag(com.ximalaya.ting.android.a.a.f.main_ad_flag) instanceof j.a)) {
            aVar = (j.a) childAt.getTag(com.ximalaya.ting.android.a.a.f.main_ad_flag);
            this.dzB.bindViewDatas(aVar, new com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c<>(oVar, 0), childAt, 0);
        } else {
            childAt = this.dzB.getView(this.lb, 0, frameLayout);
            j.a aVarBuildHolder = this.dzB.buildHolder(childAt);
            childAt.setTag(com.ximalaya.ting.android.a.a.f.main_ad_flag, aVarBuildHolder);
            d(frameLayout);
            frameLayout.addView(childAt);
            aVar = aVarBuildHolder;
        }
        this.dzB.bindViewDatas(aVar, new com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c<>(oVar, 0), childAt, 0);
    }

    public void b(FrameLayout frameLayout, FrameLayout frameLayout2) {
        a(frameLayout2);
    }

    public void b(FrameLayout frameLayout) {
        c(frameLayout);
    }

    private void c(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(8);
        }
    }

    private void d(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }
}
