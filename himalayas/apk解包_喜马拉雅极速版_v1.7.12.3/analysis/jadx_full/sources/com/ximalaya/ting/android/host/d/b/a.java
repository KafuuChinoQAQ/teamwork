package com.ximalaya.ting.android.host.d.b;

import android.animation.Animator;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.airbnb.lottie.LottieAnimationView;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.b.i;
import com.ximalaya.ting.android.host.c.j;
import com.ximalaya.ting.android.host.c.l;
import com.ximalaya.ting.android.host.c.n;
import com.ximalaya.ting.android.host.c.p;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.host.model.earn.FulliCoinRewardReqModel;
import com.ximalaya.ting.android.host.model.earn.JssdkFulliBallAwardModel;
import com.ximalaya.ting.android.host.model.earn.m;
import com.ximalaya.ting.android.host.util.c.d;
import com.ximalaya.ting.android.host.util.e;
import com.ximalaya.ting.android.host.view.AdsorbView;
import com.ximalaya.ting.android.host.view.bar.RoundProgressBar;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.opensdk.player.service.c;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.g;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class a implements i, com.ximalaya.ting.android.host.c.a.a, c {
    private MainActivity bUZ;
    private AdsorbView bVa;
    private ViewGroup bVb;
    private ViewGroup bVc;
    private RoundProgressBar bVd;
    private TextView bVe;
    private TextSwitcher bVf;
    private ImageView bVg;
    private LottieAnimationView bVh;
    private ImageView bVi;
    private e bVl;
    private SimpleDateFormat bVm;
    private int FL = 0;
    private int bVj = 0;
    private boolean bVk = false;
    private boolean bVn = true;
    private long bUD = -1;
    private boolean bTD = false;
    private boolean bVo = false;
    private long bVp = 0;
    private long bVq = 0;
    private long bVr = 0;
    private int bVs = 0;
    private String bVt = "";

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kl() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Km() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kn() {
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void a(LoginInfoModelNew loginInfoModelNew, LoginInfoModelNew loginInfoModelNew2) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void a(PlayableModel playableModel, PlayableModel playableModel2) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public boolean a(XmPlayerException xmPlayerException) {
        return false;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void jp(int i) {
    }

    public void onStop() {
    }

    public a(MainActivity mainActivity) {
        this.bUZ = mainActivity;
    }

    public void onCreate() {
        LH();
        com.ximalaya.ting.android.opensdk.player.a.eS(this.bUZ).b(this);
        l.Ri().a(this);
        com.ximalaya.ting.android.host.manager.a.c.SH().a(this);
    }

    public void onResume() {
        this.bVk = this.bVa.getVisibility() == 0;
        if (this.bVc.getVisibility() == 0) {
            new g.j().nl(12093).mO("dialogView").bj("dialogTitle", "红包待领取").ath();
        }
        Se();
        if (this.bVk) {
            dT(false);
            new g.j().nl(12037).mO("dialogView").bj("dialogTitle", "收听赚钱").ath();
        }
    }

    public void onPause() {
        this.bVk = false;
        this.bVh.ro();
        this.bVh.setVisibility(8);
        this.bVg.setVisibility(0);
    }

    public void onDestroy() {
        com.ximalaya.ting.android.opensdk.player.a.eS(this.bUZ).c(this);
        l.Ri().b(this);
        com.ximalaya.ting.android.host.manager.a.c.SH().b(this);
        RZ();
    }

    public <T extends View> T findViewById(int i) {
        return (T) this.bUZ.findViewById(i);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kh() {
        RX();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Ki() {
        dS(true);
        this.bUD = 0L;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kj() {
        dS(true);
        this.bUD = 0L;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kk() {
        dS(true);
        this.bUD = 0L;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void bK(int i, int i2) {
        dS(false);
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void a(LoginInfoModelNew loginInfoModelNew) {
        l.Ri().Rr();
        dU(true);
        l.Ri().Rl();
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void b(LoginInfoModelNew loginInfoModelNew) {
        l.Ri().Rr();
        dU(false);
        com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.d.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                l.Ri().Rl();
            }
        }, 800L);
    }

    private void LH() {
        this.bVa = (AdsorbView) findViewById(com.ximalaya.ting.android.host.a.e.host_main_global_float_coin);
        this.bVb = (ViewGroup) findViewById(com.ximalaya.ting.android.host.a.e.host_layout_global_float_coin);
        this.bVc = (ViewGroup) findViewById(com.ximalaya.ting.android.host.a.e.host_layout_no_login_21yuan_guide);
        this.bVd = (RoundProgressBar) findViewById(com.ximalaya.ting.android.host.a.e.main_earn_coin_progressbar);
        this.bVe = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.main_global_float_count_time);
        this.bVg = (ImageView) findViewById(com.ximalaya.ting.android.host.a.e.main_global_float_coin_image);
        this.bVh = (LottieAnimationView) findViewById(com.ximalaya.ting.android.host.a.e.main_global_float_coin_image_lottie);
        this.bVf = (TextSwitcher) findViewById(com.ximalaya.ting.android.host.a.e.main_global_float_coin_number);
        this.bVf.setFactory(Sb());
        this.bVf.setOutAnimation(Sd());
        this.bVf.setInAnimation(Sc());
        this.bVi = (ImageView) findViewById(com.ximalaya.ting.android.host.a.e.main_iv_global_float_text_icon);
        this.bVd.setMax(60000);
        this.bVd.setProgress(this.FL);
        this.bVa.setVisibility(8);
        this.bVc.setVisibility(8);
        this.bVb.setVisibility(8);
        this.bVa.setOnClickListener(new AnonymousClass2());
        this.bVa.a(new AdsorbView.a() { // from class: com.ximalaya.ting.android.host.d.b.a.3
            @Override // com.ximalaya.ting.android.host.view.AdsorbView.a
            public void dV(boolean z) {
                if (a.this.bVb.getVisibility() == 0) {
                    com.ximalaya.ting.android.host.d.a.a.a(a.this.bVa, z);
                }
            }
        });
        this.bVh.a(new Animator.AnimatorListener() { // from class: com.ximalaya.ting.android.host.d.b.a.4
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                a.this.bVh.setVisibility(0);
                a.this.bVg.setVisibility(4);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                a.this.bVh.setVisibility(8);
                a.this.bVg.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                a.this.bVh.setVisibility(8);
                a.this.bVg.setVisibility(0);
            }
        });
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.d.b.a$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("GlobalFloatView.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.mainactivity.view.GlobalFloatView$2", "android.view.View", "v", "", "void"), 339);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (q.KC().cV(view)) {
                if (a.this.bVc.getVisibility() == 0) {
                    new g.j().nl(12094).mO("dialogClick").bj("dialogTitle", "红包待领取").ath();
                    if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    com.ximalaya.ting.android.host.manager.login.b.f(bundle, "登录领取现金红包");
                    com.ximalaya.ting.android.host.manager.a.c.a(a.this.bUZ, 0, bundle);
                    return;
                }
                new g.j().nl(12038).mO("dialogClick").bj("dialogTitle", "收听赚钱").ath();
                if (a.this.bVj > 0) {
                    if (a.this.bVn) {
                        a.this.bUZ.fW("正在领取...");
                        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
                            com.ximalaya.ting.android.host.manager.a.c.dd(a.this.bUZ);
                            return;
                        } else {
                            a.this.RY();
                            a.this.Sf();
                            return;
                        }
                    }
                    com.ximalaya.ting.android.framework.g.g.fz("倒计时结束可领取，快去收听赚金币吧～");
                    return;
                }
                if (a.this.bVn) {
                    a.this.df(view);
                } else {
                    com.ximalaya.ting.android.framework.g.g.fz("倒计时结束可领取，快去收听赚金币吧～");
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void RX() {
        if (!l.Ri().Rn()) {
            this.bUD = 0L;
        } else {
            this.bUD = SystemClock.elapsedRealtime();
        }
    }

    private void dS(boolean z) {
        if (!l.Ri().Rn()) {
            this.bUD = 0L;
            return;
        }
        if (this.bUD <= 0) {
            RX();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (aG(jElapsedRealtime)) {
            return;
        }
        long j = jElapsedRealtime - this.bUD;
        if (!z || j >= 1000) {
            RX();
            this.FL = (int) (((long) this.FL) + j);
            int i = this.FL;
            if (i >= 60000) {
                this.FL = i - 60000;
                final int iRq = l.Ri().Rq();
                if (this.bVk) {
                    this.bVh.setVisibility(0);
                    this.bVg.setVisibility(4);
                    this.bVh.setProgress(0.0f);
                    this.bVh.setRepeatCount(0);
                    this.bVh.rl();
                    com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.d.b.a.5
                        @Override // java.lang.Runnable
                        public void run() {
                            a.this.bVj += iRq;
                            if (a.this.bUZ == null || a.this.bUZ.isFinishing()) {
                                return;
                            }
                            a.this.dT(true);
                        }
                    }, 1000L);
                } else {
                    this.bVj += iRq;
                }
            }
            if (this.bVk) {
                dT(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dT(boolean z) {
        if (this.bVk && this.bVa.getVisibility() == 0 && this.bVb.getVisibility() == 0) {
            if (this.FL != this.bVd.getProgress()) {
                this.bVd.setProgress(this.FL);
            }
            if (this.bVj <= 0) {
                if (this.bVf.getVisibility() != 8) {
                    this.bVf.setVisibility(8);
                }
                this.bVt = "";
                this.bVf.setCurrentText("");
                if (this.bVn) {
                    if (this.bVi.getVisibility() != 0) {
                        this.bVi.setVisibility(0);
                    }
                    this.bVe.setText("收听赚钱");
                }
                if (this.bVs != com.ximalaya.ting.android.host.a.d.host_icon_coin_float_not_get) {
                    this.bVg.setImageResource(com.ximalaya.ting.android.host.a.d.host_icon_coin_float_not_get);
                    this.bVs = com.ximalaya.ting.android.host.a.d.host_icon_coin_float_not_get;
                    return;
                }
                return;
            }
            if (this.bVf.getVisibility() != 0) {
                this.bVf.setVisibility(0);
            }
            String str = "+" + this.bVj;
            if (z && !TextUtils.isEmpty(this.bVt) && !this.bVt.equals(str)) {
                this.bVf.setText(str);
            } else {
                this.bVf.setCurrentText(str);
            }
            this.bVt = str;
            if (this.bVn) {
                if (this.bVi.getVisibility() != 0) {
                    this.bVi.setVisibility(0);
                }
                this.bVe.setText("立即领取");
            }
            if (this.bVs != com.ximalaya.ting.android.host.a.d.host_icon_coin_float_can_get) {
                this.bVg.setImageResource(com.ximalaya.ting.android.host.a.d.host_icon_coin_float_can_get);
                this.bVs = com.ximalaya.ting.android.host.a.d.host_icon_coin_float_can_get;
            }
        }
    }

    private void dU(boolean z) {
        RZ();
        this.bVn = true;
        this.bUD = -1L;
        if (z) {
            this.FL = 0;
        }
        this.bVd.setProgress(this.FL);
        this.bVj = 0;
        this.bVt = "";
        this.bVf.setCurrentText("");
        this.bVf.setVisibility(8);
        this.bVe.setText("收听赚钱");
        this.bVi.setVisibility(0);
        this.bVg.setImageResource(com.ximalaya.ting.android.host.a.d.host_icon_coin_float_not_get);
        this.bVc.setVisibility(8);
        this.bVb.setVisibility(8);
        this.bVa.setVisibility(8);
        this.bVh.ro();
        this.bVh.setVisibility(8);
        this.bVg.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void RY() {
        if (!com.ximalaya.ting.android.host.util.c.c.eB(this.bUZ)) {
            com.ximalaya.ting.android.framework.g.g.fz("目前网络差，请稍后操作～");
        } else {
            if (this.bTD) {
                return;
            }
            this.bTD = true;
            l lVarRi = l.Ri();
            this.bUZ.fW("正在加载...");
            lVarRi.d(new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.a>() { // from class: com.ximalaya.ting.android.host.d.b.a.6
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(final com.ximalaya.ting.android.host.model.earn.a aVar) {
                    if (aVar == null || aVar.balls == null || aVar.balls.size() == 0) {
                        a.this.bTD = false;
                        a.this.bUZ.MG();
                        com.ximalaya.ting.android.framework.g.g.fz("当前暂无金币可领");
                        if (aVar != null) {
                            a.this.a(aVar.queryGoldIcon);
                            return;
                        }
                        return;
                    }
                    com.ximalaya.ting.android.host.model.earn.b bVar = aVar.balls.get(0);
                    if (bVar == null) {
                        a.this.bTD = false;
                        a.this.bUZ.MG();
                        return;
                    }
                    FulliCoinRewardReqModel fulliCoinRewardReqModel = new FulliCoinRewardReqModel();
                    fulliCoinRewardReqModel.ballType = 1;
                    JssdkFulliBallAwardModel jssdkFulliBallAwardModel = new JssdkFulliBallAwardModel();
                    jssdkFulliBallAwardModel.key = bVar.key;
                    jssdkFulliBallAwardModel.value = bVar.value;
                    fulliCoinRewardReqModel.ballAward = jssdkFulliBallAwardModel;
                    n.Ry().c(fulliCoinRewardReqModel, new com.ximalaya.ting.android.host.c.a.c() { // from class: com.ximalaya.ting.android.host.d.b.a.6.1
                        @Override // com.ximalaya.ting.android.host.c.a.c
                        public void a(int i, com.ximalaya.ting.android.host.model.earn.n nVar) {
                            a.this.bTD = false;
                            a.this.bUZ.MG();
                            if (i != 1 || nVar == null || nVar.queryGoldIcon == null) {
                                a.this.bVj = 0;
                                a.this.dT(false);
                                int iRp = l.Ri().Rp();
                                if (iRp > 0) {
                                    a.this.aF(iRp);
                                } else {
                                    a.this.RZ();
                                    a.this.dT(false);
                                }
                                a.this.ds(a.this.bVo);
                                return;
                            }
                            a.this.a(aVar.queryGoldIcon);
                        }

                        @Override // com.ximalaya.ting.android.host.c.a.c
                        public void a(int i, String str, com.ximalaya.ting.android.host.model.earn.n nVar) {
                            a.this.bTD = false;
                            a.this.bUZ.MG();
                            a.this.ds(a.this.bVo);
                            a.this.dT(false);
                        }
                    });
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    a.this.bTD = false;
                    a.this.bUZ.MG();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(m mVar) {
        this.FL = 0;
        this.bVj = 0;
        dT(false);
        if (mVar == null) {
            ds(this.bVo);
            return;
        }
        if (mVar.needSeconds > 0) {
            aF((mVar.needSeconds * 1000) + 2000);
        } else {
            RZ();
        }
        ds(this.bVo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aF(long j) {
        RZ();
        if (this.bVl == null) {
            this.bVl = new e(0L, 1000L) { // from class: com.ximalaya.ting.android.host.d.b.a.7
                @Override // com.ximalaya.ting.android.host.util.e
                public void onTick(long j2) {
                    if (a.this.bVe != null && a.this.bVk) {
                        if (a.this.bVm == null) {
                            a.this.bVm = new SimpleDateFormat("mm:ss", Locale.getDefault());
                        }
                        try {
                            a.this.bVe.setText(a.this.bVm.format(Long.valueOf(j2)));
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }

                @Override // com.ximalaya.ting.android.host.util.e
                public void onFinish() {
                    a.this.bVn = true;
                    a.this.dT(false);
                }
            };
        }
        this.bVl.aR(j);
        this.bVn = false;
        this.bVi.setVisibility(8);
        this.bVl.Zm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void RZ() {
        this.bVn = true;
        e eVar = this.bVl;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    public void ds(boolean z) {
        if (this.bVa == null) {
            return;
        }
        this.bVo = z;
        l lVarRi = l.Ri();
        if (lVarRi.Ro() && this.bUZ.Mk() != 0) {
            z = false;
        }
        if (z && lVarRi.Ro()) {
            if (this.bVa.getVisibility() != 0) {
                this.bVa.setVisibility(0);
            }
            if (this.bVc.getVisibility() != 0) {
                this.bVc.setVisibility(0);
                new g.j().nl(12093).mO("dialogView").bj("dialogTitle", "红包待领取").ath();
            }
            if (this.bVb.getVisibility() != 8) {
                this.bVb.setVisibility(8);
            }
        } else if (z && lVarRi.Rn()) {
            if (this.bVa.getVisibility() != 0) {
                this.bVa.setVisibility(0);
            }
            if (this.bVc.getVisibility() != 8) {
                this.bVc.setVisibility(8);
            }
            if (this.bVb.getVisibility() != 0) {
                this.bVb.setVisibility(0);
                new g.j().nl(12037).mO("dialogView").bj("dialogTitle", "收听赚钱").ath();
            }
        } else {
            if (this.bVa.getVisibility() != 8) {
                this.bVa.setVisibility(8);
            }
            if (this.bVc.getVisibility() != 8) {
                this.bVc.setVisibility(8);
            }
            if (this.bVb.getVisibility() != 8) {
                this.bVb.setVisibility(8);
            }
        }
        lVarRi.dO(this.bVa.getVisibility() == 0);
        this.bVk = this.bVa.getVisibility() == 0;
    }

    @Override // com.ximalaya.ting.android.host.c.a.a
    public void b(com.ximalaya.ting.android.host.model.earn.a aVar) {
        com.ximalaya.ting.android.host.model.earn.b bVar;
        com.ximalaya.ting.android.host.c.e.log("全局入口=onInitSuccess=");
        l lVarRi = l.Ri();
        ds(this.bVo);
        if (!lVarRi.Ro() && lVarRi.Rn()) {
            com.ximalaya.ting.android.host.d.a.a.a(this.bVa);
            this.FL = (p.RD().cV(this.bUZ) % 60) * 1000;
            this.bVj = 0;
            if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
                this.bVj = lVarRi.Rq() * (p.RD().cV(this.bUZ) / 60);
            } else if (aVar != null) {
                if (aVar.needSeconds > 0) {
                    aF((aVar.needSeconds * 1000) + 2000);
                }
                List<com.ximalaya.ting.android.host.model.earn.b> list = aVar.balls;
                if (list != null && list.size() > 0 && (bVar = list.get(0)) != null && bVar.value > 0) {
                    this.bVj = bVar.value;
                }
            }
            dT(false);
            Sf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void df(View view) {
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(this.bUZ);
        if (!aVarES.isConnected()) {
            Sa();
        } else if (aVarES.alo().isEmpty()) {
            Sa();
        } else {
            this.bUZ.p(view, 1, 4);
            d.dD(this.bUZ);
        }
    }

    private void Sa() {
        String string = com.ximalaya.ting.android.configurecenter.d.Hu().getString("ximalaya_lite", "emptyPlayerV2", "uting://open?msg_type=38&type=cluster&clusterId=278");
        com.ximalaya.ting.android.host.c.e.log("肚脐眼点击==" + string);
        try {
            com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().b(this.bUZ, Uri.parse(string));
        } catch (Exception e) {
            com.ximalaya.ting.android.framework.g.g.eQ("暂无播放内容");
            e.printStackTrace();
        }
    }

    private ViewSwitcher.ViewFactory Sb() {
        return new ViewSwitcher.ViewFactory() { // from class: com.ximalaya.ting.android.host.d.b.a.8
            @Override // android.widget.ViewSwitcher.ViewFactory
            public View makeView() {
                TextView textView = new TextView(a.this.bUZ);
                textView.setTextSize(1, 10.0f);
                textView.setGravity(17);
                textView.setTextColor(Color.parseColor("#ffffff"));
                return textView;
            }
        };
    }

    private TranslateAnimation Sc() {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 2, 0.0f);
        translateAnimation.setDuration(300L);
        return translateAnimation;
    }

    private TranslateAnimation Sd() {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 2, -1.0f);
        translateAnimation.setDuration(300L);
        return translateAnimation;
    }

    public boolean Se() {
        return aG(SystemClock.elapsedRealtime());
    }

    public boolean aG(long j) {
        if (this.bVp <= 0 || this.bVr <= 0 || this.bVq <= 0) {
            return false;
        }
        if (!l.Ri().Rn()) {
            this.bVp = 0L;
            this.bVr = 0L;
            this.bVq = 0L;
            return false;
        }
        if ((this.bVp + (j - this.bVq)) - this.bVr < 1000) {
            return false;
        }
        this.FL = 0;
        this.bVj = 0;
        dT(false);
        Sf();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sf() {
        this.bVp = 0L;
        this.bVr = 0L;
        this.bVq = 0L;
        Calendar calendar = Calendar.getInstance();
        long jCR = j.Re().cR(this.bUZ);
        calendar.setTimeInMillis(jCR);
        int i = calendar.get(6);
        int i2 = calendar.get(2) + 1;
        int i3 = calendar.get(5);
        if (i2 == 12 && i3 == 31) {
            calendar.set(1, calendar.get(1) + 1);
            calendar.set(6, 1);
        } else {
            calendar.set(6, i + 1);
        }
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        this.bVr = calendar.getTimeInMillis();
        this.bVp = jCR;
        this.bVq = SystemClock.elapsedRealtime();
    }
}
