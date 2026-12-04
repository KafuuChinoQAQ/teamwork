package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.component.reward.g;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.core.q;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.w;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.host.model.ad.c;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.a.a.a;
import org.a.b.b.b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TTRewardVideoActivity extends TTBaseVideoActivity {
    private static TTRewardVideoAd.RewardAdInteractionListener aG;
    private static final a.InterfaceC0333a ajc$tjp_0 = null;
    private o aB;
    private String aC;
    private int aD;
    private String aE;
    private String aF;
    protected int aJ;
    protected int aK;
    protected TTRewardVideoAd.RewardAdInteractionListener aL;
    private AtomicBoolean aH = new AtomicBoolean(false);
    protected final AtomicBoolean aM = new AtomicBoolean(false);

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        b bVar = new b("TTRewardVideoActivity.java", TTRewardVideoActivity.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", c.TYPE_TOUTIAO_SHOW, "com.bytedance.sdk.openadsdk.core.widget.a", "", "", "", "void"), 374);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        K();
        if (a(bundle)) {
            G();
            c();
            H();
            a();
            r();
            v();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        aG = this.aL;
        try {
            bundle.putString("material_meta", this.p != null ? this.p.aa().toString() : null);
            bundle.putString("multi_process_meta_md5", this.r);
            bundle.putLong("video_current", this.z == null ? this.t : this.z.m());
            bundle.putString("video_cache_url", this.u);
            bundle.putInt("orientation", this.v);
            bundle.putBoolean("is_mute", this.L);
            bundle.putBoolean("has_show_skip_btn", this.S.get());
            bundle.putString("rit_scene", this.ab);
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    protected void d(String str) {
        a(str, false, 0, "");
    }

    protected void finalize() throws Throwable {
        super.finalize();
        aG = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, final boolean z, final int i, final String str2) {
        A().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTRewardVideoActivity.this.b(0).executeRewardVideoCallback(TTRewardVideoActivity.this.r, str, z, i, str2);
                } catch (Throwable th) {
                    t.c("TTRewardVideoActivity", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        });
    }

    protected void G() {
        if (this.p == null) {
            finish();
            return;
        }
        if (this.p.h() == 0) {
            setContentView(ab.f(this, "tt_activity_rewardvideo"));
            return;
        }
        if (this.p.h() == 1) {
            setContentView(ab.f(this, "tt_activity_reward_video_newstyle"));
        } else if (this.p.h() == 3) {
            setContentView(ab.f(this, "tt_activity_rewardvideo_new_bar_3_style"));
        } else {
            setContentView(ab.f(this, "tt_activity_rewardvideo"));
        }
    }

    private boolean a(Bundle bundle) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            Intent intent = getIntent();
            if (intent != null) {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                this.r = intent.getStringExtra("multi_process_meta_md5");
                if (stringExtra != null) {
                    try {
                        this.p = com.bytedance.sdk.openadsdk.core.c.a(new JSONObject(stringExtra));
                    } catch (Exception e) {
                        t.c("TTRewardVideoActivity", "TTRewardVideoActivity MultiGlobalInfo throw ", e);
                    }
                }
            }
            if (this.p != null && this.p.y() == 4) {
                this.A = com.bytedance.sdk.openadsdk.downloadnew.a.a(this.c, this.p, "rewarded_video");
            }
        } else {
            this.p = com.bytedance.sdk.openadsdk.core.t.a().c();
            this.aL = com.bytedance.sdk.openadsdk.core.t.a().d();
            this.A = com.bytedance.sdk.openadsdk.core.t.a().f();
            com.bytedance.sdk.openadsdk.core.t.a().g();
        }
        if (bundle != null) {
            if (this.aL == null) {
                this.aL = aG;
                aG = null;
            }
            try {
                String string = bundle.getString("material_meta");
                this.r = bundle.getString("multi_process_meta_md5");
                this.u = bundle.getString("video_cache_url");
                this.v = bundle.getInt("orientation", 2);
                this.L = bundle.getBoolean("is_mute");
                this.ab = bundle.getString("rit_scene");
                this.p = com.bytedance.sdk.openadsdk.core.c.a(new JSONObject(string));
                this.S.set(bundle.getBoolean("has_show_skip_btn"));
                if (this.S.get() && this.f1340a != null) {
                    this.f1340a.setShowSkip(true);
                    this.f1340a.a((CharSequence) null, "跳过");
                    this.f1340a.setSkipEnable(true);
                }
            } catch (Throwable unused) {
            }
            if (this.A == null) {
                this.A = com.bytedance.sdk.openadsdk.downloadnew.a.a(this.c, this.p, "rewarded_video");
            }
        }
        if (this.p == null) {
            t.e("TTRewardVideoActivity", "mMaterialMeta is null , no data to display ,the TTRewardVideoActivity finished !!");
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

    private void H() {
        this.aB = n.f();
        if (this.p == null) {
            t.e("TTRewardVideoActivity", "mMaterialMeta is null , no data to display ,the TTRewardVideoActivity finished !!");
            finish();
            return;
        }
        if (this.p.o() && this.p.c() == 1) {
            a(getApplicationContext());
        }
        this.ao = 7;
        this.P = ah.d(this.p.M());
        this.L = n.h().b(this.P);
        this.N = this.p.N();
        this.G = this.p.J();
        this.H = this.p.M();
        this.M = (int) E();
        this.I = 7;
        this.J = 2802;
        a(this.L);
        b();
        h();
        m();
        g();
        e();
        i();
        f();
        a("reward_endcard");
        I();
        b("rewarded_video");
        k();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity$2$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass2.onClick_aroundBody0((AnonymousClass2) objArr2[0], (View) objArr2[1], (a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            b bVar = new b("TTRewardVideoActivity.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity$2", "android.view.View", "arg0", "", "void"), 269);
        }

        AnonymousClass2() {
        }

        static final void onClick_aroundBody0(AnonymousClass2 anonymousClass2, View view, a aVar) {
            TTRewardVideoActivity.this.Q();
            if (TTRewardVideoActivity.this.p != null && TTRewardVideoActivity.this.p.o() && TTRewardVideoActivity.this.p.c() == 1) {
                TTRewardVideoActivity.this.d(true);
            } else {
                TTRewardVideoActivity.this.finish();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            a aVarA = b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void I() {
        if (this.g != null) {
            this.g.setOnClickListener(new AnonymousClass2());
        }
        if (this.f1340a != null) {
            this.f1340a.setListener(new com.bytedance.sdk.openadsdk.component.reward.top.b() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.3
                @Override // com.bytedance.sdk.openadsdk.component.reward.top.b
                public void a(View view) {
                    TTRewardVideoActivity.this.d(false);
                }

                @Override // com.bytedance.sdk.openadsdk.component.reward.top.b
                public void b(View view) {
                    TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                    tTRewardVideoActivity.L = !tTRewardVideoActivity.L;
                    if (TTRewardVideoActivity.this.z != null && TTRewardVideoActivity.this.p != null && TTRewardVideoActivity.this.p.c() != 1) {
                        TTRewardVideoActivity.this.z.c(TTRewardVideoActivity.this.L);
                    } else if (TTRewardVideoActivity.this.p != null && TTRewardVideoActivity.this.p.o() && TTRewardVideoActivity.this.p.c() == 1) {
                        TTRewardVideoActivity tTRewardVideoActivity2 = TTRewardVideoActivity.this;
                        tTRewardVideoActivity2.c(tTRewardVideoActivity2.L);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.component.reward.top.b
                public void c(View view) {
                    TTRewardVideoActivity.this.F();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(final boolean z) {
        if (!n.h().d(String.valueOf(this.P))) {
            if (z) {
                finish();
                return;
            } else {
                J();
                return;
            }
        }
        if (this.aH.get()) {
            if (z) {
                finish();
                return;
            } else {
                J();
                return;
            }
        }
        this.W.set(true);
        if (this.z != null) {
            this.z.h();
        }
        if (z) {
            y();
        }
        this.X = new com.bytedance.sdk.openadsdk.core.widget.a(this);
        if (z) {
            this.X.a("试玩后才可领取奖励").b("继续试玩").c("放弃奖励");
        } else {
            this.X.a("观看完整视频才能获得奖励").b("继续观看").c("放弃奖励");
        }
        com.bytedance.sdk.openadsdk.core.widget.a aVarA = this.X.a(new com.bytedance.sdk.openadsdk.core.widget.a.InterfaceC0067a() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.4
            @Override // com.bytedance.sdk.openadsdk.core.widget.a.InterfaceC0067a
            public void a() {
                if (TTRewardVideoActivity.this.z != null) {
                    TTRewardVideoActivity.this.z.j();
                }
                if (z) {
                    TTRewardVideoActivity.this.z();
                }
                TTRewardVideoActivity.this.X.dismiss();
                TTRewardVideoActivity.this.W.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.a.InterfaceC0067a
            public void b() {
                TTRewardVideoActivity.this.X.dismiss();
                TTRewardVideoActivity.this.W.set(false);
                if (!z) {
                    TTRewardVideoActivity.this.J();
                } else {
                    TTRewardVideoActivity.this.finish();
                }
            }
        });
        a aVarA2 = b.a(ajc$tjp_0, this, aVarA);
        try {
            aVarA.show();
        } finally {
            PluginAgent.aspectOf().afterDialogShow(aVarA2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        if (this.z != null) {
            this.z.l();
        }
        a("rewarded_video", "skip", (Map<String, Object>) null);
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(this.ab)) {
            map.put("rit_scene", this.ab);
        }
        map.put("play_type", Integer.valueOf(ah.a(this.z, this.w)));
        a("rewarded_video", "feed_break", map);
        B();
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            d("onSkippedVideo");
            return;
        }
        TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.aL;
        if (rewardAdInteractionListener != null) {
            rewardAdInteractionListener.onSkippedVideo();
        }
    }

    private void K() {
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        this.aC = intent.getStringExtra("reward_name");
        this.aD = intent.getIntExtra("reward_amount", 0);
        this.aE = intent.getStringExtra("media_extra");
        this.aF = intent.getStringExtra("user_id");
        this.s = intent.getBooleanExtra("show_download_bar", true);
        this.u = intent.getStringExtra("video_cache_url");
        this.v = intent.getIntExtra("orientation", 2);
        this.ab = intent.getStringExtra("rit_scene");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    public boolean a(long j, boolean z) {
        HashMap map;
        String str;
        if (this.z == null) {
            this.z = new com.bytedance.sdk.openadsdk.component.reward.f(this.c, this.l, this.p);
        }
        if (TextUtils.isEmpty(this.ab)) {
            map = null;
        } else {
            map = new HashMap();
            map.put("rit_scene", this.ab);
        }
        this.z.a(map);
        this.z.a(new com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.5
            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j2, int i) {
                TTRewardVideoActivity.this.O();
                TTRewardVideoActivity.this.n();
                TTRewardVideoActivity.this.aK = (int) (System.currentTimeMillis() / 1000);
                TTRewardVideoActivity.this.M();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void b(long j2, int i) {
                if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                    TTRewardVideoActivity.this.d("onVideoError");
                } else if (TTRewardVideoActivity.this.aL != null) {
                    TTRewardVideoActivity.this.aL.onVideoError();
                }
                if (TTRewardVideoActivity.this.o()) {
                    return;
                }
                if (TTRewardVideoActivity.this.z != null) {
                    TTRewardVideoActivity.this.z.l();
                }
                TTRewardVideoActivity.this.n();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a() {
                TTRewardVideoActivity.this.n();
                HashMap map2 = new HashMap();
                map2.put("vbtt_skip_type", 0);
                TTRewardVideoActivity.this.a("rewarded_video", map2);
                if (TTRewardVideoActivity.this.z != null) {
                    TTRewardVideoActivity.this.z.l();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j2, long j3) {
                int i = n.h().r(String.valueOf(TTRewardVideoActivity.this.P)).g;
                if (j3 > 0 && (100 * j2) / Float.valueOf(j3).floatValue() >= i) {
                    TTRewardVideoActivity.this.M();
                }
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                double dE = tTRewardVideoActivity.E();
                long j4 = j2 / 1000;
                double d = j4;
                Double.isNaN(d);
                tTRewardVideoActivity.M = (int) (dE - d);
                if (TTRewardVideoActivity.this.M >= 0 && TTRewardVideoActivity.this.f1340a != null) {
                    TTRewardVideoActivity.this.f1340a.setShowCountDown(true);
                    TTRewardVideoActivity.this.f1340a.a(String.valueOf(TTRewardVideoActivity.this.M), (CharSequence) null);
                }
                int i2 = (int) j4;
                boolean z2 = false;
                if (TTRewardVideoActivity.this.O != -1 && i2 == TTRewardVideoActivity.this.O && !TTRewardVideoActivity.this.aM.get()) {
                    TTRewardVideoActivity.this.f1341b.setVisibility(0);
                    TTRewardVideoActivity.this.aM.set(true);
                    TTRewardVideoActivity.this.l();
                }
                int iG = n.h().g(String.valueOf(TTRewardVideoActivity.this.P));
                if (iG != -1 && iG >= 0) {
                    z2 = true;
                }
                if (z2 && i2 >= iG) {
                    if (!TTRewardVideoActivity.this.S.getAndSet(true) && TTRewardVideoActivity.this.f1340a != null) {
                        TTRewardVideoActivity.this.f1340a.setShowSkip(true);
                    }
                    if (TTRewardVideoActivity.this.f1340a != null) {
                        TTRewardVideoActivity.this.f1340a.a((CharSequence) null, "跳过");
                        TTRewardVideoActivity.this.f1340a.setSkipEnable(true);
                    }
                }
                if (TTRewardVideoActivity.this.M <= 0) {
                    TTRewardVideoActivity.this.n();
                }
                if ((TTRewardVideoActivity.this.W.get() || TTRewardVideoActivity.this.U.get()) && TTRewardVideoActivity.this.o()) {
                    TTRewardVideoActivity.this.z.h();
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
            d.a(this.c, this.p, "rewarded_video", map);
            L();
            this.aJ = (int) (System.currentTimeMillis() / 1000);
        }
        return zA;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.b
    public void a(View view, int i, int i2, int i3, int i4) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            d("onAdVideoBarClick");
            return;
        }
        TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.aL;
        if (rewardAdInteractionListener != null) {
            rewardAdInteractionListener.onAdVideoBarClick();
        }
    }

    public void L() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            d("onAdShow");
            return;
        }
        TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.aL;
        if (rewardAdInteractionListener != null) {
            rewardAdInteractionListener.onAdShow();
        }
    }

    protected void M() {
        if (this.aH.get()) {
            return;
        }
        this.aH.set(true);
        if (n.h().n(String.valueOf(this.P))) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                a("onRewardVerify", true, this.aD, this.aC);
                return;
            }
            TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.aL;
            if (rewardAdInteractionListener != null) {
                rewardAdInteractionListener.onRewardVerify(true, this.aD, this.aC);
                return;
            }
            return;
        }
        this.aB.a(P(), new o.c() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.6
            @Override // com.bytedance.sdk.openadsdk.core.o.c
            public void a(int i, String str) {
                if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                    TTRewardVideoActivity.this.a("onRewardVerify", false, 0, "");
                } else if (TTRewardVideoActivity.this.aL != null) {
                    TTRewardVideoActivity.this.aL.onRewardVerify(false, 0, "");
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.c
            public void a(p.c cVar) {
                int iA = cVar.c.a();
                String strB = cVar.c.b();
                if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                    TTRewardVideoActivity.this.a("onRewardVerify", cVar.f1815b, iA, strB);
                } else if (TTRewardVideoActivity.this.aL != null) {
                    TTRewardVideoActivity.this.aL.onRewardVerify(cVar.f1815b, iA, strB);
                }
            }
        });
    }

    private JSONObject P() {
        JSONObject jSONObject = new JSONObject();
        float f = com.bytedance.sdk.openadsdk.utils.d.a(this.c) == null ? 0.0f : com.bytedance.sdk.openadsdk.utils.d.a(this.c).f2310a;
        float f2 = com.bytedance.sdk.openadsdk.utils.d.a(this.c) != null ? com.bytedance.sdk.openadsdk.utils.d.a(this.c).f2311b : 0.0f;
        int iR = this.z != null ? (int) this.z.r() : 0;
        try {
            jSONObject.put("oversea_version_type", 0);
            jSONObject.put("reward_name", this.aC);
            jSONObject.put("reward_amount", this.aD);
            jSONObject.put("network", w.c(this.c));
            jSONObject.put("latitude", f);
            jSONObject.put("longitude", f2);
            jSONObject.put("sdk_version", "2.8.0.2");
            jSONObject.put("user_agent", q.f1816a);
            jSONObject.put("extra", new JSONObject(this.H));
            jSONObject.put("media_extra", this.aE);
            jSONObject.put("video_duration", E());
            jSONObject.put("play_start_ts", this.aJ);
            jSONObject.put("play_end_ts", this.aK);
            jSONObject.put("duration", iR);
            jSONObject.put("user_id", this.aF);
            jSONObject.put("trans_id", UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, ""));
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.b
    public void N() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            d("onAdVideoBarClick");
            return;
        }
        TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.aL;
        if (rewardAdInteractionListener != null) {
            rewardAdInteractionListener.onAdVideoBarClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.b
    public void f(int i) {
        if (i == 10000) {
            M();
        } else if (i == 10001) {
            O();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            d("onAdClose");
        } else {
            TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.aL;
            if (rewardAdInteractionListener != null) {
                rewardAdInteractionListener.onAdClose();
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
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            d("recycleRes");
        }
        if (this.aL != null) {
            this.aL = null;
        }
        if (this.F != null) {
            for (Map.Entry<String, com.bytedance.sdk.openadsdk.downloadnew.core.a> entry : this.F.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().d();
                }
            }
        }
        if (TextUtils.isEmpty(this.u)) {
            g.a(n.a()).a();
        }
    }

    protected void O() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            d("onVideoComplete");
            return;
        }
        TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.aL;
        if (rewardAdInteractionListener != null) {
            rewardAdInteractionListener.onVideoComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        HashMap map = new HashMap();
        if (this.p != null && this.p.c() == 1 && this.p.o()) {
            map.put("duration", Long.valueOf(System.currentTimeMillis() - this.ar));
        }
        d.n(this.c, this.p, "rewarded_video", "click_close", null);
    }
}
