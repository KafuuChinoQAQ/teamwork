package com.ximalaya.ting.lite.fragment.main;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.host.model.search.SearchHotList;
import com.ximalaya.ting.android.host.model.search.SearchHotWord;
import com.ximalaya.ting.android.host.view.layout.FlowLayout;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.b.g;
import com.ximalaya.ting.lite.b.l;
import com.ximalaya.ting.lite.b.o;
import com.ximalaya.ting.lite.b.r;
import com.ximalaya.ting.lite.fragment.SearchRecommendHotWordFragment;
import com.ximalaya.ting.lite.fragment.base.BaseSearchFragment;
import com.ximalaya.ting.lite.fragment.base.i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SearchHistoryHotFragment extends BaseSearchFragment<SearchHotList> implements View.OnClickListener, View.OnLayoutChangeListener, FlowLayout.a, o.a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private View abY;
    private i deI;
    private int deq;
    private boolean dfI;
    private int dfJ;
    private TextView dgc;
    private List<View> dgd;
    private FlowLayout dge;
    private FlowLayout dgf;
    private View dgg;
    private Runnable dgh;
    private List<SearchHotWord> dgi;
    private l dgj;
    private boolean dgk;
    private boolean dgl;
    private boolean dgm;
    private boolean dgn;
    private boolean dgo;
    private g dgp;
    private boolean isNewUser;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("SearchHistoryHotFragment.java", SearchHistoryHotFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.fragment.main.SearchHistoryHotFragment", "android.view.View", "v", "", "void"), 349);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected View IR() {
        return null;
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchFragment, com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nq() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void dc(View view) {
    }

    @Override // com.ximalaya.ting.android.host.view.layout.FlowLayout.a
    public void newLine() {
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
    }

    public static SearchHistoryHotFragment d(int i, boolean z, int i2) {
        SearchHistoryHotFragment searchHistoryHotFragment = new SearchHistoryHotFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID, i);
        bundle.putBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_NEW_USER, z);
        bundle.putInt("type", i2);
        searchHistoryHotFragment.setArguments(bundle);
        searchHistoryHotFragment.setRetainInstance(false);
        return searchHistoryHotFragment;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        auE();
        atR();
    }

    private void atR() {
        this.dfJ = getWindow().getAttributes().softInputMode;
        this.abY = findViewById(com.ximalaya.ting.android.c.a.c.search_id_stickynavlayout_topview);
        this.dge = (FlowLayout) findViewById(com.ximalaya.ting.android.c.a.c.search_history_section_one);
        this.dge.setLine(2);
        this.dgf = (FlowLayout) findViewById(com.ximalaya.ting.android.c.a.c.search_history_section_two);
        this.dgf.setLine(3);
        auR();
        View viewFindViewById = findViewById(com.ximalaya.ting.android.c.a.c.search_clear_history);
        this.dgp = new g(this);
        viewFindViewById.setOnClickListener(this.dgp);
        AutoTraceHelper.d(viewFindViewById, "");
        o.aBo().fX(getContext());
        o.aBo().a(this);
    }

    private void auR() {
        SearchRecommendHotWordFragment searchRecommendHotWordFragmentN = SearchRecommendHotWordFragment.N(getArguments());
        searchRecommendHotWordFragmentN.a(this.deI);
        fa().fK().a(com.ximalaya.ting.android.c.a.c.search_id_stickynavlayout_content, searchRecommendHotWordFragmentN).commitAllowingStateLoss();
    }

    private void auE() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.dfI = arguments.getBoolean("is_choose_type");
            this.deq = arguments.getInt("choose_type");
            this.isNewUser = arguments.getBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_NEW_USER);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        auS();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void auS() {
        if (com.ximalaya.ting.android.host.util.a.l.c(o.aBo().aBp())) {
            r.a(8, this.abY);
            return;
        }
        List<SearchHotWord> listABp = o.aBo().aBp();
        this.dgi = listABp;
        a(this.dge, listABp, 2);
        r.a(0, this.abY);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchFragment
    /* JADX INFO: renamed from: nm, reason: merged with bridge method [inline-methods] */
    public SearchHotList nf(String str) {
        try {
            return new SearchHotList(str);
        } catch (Exception e) {
            com.ximalaya.ting.android.xmutil.d.e(e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchFragment
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BaseFragment.a bA(SearchHotList searchHotList) {
        return BaseFragment.a.OK;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        this.bGy = 38518;
        super.IJ();
        getWindow().setSoftInputMode(19);
        if (this.dgl) {
            n(new Runnable() { // from class: com.ximalaya.ting.lite.fragment.main.SearchHistoryHotFragment.1
                @Override // java.lang.Runnable
                public void run() {
                    SearchHistoryHotFragment.this.auS();
                }
            });
            this.dgl = false;
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getWindow().setSoftInputMode(this.dfJ);
        removeCallbacks(this.dgh);
        o.aBo().a(null);
        auT();
    }

    private void auT() {
        l lVar;
        View view = this.abY;
        if (view == null || (lVar = this.dgj) == null) {
            return;
        }
        view.removeOnLayoutChangeListener(lVar);
    }

    private void a(FlowLayout flowLayout, List<SearchHotWord> list, int i) {
        if (com.ximalaya.ting.android.host.util.a.l.c(list)) {
            return;
        }
        if (this.dgn) {
            auV();
        }
        int iD = com.ximalaya.ting.android.framework.g.b.d(eY(), 10.0f);
        int iD2 = com.ximalaya.ting.android.framework.g.b.d(eY(), 3.0f);
        flowLayout.removeAllViews();
        for (int i2 = 0; i2 < list.size(); i2++) {
            FlowLayout.LayoutParams layoutParams = new FlowLayout.LayoutParams(-2, -2);
            layoutParams.bottomMargin = iD;
            layoutParams.rightMargin = iD;
            layoutParams.topMargin = iD2;
            flowLayout.addView(a(list.get(i2), i, i2), layoutParams);
            AutoTraceHelper.dt(flowLayout);
        }
        if (!this.dgm) {
            flowLayout.setFLowListener(this);
            r.a(8, this.dgf);
        } else {
            flowLayout.setFLowListener(null);
            aJ(list);
        }
        if (this.dgk) {
            flowLayout.setFLowListener(this);
            r.a(0, this.dgf);
        }
    }

    private void aJ(final List<SearchHotWord> list) {
        if (this.dgf == null || this.dge == null || com.ximalaya.ting.android.host.util.a.l.c(list)) {
            return;
        }
        this.dgh = new Runnable() { // from class: com.ximalaya.ting.lite.fragment.main.SearchHistoryHotFragment.2
            @Override // java.lang.Runnable
            public void run() {
                int valideViewNum;
                if (SearchHistoryHotFragment.this.IX() && (valideViewNum = SearchHistoryHotFragment.this.dge.getValideViewNum()) < list.size()) {
                    if (SearchHistoryHotFragment.this.dgm || SearchHistoryHotFragment.this.dgk) {
                        SearchHistoryHotFragment.this.dgf.setVisibility(0);
                    } else {
                        SearchHistoryHotFragment.this.dgf.setVisibility(8);
                    }
                    List list2 = list;
                    List listSubList = list2.subList(valideViewNum, list2.size());
                    SearchHistoryHotFragment searchHistoryHotFragment = SearchHistoryHotFragment.this;
                    searchHistoryHotFragment.b(searchHistoryHotFragment.dgf, (List<SearchHotWord>) listSubList, 2);
                }
            }
        };
        this.dgf.post(this.dgh);
    }

    private void auU() {
        if (this.dgc == null) {
            if (this.mActivity != null) {
                this.dgc = new TextView(this.mActivity);
            } else {
                this.dgc = new TextView(this.mContext);
            }
            this.dgc.setText("箭");
            this.dgc.setTextSize(13.0f);
            this.dgc.setEllipsize(TextUtils.TruncateAt.END);
            this.dgc.setSingleLine();
            this.dgc.setBackgroundResource(com.ximalaya.ting.android.c.a.b.host_ic_search_more_history_arrow);
            this.dgc.setTextColor(Ja().getColor(com.ximalaya.ting.android.c.a.C0185a.search_transparent));
            this.dgc.setOnClickListener(this.dgp);
        }
    }

    private void auV() {
        if (this.dgj == null) {
            this.dgj = new l(this);
        }
        View view = this.abY;
        if (view != null) {
            view.addOnLayoutChangeListener(this.dgj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(FlowLayout flowLayout, List<SearchHotWord> list, int i) {
        if (com.ximalaya.ting.android.host.util.a.l.c(list)) {
            return;
        }
        flowLayout.removeAllViews();
        int iD = com.ximalaya.ting.android.framework.g.b.d(eY(), 10.0f);
        int iD2 = com.ximalaya.ting.android.framework.g.b.d(eY(), 3.0f);
        for (int i2 = 0; i2 < list.size(); i2++) {
            FlowLayout.LayoutParams layoutParams = new FlowLayout.LayoutParams(-2, -2);
            layoutParams.bottomMargin = iD;
            layoutParams.rightMargin = iD;
            layoutParams.topMargin = iD2;
            flowLayout.addView(a(list.get(i2), i, i2), layoutParams);
            AutoTraceHelper.dt(flowLayout);
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.c.a.d.search_fra_search_history_hot;
    }

    private View a(SearchHotWord searchHotWord, int i, int i2) {
        TextView textView;
        if (this.mActivity != null) {
            textView = new TextView(this.mActivity);
        } else {
            textView = new TextView(this.mContext);
        }
        textView.setText(searchHotWord.getSearchWord());
        textView.setTextSize(13.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        textView.setBackgroundResource(com.ximalaya.ting.android.c.a.b.search_shape_search_history_item);
        textView.setTextColor(Ja().getColorStateList(com.ximalaya.ting.android.c.a.C0185a.search_text_light_color_selector));
        textView.setTag(com.ximalaya.ting.android.c.a.c.search_search_item_position_tag, Integer.valueOf(i2));
        textView.setTag(com.ximalaya.ting.android.c.a.c.search_search_item_info_tag, searchHotWord);
        textView.setTag(com.ximalaya.ting.android.c.a.c.search_search_item_extra_info, Integer.valueOf(i));
        textView.setOnClickListener(this.dgp);
        AutoTraceHelper.a((View) textView, "default", new AutoTraceHelper.DataWrap(i2, searchHotWord));
        return textView;
    }

    static final void a(SearchHistoryHotFragment searchHistoryHotFragment, View view, org.a.a.a aVar) {
        if (q.KC().cV(view)) {
            int i = 0;
            if (view.getId() == com.ximalaya.ting.android.c.a.c.search_clear_history) {
                new com.ximalaya.ting.android.host.xdcs.a.b().setSrcPage("searchDefault").setSrcModule("history").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId("delete").statIting("lite-event", "searchPageClick");
                o.aBo().fZ(searchHistoryHotFragment.eY());
                searchHistoryHotFragment.abY.setVisibility(8);
                searchHistoryHotFragment.dgm = false;
                searchHistoryHotFragment.dgk = false;
                return;
            }
            if (view == searchHistoryHotFragment.dgc) {
                new com.ximalaya.ting.android.host.xdcs.a.b("searchDefault", com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setSrcModule("history").setItemId("展开").statIting("lite-event", "searchPageClick");
                searchHistoryHotFragment.dgm = true;
                FlowLayout flowLayout = searchHistoryHotFragment.dge;
                if (flowLayout != null) {
                    int iIndexOfChild = flowLayout.indexOfChild(searchHistoryHotFragment.dgc);
                    if (iIndexOfChild > -1) {
                        r.a(8, searchHistoryHotFragment.dgc);
                        List<FlowLayout.b> currentLines = searchHistoryHotFragment.dge.getCurrentLines();
                        int line = searchHistoryHotFragment.dge.getLine();
                        if (!com.ximalaya.ting.android.host.util.a.l.c(currentLines) && currentLines.size() == line) {
                            if (!com.ximalaya.ting.android.host.util.a.l.c(searchHistoryHotFragment.dgd)) {
                                while (i < searchHistoryHotFragment.dgd.size()) {
                                    searchHistoryHotFragment.dge.addView(searchHistoryHotFragment.dgd.get(i), iIndexOfChild);
                                    iIndexOfChild++;
                                    i++;
                                }
                                searchHistoryHotFragment.dgd.clear();
                            }
                            searchHistoryHotFragment.dge.requestLayout();
                        }
                        searchHistoryHotFragment.dge.setFLowListener(null);
                        searchHistoryHotFragment.aJ(searchHistoryHotFragment.dgi);
                        return;
                    }
                    FlowLayout flowLayout2 = searchHistoryHotFragment.dgf;
                    if (flowLayout2 == null || flowLayout2.indexOfChild(searchHistoryHotFragment.dgc) <= -1) {
                        return;
                    }
                    r.a(8, searchHistoryHotFragment.dgc);
                    List<FlowLayout.b> currentLines2 = searchHistoryHotFragment.dge.getCurrentLines();
                    int line2 = searchHistoryHotFragment.dge.getLine();
                    if (!com.ximalaya.ting.android.host.util.a.l.c(currentLines2) && currentLines2.size() == line2) {
                        if (!com.ximalaya.ting.android.host.util.a.l.c(searchHistoryHotFragment.dgd)) {
                            while (i < searchHistoryHotFragment.dgd.size()) {
                                searchHistoryHotFragment.dge.addView(searchHistoryHotFragment.dgd.get(i));
                                i++;
                            }
                            searchHistoryHotFragment.dgd.clear();
                        }
                        searchHistoryHotFragment.dge.requestLayout();
                    }
                    searchHistoryHotFragment.dge.setFLowListener(null);
                    searchHistoryHotFragment.aJ(searchHistoryHotFragment.dgi);
                    return;
                }
                return;
            }
            SearchHotWord searchHotWord = (SearchHotWord) r.cast(view.getTag(com.ximalaya.ting.android.c.a.c.search_search_item_info_tag), SearchHotWord.class);
            Integer num = (Integer) r.cast(view.getTag(com.ximalaya.ting.android.c.a.c.search_search_item_position_tag), Integer.class);
            Integer num2 = (Integer) r.cast(view.getTag(com.ximalaya.ting.android.c.a.c.search_search_item_extra_info), Integer.class);
            if (searchHotWord == null || num == null || num2 == null) {
                return;
            }
            com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmContent("history", "search", searchHotWord.getSearchWord());
            i iVar = searchHistoryHotFragment.deI;
            if (iVar != null) {
                iVar.a(view, searchHotWord, num2.intValue(), 1, num.intValue());
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    public void a(i iVar) {
        this.deI = iVar;
    }

    public void fT(boolean z) {
        this.dgn = z;
        this.dgo = z;
    }

    @Override // com.ximalaya.ting.android.host.view.layout.FlowLayout.a
    public void a(int i, View view, FlowLayout.b bVar) {
        FlowLayout flowLayout = this.dge;
        if (flowLayout != null) {
            if (this.dgm) {
                flowLayout.setFLowListener(null);
                return;
            }
            if (flowLayout.indexOfChild(this.dgc) > -1) {
                return;
            }
            if (this.dgc == null) {
                auU();
                this.dgc.measure(0, 0);
            }
            List<View> listAhH = bVar.ahH();
            if (com.ximalaya.ting.android.host.util.a.l.c(listAhH) || listAhH.contains(this.dgc)) {
                return;
            }
            r.eA(this.dgc);
            r.a(0, this.dgc);
            r.a(8, this.dgf);
            if (bVar.dq(this.dgc)) {
                FlowLayout.LayoutConfiguration layoutConfigurationAhB = bVar.ahB();
                FlowLayout.LayoutParams layoutParams = new FlowLayout.LayoutParams(-2, -2);
                int iD = com.ximalaya.ting.android.framework.g.b.d(eY(), 3.0f);
                layoutParams.bottomMargin = iD * 3;
                layoutParams.leftMargin = iD;
                layoutParams.topMargin = iD * 2;
                int iAhC = (bVar.ahC() - layoutParams.leftMargin) - this.dgc.getMeasuredWidth();
                if (iAhC <= 0) {
                    iAhC = 0;
                }
                layoutParams.rightMargin = iAhC;
                this.dgc.setLayoutParams(layoutParams);
                layoutParams.g(layoutConfigurationAhB.getOrientation(), this.dgc);
                this.dge.addView(this.dgc, i);
                return;
            }
            if (this.dgd == null) {
                this.dgd = new ArrayList();
            }
            a(i - 1, this.dge, this.dgc, this.dgd, bVar);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void Nv() {
        super.Nv();
        if (this.dgg == null) {
            ViewStub viewStub = (ViewStub) findViewById(com.ximalaya.ting.android.c.a.c.search_vs_no_network);
            if (viewStub != null) {
                viewStub.inflate();
            }
            this.dgg = findViewById(com.ximalaya.ting.android.c.a.c.search_id_search_network_error);
            View view = this.dgg;
            if (view != null) {
                view.setOnClickListener(new AnonymousClass3());
            }
        }
        r.a(0, this.dgg);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.fragment.main.SearchHistoryHotFragment$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("SearchHistoryHotFragment.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.fragment.main.SearchHistoryHotFragment$3", "android.view.View", "v", "", "void"), 533);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            r.a(8, SearchHistoryHotFragment.this.dgg);
            SearchHistoryHotFragment.this.loadData();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void a(int i, FlowLayout flowLayout, View view, List<View> list, FlowLayout.b bVar) {
        if (bVar.ahH().size() <= 1) {
            this.dgf.removeAllViews();
            this.dgf.addView(view, 0);
            r.a(0, this.dgf);
            this.dgk = true;
            return;
        }
        this.dgk = false;
        r.a(8, this.dgf);
        View childAt = flowLayout.getChildAt(i);
        if (childAt != null) {
            r.eA(childAt);
            list.add(childAt);
        }
        bVar.lE(bVar.ahH().size() - 1);
        if (bVar.dq(view)) {
            FlowLayout.LayoutConfiguration layoutConfigurationAhB = bVar.ahB();
            FlowLayout.LayoutParams layoutParams = new FlowLayout.LayoutParams(-2, -2);
            int iD = com.ximalaya.ting.android.framework.g.b.d(eY(), 3.0f);
            layoutParams.bottomMargin = iD * 3;
            layoutParams.leftMargin = iD;
            layoutParams.topMargin = iD * 2;
            int iAhC = (bVar.ahC() - layoutParams.leftMargin) - this.dgc.getMeasuredWidth();
            if (iAhC <= 0) {
                iAhC = 0;
            }
            layoutParams.rightMargin = iAhC;
            this.dgc.setLayoutParams(layoutParams);
            layoutParams.g(layoutConfigurationAhB.getOrientation(), this.dgc);
            flowLayout.addView(view, i);
            return;
        }
        a(i - 1, flowLayout, view, list, bVar);
    }

    @Override // com.ximalaya.ting.lite.b.o.a
    public void auW() {
        this.dgl = true;
    }
}
