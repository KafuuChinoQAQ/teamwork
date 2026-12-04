package com.ximalaya.ting.lite.main.home.fragment;

import android.os.Bundle;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.base.album.AlbumAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class HomeCategoryDetailFragment extends BaseFragment2 implements AdapterView.OnItemClickListener, com.ximalaya.ting.android.framework.view.refreshload.a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private RefreshLoadMoreListView bGW;
    private RelativeLayout djT;
    private AlbumAdapter dsY;
    private ImageView dsZ;
    private int dgw = 1;
    private boolean dhj = false;
    private String dso = "hot";
    private int dta = 0;
    private String dtb = "";
    private boolean djV = false;
    private int ddM = -1;
    private final com.ximalaya.ting.android.host.b.g.a dhn = new AnonymousClass2();

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeCategoryDetailFragment.java", HomeCategoryDetailFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.home.fragment.HomeCategoryDetailFragment", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 118);
    }

    static /* synthetic */ int d(HomeCategoryDetailFragment homeCategoryDetailFragment) {
        int i = homeCategoryDetailFragment.dgw;
        homeCategoryDetailFragment.dgw = i + 1;
        return i;
    }

    public static Bundle i(int i, int i2, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID, i);
        bundle.putInt("key_tab_keyword_id", i2);
        bundle.putString("key_tab_keyword_name", str);
        bundle.putBoolean("key_need_title_bar", true);
        return bundle;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void onRefresh() {
        refresh();
        com.ximalaya.ting.lite.main.e.a.P(this);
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
    static final void a(HomeCategoryDetailFragment homeCategoryDetailFragment, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
        if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
            int headerViewsCount = i - ((ListView) homeCategoryDetailFragment.bGW.getRefreshableView()).getHeaderViewsCount();
            List<Album> listData = homeCategoryDetailFragment.dsY.getListData();
            if (listData != null && headerViewsCount >= 0 && headerViewsCount < listData.size()) {
                Album album = listData.get(headerViewsCount);
                if (album instanceof AlbumM) {
                    AlbumM albumM = (AlbumM) album;
                    com.ximalaya.ting.android.host.manager.z.a.a(albumM, 2, 0, albumM.getRecommentSrc(), albumM.getRecTrack(), -1, homeCategoryDetailFragment.eY());
                }
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        com.ximalaya.a.f.Hn().c(new i(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.ddM = arguments.getInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID, -1);
            this.dta = arguments.getInt("key_tab_keyword_id", 0);
            this.dtb = arguments.getString("key_tab_keyword_name", "");
            this.djV = arguments.getBoolean("key_need_title_bar", false);
        }
        cM(this.djV);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.djT = (RelativeLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_title_bar);
        this.bGW = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.a.a.f.main_listview);
        this.dsY = new AlbumAdapter(this.mActivity, new ArrayList());
        axi();
        this.bGW.setAdapter(this.dsY);
        this.bGW.setOnRefreshLoadMoreListener(this);
        this.bGW.setOnItemClickListener(this);
        this.bGW.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryDetailFragment.1
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i) {
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                if (HomeCategoryDetailFragment.this.Nz() != null) {
                    HomeCategoryDetailFragment.this.Nz().dr(i > 12);
                }
            }
        });
        if (this.djV) {
            this.djT.setVisibility(0);
            setTitle(this.dtb);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryDetailFragment$2, reason: invalid class name */
    class AnonymousClass2 implements com.ximalaya.ting.android.host.b.g.a {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeCategoryDetailFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.fragment.HomeCategoryDetailFragment$2", "android.view.View", "v", "", "void"), 188);
        }

        AnonymousClass2() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (HomeCategoryDetailFragment.this.IH() && HomeCategoryDetailFragment.this.bGW != null) {
                ((ListView) HomeCategoryDetailFragment.this.bGW.getRefreshableView()).setSelection(0);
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
                com.ximalaya.a.f.Hn().b(new h(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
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
        axj();
    }

    private void axj() {
        HashMap map = new HashMap();
        map.put("calcDimension", this.dso);
        map.put("pageId", this.dgw + "");
        map.put("pageSize", "20");
        map.put("categoryId", this.ddM + "");
        if (this.dta > 0) {
            map.put(com.ximalaya.ting.lite.main.model.album.h.RECOMMEND_KEYWORD_ID, this.dta + "");
        }
        map.put("device", "android");
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(this.mContext));
        map.put("scale", "1");
        map.put("network", CommonRequestM.getInstanse().getNetWorkType());
        map.put("operator", com.ximalaya.ting.android.xmutil.f.eF(this.mContext) + "");
        map.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(this.mContext));
        map.put("appid", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
        }
        com.ximalaya.ting.android.host.util.n.H(map);
        com.ximalaya.ting.lite.main.d.a.o(com.ximalaya.ting.android.host.util.n.H(map), new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.lite.main.model.album.g>() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryDetailFragment.3
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final com.ximalaya.ting.lite.main.model.album.g gVar) {
                HomeCategoryDetailFragment.this.dhj = false;
                HomeCategoryDetailFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryDetailFragment.3.1
                    @Override // com.ximalaya.ting.android.framework.a.a
                    public void onReady() {
                        if (HomeCategoryDetailFragment.this.IX()) {
                            com.ximalaya.ting.lite.main.model.album.g gVar2 = gVar;
                            if (gVar2 == null || gVar2.getList() == null || gVar.getList().size() <= 0) {
                                HomeCategoryDetailFragment.this.bGW.setHasMoreNoFooterView(false);
                                if (HomeCategoryDetailFragment.this.dgw == 1) {
                                    HomeCategoryDetailFragment.this.a(BaseFragment.a.NOCONTENT);
                                    return;
                                }
                                return;
                            }
                            HomeCategoryDetailFragment.this.a(gVar);
                        }
                    }
                });
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                HomeCategoryDetailFragment.this.nt(str);
            }
        });
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_home_category_detail;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.ximalaya.ting.lite.main.model.album.g gVar) {
        a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryDetailFragment.4
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() {
                if (HomeCategoryDetailFragment.this.dgw == 1) {
                    HomeCategoryDetailFragment.this.dsY.clear();
                }
                HomeCategoryDetailFragment.this.a(BaseFragment.a.OK);
                if (gVar.getList() != null) {
                    List<Album> listData = HomeCategoryDetailFragment.this.dsY.getListData();
                    if (HomeCategoryDetailFragment.this.dgw == 1 && listData != null) {
                        listData.addAll(gVar.getList());
                    } else if (listData != null) {
                        listData.addAll(gVar.getList());
                        if (listData.size() <= 0) {
                            HomeCategoryDetailFragment.this.a(BaseFragment.a.NOCONTENT);
                            HomeCategoryDetailFragment.this.bGW.setHasMoreNoFooterView(false);
                            return;
                        }
                    }
                } else {
                    HomeCategoryDetailFragment.this.a(BaseFragment.a.NOCONTENT);
                    HomeCategoryDetailFragment.this.bGW.setHasMoreNoFooterView(false);
                }
                if (gVar.getMaxPageId() <= HomeCategoryDetailFragment.this.dgw) {
                    HomeCategoryDetailFragment.this.bGW.dg(false);
                } else {
                    HomeCategoryDetailFragment.d(HomeCategoryDetailFragment.this);
                    HomeCategoryDetailFragment.this.bGW.dg(true);
                }
            }
        });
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

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return this.dtb;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        if (!this.djV) {
            du(true);
        }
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
