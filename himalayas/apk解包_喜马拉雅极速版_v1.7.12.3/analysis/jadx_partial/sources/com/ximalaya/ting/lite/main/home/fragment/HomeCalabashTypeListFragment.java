package com.ximalaya.ting.lite.main.home.fragment;

import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.model.album.RecommendDiscoveryM;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class HomeCalabashTypeListFragment extends BaseFragment2 implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private List<RecommendDiscoveryM> bEY;
    private com.ximalaya.ting.lite.main.home.a dpW;
    private RelativeLayout dsI;
    private TextView dsJ;
    private RecyclerView dsK;
    private com.ximalaya.ting.lite.main.base.a.a<RecommendDiscoveryM> dsL;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeCalabashTypeListFragment.java", HomeCalabashTypeListFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.fragment.HomeCalabashTypeListFragment", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "HomeCalabashTypeListFragment";
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nj() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
    }

    public HomeCalabashTypeListFragment() {
        super(true, 2, null);
        this.bEY = new ArrayList();
        this.dpW = new com.ximalaya.ting.lite.main.home.a(this);
    }

    public static HomeCalabashTypeListFragment l(ArrayList<RecommendDiscoveryM> arrayList) {
        HomeCalabashTypeListFragment homeCalabashTypeListFragment = new HomeCalabashTypeListFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("key_calabash_type_list", arrayList);
        homeCalabashTypeListFragment.setArguments(bundle);
        return homeCalabashTypeListFragment;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        ArrayList parcelableArrayList;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (parcelableArrayList = arguments.getParcelableArrayList("key_calabash_type_list")) == null) {
            return;
        }
        this.bEY.addAll(parcelableArrayList);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        setTitle("节目分类");
        this.dsK = (RecyclerView) findViewById(com.ximalaya.ting.android.a.a.f.main_rv);
        axg();
        this.dsL = new com.ximalaya.ting.lite.main.base.a.a<RecommendDiscoveryM>(this.mActivity, this.bEY) { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeCalabashTypeListFragment.1
            @Override // com.ximalaya.ting.lite.main.base.a.a
            public void a(com.ximalaya.ting.lite.main.base.a.c cVar, RecommendDiscoveryM recommendDiscoveryM, int i, int i2) {
                if (recommendDiscoveryM == null) {
                    return;
                }
                com.ximalaya.ting.android.framework.c.h.bZ(HomeCalabashTypeListFragment.this.mContext).a((ImageView) cVar.y(com.ximalaya.ting.android.a.a.f.main_iv_icon), recommendDiscoveryM.getCoverPath(), -1, com.ximalaya.ting.android.a.a.e.main_icon_home_tanghulu_error_def);
                cVar.O(com.ximalaya.ting.android.a.a.f.main_tv_title, recommendDiscoveryM.getTitle());
                cVar.b(new ViewOnClickListenerC03111(recommendDiscoveryM));
            }

            /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.fragment.HomeCalabashTypeListFragment$1$1, reason: invalid class name and collision with other inner class name */
            class ViewOnClickListenerC03111 implements View.OnClickListener {
                private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
                final /* synthetic */ RecommendDiscoveryM drq;

                static {
                    ajc$preClinit();
                }

                private static void ajc$preClinit() {
                    org.a.b.b.b bVar = new org.a.b.b.b("HomeCalabashTypeListFragment.java", ViewOnClickListenerC03111.class);
                    ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.fragment.HomeCalabashTypeListFragment$1$1", "android.view.View", "v", "", "void"), 101);
                }

                ViewOnClickListenerC03111(RecommendDiscoveryM recommendDiscoveryM) {
                    this.drq = recommendDiscoveryM;
                }

                static final void a(ViewOnClickListenerC03111 viewOnClickListenerC03111, View view, org.a.a.a aVar) {
                    com.ximalaya.ting.lite.main.home.viewmodel.c cVar = new com.ximalaya.ting.lite.main.home.viewmodel.c();
                    cVar.recommendDiscoveryM = viewOnClickListenerC03111.drq;
                    HomeCalabashTypeListFragment.this.dpW.a(view, cVar);
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) throws Throwable {
                    org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
                    PluginAgent.aspectOf().onClick(aVarA);
                    com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
                }
            }

            @Override // com.ximalaya.ting.lite.main.base.a.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int e(RecommendDiscoveryM recommendDiscoveryM, int i) {
                return com.ximalaya.ting.android.a.a.h.main_item_home_calabash_type_list_rv_item;
            }
        };
        this.dsK.setNestedScrollingEnabled(false);
        this.dsK.setLayoutManager(new GridLayoutManager(this.mActivity, 4));
        this.dsK.setAdapter(this.dsL);
    }

    private void axg() {
        this.dsI = (RelativeLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_rl_down_info);
        this.dsJ = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_download_xmfull);
        this.dsJ.setOnClickListener(this);
        AutoTraceHelper.a(this.dsJ, "default", "");
        if (com.ximalaya.ting.android.host.util.a.h.eq(this.mActivity)) {
            return;
        }
        this.dsJ.setVisibility(0);
        int iCn = com.ximalaya.ting.android.framework.g.b.cn(this.mActivity);
        int iCq = com.ximalaya.ting.android.framework.g.b.cq(this.mActivity);
        int dimensionPixelOffset = Ja().getDimensionPixelOffset(com.ximalaya.ting.android.a.a.d.host_title_bar_height);
        int iD = (((iCn - iCq) - dimensionPixelOffset) - com.ximalaya.ting.android.framework.g.b.d(this.mActivity, 164.0f)) - com.ximalaya.ting.android.framework.g.b.d(this.mActivity, 14.0f);
        if (iD > 0) {
            this.dsK.setMinimumHeight(iD);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        if (com.ximalaya.ting.android.host.util.a.h.eq(this.mActivity)) {
            this.dsI.setVisibility(8);
        } else {
            this.dsI.setVisibility(0);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_home_calabash_type_list;
    }

    static final void a(HomeCalabashTypeListFragment homeCalabashTypeListFragment, View view, org.a.a.a aVar) {
        if (view.getId() == com.ximalaya.ting.android.a.a.f.main_tv_download_xmfull) {
            homeCalabashTypeListFragment.el(view);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private void el(View view) {
        com.ximalaya.ting.android.host.manager.j.j.VG().VH();
    }
}
