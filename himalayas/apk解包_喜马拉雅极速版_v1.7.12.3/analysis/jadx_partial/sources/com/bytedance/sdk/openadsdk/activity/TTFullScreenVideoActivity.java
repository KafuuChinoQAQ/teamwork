package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.c;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.downloadnew.a;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.t;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TTFullScreenVideoActivity extends TTBaseVideoActivity {
    private static TTFullScreenVideoAd.FullScreenVideoAdInteractionListener aC;
    private TTFullScreenVideoAd.FullScreenVideoAdInteractionListener aB;

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        H();
        if (a(bundle)) {
            G();
            c();
            I();
            a();
            r();
            v();
            if (this.p != null) {
                this.P = ah.d(this.p.M());
            }
        }
    }

    protected void G() {
        if (this.p == null) {
            finish();
            return;
        }
        if (this.p.h() == 0) {
            setContentView(ab.f(this, "tt_activity_full_video"));
        } else if (this.p.h() == 1) {
            setContentView(ab.f(this, "tt_activity_full_video_newstyle"));
        } else if (this.p.h() == 3) {
            setContentView(ab.f(this, "tt_activity_full_video_new_bar_3_style"));
        } else {
            setContentView(ab.f(this, "tt_activity_full_video"));
        }
        t.b("report-5", "getPlayBarStyle=" + this.p.h());
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        aC = this.aB;
        try {
            bundle.putString("material_meta", this.p != null ? this.p.aa().toString() : null);
            bundle.putString("multi_process_meta_md5", this.r);
            bundle.putLong("video_current", this.z == null ? this.t : this.z.m());
            bundle.putString("video_cache_url", this.u);
            bundle.putInt("orientation", this.v);
            bundle.putBoolean("is_mute", this.L);
            bundle.putString("rit_scene", this.ab);
            bundle.putBoolean("has_show_skip_btn", this.S.get());
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(final String str) {
        A().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTFullScreenVideoActivity.this.b(1).executeFullVideoCallback(TTFullScreenVideoActivity.this.r, str);
                } catch (Throwable th) {
                    t.c("TTFullScreenVideoActivity", "executeFullVideoCallback execute throw Exception : ", th);
                }
            }
        });
    }

    private void H() {
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        this.s = intent.getBooleanExtra("show_download_bar", true);
        this.u = intent.getStringExtra("video_cache_url");
        this.v = intent.getIntExtra("orientation", 2);
        this.ab = intent.getStringExtra("rit_scene");
        this.ap = intent.getBooleanExtra("is_verity_playable", false);
    }

    private boolean a(Bundle bundle) {
        if (b.b()) {
            Intent intent = getIntent();
            if (intent != null) {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                this.r = intent.getStringExtra("multi_process_meta_md5");
                if (stringExtra != null) {
                    try {
                        this.p = c.a(new JSONObject(stringExtra));
                    } catch (Exception e) {
                        t.c("TTFullScreenVideoActivity", "initData MultiGlobalInfo throws ", e);
                    }
                }
            }
            if (this.p != null && this.p.y() == 4) {
                this.A = a.a(this.c, this.p, "fullscreen_interstitial_ad");
            }
        } else {
            this.p = com.bytedance.sdk.openadsdk.core.t.a().c();
            this.aB = com.bytedance.sdk.openadsdk.core.t.a().e();
            this.A = com.bytedance.sdk.openadsdk.core.t.a().f();
            com.bytedance.sdk.openadsdk.core.t.a().g();
        }
        if (bundle != null) {
            if (this.aB == null) {
                this.aB = aC;
                aC = null;
            }
            try {
                String string = bundle.getString("material_meta");
                this.r = bundle.getString("multi_process_meta_md5");
                this.u = bundle.getString("video_cache_url");
                this.v = bundle.getInt("orientation", 2);
                this.L = bundle.getBoolean("is_mute");
                this.ab = bundle.getString("rit_scene");
                this.p = c.a(new JSONObject(string));
                this.S.set(bundle.getBoolean("has_show_skip_btn"));
                if (this.S.get()) {
                    if (this.f1340a != null) {
                        this.f1340a.setShowSkip(true);
                    }
                    K();
                }
            } catch (Throwable unused) {
            }
            if (this.A == null) {
                this.A = a.a(this.c, this.p, "rewarded_video");
            }
        }
        if (this.p == null) {
            t.e("TTFullScreenVideoActivity", "mMaterialMeta is null , no data to display ,the TTFullScreenVideoActivity finished !!");
            finish();
            return false;
        }
        this.ac = this.p.h() == 1;
        this.ad = this.p.h() == 3;
        if (this.p != null) {
            this.p.w();
        }
        return true;
    }

    private void I() {
        if (this.p == null) {
            t.e("TTFullScreenVideoActivity", "mMaterialMeta is null , no data to display ,the TTFullScreenVideoActivity finished !!");
            finish();
            return;
        }
        if (this.p.o() && this.p.c() == 1) {
            a(getApplicationContext());
        }
        this.ao = 8;
        this.P = ah.d(this.p.M());
        this.N = this.p.N();
        this.G = this.p.J();
        this.H = this.p.M();
        this.M = (int) E();
        this.I = 5;
        this.L = n.h().b(this.P);
        this.J = 2802;
        a(this.L);
        h();
        m();
        g();
        i();
        f();
        e();
        a("fullscreen_endcard");
        J();
        b("fullscreen_interstitial_ad");
        k();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity$2$AjcClosure1 */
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
            org.a.b.b.b bVar = new org.a.b.b.b("TTFullScreenVideoActivity.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity$2", "android.view.View", "arg0", "", "void"), 245);
        }

        AnonymousClass2() {
        }

        static final void onClick_aroundBody0(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            TTFullScreenVideoActivity.this.P();
            TTFullScreenVideoActivity.this.finish();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void J() {
        if (this.g != null) {
            this.g.setOnClickListener(new AnonymousClass2());
        }
        if (this.f1340a != null) {
            this.f1340a.setListener(new com.bytedance.sdk.openadsdk.component.reward.top.b() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.3
                @Override // com.bytedance.sdk.openadsdk.component.reward.top.b
                public void a(View view) {
                    HashMap map = new HashMap();
                    if (!TextUtils.isEmpty(TTFullScreenVideoActivity.this.ab)) {
                        map.put("rit_scene", TTFullScreenVideoActivity.this.ab);
                    }
                    map.put("play_type", Integer.valueOf(ah.a(TTFullScreenVideoActivity.this.z, TTFullScreenVideoActivity.this.w)));
                    TTFullScreenVideoActivity.this.a("fullscreen_interstitial_ad", "feed_break", map);
                    TTFullScreenVideoActivity.this.a("fullscreen_interstitial_ad", "skip", (Map<String, Object>) null);
                    if (b.b()) {
                        TTFullScreenVideoActivity.this.d("onSkippedVideo");
                    } else if (TTFullScreenVideoActivity.this.aB != null) {
                        TTFullScreenVideoActivity.this.aB.onSkippedVideo();
                    }
                    if (TTFullScreenVideoActivity.this.M()) {
                        TTFullScreenVideoActivity.this.B();
                    } else {
                        TTFullScreenVideoActivity.this.finish();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.component.reward.top.b
                public void b(View view) {
                    TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                    tTFullScreenVideoActivity.L = !tTFullScreenVideoActivity.L;
                    if (TTFullScreenVideoActivity.this.z != null && TTFullScreenVideoActivity.this.p != null && TTFullScreenVideoActivity.this.p.c() != 1) {
                        TTFullScreenVideoActivity.this.z.c(TTFullScreenVideoActivity.this.L);
                    } else if (TTFullScreenVideoActivity.this.p != null && TTFullScreenVideoActivity.this.p.o() && TTFullScreenVideoActivity.this.p.c() == 1) {
                        TTFullScreenVideoActivity tTFullScreenVideoActivity2 = TTFullScreenVideoActivity.this;
                        tTFullScreenVideoActivity2.c(tTFullScreenVideoActivity2.L);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.component.reward.top.b
                public void c(View view) {
                    TTFullScreenVideoActivity.this.F();
                }
            });
        }
    }

    protected boolean M() {
        return n.h().j(String.valueOf(this.P)) == 2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    public boolean a(long j, boolean z) {
        HashMap map;
        String str;
        if (this.z == null) {
            this.z = new com.bytedance.sdk.openadsdk.component.reward.b(this.c, this.l, this.p);
        }
        if (TextUtils.isEmpty(this.ab)) {
            map = null;
        } else {
            map = new HashMap();
            map.put("rit_scene", this.ab);
        }
        this.z.a(map);
        this.z.a(new com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.4
            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j2, int i) {
                TTFullScreenVideoActivity.this.O();
                if (TTFullScreenVideoActivity.this.M()) {
                    TTFullScreenVideoActivity.this.n();
                } else {
                    TTFullScreenVideoActivity.this.finish();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void b(long j2, int i) {
                if (TTFullScreenVideoActivity.this.o()) {
                    return;
                }
                if (TTFullScreenVideoActivity.this.z != null) {
                    TTFullScreenVideoActivity.this.z.l();
                }
                t.e("TTFullScreenVideoActivity", "onError、、、、、、、、");
                if (TTFullScreenVideoActivity.this.M()) {
                    TTFullScreenVideoActivity.this.n();
                } else {
                    TTFullScreenVideoActivity.this.finish();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a() {
                t.b("TTFullScreenVideoActivity", "onTimeOut、、、、、、、、");
                if (TTFullScreenVideoActivity.this.M()) {
                    TTFullScreenVideoActivity.this.n();
                } else {
                    TTFullScreenVideoActivity.this.finish();
                }
                HashMap map2 = new HashMap();
                map2.put("vbtt_skip_type", 0);
                TTFullScreenVideoActivity.this.a("fullscreen_interstitial_ad", map2);
                if (TTFullScreenVideoActivity.this.z != null) {
                    TTFullScreenVideoActivity.this.z.l();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j2, long j3) {
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                double dE = tTFullScreenVideoActivity.E();
                long j4 = j2 / 1000;
                double d = j4;
                Double.isNaN(d);
                tTFullScreenVideoActivity.M = (int) (dE - d);
                TTFullScreenVideoActivity.this.e((int) j4);
                if (TTFullScreenVideoActivity.this.M >= 0 && TTFullScreenVideoActivity.this.f1340a != null) {
                    TTFullScreenVideoActivity.this.f1340a.setShowCountDown(true);
                    TTFullScreenVideoActivity.this.f1340a.a(String.valueOf(TTFullScreenVideoActivity.this.M), (CharSequence) null);
                }
                if (TTFullScreenVideoActivity.this.M <= 0) {
                    t.b("TTFullScreenVideoActivity", "onProgressUpdate、、、、、、、、");
                    if (TTFullScreenVideoActivity.this.M()) {
                        TTFullScreenVideoActivity.this.n();
                    } else {
                        TTFullScreenVideoActivity.this.finish();
                    }
                }
                if ((TTFullScreenVideoActivity.this.W.get() || TTFullScreenVideoActivity.this.U.get()) && TTFullScreenVideoActivity.this.o()) {
                    TTFullScreenVideoActivity.this.z.h();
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
        boolean zA = this.z.a(str, this.p.J(), this.l.getWidth(), this.l.getHeight(), null, this.p.M(), j, this.L);
        if (zA && !z) {
            d.a(this.c, this.p, "fullscreen_interstitial_ad", map);
            L();
        }
        return zA;
    }

    protected void e(int i) {
        if (!n.h().b(String.valueOf(this.P))) {
            if (i >= 5) {
                if (!this.S.getAndSet(true) && this.f1340a != null) {
                    this.f1340a.setShowSkip(true);
                }
                K();
                return;
            }
            return;
        }
        if (!this.S.getAndSet(true) && this.f1340a != null) {
            this.f1340a.setShowSkip(true);
        }
        if (i <= 5) {
            d(5 - i);
            if (this.f1340a != null) {
                this.f1340a.setSkipEnable(false);
                return;
            }
            return;
        }
        K();
    }

    private void K() {
        if (this.f1340a != null) {
            this.f1340a.a((CharSequence) null, "跳过");
            this.f1340a.setSkipEnable(true);
        }
    }

    private void d(int i) {
        if (this.f1340a != null) {
            this.f1340a.a((CharSequence) null, new SpannableStringBuilder(i + "s后可跳过"));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.b
    public void a(View view, int i, int i2, int i3, int i4) {
        if (b.b()) {
            d("onAdVideoBarClick");
            return;
        }
        TTFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener = this.aB;
        if (fullScreenVideoAdInteractionListener != null) {
            fullScreenVideoAdInteractionListener.onAdVideoBarClick();
        }
    }

    public void L() {
        if (b.b()) {
            d("onAdShow");
            return;
        }
        TTFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener = this.aB;
        if (fullScreenVideoAdInteractionListener != null) {
            fullScreenVideoAdInteractionListener.onAdShow();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.b
    public void N() {
        if (b.b()) {
            d("onAdVideoBarClick");
            return;
        }
        TTFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener = this.aB;
        if (fullScreenVideoAdInteractionListener != null) {
            fullScreenVideoAdInteractionListener.onAdVideoBarClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.b
    public void f(int i) {
        if (i == 10002) {
            O();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        if (b.b()) {
            d("onAdClose");
        } else {
            TTFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener = this.aB;
            if (fullScreenVideoAdInteractionListener != null) {
                fullScreenVideoAdInteractionListener.onAdClose();
            }
        }
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.F != null) {
            for (Map.Entry<String, com.bytedance.sdk.openadsdk.downloadnew.core.a> entry : this.F.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().b();
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.F != null) {
            for (Map.Entry<String, com.bytedance.sdk.openadsdk.downloadnew.core.a> entry : this.F.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().c();
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (b.b()) {
            d("recycleRes");
        }
        if (this.aB != null) {
            this.aB = null;
        }
        if (this.F != null) {
            for (Map.Entry<String, com.bytedance.sdk.openadsdk.downloadnew.core.a> entry : this.F.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().d();
                }
            }
        }
        if (TextUtils.isEmpty(this.u)) {
            com.bytedance.sdk.openadsdk.component.reward.c.a(n.a()).b();
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        aC = null;
    }

    protected void O() {
        if (b.b()) {
            d("onVideoComplete");
            return;
        }
        TTFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener = this.aB;
        if (fullScreenVideoAdInteractionListener != null) {
            fullScreenVideoAdInteractionListener.onVideoComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        HashMap map = new HashMap();
        if (this.p != null && this.p.o() && this.p.c() == 1) {
            map.put("duration", Long.valueOf(System.currentTimeMillis() - this.ar));
        }
        d.n(this.c, this.p, "fullscreen_interstitial_ad", "click_close", map);
    }
}
