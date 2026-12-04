package com.ximalaya.ting.lite.main.tab;

import android.animation.Animator;
import android.app.Activity;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.ximalaya.ting.android.framework.c.m;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.b.i;
import com.ximalaya.ting.android.host.b.k;
import com.ximalaya.ting.android.host.b.l;
import com.ximalaya.ting.android.host.c.j;
import com.ximalaya.ting.android.host.c.n;
import com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction;
import com.ximalaya.ting.android.host.manager.h;
import com.ximalaya.ting.android.host.manager.login.f;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.host.model.earn.FulliCoinRewardReqModel;
import com.ximalaya.ting.android.host.model.search.SearchHotWord;
import com.ximalaya.ting.android.host.util.e;
import com.ximalaya.ting.android.xmpushservice.g;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.history.HistoryFragment;
import com.ximalaya.ting.lite.main.home.fragment.HomeRecommendFragment;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class HomeFragment extends IMainFunctionAction.AbstractHomePageFragment implements View.OnClickListener, i, k<Boolean, List<SearchHotWord>>, l, com.ximalaya.ting.android.host.c.a.b {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static SimpleDateFormat bVm;
    private ViewPager Mk;
    private e bVl;
    private com.ximalaya.ting.lite.main.home.adapter.e dDG;
    private LinearLayout dDH;
    private TextView dDI;
    private ImageView dDJ;
    private ViewGroup dDK;
    private ViewGroup dDL;
    private TextView dDM;
    private ImageView dDN;
    private LottieAnimationView dDO;
    private TextView dDP;
    private boolean dDQ = false;
    private List<com.ximalaya.ting.android.framework.adapter.c.a> dhO = new CopyOnWriteArrayList();
    private View dxK;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeFragment.java", HomeFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.tab.HomeFragment", "android.view.View", "view", "", "void"), 277);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "HomeFragment";
    }

    @Override // com.ximalaya.ting.android.host.c.a.b
    public void RW() {
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void a(LoginInfoModelNew loginInfoModelNew, LoginInfoModelNew loginInfoModelNew2) {
    }

    @Override // com.ximalaya.ting.android.host.b.k
    public void t(int i, String str) {
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.Mk = (ViewPager) findViewById(com.ximalaya.ting.android.a.a.f.main_content);
        this.dDI = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_search);
        this.dDJ = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_iv_history);
        this.dDH = (LinearLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_ll_search);
        this.dxK = findViewById(com.ximalaya.ting.android.a.a.f.main_content_top_bar);
        this.dDK = (ViewGroup) findViewById(com.ximalaya.ting.android.a.a.f.main_rl_hour_award);
        this.dDL = (ViewGroup) findViewById(com.ximalaya.ting.android.a.a.f.main_layout_hour_award_tip);
        this.dDM = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_hour_award_tip);
        this.dDN = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_iv_hour_award);
        this.dDO = (LottieAnimationView) findViewById(com.ximalaya.ting.android.a.a.f.main_lottie_home_hour_award);
        this.dDP = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_hour_text);
        if (m.but) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.dxK.getLayoutParams();
            layoutParams.topMargin += com.ximalaya.ting.android.framework.g.b.cq(this.mContext);
            this.dxK.setLayoutParams(layoutParams);
        }
        axh();
        if (getView() != null) {
            getView().postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.tab.HomeFragment.1
                @Override // java.lang.Runnable
                public void run() {
                    if (HomeFragment.this.IX()) {
                        m.c(HomeFragment.this.getWindow(), false);
                    }
                }
            }, 500L);
        }
        j.Re().a(this);
        com.ximalaya.ting.android.host.manager.a.c.SH().a(this);
        if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            this.dDO.a(new Animator.AnimatorListener() { // from class: com.ximalaya.ting.lite.main.tab.HomeFragment.2
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    com.ximalaya.ting.android.host.manager.login.e.log("时段动画==onAnimationStart");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    com.ximalaya.ting.android.host.manager.login.e.log("时段动画==onAnimationEnd");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    com.ximalaya.ting.android.host.manager.login.e.log("时段动画==onAnimationCancel");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                    com.ximalaya.ting.android.host.manager.login.e.log("时段动画==onAnimationRepeat");
                }
            });
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (h.Su().Sx()) {
            return;
        }
        requestPermission();
    }

    private void requestPermission() {
        final FragmentActivity fragmentActivityEY = eY();
        if (fragmentActivityEY instanceof MainActivity) {
            b(new Runnable() { // from class: com.ximalaya.ting.lite.main.tab.HomeFragment.3
                @Override // java.lang.Runnable
                public void run() {
                    h hVarSu = h.Su();
                    if (hVarSu.Sy()) {
                        hVarSu.Sz();
                        final boolean bool = com.ximalaya.ting.android.configurecenter.d.Hu().getBool("ximalaya_lite", "locationSwitch", false);
                        Activity activity = fragmentActivityEY;
                        com.ximalaya.ting.lite.main.view.c.b(activity, (MainActivity) activity, new LinkedHashMap<String, Integer>() { // from class: com.ximalaya.ting.lite.main.tab.HomeFragment.3.1
                            {
                                put("android.permission.WRITE_EXTERNAL_STORAGE", Integer.valueOf(com.ximalaya.ting.android.host.a.h.host_deny_perm_sdcard));
                                put("android.permission.READ_PHONE_STATE", Integer.valueOf(com.ximalaya.ting.android.host.a.h.host_deny_perm_read_phone_state));
                                if (bool) {
                                    put("android.permission.ACCESS_COARSE_LOCATION", Integer.valueOf(com.ximalaya.ting.android.a.a.i.host_deny_perm_local));
                                    put("android.permission.ACCESS_FINE_LOCATION", Integer.valueOf(com.ximalaya.ting.android.a.a.i.host_deny_perm_local));
                                }
                            }
                        }, new IMainFunctionAction.b() { // from class: com.ximalaya.ting.lite.main.tab.HomeFragment.3.2
                            @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.b
                            public void MW() {
                                if (!g.asf().asg()) {
                                    g.asf().a(HomeFragment.this.mContext, com.ximalaya.ting.android.opensdk.httputil.b.akQ().LF());
                                }
                                f.dK(HomeFragment.this.mContext);
                            }

                            @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.b
                            public void v(Map<String, Integer> map) {
                                f.dK(HomeFragment.this.mContext);
                            }
                        });
                    }
                }
            }, 3000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        aAR();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        du(true);
        m.c(getWindow(), false);
        super.IJ();
        if (this.dDQ) {
            gx(true);
        } else {
            LottieAnimationView lottieAnimationView = this.dDO;
            if (lottieAnimationView != null && lottieAnimationView.isAnimating()) {
                this.dDO.ro();
            }
        }
        aAV();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        LottieAnimationView lottieAnimationView = this.dDO;
        if (lottieAnimationView == null || !lottieAnimationView.isAnimating()) {
            return;
        }
        this.dDO.ro();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_lite_home_page;
    }

    static final void a(HomeFragment homeFragment, View view, org.a.a.a aVar) {
        if (q.KC().cV(view)) {
            int id = view.getId();
            if (id == com.ximalaya.ting.android.a.a.f.main_ll_search) {
                BaseFragment baseFragmentA = com.ximalaya.ting.android.host.manager.bundleframework.route.a.j.UX().UY() != null ? com.ximalaya.ting.android.host.manager.bundleframework.route.a.j.UX().UY().a(1, -1, null) : null;
                if (baseFragmentA != null) {
                    homeFragment.F(baseFragmentA);
                    return;
                }
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_iv_history) {
                homeFragment.F(HistoryFragment.d(true, false, true));
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_rl_hour_award) {
                if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
                    com.ximalaya.ting.android.host.manager.a.c.dd(homeFragment.mContext);
                    return;
                }
                if (homeFragment.dDQ) {
                    homeFragment.aAT();
                    return;
                }
                String strRx = com.ximalaya.ting.android.host.c.m.Rs().Rx();
                if (!TextUtils.isEmpty(strRx)) {
                    homeFragment.nQ(strRx);
                } else {
                    homeFragment.aAT();
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private void axh() {
        this.dDH.setOnClickListener(this);
        AutoTraceHelper.a(this.dDH, "default", "");
        this.dDJ.setOnClickListener(this);
        AutoTraceHelper.a(this.dDJ, "default", "");
        this.dDK.setOnClickListener(this);
        AutoTraceHelper.a(this.dDK, "default", "");
    }

    private void aAR() {
        this.dhO.clear();
        this.dhO.add(new com.ximalaya.ting.android.framework.adapter.c.a(HomeRecommendFragment.class, "推荐", null));
        this.dDG = new com.ximalaya.ting.lite.main.home.adapter.e(fa(), this.dhO);
        this.Mk.setAdapter(this.dDG);
    }

    @Override // com.ximalaya.ting.android.host.b.l
    public void kd(int i) {
        if (com.ximalaya.ting.android.host.manager.bundleframework.route.a.j.UX().UZ() != null) {
            com.ximalaya.ting.android.host.manager.bundleframework.route.a.j.UX().UZ().a(i, this);
        }
    }

    @Override // com.ximalaya.ting.android.host.b.l
    public void QQ() {
        if (com.ximalaya.ting.android.host.manager.bundleframework.route.a.j.UX().UZ() != null) {
            com.ximalaya.ting.android.host.manager.bundleframework.route.a.j.UX().UZ().a(com.ximalaya.ting.lite.main.b.a.ayc(), this);
        }
    }

    @Override // com.ximalaya.ting.android.host.b.k
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void l(Boolean bool, List<SearchHotWord> list) {
        if (IX() && IH() && !com.ximalaya.ting.android.host.util.a.l.c(list)) {
            com.ximalaya.ting.lite.main.view.e.c(this.dDI, "搜索节目");
        }
    }

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.AbstractHomePageFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void onRefresh() {
        ViewPager viewPager;
        com.ximalaya.ting.android.xmutil.d.d("HomeFragment", "home触发刷新");
        com.ximalaya.ting.lite.main.home.adapter.e eVar = this.dDG;
        if (eVar == null || (viewPager = this.Mk) == null) {
            return;
        }
        Fragment fragmentJl = eVar.jl(viewPager.getCurrentItem());
        if (fragmentJl instanceof BaseFragment) {
            ((BaseFragment) fragmentJl).onRefresh();
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        j.Re().b(this);
        com.ximalaya.ting.android.host.manager.a.c.SH().b(this);
        RZ();
    }

    private void aF(long j) {
        RZ();
        if (this.bVl == null) {
            this.bVl = new e(0L, 1000L) { // from class: com.ximalaya.ting.lite.main.tab.HomeFragment.4
                @Override // com.ximalaya.ting.android.host.util.e
                public void onTick(long j2) {
                    if (HomeFragment.this.dDP != null && HomeFragment.this.IH()) {
                        if (HomeFragment.bVm == null) {
                            SimpleDateFormat unused = HomeFragment.bVm = new SimpleDateFormat("mm:ss", Locale.getDefault());
                        }
                        try {
                            HomeFragment.this.dDP.setText(HomeFragment.bVm.format(Long.valueOf(j2)));
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }

                @Override // com.ximalaya.ting.android.host.util.e
                public void onFinish() {
                    HomeFragment.this.dDQ = true;
                    HomeFragment homeFragment = HomeFragment.this;
                    homeFragment.gx(homeFragment.IH());
                }
            };
        }
        int iNextInt = new Random().nextInt(10) + 1;
        com.ximalaya.ting.android.host.manager.login.e.log("随机时间=" + iNextInt);
        this.bVl.aR(j + ((long) (iNextInt * 1000)));
        aAS();
        this.dDQ = false;
        this.bVl.Zm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gx(boolean z) {
        if (IX()) {
            this.dDN.setVisibility(4);
            this.dDP.setVisibility(4);
            this.dDP.setText("");
            this.dDO.setVisibility(0);
            this.dDO.setProgress(0.0f);
            if (z) {
                this.dDO.rl();
            } else {
                this.dDO.ro();
            }
        }
    }

    private void aAS() {
        if (IX()) {
            this.dDN.setVisibility(0);
            this.dDP.setVisibility(0);
            this.dDO.setVisibility(4);
            this.dDO.setProgress(0.0f);
            this.dDO.ro();
        }
    }

    private void RZ() {
        e eVar = this.bVl;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    private void aAT() {
        n nVarRy = n.Ry();
        FulliCoinRewardReqModel fulliCoinRewardReqModel = new FulliCoinRewardReqModel();
        fulliCoinRewardReqModel.ballType = 7;
        nVarRy.c(fulliCoinRewardReqModel, new com.ximalaya.ting.android.host.c.a.c() { // from class: com.ximalaya.ting.lite.main.tab.HomeFragment.5
            @Override // com.ximalaya.ting.android.host.c.a.c
            public void a(int i, com.ximalaya.ting.android.host.model.earn.n nVar) {
                HomeFragment.this.dDQ = false;
                com.ximalaya.ting.android.host.c.m.Rs().Rw();
                if (HomeFragment.this.IX()) {
                    com.ximalaya.ting.android.host.c.m.Rs().Ru();
                    com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.lite.main.tab.HomeFragment.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (HomeFragment.this.IX()) {
                                HomeFragment.this.aAU();
                            }
                        }
                    }, 150L);
                }
            }

            @Override // com.ximalaya.ting.android.host.c.a.c
            public void a(int i, String str, com.ximalaya.ting.android.host.model.earn.n nVar) {
                if (HomeFragment.this.IX()) {
                    String strRx = com.ximalaya.ting.android.host.c.m.Rs().Rx();
                    if (!TextUtils.isEmpty(strRx)) {
                        HomeFragment.this.nQ(strRx);
                    }
                    if (HomeFragment.this.dDQ) {
                        HomeFragment.this.aAU();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aAU() {
        this.dDK.setVisibility(0);
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            this.dDQ = true;
            gx(true);
            RZ();
            aAV();
            return;
        }
        long jRt = com.ximalaya.ting.android.host.c.m.Rs().Rt();
        if (jRt <= 0) {
            this.dDQ = true;
            gx(true);
        } else {
            this.dDQ = false;
            aF(jRt);
        }
        aAV();
    }

    void aAV() {
        if (!IH() && this.dDK.getVisibility() == 0) {
            new com.ximalaya.ting.android.xmtrace.g.j().nl(11708).mO("exposure").bj(com.ximalaya.ting.android.host.xdcs.a.b.MODULE_TYPE, "timePrizeEntrance").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, this.dDQ ? "领取" : "整点奖励").ath();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nQ(String str) {
        if (TextUtils.isEmpty(str) || this.dDL.getVisibility() == 0) {
            return;
        }
        this.dDM.setText(str);
        this.dDL.setVisibility(0);
        com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.lite.main.tab.HomeFragment.6
            @Override // java.lang.Runnable
            public void run() {
                if (HomeFragment.this.dDL != null) {
                    HomeFragment.this.dDL.setVisibility(8);
                }
            }
        }, 3000L);
    }

    @Override // com.ximalaya.ting.android.host.c.a.b
    public void RV() {
        if (IX()) {
            aAU();
        }
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void a(LoginInfoModelNew loginInfoModelNew) {
        aAU();
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void b(LoginInfoModelNew loginInfoModelNew) {
        aAU();
    }
}
