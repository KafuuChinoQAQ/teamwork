package com.ximalaya.ting.lite.main.home.adapter;

import android.content.Context;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.home.fragment.HomeCategoryContentTabFragment;
import com.ximalaya.ting.lite.main.model.album.RecommendDiscoveryM;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class y implements com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a<a, ArrayList<RecommendDiscoveryM>> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private BaseFragment2 dpV;
    private com.ximalaya.ting.lite.main.home.a drl;
    private f drn;
    private Context mContext;
    private int drk = 4;
    private ArrayList<RecommendDiscoveryM> dpU = null;
    private List<com.ximalaya.ting.lite.main.home.viewmodel.a> drm = new ArrayList();

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendCategoryTanghuluProvider.java", y.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), TbsListener.ErrorCode.STARTDOWNLOAD_2);
    }

    public y(BaseFragment2 baseFragment2, f fVar) {
        this.mContext = baseFragment2.eY();
        this.dpV = baseFragment2;
        this.drn = fVar;
        this.drl = new com.ximalaya.ting.lite.main.home.a(baseFragment2);
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void bindViewDatas(a aVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c<ArrayList<RecommendDiscoveryM>> cVar, View view, int i) {
        List<com.ximalaya.ting.lite.main.home.viewmodel.a> listAwY;
        com.ximalaya.ting.android.xmutil.d.d("HomeCalabashLineProvider", "首页糖葫芦+bingdViewDatas");
        if (cVar == null || cVar.object == null) {
            this.dpU = null;
            return;
        }
        this.dpU = cVar.object;
        a(aVar);
        RecyclerView.a adapter = aVar.drr.getAdapter();
        if (adapter == null || (listAwY = awY()) == null || listAwY.size() <= 0) {
            return;
        }
        this.drm.clear();
        this.drm.addAll(listAwY);
        adapter.notifyDataSetChanged();
    }

    private void a(a aVar) {
        if (aVar.drr.getAdapter() != null) {
            return;
        }
        aVar.drr.setAdapter(new com.ximalaya.ting.lite.main.base.a.a<com.ximalaya.ting.lite.main.home.viewmodel.a>(this.mContext, this.drm) { // from class: com.ximalaya.ting.lite.main.home.adapter.y.1
            @Override // com.ximalaya.ting.lite.main.base.a.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(com.ximalaya.ting.lite.main.base.a.c cVar, com.ximalaya.ting.lite.main.home.viewmodel.a aVar2, int i, int i2) {
                y.this.a(cVar, aVar2, i, i2);
                AutoTraceHelper.a(cVar.itemView, "default", new AutoTraceHelper.DataWrap(i2, aVar2));
            }

            @Override // com.ximalaya.ting.lite.main.base.a.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int e(com.ximalaya.ting.lite.main.home.viewmodel.a aVar2, int i) {
                return com.ximalaya.ting.android.a.a.h.main_item_home_recommed_category_hot_tanghulu_rv_item;
            }
        });
        aVar.drr.setLayoutManager(new GridLayoutManager(this.mContext, this.drk));
        aVar.drr.setNestedScrollingEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ximalaya.ting.lite.main.base.a.c cVar, com.ximalaya.ting.lite.main.home.viewmodel.a aVar, int i, int i2) {
        RecommendDiscoveryM recommendDiscoveryM;
        if (aVar == null || (recommendDiscoveryM = aVar.recommendDiscoveryM) == null) {
            return;
        }
        cVar.O(com.ximalaya.ting.android.a.a.f.main_tv_item_title, recommendDiscoveryM.getTitle());
        cVar.b(new AnonymousClass2(aVar, recommendDiscoveryM));
        cVar.B(com.ximalaya.ting.android.a.a.f.main_iv_all, aVar.viewType == com.ximalaya.ting.lite.main.home.viewmodel.a.ITEM_ALL);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.y$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ com.ximalaya.ting.lite.main.home.viewmodel.a drp;
        final /* synthetic */ RecommendDiscoveryM drq;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendCategoryTanghuluProvider.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendCategoryTanghuluProvider$2", "android.view.View", "v", "", "void"), 114);
        }

        AnonymousClass2(com.ximalaya.ting.lite.main.home.viewmodel.a aVar, RecommendDiscoveryM recommendDiscoveryM) {
            this.drp = aVar;
            this.drq = recommendDiscoveryM;
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (anonymousClass2.drp.viewType == com.ximalaya.ting.lite.main.home.viewmodel.a.ITEM_ALL) {
                HomeCategoryContentTabFragment homeCategoryContentTabFragment = new HomeCategoryContentTabFragment();
                homeCategoryContentTabFragment.setArguments(HomeCategoryContentTabFragment.nM(y.this.getCategoryId()));
                y.this.dpV.F(homeCategoryContentTabFragment);
            } else {
                com.ximalaya.ting.lite.main.home.viewmodel.c cVar = new com.ximalaya.ting.lite.main.home.viewmodel.c();
                cVar.categoryId = y.this.getCategoryId();
                cVar.recommendDiscoveryM = anonymousClass2.drq;
                y.this.drl.a(view, cVar);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new z(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private List<com.ximalaya.ting.lite.main.home.viewmodel.a> awY() {
        ArrayList arrayList = new ArrayList();
        ArrayList<RecommendDiscoveryM> arrayList2 = this.dpU;
        if (arrayList2 == null) {
            return arrayList;
        }
        int size = arrayList2.size() <= 7 ? this.dpU.size() : 7;
        for (int i = 0; i < size; i++) {
            com.ximalaya.ting.lite.main.home.viewmodel.a aVar = new com.ximalaya.ting.lite.main.home.viewmodel.a();
            aVar.recommendDiscoveryM = this.dpU.get(i);
            aVar.viewType = com.ximalaya.ting.lite.main.home.viewmodel.a.ITEM_NORMAL;
            arrayList.add(aVar);
        }
        com.ximalaya.ting.lite.main.home.viewmodel.a aVar2 = new com.ximalaya.ting.lite.main.home.viewmodel.a();
        aVar2.viewType = com.ximalaya.ting.lite.main.home.viewmodel.a.ITEM_ALL;
        RecommendDiscoveryM recommendDiscoveryM = new RecommendDiscoveryM();
        recommendDiscoveryM.setTitle("全部");
        aVar2.recommendDiscoveryM = recommendDiscoveryM;
        arrayList.add(aVar2);
        return arrayList;
    }

    static final View a(y yVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    public View getView(LayoutInflater layoutInflater, int i, ViewGroup viewGroup) {
        int i2 = com.ximalaya.ting.android.a.a.h.main_item_home_recommed_category_hot_tanghulu;
        return (View) com.ximalaya.a.c.Hm().a(new aa(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i2), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflater, org.a.b.a.b.pc(i2), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
    }

    public int getCategoryId() {
        f fVar = this.drn;
        if (fVar != null) {
            return fVar.getCategoryId();
        }
        return -1;
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: ed, reason: merged with bridge method [inline-methods] */
    public a buildHolder(View view) {
        return new a(view);
    }

    public class a extends HolderAdapter.a {
        private RecyclerView drr;

        public a(View view) {
            this.drr = (RecyclerView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_rv);
        }
    }
}
