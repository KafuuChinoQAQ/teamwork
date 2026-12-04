package com.ximalaya.ting.lite.main.home.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.home.adapter.HomeRecommendAdapter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class HomeCategoryRecommendFragment extends BaseFragment2 implements com.ximalaya.ting.android.opensdk.player.service.c, com.ximalaya.ting.lite.main.home.b.a.InterfaceC0310a, com.ximalaya.ting.lite.main.home.manager.d.b<com.ximalaya.ting.lite.main.model.album.i> {
    private ListView TK;
    private int ddM;
    private final com.ximalaya.ting.android.host.b.g.a dhn;
    private com.ximalaya.ting.lite.main.home.manager.d<com.ximalaya.ting.lite.main.model.album.i> dsB;
    private RefreshLoadMoreListView dtg;
    private com.ximalaya.ting.lite.main.home.manager.f dth;
    private HomeRecommendAdapter dti;
    private com.ximalaya.ting.lite.main.model.album.b dtj;
    private boolean dtk;
    private String dtl;
    private boolean dtm;

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "HomeCategoryRecommendFragment";
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kl() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Km() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kn() {
    }

    @Override // com.ximalaya.ting.lite.main.home.manager.d.b
    public Fragment axd() {
        return this;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void bK(int i, int i2) {
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void dc(View view) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void jp(int i) {
    }

    @Override // com.ximalaya.ting.lite.main.home.b.a.InterfaceC0310a, com.ximalaya.ting.lite.main.home.manager.d.b
    public /* synthetic */ Activity getActivity() {
        return super.eY();
    }

    public static HomeCategoryRecommendFragment Q(int i, String str) {
        Bundle bundle = new Bundle();
        HomeCategoryRecommendFragment homeCategoryRecommendFragment = new HomeCategoryRecommendFragment();
        bundle.putInt("key_category_id", i);
        bundle.putString("key_category_title", str);
        homeCategoryRecommendFragment.setArguments(bundle);
        return homeCategoryRecommendFragment;
    }

    public HomeCategoryRecommendFragment() {
        super(true, 2, null);
        this.ddM = -1;
        this.dtl = "喜马拉雅";
        this.dtm = true;
        this.dhn = new AnonymousClass6();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.ddM = arguments.getInt("key_category_id", -1);
            this.dtl = arguments.getString("key_category_title", "");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        setTitle(this.dtl);
        this.dtg = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.a.a.f.main_listview);
        this.dtg.setSendScrollListener(false);
        this.dtg.setIsShowLoadingLabel(true);
        this.dtg.setMode(PullToRefreshBase.Mode.PULL_FROM_START);
        this.dtg.setOnRefreshLoadMoreListener(new com.ximalaya.ting.android.framework.view.refreshload.a() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryRecommendFragment.1
            @Override // com.ximalaya.ting.android.framework.view.refreshload.a
            public void onRefresh() {
                HomeCategoryRecommendFragment.this.axk();
                com.ximalaya.ting.android.xmutil.d.d("HomeCategoryRecommendFragment===", "下拉刷新了");
            }

            @Override // com.ximalaya.ting.android.framework.view.refreshload.a
            public void onMore() {
                com.ximalaya.ting.android.xmutil.d.d("HomeCategoryRecommendFragment===", "加载更多了");
                HomeCategoryRecommendFragment.this.axm();
            }
        });
        this.TK = (ListView) this.dtg.getRefreshableView();
        this.TK.setFocusable(false);
        this.TK.setFocusableInTouchMode(false);
        this.TK.setDividerHeight(0);
        this.dtg.a(new AbsListView.OnScrollListener() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryRecommendFragment.2
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i) {
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                if (HomeCategoryRecommendFragment.this.Nz() != null) {
                    HomeCategoryRecommendFragment.this.Nz().dr(i > 5);
                }
            }
        });
        if (eY() != null && !eY().isFinishing()) {
            this.TK.setPadding(0, 0, 0, com.ximalaya.ting.android.framework.g.b.d(eY(), 70.0f));
            this.TK.setClipToPadding(false);
        }
        com.ximalaya.ting.lite.main.home.viewmodel.b bVar = new com.ximalaya.ting.lite.main.home.viewmodel.b();
        bVar.categoryId = this.ddM;
        this.dti = new HomeRecommendAdapter(this, bVar);
        this.dth = new com.ximalaya.ting.lite.main.home.manager.f(this.dti, this);
        this.TK.setAdapter((ListAdapter) this.dti);
        this.brR = true;
        this.TK.setOnItemClickListener(new AnonymousClass3());
        this.dsB = new com.ximalaya.ting.lite.main.home.manager.d<>(this);
        loadData();
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryRecommendFragment$3, reason: invalid class name */
    class AnonymousClass3 implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeCategoryRecommendFragment.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.home.fragment.HomeCategoryRecommendFragment$3", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), TbsListener.ErrorCode.STARTDOWNLOAD_1);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            int headerViewsCount;
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view) && (headerViewsCount = i - HomeCategoryRecommendFragment.this.TK.getHeaderViewsCount()) >= 0 && headerViewsCount < HomeCategoryRecommendFragment.this.dti.getCount()) {
                Object object = HomeCategoryRecommendFragment.this.dti.getItem(headerViewsCount).getObject();
                if (object instanceof AlbumM) {
                    AlbumM albumM = (AlbumM) object;
                    com.ximalaya.ting.android.host.manager.z.a.a(albumM, 2, 0, albumM.getRecommentSrc(), albumM.getRecTrack(), -1, HomeCategoryRecommendFragment.this.eY());
                }
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            com.ximalaya.a.f.Hn().c(new j(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        if (IX()) {
            a(BaseFragment.a.LOADING);
            axk();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void axk() {
        if (this.dtk) {
            return;
        }
        this.dtk = true;
        com.ximalaya.ting.lite.main.home.manager.d<com.ximalaya.ting.lite.main.model.album.i> dVar = this.dsB;
        if (dVar != null) {
            dVar.onRefresh();
        }
        HashMap map = new HashMap();
        map.put("categoryId", this.ddM + "");
        map.put("contentType", "album");
        map.put("device", "android");
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(eY()));
        map.put("network", CommonRequestM.getInstanse().getNetWorkType());
        map.put("operator", com.ximalaya.ting.android.xmutil.f.eF(this.mContext) + "");
        map.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(this.mContext));
        map.put("scale", "1");
        map.put("appid", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        map.put("gender", "9");
        map.put("isHomepage", String.valueOf(true));
        Map<String, String> mapH = com.ximalaya.ting.android.host.util.n.H(map);
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            mapH.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
        }
        com.ximalaya.ting.lite.main.d.a.i(mapH, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.lite.main.model.album.b>() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryRecommendFragment.4
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final com.ximalaya.ting.lite.main.model.album.b bVar) {
                HomeCategoryRecommendFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryRecommendFragment.4.1
                    @Override // com.ximalaya.ting.android.framework.a.a
                    public void onReady() {
                        HomeCategoryRecommendFragment.this.dtk = false;
                        if (HomeCategoryRecommendFragment.this.IX()) {
                            HomeCategoryRecommendFragment.this.dtg.onRefreshComplete();
                            com.ximalaya.ting.lite.main.model.album.b bVar2 = bVar;
                            if (bVar2 == null) {
                                HomeCategoryRecommendFragment.this.axl();
                                return;
                            }
                            if (bVar2.getList() == null || bVar.getList().size() == 0) {
                                HomeCategoryRecommendFragment.this.axl();
                                return;
                            }
                            HomeCategoryRecommendFragment.this.dtj = bVar;
                            for (com.ximalaya.ting.lite.main.model.album.g gVar : HomeCategoryRecommendFragment.this.dtj.getList()) {
                                if (gVar.getModuleType() == 35 && !com.ximalaya.ting.android.host.util.a.l.c(gVar.feedStreamItemList)) {
                                    List<com.ximalaya.ting.lite.main.model.album.i> list = gVar.feedStreamItemList;
                                    if (HomeCategoryRecommendFragment.this.dsB != null) {
                                        HomeCategoryRecommendFragment.this.dsB.h(list, true);
                                        return;
                                    }
                                    return;
                                }
                            }
                            HomeCategoryRecommendFragment.this.a(BaseFragment.a.OK);
                            HomeCategoryRecommendFragment.this.dth.b(HomeCategoryRecommendFragment.this.dtj);
                            if (HomeCategoryRecommendFragment.this.dtm) {
                                AutoTraceHelper.b(HomeCategoryRecommendFragment.this.axd(), HomeCategoryRecommendFragment.this.TK);
                                HomeCategoryRecommendFragment.this.dtm = false;
                            }
                        }
                    }
                });
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                HomeCategoryRecommendFragment.this.dtk = false;
                if (HomeCategoryRecommendFragment.this.IX()) {
                    HomeCategoryRecommendFragment.this.a(BaseFragment.a.OK);
                    HomeCategoryRecommendFragment.this.dtg.onRefreshComplete();
                    HomeCategoryRecommendFragment.this.axl();
                }
            }
        });
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void onRefresh() {
        super.onRefresh();
        this.dtg.setRefreshing();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void axl() {
        HomeRecommendAdapter homeRecommendAdapter = this.dti;
        if (homeRecommendAdapter == null) {
            a(BaseFragment.a.NETWOEKERROR);
        } else if (homeRecommendAdapter.isEmpty()) {
            a(BaseFragment.a.NETWOEKERROR);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void axm() {
        if (this.dth.axC() >= 0) {
            HashMap map = new HashMap();
            map.put("categoryId", this.ddM + "");
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.CHANNEL_ID, this.dth.axC() + "");
            map.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(this.mContext));
            map.put("device", "android");
            com.ximalaya.ting.lite.main.d.a.A(com.ximalaya.ting.android.host.util.n.H(map), new com.ximalaya.ting.android.opensdk.b.c<List<com.ximalaya.ting.lite.main.model.album.i>>() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryRecommendFragment.5
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
                public void onSuccess(List<com.ximalaya.ting.lite.main.model.album.i> list) {
                    if (HomeCategoryRecommendFragment.this.IX() && list != null) {
                        if (list.size() == 0) {
                            HomeCategoryRecommendFragment.this.dtg.dg(false);
                        } else if (HomeCategoryRecommendFragment.this.dsB != null) {
                            HomeCategoryRecommendFragment.this.dsB.h(list, false);
                        }
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    if (HomeCategoryRecommendFragment.this.IX()) {
                        HomeCategoryRecommendFragment.this.dtg.dg(true);
                    }
                }
            });
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_home_category_recommend;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        if (Nz() != null) {
            Nz().a(this.dhn);
        }
        HomeRecommendAdapter homeRecommendAdapter = this.dti;
        if (homeRecommendAdapter != null) {
            homeRecommendAdapter.notifyDataSetChanged();
        }
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).b(this);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (IX()) {
            if (z && isResumed()) {
                if (Nz() != null) {
                    Nz().a(this.dhn);
                }
                com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).b(this);
                HomeRecommendAdapter homeRecommendAdapter = this.dti;
                if (homeRecommendAdapter != null) {
                    homeRecommendAdapter.notifyDataSetChanged();
                    return;
                }
                return;
            }
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).c(this);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        if (Nz() != null) {
            Nz().b(this.dhn);
        }
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).c(this);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        if (Nz() != null) {
            Nz().b(this.dhn);
        }
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).b(this);
        super.onDestroyView();
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryRecommendFragment$6, reason: invalid class name */
    class AnonymousClass6 implements com.ximalaya.ting.android.host.b.g.a {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeCategoryRecommendFragment.java", AnonymousClass6.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.fragment.HomeCategoryRecommendFragment$6", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_AVAILABLE);
        }

        AnonymousClass6() {
        }

        static final void a(AnonymousClass6 anonymousClass6, View view, org.a.a.a aVar) {
            com.ximalaya.ting.android.xmutil.d.d("HomeRecommendFragment", "回到顶部");
            if (HomeCategoryRecommendFragment.this.IH() && HomeCategoryRecommendFragment.this.TK != null) {
                HomeCategoryRecommendFragment.this.TK.setSelection(0);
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
                com.ximalaya.a.f.Hn().b(new k(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void a(com.ximalaya.ting.android.host.util.e.f fVar) throws Exception {
        super.a(fVar);
        com.ximalaya.ting.android.host.util.e.f.a aVar = new com.ximalaya.ting.android.host.util.e.f.a(com.ximalaya.ting.android.hybridview.e.a.ACTION, 1, com.ximalaya.ting.android.a.a.i.main_string_empty_str, com.ximalaya.ting.android.a.a.e.main_icon_title_bar_right_search_black, com.ximalaya.ting.android.a.a.c.main_color_999999, TextView.class);
        aVar.lb(14);
        fVar.a(aVar, new AnonymousClass7());
        fVar.update();
        View viewJX = fVar.jX(com.ximalaya.ting.android.hybridview.e.a.ACTION);
        if (viewJX != null) {
            viewJX.setVisibility(0);
            viewJX.setPadding(com.ximalaya.ting.android.framework.g.b.d(eY(), 7.0f), 0, com.ximalaya.ting.android.framework.g.b.d(eY(), 5.0f), 0);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryRecommendFragment$7, reason: invalid class name */
    class AnonymousClass7 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeCategoryRecommendFragment.java", AnonymousClass7.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.fragment.HomeCategoryRecommendFragment$7", "android.view.View", "v", "", "void"), 433);
        }

        AnonymousClass7() {
        }

        static final void a(AnonymousClass7 anonymousClass7, View view, org.a.a.a aVar) {
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
                BaseFragment baseFragmentA = com.ximalaya.ting.android.host.manager.bundleframework.route.a.j.UX().UY() != null ? com.ximalaya.ting.android.host.manager.bundleframework.route.a.j.UX().UY().a(1, com.ximalaya.ting.lite.main.b.a.ayc(), null) : null;
                if (baseFragmentA != null) {
                    HomeCategoryRecommendFragment.this.F(baseFragmentA);
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new l(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        HomeRecommendAdapter homeRecommendAdapter = this.dti;
        if (homeRecommendAdapter != null) {
            homeRecommendAdapter.release();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kh() {
        axn();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Ki() {
        axn();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kj() {
        axn();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kk() {
        axn();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void a(PlayableModel playableModel, PlayableModel playableModel2) {
        axn();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public boolean a(XmPlayerException xmPlayerException) {
        axn();
        return false;
    }

    private void axn() {
        if (this.dti == null || !IX()) {
            return;
        }
        this.dti.notifyDataSetChanged();
    }

    @Override // com.ximalaya.ting.lite.main.home.b.a.InterfaceC0310a
    public void setHasMore(boolean z) {
        this.dtg.setHasMore(z);
    }

    @Override // com.ximalaya.ting.lite.main.home.manager.d.b
    public boolean axe() {
        com.ximalaya.ting.lite.main.model.album.b bVar = this.dtj;
        return (bVar == null || com.ximalaya.ting.android.host.util.a.l.c(bVar.getList())) ? false : true;
    }

    @Override // com.ximalaya.ting.lite.main.home.manager.d.b
    public void b(boolean z, List<com.ximalaya.ting.lite.main.model.album.i> list) {
        RefreshLoadMoreListView refreshLoadMoreListView;
        if (!IX() || (refreshLoadMoreListView = this.dtg) == null || this.dti == null || this.dth == null) {
            return;
        }
        if (z) {
            a(BaseFragment.a.OK);
            this.dth.b(this.dtj);
        } else {
            refreshLoadMoreListView.dg(true);
            this.dth.aR(list);
            this.dti.notifyDataSetChanged();
        }
    }

    @Override // com.ximalaya.ting.lite.main.home.manager.d.b
    public void notifyDataSetChanged() {
        if (IX()) {
            com.ximalaya.ting.android.host.manager.p.a.l(new Runnable() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryRecommendFragment.8
                @Override // java.lang.Runnable
                public void run() {
                    if (HomeCategoryRecommendFragment.this.dti != null) {
                        HomeCategoryRecommendFragment.this.dti.notifyDataSetChanged();
                    }
                }
            });
        }
    }

    @Override // com.ximalaya.ting.lite.main.home.manager.d.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.ximalaya.ting.lite.main.model.album.i b(com.ximalaya.ting.android.host.model.ad.o oVar) {
        return new com.ximalaya.ting.lite.main.model.album.i(oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ximalaya.ting.lite.main.home.manager.d.b
    public List<com.ximalaya.ting.android.host.model.ad.o> axf() {
        RefreshLoadMoreListView refreshLoadMoreListView;
        if (this.dti == null || (refreshLoadMoreListView = this.dtg) == null || refreshLoadMoreListView.getRefreshableView() == 0) {
            return null;
        }
        return com.ximalaya.ting.lite.main.home.manager.d.a((ListView) this.dtg.getRefreshableView(), new com.ximalaya.ting.lite.main.home.manager.d.a<com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c>() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryRecommendFragment.9
            @Override // com.ximalaya.ting.lite.main.home.manager.d.a
            public List<com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c> getListData() {
                if (HomeCategoryRecommendFragment.this.dti != null) {
                    return HomeCategoryRecommendFragment.this.dti.getListData();
                }
                return null;
            }

            @Override // com.ximalaya.ting.lite.main.home.manager.d.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.ad.o bE(com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar) {
                if ((cVar.getObject() instanceof com.ximalaya.ting.lite.main.model.album.i) && (((com.ximalaya.ting.lite.main.model.album.i) cVar.getObject()).getItem() instanceof com.ximalaya.ting.android.host.model.ad.o)) {
                    return (com.ximalaya.ting.android.host.model.ad.o) ((com.ximalaya.ting.lite.main.model.album.i) cVar.getObject()).getItem();
                }
                return null;
            }
        });
    }
}
