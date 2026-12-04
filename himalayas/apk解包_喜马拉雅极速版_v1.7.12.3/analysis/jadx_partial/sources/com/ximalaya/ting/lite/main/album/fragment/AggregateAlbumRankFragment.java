package com.ximalaya.ting.lite.main.album.fragment;

import android.graphics.Color;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.album.adapter.AggregateAlbumRankAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AggregateAlbumRankFragment extends BaseFragment2 implements AdapterView.OnItemClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private RefreshLoadMoreListView bGW;
    private com.ximalaya.ting.lite.main.base.a.a<com.ximalaya.ting.lite.main.model.rank.b> dhB;
    private AggregateAlbumRankAdapter dhE;
    private RecyclerView dhz;
    private List<com.ximalaya.ting.lite.main.model.rank.b> dhA = new ArrayList();
    private long dhC = 0;
    private long dhD = 0;
    private boolean dhj = false;
    private int dgw = 1;
    private long dhh = -1;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("AggregateAlbumRankFragment.java", AggregateAlbumRankFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.album.fragment.AggregateAlbumRankFragment", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 289);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "AggregateAlbumRankFragment";
    }

    static /* synthetic */ int j(AggregateAlbumRankFragment aggregateAlbumRankFragment) {
        int i = aggregateAlbumRankFragment.dgw;
        aggregateAlbumRankFragment.dgw = i + 1;
        return i;
    }

    public static Bundle n(long j, long j2) {
        Bundle bundle = new Bundle();
        bundle.putLong("args_cluster_type", j);
        bundle.putLong("args_select_rank_list_Id", j2);
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.dhC = arguments.getLong("args_cluster_type", 0L);
            this.dhD = arguments.getLong("args_select_rank_list_Id", 0L);
        }
        this.dhz = (RecyclerView) findViewById(com.ximalaya.ting.android.a.a.f.main_rv_category);
        avd();
        this.bGW = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.a.a.f.main_list_rank);
        this.bGW.setOnRefreshLoadMoreListener(new com.ximalaya.ting.android.framework.view.refreshload.a() { // from class: com.ximalaya.ting.lite.main.album.fragment.AggregateAlbumRankFragment.1
            @Override // com.ximalaya.ting.android.framework.view.refreshload.a
            public void onRefresh() {
                AggregateAlbumRankFragment.this.dgw = 1;
                AggregateAlbumRankFragment.this.ave();
            }

            @Override // com.ximalaya.ting.android.framework.view.refreshload.a
            public void onMore() {
                AggregateAlbumRankFragment.this.ave();
            }
        });
        ((ListView) this.bGW.getRefreshableView()).setPadding(0, 0, 0, Ja().getDimensionPixelSize(com.ximalaya.ting.android.a.a.d.host_bottom_bar_height));
        ((ListView) this.bGW.getRefreshableView()).setClipToPadding(false);
        this.bGW.setOnItemClickListener(this);
        this.dhE = new AggregateAlbumRankAdapter((MainActivity) this.mActivity, null);
        this.bGW.setAdapter(this.dhE);
    }

    private void avd() {
        com.ximalaya.ting.lite.main.model.rank.b bVar;
        com.ximalaya.ting.lite.main.model.rank.c cVarBz;
        this.dhB = new com.ximalaya.ting.lite.main.base.a.a<com.ximalaya.ting.lite.main.model.rank.b>(this.mActivity, this.dhA) { // from class: com.ximalaya.ting.lite.main.album.fragment.AggregateAlbumRankFragment.2
            @Override // com.ximalaya.ting.lite.main.base.a.a
            public void a(com.ximalaya.ting.lite.main.base.a.c cVar, com.ximalaya.ting.lite.main.model.rank.b bVar2, int i, int i2) {
                cVar.O(com.ximalaya.ting.android.a.a.f.main_rank_category_title_item, bVar2.displayName);
                if (AggregateAlbumRankFragment.this.dhD == bVar2.rankingListId) {
                    cVar.cD(com.ximalaya.ting.android.a.a.f.main_rank_category_title_item_selected, 0);
                    cVar.cE(com.ximalaya.ting.android.a.a.f.main_rank_category_title_item, Color.parseColor("#111111"));
                    cVar.cC(com.ximalaya.ting.android.a.a.f.main_rank_category_title_item_layout, Color.parseColor("#ffffff"));
                } else {
                    cVar.cD(com.ximalaya.ting.android.a.a.f.main_rank_category_title_item_selected, 4);
                    cVar.cE(com.ximalaya.ting.android.a.a.f.main_rank_category_title_item, Color.parseColor("#666666"));
                    cVar.cC(com.ximalaya.ting.android.a.a.f.main_rank_category_title_item_layout, Color.parseColor("#f3f4f5"));
                }
                cVar.b(new AnonymousClass1(bVar2));
            }

            /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.album.fragment.AggregateAlbumRankFragment$2$1, reason: invalid class name */
            class AnonymousClass1 implements View.OnClickListener {
                private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
                final /* synthetic */ com.ximalaya.ting.lite.main.model.rank.b dhG;

                static {
                    ajc$preClinit();
                }

                private static void ajc$preClinit() {
                    org.a.b.b.b bVar = new org.a.b.b.b("AggregateAlbumRankFragment.java", AnonymousClass1.class);
                    ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.fragment.AggregateAlbumRankFragment$2$1", "android.view.View", "view", "", "void"), TbsListener.ErrorCode.DOWNLOAD_HAS_LOCAL_TBS_ERROR);
                }

                AnonymousClass1(com.ximalaya.ting.lite.main.model.rank.b bVar) {
                    this.dhG = bVar;
                }

                static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
                    if (com.ximalaya.ting.android.framework.g.q.KC().cV(view) && AggregateAlbumRankFragment.this.dhD != anonymousClass1.dhG.rankingListId) {
                        AggregateAlbumRankFragment.this.dhD = anonymousClass1.dhG.rankingListId;
                        AggregateAlbumRankFragment.this.dhB.notifyDataSetChanged();
                        AggregateAlbumRankFragment.this.dgw = 1;
                        AggregateAlbumRankFragment.this.ave();
                    }
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) throws Throwable {
                    org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
                    PluginAgent.aspectOf().onClick(aVarA);
                    com.ximalaya.a.f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
                }
            }

            @Override // com.ximalaya.ting.lite.main.base.a.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int e(com.ximalaya.ting.lite.main.model.rank.b bVar2, int i) {
                return com.ximalaya.ting.android.a.a.h.main_item_aggregate_rank_category_title;
            }
        };
        this.dhz.setAdapter(this.dhB);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mActivity);
        this.dhz.setLayoutManager(linearLayoutManager);
        this.dhA.clear();
        Fragment fragmentFc = fc();
        if ((fragmentFc instanceof AggregateRankFragment) && (cVarBz = ((AggregateRankFragment) fragmentFc).bz(this.dhC)) != null && cVarBz.rankGroups != null && cVarBz.rankGroups.size() > 0) {
            this.dhA.addAll(cVarBz.rankGroups);
            this.dhB.notifyDataSetChanged();
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= this.dhA.size()) {
                i2 = -1;
                break;
            }
            com.ximalaya.ting.lite.main.model.rank.b bVar2 = this.dhA.get(i2);
            if (bVar2 != null && this.dhD == bVar2.rankingListId) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 != -1) {
            i = i2;
        } else if (this.dhA.size() > 0 && (bVar = this.dhA.get(0)) != null) {
            this.dhD = bVar.rankingListId;
        }
        linearLayoutManager.dT(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        if (this.dhA.size() == 0) {
            this.dhz.setVisibility(4);
            a(BaseFragment.a.NOCONTENT);
        } else {
            ave();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ave() {
        if (this.dhj) {
            return;
        }
        this.dhj = true;
        HashMap map = new HashMap();
        map.put("device", "android");
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(this.mContext));
        map.put("pageId", String.valueOf(this.dgw));
        map.put("pageSize", "20");
        map.put("rankingListId", String.valueOf(this.dhD));
        map.put("speed", "1");
        com.ximalaya.ting.lite.main.d.a.E(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.lite.main.model.rank.e>() { // from class: com.ximalaya.ting.lite.main.album.fragment.AggregateAlbumRankFragment.3
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final com.ximalaya.ting.lite.main.model.rank.e eVar) {
                AggregateAlbumRankFragment.this.dhj = false;
                if (AggregateAlbumRankFragment.this.IX()) {
                    AggregateAlbumRankFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.album.fragment.AggregateAlbumRankFragment.3.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.ximalaya.ting.android.framework.a.a
                        public void onReady() {
                            if (AggregateAlbumRankFragment.this.IX()) {
                                AggregateAlbumRankFragment.this.a(BaseFragment.a.OK);
                                if (eVar == null) {
                                    AggregateAlbumRankFragment.this.avf();
                                    return;
                                }
                                AggregateAlbumRankFragment.this.dhh = eVar.totalCount;
                                if (eVar.list == null) {
                                    AggregateAlbumRankFragment.this.avf();
                                    return;
                                }
                                AggregateAlbumRankFragment.this.avg();
                                if (AggregateAlbumRankFragment.this.dgw == 1) {
                                    AggregateAlbumRankFragment.this.dhE.clear();
                                }
                                AggregateAlbumRankFragment.this.dhE.J(eVar.list);
                                if (AggregateAlbumRankFragment.this.dgw == 1) {
                                    ((ListView) AggregateAlbumRankFragment.this.bGW.getRefreshableView()).setSelection(0);
                                }
                                List<Album> listData = AggregateAlbumRankFragment.this.dhE.getListData();
                                if (listData != null) {
                                    if (listData.size() >= AggregateAlbumRankFragment.this.dhh) {
                                        AggregateAlbumRankFragment.this.bGW.dg(false);
                                    } else {
                                        AggregateAlbumRankFragment.j(AggregateAlbumRankFragment.this);
                                        AggregateAlbumRankFragment.this.bGW.dg(true);
                                    }
                                }
                            }
                        }
                    });
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                AggregateAlbumRankFragment.this.dhj = false;
                if (AggregateAlbumRankFragment.this.IX()) {
                    AggregateAlbumRankFragment.this.avf();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void avf() {
        List<Album> listData;
        AggregateAlbumRankAdapter aggregateAlbumRankAdapter = this.dhE;
        if (aggregateAlbumRankAdapter == null || (listData = aggregateAlbumRankAdapter.getListData()) == null || listData.size() != 0) {
            return;
        }
        a(BaseFragment.a.NETWOEKERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void avg() {
        List<Album> listData;
        AggregateAlbumRankAdapter aggregateAlbumRankAdapter = this.dhE;
        if (aggregateAlbumRankAdapter == null || (listData = aggregateAlbumRankAdapter.getListData()) == null || listData.size() != 0) {
            return;
        }
        a(BaseFragment.a.NOCONTENT);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_aggregate_album_rank;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final void a(AggregateAlbumRankFragment aggregateAlbumRankFragment, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
        if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
            int headerViewsCount = i - ((ListView) aggregateAlbumRankFragment.bGW.getRefreshableView()).getHeaderViewsCount();
            List<Album> listData = aggregateAlbumRankFragment.dhE.getListData();
            if (listData == null || listData.size() == 0 || headerViewsCount < 0 || headerViewsCount >= aggregateAlbumRankFragment.dhE.getCount()) {
                return;
            }
            Album album = aggregateAlbumRankFragment.dhE.getListData().get(headerViewsCount);
            if (album instanceof AlbumM) {
                AlbumM albumM = (AlbumM) album;
                com.ximalaya.ting.android.host.manager.z.a.a(albumM, 99, 13, albumM.getRecommentSrc(), albumM.getRecTrack(), -1, aggregateAlbumRankFragment.eY());
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        com.ximalaya.a.f.Hn().c(new b(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }
}
