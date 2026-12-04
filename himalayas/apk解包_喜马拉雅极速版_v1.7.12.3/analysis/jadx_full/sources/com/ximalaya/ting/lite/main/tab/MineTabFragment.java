package com.ximalaya.ting.lite.main.tab;

import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.c.m;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.framework.view.image.RoundImageView;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.manager.c.p;
import com.ximalaya.ting.android.host.manager.c.t;
import com.ximalaya.ting.android.host.manager.c.w;
import com.ximalaya.ting.android.host.model.ad.i;
import com.ximalaya.ting.android.host.model.ad.o;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.g;
import com.ximalaya.ting.lite.main.customize.SimpleCustomizeFragment;
import com.ximalaya.ting.lite.main.download.DownloadedAlbumListFragment;
import com.ximalaya.ting.lite.main.history.HistoryFragment;
import com.ximalaya.ting.lite.main.home.adapter.j;
import com.ximalaya.ting.lite.main.setting.SettingFragment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MineTabFragment extends BaseFragment2 implements View.OnClickListener, com.ximalaya.ting.lite.main.c.a.InterfaceC0304a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private FrameLayout dEA;
    private View dEB;
    private com.ximalaya.ting.lite.main.c.b.a dEC;
    private String dED;
    private boolean dEE;
    private long dEF;
    private View dEc;
    private View dEd;
    private TextView dEe;
    private TextView dEf;
    private RoundImageView dEg;
    private TextView dEh;
    private ImageView dEi;
    private TextView dEj;
    private TextView dEk;
    private TextView dEl;
    private LinearLayout dEm;
    private LinearLayout dEn;
    private LinearLayout dEo;
    private LinearLayout dEp;
    private ImageView dEq;
    private LinearLayout dEr;
    private View dEs;
    private ImageView dEt;
    private TextView dEu;
    private View dEv;
    private View dEw;
    private final ArrayList<Object<o>> dEx;
    private j dEy;
    private ScrollView dEz;
    private TextView don;
    private TTAdNative dtV;
    private com.ximalaya.ting.lite.main.model.a.a dwu;
    private LayoutInflater lb;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("MineTabFragment.java", MineTabFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.tab.MineTabFragment", "android.view.View", "v", "", "void"), 549);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "MineTab";
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nj() {
        return false;
    }

    public MineTabFragment() {
        super(false, null);
        this.dEx = new ArrayList<>();
        this.dEE = true;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.dEC = new com.ximalaya.ting.lite.main.c.b.a(this);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.lb = LayoutInflater.from(this.mContext);
        this.dEc = findViewById(com.ximalaya.ting.android.a.a.f.main_mine_page_content_layout);
        this.dEd = findViewById(com.ximalaya.ting.android.a.a.f.main_login_layout);
        this.dEe = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_btn_login);
        this.dEf = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_login_tip);
        this.dEg = (RoundImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_iv_my_anchor);
        this.dEh = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_my_nickname);
        this.dEi = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_iv_vip_sign);
        this.dEt = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_iv_mine_banner);
        this.dEs = findViewById(com.ximalaya.ting.android.a.a.f.main_money_coin_all_layout);
        this.dEr = (LinearLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_ll_money_and_earn_entrance);
        this.dEv = findViewById(com.ximalaya.ting.android.a.a.f.main_money_layout);
        this.dEw = findViewById(com.ximalaya.ting.android.a.a.f.main_coin_layout);
        this.dEu = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_money_number);
        this.don = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_coin_number);
        this.dEl = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_contact_qq_group);
        this.dEz = (ScrollView) findViewById(com.ximalaya.ting.android.a.a.f.main_mine_scrollview);
        this.dEA = (FrameLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_ad_fra);
        this.dEB = findViewById(com.ximalaya.ting.android.a.a.f.main_setting_big_line);
        this.dEj = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_feedback);
        this.dEk = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_setting);
        this.dEm = (LinearLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_ll_my_subscribe);
        this.dEn = (LinearLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_ll_play_history);
        this.dEo = (LinearLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_ll_my_download);
        this.dEp = (LinearLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_ll_my_favourite_listen);
        this.dEq = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_iv_vip_resource);
        this.dEy = new j(eY(), "sub_personal_center_large");
        this.dtV = TTAdSdk.getAdManager().createAdNative(this.mActivity);
        this.dEt.setOnClickListener(this);
        AutoTraceHelper.a(this.dEt, "default", "");
        this.dEd.setOnClickListener(this);
        AutoTraceHelper.a(this.dEd, "default", "");
        this.dEv.setOnClickListener(this);
        AutoTraceHelper.a(this.dEv, "default", "");
        this.dEw.setOnClickListener(this);
        AutoTraceHelper.a(this.dEw, "default", "");
        this.dEj.setOnClickListener(this);
        AutoTraceHelper.a(this.dEj, "default", "");
        this.dEk.setOnClickListener(this);
        AutoTraceHelper.a(this.dEk, "default", "");
        this.dEm.setOnClickListener(this);
        this.dEn.setOnClickListener(this);
        this.dEo.setOnClickListener(this);
        this.dEp.setOnClickListener(this);
        this.dEq.setOnClickListener(this);
        this.dEC.LH();
        if (m.but) {
            this.dEc.setPadding(0, com.ximalaya.ting.android.framework.g.b.cq(this.mContext), 0, 0);
        }
        int iCm = com.ximalaya.ting.android.framework.g.b.cm(this.mContext);
        int iD = com.ximalaya.ting.android.framework.g.b.d(this.mContext, 20.0f);
        int iD2 = com.ximalaya.ting.android.framework.g.b.d(this.mContext, 15.0f);
        int i = iCm - (iD * 2);
        int i2 = (i * 62) / 335;
        ViewGroup.LayoutParams layoutParams = this.dEt.getLayoutParams();
        if (layoutParams != null) {
            com.ximalaya.ting.android.xmutil.d.d("MineTabFragment", "设置banner的宽度和高度");
            layoutParams.width = i;
            layoutParams.height = i2;
            this.dEt.setLayoutParams(layoutParams);
        }
        int i3 = iCm - (iD2 * 2);
        int i4 = (i3 * 44) / 345;
        ViewGroup.LayoutParams layoutParams2 = this.dEq.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = i3;
            layoutParams2.height = i4;
            this.dEq.setLayoutParams(layoutParams2);
        }
    }

    private void f(final FrameLayout frameLayout) {
        if (this.dEE) {
            this.dEF = System.currentTimeMillis();
            final long j = this.dEF;
            com.ximalaya.ting.android.host.manager.c.b.b(new t() { // from class: com.ximalaya.ting.lite.main.tab.MineTabFragment.1
                @Override // com.ximalaya.ting.android.host.manager.c.t
                public boolean Tk() {
                    return (MineTabFragment.this.dtV == null || j != MineTabFragment.this.dEF || MineTabFragment.this.dEy == null || MineTabFragment.this.lb == null || !MineTabFragment.this.IX()) ? false : true;
                }

                @Override // com.ximalaya.ting.android.host.manager.c.t
                public void a(int i, final w wVar) {
                    MineTabFragment.this.dtV.loadFeedAd(new AdSlot.Builder().setCodeId(com.ximalaya.ting.android.host.manager.c.a.b.TM().s("sub_personal_center_large", Advertis.AD_SOURCE_CSJ)).setSupportDeepLink(false).setImageAcceptedSize(640, 320).setAdCount(1).build(), new TTAdNative.FeedAdListener() { // from class: com.ximalaya.ting.lite.main.tab.MineTabFragment.1.1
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
                    MineTabFragment.this.b(advertis, (TTFeedAd) obj, frameLayout);
                    return frameLayout;
                }

                @Override // com.ximalaya.ting.android.host.manager.c.t
                public boolean Tm() {
                    return Tk();
                }

                @Override // com.ximalaya.ting.android.host.manager.c.t
                public void e(Advertis advertis) {
                    MineTabFragment.this.b(advertis, (TTFeedAd) null, frameLayout);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Advertis advertis, TTFeedAd tTFeedAd, FrameLayout frameLayout) {
        j.a aVarBuildHolder;
        if (frameLayout.getVisibility() != 0) {
            frameLayout.setVisibility(0);
        }
        View childAt = frameLayout.getChildAt(0);
        o oVar = new o(advertis);
        oVar.setFeedAd(tTFeedAd);
        if (childAt != null && (childAt.getTag(com.ximalaya.ting.android.a.a.f.main_ad_flag) instanceof j.a)) {
            aVarBuildHolder = (j.a) childAt.getTag(com.ximalaya.ting.android.a.a.f.main_ad_flag);
            this.dEy.bindViewDatas(aVarBuildHolder, new com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c<>(oVar, 0), childAt, 0);
        } else {
            childAt = this.dEy.getView(this.lb, 0, frameLayout);
            aVarBuildHolder = this.dEy.buildHolder(childAt);
            childAt.setTag(com.ximalaya.ting.android.a.a.f.main_ad_flag, aVarBuildHolder);
            frameLayout.addView(childAt);
        }
        this.dEy.bindViewDatas(aVarBuildHolder, new com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c<>(oVar, 0), childAt, 0);
        this.dEy.f(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.tab.MineTabFragment.2
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(com.ximalaya.ting.android.host.model.l.c cVar) {
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            this.dEd.setVisibility(8);
            this.dEg.setVisibility(0);
            this.dEh.setVisibility(0);
            this.dEi.setVisibility((cVar == null || !cVar.isVip) ? 4 : 0);
            if (cVar != null) {
                h.bZ(this.mContext).a(this.dEg, cVar.mobileSmallLogo, com.ximalaya.ting.android.a.a.e.main_profile_img_userheah);
                this.dEh.setText(cVar.nickname);
            }
            if (cVar != null && cVar.vipResourceInfo != null && !TextUtils.isEmpty(cVar.vipResourceInfo.buttonContent)) {
                h.bZ(eY()).a(this.dEq, cVar.vipResourceInfo.buttonContent, -1, -1);
                this.dEq.setVisibility(0);
                new g.j().nl(12735).mO("exposure").bj(com.ximalaya.ting.android.host.xdcs.a.b.MODULE_TYPE, "vipTips").ath();
            }
        } else {
            this.dEd.setVisibility(0);
            this.dEg.setVisibility(8);
            this.dEh.setVisibility(8);
            this.dEq.setVisibility(8);
            this.dEi.setVisibility(8);
        }
        if (cVar != null && cVar.vipResourceInfo != null) {
            this.dED = cVar.vipResourceInfo.url;
        }
        String strAyk = com.ximalaya.ting.lite.main.c.a.a.ayj().ayk();
        if (!TextUtils.isEmpty(strAyk)) {
            this.dEl.setText(strAyk);
            this.dEl.setVisibility(0);
            this.dEl.setTextIsSelectable(true);
        } else {
            this.dEl.setVisibility(8);
        }
        this.dwu = com.ximalaya.ting.lite.main.c.a.a.ayj().ayl();
        com.ximalaya.ting.lite.main.model.a.a aVar = this.dwu;
        if (aVar != null && aVar.isCanShowBanner()) {
            this.dEt.setVisibility(0);
            h.bZ(eY()).a(this.dEt, this.dwu.bannerImageUrl, -1, -1);
        } else {
            this.dEt.setVisibility(8);
        }
        com.ximalaya.ting.lite.main.model.a.a aVar2 = this.dwu;
        if (aVar2 != null && aVar2.isCanShowBalance()) {
            if (this.dEr.getVisibility() != 0) {
                this.dEr.setVisibility(0);
            }
            if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
                aAZ();
                aAY();
                return;
            } else {
                this.dEu.setText(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                this.don.setText(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                return;
            }
        }
        if (this.dEr.getVisibility() != 8) {
            this.dEr.setVisibility(8);
        }
    }

    private void aAY() {
        com.ximalaya.ting.lite.main.d.a.j(new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.lite.main.tab.MineTabFragment.3
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(String str) {
                if (MineTabFragment.this.IX() && !TextUtils.isEmpty(str) && com.ximalaya.ting.android.host.manager.a.c.SI() && MineTabFragment.this.dEs.getVisibility() == 0) {
                    MineTabFragment.this.dEu.setText(str);
                }
            }
        });
    }

    private void aAZ() {
        com.ximalaya.ting.lite.main.d.a.i(new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.lite.main.tab.MineTabFragment.4
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(String str) {
                if (MineTabFragment.this.IX() && !TextUtils.isEmpty(str) && com.ximalaya.ting.android.host.manager.a.c.SI() && MineTabFragment.this.dEs.getVisibility() == 0) {
                    MineTabFragment.this.don.setText(str);
                }
            }
        });
    }

    private void aBa() {
        F(HistoryFragment.d(true, false, true));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        ayn();
    }

    private void aBb() {
        com.ximalaya.ting.lite.main.d.a.d(null, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.l.c>() { // from class: com.ximalaya.ting.lite.main.tab.MineTabFragment.5
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final com.ximalaya.ting.android.host.model.l.c cVar) {
                if (MineTabFragment.this.IX()) {
                    MineTabFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.tab.MineTabFragment.5.1
                        @Override // com.ximalaya.ting.android.framework.a.a
                        public void onReady() {
                            if (MineTabFragment.this.IX()) {
                                MineTabFragment.this.c(cVar);
                            }
                        }
                    });
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                if (MineTabFragment.this.IX()) {
                    MineTabFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.tab.MineTabFragment.5.2
                        @Override // com.ximalaya.ting.android.framework.a.a
                        public void onReady() {
                            if (MineTabFragment.this.IX()) {
                                MineTabFragment.this.c((com.ximalaya.ting.android.host.model.l.c) null);
                            }
                        }
                    });
                }
            }
        });
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_tab_mine;
    }

    static final void a(MineTabFragment mineTabFragment, View view, org.a.a.a aVar) {
        if (q.KC().cV(view)) {
            int id = view.getId();
            if (com.ximalaya.ting.android.a.a.f.main_tv_setting == id) {
                mineTabFragment.F(new SettingFragment());
                return;
            }
            if (com.ximalaya.ting.android.a.a.f.main_login_layout == id) {
                com.ximalaya.ting.android.host.manager.a.c.H(mineTabFragment.mContext, 1);
                return;
            }
            if (com.ximalaya.ting.android.a.a.f.main_tv_feedback == id) {
                com.ximalaya.ting.android.host.manager.m.a.WA();
                return;
            }
            if (com.ximalaya.ting.android.a.a.f.main_iv_mine_banner == id) {
                com.ximalaya.ting.lite.main.model.a.a aVar2 = mineTabFragment.dwu;
                if (aVar2 != null) {
                    l.a(mineTabFragment, aVar2.bannerJumpUrl, view);
                    return;
                }
                return;
            }
            if (com.ximalaya.ting.android.a.a.f.main_money_layout == id) {
                if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
                    Bundle bundle = new Bundle();
                    com.ximalaya.ting.android.host.manager.login.b.f(bundle, "要想富，先登录");
                    com.ximalaya.ting.android.host.manager.a.c.a(mineTabFragment.mContext, 0, bundle);
                    return;
                } else {
                    com.ximalaya.ting.lite.main.model.a.a aVar3 = mineTabFragment.dwu;
                    if (aVar3 != null) {
                        l.a(mineTabFragment, aVar3.cashUrl, view);
                        return;
                    }
                    return;
                }
            }
            if (com.ximalaya.ting.android.a.a.f.main_coin_layout == id) {
                if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
                    Bundle bundle2 = new Bundle();
                    com.ximalaya.ting.android.host.manager.login.b.f(bundle2, "要想富，先登录");
                    com.ximalaya.ting.android.host.manager.a.c.a(mineTabFragment.mContext, 0, bundle2);
                    return;
                } else {
                    com.ximalaya.ting.lite.main.model.a.a aVar4 = mineTabFragment.dwu;
                    if (aVar4 != null) {
                        l.a(mineTabFragment, aVar4.coinUrl, view);
                        return;
                    }
                    return;
                }
            }
            if (com.ximalaya.ting.android.a.a.f.main_ll_my_subscribe == id) {
                FragmentActivity fragmentActivityEY = mineTabFragment.eY();
                if (fragmentActivityEY instanceof MainActivity) {
                    ((MainActivity) fragmentActivityEY).E(null);
                    return;
                }
                return;
            }
            if (com.ximalaya.ting.android.a.a.f.main_ll_play_history == id) {
                mineTabFragment.aBa();
                return;
            }
            if (com.ximalaya.ting.android.a.a.f.main_ll_my_download == id) {
                mineTabFragment.F(new DownloadedAlbumListFragment());
                return;
            }
            if (com.ximalaya.ting.android.a.a.f.main_ll_my_favourite_listen == id) {
                mineTabFragment.F(SimpleCustomizeFragment.r(true, false));
                return;
            }
            if (com.ximalaya.ting.android.a.a.f.main_iv_vip_resource == id) {
                if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
                    com.ximalaya.ting.android.host.manager.a.c.H(mineTabFragment.mContext, 0);
                } else {
                    if (TextUtils.isEmpty(mineTabFragment.dED)) {
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("extra_url", mineTabFragment.dED);
                    mineTabFragment.a(NativeHybridFragment.H(bundle3), (View) null, 0, 0);
                    new g.j().nl(12736).mO(com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK).bj("currPage", "navMe").bj("currModule", "vipTips").ath();
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        ayn();
        f(this.dEA);
        this.dEC.ayn();
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            com.ximalaya.ting.lite.main.c.a.b.i(eY());
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.dEA == null || !IX()) {
            return;
        }
        this.dEA.removeAllViews();
    }

    private void ayn() {
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            aBb();
        } else {
            c((com.ximalaya.ting.android.host.model.l.c) null);
        }
    }
}
