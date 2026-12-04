package com.ximalaya.ting.lite.main.album.adapter;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListView;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.b.g;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.model.rank.e;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RankAlbumListFragment extends BaseFragment2 implements AdapterView.OnItemClickListener, com.ximalaya.ting.android.framework.view.refreshload.a, com.ximalaya.ting.android.opensdk.b.c<e> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static String dhd;
    private static String dhe;
    private static String dhf;
    private RefreshLoadMoreListView bGW;
    private RankAlbumAdapter dhg;
    private long dhi;
    private String dhl;
    private int dgw = 1;
    private long dhh = -1;
    private boolean dhj = false;
    private boolean dhk = true;
    private String dhm = "RankAlbumListFragment";
    private g.a dhn = new AnonymousClass3();

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("RankAlbumListFragment.java", RankAlbumListFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.album.adapter.RankAlbumListFragment", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:itemId", "", "void"), 211);
    }

    static {
        ajc$preClinit();
        dhd = "key_rank_list_id";
        dhe = "key_tab_name";
        dhf = "key_rank_title";
    }

    public static Bundle b(long j, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putLong(dhd, j);
        bundle.putString(dhe, str);
        bundle.putString(dhf, str2);
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.dhi = arguments.getLong(dhd);
            this.dhl = arguments.getString(dhf, "");
            this.dhm = arguments.getString(dhe, "RankAlbumListFragment");
        }
        this.bGW = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.a.a.f.main_listview);
        this.bGW.setOnRefreshLoadMoreListener(this);
        ((ListView) this.bGW.getRefreshableView()).setPadding(0, 0, 0, Ja().getDimensionPixelSize(com.ximalaya.ting.android.a.a.d.host_bottom_bar_height));
        ((ListView) this.bGW.getRefreshableView()).setClipToPadding(false);
        this.bGW.setOnItemClickListener(this);
        this.bGW.a(new AbsListView.OnScrollListener() { // from class: com.ximalaya.ting.lite.main.album.adapter.RankAlbumListFragment.1
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i) {
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                if (RankAlbumListFragment.this.Nz() != null) {
                    RankAlbumListFragment.this.Nz().dr(i > 12);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        if (this.dhj) {
            return;
        }
        this.dhj = true;
        HashMap map = new HashMap();
        map.put("device", "android");
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(this.mContext));
        map.put("pageId", String.valueOf(this.dgw));
        map.put("pageSize", "20");
        map.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(eY()));
        map.put("rankingListId", String.valueOf(this.dhi));
        if (this.dgw == 1 && this.dhk) {
            a(BaseFragment.a.LOADING);
        }
        map.put("speed", "1");
        com.ximalaya.ting.lite.main.d.a.z(map, this);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_rank_album;
    }

    @Override // com.ximalaya.ting.android.opensdk.b.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onSuccess(final e eVar) {
        if (IX()) {
            a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.album.adapter.RankAlbumListFragment.2
                @Override // com.ximalaya.ting.android.framework.a.a
                public void onReady() {
                    if (RankAlbumListFragment.this.IX()) {
                        RankAlbumListFragment.this.dhk = false;
                        RankAlbumListFragment.this.a(BaseFragment.a.OK);
                        e eVar2 = eVar;
                        if (eVar2 != null) {
                            RankAlbumListFragment.this.dhh = eVar2.totalCount;
                        }
                        e eVar3 = eVar;
                        if (eVar3 == null || eVar3.list == null || eVar.list.isEmpty()) {
                            if (RankAlbumListFragment.this.dgw == 1) {
                                if (RankAlbumListFragment.this.dhg != null) {
                                    RankAlbumListFragment.this.dhg.clear();
                                }
                                RankAlbumListFragment.this.a(BaseFragment.a.NOCONTENT);
                            }
                        } else if (RankAlbumListFragment.this.dhg != null) {
                            if (RankAlbumListFragment.this.dgw == 1) {
                                RankAlbumListFragment.this.dhg.clear();
                            }
                            RankAlbumListFragment.this.dhg.J(eVar.list);
                        } else {
                            RankAlbumListFragment rankAlbumListFragment = RankAlbumListFragment.this;
                            rankAlbumListFragment.dhg = new RankAlbumAdapter((MainActivity) rankAlbumListFragment.mActivity, null);
                            if (TextUtils.equals(RankAlbumListFragment.this.dhl, "总榜")) {
                                RankAlbumListFragment.this.dhg.setType(2);
                            }
                            RankAlbumListFragment.this.bGW.setAdapter(RankAlbumListFragment.this.dhg);
                            RankAlbumListFragment.this.dhg.J(eVar.list);
                        }
                        RankAlbumListFragment.this.dhj = false;
                        if (RankAlbumListFragment.this.dhh > (RankAlbumListFragment.this.dhg != null ? RankAlbumListFragment.this.dhg.getCount() : 0)) {
                            RankAlbumListFragment.this.bGW.dg(true);
                        } else {
                            RankAlbumListFragment.this.bGW.dg(false);
                        }
                    }
                }
            });
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.b.c
    public void onError(int i, String str) {
        this.dhj = false;
        this.dhk = false;
        if (IX()) {
            if (this.dgw == 1) {
                RankAlbumAdapter rankAlbumAdapter = this.dhg;
                if (rankAlbumAdapter != null) {
                    rankAlbumAdapter.clear();
                }
                this.bGW.dg(true);
                this.bGW.setHasMoreNoFooterView(false);
                a(BaseFragment.a.NETWOEKERROR);
                return;
            }
            com.ximalaya.ting.android.framework.g.g.fz(str);
            this.bGW.dg(true);
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void onRefresh() {
        this.dgw = 1;
        RefreshLoadMoreListView refreshLoadMoreListView = this.bGW;
        if (refreshLoadMoreListView != null) {
            refreshLoadMoreListView.setFooterViewVisible(0);
        }
        loadData();
    }

    @Override // com.ximalaya.ting.android.framework.view.refreshload.a
    public void onMore() {
        this.dgw++;
        loadData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final void a(RankAlbumListFragment rankAlbumListFragment, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
        if (q.KC().cV(view)) {
            int headerViewsCount = i - ((ListView) rankAlbumListFragment.bGW.getRefreshableView()).getHeaderViewsCount();
            List<Album> listData = rankAlbumListFragment.dhg.getListData();
            if (listData == null || listData.size() == 0 || headerViewsCount < 0 || headerViewsCount >= rankAlbumListFragment.dhg.getCount()) {
                return;
            }
            Album album = rankAlbumListFragment.dhg.getListData().get(headerViewsCount);
            if (album instanceof AlbumM) {
                AlbumM albumM = (AlbumM) album;
                com.ximalaya.ting.android.host.manager.z.a.a(albumM, 99, 13, albumM.getRecommentSrc(), albumM.getRecTrack(), -1, rankAlbumListFragment.eY());
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        f.Hn().c(new b(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        this.bGy = 38547;
        super.IJ();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (Nz() != null) {
            Nz().a(this.dhn);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.album.adapter.RankAlbumListFragment$3, reason: invalid class name */
    class AnonymousClass3 implements g.a {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("RankAlbumListFragment.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.adapter.RankAlbumListFragment$3", "android.view.View", "v", "", "void"), 247);
        }

        AnonymousClass3() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            if (RankAlbumListFragment.this.bGW == null) {
                return;
            }
            ((ListView) RankAlbumListFragment.this.bGW.getRefreshableView()).setSelection(0);
        }

        @Override // com.ximalaya.ting.android.host.b.g.a
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            boolean z = this instanceof View.OnClickListener;
            if (z) {
                PluginAgent.aspectOf().onClick(aVarA);
            }
            if (z) {
                f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        if (Nz() != null) {
            Nz().b(this.dhn);
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return this.dhm;
    }
}
