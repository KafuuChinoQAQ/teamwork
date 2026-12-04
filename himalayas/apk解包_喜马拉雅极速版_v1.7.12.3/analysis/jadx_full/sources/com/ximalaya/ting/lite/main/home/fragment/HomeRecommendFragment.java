package com.ximalaya.ting.lite.main.home.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.handmark.pulltorefresh.library.ILoadingLayout;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.home.adapter.HomeRecommendAdapter;
import com.ximalaya.ting.lite.main.tab.HomeFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public class HomeRecommendFragment extends BaseFragment2 implements com.ximalaya.ting.android.opensdk.player.service.c, com.ximalaya.ting.lite.main.home.b.a.InterfaceC0310a {
    private ListView TK;
    private RefreshLoadMoreListView dtg;
    private com.ximalaya.ting.lite.main.home.manager.f dth;
    private HomeRecommendAdapter dti;
    private com.ximalaya.ting.lite.main.model.album.b dtj;
    private boolean dtk;
    private com.ximalaya.ting.lite.main.model.album.i dtt;
    private boolean dtu;
    private boolean dtv;
    private com.ximalaya.ting.android.host.model.l.b dtw;
    private com.ximalaya.ting.android.host.model.l.b.a dtx;
    private int mPlaySource = 0;
    private boolean dtm = true;
    private final com.ximalaya.ting.android.host.b.g.a dhn = new AnonymousClass9();
    private com.ximalaya.ting.android.host.b.i chr = new com.ximalaya.ting.android.host.b.i() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeRecommendFragment.11
        @Override // com.ximalaya.ting.android.host.b.i
        public void a(LoginInfoModelNew loginInfoModelNew) {
        }

        @Override // com.ximalaya.ting.android.host.b.i
        public void b(LoginInfoModelNew loginInfoModelNew) {
            HomeRecommendFragment.this.axq();
        }

        @Override // com.ximalaya.ting.android.host.b.i
        public void a(LoginInfoModelNew loginInfoModelNew, LoginInfoModelNew loginInfoModelNew2) {
            HomeRecommendFragment.this.axq();
        }
    };
    private com.ximalaya.ting.lite.main.album.a.b dty = new com.ximalaya.ting.lite.main.album.a.b() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeRecommendFragment.2
        @Override // com.ximalaya.ting.lite.main.album.a.b
        public void a(com.ximalaya.ting.lite.main.album.a.b.EnumC0301b enumC0301b, long j, com.ximalaya.ting.lite.main.album.a.b.a aVar, long j2, com.ximalaya.ting.lite.main.model.album.i iVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar) {
            b(enumC0301b, j, aVar, j2, iVar, cVar);
        }

        private void b(com.ximalaya.ting.lite.main.album.a.b.EnumC0301b enumC0301b, long j, com.ximalaya.ting.lite.main.album.a.b.a aVar, long j2, com.ximalaya.ting.lite.main.model.album.i iVar, final com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar) {
            if (j > 0) {
                HashMap map = new HashMap();
                map.put("feedItemType", enumC0301b.name());
                map.put("contentId", String.valueOf(j));
                map.put("actionType", aVar.name());
                map.put("categoryId", String.valueOf(j2));
                if (iVar != null) {
                    map.put(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_TYPE, iVar.getItemType());
                }
                com.ximalaya.ting.lite.main.d.a.g(com.ximalaya.ting.android.host.util.n.H(map), new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.lite.main.model.album.j>() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeRecommendFragment.2.1
                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onError(int i, String str) {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(com.ximalaya.ting.lite.main.model.album.j jVar) {
                        List<com.ximalaya.ting.lite.main.model.album.i> data;
                        if (jVar == null || com.ximalaya.ting.android.host.util.a.l.c(jVar.getData())) {
                            return;
                        }
                        List<com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c> arrayList = new ArrayList<>();
                        if (HomeRecommendFragment.this.axs() != null) {
                            arrayList.addAll(HomeRecommendFragment.this.axs());
                        }
                        if (jVar.getDisplayType() == 2) {
                            if (HomeRecommendFragment.this.dtt != null && !com.ximalaya.ting.android.host.util.a.l.c(arrayList)) {
                                int size = arrayList.size() - 1;
                                while (true) {
                                    if (size < 0) {
                                        size = -1;
                                        break;
                                    } else if (arrayList.get(size).getViewType() == HomeRecommendAdapter.dqU) {
                                        break;
                                    } else {
                                        size--;
                                    }
                                }
                                if (size != -1) {
                                    arrayList.remove(size);
                                }
                            }
                            data = new ArrayList<>();
                            HomeRecommendFragment.this.dtt = jVar.covertToRecommendItemNew();
                            data.add(HomeRecommendFragment.this.dtt);
                        } else {
                            data = jVar.getData();
                        }
                        com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar2 = cVar;
                        if (com.ximalaya.ting.lite.main.model.album.j.INSERT_POSITION_TYPE_NEXT_BATCH_FIRST.equals(jVar.getDataPositionType()) && HomeRecommendFragment.this.dtg != null && HomeRecommendFragment.this.dtg.getRefreshableView() != 0 && HomeRecommendFragment.this.dti != null) {
                            int lastVisiblePosition = ((ListView) HomeRecommendFragment.this.dtg.getRefreshableView()).getLastVisiblePosition() - ((ListView) HomeRecommendFragment.this.dtg.getRefreshableView()).getHeaderViewsCount();
                            com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c item = HomeRecommendFragment.this.dti.getItem(lastVisiblePosition);
                            while (item != null && !(item.getObject() instanceof com.ximalaya.ting.lite.main.model.album.i)) {
                                lastVisiblePosition++;
                                item = HomeRecommendFragment.this.dti.getItem(lastVisiblePosition);
                            }
                            if (item != null && (item.getObject() instanceof com.ximalaya.ting.lite.main.model.album.i)) {
                                cVar2 = item;
                            }
                        }
                        int iMin = Math.min(arrayList.indexOf(cVar2) + 1, arrayList.size());
                        if (iMin == 0) {
                            for (int i = 0; i < arrayList.size() - 1; i++) {
                                com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar3 = arrayList.get(i);
                                if (cVar3 != null && cVar3.getViewType() != HomeRecommendAdapter.dqI && cVar3.getViewType() != HomeRecommendAdapter.dqM && cVar3.getViewType() != HomeRecommendAdapter.dqR) {
                                    iMin = i;
                                    break;
                                }
                            }
                        }
                        for (int size2 = data.size() - 1; size2 >= 0; size2--) {
                            com.ximalaya.ting.lite.main.model.album.i iVar2 = data.get(size2);
                            if (iVar2 != null) {
                                if ("TRACK".equals(iVar2.getItemType())) {
                                    arrayList.add(iMin, new com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c(iVar2, HomeRecommendAdapter.dqP));
                                } else if ("ALBUM".equals(iVar2.getItemType())) {
                                    arrayList.add(iMin, new com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c(iVar2, HomeRecommendAdapter.dqQ));
                                } else if (com.ximalaya.ting.lite.main.model.album.i.RECOMMEND_ITEM_CUSTOMIZE_SELF_RENDERING_AD_SMALL.equals(iVar2.getItemType())) {
                                    arrayList.add(iMin, new com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c(iVar2, HomeRecommendAdapter.dqS));
                                } else if (com.ximalaya.ting.lite.main.model.album.i.RECOMMEND_ITEM_CUSTOMIZE_SELF_RENDERING_AD_BIG.equals(iVar2.getItemType())) {
                                    arrayList.add(iMin, new com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c(iVar2, HomeRecommendAdapter.dqT));
                                } else if (com.ximalaya.ting.lite.main.model.album.i.RECOMMEND_TYPE_LOCAL_REAL_TIME_RECOMMEND.equals(iVar2.getItemType())) {
                                    arrayList.add(iMin, new com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c(iVar2, HomeRecommendAdapter.dqU));
                                } else if (com.ximalaya.ting.lite.main.model.album.i.RECOMMEND_TYPE_LOCAL_AD_CUSTOM.equals(iVar2.getItemType())) {
                                    arrayList.add(iMin, new com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c(iVar2, HomeRecommendAdapter.dqV));
                                } else if (com.ximalaya.ting.lite.main.model.album.i.RECOMMEND_TYPE_LOCAL_AD_CUSTOM_STYLE3.equals(iVar2.getItemType())) {
                                    arrayList.add(iMin, new com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c(iVar2, HomeRecommendAdapter.dqW));
                                }
                            }
                        }
                        if (!HomeRecommendFragment.this.IH() || HomeRecommendFragment.this.dti == null || !HomeRecommendFragment.this.IX()) {
                            HomeRecommendFragment.this.gd(true);
                            return;
                        }
                        HomeRecommendFragment.this.dtv = true;
                        HomeRecommendFragment.this.dth.aS(arrayList);
                        HomeRecommendFragment.this.ge(HomeRecommendFragment.this.dtv);
                    }
                });
            }
        }
    };
    private long dtz = -1;

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "HomeRecommendFragment";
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

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.dtg = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.a.a.f.main_listview);
        this.dtg.setSendScrollListener(false);
        ILoadingLayout loadingLayoutProxy = this.dtg.getLoadingLayoutProxy();
        loadingLayoutProxy.setPullLabel(jm(com.ximalaya.ting.android.a.a.i.main_pull_to_refresh));
        loadingLayoutProxy.setReleaseLabel(jm(com.ximalaya.ting.android.a.a.i.main_release_to_recommend));
        loadingLayoutProxy.setRefreshingLabel(jm(com.ximalaya.ting.android.a.a.i.main_generating_new_commend_content));
        loadingLayoutProxy.setTextColor(-1);
        this.dtg.setMode(PullToRefreshBase.Mode.PULL_FROM_START);
        this.dtg.setIsShowLoadingLabel(true);
        this.dtg.setAllHeaderViewColor(-1);
        this.dtg.setOnRefreshLoadMoreListener(new com.ximalaya.ting.android.framework.view.refreshload.a() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeRecommendFragment.1
            @Override // com.ximalaya.ting.android.framework.view.refreshload.a
            public void onRefresh() {
                HomeRecommendFragment.this.My();
                HomeRecommendFragment.this.axk();
                if (HomeRecommendFragment.this.dtw == null) {
                    HomeRecommendFragment.this.axt();
                }
                if (HomeRecommendFragment.this.dtx != null) {
                    HomeRecommendFragment.this.dtx.setReceivedCount(HomeRecommendFragment.this.dtx.getReceivedCount() + ((long) new Random().nextInt(1000)) + 100);
                }
                com.ximalaya.ting.android.xmutil.d.d("HomeRecommendFragment===", "下拉刷新了");
            }

            @Override // com.ximalaya.ting.android.framework.view.refreshload.a
            public void onMore() {
                com.ximalaya.ting.android.xmutil.d.d("HomeRecommendFragment===", "加载更多了");
                HomeRecommendFragment.this.axm();
            }
        });
        this.TK = (ListView) this.dtg.getRefreshableView();
        this.TK.setFocusable(false);
        this.TK.setFocusableInTouchMode(false);
        this.TK.setDividerHeight(0);
        this.dtg.a(new AbsListView.OnScrollListener() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeRecommendFragment.4
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i) {
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                if (HomeRecommendFragment.this.Nz() != null) {
                    HomeRecommendFragment.this.Nz().dr(i > 5);
                }
            }
        });
        if (eY() != null && !eY().isFinishing()) {
            this.TK.setPadding(0, 0, 0, com.ximalaya.ting.android.framework.g.b.d(eY(), 70.0f));
            this.TK.setClipToPadding(false);
        }
        this.dti = new HomeRecommendAdapter(this, new com.ximalaya.ting.lite.main.home.viewmodel.b(), this.dty);
        this.TK.setAdapter((ListAdapter) this.dti);
        this.dth = new com.ximalaya.ting.lite.main.home.manager.f(this.dti, this);
        initListener();
        com.ximalaya.ting.android.host.manager.a.c.SH().a(this.chr);
        this.brR = true;
        loadData();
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
        HashMap map = new HashMap();
        map.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(eY()));
        com.ximalaya.ting.lite.main.d.a.h(com.ximalaya.ting.android.host.util.n.H(map), new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.lite.main.model.album.b>() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeRecommendFragment.5
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final com.ximalaya.ting.lite.main.model.album.b bVar) {
                HomeRecommendFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeRecommendFragment.5.1
                    @Override // com.ximalaya.ting.android.framework.a.a
                    public void onReady() {
                        HomeRecommendFragment.this.dtk = false;
                        if (HomeRecommendFragment.this.IX()) {
                            HomeRecommendFragment.this.dtg.onRefreshComplete();
                            com.ximalaya.ting.lite.main.model.album.b bVar2 = bVar;
                            if (bVar2 == null) {
                                HomeRecommendFragment.this.axl();
                                return;
                            }
                            if (bVar2.getList() == null || bVar.getList().size() == 0) {
                                HomeRecommendFragment.this.axl();
                                return;
                            }
                            HomeRecommendFragment.this.dtj = bVar;
                            HomeRecommendFragment.this.a(BaseFragment.a.OK);
                            HomeRecommendFragment.this.dth.b(HomeRecommendFragment.this.dtj);
                            if (HomeRecommendFragment.this.dtm) {
                                AutoTraceHelper.b(HomeRecommendFragment.this, HomeRecommendFragment.this.TK);
                                HomeRecommendFragment.this.dtm = false;
                            }
                            HomeRecommendFragment.this.ge(true);
                        }
                    }
                });
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                HomeRecommendFragment.this.dtk = false;
                if (HomeRecommendFragment.this.IX()) {
                    HomeRecommendFragment.this.a(BaseFragment.a.OK);
                    HomeRecommendFragment.this.dtg.onRefreshComplete();
                    HomeRecommendFragment.this.axl();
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
            map.put("categoryId", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.CHANNEL_ID, this.dth.axC() + "");
            map.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(this.mContext));
            map.put("device", "android");
            com.ximalaya.ting.lite.main.d.a.A(com.ximalaya.ting.android.host.util.n.H(map), new com.ximalaya.ting.android.opensdk.b.c<List<com.ximalaya.ting.lite.main.model.album.i>>() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeRecommendFragment.6
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
                public void onSuccess(List<com.ximalaya.ting.lite.main.model.album.i> list) {
                    if (HomeRecommendFragment.this.IX() && list != null) {
                        if (list.size() == 0) {
                            HomeRecommendFragment.this.dtg.dg(false);
                            return;
                        }
                        HomeRecommendFragment.this.dtg.dg(true);
                        HomeRecommendFragment.this.dth.aR(list);
                        HomeRecommendFragment.this.dti.notifyDataSetChanged();
                        HomeRecommendFragment.this.ge(false);
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    if (HomeRecommendFragment.this.IX()) {
                        HomeRecommendFragment.this.dtg.dg(true);
                    }
                }
            });
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_home_recommend;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected View wI() {
        int iCn = com.ximalaya.ting.android.framework.g.b.cn(eY());
        return com.ximalaya.ting.lite.main.e.c.c(eY(), com.ximalaya.ting.android.framework.g.b.cm(eY()), iCn);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        du(true);
        super.IJ();
        if (Nz() != null) {
            Nz().a(this.dhn);
        }
        if (this.dtu) {
            gd(false);
            a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeRecommendFragment.7
                @Override // com.ximalaya.ting.android.framework.a.a
                public void onReady() {
                    HomeRecommendFragment.this.dth.b(HomeRecommendFragment.this.dtj);
                    HomeRecommendFragment.this.ge(true);
                }
            });
        }
        HomeRecommendAdapter homeRecommendAdapter = this.dti;
        if (homeRecommendAdapter != null) {
            homeRecommendAdapter.notifyDataSetChanged();
        }
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).b(this);
        axp();
        com.ximalaya.ting.android.host.model.l.b bVar = this.dtw;
        if (bVar == null || bVar.getCurrentStep() == -1) {
            this.dtx = null;
            this.dtw = null;
            axt();
        } else {
            long j = this.dtz;
            if (j != -1 && j != com.ximalaya.ting.android.host.manager.a.c.getUid()) {
                this.dtx = null;
                this.dtw = null;
                axt();
            } else {
                ge(this.dtv);
            }
        }
        this.dtv = false;
    }

    private void axp() {
        if (IH()) {
            com.ximalaya.ting.android.host.manager.h.a aVarVj = com.ximalaya.ting.android.host.manager.h.a.Vj();
            if (aVarVj.Vk()) {
                aVarVj.ef(false);
                this.dtg.setRefreshing(true);
            }
        }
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

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.fragment.HomeRecommendFragment$8, reason: invalid class name */
    class AnonymousClass8 implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendFragment.java", AnonymousClass8.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.home.fragment.HomeRecommendFragment$6", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), TbsListener.ErrorCode.INFO_CODE_BASE);
        }

        AnonymousClass8() {
        }

        static final void a(AnonymousClass8 anonymousClass8, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            int headerViewsCount;
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view) && (headerViewsCount = i - HomeRecommendFragment.this.TK.getHeaderViewsCount()) >= 0 && headerViewsCount < HomeRecommendFragment.this.dti.getCount()) {
                Object object = HomeRecommendFragment.this.dti.getItem(headerViewsCount).getObject();
                if (object instanceof AlbumM) {
                    AlbumM albumM = (AlbumM) object;
                    com.ximalaya.ting.android.host.manager.z.a.a(albumM, 2, HomeRecommendFragment.this.mPlaySource, albumM.getRecommentSrc(), albumM.getRecTrack(), -1, HomeRecommendFragment.this.eY());
                }
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            com.ximalaya.a.f.Hn().c(new o(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void initListener() {
        this.TK.setOnItemClickListener(new AnonymousClass8());
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        if (Nz() != null) {
            Nz().b(this.dhn);
        }
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).b(this);
        super.onDestroyView();
        com.ximalaya.ting.android.host.manager.a.c.SH().b(this.chr);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.fragment.HomeRecommendFragment$9, reason: invalid class name */
    class AnonymousClass9 implements com.ximalaya.ting.android.host.b.g.a {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendFragment.java", AnonymousClass9.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.fragment.HomeRecommendFragment$7", "android.view.View", "v", "", "void"), 435);
        }

        AnonymousClass9() {
        }

        static final void a(AnonymousClass9 anonymousClass9, View view, org.a.a.a aVar) {
            com.ximalaya.ting.android.xmutil.d.d("HomeRecommendFragment", "回到顶部");
            if (HomeRecommendFragment.this.IH() && HomeRecommendFragment.this.TK != null) {
                HomeRecommendFragment.this.TK.setSelection(0);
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
                com.ximalaya.a.f.Hn().b(new p(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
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

    /* JADX INFO: Access modifiers changed from: private */
    public void axq() {
        if (!IX() || eY() == null) {
            return;
        }
        eY().runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeRecommendFragment.10
            @Override // java.lang.Runnable
            public void run() {
                HomeRecommendFragment.this.dtg.setRefreshing(true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void My() {
        if (fc() != null && axr()) {
            com.ximalaya.ting.lite.main.e.a.P(this);
        } else {
            com.ximalaya.ting.lite.main.e.a.a(this, 68);
        }
    }

    private boolean axr() {
        Fragment fragmentFc = fc();
        return fragmentFc == null || (fragmentFc instanceof HomeFragment);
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

    /* JADX INFO: Access modifiers changed from: private */
    public List<com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c> axs() {
        HomeRecommendAdapter homeRecommendAdapter = this.dti;
        if (homeRecommendAdapter != null) {
            return homeRecommendAdapter.getListData();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gd(boolean z) {
        this.dtu = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void axt() {
        CommonRequestM.queryActivitySetting(new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.l.b>() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeRecommendFragment.3
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(com.ximalaya.ting.android.host.model.l.b bVar) {
                HomeRecommendFragment.this.dtz = com.ximalaya.ting.android.host.manager.a.c.getUid();
                HomeRecommendFragment.this.dtw = bVar;
                com.ximalaya.ting.lite.main.home.manager.b.axv().nN(com.ximalaya.ting.android.configurecenter.d.Hu().getInt("ximalaya_lite_ad", "xxlReward", 1));
                if (HomeRecommendFragment.this.dtw != null) {
                    com.ximalaya.ting.lite.main.home.manager.b.axv().aQ(HomeRecommendFragment.this.dtw.getTitles());
                    List<com.ximalaya.ting.android.host.model.l.b.a> gameTimes = HomeRecommendFragment.this.dtw.getGameTimes();
                    if (!com.ximalaya.ting.android.host.util.a.l.c(gameTimes)) {
                        boolean z = false;
                        for (com.ximalaya.ting.android.host.model.l.b.a aVar : gameTimes) {
                            aVar.setViewStyle(com.ximalaya.ting.lite.main.home.manager.b.axv().axw());
                            if (aVar.getStep() < HomeRecommendFragment.this.dtw.getCurrentStep() || HomeRecommendFragment.this.dtw.getCurrentStep() == -1) {
                                aVar.setUsed(true);
                            } else if (!z) {
                                aVar.setShowTime(System.currentTimeMillis());
                                z = true;
                            }
                        }
                    }
                }
                HomeRecommendFragment.this.ge(true);
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                HomeRecommendFragment.this.dtw = null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ge(boolean z) {
        int i;
        com.ximalaya.ting.android.host.model.l.b.a aVar = this.dtx;
        if (aVar == null || aVar.isUsed() || z) {
            List<com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c> listAxs = axs();
            if (com.ximalaya.ting.android.host.util.a.l.c(listAxs)) {
                return;
            }
            for (com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar : listAxs) {
                if (cVar.getViewType() == HomeRecommendAdapter.dqW || cVar.getViewType() == HomeRecommendAdapter.dqV) {
                    listAxs.remove(cVar);
                    break;
                }
            }
            com.ximalaya.ting.android.host.model.l.b bVar = this.dtw;
            if (bVar == null || bVar.getRet() != 0 || com.ximalaya.ting.android.host.util.a.l.c(this.dtw.getGameTimes())) {
                return;
            }
            List<com.ximalaya.ting.android.host.model.l.b.a> gameTimes = this.dtw.getGameTimes();
            boolean z2 = false;
            for (int i2 = 0; i2 < gameTimes.size(); i2++) {
                com.ximalaya.ting.android.host.model.l.b.a aVar2 = gameTimes.get(i2);
                if (!aVar2.isUsed()) {
                    int i3 = -1;
                    for (int i4 = 0; i4 < listAxs.size(); i4++) {
                        if ("feedStream".equals(listAxs.get(i4).getTag())) {
                            i3 = i4;
                            break;
                        }
                    }
                    if (i3 < 0 || listAxs.size() <= aVar2.getPosition() + i3) {
                        break;
                        break;
                    }
                    if (i2 > 0) {
                        if (aVar2.getShowTime() <= 0) {
                            aVar2.setShowTime(System.currentTimeMillis() + ((long) (gameTimes.get(i2 - 1).getTime() * 60 * 1000)));
                        }
                    } else if (aVar2.getShowTime() <= 0) {
                        aVar2.setShowTime(System.currentTimeMillis());
                    }
                    if (i2 != gameTimes.size() - 1) {
                        aVar2.setRemaining((gameTimes.size() - i2) - 1);
                    } else {
                        aVar2.setRemaining(0);
                    }
                    if (aVar2.getReceivedCount() <= 0) {
                        aVar2.setReceivedCount(new Random().nextInt(500000) + 500000);
                    }
                    if (com.ximalaya.ting.lite.main.home.manager.b.axv().axw() == 3) {
                        i = HomeRecommendAdapter.dqW;
                    } else {
                        i = HomeRecommendAdapter.dqV;
                    }
                    listAxs.add(aVar2.getPosition() + i3, new com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c(aVar2, i));
                    this.dtx = aVar2;
                    z2 = true;
                    break;
                }
            }
            if (z2) {
                this.dti.notifyDataSetChanged();
            }
        }
    }
}
