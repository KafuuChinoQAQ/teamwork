package com.ximalaya.ting.lite.main.home.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.tencent.bugly.Bugly;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.base.album.AlbumAdapter;
import com.ximalaya.ting.lite.main.home.viewmodel.HomeGuessYouLikeViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class HomeGuessYouLikeListFragment extends BaseFragment2 implements AdapterView.OnItemClickListener, com.ximalaya.ting.android.framework.view.refreshload.a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private RefreshLoadMoreListView bGW;
    private AlbumAdapter dsY;
    private ImageView dsZ;
    private HomeGuessYouLikeViewModel dtq;
    private int dgw = 1;
    private boolean dhj = false;
    private List<Album> albumList = new ArrayList();
    private final com.ximalaya.ting.android.host.b.g.a dhn = new AnonymousClass2();

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeGuessYouLikeListFragment.java", HomeGuessYouLikeListFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.home.fragment.HomeGuessYouLikeListFragment", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 86);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "HomeGuessYouLikeListFragment";
    }

    public static Bundle a(HomeGuessYouLikeViewModel homeGuessYouLikeViewModel) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_guess_you_like_viewmodel", homeGuessYouLikeViewModel);
        return bundle;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void onRefresh() {
        refresh();
    }

    private void refresh() {
        this.dgw = 1;
        RefreshLoadMoreListView refreshLoadMoreListView = this.bGW;
        if (refreshLoadMoreListView != null) {
            refreshLoadMoreListView.setFooterViewVisible(0);
        }
        loadData();
    }

    @Override // com.ximalaya.ting.android.framework.view.refreshload.a
    public void onMore() {
        loadData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final void a(HomeGuessYouLikeListFragment homeGuessYouLikeListFragment, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
        if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
            int headerViewsCount = i - ((ListView) homeGuessYouLikeListFragment.bGW.getRefreshableView()).getHeaderViewsCount();
            List<Album> listData = homeGuessYouLikeListFragment.dsY.getListData();
            if (listData != null && headerViewsCount >= 0 && headerViewsCount < listData.size()) {
                Album album = listData.get(headerViewsCount);
                if (album instanceof AlbumM) {
                    AlbumM albumM = (AlbumM) album;
                    com.ximalaya.ting.android.host.manager.z.a.a(albumM, 2, 0, albumM.getRecommentSrc(), albumM.getRecTrack(), -1, homeGuessYouLikeListFragment.eY());
                }
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        com.ximalaya.a.f.Hn().c(new n(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.dtq = (HomeGuessYouLikeViewModel) arguments.getParcelable("key_guess_you_like_viewmodel");
        }
        if (this.dtq == null) {
            this.dtq = new HomeGuessYouLikeViewModel();
            this.dtq.title = "猜你喜欢";
        }
        if (TextUtils.isEmpty(this.dtq.title)) {
            this.dtq.title = "猜你喜欢";
        }
        cM(true);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.bGW = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.a.a.f.main_listview);
        this.dsY = new AlbumAdapter(this.mActivity, this.albumList);
        axi();
        this.bGW.setAdapter(this.dsY);
        this.bGW.setOnRefreshLoadMoreListener(this);
        this.bGW.setOnItemClickListener(this);
        this.bGW.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeGuessYouLikeListFragment.1
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i) {
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                if (HomeGuessYouLikeListFragment.this.Nz() != null) {
                    HomeGuessYouLikeListFragment.this.Nz().dr(i > 12);
                }
            }
        });
        setTitle(this.dtq.title);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.fragment.HomeGuessYouLikeListFragment$2, reason: invalid class name */
    class AnonymousClass2 implements com.ximalaya.ting.android.host.b.g.a {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeGuessYouLikeListFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.fragment.HomeGuessYouLikeListFragment$2", "android.view.View", "v", "", "void"), 151);
        }

        AnonymousClass2() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (HomeGuessYouLikeListFragment.this.IH() && HomeGuessYouLikeListFragment.this.bGW != null) {
                ((ListView) HomeGuessYouLikeListFragment.this.bGW.getRefreshableView()).setSelection(0);
            }
        }

        @Override // com.ximalaya.ting.android.host.b.g.a
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            boolean z = this instanceof View.OnClickListener;
            if (z) {
                PluginAgent.aspectOf().onClick(aVarA);
            }
            if (z) {
                com.ximalaya.a.f.Hn().b(new m(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void axi() {
        LinearLayout linearLayout = new LinearLayout(eY());
        linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        linearLayout.setGravity(17);
        this.dsZ = new ImageView(eY());
        this.dsZ.setPadding(0, com.ximalaya.ting.android.framework.g.b.d(this.mContext, 30.0f), 0, 0);
        this.dsZ.setImageResource(com.ximalaya.ting.android.a.a.e.main_bg_meta_nocontent);
        linearLayout.addView(this.dsZ);
        this.dsZ.setVisibility(8);
        ((ListView) this.bGW.getRefreshableView()).addFooterView(linearLayout);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        AlbumAdapter albumAdapter;
        if (this.dhj) {
            return;
        }
        if (IX() && (albumAdapter = this.dsY) != null && albumAdapter.getCount() == 0) {
            a(BaseFragment.a.LOADING);
        }
        this.dhj = true;
        axo();
    }

    private void axo() {
        HashMap map = new HashMap();
        map.put("useRecommendModel", Bugly.SDK_IS_DEV);
        map.put("categoryId", this.dtq.categoryId + "");
        map.put(com.ximalaya.ting.lite.main.model.album.h.RECOMMEND_KEYWORD_ID, this.dtq.keywordId + "");
        map.put("pageId", this.dgw + "");
        map.put("pageSize", "20");
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.MODULE_TYPE, this.dtq.moduleType + "");
        map.put("personalRecSubType", this.dtq.personalRecSubType);
        com.ximalaya.ting.lite.main.d.a.t(com.ximalaya.ting.android.host.util.n.H(map), new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.lite.main.model.album.g>() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeGuessYouLikeListFragment.3
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final com.ximalaya.ting.lite.main.model.album.g gVar) {
                HomeGuessYouLikeListFragment.this.dhj = false;
                HomeGuessYouLikeListFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeGuessYouLikeListFragment.3.1
                    @Override // com.ximalaya.ting.android.framework.a.a
                    public void onReady() {
                        if (HomeGuessYouLikeListFragment.this.IX()) {
                            HomeGuessYouLikeListFragment.this.a(BaseFragment.a.OK);
                            com.ximalaya.ting.lite.main.model.album.g gVar2 = gVar;
                            if (gVar2 == null || gVar2.getList() == null || gVar.getList().size() <= 0) {
                                HomeGuessYouLikeListFragment.this.bGW.setHasMoreNoFooterView(false);
                                List<Album> listData = HomeGuessYouLikeListFragment.this.dsY.getListData();
                                if (listData == null || listData.size() == 0) {
                                    HomeGuessYouLikeListFragment.this.a(BaseFragment.a.NOCONTENT);
                                    return;
                                }
                                return;
                            }
                            HomeGuessYouLikeListFragment.this.a(gVar);
                        }
                    }
                });
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                HomeGuessYouLikeListFragment.this.nt(str);
            }
        });
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_home_category_detail_guess_you_like;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ximalaya.ting.lite.main.model.album.g gVar) {
        List<Album> listData;
        List<AlbumM> list = gVar.getList();
        if (list == null || list.size() == 0 || (listData = this.dsY.getListData()) == null) {
            return;
        }
        if (this.dgw == 1) {
            listData.clear();
        }
        listData.addAll(gVar.getList());
        int maxPageId = gVar.getMaxPageId();
        int i = this.dgw;
        if (maxPageId > i) {
            this.dgw = i + 1;
            this.bGW.dg(true);
        } else {
            this.bGW.dg(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nt(String str) {
        this.dhj = false;
        if (IX()) {
            if (this.dgw == 1) {
                this.dsY.clear();
                this.bGW.dg(true);
                this.bGW.setHasMoreNoFooterView(false);
                a(BaseFragment.a.NETWOEKERROR);
                return;
            }
            com.ximalaya.ting.android.framework.g.g.fz(str);
            this.bGW.dg(true);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void Nv() {
        RefreshLoadMoreListView refreshLoadMoreListView = this.bGW;
        if (refreshLoadMoreListView != null) {
            refreshLoadMoreListView.setMode(PullToRefreshBase.Mode.DISABLED);
            this.bGW.setHasMoreNoFooterView(false);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void Nu() {
        RefreshLoadMoreListView refreshLoadMoreListView = this.bGW;
        if (refreshLoadMoreListView != null) {
            refreshLoadMoreListView.setMode(PullToRefreshBase.Mode.PULL_FROM_START);
        }
        AlbumAdapter albumAdapter = this.dsY;
        if (albumAdapter != null) {
            albumAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (Nz() != null) {
            Nz().a(this.dhn);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        if (Nz() != null) {
            Nz().b(this.dhn);
        }
    }
}
