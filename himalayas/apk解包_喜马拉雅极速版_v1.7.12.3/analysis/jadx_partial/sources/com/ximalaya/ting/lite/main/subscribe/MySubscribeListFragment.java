package com.ximalaya.ting.lite.main.subscribe;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.b.g;
import com.ximalaya.ting.android.host.b.i;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.subscribe.adapter.MySubscribeListAdapter;
import com.ximalaya.ting.lite.main.tab.CollectedAndDownloadTabFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MySubscribeListFragment extends BaseFragment2 implements View.OnClickListener, com.ximalaya.ting.android.framework.view.refreshload.a, i, IMainFunctionAction.a, com.ximalaya.ting.android.host.manager.z.a.b {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private String dCK;
    private RefreshLoadMoreListView dCL;
    private WoTingSubscribeGridAdapter dCM;
    private MySubscribeListAdapter dCN;
    private ViewGroup dCO;
    private g.a dCQ;
    private boolean dhj;
    private boolean dCJ = true;
    private int dgw = 1;
    private boolean dCP = true;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("MySubscribeListFragment.java", MySubscribeListFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 99);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.subscribe.MySubscribeListFragment", "android.view.View", "v", "", "void"), 493);
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void a(LoginInfoModelNew loginInfoModelNew) {
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void a(LoginInfoModelNew loginInfoModelNew, LoginInfoModelNew loginInfoModelNew2) {
    }

    static /* synthetic */ int e(MySubscribeListFragment mySubscribeListFragment) {
        int i = mySubscribeListFragment.dgw;
        mySubscribeListFragment.dgw = i + 1;
        return i;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return getClass().getSimpleName();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.ximalaya.ting.android.host.manager.a.c.SH().a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.bGx.agf();
        this.dCL = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.a.a.f.main_listenNote_listView);
        this.dCL.setOnRefreshLoadMoreListener(this);
        this.dCP = m.fr(this.mActivity).getBoolean("my_subscribe_switch_show_type", true);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mActivity);
        int i = com.ximalaya.ting.android.a.a.h.main_woting_no_content_layout;
        View view = (View) com.ximalaya.a.c.Hm().a(new d(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.dCO = (ViewGroup) view.findViewById(com.ximalaya.ting.android.a.a.f.main_layout_error_status);
        ((ListView) this.dCL.getRefreshableView()).addHeaderView(view);
        aAK();
        aAA();
        this.dCL.a(new AbsListView.OnScrollListener() { // from class: com.ximalaya.ting.lite.main.subscribe.MySubscribeListFragment.1
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i2) {
                MySubscribeListFragment.this.gv(i2 == 0);
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i2, int i3, int i4) {
                if (MySubscribeListFragment.this.Nz() != null) {
                    MySubscribeListFragment.this.Nz().dr(i2 > 12);
                }
            }
        });
        this.dCQ = new AnonymousClass2();
        com.ximalaya.ting.android.host.manager.z.a.a(this);
    }

    static final View a(MySubscribeListFragment mySubscribeListFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.subscribe.MySubscribeListFragment$2, reason: invalid class name */
    class AnonymousClass2 implements g.a {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("MySubscribeListFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.subscribe.MySubscribeListFragment$2", "android.view.View", "btn", "", "void"), TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY);
        }

        AnonymousClass2() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (MySubscribeListFragment.this.dCL == null) {
                return;
            }
            ((ListView) MySubscribeListFragment.this.dCL.getRefreshableView()).setSelection(0);
            Fragment fragmentFc = MySubscribeListFragment.this.fc();
            if (fragmentFc instanceof CollectedAndDownloadTabFragment) {
                ((CollectedAndDownloadTabFragment) fragmentFc).aAQ();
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
                f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void aAA() {
        if (this.dCP) {
            if (this.dCN == null) {
                this.dCN = new MySubscribeListAdapter(this, new ArrayList());
                this.dCL.setAdapter(this.dCN);
                ((ListView) this.dCL.getRefreshableView()).setSelector(com.ximalaya.ting.android.a.a.c.main_transparent);
                return;
            }
            return;
        }
        if (this.dCM == null) {
            this.dCM = new WoTingSubscribeGridAdapter(this.mContext);
            this.dCL.setAdapter(this.dCM);
            ((ListView) this.dCL.getRefreshableView()).setSelector(com.ximalaya.ting.android.a.a.c.main_transparent);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z || this.dCL == null || aAH()) {
            return;
        }
        loadData();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        if (this.dCL != null && !aAH()) {
            loadData();
        }
        if (Nz() == null || this.dCQ == null) {
            return;
        }
        Nz().a(this.dCQ);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        aAA();
        aAF();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aAB() {
        aAE();
        gv(false);
        this.dCL.dg(false);
        this.dCL.setHasMoreNoFooterView(false);
        this.dCL.setMode(PullToRefreshBase.Mode.DISABLED);
        this.dCO.setVisibility(0);
        gu(false);
        ((ImageView) this.dCO.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_error_status)).setImageResource(com.ximalaya.ting.android.a.a.e.main_abc_img_no_subscription);
        ((TextView) this.dCO.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_error_status_info)).setText("没有订阅过的节目哦");
        ((TextView) this.dCO.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_error_status_btn)).setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) this.dCO.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_add_subscribe);
        linearLayout.setVisibility(0);
        linearLayout.setOnClickListener(new AnonymousClass3());
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.subscribe.MySubscribeListFragment$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("MySubscribeListFragment.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.subscribe.MySubscribeListFragment$3", "android.view.View", "v", "", "void"), 211);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            MySubscribeListFragment.this.aAL();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aAC() {
        aAE();
        gv(false);
        this.dCL.dg(false);
        this.dCL.setHasMoreNoFooterView(false);
        this.dCL.setMode(PullToRefreshBase.Mode.DISABLED);
        this.dCO.setVisibility(0);
        gu(false);
        ((ImageView) this.dCO.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_error_status)).setImageResource(com.ximalaya.ting.android.a.a.e.host_no_net);
        ((TextView) this.dCO.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_error_status_info)).setText("网络异常，请稍后再试");
        TextView textView = (TextView) this.dCO.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_error_status_btn);
        textView.setVisibility(0);
        textView.setText("点击重试");
        ((LinearLayout) this.dCO.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_add_subscribe)).setVisibility(8);
        textView.setOnClickListener(new AnonymousClass4());
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.subscribe.MySubscribeListFragment$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("MySubscribeListFragment.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.subscribe.MySubscribeListFragment$4", "android.view.View", "v", "", "void"), 244);
        }

        AnonymousClass4() {
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            MySubscribeListFragment.this.dCJ = true;
            MySubscribeListFragment.this.loadData();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aAD() {
        this.dCO.setVisibility(8);
        this.dCL.setMode(PullToRefreshBase.Mode.PULL_FROM_START);
        gu(true);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected View wI() {
        View viewWI = super.wI();
        if (viewWI != null) {
            viewWI.setPadding(0, 0, 0, com.ximalaya.ting.android.framework.g.b.d(this.mActivity, 200.0f));
        }
        return viewWI;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_listen_note_list;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_listenNoteList_title;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void onRefresh() {
        this.dgw = 1;
        RefreshLoadMoreListView refreshLoadMoreListView = this.dCL;
        if (refreshLoadMoreListView != null) {
            refreshLoadMoreListView.post(new Runnable() { // from class: com.ximalaya.ting.lite.main.subscribe.MySubscribeListFragment.5
                @Override // java.lang.Runnable
                public void run() {
                    MySubscribeListFragment.this.dCL.setFooterViewVisible(0);
                }
            });
        }
        if (this.dCL == null || aAH()) {
            return;
        }
        loadData();
    }

    @Override // com.ximalaya.ting.android.framework.view.refreshload.a
    public void onMore() {
        loadData();
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void b(LoginInfoModelNew loginInfoModelNew) {
        if (IH()) {
            this.dCJ = true;
        }
        onRefresh();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        com.ximalaya.ting.android.host.manager.a.c.SH().b(this);
        com.ximalaya.ting.android.host.manager.z.a.b(this);
        if (Nz() == null || this.dCQ == null) {
            return;
        }
        Nz().b(this.dCQ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(List<Album> list, boolean z) {
        WoTingSubscribeGridAdapter woTingSubscribeGridAdapter;
        MySubscribeListAdapter mySubscribeListAdapter;
        if (this.dCP) {
            if (list == null || (mySubscribeListAdapter = this.dCN) == null) {
                return;
            }
            mySubscribeListAdapter.J(list);
            return;
        }
        if (list != null && (woTingSubscribeGridAdapter = this.dCM) != null) {
            List listAW = WoTingSubscribeGridAdapter.aW(woTingSubscribeGridAdapter.getListData());
            if (listAW == null) {
                listAW = new ArrayList();
            }
            listAW.addAll(list);
            this.dCM.clear();
            this.dCM.J(WoTingSubscribeGridAdapter.j(listAW, z));
        }
        WoTingSubscribeGridAdapter woTingSubscribeGridAdapter2 = this.dCM;
        if (woTingSubscribeGridAdapter2 != null) {
            woTingSubscribeGridAdapter2.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aAE() {
        WoTingSubscribeGridAdapter woTingSubscribeGridAdapter = this.dCM;
        if (woTingSubscribeGridAdapter != null) {
            woTingSubscribeGridAdapter.clear();
        }
        MySubscribeListAdapter mySubscribeListAdapter = this.dCN;
        if (mySubscribeListAdapter != null) {
            mySubscribeListAdapter.clear();
        }
    }

    private void aAF() {
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            aAB();
            return;
        }
        if (this.dhj) {
            return;
        }
        if (this.dCJ && this.dgw == 1) {
            a(BaseFragment.a.LOADING);
        }
        this.dCJ = false;
        this.dhj = true;
        HashMap map = new HashMap();
        if (this.dgw > 1 && !TextUtils.isEmpty(this.dCK)) {
            map.put("timeline", this.dCK);
        }
        map.put("size", String.valueOf(30));
        map.put("sign", this.dgw == 1 ? "2" : "1");
        com.ximalaya.ting.lite.main.d.a.k(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.lite.main.model.b.a>() { // from class: com.ximalaya.ting.lite.main.subscribe.MySubscribeListFragment.6
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final com.ximalaya.ting.lite.main.model.b.a aVar) {
                MySubscribeListFragment.this.dhj = false;
                if (MySubscribeListFragment.this.IX()) {
                    MySubscribeListFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.subscribe.MySubscribeListFragment.6.1
                        @Override // com.ximalaya.ting.android.framework.a.a
                        public void onReady() {
                            List<Album> listCreateAlbums;
                            boolean zIsHasMore;
                            MySubscribeListFragment.this.a(BaseFragment.a.OK);
                            com.ximalaya.ting.lite.main.model.b.a aVar2 = aVar;
                            if (aVar2 == null || aVar2.getData() == null) {
                                listCreateAlbums = null;
                                zIsHasMore = true;
                            } else {
                                zIsHasMore = aVar.getData().isHasMore();
                                listCreateAlbums = aVar.getData().createAlbums();
                            }
                            if (listCreateAlbums == null || listCreateAlbums.isEmpty()) {
                                zIsHasMore = false;
                            }
                            if (MySubscribeListFragment.this.dgw == 1) {
                                MySubscribeListFragment.this.aAE();
                            }
                            MySubscribeListFragment.this.i(listCreateAlbums, zIsHasMore);
                            if (!zIsHasMore) {
                                MySubscribeListFragment.this.dCL.dg(false);
                                MySubscribeListFragment.this.dCL.setHasMoreNoFooterView(false);
                            } else {
                                MySubscribeListFragment.e(MySubscribeListFragment.this);
                                MySubscribeListFragment.this.dCL.dg(true);
                                Object objAAG = MySubscribeListFragment.this.aAG();
                                if (objAAG instanceof AlbumM) {
                                    MySubscribeListFragment.this.dCK = ((AlbumM) objAAG).getTimeline();
                                }
                            }
                            if (MySubscribeListFragment.this.aAI()) {
                                MySubscribeListFragment.this.aAB();
                            } else {
                                MySubscribeListFragment.this.gv(true);
                                MySubscribeListFragment.this.aAD();
                            }
                            com.ximalaya.ting.android.host.manager.a.a.da(MySubscribeListFragment.this.mContext).db(MySubscribeListFragment.this.mContext);
                        }
                    });
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                MySubscribeListFragment.this.dhj = false;
                MySubscribeListFragment.this.a(BaseFragment.a.OK);
                if (MySubscribeListFragment.this.aAI()) {
                    MySubscribeListFragment.this.aAC();
                }
                com.ximalaya.ting.android.framework.g.g.fz(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object aAG() {
        List<Album> listData;
        if (this.dCP) {
            MySubscribeListAdapter mySubscribeListAdapter = this.dCN;
            if (mySubscribeListAdapter == null || (listData = mySubscribeListAdapter.getListData()) == null || listData.size() <= 0) {
                return null;
            }
            return listData.get(listData.size() - 1);
        }
        WoTingSubscribeGridAdapter woTingSubscribeGridAdapter = this.dCM;
        if (woTingSubscribeGridAdapter != null) {
            return woTingSubscribeGridAdapter.aAM();
        }
        return null;
    }

    private boolean aAH() {
        if (this.dCP) {
            return this.dCN == null;
        }
        return this.dCM == null;
    }

    public boolean aAI() {
        if (this.dCP) {
            MySubscribeListAdapter mySubscribeListAdapter = this.dCN;
            return mySubscribeListAdapter == null || mySubscribeListAdapter.getListData() == null || this.dCN.getListData().size() == 0;
        }
        WoTingSubscribeGridAdapter woTingSubscribeGridAdapter = this.dCM;
        return woTingSubscribeGridAdapter == null || woTingSubscribeGridAdapter.getListData() == null || this.dCM.getListData().size() == 0;
    }

    static final void a(MySubscribeListFragment mySubscribeListFragment, View view, org.a.a.a aVar) {
        if (view.getId() == com.ximalaya.ting.android.a.a.f.main_hint_login_lay) {
            com.ximalaya.ting.android.host.manager.a.c.H(mySubscribeListFragment.mContext, 1);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.a
    public View Uj() {
        return this.dCL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void aAJ() {
        List<Album> listAW;
        ArrayList arrayList = new ArrayList();
        if (this.dCP) {
            MySubscribeListAdapter mySubscribeListAdapter = this.dCN;
            if (mySubscribeListAdapter != null && mySubscribeListAdapter.getListData() != null) {
                arrayList.addAll(this.dCN.getListData());
            }
        } else {
            WoTingSubscribeGridAdapter woTingSubscribeGridAdapter = this.dCM;
            if (woTingSubscribeGridAdapter != null && woTingSubscribeGridAdapter.getListData() != null && (listAW = WoTingSubscribeGridAdapter.aW(this.dCM.getListData())) != null) {
                arrayList.addAll(listAW);
            }
        }
        this.dCP = !this.dCP;
        m.fr(this.mActivity).j("my_subscribe_switch_show_type", this.dCP);
        this.dCM = null;
        this.dCN = null;
        aAA();
        aAK();
        i((List<Album>) arrayList, true);
        ((ListView) this.dCL.getRefreshableView()).setSelection(0);
    }

    private void aAK() {
        Fragment fragmentFc = fc();
        if (fragmentFc instanceof CollectedAndDownloadTabFragment) {
            ((CollectedAndDownloadTabFragment) fragmentFc).ol(this.dCP ? com.ximalaya.ting.android.a.a.e.main_icon_woting_subscribe_list_show : com.ximalaya.ting.android.a.a.e.main_icon_woting_subscribe_grid_show);
        }
    }

    private void gu(boolean z) {
        Fragment fragmentFc = fc();
        if (fragmentFc instanceof CollectedAndDownloadTabFragment) {
            ((CollectedAndDownloadTabFragment) fragmentFc).gu(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gv(boolean z) {
        Fragment fragmentFc = fc();
        if (fragmentFc instanceof CollectedAndDownloadTabFragment) {
            ((CollectedAndDownloadTabFragment) fragmentFc).gv(z && !this.dhj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aAL() {
        Fragment fragmentFc = fc();
        if (fragmentFc instanceof CollectedAndDownloadTabFragment) {
            ((CollectedAndDownloadTabFragment) fragmentFc).aAL();
        }
    }

    @Override // com.ximalaya.ting.android.host.manager.z.a.b
    public void b(boolean z, long j) {
        onRefresh();
    }
}
