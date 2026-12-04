package com.ximalaya.ting.lite.main.home.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.adapter.AbstractAdapter;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.base.GotoTopFragment;
import com.ximalaya.ting.lite.main.base.album.AlbumAdapter;
import com.ximalaya.ting.lite.main.home.view.ChooseMetadataView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ValidFragment"})
public class CategoryMetadataFragment extends GotoTopFragment implements View.OnClickListener, com.ximalaya.ting.android.framework.view.refreshload.a, com.ximalaya.ting.lite.main.home.manager.d.b<AlbumM>, ChooseMetadataView.a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private RefreshLoadMoreListView bGW;
    private com.ximalaya.ting.lite.main.home.manager.d<AlbumM> dsB;
    private AbstractAdapter<AlbumM> dsp;
    private FrameLayout dsq;
    private FrameLayout dsr;
    private TextView dss;
    private ChooseMetadataView dst;
    private String dsu;
    private LinearLayout dsv;
    private ImageView dsw;
    private View dsy;
    private boolean mLastItemVisible;
    private int ddM = -1;
    private int dsm = -1;
    private int dsn = -1;
    private String dso = "最火";
    private int dgw = 1;
    private final List<String> metadataList = new ArrayList();
    private boolean bAn = false;
    private boolean hasMore = true;
    private boolean dsx = false;
    private boolean dsz = false;
    private final List<Album> dsA = new ArrayList();
    private boolean djV = false;
    private boolean dsC = false;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("CategoryMetadataFragment.java", CategoryMetadataFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.fragment.CategoryMetadataFragment", "android.view.View", "v", "", "void"), 492);
    }

    @Override // com.ximalaya.ting.lite.main.home.manager.d.b
    public Fragment axd() {
        return this;
    }

    @Override // com.ximalaya.ting.android.framework.view.refreshload.a
    public void onMore() {
    }

    @Override // com.ximalaya.ting.lite.main.home.manager.d.b
    public /* synthetic */ Activity getActivity() {
        return super.eY();
    }

    static /* synthetic */ int k(CategoryMetadataFragment categoryMetadataFragment) {
        int i = categoryMetadataFragment.dgw;
        categoryMetadataFragment.dgw = i + 1;
        return i;
    }

    public static Bundle A(int i, int i2, int i3) {
        Bundle bundle = new Bundle();
        bundle.putInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID, i);
        bundle.putInt("key_metadata_id", i2);
        bundle.putInt("key_metadata_value_id", i3);
        bundle.putBoolean("key_need_title_bar", false);
        return bundle;
    }

    public static Bundle nL(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID, i);
        bundle.putBoolean("key_need_title_bar", true);
        return bundle;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return getClass() != null ? getClass().getSimpleName() : "";
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.ddM = arguments.getInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID, -1);
            this.djV = arguments.getBoolean("key_need_title_bar", false);
            this.dsm = arguments.getInt("key_metadata_id", -1);
            this.dsn = arguments.getInt("key_metadata_value_id", -1);
        }
        cM(this.djV);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.dsy = findViewById(com.ximalaya.ting.android.a.a.f.main_title_bar);
        this.dsr = (FrameLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_fl_pull_down_menu_container);
        this.metadataList.add("最火");
        this.dss = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_metadatas);
        this.bGW = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.a.a.f.main_listview);
        this.bGW.setOnRefreshLoadMoreListener(this);
        this.dsp = com.ximalaya.ting.lite.main.home.manager.d.a(this.mContext, new AlbumAdapter(this.mActivity, this.dsA));
        this.dst = new ChooseMetadataView(eY());
        this.dst.setFrom(1);
        this.dst.setCategoryId(this.ddM + "");
        this.dst.a(this);
        Fragment fragmentFc = fc();
        if (fragmentFc instanceof HomeCategoryContentTabFragment) {
            this.dst.setSlideView(((HomeCategoryContentTabFragment) fragmentFc).IY());
        } else {
            this.dst.setSlideView(IY());
        }
        this.dsq = new FrameLayout(this.mContext);
        this.dsq.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        this.dsq.addView(this.dst);
        ((ListView) this.bGW.getRefreshableView()).addHeaderView(this.dsq);
        this.dsv = new LinearLayout(this.mContext);
        this.dsv.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        this.dsv.setGravity(17);
        this.dsw = new ImageView(this.mContext);
        this.dsw.setPadding(0, com.ximalaya.ting.android.framework.g.b.d(this.mContext, 30.0f), 0, 0);
        this.dsw.setImageResource(com.ximalaya.ting.android.a.a.e.main_bg_meta_nocontent);
        this.dsv.addView(this.dsw);
        this.dsv.setVisibility(8);
        this.dsw.setVisibility(8);
        ((ListView) this.bGW.getRefreshableView()).addFooterView(this.dsv);
        this.bGW.setAdapter(this.dsp);
        ((ListView) this.bGW.getRefreshableView()).setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.ximalaya.ting.lite.main.home.fragment.CategoryMetadataFragment.1
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i) {
                if (i == 0 && CategoryMetadataFragment.this.mLastItemVisible && !CategoryMetadataFragment.this.bAn && CategoryMetadataFragment.this.hasMore) {
                    CategoryMetadataFragment.this.gc(false);
                    CategoryMetadataFragment.this.loadData();
                }
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                if (i <= 1) {
                    CategoryMetadataFragment.this.dsr.setVisibility(4);
                } else {
                    CategoryMetadataFragment.this.dsr.setVisibility(0);
                    CategoryMetadataFragment.this.gc(false);
                }
                CategoryMetadataFragment.this.mLastItemVisible = i3 > 0 && i2 + i >= i3 - 1;
                if (CategoryMetadataFragment.this.Nz() != null) {
                    CategoryMetadataFragment.this.Nz().dr(i > 12);
                }
            }
        });
        findViewById(com.ximalaya.ting.android.a.a.f.main_fl_pull_down_menu_container).setOnClickListener(new AnonymousClass2());
        AutoTraceHelper.d(findViewById(com.ximalaya.ting.android.a.a.f.main_fl_pull_down_menu_container), "");
        this.bGW.setOnItemClickListener(new AnonymousClass3());
        a(BaseFragment.a.LOADING);
        if (this.djV) {
            this.dsy.setVisibility(0);
            setTitle("全部");
            SlideView slideViewIY = IY();
            if (slideViewIY != null) {
                this.dst.setSlideView(slideViewIY);
            }
        }
        this.dsB = new com.ximalaya.ting.lite.main.home.manager.d<>(this);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.fragment.CategoryMetadataFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("CategoryMetadataFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.fragment.CategoryMetadataFragment$2", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            CategoryMetadataFragment.this.gc(true);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.fragment.CategoryMetadataFragment$3, reason: invalid class name */
    class AnonymousClass3 implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("CategoryMetadataFragment.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.home.fragment.CategoryMetadataFragment$3", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 241);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            int i2;
            AlbumM albumM;
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view) && CategoryMetadataFragment.this.dsp.getListData() != null && (i2 = (int) j) >= 0 && i2 < CategoryMetadataFragment.this.dsp.getListData().size() && (albumM = (AlbumM) CategoryMetadataFragment.this.dsp.getListData().get(i2)) != null) {
                com.ximalaya.ting.android.host.manager.z.a.a(albumM, 2, 10, albumM.getRecommentSrc(), albumM.getRecTrack(), -1, CategoryMetadataFragment.this.eY());
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            com.ximalaya.a.f.Hn().c(new b(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gc(boolean z) {
        if (z == this.dsx || (z && this.bAn)) {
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
        this.dst.gh(false);
        this.dst.gg(false);
        FrameLayout frameLayout = this.dsr;
        frameLayout.addView(this.dst, frameLayout.getChildCount() - 1);
        this.dst.setBackgroundColor(-1);
    }

    void axb() {
        if (this.bAn) {
            return;
        }
        com.ximalaya.ting.lite.main.home.manager.d<AlbumM> dVar = this.dsB;
        if (dVar != null && this.dgw == 1) {
            dVar.onRefresh();
        }
        HashMap map = new HashMap();
        map.put("categoryId", this.ddM + "");
        if (!TextUtils.isEmpty(this.dsu)) {
            map.put("metadatas", this.dsu);
        }
        map.put("calcDimension", this.dso);
        map.put("pageId", this.dgw + "");
        map.put("pageSize", "20");
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(this.mContext));
        map.put("device", "android");
        map.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(eY()));
        com.ximalaya.ting.android.host.util.n.H(map);
        this.bAn = true;
        com.ximalaya.ting.lite.main.d.a.w(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<AlbumM>>() { // from class: com.ximalaya.ting.lite.main.home.fragment.CategoryMetadataFragment.4
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final com.ximalaya.ting.android.host.model.e.b<AlbumM> bVar) {
                if (CategoryMetadataFragment.this.IX()) {
                    CategoryMetadataFragment.this.bAn = false;
                    CategoryMetadataFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.home.fragment.CategoryMetadataFragment.4.1
                        @Override // com.ximalaya.ting.android.framework.a.a
                        public void onReady() {
                            if (CategoryMetadataFragment.this.IX()) {
                                if (bVar == null) {
                                    if (CategoryMetadataFragment.this.dsA.size() == 0) {
                                        CategoryMetadataFragment.this.a(BaseFragment.a.NETWOEKERROR);
                                        return;
                                    }
                                    return;
                                }
                                if (CategoryMetadataFragment.this.dgw == 1) {
                                    CategoryMetadataFragment.this.dsA.clear();
                                    CategoryMetadataFragment.this.dsp.notifyDataSetChanged();
                                }
                                List list = bVar.getList();
                                if ((list != null ? list.size() : 0) + CategoryMetadataFragment.this.dsA.size() == 0) {
                                    CategoryMetadataFragment.this.dsp.notifyDataSetChanged();
                                    CategoryMetadataFragment.this.bGW.setHasMoreNoFooterView(false);
                                    CategoryMetadataFragment.this.bGW.setMode(PullToRefreshBase.Mode.DISABLED);
                                    CategoryMetadataFragment.this.dsv.setVisibility(0);
                                    CategoryMetadataFragment.this.dsw.setImageResource(com.ximalaya.ting.android.a.a.e.main_bg_meta_nocontent);
                                    CategoryMetadataFragment.this.dsw.setVisibility(0);
                                    return;
                                }
                                boolean z = CategoryMetadataFragment.this.dgw == 1;
                                if (bVar.getMaxPageId() <= CategoryMetadataFragment.this.dgw) {
                                    CategoryMetadataFragment.this.bGW.dg(false);
                                    CategoryMetadataFragment.this.bGW.setHasMoreNoFooterView(false);
                                    CategoryMetadataFragment.this.hasMore = false;
                                } else {
                                    CategoryMetadataFragment.k(CategoryMetadataFragment.this);
                                    CategoryMetadataFragment.this.bGW.dg(true);
                                    CategoryMetadataFragment.this.hasMore = true;
                                }
                                if (CategoryMetadataFragment.this.dsB == null || com.ximalaya.ting.android.host.util.a.l.c(list)) {
                                    CategoryMetadataFragment.this.dsp.notifyDataSetChanged();
                                    CategoryMetadataFragment.this.a(BaseFragment.a.OK);
                                } else {
                                    CategoryMetadataFragment.this.dsB.c(list, false, true ^ z);
                                }
                            }
                        }
                    });
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                CategoryMetadataFragment.this.bAn = false;
                if (CategoryMetadataFragment.this.IX()) {
                    CategoryMetadataFragment.this.a(BaseFragment.a.OK);
                    if (CategoryMetadataFragment.this.dsA.size() == 0) {
                        CategoryMetadataFragment.this.a(BaseFragment.a.NETWOEKERROR);
                    } else {
                        com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.a.a.i.main_network_error);
                    }
                }
            }
        });
    }

    private void axc() {
        if (this.bAn) {
            return;
        }
        HashMap map = new HashMap();
        map.put("categoryId", this.ddM + "");
        map.put("channel", com.ximalaya.ting.android.host.util.a.c.getChannelInApk(eY()));
        map.put("device", "android");
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(eY()));
        map.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(eY()));
        map.put("speed", "2");
        this.bAn = true;
        a(BaseFragment.a.LOADING);
        com.ximalaya.ting.lite.main.d.a.a(0, map, new com.ximalaya.ting.android.opensdk.b.c<List<com.ximalaya.ting.android.host.model.f.a>>() { // from class: com.ximalaya.ting.lite.main.home.fragment.CategoryMetadataFragment.5
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final List<com.ximalaya.ting.android.host.model.f.a> list) {
                CategoryMetadataFragment.this.bAn = false;
                if (list == null) {
                    CategoryMetadataFragment.this.dsz = false;
                    if (CategoryMetadataFragment.this.IX()) {
                        CategoryMetadataFragment.this.a(BaseFragment.a.NOCONTENT);
                        return;
                    }
                    return;
                }
                CategoryMetadataFragment.this.dsz = true;
                if (CategoryMetadataFragment.this.IX()) {
                    CategoryMetadataFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.home.fragment.CategoryMetadataFragment.5.1
                        @Override // com.ximalaya.ting.android.framework.a.a
                        public void onReady() {
                            CategoryMetadataFragment.this.dst.setMetadata(list, CategoryMetadataFragment.this.dsm, CategoryMetadataFragment.this.dsn);
                        }
                    });
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                CategoryMetadataFragment.this.bAn = false;
                if (CategoryMetadataFragment.this.IX()) {
                    CategoryMetadataFragment.this.a(BaseFragment.a.NETWOEKERROR);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        if (IX()) {
            com.ximalaya.ting.android.xmutil.d.d("CategoryMetadateFragment", "loadData");
            this.bGW.setMode(PullToRefreshBase.Mode.PULL_FROM_START);
            if (getUserVisibleHint()) {
                if (this.dsz) {
                    this.dsC = true;
                    axb();
                } else {
                    axc();
                }
            }
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!this.dsC && z && isResumed()) {
            loadData();
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_category_metadata;
    }

    static final void a(CategoryMetadataFragment categoryMetadataFragment, View view, org.a.a.a aVar) {
        view.getId();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void onRefresh() {
        this.dgw = 1;
        loadData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ximalaya.ting.lite.main.home.view.ChooseMetadataView.a
    public void u(String str, String str2, String str3) {
        gc(false);
        ((ListView) this.bGW.getRefreshableView()).setSelection(0);
        this.dso = str;
        this.dsu = str2;
        this.dss.setText(str3);
        com.ximalaya.ting.android.xmutil.d.d("CategoryMetadateFragment", "onMetadataChange=" + str + "   " + str2 + "   " + str3);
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
                super.a(BaseFragment.a.OK);
                this.dsw.setImageResource(com.ximalaya.ting.android.a.a.e.main_bg_meta_nocontent);
                this.dsw.setVisibility(0);
                break;
            case NETWOEKERROR:
                super.a(BaseFragment.a.OK);
                com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.a.a.i.main_network_error);
                this.dsw.setImageResource(com.ximalaya.ting.android.a.a.e.host_no_net);
                this.dsw.setVisibility(0);
                break;
        }
    }

    @Override // com.ximalaya.ting.lite.main.home.manager.d.b
    public boolean axe() {
        return !com.ximalaya.ting.android.host.util.a.l.c(this.dsA);
    }

    @Override // com.ximalaya.ting.lite.main.home.manager.d.b
    public void b(boolean z, final List<AlbumM> list) {
        if (IX()) {
            com.ximalaya.ting.android.host.manager.p.a.l(new Runnable() { // from class: com.ximalaya.ting.lite.main.home.fragment.CategoryMetadataFragment.6
                @Override // java.lang.Runnable
                public void run() {
                    CategoryMetadataFragment.this.a(BaseFragment.a.OK);
                    CategoryMetadataFragment.this.dsA.addAll(list);
                    CategoryMetadataFragment.this.dsp.notifyDataSetChanged();
                }
            });
        }
    }

    @Override // com.ximalaya.ting.lite.main.home.manager.d.b
    public void notifyDataSetChanged() {
        if (IX()) {
            com.ximalaya.ting.android.host.manager.p.a.l(new Runnable() { // from class: com.ximalaya.ting.lite.main.home.fragment.CategoryMetadataFragment.7
                @Override // java.lang.Runnable
                public void run() {
                    if (CategoryMetadataFragment.this.dsp != null) {
                        CategoryMetadataFragment.this.dsp.notifyDataSetChanged();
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
        return com.ximalaya.ting.lite.main.home.manager.d.a((ListView) this.bGW.getRefreshableView(), new com.ximalaya.ting.lite.main.home.manager.d.a<AlbumM>() { // from class: com.ximalaya.ting.lite.main.home.fragment.CategoryMetadataFragment.8
            @Override // com.ximalaya.ting.lite.main.home.manager.d.a
            public List<AlbumM> getListData() {
                if (CategoryMetadataFragment.this.dsp != null) {
                    return CategoryMetadataFragment.this.dsp.getListData();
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
