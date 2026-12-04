package com.ximalaya.ting.lite.fragment.base;

import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.TbsLog;
import com.xiaomi.account.openauth.XiaomiOAuthConstants;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.n;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.b.r;
import com.ximalaya.ting.lite.b.s;
import com.ximalaya.ting.lite.view.SearchRecyclerView;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseFilterDataSubTabFragment extends BaseSearchSubFragment<com.ximalaya.ting.lite.model.h> implements AbsListView.OnScrollListener, AdapterView.OnItemClickListener, com.ximalaya.ting.android.framework.view.refreshload.a, h {
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    protected RefreshLoadMoreListView ddU;
    protected ViewGroup ddV;
    protected FrameLayout ddW;
    protected LinearLayout ddX;
    protected TextView ddY;
    protected RadioGroup ddZ;
    protected SearchRecyclerView dea;
    protected RadioGroup deb;
    protected RadioButton[] dec;
    protected RadioButton[] ded;
    protected List<com.ximalaya.ting.android.host.model.search.g> dee;
    protected com.ximalaya.ting.lite.adapter.a def;
    protected ViewStub deg;
    protected View deh;
    protected View dei;
    protected TextView dej;
    protected ImageView dek;
    protected TextView del;
    protected int dem;
    protected String deo;
    protected HolderAdapter<?> der;
    protected CompoundButton.OnCheckedChangeListener des;
    protected CompoundButton.OnCheckedChangeListener det;
    private com.ximalaya.ting.android.host.b.g.a dex;
    protected View dey;
    protected ViewGroup dez;
    protected String scope;
    protected int categoryId = -1;
    protected long den = 0;
    protected int dep = 20;
    private int deq = -1;
    protected String condition = "relation";
    private CharSequence deu = "综合排序";
    private CharSequence dev = "全部";
    private CharSequence dew = "全部";
    protected boolean deA = true;
    protected boolean deB = true;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("BaseFilterDataSubTabFragment.java", BaseFilterDataSubTabFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 245);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 955);
        aJs = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment", "android.view.View", "v", "", "void"), TbsLog.TBSLOG_CODE_SDK_INVOKE_ERROR);
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return null;
    }

    protected void a(AdapterView<?> adapterView, View view, int i, Object obj) {
    }

    protected void a(com.ximalaya.ting.lite.model.a aVar, CompoundButton compoundButton) {
    }

    protected abstract String atF();

    protected abstract Class<?> atG();

    protected abstract HolderAdapter<?> atH();

    protected boolean atI() {
        return false;
    }

    protected boolean atJ() {
        return false;
    }

    protected boolean atM() {
        return false;
    }

    protected boolean atN() {
        return false;
    }

    public boolean atO() {
        return false;
    }

    public boolean atP() {
        return true;
    }

    protected Map<String, String> aun() {
        return null;
    }

    protected int auq() {
        return -1;
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchSubFragment
    protected void aur() {
    }

    protected String nv(int i) {
        return null;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void onRefresh() {
        if (this.deF) {
            return;
        }
        this.deF = true;
        this.deE = 1;
        r.e(this.ddU);
        aug();
    }

    @Override // com.ximalaya.ting.android.framework.view.refreshload.a
    public void onMore() {
        if (!this.hasMore || this.deG) {
            return;
        }
        this.deG = true;
        this.deE = this.deD + 1;
        aue();
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchSubFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        super.B(bundle);
        R(getArguments());
        atR();
        atV();
    }

    protected void R(Bundle bundle) {
        if (bundle != null) {
            this.deo = bundle.getString("core", atF());
            this.keyword = bundle.getString("kw");
            this.deK = bundle.getInt("type");
            this.scope = bundle.getString(XiaomiOAuthConstants.EXTRA_SCOPE_2);
            this.deN = bundle.getString(com.ximalaya.ting.android.host.xdcs.a.b.INPUT, null);
            this.deJ = bundle.getBoolean("key_spell_check", true);
            this.den = bundle.getLong(Oauth2AccessToken.KEY_UID, 0L);
            this.categoryId = bundle.getInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID, -1);
            this.deq = bundle.getInt("choose_type", -1);
            this.deP = bundle.getInt("pageId");
            this.deO = bundle.getInt("position");
            this.deQ = bundle.getInt(com.ximalaya.ting.android.host.xdcs.a.b.DISPLAY_TYPE);
        } else {
            this.deo = atF();
        }
        this.dem = auq();
    }

    protected void atR() {
        atZ();
        aua();
        atY();
    }

    private void atY() {
        this.der = atH();
        RefreshLoadMoreListView refreshLoadMoreListView = this.ddU;
        if (refreshLoadMoreListView != null) {
            refreshLoadMoreListView.setAdapter(this.der);
        }
    }

    protected void atZ() {
        this.ddU = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.c.a.c.search_id_stickynavlayout_innerscrollview);
        this.ddU.setHasMoreOnly(false);
        this.ddU.setMode(PullToRefreshBase.Mode.DISABLED);
    }

    protected void aua() {
        this.ddV = (FrameLayout) findViewById(com.ximalaya.ting.android.c.a.c.search_fl_filter_container);
        this.ddY = (TextView) findViewById(com.ximalaya.ting.android.c.a.c.search_tv_filter_title_hint);
        if (atP()) {
            aub();
        }
    }

    protected void atV() {
        RefreshLoadMoreListView refreshLoadMoreListView = this.ddU;
        if (refreshLoadMoreListView != null) {
            refreshLoadMoreListView.setOnRefreshLoadMoreListener(this);
            this.ddU.setOnScrollListener(this);
            this.ddU.setOnItemClickListener(this);
        }
        TextView textView = this.ddY;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        this.dex = new AnonymousClass1();
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment$1, reason: invalid class name */
    class AnonymousClass1 implements com.ximalaya.ting.android.host.b.g.a {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BaseFilterDataSubTabFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment$1", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.RENAME_EXCEPTION);
        }

        AnonymousClass1() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (BaseFilterDataSubTabFragment.this.ddU == null) {
                return;
            }
            r.e((ListView) BaseFilterDataSubTabFragment.this.ddU.getRefreshableView());
        }

        @Override // com.ximalaya.ting.android.host.b.g.a
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            boolean z = this instanceof View.OnClickListener;
            if (z) {
                PluginAgent.aspectOf().onClick(aVarA);
            }
            if (z) {
                com.ximalaya.a.f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        auo();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void aub() {
        aud();
        RefreshLoadMoreListView refreshLoadMoreListView = this.ddU;
        ListView listView = refreshLoadMoreListView != null ? (ListView) refreshLoadMoreListView.getRefreshableView() : null;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        int i = com.ximalaya.ting.android.c.a.d.search_search_view_filter_new;
        this.ddX = (LinearLayout) ((View) com.ximalaya.a.c.Hm().a(new b(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), listView, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i), listView, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING)));
        LinearLayout linearLayout = this.ddX;
        if (linearLayout == null) {
            return;
        }
        AutoTraceHelper.d(linearLayout, "");
        this.ddW = new FrameLayout(this.ddX.getContext());
        this.ddZ = (RadioGroup) this.ddX.findViewById(com.ximalaya.ting.android.c.a.c.search_sort_group_1);
        this.dec = a(this.ddZ);
        this.dey = this.ddX.findViewById(com.ximalaya.ting.android.c.a.c.search_filter_divider_line);
        a(atQ(), this.dec, this.det);
        r.a(8, this.ddZ);
        AutoTraceHelper.dt(this.ddZ);
        this.dea = (SearchRecyclerView) this.ddX.findViewById(com.ximalaya.ting.android.c.a.c.search_sort_group_2);
        if (atN()) {
            this.dea.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
            this.dee = new ArrayList();
            this.def = new com.ximalaya.ting.lite.adapter.a(this.dee, this, getContext());
            this.dea.setDisallowInterceptTouchEventView(this.dez);
            this.dea.setAdapter(this.def);
        }
        AutoTraceHelper.dt(this.dea);
        this.deb = (RadioGroup) this.ddX.findViewById(com.ximalaya.ting.android.c.a.c.search_sort_group_3);
        if (atI()) {
            this.ded = a(this.deb);
            a(aum(), this.ded, this.des);
        } else {
            r.a(8, this.deb);
        }
        AutoTraceHelper.dt(this.deb);
        RefreshLoadMoreListView refreshLoadMoreListView2 = this.ddU;
        if (refreshLoadMoreListView2 != null) {
            ListView listView2 = (ListView) refreshLoadMoreListView2.getRefreshableView();
            r.eA(this.ddX);
            this.ddW.addView(this.ddX, new FrameLayout.LayoutParams(-1, -2));
            this.ddW.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
            listView2.addHeaderView(this.ddW);
        }
        r.a(this, this.ddX);
    }

    static final View a(BaseFilterDataSubTabFragment baseFilterDataSubTabFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    protected void auc() {
        if (this.deh != null) {
            return;
        }
        if (this.deg == null) {
            this.deg = (ViewStub) findViewById(com.ximalaya.ting.android.c.a.c.search_vs_search_head_no_content);
            ViewStub viewStub = this.deg;
            if (viewStub != null) {
                this.deh = viewStub.inflate();
            }
        }
        View view = this.deh;
        if (view == null) {
            return;
        }
        this.dej = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_tv_search_head_recommend_title);
        this.dei = this.deh.findViewById(com.ximalaya.ting.android.c.a.c.search_v_search_head_no_content_line);
        this.dek = (ImageView) this.deh.findViewById(com.ximalaya.ting.android.c.a.c.search_iv_search_head_no_content_image);
        this.del = (TextView) this.deh.findViewById(com.ximalaya.ting.android.c.a.c.search_tv_search_head_no_content_title);
    }

    protected void aud() {
        this.det = new CompoundButton.OnCheckedChangeListener() { // from class: com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment.2
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("BaseFilterDataSubTabFragment.java", AnonymousClass2.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onCheckedChanged", "com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment$2", "android.widget.CompoundButton:boolean", "buttonView:isChecked", "", "void"), TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE);
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                PluginAgent.aspectOf().onCheckedChanged(org.a.b.b.b.a(ajc$tjp_0, this, this, compoundButton, org.a.b.a.b.gJ(z)));
                if (!z || compoundButton == null) {
                    return;
                }
                BaseFilterDataSubTabFragment.this.deu = compoundButton.getText();
                BaseFilterDataSubTabFragment.this.b((com.ximalaya.ting.lite.model.a) compoundButton.getTag(), compoundButton);
            }
        };
        this.des = new CompoundButton.OnCheckedChangeListener() { // from class: com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment.3
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("BaseFilterDataSubTabFragment.java", AnonymousClass3.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onCheckedChanged", "com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment$3", "android.widget.CompoundButton:boolean", "buttonView:isChecked", "", "void"), 316);
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                PluginAgent.aspectOf().onCheckedChanged(org.a.b.b.b.a(ajc$tjp_0, this, this, compoundButton, org.a.b.a.b.gJ(z)));
                if (!z || compoundButton == null) {
                    return;
                }
                BaseFilterDataSubTabFragment.this.dew = compoundButton.getText();
                BaseFilterDataSubTabFragment.this.a((com.ximalaya.ting.lite.model.a) compoundButton.getTag(), compoundButton);
            }
        };
    }

    protected void a(com.ximalaya.ting.lite.model.a[] aVarArr, RadioButton[] radioButtonArr, CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        if (radioButtonArr == null || radioButtonArr.length == 0 || aVarArr == null || aVarArr.length == 0) {
            return;
        }
        int i = 0;
        while (i < aVarArr.length) {
            String strA = a(aVarArr, i);
            if ((TextUtils.isEmpty(strA) || i >= radioButtonArr.length || radioButtonArr[i] == null) ? false : true) {
                radioButtonArr[i].setText(strA);
                radioButtonArr[i].setTag(aVarArr[i]);
                if (i == 0) {
                    radioButtonArr[i].setChecked(true);
                }
                radioButtonArr[i].setOnCheckedChangeListener(onCheckedChangeListener);
                radioButtonArr[i].setVisibility(0);
                AutoTraceHelper.d(radioButtonArr[i], strA);
            }
            i++;
        }
    }

    protected String a(com.ximalaya.ting.lite.model.a[] aVarArr, int i) {
        return (aVarArr.length <= i || aVarArr[i] == null) ? "" : aVarArr[i].getItemName();
    }

    protected RadioButton[] a(RadioGroup radioGroup) {
        if (radioGroup == null || radioGroup.getChildCount() == 0) {
            return null;
        }
        RadioButton[] radioButtonArr = new RadioButton[radioGroup.getChildCount()];
        for (int i = 0; i < radioGroup.getChildCount(); i++) {
            radioButtonArr[i] = (RadioButton) radioGroup.getChildAt(i);
        }
        return radioButtonArr;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.c.a.d.search_fra_search_sub_page;
    }

    protected void aue() {
        auf();
        q(aaQ(), auh());
    }

    protected String aaQ() {
        return com.ximalaya.ting.android.host.util.b.e.aad().aaQ();
    }

    protected void auf() {
        r.a(8, this.deh);
    }

    protected void aug() {
        a(BaseFragment.a.LOADING);
        aue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        aug();
    }

    public Map<String, String> auh() {
        HashMap map = new HashMap();
        try {
            map.put("kw", URLEncoder.encode(this.keyword, "utf-8"));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        map.put("page", String.valueOf(this.deE));
        map.put("spellchecker", this.deJ + "");
        map.put("core", this.deo);
        map.put("device", "android");
        if (this.deS && atJ()) {
            map.put("recall", "normalWithGroup");
        }
        String strNv = nv(this.dem);
        if (!TextUtils.isEmpty(strNv)) {
            map.put("fq", strNv);
        }
        if (atM()) {
            if (TextUtils.isEmpty(this.dew) || "全部".equals(this.dew.toString())) {
                map.put("vipShow", n.cmp);
            } else if ("VIP".equals(this.dew.toString())) {
                map.put("vipShow", n.cmo);
            } else if ("免费".equals(this.dew.toString())) {
                map.put("vipShow", n.cmn);
            }
        }
        if (!TextUtils.isEmpty(this.condition)) {
            map.put("condition", this.condition);
        }
        int i = this.dep;
        if (i > 0) {
            map.put("rows", String.valueOf(i));
        }
        Map<String, String> mapAun = aun();
        if (mapAun != null) {
            map.putAll(mapAun);
        }
        return map;
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchFragment
    protected BaseFragment.a M(int i, String str) {
        com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.c.a.e.host_network_error);
        if (this.deG) {
            this.deG = false;
            this.deF = false;
            RefreshLoadMoreListView refreshLoadMoreListView = this.ddU;
            if (refreshLoadMoreListView != null) {
                refreshLoadMoreListView.dg(this.hasMore);
            }
            return BaseFragment.a.OK;
        }
        RefreshLoadMoreListView refreshLoadMoreListView2 = this.ddU;
        if (refreshLoadMoreListView2 != null) {
            refreshLoadMoreListView2.dg(false);
        }
        HolderAdapter<?> holderAdapter = this.der;
        if (holderAdapter != null) {
            holderAdapter.clear();
        }
        return super.M(i, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchFragment
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BaseFragment.a bA(com.ximalaya.ting.lite.model.h hVar) {
        com.ximalaya.ting.lite.model.f searchResponse;
        if (hVar == null || (searchResponse = hVar.getSearchResponse()) == null || l.c(searchResponse.getList())) {
            return this.deG ? BaseFragment.a.OK : atL();
        }
        b(hVar);
        a(searchResponse);
        return BaseFragment.a.OK;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void a(com.ximalaya.ting.lite.model.f fVar) {
        e(fVar);
        d(fVar);
        c(fVar);
        b(fVar);
        a((com.ximalaya.ting.lite.model.h) this.data, fVar);
        n(new Runnable() { // from class: com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment.4
            @Override // java.lang.Runnable
            public void run() {
                BaseFilterDataSubTabFragment.this.aur();
            }
        });
    }

    protected void a(com.ximalaya.ting.lite.model.h hVar, com.ximalaya.ting.lite.model.f fVar) {
        if (fVar == null || l.c(fVar.getList()) || this.ddU == null || this.der == null) {
            return;
        }
        List<?> list = fVar.getList();
        if (this.deF) {
            this.der.clear();
        }
        this.der.J(list);
        r.a(0, this.ddU);
    }

    protected void b(com.ximalaya.ting.lite.model.f fVar) {
        this.hasMore = (fVar == null || this.deE >= fVar.getTotalPage() || l.c(fVar.getList())) ? false : true;
        fN(this.hasMore);
    }

    protected void fN(boolean z) {
        this.ddU.dg(z);
        if (!this.deA || z || this.deE <= 1) {
            return;
        }
        this.ddU.setFootViewText("已经到底了～");
    }

    protected void c(com.ximalaya.ting.lite.model.f fVar) {
        if (fVar == null) {
            return;
        }
        if ((!aus() || this.deM == null || fVar.getRq() == null) ? false : true) {
            this.deM.a(fVar.getRq());
        }
    }

    protected void d(com.ximalaya.ting.lite.model.f fVar) {
        if (fVar == null) {
            return;
        }
        if (aus() && this.deM != null && fVar.isNoCopyRightForAlbum()) {
            this.deM.auA();
        }
    }

    protected void e(com.ximalaya.ting.lite.model.f fVar) {
        if (fVar == null) {
            return;
        }
        if ((!aus() || TextUtils.isEmpty(fVar.getSq()) || this.deM == null) ? false : true) {
            this.deM.ni(fVar.getSq());
        }
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchFragment
    protected BaseFragment.a atL() {
        if (!this.deS) {
            return atK();
        }
        return super.atL();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nq() {
        jQ(com.ximalaya.ting.android.c.a.b.host_no_search_result);
        return false;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void a(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams, BaseFragment.a aVar) {
        s.a(viewGroup, layoutParams, aVar, 0, r.eB(this.ddX) ? 45 : 90, r.eB(this.ddX) ? 45 : 90);
        super.a(viewGroup, view, layoutParams, aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void dd(View view) {
        CharSequence charSequenceBr;
        if (view instanceof TextView) {
            view.setVisibility(0);
            TextView textView = (TextView) view;
            textView.setTextSize(2, 13.0f);
            textView.setLineSpacing(0.0f, 1.2f);
            int iD = com.ximalaya.ting.android.framework.g.b.d(this.mContext, 40.0f);
            textView.setPadding(iD, 0, iD, 0);
            textView.setGravity(17);
            if (this.data != 0 && TextUtils.equals(((com.ximalaya.ting.lite.model.h) this.data).getReason(), "UnableSearch")) {
                charSequenceBr = s.aBq();
            } else {
                charSequenceBr = s.br(this.keyword, this.deo);
            }
            if (TextUtils.isEmpty(this.keyword)) {
                return;
            }
            textView.setText(charSequenceBr);
        }
    }

    protected BaseFragment.a atK() {
        auj();
        auc();
        aui();
        return BaseFragment.a.OK;
    }

    protected void aui() {
        r.c(this.del, s.br(this.keyword, this.deo));
        r.a(8, this.dej, this.dei);
        r.a(0, this.del, this.dek, this.deh);
    }

    protected void auj() {
        HolderAdapter<?> holderAdapter;
        if (this.ddU != null) {
            if (this.deF && (holderAdapter = this.der) != null) {
                holderAdapter.clear();
                this.der.notifyDataSetChanged();
            }
            this.ddU.dg(false);
        }
    }

    protected void b(com.ximalaya.ting.lite.model.h hVar) {
        if (this.deS) {
            if (!atP()) {
                r.a(8, this.ddX);
                return;
            }
            r.a(0, this.ddZ);
            com.ximalaya.ting.lite.model.d searchGroupResponse = hVar.getSearchGroupResponse();
            List<com.ximalaya.ting.android.host.model.search.g> searchFilterData = hVar.getSearchFilterData();
            if (searchGroupResponse != null && !l.c(searchGroupResponse.getDocs())) {
                aH(searchGroupResponse.getDocs());
            } else {
                aH(searchFilterData);
            }
            auk();
            r.a(atI() ? 0 : 8, this.deb);
            r.a(0, this.dey, this.ddX);
        }
    }

    protected void aH(List<com.ximalaya.ting.android.host.model.search.g> list) {
        if (list == null) {
            r.a(8, this.dea);
            return;
        }
        List<com.ximalaya.ting.android.host.model.search.g> list2 = this.dee;
        if (list2 == null) {
            this.dee = new ArrayList();
        } else {
            list2.clear();
        }
        this.dee.addAll(list);
        com.ximalaya.ting.lite.adapter.a aVar = this.def;
        if (aVar != null) {
            aVar.atE();
            this.def.notifyDataSetChanged();
        }
        r.a(0, this.dea);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchFragment
    /* JADX INFO: renamed from: nh, reason: merged with bridge method [inline-methods] */
    public com.ximalaya.ting.lite.model.h nf(String str) {
        Exception e;
        com.ximalaya.ting.lite.model.h hVar;
        int numFound;
        com.ximalaya.ting.android.host.model.search.g gVar;
        com.ximalaya.ting.android.host.model.search.g selectedSearchCategory = null;
        try {
            JSONObject jSONObject = new JSONObject(str);
            hVar = new com.ximalaya.ting.lite.model.h();
            try {
                if (jSONObject.has("reason")) {
                    hVar.setReason(jSONObject.optString("reason"));
                }
                String str2 = "";
                if (jSONObject.has("responseHeader")) {
                    com.ximalaya.ting.lite.model.g gVar2 = com.ximalaya.ting.lite.model.g.parse(jSONObject.optString("responseHeader"));
                    String str3 = gVar2.getParams().get("sq");
                    hVar.setSearchResponseHeader(gVar2);
                    str2 = str3;
                }
                if (jSONObject.has("sq")) {
                    hVar.setSq(jSONObject.optString("sq"));
                }
                if (jSONObject.has("response")) {
                    com.ximalaya.ting.lite.model.f fVar = com.ximalaya.ting.lite.model.f.parse(jSONObject.optString("response"), atG());
                    if (fVar != null) {
                        fVar.setSq(str2);
                        selectedSearchCategory = fVar.getSelectedSearchCategory();
                        numFound = fVar.getNumFound();
                    } else {
                        numFound = 0;
                    }
                    hVar.setSearchResponse(fVar);
                } else {
                    numFound = 0;
                }
                if (jSONObject.has("groupResponse")) {
                    com.ximalaya.ting.lite.model.d dVar = com.ximalaya.ting.lite.model.d.parse(jSONObject.optString("groupResponse"), selectedSearchCategory, numFound);
                    if (dVar != null) {
                        com.ximalaya.ting.android.host.model.search.g currentSelected = dVar.getCurrentSelected();
                        if (currentSelected != null) {
                            this.dem = currentSelected.getCategoryId();
                            this.dev = currentSelected.getCategoryName();
                        } else if (!l.c(dVar.getDocs()) && (gVar = dVar.getDocs().get(0)) != null) {
                            gVar.setSelected(true);
                            this.dem = gVar.getCategoryId();
                            this.dev = gVar.getCategoryName();
                        }
                    }
                    hVar.setSearchGroupResponse(dVar);
                }
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
            }
        } catch (Exception e3) {
            e = e3;
            hVar = null;
        }
        return hVar;
    }

    protected void K(CharSequence charSequence) {
        r.c(this.ddY, charSequence);
    }

    protected void fO(boolean z) {
        if (r.V(this.ddY, z ? 0 : 8)) {
            return;
        }
        if (z) {
            auk();
        }
        r.a(z ? 0 : 8, this.ddV);
    }

    protected void auk() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.deu);
        if (!TextUtils.isEmpty(this.dev) && !TextUtils.equals(this.dev, "全部")) {
            stringBuffer.append(" · ");
            stringBuffer.append(this.dev);
        }
        K(stringBuffer.toString());
        r.a(0, this.ddY);
    }

    public boolean aul() {
        return this.deq != -1;
    }

    protected void b(com.ximalaya.ting.lite.model.a aVar, CompoundButton compoundButton) {
        aup();
        if (aVar != null) {
            Object param = aVar.getParam();
            if (param != null && (param instanceof String)) {
                this.condition = (String) param;
            }
            onRefresh();
        }
    }

    @Override // com.ximalaya.ting.lite.fragment.base.h
    public void a(int i, com.ximalaya.ting.android.host.model.search.g gVar) {
        if (gVar == null) {
            return;
        }
        aup();
        this.dem = gVar.getCategoryId();
        this.dev = gVar.getCategoryName();
        onRefresh();
    }

    protected com.ximalaya.ting.lite.model.a[] atQ() {
        return new com.ximalaya.ting.lite.model.a[]{new com.ximalaya.ting.lite.model.a("relation", "综合排序"), new com.ximalaya.ting.lite.model.a("play", "播放最多"), new com.ximalaya.ting.lite.model.a("recent", "最近更新")};
    }

    protected com.ximalaya.ting.lite.model.a[] aum() {
        return new com.ximalaya.ting.lite.model.a[]{new com.ximalaya.ting.lite.model.a(0, "全部"), new com.ximalaya.ting.lite.model.a(2, "免费"), new com.ximalaya.ting.lite.model.a(1, "VIP")};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final void a(BaseFilterDataSubTabFragment baseFilterDataSubTabFragment, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
        int headerViewsCount;
        if (baseFilterDataSubTabFragment.ddU == null || baseFilterDataSubTabFragment.der == null || !q.KC().cV(view) || (headerViewsCount = i - ((ListView) baseFilterDataSubTabFragment.ddU.getRefreshableView()).getHeaderViewsCount()) < 0) {
            return;
        }
        Object item = baseFilterDataSubTabFragment.der.getItem(headerViewsCount);
        Class<?> clsAtG = baseFilterDataSubTabFragment.atG();
        if (item == null || item.getClass() != clsAtG) {
            return;
        }
        baseFilterDataSubTabFragment.deU = true;
        baseFilterDataSubTabFragment.a((AdapterView<?>) adapterView, view, headerViewsCount, item);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        com.ximalaya.a.f.Hn().c(new c(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }

    protected void auo() {
        HolderAdapter<?> holderAdapter = this.der;
        if (holderAdapter != null) {
            holderAdapter.notifyDataSetChanged();
        }
    }

    static final void a(BaseFilterDataSubTabFragment baseFilterDataSubTabFragment, View view, org.a.a.a aVar) {
        super.onClick(view);
        if (view.getId() == com.ximalaya.ting.android.c.a.c.search_tv_filter_title_hint) {
            r.a(8, baseFilterDataSubTabFragment.ddY);
            baseFilterDataSubTabFragment.g(baseFilterDataSubTabFragment.ddV, true);
        }
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchSubFragment, android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(aJs, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchSubFragment
    protected void dO(View view) {
        super.dO(view);
        com.ximalaya.ting.android.host.b.g.a aVar = this.dex;
        if (aVar != null) {
            aVar.onClick(view);
        }
    }

    protected void g(ViewGroup viewGroup, boolean z) {
        LinearLayout linearLayout;
        if (viewGroup == null || (linearLayout = this.ddX) == null || linearLayout.getParent() == viewGroup) {
            return;
        }
        r.eA(this.ddX);
        LinearLayout linearLayout2 = this.ddX;
        if (linearLayout2 != null) {
            r.U(linearLayout2, z ? com.ximalaya.ting.android.c.a.C0185a.search_color_white : com.ximalaya.ting.android.c.a.C0185a.search_transparent);
            viewGroup.addView(this.ddX);
        }
    }

    protected void aup() {
        g(this.ddW, false);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (i == 0) {
            aur();
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        fP(r.g(this.ddU) > 10);
        if (atP()) {
            nw(i);
        }
    }

    protected void nw(int i) {
        aup();
        fO(i > 1);
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchSubFragment
    public void a(int i, BaseSearchFragment baseSearchFragment) {
        super.a(i, baseSearchFragment);
        if (i == 0 && this.dez == null) {
            this.dez = this.deM != null ? this.deM.auz() : null;
        }
    }
}
