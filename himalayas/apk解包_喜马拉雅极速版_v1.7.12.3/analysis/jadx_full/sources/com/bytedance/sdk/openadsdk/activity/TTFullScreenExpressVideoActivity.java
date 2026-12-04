package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.component.reward.b;
import com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.e;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.t;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class TTFullScreenExpressVideoActivity extends TTFullScreenVideoActivity implements TTNativeExpressAd.ExpressAdInteractionListener, e {
    FullRewardExpressView aB;
    FrameLayout aC;
    long aD;
    a aE;
    Handler aG;
    String aF = "fullscreen_interstitial_ad";
    boolean aH = false;
    boolean aI = false;

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void b(String str) {
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onAdClicked(View view, int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onAdShow(View view, int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity
    protected void G() {
        if (this.p == null) {
            finish();
        } else {
            this.p.b(2);
            super.G();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void c() {
        super.c();
        int iD = ah.d(this.p.M());
        boolean z = this.p.N() == 15;
        float fA = a((Activity) this);
        float fB = b((Activity) this);
        if (z != (fA > fB)) {
            float f = fA + fB;
            fB = f - fB;
            fA = f - fB;
        }
        if (ai.b((Activity) this)) {
            int iB = ai.b(this, ai.i(this));
            if (z) {
                fA -= iB;
            } else {
                fB -= iB;
            }
        }
        t.e("TTFullScreenExpressVideoActivity", "screen height:" + fA + ", width:" + fB);
        this.aB = new FullRewardExpressView(this, this.p, new AdSlot.Builder().setCodeId(String.valueOf(iD)).setExpressViewAcceptedSize(fB, fA).build(), this.aF);
        this.aB.setExpressVideoListenerProxy(this);
        this.aB.setExpressInteractionListener(this);
        a(this.aB, this.p);
        this.aC = this.aB.getVideoFrameLayout();
        this.l.addView(this.aB, new FrameLayout.LayoutParams(-1, -1));
        this.aB.h();
    }

    private void P() {
        if (this.f1340a != null) {
            this.f1340a.setShowSkip(false);
            this.f1340a.setShowSound(false);
            this.f1340a.setShowCountDown(false);
            this.f1340a.setShowDislike(false);
        }
        ai.a(this.f1341b, 4);
        ai.a(this.aq, 8);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.core.video.b.b
    public boolean a(long j, boolean z) {
        HashMap map;
        String str;
        if (this.z == null) {
            this.z = new b(this.c, this.aC, this.p);
        }
        if (TextUtils.isEmpty(this.ab)) {
            map = null;
        } else {
            map = new HashMap();
            map.put("rit_scene", this.ab);
        }
        this.z.a(map);
        this.z.a(new c.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j2, int i) {
                TTFullScreenExpressVideoActivity tTFullScreenExpressVideoActivity = TTFullScreenExpressVideoActivity.this;
                tTFullScreenExpressVideoActivity.aI = true;
                tTFullScreenExpressVideoActivity.O();
                if (TTFullScreenExpressVideoActivity.this.M()) {
                    TTFullScreenExpressVideoActivity.this.n();
                } else {
                    TTFullScreenExpressVideoActivity.this.finish();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void b(long j2, int i) {
                if (TTFullScreenExpressVideoActivity.this.o()) {
                    return;
                }
                if (TTFullScreenExpressVideoActivity.this.z != null) {
                    TTFullScreenExpressVideoActivity.this.z.l();
                }
                t.e("TTFullScreenExpressVideoActivity", "onError、、、、、、、、");
                if (TTFullScreenExpressVideoActivity.this.M()) {
                    TTFullScreenExpressVideoActivity.this.n();
                } else {
                    TTFullScreenExpressVideoActivity.this.finish();
                }
                TTFullScreenExpressVideoActivity.this.aH = true;
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a() {
                t.b("TTFullScreenExpressVideoActivity", "onTimeOut、、、、、、、、");
                if (TTFullScreenExpressVideoActivity.this.M()) {
                    TTFullScreenExpressVideoActivity.this.n();
                } else {
                    TTFullScreenExpressVideoActivity.this.finish();
                }
                HashMap map2 = new HashMap();
                map2.put("vbtt_skip_type", 0);
                TTFullScreenExpressVideoActivity.this.a("fullscreen_interstitial_ad", map2);
                if (TTFullScreenExpressVideoActivity.this.z != null) {
                    TTFullScreenExpressVideoActivity.this.z.l();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j2, long j3) {
                TTFullScreenExpressVideoActivity tTFullScreenExpressVideoActivity = TTFullScreenExpressVideoActivity.this;
                tTFullScreenExpressVideoActivity.aD = j2;
                double dE = tTFullScreenExpressVideoActivity.E();
                double d = j2 / 1000;
                Double.isNaN(d);
                tTFullScreenExpressVideoActivity.M = (int) (dE - d);
                if (TTFullScreenExpressVideoActivity.this.M <= 0) {
                    t.b("TTFullScreenExpressVideoActivity", "onProgressUpdate、、、、、、、、");
                    if (TTFullScreenExpressVideoActivity.this.M()) {
                        TTFullScreenExpressVideoActivity.this.n();
                    } else {
                        TTFullScreenExpressVideoActivity.this.finish();
                    }
                }
            }
        });
        String strG = this.p.w() != null ? this.p.w().g() : null;
        if (this.u != null) {
            File file = new File(this.u);
            if (!file.exists() || file.length() <= 0) {
                str = strG;
            } else {
                String str2 = this.u;
                this.w = true;
                str = str2;
            }
        } else {
            str = strG;
        }
        t.e("wzj", "videoUrl:" + str);
        if (this.z == null) {
            return false;
        }
        boolean zA = this.z.a(str, this.p.J(), this.aC.getWidth(), this.aC.getHeight(), null, this.p.M(), j, this.L);
        if (zA && !z) {
            d.a(this.c, this.p, "fullscreen_interstitial_ad", map);
            L();
        }
        return zA;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void d(boolean z) {
        if (this.L == z || this.f1340a == null) {
            return;
        }
        this.f1340a.b();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void H() {
        if (this.f1340a != null) {
            this.f1340a.a();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        P();
        ai.a((Activity) this);
        FullRewardExpressView fullRewardExpressView = this.aB;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.i();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void d(int i) {
        switch (i) {
            case 1:
                if (!o() && !p()) {
                    a(0L, false);
                    break;
                }
                break;
            case 2:
                try {
                    if (o()) {
                        this.z.h();
                    }
                } catch (Throwable th) {
                    t.e("TTFullScreenExpressVideoActivity", "onPause throw Exception :" + th.getMessage());
                    return;
                }
                break;
            case 3:
                try {
                    if (p()) {
                        this.z.j();
                    }
                } catch (Throwable th2) {
                    t.e("TTFullScreenExpressVideoActivity", "onPause throw Exception :" + th2.getMessage());
                    return;
                }
                break;
            case 4:
                if (this.z != null) {
                    this.z.k();
                    this.z = null;
                }
                break;
            case 5:
                if (!o() && !p()) {
                    a(0L, false);
                    break;
                }
                break;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public long I() {
        return this.aD;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public int J() {
        if (this.aH) {
            return 4;
        }
        if (this.aI) {
            return 5;
        }
        if (q()) {
            return 1;
        }
        if (o()) {
            return 2;
        }
        return p() ? 3 : 3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void K() {
        F();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.core.video.b.b
    public void L() {
        super.L();
        FullRewardExpressView fullRewardExpressView = this.aB;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.g();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onRenderFail(View view, String str, int i) {
        if (this.aG == null) {
            this.aG = new Handler(Looper.getMainLooper());
        }
        t.b("TTFullScreenExpressVideoActivity", "onRenderFail、、、code:" + i);
        this.aG.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity.2
            @Override // java.lang.Runnable
            public void run() {
                TTFullScreenExpressVideoActivity.this.n();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onRenderSuccess(View view, float f, float f2) {
        if ((this.p.c() == 1 && this.p.o()) || a(this.t, false)) {
            return;
        }
        n();
        HashMap map = new HashMap();
        map.put("vbtt_skip_type", 1);
        a(this.aF, map);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Handler handler = this.aG;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        FullRewardExpressView fullRewardExpressView = this.aB;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.j();
        }
    }

    protected void a(NativeExpressView nativeExpressView, k kVar) {
        if (nativeExpressView == null || this.p == null) {
            return;
        }
        this.aE = a(kVar);
        a aVar = this.aE;
        if (aVar != null) {
            aVar.b();
            if (nativeExpressView.getContext() != null && (nativeExpressView.getContext() instanceof Activity)) {
                this.aE.a((Activity) nativeExpressView.getContext());
            }
        }
        d.a(kVar);
        EmptyView emptyViewA = a((ViewGroup) nativeExpressView);
        if (emptyViewA == null) {
            emptyViewA = new EmptyView(this.c, nativeExpressView);
            nativeExpressView.addView(emptyViewA);
        }
        a aVar2 = this.aE;
        if (aVar2 != null) {
            aVar2.a(emptyViewA);
        }
        emptyViewA.setCallback(new EmptyView.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity.3
            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(View view) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(boolean z) {
                if (TTFullScreenExpressVideoActivity.this.aE != null) {
                    if (z) {
                        if (TTFullScreenExpressVideoActivity.this.aE != null) {
                            TTFullScreenExpressVideoActivity.this.aE.b();
                        }
                    } else if (TTFullScreenExpressVideoActivity.this.aE != null) {
                        TTFullScreenExpressVideoActivity.this.aE.c();
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a() {
                if (TTFullScreenExpressVideoActivity.this.aE != null) {
                    TTFullScreenExpressVideoActivity.this.aE.a();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void b() {
                if (TTFullScreenExpressVideoActivity.this.aE != null) {
                    TTFullScreenExpressVideoActivity.this.aE.d();
                }
            }
        });
        Context context = this.c;
        String str = this.aF;
        com.bytedance.sdk.openadsdk.core.nativeexpress.c cVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.c(context, kVar, str, ah.a(str)) { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity.4
            @Override // com.bytedance.sdk.openadsdk.core.a.b, com.bytedance.sdk.openadsdk.core.a.c
            public void a(View view, int i, int i2, int i3, int i4) {
                super.a(view, i, i2, i3, i4);
                TTFullScreenExpressVideoActivity.this.a(view, i, i2, i3, i4);
            }
        };
        cVar.a(nativeExpressView);
        cVar.a(this.aE);
        if (!TextUtils.isEmpty(this.ab)) {
            HashMap map = new HashMap();
            map.put("rit_scene", this.ab);
            cVar.a(map);
        }
        this.aB.setClickListener(cVar);
        Context context2 = this.c;
        String str2 = this.aF;
        com.bytedance.sdk.openadsdk.core.nativeexpress.b bVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.b(context2, kVar, str2, ah.a(str2)) { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity.5
            @Override // com.bytedance.sdk.openadsdk.core.a.a, com.bytedance.sdk.openadsdk.core.a.b, com.bytedance.sdk.openadsdk.core.a.c
            public void a(View view, int i, int i2, int i3, int i4) {
                super.a(view, i, i2, i3, i4);
                TTFullScreenExpressVideoActivity.this.a(view, i, i2, i3, i4);
            }
        };
        bVar.a(nativeExpressView);
        bVar.a(this.aE);
        if (!TextUtils.isEmpty(this.ab)) {
            HashMap map2 = new HashMap();
            map2.put("rit_scene", this.ab);
            bVar.a(map2);
        }
        this.aB.setClickCreativeListener(bVar);
        emptyViewA.setNeedCheckingShow(false);
    }

    private a a(k kVar) {
        if (kVar.y() == 4) {
            return com.bytedance.sdk.openadsdk.downloadnew.a.a(this.c, kVar, this.aF);
        }
        return null;
    }

    private EmptyView a(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof EmptyView) {
                return (EmptyView) childAt;
            }
        }
        return null;
    }
}
