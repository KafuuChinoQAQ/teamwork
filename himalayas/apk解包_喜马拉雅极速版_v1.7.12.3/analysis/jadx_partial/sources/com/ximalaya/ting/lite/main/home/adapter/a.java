package com.ximalaya.ting.lite.main.home.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.home.fragment.HomeCalabashTypeListFragment;
import com.ximalaya.ting.lite.main.model.album.RecommendDiscoveryM;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a implements com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a<C0308a, ArrayList<RecommendDiscoveryM>> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private ArrayList<RecommendDiscoveryM> dpU = null;
    private BaseFragment2 dpV;
    private com.ximalaya.ting.lite.main.home.a dpW;
    private Context mContext;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeCalabashLineProvider.java", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 127);
    }

    public a(BaseFragment2 baseFragment2) {
        this.mContext = baseFragment2.eY();
        this.dpV = baseFragment2;
        this.dpW = new com.ximalaya.ting.lite.main.home.a(this.dpV);
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void bindViewDatas(C0308a c0308a, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c<ArrayList<RecommendDiscoveryM>> cVar, View view, int i) {
        com.ximalaya.ting.android.xmutil.d.d("HomeCalabashLineProvider", "首页糖葫芦+bingdViewDatas");
        if (cVar == null || cVar.object == null) {
            this.dpU = null;
            return;
        }
        this.dpU = cVar.object;
        if (c0308a.dpY.getAdapter() == null) {
            HomeCalabashtemGridAdapter homeCalabashtemGridAdapter = new HomeCalabashtemGridAdapter(this.mContext, new ArrayList());
            homeCalabashtemGridAdapter.a(new HomeCalabashtemGridAdapter.b() { // from class: com.ximalaya.ting.lite.main.home.adapter.a.1
                @Override // com.ximalaya.ting.lite.main.home.adapter.HomeCalabashtemGridAdapter.b
                public void a(View view2, com.ximalaya.ting.lite.main.home.viewmodel.a aVar, int i2) {
                    if (aVar == null) {
                        return;
                    }
                    if (aVar.viewType == com.ximalaya.ting.lite.main.home.viewmodel.a.ITEM_ALL) {
                        if (a.this.dpV != null) {
                            a.this.dpV.F(HomeCalabashTypeListFragment.l(a.this.dpU));
                            return;
                        }
                        return;
                    }
                    com.ximalaya.ting.lite.main.home.viewmodel.c cVar2 = new com.ximalaya.ting.lite.main.home.viewmodel.c();
                    cVar2.recommendDiscoveryM = aVar.recommendDiscoveryM;
                    a.this.dpW.a(view2, cVar2);
                }
            });
            c0308a.dpY.setNumColumns(5);
            c0308a.dpY.setAdapter((ListAdapter) homeCalabashtemGridAdapter);
        }
        ListAdapter adapter = c0308a.dpY.getAdapter();
        if (adapter instanceof HomeCalabashtemGridAdapter) {
            HomeCalabashtemGridAdapter homeCalabashtemGridAdapter2 = (HomeCalabashtemGridAdapter) adapter;
            homeCalabashtemGridAdapter2.H(awY());
            homeCalabashtemGridAdapter2.notifyDataSetChanged();
        }
    }

    private List<com.ximalaya.ting.lite.main.home.viewmodel.a> awY() {
        ArrayList arrayList = new ArrayList();
        ArrayList<RecommendDiscoveryM> arrayList2 = this.dpU;
        if (arrayList2 == null) {
            return arrayList;
        }
        int i = 0;
        if (arrayList2.size() <= 10) {
            while (i < this.dpU.size()) {
                com.ximalaya.ting.lite.main.home.viewmodel.a aVar = new com.ximalaya.ting.lite.main.home.viewmodel.a();
                aVar.recommendDiscoveryM = this.dpU.get(i);
                aVar.viewType = com.ximalaya.ting.lite.main.home.viewmodel.a.ITEM_NORMAL;
                arrayList.add(aVar);
                i++;
            }
            return arrayList;
        }
        while (i < 9) {
            com.ximalaya.ting.lite.main.home.viewmodel.a aVar2 = new com.ximalaya.ting.lite.main.home.viewmodel.a();
            aVar2.recommendDiscoveryM = this.dpU.get(i);
            aVar2.viewType = com.ximalaya.ting.lite.main.home.viewmodel.a.ITEM_NORMAL;
            arrayList.add(aVar2);
            i++;
        }
        com.ximalaya.ting.lite.main.home.viewmodel.a aVar3 = new com.ximalaya.ting.lite.main.home.viewmodel.a();
        RecommendDiscoveryM recommendDiscoveryM = new RecommendDiscoveryM();
        recommendDiscoveryM.setTitle("全部分类");
        aVar3.viewType = com.ximalaya.ting.lite.main.home.viewmodel.a.ITEM_ALL;
        aVar3.recommendDiscoveryM = recommendDiscoveryM;
        arrayList.add(aVar3);
        return arrayList;
    }

    static final View a(a aVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar2) {
        return layoutInflater.inflate(i, viewGroup);
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    public View getView(LayoutInflater layoutInflater, int i, ViewGroup viewGroup) {
        int i2 = com.ximalaya.ting.android.a.a.h.main_item_home_calabash_line;
        return (View) com.ximalaya.a.c.Hm().a(new b(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i2), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflater, org.a.b.a.b.pc(i2), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: dY, reason: merged with bridge method [inline-methods] */
    public C0308a buildHolder(View view) {
        return new C0308a(view);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.a$a, reason: collision with other inner class name */
    public class C0308a extends HolderAdapter.a {
        private GridView dpY;

        public C0308a(View view) {
            this.dpY = (GridView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_gv_calabash);
        }
    }
}
