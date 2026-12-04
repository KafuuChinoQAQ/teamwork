package com.ximalaya.ting.lite.main.home.adapter;

import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.model.album.RecommendDiscoveryM;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class g implements com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a<a, List<RecommendDiscoveryM>> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private BaseFragment2 dqe;
    private com.ximalaya.ting.lite.main.home.a dqf;
    private int dqg;
    private int dqh;
    private int dqi;
    private int dqj;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommedRankOneKeyProvider.java", g.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 151);
    }

    public g(BaseFragment2 baseFragment2) {
        this.dqg = 0;
        this.dqh = 0;
        this.dqi = 0;
        this.dqj = 0;
        this.dqe = baseFragment2;
        this.dqf = new com.ximalaya.ting.lite.main.home.a(baseFragment2);
        FragmentActivity fragmentActivityEY = baseFragment2.eY();
        int iCm = com.ximalaya.ting.android.framework.g.b.cm(fragmentActivityEY) - com.ximalaya.ting.android.framework.g.b.d(fragmentActivityEY, 32.0f);
        this.dqg = iCm;
        this.dqh = (int) (this.dqg * 0.1632653f);
        this.dqi = (iCm - com.ximalaya.ting.android.framework.g.b.d(fragmentActivityEY, 11.0f)) / 2;
        this.dqj = (int) (this.dqi * 0.33734939f);
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void bindViewDatas(a aVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c<List<RecommendDiscoveryM>> cVar, View view, int i) {
        List<RecommendDiscoveryM> list;
        com.ximalaya.ting.android.xmutil.d.d("HomeRecommedRankOneKeyProvider", "HomeRecommedRankOneKeyProvider--bindview");
        if (cVar == null || (list = cVar.object) == null || list.size() == 0) {
            return;
        }
        com.ximalaya.ting.android.xmutil.d.d("HomeRecommedRankOneKeyProvider", "HomeRecommedRankOneKeyProvider--1==" + list.size());
        RecommendDiscoveryM recommendDiscoveryM = list.get(0);
        if (recommendDiscoveryM == null) {
            return;
        }
        RecommendDiscoveryM recommendDiscoveryM2 = list.size() > 1 ? list.get(1) : null;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(recommendDiscoveryM, recommendDiscoveryM2);
        if (recommendDiscoveryM2 != null) {
            ViewGroup.LayoutParams layoutParams = aVar.dqq.getLayoutParams();
            layoutParams.width = this.dqi;
            layoutParams.height = this.dqj;
            aVar.dqq.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = aVar.dqp.getLayoutParams();
            layoutParams2.width = this.dqi;
            layoutParams2.height = this.dqj;
            aVar.dqp.setLayoutParams(layoutParams2);
            aVar.dqn.setVisibility(8);
            aVar.dqo.setVisibility(0);
            aVar.dqq.setOnClickListener(anonymousClass1);
            aVar.dqp.setOnClickListener(anonymousClass1);
            com.ximalaya.ting.android.framework.c.h.bZ(this.dqe.eY()).a(aVar.dqp, recommendDiscoveryM.getCoverPath(), -1, -1);
            com.ximalaya.ting.android.framework.c.h.bZ(this.dqe.eY()).a(aVar.dqq, recommendDiscoveryM2.getCoverPath(), -1, -1);
            AutoTraceHelper.a(aVar.dqq, "default", recommendDiscoveryM2);
            AutoTraceHelper.a(aVar.dqp, "default", recommendDiscoveryM2);
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = aVar.dqn.getLayoutParams();
        layoutParams3.width = this.dqg;
        layoutParams3.height = this.dqh;
        aVar.dqn.setLayoutParams(layoutParams3);
        aVar.dqn.setVisibility(0);
        aVar.dqo.setVisibility(8);
        aVar.dqn.setOnClickListener(anonymousClass1);
        com.ximalaya.ting.android.framework.c.h.bZ(this.dqe.eY()).a(aVar.dqn, recommendDiscoveryM.getCoverPath(), -1, -1);
        AutoTraceHelper.a(aVar.dqn, "default", recommendDiscoveryM);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.g$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ RecommendDiscoveryM dqk;
        final /* synthetic */ RecommendDiscoveryM dql;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommedRankOneKeyProvider.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommedRankOneKeyProvider$1", "android.view.View", "v", "", "void"), 88);
        }

        AnonymousClass1(RecommendDiscoveryM recommendDiscoveryM, RecommendDiscoveryM recommendDiscoveryM2) {
            this.dqk = recommendDiscoveryM;
            this.dql = recommendDiscoveryM2;
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            int id = view.getId();
            if (id == com.ximalaya.ting.android.a.a.f.main_iv_one_rank || id == com.ximalaya.ting.android.a.a.f.main_iv_two_rank) {
                com.ximalaya.ting.lite.main.home.viewmodel.c cVar = new com.ximalaya.ting.lite.main.home.viewmodel.c();
                cVar.recommendDiscoveryM = anonymousClass1.dqk;
                g.this.dqf.a(view, cVar);
            } else {
                if (id != com.ximalaya.ting.android.a.a.f.main_iv_two_onekey || anonymousClass1.dql == null) {
                    return;
                }
                com.ximalaya.ting.lite.main.home.viewmodel.c cVar2 = new com.ximalaya.ting.lite.main.home.viewmodel.c();
                cVar2.recommendDiscoveryM = anonymousClass1.dql;
                g.this.dqf.a(view, cVar2);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new h(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    static final View a(g gVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    public View getView(LayoutInflater layoutInflater, int i, ViewGroup viewGroup) {
        int i2 = com.ximalaya.ting.android.a.a.h.main_item_home_recommed_rank_onekey_item;
        return (View) com.ximalaya.a.c.Hm().a(new i(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i2), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflater, org.a.b.a.b.pc(i2), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: dZ, reason: merged with bridge method [inline-methods] */
    public a buildHolder(View view) {
        return new a(view);
    }

    class a extends HolderAdapter.a {
        private ImageView dqn;
        private LinearLayout dqo;
        private ImageView dqp;
        private ImageView dqq;

        public a(View view) {
            this.dqn = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_one_rank);
            this.dqo = (LinearLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ll_two);
            this.dqp = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_two_rank);
            this.dqq = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_two_onekey);
        }
    }
}
