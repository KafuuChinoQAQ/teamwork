package com.cmcm.cmgame.activity;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTBannerAd;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.cmcm.cmgame.misc.view.RefreshNotifyView;
import com.cmcm.cmgame.utils.ac;
import com.cmcm.cmgame.utils.ae;
import com.cmcm.cmgame.utils.ah;
import com.cmcm.cmgame.utils.ai;
import com.cmcm.cmgame.utils.l;
import com.cmcm.cmgame.utils.m;
import com.cmcm.cmgame.utils.o;
import com.cmcm.cmgame.utils.p;
import com.cmcm.cmgame.utils.t;
import com.cmcm.cmgame.view.GameMoveView;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class H5GameActivity extends a {
    private static boolean aNj;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private AdSlot I;
    private LinearLayout aMH;
    private com.cmcm.cmgame.utils.a aMI;
    private RefreshNotifyView aMJ;
    private ProgressBar aMK;
    private TextView aML;
    private LinearLayout aMM;
    private TextView aMN;
    private ValueAnimator aMO;
    private Handler aMP;
    private l aMQ;
    private TTBannerAd aMR;
    private TTAdNative aMS;
    private TTRewardVideoAd aMT;
    private AdSlot aMU;
    private TTRewardVideoAd.RewardAdInteractionListener aMV;
    private com.cmcm.cmgame.a.a.d aMW;
    private com.cmcm.cmgame.a.a.c aMX;
    private f aMY;
    private GameMoveView aMZ;
    private com.cmcm.cmgame.view.a aNa;
    private com.cmcm.cmgame.view.a.b aNb;
    private ImageView aNc;
    private View aNd;
    private ArrayList<String> aNe;
    private com.cmcm.cmgame.a.a.a aNg;
    private com.cmcm.cmgame.report.a.C0098a aNh;
    private com.cmcm.cmgame.a.a.b aNi;
    private String ac;
    private FrameLayout f;
    private RelativeLayout g;
    private String k;
    private String l;
    private String m;
    private String n;
    private String p;
    private String q;
    private int r;
    private int s;
    private int t;
    private String v;
    private String w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2546a = this;
    private boolean i = false;
    private boolean j = false;
    private boolean o = false;
    private boolean u = false;
    private boolean x = false;
    private boolean y = false;
    private boolean z = false;
    private String A = "";
    private boolean F = false;
    private boolean H = false;
    private int K = 0;
    private int P = 0;
    private boolean S = false;
    private boolean T = false;
    private long U = 0;
    private int V = 0;
    private List<String> aNf = new ArrayList();
    private String ag = "";

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("H5GameActivity.java", H5GameActivity.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.cmcm.cmgame.b.a", "", "", "", "void"), 597);
    }

    static /* synthetic */ int p(H5GameActivity h5GameActivity) {
        int i = h5GameActivity.P;
        h5GameActivity.P = i + 1;
        return i;
    }

    static /* synthetic */ int t(H5GameActivity h5GameActivity) {
        int i = h5GameActivity.K;
        h5GameActivity.K = i + 1;
        return i;
    }

    public static void b(Context context, com.cmcm.cmgame.gamedata.b.i iVar, com.cmcm.cmgame.report.a.C0098a c0098a) {
        if (context == null) {
            Log.e("gamesdk_h5gamepage", "show context is null");
        } else if (iVar == null || iVar.getH5Game() == null || TextUtils.isEmpty(iVar.getH5Game().getH5_game_url())) {
            Log.e("gamesdk_h5gamepage", "show gameInfo is null");
        } else {
            com.cmcm.cmgame.a.a.f.a(context, iVar, c0098a);
        }
    }

    public static void c(Context context, com.cmcm.cmgame.gamedata.b.i iVar, com.cmcm.cmgame.report.a.C0098a c0098a) {
        String h5_game_ver;
        if (iVar == null || iVar.getH5Game() == null) {
            Log.i("gamesdk_h5gamepage", "showGameWithGameInfo parameter is illegal");
            return;
        }
        if (iVar.isBQGame()) {
            h5_game_ver = iVar.getH5Game().getPkg_ver();
        } else {
            h5_game_ver = iVar.getH5Game().getH5_game_ver();
        }
        int iA = t.a(iVar.getGameId(), "interaction_ad_probability", 0);
        int iA2 = t.a(iVar.getGameId(), "firstinteractiondelay", 2);
        int iA3 = t.a(iVar.getGameId(), "dailydelay", 1);
        Log.i("gamesdk_h5gamepage", "showGameWithGameInfo gameId: " + iVar.getGameId() + " interactionAdProbability: " + iA + " firstInteractionDelay: " + iA2 + " dailyDelay: " + iA3);
        a(context, iVar.getH5Game().getH5_game_url(), iVar.getName(), iVar.getSlogan(), iVar.getIconUrlSquare(), iVar.getH5Game().getGameLoadingImg(), iVar.getGameId(), iVar.getGameIdServer(), h5_game_ver, iA, iA2, iA3, iVar.getH5Game().getRewardvideoid(), iVar.getGameType(), iVar.getHaveSetState() != null ? iVar.getHaveSetState().booleanValue() : false, iVar.getTypeTagList(), c0098a);
    }

    private static void a(Context context, String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, int i2, int i3, int i4, String str8, String str9, boolean z, ArrayList<String> arrayList, com.cmcm.cmgame.report.a.C0098a c0098a) {
        if (m.yG() != null) {
            m.yG().p(str2, str6);
        }
        try {
            Intent intent = new Intent(context, (Class<?>) H5GameActivity.class);
            intent.putExtra("ext_url", str);
            if (!(context instanceof Activity)) {
                intent.setFlags(268435456);
            }
            intent.putExtra("ext_icon", str4);
            intent.putExtra("ext_slogan", str3);
            intent.putExtra("ext_game_loading_img", str5);
            intent.putExtra("ext_name", str2);
            intent.putExtra("ext_game_id", str6);
            intent.putExtra("ext_game_id_server", i);
            intent.putExtra("ext_h5_game_version", str7);
            intent.putExtra("interaction_ad_probability", i2);
            intent.putExtra("firstinteractiondelay", i3);
            intent.putExtra("dailydelay", i4);
            intent.putExtra("rewardvideoid", str8);
            intent.putExtra("gametype", str9);
            intent.putExtra("haveSetState", z);
            intent.putStringArrayListExtra("ext_type_tags", arrayList);
            if (c0098a != null) {
                intent.putExtra("ext_game_report_bean", c0098a);
            }
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.cmcm.cmgame.activity.a
    public int xu() {
        if (Build.VERSION.SDK_INT <= 22 && com.cmcm.cmgame.utils.c.yz()) {
            this.S = true;
        }
        return com.cmcm.cmgame.l.e.cmgame_sdk_activity_h5_game_layout;
    }

    @Override // com.cmcm.cmgame.activity.a
    public void init() {
        super.init();
        Intent intent = getIntent();
        if (intent != null) {
            this.v = intent.getStringExtra("ext_url");
            this.p = intent.getStringExtra("ext_name");
            this.ac = intent.getStringExtra("ext_game_loading_img");
            this.w = intent.getStringExtra("ext_game_id");
            this.q = intent.getStringExtra("ext_h5_game_version");
            this.r = intent.getIntExtra("interaction_ad_probability", 0);
            this.s = intent.getIntExtra("firstinteractiondelay", 2);
            this.t = intent.getIntExtra("dailydelay", 1);
            this.u = intent.getBooleanExtra("haveSetState", false);
            this.aNe = intent.getStringArrayListExtra("ext_type_tags");
            if (intent.hasExtra("ext_game_report_bean")) {
                this.aNh = (com.cmcm.cmgame.report.a.C0098a) intent.getParcelableExtra("ext_game_report_bean");
            }
            this.l = com.cmcm.cmgame.gamedata.c.c();
            this.m = com.cmcm.cmgame.gamedata.c.d();
            this.ag = com.cmcm.cmgame.gamedata.c.g();
            if (!TextUtils.isEmpty(this.ag)) {
                this.aNg = new com.cmcm.cmgame.a.a.a(this);
            } else if (!TextUtils.isEmpty(this.m)) {
                this.aMY = new f();
            }
            if (!TextUtils.isEmpty(com.cmcm.cmgame.gamedata.c.h())) {
                this.aNi = new com.cmcm.cmgame.a.a.b(this);
            }
            j();
            if (this.q == null) {
                this.q = "";
            }
            String stringExtra = intent.getStringExtra("rewardvideoid");
            if (stringExtra == null || stringExtra.isEmpty()) {
                this.k = com.cmcm.cmgame.gamedata.c.b();
            } else {
                this.k = stringExtra;
            }
            this.n = intent.getStringExtra("gametype");
            f();
            com.cmcm.cmgame.m.a(this.v, this.w);
            new com.cmcm.cmgame.report.i().a(this.p, this.n, 3, (short) 0, (short) 0, 0);
            this.F = false;
            this.aMP = new Handler(Looper.getMainLooper());
            s();
            d();
            this.aNa = com.cmcm.cmgame.a.aLz.xj();
            com.cmcm.cmgame.view.a aVar = this.aNa;
            if (aVar != null) {
                this.aNb = aVar.yO();
                return;
            }
            return;
        }
        finish();
    }

    private void d() {
        this.aMQ = new l(this);
        this.aMQ.a(new l.c() { // from class: com.cmcm.cmgame.activity.H5GameActivity.1
            @Override // com.cmcm.cmgame.utils.l.c
            public void a() {
                H5GameActivity.this.q();
            }
        });
        this.aMQ.a();
    }

    private void e() {
        l lVar = this.aMQ;
        if (lVar != null) {
            lVar.b();
            this.aMQ = null;
        }
    }

    private void f() {
        if (TextUtils.isEmpty(getGameId())) {
            return;
        }
        ai.a("startup_time_game_" + getGameId(), System.currentTimeMillis());
    }

    static {
        ajc$preClinit();
        aNj = false;
    }

    @Override // com.cmcm.cmgame.activity.a
    public void initView() {
        com.cmcm.cmgame.utils.a aVarCS;
        this.f = (FrameLayout) findViewById(com.cmcm.cmgame.l.d.web_view_container);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        View viewAG = null;
        if (this.S) {
            viewAG = com.cmcm.cmgame.utils.c.aG(this);
            aVarCS = com.cmcm.cmgame.utils.c.cS(viewAG);
        } else {
            aVarCS = null;
        }
        if (viewAG != null && aVarCS != null) {
            Log.d("gamesdk_h5gamepage", "using x5");
            viewAG.setLayoutParams(layoutParams);
            this.aMI = aVarCS;
            this.f.addView(viewAG);
        } else {
            Log.d("gamesdk_h5gamepage", "using normal webview");
            WebView webView = new WebView(this);
            webView.setLayoutParams(layoutParams);
            this.aMI = new com.cmcm.cmgame.utils.k(webView);
            Log.d("gamesdk_h5gamepage", "using normal webview code: " + webView.hashCode());
            this.f.addView(webView);
        }
        if (!aNj) {
            aNj = true;
        }
        g();
        this.g = (RelativeLayout) findViewById(com.cmcm.cmgame.l.d.banner_container);
        this.g.setVisibility(8);
        com.cmcm.cmgame.a.a.a aVar = this.aNg;
        if (aVar != null) {
            aVar.a(this.g);
        } else {
            f fVar = this.aMY;
            if (fVar != null) {
                fVar.a(this.g);
            }
        }
        this.aMM = (LinearLayout) findViewById(com.cmcm.cmgame.l.d.idLoadding);
        this.aNc = (ImageView) findViewById(com.cmcm.cmgame.l.d.ivGameLoading);
        this.aNd = findViewById(com.cmcm.cmgame.l.d.coverLayer);
        this.aMK = (ProgressBar) findViewById(com.cmcm.cmgame.l.d.loading_progressbar);
        this.aMN = (TextView) findViewById(com.cmcm.cmgame.l.d.txProcess);
        FrameLayout frameLayout = (FrameLayout) findViewById(com.cmcm.cmgame.l.d.loading_native_container);
        frameLayout.setVisibility(8);
        this.j = j.xK().c(frameLayout, this.p, this.w);
        this.aMH = (LinearLayout) findViewById(com.cmcm.cmgame.l.d.refresh_notify_layout);
        this.aMJ = (RefreshNotifyView) findViewById(com.cmcm.cmgame.l.d.refresh_notify_view);
        this.aMJ.setRefreshText(com.cmcm.cmgame.l.g.cmgame_sdk_net_error_text);
        this.aMJ.setRefreshImage(com.cmcm.cmgame.l.c.cmgame_sdk_net_error_icon);
        this.aMJ.a(true);
        this.aMJ.setOnRefreshClick(new RefreshNotifyView.a() { // from class: com.cmcm.cmgame.activity.H5GameActivity.3
            @Override // com.cmcm.cmgame.misc.view.RefreshNotifyView.a
            public void a() {
                H5GameActivity.this.k();
            }
        });
        com.cmcm.cmgame.utils.a aVar2 = this.aMI;
        if (aVar2 != null && aVar2.getWebView() != null) {
            this.aMI.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.cmcm.cmgame.activity.H5GameActivity.4
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    com.cmcm.cmgame.m.q(motionEvent);
                    if (H5GameActivity.this.aNb == null) {
                        return false;
                    }
                    H5GameActivity.this.aNb.s(motionEvent);
                    return false;
                }
            });
        }
        this.aML = (TextView) findViewById(com.cmcm.cmgame.l.d.text_game_name);
        if (!TextUtils.isEmpty(this.p)) {
            this.aML.setText(this.p);
        }
        if (!TextUtils.isEmpty(this.ac)) {
            com.cmcm.cmgame.d.a.a(this.f2546a, this.ac, this.aNc);
        }
        this.aMI.initView(this);
        a(false);
        ah.a((Activity) this);
        this.aMZ = (GameMoveView) findViewById(com.cmcm.cmgame.l.d.top_view);
        ac.a("cmgame_move", "游戏界面开始展示，准备展示View");
        if (this.aNa != null) {
            ac.a("cmgame_move", "外部View不为空");
            this.aMZ.setCmGameTopView(this.aNa);
        } else {
            ac.a("cmgame_move", "外部View没有设置");
            this.aMZ.setVisibility(8);
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null) {
            String stringExtra = intent.getStringExtra("ext_url");
            if (stringExtra == null || stringExtra.equals(this.v)) {
                return;
            }
            this.v = stringExtra;
            this.p = intent.getStringExtra("ext_name");
            this.w = intent.getStringExtra("ext_game_id");
            this.q = intent.getStringExtra("ext_h5_game_version");
            this.u = intent.getBooleanExtra("haveSetState", false);
            this.aNe = intent.getStringArrayListExtra("ext_type_tags");
            if (intent.hasExtra("ext_game_report_bean")) {
                this.aNh = (com.cmcm.cmgame.report.a.C0098a) intent.getParcelableExtra("ext_game_report_bean");
            }
            if (this.q == null) {
                this.q = "";
            }
            f();
            g();
            if (!TextUtils.isEmpty(this.p)) {
                this.aML.setText(this.p);
            }
            RelativeLayout relativeLayout = this.g;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            com.cmcm.cmgame.m.a(this.v, this.w);
        }
        k();
    }

    private void g() {
        View viewFindViewById = findViewById(com.cmcm.cmgame.l.d.refresh_button);
        View viewFindViewById2 = findViewById(com.cmcm.cmgame.l.d.close_button_new);
        viewFindViewById.setOnClickListener(new AnonymousClass5());
        viewFindViewById2.setOnClickListener(new AnonymousClass6());
        viewFindViewById.setVisibility(0);
        viewFindViewById2.setVisibility(0);
        findViewById(com.cmcm.cmgame.l.d.button_layout).setVisibility(0);
    }

    /* JADX INFO: renamed from: com.cmcm.cmgame.activity.H5GameActivity$5, reason: invalid class name */
    class AnonymousClass5 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("H5GameActivity.java", AnonymousClass5.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.cmcm.cmgame.activity.H5GameActivity$13", "android.view.View", "arg0", "", "void"), 560);
        }

        AnonymousClass5() {
        }

        static final void a(AnonymousClass5 anonymousClass5, View view, org.a.a.a aVar) {
            H5GameActivity.this.a(true, true);
            H5GameActivity.this.aMI.reload();
            if (H5GameActivity.this.g != null) {
                H5GameActivity.this.g.setVisibility(8);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.cmcm.cmgame.activity.H5GameActivity$6, reason: invalid class name */
    class AnonymousClass6 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("H5GameActivity.java", AnonymousClass6.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.cmcm.cmgame.activity.H5GameActivity$14", "android.view.View", "arg0", "", "void"), 571);
        }

        AnonymousClass6() {
        }

        static final void a(AnonymousClass6 anonymousClass6, View view, org.a.a.a aVar) {
            com.cmcm.cmgame.m.b();
            H5GameActivity.this.h();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (!m.n() || this.aNf.size() == 0) {
            i();
            return;
        }
        com.cmcm.cmgame.b.a aVar = new com.cmcm.cmgame.b.a(this, 2, this.aNf, this.p, new com.cmcm.cmgame.b.a.InterfaceC0088a() { // from class: com.cmcm.cmgame.activity.H5GameActivity.7
            @Override // com.cmcm.cmgame.b.a.InterfaceC0088a
            public void a() {
                H5GameActivity.this.i();
            }

            @Override // com.cmcm.cmgame.b.a.InterfaceC0088a
            public void a(String str) {
                H5GameActivity.this.i();
                com.cmcm.cmgame.a.aLz.bh(str);
            }
        });
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, aVar);
        try {
            aVar.show();
        } finally {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        com.cmcm.cmgame.j jVarYH = m.yH();
        if (jVarYH != null) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j = this.U;
            if (j == 0 || jUptimeMillis - j > 5000) {
                jVarYH.i(this.w, com.cmcm.cmgame.m.a());
                Log.d("gamesdk_h5gamepage", "play game ：" + this.w + "，playTimeInSeconds : " + com.cmcm.cmgame.m.a());
            }
            this.U = jUptimeMillis;
        }
        com.cmcm.cmgame.i iVarYI = m.yI();
        if (iVarYI != null) {
            iVarYI.bj("{\"bestscore\":" + ai.a("js_setBestScore", 0) + ",\"bestlevel\":" + ai.a("js_setBestLevel", 0) + "}");
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, boolean z2) {
        int dimensionPixelSize;
        if (z) {
            this.V = 0;
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.aMM.getLayoutParams();
            if (!z2 && this.j) {
                dimensionPixelSize = getResources().getDimensionPixelSize(com.cmcm.cmgame.l.b.cmgame_sdk_loading_with_ad_bottom_spacing);
            } else {
                dimensionPixelSize = getResources().getDimensionPixelSize(com.cmcm.cmgame.l.b.cmgame_sdk_loading_no_ad_bottom_spacing);
            }
            this.aMM.setPadding(0, dimensionPixelSize, 0, 0);
            this.aMM.setLayoutParams(layoutParams);
            this.aMM.setVisibility(0);
            this.aNc.setVisibility(0);
            this.aNd.setVisibility(0);
            a(6000, false);
            return;
        }
        this.aMM.setVisibility(8);
        this.aNc.setVisibility(8);
        this.aNd.setVisibility(8);
        try {
            if (this.aMO != null) {
                this.aMO.cancel();
                this.aMO = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void a(int i, boolean z) {
        this.aMO = ValueAnimator.ofInt(this.V, 100);
        this.aMO.setDuration(i);
        if (z) {
            this.aMO.setInterpolator(new AccelerateInterpolator());
        } else {
            this.aMO.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        this.aMO.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cmcm.cmgame.activity.H5GameActivity.8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                H5GameActivity.this.V = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                H5GameActivity.this.aMK.setProgress(H5GameActivity.this.V);
                H5GameActivity.this.aMN.setText(H5GameActivity.this.V + "%");
                H5GameActivity.this.aMN.post(new Runnable() { // from class: com.cmcm.cmgame.activity.H5GameActivity.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        H5GameActivity.this.xw();
                    }
                });
            }
        });
        this.aMO.start();
    }

    public void xv() {
        ValueAnimator valueAnimator = this.aMO;
        if (valueAnimator != null && valueAnimator.isStarted() && this.aMO.isRunning()) {
            this.aMO.cancel();
            a(1000, true);
        }
    }

    private void j() {
        if (m.n()) {
            List<com.cmcm.cmgame.gamedata.b.g.a> listD = com.cmcm.cmgame.a.a.d();
            ArrayList arrayList = new ArrayList();
            if (listD == null || listD.size() <= 0) {
                return;
            }
            int i = 0;
            for (int i2 = 0; i2 < listD.size(); i2++) {
                if (listD.get(i2).getGameId().equals(this.w)) {
                    arrayList.addAll(listD.get(i2).getGameRecommendList());
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                for (int i3 = 0; i3 < listD.size(); i3++) {
                    if (listD.get(i3).getGameId().equals("common")) {
                        arrayList.addAll(listD.get(i3).getGameRecommendList());
                        break;
                    }
                }
            }
            if (arrayList.size() > 8) {
                for (int i4 = 0; i4 < arrayList.size() && this.aNf.size() < 8; i4++) {
                    String str = (String) arrayList.get(i4);
                    if (!ai.a("game_played_flag_" + str, false) && com.cmcm.cmgame.a.a.aMc.bk(str) != null) {
                        this.aNf.add((String) arrayList.get(i4));
                    }
                }
                while (this.aNf.size() < 8 && i < arrayList.size()) {
                    if (com.cmcm.cmgame.a.a.aMc.bk((String) arrayList.get(i)) != null && !this.aNf.contains(arrayList.get(i))) {
                        this.aNf.add((String) arrayList.get(i));
                    }
                    i++;
                }
                return;
            }
            while (i < arrayList.size()) {
                if (com.cmcm.cmgame.a.a.aMc.bk((String) arrayList.get(i)) != null) {
                    this.aNf.addAll(arrayList);
                }
                i++;
            }
        }
    }

    public boolean xw() {
        if (isFinishing() || this.V < 100 || !this.F) {
            return false;
        }
        a(false, false);
        if (x()) {
            com.cmcm.cmgame.utils.a aVar = this.aMI;
            if (aVar == null) {
                return true;
            }
            aVar.setVisibility(4);
            return true;
        }
        com.cmcm.cmgame.utils.a aVar2 = this.aMI;
        if (aVar2 != null) {
            aVar2.setVisibility(0);
        }
        GameMoveView gameMoveView = this.aMZ;
        if (gameMoveView == null) {
            return true;
        }
        gameMoveView.a();
        return true;
    }

    public void aY(boolean z) {
        if (z) {
            this.aMH.setVisibility(0);
        } else {
            this.aMH.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.aMI != null) {
            return;
        }
        try {
            if (this.aMO != null) {
                this.aMO.cancel();
                this.aMO = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.F = false;
        a(true);
    }

    private void a(boolean z) {
        a(true, z);
        aY(false);
        Log.d("gamesdk_h5gamepage", "reload isReload: " + z + " mUrl: " + this.v);
        this.aMI.loadUrl(this.v);
    }

    @Override // com.cmcm.cmgame.activity.a, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Log.d("gamesdk_h5gamepage", "onResume");
        this.H = true;
        this.y = false;
        l();
        if (TextUtils.isEmpty(this.A) || !this.A.equals(this.v) || !this.z) {
            this.A = this.v;
        }
        this.z = false;
        n();
        o.a((Activity) this);
        a("javascript:onActivityShow()", (ValueCallback) null);
    }

    private void l() {
        try {
            if (this.T && m() && this.aMI != null) {
                this.aMI.lowOnResume();
                this.T = false;
            }
            if (this.aMI != null) {
                this.aMI.resumeWebview();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean m() {
        return Build.VERSION.SDK_INT <= 22;
    }

    private void n() {
        getWindow().setFlags(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
    }

    private Boolean xx() {
        return true;
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.H = false;
        Log.d("gamesdk_h5gamepage", "onPause");
        xx().booleanValue();
        a("javascript:onActivityHide()", (ValueCallback) null);
        p();
    }

    private void p() {
        try {
            if (this.aMI != null && m()) {
                this.aMI.lowOnPause();
                this.T = true;
            }
            if (this.aMI != null) {
                this.aMI.pauseWebView();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        Log.d("gamesdk_h5gamepage", "finish");
        j.xK().c();
        super.finish();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Log.d("gamesdk_h5gamepage", "onDestroy");
        this.H = false;
        this.aMS = null;
        try {
            if (this.aMO != null) {
                this.aMO.cancel();
                this.aMO = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        r();
        this.f.removeAllViews();
        e();
        GameMoveView gameMoveView = this.aMZ;
        if (gameMoveView != null) {
            gameMoveView.b();
        }
        this.aNa = null;
        this.aNb = null;
        this.aMV = null;
        TTRewardVideoAd tTRewardVideoAd = this.aMT;
        if (tTRewardVideoAd != null) {
            tTRewardVideoAd.setRewardAdInteractionListener(null);
            this.aMT = null;
        }
        com.cmcm.cmgame.a.a.c cVar = this.aMX;
        if (cVar != null) {
            cVar.b();
            this.aMX = null;
        }
        com.cmcm.cmgame.a.a.a aVar = this.aNg;
        if (aVar != null) {
            aVar.c();
            this.aNg = null;
        }
        com.cmcm.cmgame.a.a.b bVar = this.aNi;
        if (bVar != null) {
            bVar.b();
            this.aNi = null;
        }
        f fVar = this.aMY;
        if (fVar != null) {
            fVar.c();
            this.aMY = null;
        }
        com.cmcm.cmgame.a.a.d dVar = this.aMW;
        if (dVar != null) {
            dVar.b();
            this.aMW = null;
        }
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        Log.d("gamesdk_h5gamepage", "checkRewardVideoPlay mIsRewardPlaying: " + this.x + " mClearTTRewardFlag: " + this.y);
        if (this.x) {
            this.y = true;
            Log.d("gamesdk_h5gamepage", "checkRewardVideoPlay clearRes: " + com.cmcm.cmgame.a.a.f.b(m.yE()));
        }
    }

    private void r() {
        com.cmcm.cmgame.utils.a aVar = this.aMI;
        if (aVar != null) {
            aVar.destroyWebView();
        }
    }

    private void s() {
        try {
            this.aMS = TTAdSdk.getAdManager().createAdNative(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.aMV == null) {
            this.aMV = new TTRewardVideoAd.RewardAdInteractionListener() { // from class: com.cmcm.cmgame.activity.H5GameActivity.9

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                boolean f2547a = false;

                @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                public void onAdShow() {
                    this.f2547a = false;
                    Log.d("gamesdk_h5gamepage", "rewardVideoAd show mRewardVideoADId: " + H5GameActivity.this.k);
                    H5GameActivity.this.a((byte) 1);
                    t.e(H5GameActivity.this.w, 1, 1);
                }

                @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                public void onAdVideoBarClick() {
                    Log.d("gamesdk_h5gamepage", "rewardVideoAd onAdVideoBarClick");
                    H5GameActivity.this.a((byte) 2);
                    t.e(H5GameActivity.this.w, 1, 2);
                }

                @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                public void onAdClose() {
                    Log.d("gamesdk_h5gamepage", "rewardVideoAd onAdClose mClearTTRewardFlag: " + H5GameActivity.this.y);
                    if (H5GameActivity.this.y) {
                        H5GameActivity.this.a((byte) 29);
                        if (H5GameActivity.this.aMT != null) {
                            H5GameActivity.this.aMT.setRewardAdInteractionListener(null);
                            H5GameActivity.this.aMT = null;
                        }
                        H5GameActivity.this.xz();
                        return;
                    }
                    H5GameActivity.this.a((byte) 20);
                    t.e(H5GameActivity.this.w, 1, 3);
                    H5GameActivity.this.b(true);
                    if (!this.f2547a) {
                        H5GameActivity.this.a((byte) 27);
                    }
                    if (H5GameActivity.this.aMT != null) {
                        H5GameActivity.this.aMT.setRewardAdInteractionListener(null);
                        H5GameActivity.this.aMT = null;
                    }
                    H5GameActivity.this.xz();
                }

                @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                public void onVideoComplete() {
                    this.f2547a = true;
                    Log.d("gamesdk_h5gamepage", "loadTTRewardAd onVideoComplete");
                    H5GameActivity.this.a((byte) 22);
                }

                @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                public void onVideoError() {
                    Log.d("gamesdk_h5gamepage", "loadTTRewardAd onVideoError");
                    H5GameActivity.this.a((byte) 26);
                    H5GameActivity.this.a("javascript:onAdShowFailed()", (ValueCallback) null);
                }

                @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                public void onRewardVerify(boolean z, int i, String str) {
                    this.f2547a = true;
                    Log.d("gamesdk_h5gamepage", "loadTTRewardAd onRewardVerify verify: " + z + " amount: " + i + " name: " + str);
                    H5GameActivity.this.a((byte) 23);
                }

                @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
                public void onSkippedVideo() {
                    Log.d("gamesdk_h5gamepage", "rewardVideoAd has onSkippedVideo");
                    H5GameActivity.this.a((byte) 25);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean t() {
        String strA = com.cmcm.cmgame.gamedata.c.a();
        Log.d("gamesdk_h5gamepage", "loadFullScreenAD fullScreenAdID: " + strA);
        if (TextUtils.isEmpty(strA)) {
            return false;
        }
        if (this.aMX == null) {
            this.aMX = new com.cmcm.cmgame.a.a.c(this);
        }
        this.aMX.a(strA, this.p, this.w);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean u() {
        com.cmcm.cmgame.a.a.c cVar = this.aMX;
        boolean z = cVar != null && cVar.a();
        Log.i("gamesdk_h5gamepage", "showFullScreenAD showRes: " + z);
        return z;
    }

    public boolean xy() {
        a((byte) 3);
        TTRewardVideoAd tTRewardVideoAd = this.aMT;
        if (tTRewardVideoAd == null) {
            a((byte) 4);
            xz();
            Toast.makeText(this, "暂无广告", 1).show();
            return false;
        }
        tTRewardVideoAd.showRewardVideoAd(this);
        d(true);
        c(true);
        if (this.aNh != null) {
            com.cmcm.cmgame.report.a.yt().c(this.w, this.aNe, this.aNh.f2609a, this.aNh.f2610b, this.aNh.c, this.aNh.d, this.aNh.e);
        }
        return true;
    }

    public void xz() {
        Log.d("gamesdk_h5gamepage", "loadTTRewardAd mRewardVideoADId: " + this.k);
        if (TextUtils.isEmpty(this.k)) {
            a((byte) 28);
            return;
        }
        if (this.aMU == null) {
            Log.d("gamesdk_h5gamepage", "loadTTRewardAd init ad slot and mRewardVideoADId: " + this.k);
            this.aMU = new AdSlot.Builder().setCodeId(this.k).setSupportDeepLink(true).setImageAcceptedSize(1080, 1920).setRewardName("增加玩游戏次数").setRewardAmount(1).setUserID("").setMediaExtra("").setOrientation(1).build();
        }
        if (this.aMS == null) {
            s();
        }
        TTAdNative tTAdNative = this.aMS;
        if (tTAdNative == null) {
            return;
        }
        tTAdNative.loadRewardVideoAd(this.aMU, new TTAdNative.RewardVideoAdListener() { // from class: com.cmcm.cmgame.activity.H5GameActivity.10
            @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener, com.bytedance.sdk.openadsdk.a.b
            public void onError(int i, String str) {
                Log.e("gamesdk_h5gamepage", "loadTTRewardAd onError mTryAdTime: " + H5GameActivity.this.P + " code: " + i + " message: " + str);
                if (H5GameActivity.this.P < 5) {
                    H5GameActivity.p(H5GameActivity.this);
                    H5GameActivity.this.xz();
                } else {
                    Log.d("gamesdk_h5gamepage", "rewardVideoAd onError");
                    H5GameActivity.this.P = 0;
                    H5GameActivity.this.a((byte) 21);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
            public void onRewardVideoCached() {
                Log.d("gamesdk_h5gamepage", "loadTTRewardAd onRewardVideoCached");
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
            public void onRewardVideoAdLoad(TTRewardVideoAd tTRewardVideoAd) {
                H5GameActivity.this.P = 0;
                Log.d("gamesdk_h5gamepage", "loadTTRewardAd onRewardVideoAdLoad");
                H5GameActivity.this.aMT = tTRewardVideoAd;
                H5GameActivity.this.aMT.setRewardAdInteractionListener(H5GameActivity.this.aMV);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        if (z) {
            a("javascript:onAdShowSuccess()", (ValueCallback) null);
        }
        c(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte b2) {
        com.cmcm.cmgame.report.e eVar = new com.cmcm.cmgame.report.e();
        String str = this.p;
        eVar.a(str, this.k, "", b2, "游戏激励视频", str, "激励视频", "今日头条");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(byte b2) {
        com.cmcm.cmgame.report.e eVar = new com.cmcm.cmgame.report.e();
        String str = this.p;
        eVar.a(str, this.l, "", b2, "H5游戏banner", str, "Banner", "今日头条");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        this.o = false;
        if (this.aMR == null) {
            return;
        }
        this.g.removeAllViews();
        this.g.addView(this.aMR.getBannerView());
        this.g.setVisibility(0);
        this.aMR.setBannerInteractionListener(new TTBannerAd.AdInteractionListener() { // from class: com.cmcm.cmgame.activity.H5GameActivity.11
            @Override // com.bytedance.sdk.openadsdk.TTBannerAd.AdInteractionListener
            public void onAdClicked(View view, int i) {
                Log.d("gamesdk_h5gamepage", "showBannerView onAdClicked");
                H5GameActivity.this.b((byte) 2);
                t.e(H5GameActivity.this.w, 2, 2);
            }

            @Override // com.bytedance.sdk.openadsdk.TTBannerAd.AdInteractionListener
            public void onAdShow(View view, int i) {
                if (!H5GameActivity.this.o) {
                    H5GameActivity.this.o = true;
                    Log.d("gamesdk_h5gamepage", "showBannerView onAdShow");
                    H5GameActivity.this.b((byte) 1);
                    t.e(H5GameActivity.this.w, 2, 1);
                    return;
                }
                Log.d("gamesdk_h5gamepage", "showBannerView onAdShow not report owe to reported");
            }
        });
        this.aMR.setShowDislikeIcon(new TTAdDislike.DislikeInteractionCallback() { // from class: com.cmcm.cmgame.activity.H5GameActivity.12
            @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
            public void onSelected(int i, String str) {
                Log.d("gamesdk_h5gamepage", "showBannerView setShowDislikeIcon onSelected: " + str);
                H5GameActivity.this.g.removeAllViews();
                t.e(H5GameActivity.this.w, 2, 3);
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
            public void onCancel() {
                Log.d("gamesdk_h5gamepage", "showBannerView setShowDislikeIcon cancel");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        com.cmcm.cmgame.a.a.a aVar = this.aNg;
        if (aVar != null) {
            aVar.a(this.ag, this.p, this.w);
        } else {
            f fVar = this.aMY;
            if (fVar != null) {
                fVar.a(this.m, this.p, this.w);
                return;
            }
        }
        Log.d("gamesdk_h5gamepage", "loadBannerAd mBannerADId: " + this.l);
        if (TextUtils.isEmpty(this.l)) {
            return;
        }
        if (this.I == null) {
            this.I = new AdSlot.Builder().setCodeId(this.l).setSupportDeepLink(true).setImageAcceptedSize(600, 150).build();
        }
        if (this.aMS == null) {
            s();
        }
        TTAdNative tTAdNative = this.aMS;
        if (tTAdNative == null) {
            return;
        }
        tTAdNative.loadBannerAd(this.I, new TTAdNative.BannerAdListener() { // from class: com.cmcm.cmgame.activity.H5GameActivity.13
            @Override // com.bytedance.sdk.openadsdk.TTAdNative.BannerAdListener, com.bytedance.sdk.openadsdk.a.b
            public void onError(int i, String str) {
                Log.e("gamesdk_h5gamepage", "loadBannerAd onError code: " + i + " message: " + str);
                if (H5GameActivity.this.K >= 3) {
                    H5GameActivity.this.K = 0;
                    H5GameActivity.this.aMR = null;
                    H5GameActivity.this.b((byte) 21);
                    Log.d("gamesdk_h5gamepage", "loadBannerAd loadBannerAd onError");
                    return;
                }
                H5GameActivity.t(H5GameActivity.this);
                H5GameActivity.this.w();
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.BannerAdListener
            public void onBannerAdLoad(TTBannerAd tTBannerAd) {
                Log.d("gamesdk_h5gamepage", "loadBannerAd onBannerAdLoad");
                H5GameActivity.this.aMR = tTBannerAd;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, ValueCallback valueCallback) {
        com.cmcm.cmgame.utils.a aVar = this.aMI;
        if (aVar != null) {
            aVar.androidCallJs(str);
        }
    }

    public com.cmcm.cmgame.utils.a xA() {
        return this.aMI;
    }

    public boolean isX5() {
        com.cmcm.cmgame.utils.a aVar = this.aMI;
        return aVar != null && aVar.isX5();
    }

    public void setGameName(String str) {
        if (this.H) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: com.cmcm.cmgame.activity.H5GameActivity.14
            @Override // java.lang.Runnable
            public void run() {
                H5GameActivity.this.finish();
            }
        });
    }

    public void xB() {
        if (m.o()) {
            runOnUiThread(new Runnable() { // from class: com.cmcm.cmgame.activity.H5GameActivity.15
                @Override // java.lang.Runnable
                public void run() {
                    Log.d("gamesdk_h5gamepage", "mute");
                    H5GameActivity.this.a("javascript:mute()", (ValueCallback) null);
                }
            });
        }
    }

    public String getGameId() {
        return this.w;
    }

    private void c(boolean z) {
        this.x = z;
    }

    private void d(boolean z) {
        this.z = z;
    }

    public String xC() {
        return this.q;
    }

    public RefreshNotifyView xD() {
        return this.aMJ;
    }

    public String xE() {
        return this.p;
    }

    private boolean x() {
        return this.i;
    }

    public void aZ(boolean z) {
        this.i = z;
    }

    public void ba(boolean z) {
        this.F = z;
        if (z) {
            xz();
        }
    }

    public void showBanner() {
        if (this.H) {
            this.aMP.post(new Runnable() { // from class: com.cmcm.cmgame.activity.H5GameActivity.16
                @Override // java.lang.Runnable
                public void run() {
                    if (H5GameActivity.this.aNg != null) {
                        H5GameActivity.this.aNg.b();
                    } else {
                        if (H5GameActivity.this.aMY != null) {
                            H5GameActivity.this.aMY.b();
                            return;
                        }
                        if (H5GameActivity.this.aMR != null) {
                            H5GameActivity.this.v();
                        }
                        H5GameActivity.this.w();
                    }
                }
            });
        }
    }

    public void hideBanner() {
        this.aMP.post(new Runnable() { // from class: com.cmcm.cmgame.activity.H5GameActivity.17
            @Override // java.lang.Runnable
            public void run() {
                if (H5GameActivity.this.aNg != null) {
                    H5GameActivity.this.aNg.a();
                } else if (H5GameActivity.this.aMY != null) {
                    H5GameActivity.this.aMY.a();
                } else {
                    H5GameActivity.this.g.setVisibility(8);
                }
            }
        });
    }

    public void xF() {
        w();
    }

    public void xG() {
        runOnUiThread(new Runnable() { // from class: com.cmcm.cmgame.activity.H5GameActivity.18
            @Override // java.lang.Runnable
            public void run() {
                if (H5GameActivity.this.r >= 100) {
                    if (H5GameActivity.this.y()) {
                        return;
                    }
                    H5GameActivity.this.t();
                } else if (H5GameActivity.this.r <= 0) {
                    if (H5GameActivity.this.t()) {
                        return;
                    }
                    H5GameActivity.this.y();
                } else {
                    H5GameActivity.this.y();
                    H5GameActivity.this.t();
                }
            }
        });
    }

    public void showInteractionAd() {
        if (t.d(this.w, this.s, this.t)) {
            try {
                runOnUiThread(new Runnable() { // from class: com.cmcm.cmgame.activity.H5GameActivity.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (H5GameActivity.this.r >= 100) {
                            if (H5GameActivity.this.z()) {
                                return;
                            }
                            H5GameActivity.this.u();
                        } else if (H5GameActivity.this.r <= 0) {
                            if (H5GameActivity.this.u()) {
                                return;
                            }
                            H5GameActivity.this.z();
                        } else if (ae.a(100) <= H5GameActivity.this.r) {
                            if (H5GameActivity.this.z()) {
                                return;
                            }
                            H5GameActivity.this.u();
                        } else {
                            if (H5GameActivity.this.u()) {
                                return;
                            }
                            H5GameActivity.this.z();
                        }
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean y() {
        com.cmcm.cmgame.a.a.b bVar = this.aNi;
        if (bVar != null) {
            bVar.a(com.cmcm.cmgame.gamedata.c.h(), this.p, this.w);
            return true;
        }
        String strF = com.cmcm.cmgame.gamedata.c.f();
        if (strF == null || strF.isEmpty()) {
            return false;
        }
        Log.d("gamesdk_h5gamepage", "loadInteractionAd data: ");
        if (this.aMW == null) {
            this.aMW = new com.cmcm.cmgame.a.a.d((ViewGroup) findViewById(com.cmcm.cmgame.l.d.image_ad_root));
        }
        try {
            this.aMW.a(strF, this.p, this.w);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean z() {
        com.cmcm.cmgame.a.a.b bVar = this.aNi;
        if (bVar != null) {
            bVar.a();
            return true;
        }
        com.cmcm.cmgame.a.a.d dVar = this.aMW;
        return dVar != null && dVar.a(this);
    }

    public void xH() {
        List<String> listB = ah.b(this.f2546a);
        if (listB == null || listB.size() == 0) {
            a((byte) 33);
            a("javascript:onAdShowSuccess()", (ValueCallback) null);
            xz();
        } else {
            a((byte) 31);
            p.a(this.f2546a, listB);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            com.cmcm.cmgame.a.a.d dVar = this.aMW;
            if (dVar != null && dVar.a()) {
                return true;
            }
            com.cmcm.cmgame.m.b();
            h();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public String getGameType() {
        return this.n;
    }

    public boolean xI() {
        return this.S;
    }

    String c() {
        return this.v;
    }

    public boolean xJ() {
        return this.u;
    }
}
