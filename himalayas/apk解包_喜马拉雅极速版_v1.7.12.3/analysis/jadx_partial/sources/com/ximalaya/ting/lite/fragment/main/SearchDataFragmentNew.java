package com.ximalaya.ting.lite.fragment.main;

import android.os.Bundle;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.inputmethod.InputMethodManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.astuetz.PagerSlidingTabStrip;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.view.other.MyViewPager;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.b.r;
import com.ximalaya.ting.lite.b.s;
import com.ximalaya.ting.lite.fragment.base.i;
import com.ximalaya.ting.lite.fragment.base.j;
import com.ximalaya.ting.lite.view.StickyNavLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SearchDataFragmentNew extends BaseFragment2 implements ViewPager.f, View.OnClickListener, j {
    private static final String TAG;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private MyViewPager bHN;
    private String ddG;
    private int ddM;
    private i deI;
    private ViewGroup dff;
    private StickyNavLayout dfg;
    private PagerSlidingTabStrip dfh;
    private com.ximalaya.ting.lite.adapter.c dfi;
    private RelativeLayout dfj;
    private RelativeLayout dfk;
    private TextView dfl;
    private View dfm;
    private ViewStub dfn;
    private ViewGroup dfo;
    private TextView dfp;
    private TextView dfq;
    private TextView dfr;
    private TextView dfs;
    private TextView dft;
    private List<com.ximalaya.ting.lite.model.i> dfu;
    private int mType;

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("SearchDataFragmentNew.java", SearchDataFragmentNew.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.fragment.main.SearchDataFragmentNew", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITH_FUSION_DEX);
    }

    static {
        ajc$preClinit();
        TAG = SearchDataFragmentNew.class.getSimpleName();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return SearchDataFragmentNew.class.getSimpleName();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        if (eY() != null && eY().getWindow() != null) {
            eY().getWindow().setSoftInputMode(35);
        }
        M(getArguments());
        atR();
        atV();
        AutoTraceHelper.a(this, new AutoTraceHelper.IDataProvider() { // from class: com.ximalaya.ting.lite.fragment.main.SearchDataFragmentNew.1
            @Override // com.ximalaya.ting.android.xmtrace.AutoTraceHelper.IDataProvider
            public Object getModule() {
                return null;
            }

            @Override // com.ximalaya.ting.android.xmtrace.AutoTraceHelper.IDataProvider
            public String getModuleType() {
                return null;
            }

            @Override // com.ximalaya.ting.android.xmtrace.AutoTraceHelper.IDataProvider
            public Object getData() {
                return SearchDataFragmentNew.this.ddG;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aut() {
        InputMethodManager inputMethodManager;
        i iVar = this.deI;
        if (iVar != null) {
            iVar.fR(false);
        } else {
            if (this.mActivity == null || (inputMethodManager = (InputMethodManager) this.mActivity.getSystemService("input_method")) == null || !inputMethodManager.isActive()) {
                return;
            }
            inputMethodManager.toggleSoftInput(0, 2);
        }
    }

    private void M(Bundle bundle) {
        if (bundle != null) {
            this.ddG = bundle.getString("kw");
            this.mType = bundle.getInt("type");
            this.ddM = bundle.getInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID, -1);
        }
    }

    private void atR() {
        this.dff = (ViewGroup) findViewById(com.ximalaya.ting.android.c.a.c.search_id_stickynavlayout_topview);
        this.dfg = (StickyNavLayout) findViewById(com.ximalaya.ting.android.c.a.c.search_search_result_sticky_nav);
        this.dfh = (PagerSlidingTabStrip) findViewById(com.ximalaya.ting.android.c.a.c.search_id_stickynavlayout_indicator);
        this.dfh.setTextSize(16);
        PagerSlidingTabStrip pagerSlidingTabStrip = this.dfh;
        i iVar = this.deI;
        pagerSlidingTabStrip.setDisallowInterceptTouchEventView(iVar != null ? iVar.IY() : null);
        this.bHN = (MyViewPager) findViewById(com.ximalaya.ting.android.c.a.c.search_id_stickynavlayout_content);
        this.bHN.setPageTransformer(false, this);
        this.bHN.setOffscreenPageLimit(4);
    }

    private void nx(int i) {
        int i2;
        if (this.dfh != null) {
            if (i <= 4) {
                i2 = 28;
            } else {
                i2 = i == 5 ? 20 : 15;
            }
            this.dfh.setTabPaddingLeftRight(com.ximalaya.ting.android.framework.g.b.d(this.mContext, i2));
        }
    }

    private void atV() {
        this.bHN.a(new ViewPager.e() { // from class: com.ximalaya.ting.lite.fragment.main.SearchDataFragmentNew.2
            @Override // android.support.v4.view.ViewPager.e
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.v4.view.ViewPager.e
            public void onPageScrolled(int i, float f, int i2) {
                if (SearchDataFragmentNew.this.deI != null) {
                    if (i != 0) {
                        SearchDataFragmentNew.this.deI.setSlide(false);
                    } else if (f >= 0.0f) {
                        SearchDataFragmentNew.this.deI.setSlide(true);
                    } else {
                        SearchDataFragmentNew.this.deI.setSlide(false);
                    }
                }
            }

            @Override // android.support.v4.view.ViewPager.e
            public void onPageSelected(int i) {
                SearchDataFragmentNew.this.aut();
                if (l.c(SearchDataFragmentNew.this.dfu) || SearchDataFragmentNew.this.dfu.size() < i) {
                    return;
                }
                if (SearchDataFragmentNew.this.dfg != null) {
                    SearchDataFragmentNew.this.dfg.aBe();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        y(this.ddG, this.ddM);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.c.a.d.search_fra_search_result_new;
    }

    private void y(String str, int i) {
        com.ximalaya.ting.lite.model.c<com.ximalaya.ting.lite.model.i> cVar = new com.ximalaya.ting.lite.model.c<>();
        ArrayList arrayList = new ArrayList();
        com.ximalaya.ting.lite.model.i iVar = new com.ximalaya.ting.lite.model.i("节目", "album");
        com.ximalaya.ting.lite.model.i iVar2 = new com.ximalaya.ting.lite.model.i("声音", "track");
        arrayList.add(iVar);
        arrayList.add(iVar2);
        cVar.setDocs(arrayList);
        a(cVar);
    }

    private void a(com.ximalaya.ting.lite.model.c<com.ximalaya.ting.lite.model.i> cVar) {
        List<com.ximalaya.ting.lite.model.i> listCreateSearchDefaultTypes = (cVar == null || l.c(cVar.getDocs())) ? com.ximalaya.ting.lite.model.i.createSearchDefaultTypes(auB()) : cVar.getDocs();
        this.dfu = listCreateSearchDefaultTypes;
        ArrayList<com.ximalaya.ting.android.framework.adapter.c.a> arrayListAI = aI(listCreateSearchDefaultTypes);
        if (!l.c(arrayListAI)) {
            this.dfi = new com.ximalaya.ting.lite.adapter.c(fa(), arrayListAI);
            this.dfi.a(this);
            this.bHN.setAdapter(this.dfi);
            nx(arrayListAI.size());
            this.dfh.setViewPager(this.bHN);
            AutoTraceHelper.a(this.dfh, arrayListAI, (Object) null, "default");
            a(BaseFragment.a.OK);
            return;
        }
        a(BaseFragment.a.NETWOEKERROR);
    }

    private ArrayList<com.ximalaya.ting.android.framework.adapter.c.a> aI(List<com.ximalaya.ting.lite.model.i> list) {
        if (list == null || l.c(list)) {
            return null;
        }
        ArrayList<com.ximalaya.ting.android.framework.adapter.c.a> arrayList = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            com.ximalaya.ting.lite.model.i iVar = list.get(i);
            Bundle bundle = new Bundle();
            bundle.putAll(getArguments());
            com.ximalaya.ting.android.framework.adapter.c.a aVarA = s.a(iVar, bundle);
            if (aVarA != null) {
                arrayList.add(aVarA);
            }
        }
        return arrayList;
    }

    public void a(i iVar) {
        this.deI = iVar;
    }

    @Override // com.ximalaya.ting.lite.fragment.base.j
    public SlideView auz() {
        if (IY() != null) {
            return IY();
        }
        i iVar = this.deI;
        if (iVar != null) {
            return iVar.IY();
        }
        return null;
    }

    public void m(String str, boolean z) {
        i iVar = this.deI;
        if (iVar != null) {
            iVar.b(str, z, false);
        }
    }

    @Override // com.ximalaya.ting.lite.fragment.base.j
    public void ni(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        w(this.dff);
        r.c(this.dfs, str);
        r.e(this.dft, this.ddG);
        r.c(this.dft, com.ximalaya.ting.android.c.a.c.search_key_search_spell_check, false);
        r.c(this.dft, this.ddG);
        r.c(this.dfq, getString(com.ximalaya.ting.android.c.a.e.search_search_data_head_correction_hint_1));
        r.c(this.dfr, getString(com.ximalaya.ting.android.c.a.e.search_search_data_head_correction_hint_2));
        r.a(8, this.dfj, this.dfp, this.dfk);
        r.a(0, this.dfo, this.dft, this.dfq, this.dfr, this.dfs, this.dff);
    }

    protected boolean auB() {
        return this.ddM != -1;
    }

    @Override // com.ximalaya.ting.lite.fragment.base.j
    public void auA() {
        a(s.nT(this.ddG), this.dff);
    }

    @Override // com.ximalaya.ting.lite.fragment.base.j
    public void a(com.ximalaya.ting.lite.model.b bVar) {
        if (bVar != null) {
            w(this.dff);
            a(bVar, this.dff);
        }
    }

    static final void a(SearchDataFragmentNew searchDataFragmentNew, View view, org.a.a.a aVar) {
        if (q.KC().cV(view)) {
            int id = view.getId();
            Object tag = view.getTag();
            if (id == com.ximalaya.ting.android.c.a.c.search_search_head_delivery_container) {
                com.ximalaya.ting.android.host.model.search.c cVar = (com.ximalaya.ting.android.host.model.search.c) s.cast(tag, com.ximalaya.ting.android.host.model.search.c.class);
                String url = cVar != null ? cVar.getUrl() : null;
                if (TextUtils.isEmpty(url)) {
                    return;
                }
                searchDataFragmentNew.F(NativeHybridFragment.f(url, true));
                return;
            }
            if (id == com.ximalaya.ting.android.c.a.c.search_search_center_word_extra_two) {
                String str = (String) s.cast(tag, String.class);
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                searchDataFragmentNew.m(str, true);
                return;
            }
            if (id == com.ximalaya.ting.android.c.a.c.search_search_center_word_extra_one) {
                String str2 = (String) s.cast(tag, String.class);
                Boolean bool = (Boolean) s.a(view.getTag(com.ximalaya.ting.android.c.a.c.search_key_search_spell_check), (Class<?>) Boolean.class, Boolean.TRUE);
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                searchDataFragmentNew.m(str2, bool.booleanValue());
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private void a(com.ximalaya.ting.lite.model.b bVar, ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        String[] extraWords = bVar != null ? bVar.getExtraWords() : null;
        String centerWord = bVar != null ? bVar.getCenterWord() : null;
        if (extraWords != null && extraWords.length > 0 && !TextUtils.isEmpty(centerWord)) {
            r.c(this.dfs, centerWord);
            String str = extraWords[0];
            if (!TextUtils.isEmpty(str)) {
                r.c(this.dft, str);
                r.a(0, this.dft);
                r.e(this.dft, str);
            } else {
                r.a(8, this.dft);
            }
            if (extraWords.length == 2) {
                String str2 = extraWords[1];
                if (!TextUtils.isEmpty(str2)) {
                    r.c(this.dfp, str2);
                    r.a(0, this.dfp);
                    r.e(this.dfp, str2);
                } else {
                    r.a(8, this.dfp);
                }
            } else {
                r.a(8, this.dfp);
            }
            r.c(this.dfq, getString(com.ximalaya.ting.android.c.a.e.search_search_data_head_center_words_hint_1));
            r.c(this.dfr, getString(com.ximalaya.ting.android.c.a.e.search_search_data_head_center_words_hint_2));
            r.a(8, this.dfj, this.dfk);
            r.a(0, this.dfo, this.dfs, viewGroup);
            return;
        }
        r.a(8, viewGroup);
    }

    private void a(CharSequence charSequence, ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.dfk == null) {
            this.dfk = (RelativeLayout) viewGroup.findViewById(com.ximalaya.ting.android.c.a.c.search_rl_search_head_simple_hint);
            this.dfl = (TextView) viewGroup.findViewById(com.ximalaya.ting.android.c.a.c.search_tv_search_data_head_hint);
            this.dfm = viewGroup.findViewById(com.ximalaya.ting.android.c.a.c.search_v_search_data_head_divider);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            r.c(this.dfl, charSequence);
            r.a(0, viewGroup, this.dfm, this.dfl, this.dfk);
            r.a(8, this.dfj, this.dfo);
            return;
        }
        r.a(8, viewGroup);
    }

    private void w(ViewGroup viewGroup) {
        if (this.dfo != null || viewGroup == null) {
            return;
        }
        if (this.dfn == null) {
            this.dfn = (ViewStub) viewGroup.findViewById(com.ximalaya.ting.android.c.a.c.search_vs_search_head_center_words);
            this.dfo = (ViewGroup) this.dfn.inflate();
        }
        ViewGroup viewGroup2 = this.dfo;
        if (viewGroup2 == null) {
            return;
        }
        this.dfs = (TextView) viewGroup2.findViewById(com.ximalaya.ting.android.c.a.c.search_search_center_word);
        this.dft = (TextView) this.dfo.findViewById(com.ximalaya.ting.android.c.a.c.search_search_center_word_extra_one);
        this.dfq = (TextView) this.dfo.findViewById(com.ximalaya.ting.android.c.a.c.search_tv_center_words_hint_1);
        this.dfr = (TextView) this.dfo.findViewById(com.ximalaya.ting.android.c.a.c.search_tv_center_words_hint_2);
        this.dfp = (TextView) this.dfo.findViewById(com.ximalaya.ting.android.c.a.c.search_search_center_word_extra_two);
        this.dft.setOnClickListener(this);
        this.dfp.setOnClickListener(this);
    }

    @Override // android.support.v4.view.ViewPager.f
    public void h(View view, float f) {
        com.ximalaya.ting.android.xmutil.d.d(IQ(), "position:" + f);
    }
}
