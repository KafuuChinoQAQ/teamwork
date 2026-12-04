package com.ximalaya.ting.lite.main.home.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.adapter.AbstractAdapter;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.base.GotoTopFragment;
import com.ximalaya.ting.lite.main.base.album.AlbumAdapter;
import com.ximalaya.ting.lite.main.home.view.ChooseMetadataView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class KeywordMetadataFragment extends GotoTopFragment implements com.ximalaya.ting.android.framework.view.refreshload.a, com.ximalaya.ting.lite.main.home.manager.d.b<AlbumM>, ChooseMetadataView.a {
    private RefreshLoadMoreListView bGW;
    private int ddM;
    private int dgw;
    private boolean djV;
    private com.ximalaya.ting.lite.main.home.manager.d<AlbumM> dsB;
    private String dso;
    private AbstractAdapter<AlbumM> dsp;
    private FrameLayout dsq;
    private FrameLayout dsr;
    private ChooseMetadataView dst;
    private ImageView dsw;
    private boolean dsx;
    private View dsy;
    private boolean dsz;
    private TextView dtD;
    private LinearLayout dtE;
    private int dtF;
    private String dtG;
    private String dtH;
    private boolean dtI;

    @Override // com.ximalaya.ting.lite.main.home.manager.d.b
    public Fragment axd() {
        return this;
    }

    @Override // com.ximalaya.ting.lite.main.home.manager.d.b
    public /* synthetic */ Activity getActivity() {
        return super.eY();
    }

    public KeywordMetadataFragment() {
        super(false, null);
        this.ddM = -1;
        this.dtF = -1;
        this.dso = "hot";
        this.dgw = 1;
        this.dtI = false;
        this.dsz = false;
        this.djV = false;
    }

    public static Bundle cK(int i, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("keyword_id", i);
        bundle.putInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID, i2);
        bundle.putBoolean("key_need_title_bar", false);
        return bundle;
    }

    public static Bundle i(int i, int i2, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("keyword_id", i2);
        bundle.putInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID, i);
        bundle.putString("keyword_name", str);
        bundle.putBoolean("key_need_title_bar", true);
        return bundle;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.ddM = arguments.getInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID, -1);
            this.dtF = arguments.getInt("keyword_id");
            this.dtG = arguments.getString("keyword_name", "");
            this.djV = arguments.getBoolean("key_need_title_bar", false);
        }
        cM(this.djV);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.dsy = findViewById(com.ximalaya.ting.android.a.a.f.main_title_bar);
        this.dsr = (FrameLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_fl_pull_down_menu_container);
        this.bGW = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.a.a.f.main_list_view);
        this.bGW.setOnRefreshLoadMoreListener(this);
        AlbumAdapter albumAdapter = new AlbumAdapter(eY(), new ArrayList());
        albumAdapter.jP(27);
        this.dsp = com.ximalaya.ting.lite.main.home.manager.d.a(this.mContext, albumAdapter);
        this.dst = new ChooseMetadataView(eY());
        this.dst.setFrom(2);
        this.dst.setCategoryId(String.valueOf(this.ddM));
        this.dst.setKeywordId(String.valueOf(this.dtF));
        this.dst.a(this);
        this.dst.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        this.dsq = new FrameLayout(this.mContext);
        this.dsq.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        this.dsq.addView(this.dst);
        ((ListView) this.bGW.getRefreshableView()).addHeaderView(this.dsq);
        this.dtE = new LinearLayout(this.mContext);
        this.dtE.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        this.dtE.setGravity(17);
        this.dsw = new ImageView(this.mContext);
        this.dsw.setPadding(0, com.ximalaya.ting.android.framework.g.b.d(this.mContext, 30.0f), 0, 0);
        this.dsw.setImageResource(com.ximalaya.ting.android.a.a.e.main_bg_meta_nocontent);
        this.dtE.addView(this.dsw);
        this.dsw.setVisibility(8);
        ((ListView) this.bGW.getRefreshableView()).addFooterView(this.dtE);
        this.bGW.setAdapter(this.dsp);
        this.dtD = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_chosen_hint);
        axh();
        if (this.djV) {
            this.dsy.setVisibility(0);
            setTitle(this.dtG);
            SlideView slideViewIY = IY();
            if (slideViewIY != null) {
                this.dst.setSlideView(slideViewIY);
            }
        }
        this.dsB = new com.ximalaya.ting.lite.main.home.manager.d<>(this);
    }

    private class a implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
        }

        a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
            if (i <= 1) {
                KeywordMetadataFragment.this.dsr.setVisibility(4);
            } else {
                KeywordMetadataFragment.this.dsr.setVisibility(0);
                KeywordMetadataFragment.this.gf(false);
            }
            if (KeywordMetadataFragment.this.Nz() != null) {
                KeywordMetadataFragment.this.Nz().dr(i > 12);
            }
        }
    }

    private void axh() {
        this.bGW.setOnScrollListener(new a());
        findViewById(com.ximalaya.ting.android.a.a.f.main_fl_pull_down_menu_container).setOnClickListener(new AnonymousClass1());
        AutoTraceHelper.d(findViewById(com.ximalaya.ting.android.a.a.f.main_fl_pull_down_menu_container), "");
        this.bGW.setOnItemClickListener(new AnonymousClass2());
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.fragment.KeywordMetadataFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("KeywordMetadataFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.fragment.KeywordMetadataFragment$1", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            KeywordMetadataFragment.this.gf(true);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new q(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.fragment.KeywordMetadataFragment$2, reason: invalid class name */
    class AnonymousClass2 implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("KeywordMetadataFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.home.fragment.KeywordMetadataFragment$2", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            int i2;
            AlbumM albumM;
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view) && KeywordMetadataFragment.this.dsp.getListData() != null && (i2 = (int) j) >= 0 && i2 < KeywordMetadataFragment.this.dsp.getListData().size() && (albumM = (AlbumM) KeywordMetadataFragment.this.dsp.getListData().get(i2)) != null) {
                com.ximalaya.ting.android.host.manager.z.a.a(albumM, 2, 10, albumM.getRecommentSrc(), albumM.getRecTrack(), -1, KeywordMetadataFragment.this.eY());
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            com.ximalaya.a.f.Hn().c(new r(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        if (!this.dsz) {
            axu();
        } else {
            NP();
        }
    }

    private void axu() {
        if (this.dtI) {
            return;
        }
        this.dtI = true;
        a(BaseFragment.a.LOADING);
        HashMap map = new HashMap();
        map.put("categoryId", String.valueOf(this.ddM));
        map.put(com.ximalaya.ting.lite.main.model.album.h.RECOMMEND_KEYWORD_ID, String.valueOf(this.dtF));
        map.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(eY()));
        map.put("speed", "1");
        com.ximalaya.ting.lite.main.d.a.x(map, new com.ximalaya.ting.android.opensdk.b.c<List<com.ximalaya.ting.android.host.model.f.a>>() { // from class: com.ximalaya.ting.lite.main.home.fragment.KeywordMetadataFragment.3
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public void onSuccess(List<com.ximalaya.ting.android.host.model.f.a> list) {
                KeywordMetadataFragment.this.dtI = false;
                if (KeywordMetadataFragment.this.IX()) {
                    if (list == null) {
                        KeywordMetadataFragment.this.dsz = false;
                        KeywordMetadataFragment.this.a(BaseFragment.a.NOCONTENT);
                    } else {
                        KeywordMetadataFragment.this.dsz = true;
                        KeywordMetadataFragment.this.a(BaseFragment.a.OK);
                        KeywordMetadataFragment.this.dst.setMetadata(list);
                        KeywordMetadataFragment.this.dst.setFold(true);
                    }
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                KeywordMetadataFragment.this.dtI = false;
                if (KeywordMetadataFragment.this.IX()) {
                    KeywordMetadataFragment.this.a(BaseFragment.a.NETWOEKERROR);
                }
            }
        });
    }

    private void NP() {
        if (this.dtI) {
            return;
        }
        RefreshLoadMoreListView refreshLoadMoreListView = this.bGW;
        if (refreshLoadMoreListView != null) {
            refreshLoadMoreListView.setMode(PullToRefreshBase.Mode.PULL_FROM_START);
        }
        com.ximalaya.ting.lite.main.home.manager.d<AlbumM> dVar = this.dsB;
        if (dVar != null && this.dgw == 1) {
            dVar.onRefresh();
        }
        this.dtI = true;
        a(BaseFragment.a.LOADING);
        HashMap map = new HashMap();
        map.put("calcDimension", this.dso);
        map.put("categoryId", String.valueOf(this.ddM));
        map.put(com.ximalaya.ting.lite.main.model.album.h.RECOMMEND_KEYWORD_ID, String.valueOf(this.dtF));
        map.put("device", "android");
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(eY()));
        map.put("metadatas", this.dtH);
        map.put("pageId", String.valueOf(this.dgw));
        map.put("pageSize", "20");
        map.put("scale", "1");
        map.put("network", CommonRequestM.getInstanse().getNetWorkType());
        map.put("operator", com.ximalaya.ting.android.xmutil.f.eF(this.mContext) + "");
        map.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(this.mContext));
        map.put("appid", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
        }
        com.ximalaya.ting.android.host.util.n.H(map);
        com.ximalaya.ting.lite.main.d.a.w(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<AlbumM>>() { // from class: com.ximalaya.ting.lite.main.home.fragment.KeywordMetadataFragment.4
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final com.ximalaya.ting.android.host.model.e.b<AlbumM> bVar) {
                KeywordMetadataFragment.this.dtI = false;
                if (KeywordMetadataFragment.this.IX()) {
                    KeywordMetadataFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.home.fragment.KeywordMetadataFragment.4.1
                        @Override // com.ximalaya.ting.android.framework.a.a
                        public void onReady() {
                            com.ximalaya.ting.android.host.model.e.b bVar2 = bVar;
                            if (bVar2 == null || com.ximalaya.ting.android.host.util.a.l.c(bVar2.getList())) {
                                if (KeywordMetadataFragment.this.dgw == 1) {
                                    if (KeywordMetadataFragment.this.dsp != null) {
                                        KeywordMetadataFragment.this.dsp.clear();
                                        KeywordMetadataFragment.this.dsp.notifyDataSetChanged();
                                    }
                                    KeywordMetadataFragment.this.a(BaseFragment.a.NOCONTENT);
                                } else {
                                    KeywordMetadataFragment.this.a(BaseFragment.a.OK);
                                }
                                KeywordMetadataFragment.this.bGW.dg(false);
                                return;
                            }
                            if (KeywordMetadataFragment.this.dgw == 1 && KeywordMetadataFragment.this.dsp != null) {
                                KeywordMetadataFragment.this.dsp.clear();
                            }
                            if (KeywordMetadataFragment.this.dgw < bVar.getMaxPageId()) {
                                KeywordMetadataFragment.this.bGW.dg(true);
                            } else {
                                KeywordMetadataFragment.this.bGW.dg(false);
                            }
                            if (KeywordMetadataFragment.this.dsB == null || com.ximalaya.ting.android.host.util.a.l.c(bVar.getList())) {
                                if (KeywordMetadataFragment.this.dsp != null) {
                                    KeywordMetadataFragment.this.dsp.notifyDataSetChanged();
                                }
                                KeywordMetadataFragment.this.a(BaseFragment.a.OK);
                                return;
                            }
                            KeywordMetadataFragment.this.dsB.c(bVar.getList(), false, KeywordMetadataFragment.this.dgw != 1);
                        }
                    });
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                KeywordMetadataFragment.this.dtI = false;
                KeywordMetadataFragment.this.a(BaseFragment.a.NETWOEKERROR);
                com.ximalaya.ting.android.xmutil.d.i("KeywordMetadataFragment", "code:" + i + "  message:" + str);
            }
        });
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_keyword_metadata;
    }

    @Override // com.ximalaya.ting.android.framework.view.refreshload.a
    public void onMore() {
        gf(false);
        this.dgw++;
        loadData();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void onRefresh() {
        this.dgw = 1;
        loadData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gf(boolean z) {
        if (z == this.dsx || (z && this.dtI)) {
            return;
        }
        if (this.dsx) {
            this.dsx = false;
            this.dsr.removeView(this.dst);
            this.dst.gg(true);
            this.dst.gh(true);
            this.dsq.addView(this.dst);
            this.dst.setBackgroundColor(0);
            return;
        }
        this.dsx = true;
        this.dsq.removeView(this.dst);
        this.dst.setFold(false);
        this.dst.gg(false);
        this.dst.gh(false);
        FrameLayout frameLayout = this.dsr;
        frameLayout.addView(this.dst, frameLayout.getChildCount() - 1);
        this.dst.setBackgroundColor(-1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ximalaya.ting.lite.main.home.view.ChooseMetadataView.a
    public void u(String str, String str2, String str3) {
        gf(false);
        ((ListView) this.bGW.getRefreshableView()).setSelection(0);
        this.dso = str;
        this.dtH = str2;
        this.dtD.setText(str3);
        this.dgw = 1;
        loadData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ximalaya.ting.lite.main.base.GotoTopFragment
    public void avW() {
        RefreshLoadMoreListView refreshLoadMoreListView = this.bGW;
        if (refreshLoadMoreListView == null) {
            return;
        }
        ((ListView) refreshLoadMoreListView.getRefreshableView()).setSelection(0);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void a(BaseFragment.a aVar) {
        switch (aVar) {
            case OK:
            case LOADING:
                super.a(aVar);
                this.dsw.setVisibility(8);
                break;
            case NOCONTENT:
                AbstractAdapter<AlbumM> abstractAdapter = this.dsp;
                if (abstractAdapter != null) {
                    abstractAdapter.clear();
                }
                super.a(BaseFragment.a.OK);
                this.dsw.setImageResource(com.ximalaya.ting.android.a.a.e.main_bg_meta_nocontent);
                this.dsw.setVisibility(0);
                break;
            case NETWOEKERROR:
                AbstractAdapter<AlbumM> abstractAdapter2 = this.dsp;
                if (abstractAdapter2 != null) {
                    abstractAdapter2.clear();
                }
                super.a(BaseFragment.a.OK);
                com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.a.a.i.main_network_error);
                this.dsw.setImageResource(com.ximalaya.ting.android.a.a.e.host_no_net);
                this.dsw.setVisibility(0);
                break;
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return getClass() != null ? getClass().getSimpleName() : "";
    }

    @Override // com.ximalaya.ting.lite.main.home.manager.d.b
    public boolean axe() {
        AbstractAdapter<AlbumM> abstractAdapter = this.dsp;
        return (abstractAdapter == null || com.ximalaya.ting.android.host.util.a.l.c(abstractAdapter.getListData())) ? false : true;
    }

    @Override // com.ximalaya.ting.lite.main.home.manager.d.b
    public void b(boolean z, final List<AlbumM> list) {
        if (this.dsp != null && IX()) {
            com.ximalaya.ting.android.host.manager.p.a.l(new Runnable() { // from class: com.ximalaya.ting.lite.main.home.fragment.KeywordMetadataFragment.5
                @Override // java.lang.Runnable
                public void run() {
                    KeywordMetadataFragment.this.dsp.J(list);
                    KeywordMetadataFragment.this.a(BaseFragment.a.OK);
                }
            });
        }
    }

    @Override // com.ximalaya.ting.lite.main.home.manager.d.b
    public void notifyDataSetChanged() {
        if (IX()) {
            com.ximalaya.ting.android.host.manager.p.a.l(new Runnable() { // from class: com.ximalaya.ting.lite.main.home.fragment.KeywordMetadataFragment.6
                @Override // java.lang.Runnable
                public void run() {
                    if (KeywordMetadataFragment.this.dsp != null) {
                        KeywordMetadataFragment.this.dsp.notifyDataSetChanged();
                    }
                }
            });
        }
    }

    @Override // com.ximalaya.ting.lite.main.home.manager.d.b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AlbumM b(com.ximalaya.ting.android.host.model.ad.o oVar) {
        if (oVar.getAdvertis() != null) {
            if (oVar.getAdvertis().getShowstyle() == 7) {
                oVar.setItemType(com.ximalaya.ting.lite.main.home.manager.d.axz());
            } else if (oVar.getAdvertis().getShowstyle() == 37) {
                oVar.setItemType(com.ximalaya.ting.lite.main.home.manager.d.axA());
            }
        }
        return new AlbumM(oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ximalaya.ting.lite.main.home.manager.d.b
    public List<com.ximalaya.ting.android.host.model.ad.o> axf() {
        RefreshLoadMoreListView refreshLoadMoreListView;
        if (this.dsp == null || (refreshLoadMoreListView = this.bGW) == null || refreshLoadMoreListView.getRefreshableView() == 0) {
            return null;
        }
        return com.ximalaya.ting.lite.main.home.manager.d.a((ListView) this.bGW.getRefreshableView(), new com.ximalaya.ting.lite.main.home.manager.d.a<AlbumM>() { // from class: com.ximalaya.ting.lite.main.home.fragment.KeywordMetadataFragment.7
            @Override // com.ximalaya.ting.lite.main.home.manager.d.a
            public List<AlbumM> getListData() {
                if (KeywordMetadataFragment.this.dsp != null) {
                    return KeywordMetadataFragment.this.dsp.getListData();
                }
                return null;
            }

            @Override // com.ximalaya.ting.lite.main.home.manager.d.a
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.ad.o bE(AlbumM albumM) {
                if (albumM == null || albumM.getRecommendAd() == null) {
                    return null;
                }
                return albumM.getRecommendAd();
            }
        });
    }
}
