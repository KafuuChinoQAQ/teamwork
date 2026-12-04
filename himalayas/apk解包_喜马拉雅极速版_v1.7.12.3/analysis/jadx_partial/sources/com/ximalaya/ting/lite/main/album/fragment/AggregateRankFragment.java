package com.ximalaya.ting.lite.main.album.fragment;

import android.os.Bundle;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.astuetz.PagerSlidingTabStrip;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.model.rank.AggregateRankArgsModel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class AggregateRankFragment extends BaseFragment2 implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    public static int dhJ;
    private ViewPager Mk;
    private PagerSlidingTabStrip dhK;
    private com.ximalaya.ting.android.framework.adapter.c dhL;
    private ImageView dhM;
    public List<com.ximalaya.ting.lite.main.model.rank.c> dhN;
    private List<com.ximalaya.ting.android.framework.adapter.c.a> dhO;
    private AggregateRankArgsModel dhP;

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("AggregateRankFragment.java", AggregateRankFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.fragment.AggregateRankFragment", "android.view.View", "v", "", "void"), 297);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "AggregateRankFragment";
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nj() {
        return false;
    }

    static {
        ajc$preClinit();
        dhJ = 2;
    }

    public static Bundle a(AggregateRankArgsModel aggregateRankArgsModel) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("args_select_rank_model", aggregateRankArgsModel);
        return bundle;
    }

    public AggregateRankFragment() {
        super(true, 1, null);
        this.dhN = new ArrayList();
        this.dhO = new CopyOnWriteArrayList();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.dhP = (AggregateRankArgsModel) arguments.getParcelable("args_select_rank_model");
        }
        if (this.dhP == null) {
            this.dhP = new AggregateRankArgsModel();
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.dhK = (PagerSlidingTabStrip) findViewById(com.ximalaya.ting.android.a.a.f.main_tabs);
        this.Mk = (ViewPager) findViewById(com.ximalaya.ting.android.a.a.f.main_content);
        this.dhK.setTabPaddingLeftRight(com.ximalaya.ting.android.framework.g.b.d(eY(), 17.0f));
        PagerSlidingTabStrip pagerSlidingTabStrip = this.dhK;
        pagerSlidingTabStrip.setDisallowInterceptTouchEventView((ViewGroup) pagerSlidingTabStrip.getParent());
        this.dhM = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_iv_back);
        this.dhM.setOnClickListener(this);
        AutoTraceHelper.d(this.dhM, "");
        this.Mk.a(new ViewPager.e() { // from class: com.ximalaya.ting.lite.main.album.fragment.AggregateRankFragment.1
            @Override // android.support.v4.view.ViewPager.e
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.v4.view.ViewPager.e
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.v4.view.ViewPager.e
            public void onPageSelected(int i) {
                com.ximalaya.ting.android.xmutil.d.log("GroupRankonPageSelected" + i);
                if (AggregateRankFragment.this.IY() != null) {
                    if (i == 0) {
                        AggregateRankFragment.this.IY().setSlide(true);
                    } else {
                        AggregateRankFragment.this.IY().setSlide(false);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        avh();
    }

    private void avh() {
        a(BaseFragment.a.LOADING);
        android.support.v4.f.a aVar = new android.support.v4.f.a();
        aVar.put(com.ximalaya.ting.android.hybridview.e.a.a.cIf, String.valueOf(System.currentTimeMillis()));
        aVar.put("speed", "1");
        com.ximalaya.ting.lite.main.d.a.D(aVar, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.lite.main.model.rank.d>() { // from class: com.ximalaya.ting.lite.main.album.fragment.AggregateRankFragment.2
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final com.ximalaya.ting.lite.main.model.rank.d dVar) {
                if (AggregateRankFragment.this.IX()) {
                    AggregateRankFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.album.fragment.AggregateRankFragment.2.1
                        @Override // com.ximalaya.ting.android.framework.a.a
                        public void onReady() {
                            AggregateRankFragment.this.a(BaseFragment.a.OK);
                            com.ximalaya.ting.lite.main.model.rank.d dVar2 = dVar;
                            if (dVar2 == null || dVar2.aggregateRankList == null) {
                                AggregateRankFragment.this.a(BaseFragment.a.NETWOEKERROR);
                                return;
                            }
                            if (dVar.aggregateRankList.size() == 0) {
                                AggregateRankFragment.this.a(BaseFragment.a.NETWOEKERROR);
                                return;
                            }
                            AggregateRankFragment.this.dhN.clear();
                            AggregateRankFragment.this.dhO.clear();
                            AggregateRankFragment.this.a(dVar);
                            for (int i = 0; i < dVar.aggregateRankList.size() && i < AggregateRankFragment.dhJ; i++) {
                                com.ximalaya.ting.lite.main.model.rank.c cVar = dVar.aggregateRankList.get(i);
                                if (cVar != null && cVar.aggregateListConfig != null && cVar.rankGroups != null && cVar.rankGroups.size() != 0) {
                                    AggregateRankFragment.this.dhN.add(cVar);
                                    long j = cVar.aggregateListConfig.clusterType;
                                    AggregateRankFragment.this.dhO.add(new com.ximalaya.ting.android.framework.adapter.c.a(AggregateAlbumRankFragment.class, cVar.aggregateListConfig.aggregateName, AggregateAlbumRankFragment.n(j, j == AggregateRankFragment.this.dhP.selectClusterType ? AggregateRankFragment.this.dhP.selectRankingListId : -1L)));
                                }
                            }
                            if (AggregateRankFragment.this.dhO.size() != 0) {
                                AggregateRankFragment.this.dhL = new com.ximalaya.ting.android.framework.adapter.c(AggregateRankFragment.this.fa(), AggregateRankFragment.this.dhO);
                                AggregateRankFragment.this.dhK.setVisibility(AggregateRankFragment.this.dhO.size() < 2 ? 8 : 0);
                                AggregateRankFragment.this.dhK.setShouldExpand(AggregateRankFragment.this.dhO.size() < 5);
                                AggregateRankFragment.this.Mk.setAdapter(AggregateRankFragment.this.dhL);
                                AggregateRankFragment.this.dhK.setViewPager(AggregateRankFragment.this.Mk);
                                int i2 = 0;
                                for (int i3 = 0; i3 < AggregateRankFragment.this.dhN.size(); i3++) {
                                    com.ximalaya.ting.lite.main.model.rank.c cVar2 = dVar.aggregateRankList.get(i3);
                                    if (cVar2 != null && cVar2.aggregateListConfig != null && cVar2.rankGroups != null && cVar2.rankGroups.size() != 0 && cVar2.aggregateListConfig.clusterType == AggregateRankFragment.this.dhP.selectClusterType) {
                                        i2 = i3;
                                    }
                                }
                                AggregateRankFragment.this.Mk.setCurrentItem(i2);
                                if (AggregateRankFragment.this.IY() != null) {
                                    if (i2 == 0) {
                                        AggregateRankFragment.this.IY().setSlide(true);
                                        return;
                                    } else {
                                        AggregateRankFragment.this.IY().setSlide(false);
                                        return;
                                    }
                                }
                                return;
                            }
                            AggregateRankFragment.this.a(BaseFragment.a.NETWOEKERROR);
                        }
                    });
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                if (AggregateRankFragment.this.IX()) {
                    AggregateRankFragment.this.a(BaseFragment.a.NETWOEKERROR);
                    com.ximalaya.ting.android.framework.g.g.fz(str);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ximalaya.ting.lite.main.model.rank.d dVar) {
        if (dVar == null) {
            return;
        }
        if (this.dhP.selectClusterType <= 0 || this.dhP.selectRankClusterId <= 0 || this.dhP.selectRankingListId <= 0) {
            if (this.dhP.selectRankClusterId > 0 || this.dhP.selectRankingListId > 0) {
                for (int i = 0; i < dVar.aggregateRankList.size() && i < dhJ; i++) {
                    com.ximalaya.ting.lite.main.model.rank.c cVar = dVar.aggregateRankList.get(i);
                    if (cVar != null && cVar.aggregateListConfig != null && cVar.rankGroups != null && cVar.rankGroups.size() != 0) {
                        for (int i2 = 0; i2 < cVar.rankGroups.size(); i2++) {
                            com.ximalaya.ting.lite.main.model.rank.b bVar = cVar.rankGroups.get(i2);
                            if (bVar != null) {
                                if (this.dhP.selectRankingListId > 0 && this.dhP.selectRankingListId == bVar.rankingListId) {
                                    this.dhP.selectRankClusterId = bVar.rankClusterId;
                                    this.dhP.selectClusterType = cVar.aggregateListConfig.clusterType;
                                    break;
                                }
                                if (this.dhP.selectRankClusterId > 0 && this.dhP.selectRankClusterId == bVar.rankClusterId) {
                                    this.dhP.selectRankingListId = bVar.rankingListId;
                                    this.dhP.selectClusterType = cVar.aggregateListConfig.clusterType;
                                    break;
                                }
                            }
                        }
                        if (this.dhP.selectClusterType > 0) {
                            break;
                        }
                    }
                }
            }
            if (this.dhP.selectClusterType <= 0) {
                AggregateRankArgsModel aggregateRankArgsModel = this.dhP;
                aggregateRankArgsModel.selectRankClusterId = -1L;
                aggregateRankArgsModel.selectRankingListId = -1L;
            }
        }
    }

    public com.ximalaya.ting.lite.main.model.rank.c bz(long j) {
        for (int i = 0; i < this.dhN.size(); i++) {
            com.ximalaya.ting.lite.main.model.rank.c cVar = this.dhN.get(i);
            if (cVar != null && cVar.aggregateListConfig != null && cVar.aggregateListConfig.clusterType == j) {
                return cVar;
            }
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_aggregate_rank;
    }

    static final void a(AggregateRankFragment aggregateRankFragment, View view, org.a.a.a aVar) {
        if (view.getId() == com.ximalaya.ting.android.a.a.f.main_iv_back) {
            aggregateRankFragment.ID();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }
}
