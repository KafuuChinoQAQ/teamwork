package com.ximalaya.ting.lite.main.home.fragment;

import android.os.Bundle;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.astuetz.PagerSlidingTabStrip;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.home.view.HomeChooseItemPopupWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class HomeCategoryContentTabFragment extends BaseFragment2 implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private static int dsO;
    private ViewPager Mk;
    private int ddM;
    private PagerSlidingTabStrip dhK;
    private com.ximalaya.ting.android.framework.adapter.c dhL;
    private List<com.ximalaya.ting.android.framework.adapter.c.a> dhO;
    private FrameLayout dsP;
    private View dsQ;
    private int dsR;
    private String dsS;
    private HomeChooseItemPopupWindow dsT;
    private List<com.ximalaya.ting.android.host.data.model.b.d> dsU;
    private int dsm;
    private int dsn;

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeCategoryContentTabFragment.java", HomeCategoryContentTabFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "showAsDropDown", "com.ximalaya.ting.lite.main.home.view.HomeChooseItemPopupWindow", "android.view.View", "anchor", "", "void"), TbsListener.ErrorCode.COPY_EXCEPTION);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.fragment.HomeCategoryContentTabFragment", "android.view.View", "view", "", "void"), TbsListener.ErrorCode.UNZIP_OTHER_ERROR);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment
    public boolean IE() {
        return true;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "HomeFragment";
    }

    static {
        ajc$preClinit();
        dsO = 6;
    }

    public static Bundle cI(int i, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID, i);
        bundle.putInt("keyword_id", i2);
        return bundle;
    }

    public static Bundle P(int i, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID, i);
        bundle.putString("keyword_name", str);
        return bundle;
    }

    public static Bundle nM(int i) {
        return cI(i, -1);
    }

    public HomeCategoryContentTabFragment() {
        super(true, 1, null);
        this.ddM = -1;
        this.dsR = -1;
        this.dsS = "";
        this.dhO = new CopyOnWriteArrayList();
        this.dsU = new CopyOnWriteArrayList();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.ddM = arguments.getInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID, -1);
            this.dsR = arguments.getInt("keyword_id", -1);
            this.dsS = arguments.getString("keyword_name", "-1");
            this.dsm = arguments.getInt("key_metadata_id", -1);
            this.dsn = arguments.getInt("key_metadata_value_id", -1);
        }
        setTitle("");
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.Mk = (ViewPager) findViewById(com.ximalaya.ting.android.a.a.f.main_view_page_content);
        this.dhK = (PagerSlidingTabStrip) findViewById(com.ximalaya.ting.android.a.a.f.main_tabs);
        if (this.dhK.getParent() instanceof ViewGroup) {
            PagerSlidingTabStrip pagerSlidingTabStrip = this.dhK;
            pagerSlidingTabStrip.setDisallowInterceptTouchEventView((ViewGroup) pagerSlidingTabStrip.getParent());
        }
        this.dsP = (FrameLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_fl_filter_container);
        this.dsQ = findViewById(com.ximalaya.ting.android.a.a.f.main_pop_drop_down);
        axh();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        HashMap map = new HashMap();
        map.put("categoryId", this.ddM + "");
        map.put("channel", com.ximalaya.ting.android.host.util.a.c.getChannelInApk(eY()));
        map.put("device", "android");
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(eY()));
        map.put("contentType", "album");
        map.put("gender", "9");
        map.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(eY()));
        a(BaseFragment.a.LOADING);
        com.ximalaya.ting.lite.main.d.a.l(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.data.model.b.c>() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryContentTabFragment.1
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final com.ximalaya.ting.android.host.data.model.b.c cVar) {
                HomeCategoryContentTabFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryContentTabFragment.1.1
                    @Override // com.ximalaya.ting.android.framework.a.a
                    public void onReady() {
                        if (HomeCategoryContentTabFragment.this.IX()) {
                            if (cVar == null) {
                                HomeCategoryContentTabFragment.this.dsP.setVisibility(4);
                                HomeCategoryContentTabFragment.this.a(BaseFragment.a.NETWOEKERROR);
                            } else {
                                HomeCategoryContentTabFragment.this.setTitle(cVar.getTitle());
                                HomeCategoryContentTabFragment.this.a(cVar);
                                HomeCategoryContentTabFragment.this.a(BaseFragment.a.OK);
                            }
                        }
                    }
                });
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                if (HomeCategoryContentTabFragment.this.IX()) {
                    HomeCategoryContentTabFragment.this.dsP.setVisibility(4);
                    HomeCategoryContentTabFragment.this.a(BaseFragment.a.NETWOEKERROR);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ximalaya.ting.android.host.data.model.b.c cVar) {
        if (!IX() || cVar == null) {
            return;
        }
        aP(cVar.getTags());
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_lite_home_category_content_tab;
    }

    static final void a(HomeCategoryContentTabFragment homeCategoryContentTabFragment, View view, org.a.a.a aVar) {
        HomeChooseItemPopupWindow homeChooseItemPopupWindow;
        ViewPager viewPager;
        if (!com.ximalaya.ting.android.framework.g.q.KC().cV(view) || view.getId() != com.ximalaya.ting.android.a.a.f.main_fl_filter_container || (homeChooseItemPopupWindow = homeCategoryContentTabFragment.dsT) == null || homeCategoryContentTabFragment.dsQ == null || (viewPager = homeCategoryContentTabFragment.Mk) == null) {
            return;
        }
        homeChooseItemPopupWindow.nO(viewPager.getCurrentItem());
        HomeChooseItemPopupWindow homeChooseItemPopupWindow2 = homeCategoryContentTabFragment.dsT;
        View view2 = homeCategoryContentTabFragment.dsQ;
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, homeCategoryContentTabFragment, homeChooseItemPopupWindow2, view2);
        try {
            homeChooseItemPopupWindow2.showAsDropDown(view2);
        } finally {
            PluginAgent.aspectOf().afterShowAsDrop1Args(aVarA);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new g(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private void axh() {
        this.dsP.setOnClickListener(this);
        AutoTraceHelper.a(this.dsP, "default", "");
        this.dhK.setOnPageChangeListener(new ViewPager.e() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryContentTabFragment.2
            @Override // android.support.v4.view.ViewPager.e
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.v4.view.ViewPager.e
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.v4.view.ViewPager.e
            public void onPageSelected(int i) {
                if (HomeCategoryContentTabFragment.this.dsT != null) {
                    HomeCategoryContentTabFragment.this.dsT.nO(i);
                }
            }
        });
    }

    private void aP(List<com.ximalaya.ting.android.host.data.model.b.d> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.dhO.clear();
        this.dsU.clear();
        int keywordId = 0;
        this.dsP.setVisibility(0);
        com.ximalaya.ting.android.host.data.model.b.d dVar = new com.ximalaya.ting.android.host.data.model.b.d();
        dVar.setKeywordName("全部");
        dVar.setCategoryId(this.ddM);
        dVar.setKeywordId(-2);
        this.dsU.add(dVar);
        this.dhO.add(new com.ximalaya.ting.android.framework.adapter.c.a(CategoryMetadataFragment.class, dVar.getKeywordName(), CategoryMetadataFragment.A(dVar.getCategoryId(), this.dsm, this.dsn)));
        int size = this.dsU.size();
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            com.ximalaya.ting.android.host.data.model.b.d dVar2 = list.get(i2);
            if (dVar2 != null) {
                com.ximalaya.ting.android.framework.adapter.c.a aVar = new com.ximalaya.ting.android.framework.adapter.c.a(KeywordMetadataFragment.class, dVar2.getKeywordName(), KeywordMetadataFragment.cK(dVar2.getKeywordId(), dVar2.getCategoryId()));
                this.dsU.add(dVar2);
                this.dhO.add(aVar);
                if (dVar2.getKeywordId() == this.dsR) {
                    i = i2 + size;
                } else if (!TextUtils.isEmpty(this.dsS) && this.dsS.equals(dVar2.getKeywordName())) {
                    i = i2 + size;
                }
            }
        }
        this.dhL = new com.ximalaya.ting.android.framework.adapter.c(fa(), this.dhO);
        this.Mk.setAdapter(this.dhL);
        this.Mk.setOffscreenPageLimit(1);
        this.Mk.setCurrentItem(i);
        this.dhK.setViewPager(this.Mk);
        if (i == 0) {
            cO(true);
        } else {
            cO(false);
        }
        this.Mk.a(new ViewPager.e() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryContentTabFragment.3
            @Override // android.support.v4.view.ViewPager.e
            public void onPageScrollStateChanged(int i3) {
            }

            @Override // android.support.v4.view.ViewPager.e
            public void onPageScrolled(int i3, float f, int i4) {
            }

            @Override // android.support.v4.view.ViewPager.e
            public void onPageSelected(int i3) {
                int offscreenPageLimit = HomeCategoryContentTabFragment.this.Mk.getOffscreenPageLimit();
                if (offscreenPageLimit != HomeCategoryContentTabFragment.dsO) {
                    com.ximalaya.ting.android.xmutil.d.d("HomeFragment", "当前缓存===" + offscreenPageLimit);
                    com.ximalaya.ting.android.xmutil.d.d("HomeFragment", "扩大ViewPage的缓存===");
                    HomeCategoryContentTabFragment.this.Mk.setOffscreenPageLimit(HomeCategoryContentTabFragment.dsO);
                }
                if (i3 == 0) {
                    HomeCategoryContentTabFragment.this.cO(true);
                } else {
                    HomeCategoryContentTabFragment.this.cO(false);
                }
            }
        });
        if (this.dsU.size() > this.Mk.getCurrentItem() && this.dsU.get(this.Mk.getCurrentItem()) != null) {
            keywordId = this.dsU.get(this.Mk.getCurrentItem()).getKeywordId();
        }
        this.dsT = new HomeChooseItemPopupWindow(eY(), this.dsU, keywordId);
        this.dsT.a(new HomeChooseItemPopupWindow.a() { // from class: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryContentTabFragment.4
            @Override // com.ximalaya.ting.lite.main.home.view.HomeChooseItemPopupWindow.a
            public void cJ(int i3, int i4) {
                if (HomeCategoryContentTabFragment.this.Mk != null) {
                    HomeCategoryContentTabFragment.this.Mk.setCurrentItem(i4, false);
                }
            }
        });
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
        fVar.a(aVar, new AnonymousClass5());
        fVar.update();
        View viewJX = fVar.jX(com.ximalaya.ting.android.hybridview.e.a.ACTION);
        if (viewJX != null) {
            viewJX.setVisibility(0);
            viewJX.setPadding(com.ximalaya.ting.android.framework.g.b.d(eY(), 7.0f), 0, com.ximalaya.ting.android.framework.g.b.d(eY(), 5.0f), 0);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.fragment.HomeCategoryContentTabFragment$5, reason: invalid class name */
    class AnonymousClass5 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeCategoryContentTabFragment.java", AnonymousClass5.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.fragment.HomeCategoryContentTabFragment$5", "android.view.View", "v", "", "void"), 368);
        }

        AnonymousClass5() {
        }

        static final void a(AnonymousClass5 anonymousClass5, View view, org.a.a.a aVar) {
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
                BaseFragment baseFragmentA = com.ximalaya.ting.android.host.manager.bundleframework.route.a.j.UX().UY() != null ? com.ximalaya.ting.android.host.manager.bundleframework.route.a.j.UX().UY().a(1, HomeCategoryContentTabFragment.this.ddM, null) : null;
                if (baseFragmentA != null) {
                    HomeCategoryContentTabFragment.this.F(baseFragmentA);
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new f(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void onRefresh() {
        com.ximalaya.ting.android.xmutil.d.d("HomeCategoryContentTabFragment", "home触发刷新");
    }
}
