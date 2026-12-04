package com.ximalaya.ting.lite.fragment.main;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.xiaomi.account.openauth.XiaomiOAuthConstants;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.framework.c.m;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.model.search.SearchHotWord;
import com.ximalaya.ting.android.host.view.other.f;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.adapter.SuggestWordAdapter;
import com.ximalaya.ting.lite.b.g;
import com.ximalaya.ting.lite.b.j;
import com.ximalaya.ting.lite.b.l;
import com.ximalaya.ting.lite.b.o;
import com.ximalaya.ting.lite.b.p;
import com.ximalaya.ting.lite.b.r;
import com.ximalaya.ting.lite.b.s;
import com.ximalaya.ting.lite.fragment.SearchAlbumFragment;
import com.ximalaya.ting.lite.fragment.SearchAnchorFragment;
import com.ximalaya.ting.lite.fragment.SearchTrackFragment;
import com.ximalaya.ting.lite.fragment.base.i;
import com.ximalaya.ting.lite.main.model.album.h;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class SearchFragmentNew extends BaseFragment2 implements TextWatcher, View.OnClickListener, View.OnLayoutChangeListener, AdapterView.OnItemClickListener, TextView.OnEditorActionListener, i {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private ListView TK;
    private Runnable aVv;
    private int categoryId;
    private long den;
    private int deq;
    private SuggestWordAdapter dfA;
    private String dfB;
    private String dfC;
    public String dfD;
    public String dfE;
    public boolean dfF;
    private boolean dfG;
    private boolean dfH;
    private boolean dfI;
    private int dfJ;
    private int dfK;
    private boolean dfL;
    private boolean dfM;
    private SearchHotWord dfN;
    private String dfO;
    private String dfP;
    private String dfQ;
    private boolean dfR;
    private boolean dfS;
    private f dfT;
    private boolean dfU;
    private int dfV;
    private l dfW;
    private boolean dfX;
    private boolean dfY;
    private ImageView dfw;
    public EditText dfx;
    private TextView dfy;
    private ImageView dfz;
    private boolean isNewUser;
    private String scope;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("SearchFragmentNew.java", SearchFragmentNew.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.fragment.main.SearchFragmentNew", "android.view.View", "v", "", "void"), 919);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.fragment.main.SearchFragmentNew", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 1381);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment
    public boolean IE() {
        return true;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return true;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public SearchFragmentNew() {
        super(true, null);
        this.scope = "";
        this.deq = -1;
        this.dfL = true;
        this.dfV = -1;
        this.dfX = false;
        this.dfY = false;
    }

    public static SearchFragmentNew g(int i, int i2, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putInt("search_hot_word_type", i);
        bundle.putInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID, i2);
        bundle.putBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_NEW_USER, z);
        SearchFragmentNew searchFragmentNew = new SearchFragmentNew();
        searchFragmentNew.setArguments(bundle);
        return searchFragmentNew;
    }

    public static SearchFragmentNew fS(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_NEW_USER, z);
        SearchFragmentNew searchFragmentNew = new SearchFragmentNew();
        searchFragmentNew.setArguments(bundle);
        return searchFragmentNew;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return getClass() != null ? getClass().getSimpleName() : "";
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        auE();
        atR();
        auF();
        fd();
        if (!this.dfF) {
            auN();
            bx(100L);
        }
        AutoTraceHelper.a(this, new AutoTraceHelper.IDataProvider() { // from class: com.ximalaya.ting.lite.fragment.main.SearchFragmentNew.1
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
                return SearchFragmentNew.this.dfO;
            }
        });
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        setOnFinishListener(new SlideView.a() { // from class: com.ximalaya.ting.lite.fragment.main.SearchFragmentNew.2
            @Override // com.ximalaya.ting.android.framework.view.SlideView.a
            public boolean IF() {
                SearchFragmentNew.this.dfU = true;
                SearchFragmentNew.this.finish();
                return true;
            }
        });
    }

    private void auC() {
        if (m.but) {
            int iCq = com.ximalaya.ting.android.framework.g.b.cq(this.mContext);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) r.cast(findViewById(com.ximalaya.ting.android.c.a.c.search_suggest_listview).getLayoutParams(), ViewGroup.MarginLayoutParams.class);
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin += iCq;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) r.cast(findViewById(com.ximalaya.ting.android.c.a.c.search_fragment_container).getLayoutParams(), ViewGroup.MarginLayoutParams.class);
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.topMargin += iCq;
            }
        }
    }

    protected void f(Runnable runnable, long j) {
        this.aVv = runnable;
        if (getView() != null) {
            getView().postDelayed(runnable, j);
        }
    }

    protected void n(Runnable runnable) {
        f(runnable, 0L);
    }

    protected void auD() {
        if (getView() != null) {
            getView().removeCallbacks(this.aVv);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.fragment.main.SearchFragmentNew.3
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() {
                SearchFragmentNew.this.auG();
            }
        });
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        this.bGy = 38515;
        if (eY() != null) {
            com.ximalaya.ting.android.host.util.b.K(eY());
        }
        getWindow().setSoftInputMode(35);
        super.IJ();
        if (this.dfW == null) {
            this.dfW = new l(this);
        }
        if (this.brW != null) {
            this.brW.addOnLayoutChangeListener(this.dfW);
        }
        auJ();
        SuggestWordAdapter suggestWordAdapter = this.dfA;
        if (suggestWordAdapter != null) {
            suggestWordAdapter.notifyDataSetChanged();
        }
        if (!this.dfF && TextUtils.isEmpty(r.b(this.dfx))) {
            bx(100L);
        }
        com.ximalaya.ting.android.xmutil.d.log("SearchFragmentNew : onResume patch Test ");
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        com.ximalaya.ting.android.xmutil.d.d(IQ(), "onPause");
        aut();
        super.onPause();
        auI();
    }

    private void auE() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.dfD = arguments.getString(h.RECOMMEND_TYPE_KEYWORD);
            this.dfI = arguments.getBoolean("is_choose_type");
            this.deq = arguments.getInt("choose_type", -1);
            this.den = arguments.getLong(Oauth2AccessToken.KEY_UID);
            this.scope = arguments.getString(XiaomiOAuthConstants.EXTRA_SCOPE_2, "");
            this.dfF = arguments.getBoolean("is_now_search");
            this.dfG = arguments.getBoolean("search_voice", false);
            this.dfK = arguments.getInt("search_hot_word_type");
            this.categoryId = arguments.getInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID, -1);
            this.isNewUser = arguments.getBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_NEW_USER, p.dFw);
            this.dfM = arguments.getBoolean("key_search_hot_word_content_page_top");
        }
    }

    private void atR() {
        this.dfJ = getWindow().getAttributes().softInputMode;
        this.dfH = com.ximalaya.ting.android.opensdk.util.m.fr(this.mContext).getBoolean("search_voice");
        this.dfw = (ImageView) findViewById(com.ximalaya.ting.android.c.a.c.search_btn_back);
        this.dfx = (EditText) findViewById(com.ximalaya.ting.android.c.a.c.search_search_et);
        this.dfy = (TextView) findViewById(com.ximalaya.ting.android.c.a.c.search_search_button);
        this.dfz = (ImageView) findViewById(com.ximalaya.ting.android.c.a.c.search_clear_search_text);
        this.TK = (ListView) findViewById(com.ximalaya.ting.android.c.a.c.search_suggest_listview);
        this.dfA = new SuggestWordAdapter(this.mActivity, new ArrayList());
        this.TK.setAdapter((ListAdapter) this.dfA);
        auC();
    }

    private void auF() {
        r.a(new g(this), this.dfw, this.dfz, this.dfx, this.dfy);
        com.ximalaya.ting.lite.b.i iVar = new com.ximalaya.ting.lite.b.i(this);
        com.ximalaya.ting.lite.b.e eVar = new com.ximalaya.ting.lite.b.e(this);
        this.dfx.setOnEditorActionListener(iVar);
        this.dfx.addTextChangedListener(eVar);
        this.TK.setOnItemClickListener(new j(this));
        AutoTraceHelper.a(this.dfw, "default", this.dfO);
        AutoTraceHelper.a(this.dfz, "default", this.dfO);
        AutoTraceHelper.a(this.dfy, "default", this.dfO);
        AutoTraceHelper.a(this.dfx, "default", this.dfO);
    }

    private void fd() {
        String string;
        String string2;
        if (this.dfF && !TextUtils.isEmpty(this.dfD)) {
            o.aBo().fX(eY());
            o.aBo().nS(this.dfD);
        }
        if (!TextUtils.isEmpty(this.dfE)) {
            this.dfC = this.dfE;
            nj(this.dfC);
            return;
        }
        if (this.scope.equals("album_uid")) {
            this.dfH = false;
            if (this.den == com.ximalaya.ting.android.host.manager.a.c.getUid()) {
                string2 = getString(com.ximalaya.ting.android.c.a.e.search_search_self_album);
            } else {
                string2 = getString(com.ximalaya.ting.android.c.a.e.search_search_user_album);
            }
            nj(string2);
            return;
        }
        if (this.scope.equals("track_uid")) {
            this.dfH = false;
            if (this.den == com.ximalaya.ting.android.host.manager.a.c.getUid()) {
                string = getString(com.ximalaya.ting.android.c.a.e.search_search_self_track);
            } else {
                string = getString(com.ximalaya.ting.android.c.a.e.search_search_user_track);
            }
            nj(string);
            return;
        }
        if (this.deq == 3) {
            this.dfH = false;
            nj(getString(com.ximalaya.ting.android.c.a.e.search_search_anchor));
        }
    }

    private void nj(String str) {
        if (this.dfx != null) {
            this.dfx.setHint(" " + str);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            return;
        }
        aut();
    }

    protected void nk(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.dfA != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(nl(str));
            this.dfA.H(arrayList);
            this.dfA.notifyDataSetChanged();
        }
        r.a(0, this.TK);
        this.dfB = com.ximalaya.ting.android.host.util.a.l.aac();
        HashMap map = new HashMap();
        try {
            map.put("kw", URLEncoder.encode(str, "utf-8"));
        } catch (UnsupportedEncodingException e) {
            com.ximalaya.ting.android.xmutil.d.e(e);
        }
        com.ximalaya.ting.lite.a.a.F(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.search.j>() { // from class: com.ximalaya.ting.lite.fragment.main.SearchFragmentNew.4
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(com.ximalaya.ting.android.host.model.search.j jVar) {
                if ((SearchFragmentNew.this.IX() && jVar != null && TextUtils.equals(str, SearchFragmentNew.this.dfO)) ? false : true) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(SearchFragmentNew.this.nl(str));
                if (jVar.getDelivery() != null) {
                    arrayList2.add(jVar.getDelivery());
                }
                if (jVar.getCategoryResult() != null) {
                    arrayList2.add(jVar.getCategoryResult());
                }
                if (jVar.getAlbumListM() != null) {
                    arrayList2.addAll(jVar.getAlbumListM());
                }
                if (!com.ximalaya.ting.android.host.util.a.l.c(jVar.getEbookList())) {
                    arrayList2.addAll(jVar.getEbookList());
                }
                if (jVar.getKeyWordListM() != null) {
                    arrayList2.addAll(jVar.getKeyWordListM());
                }
                if (SearchFragmentNew.this.dfA != null) {
                    SearchFragmentNew.this.dfA.na(str);
                    SearchFragmentNew.this.dfA.H(arrayList2);
                    SearchFragmentNew.this.dfA.notifyDataSetChanged();
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str2) {
                if (SearchFragmentNew.this.IX()) {
                    ArrayList arrayList2 = new ArrayList();
                    SearchFragmentNew searchFragmentNew = SearchFragmentNew.this;
                    arrayList2.add(searchFragmentNew.nl(searchFragmentNew.dfO));
                    if (SearchFragmentNew.this.dfA != null) {
                        SearchFragmentNew.this.dfA.H(arrayList2);
                        SearchFragmentNew.this.dfA.notifyDataSetChanged();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.ximalaya.ting.android.host.model.search.f nl(String str) {
        com.ximalaya.ting.android.host.model.search.f fVar = new com.ximalaya.ting.android.host.model.search.f();
        fVar.setRecallCount(0);
        fVar.setHighlightKeyword(String.format("搜索\"<em>%s</em>\" ", str));
        fVar.setKeyword(str);
        return fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void auG() {
        if (!TextUtils.isEmpty(this.dfD) || !TextUtils.isEmpty(this.dfC)) {
            this.dfx.setText(this.dfD);
            if (!TextUtils.isEmpty(this.dfD)) {
                this.dfz.setVisibility(0);
                AutoTraceHelper.d(this.dfz, "清除");
                this.dfz.setImageResource(com.ximalaya.ting.android.c.a.b.search_ic_search_et_clear);
                this.dfz.setTag(com.ximalaya.ting.android.c.a.c.search_clear_search_text, Integer.valueOf(com.ximalaya.ting.android.c.a.b.search_ic_search_et_clear));
            } else {
                this.dfz.setVisibility(8);
                this.dfz.setTag(com.ximalaya.ting.android.c.a.c.search_clear_search_text, null);
            }
            this.mActivity.getWindow().setSoftInputMode(35);
        } else {
            this.dfz.setVisibility(8);
            this.dfz.setTag(com.ximalaya.ting.android.c.a.c.search_clear_search_text, null);
        }
        if (this.dfF) {
            this.dfR = true;
            auH();
        }
    }

    public void auH() {
        TextView textView;
        if (TextUtils.isEmpty(this.dfD) || (textView = this.dfy) == null) {
            return;
        }
        textView.performClick();
    }

    private void P(View view, int i) {
        a(view, i, 0, 0, 0, false);
    }

    private void auI() {
        if (this.dfW != null && this.brW != null) {
            this.brW.removeOnLayoutChangeListener(this.dfW);
        }
        f fVar = this.dfT;
        if (fVar != null) {
            fVar.a((f.a) null);
            this.dfT = null;
        }
    }

    private void auJ() {
        if (this.dfT == null) {
            this.dfT = new f();
            this.dfT.S(this.mActivity);
            this.dfT.a(new f.a() { // from class: com.ximalaya.ting.lite.fragment.main.SearchFragmentNew.5
                @Override // com.ximalaya.ting.android.host.view.other.f.a
                public void lN(int i) {
                    if (SearchFragmentNew.this.IX()) {
                        SearchFragmentNew.this.dfx.requestFocus();
                        SearchFragmentNew.this.dfx.setCursorVisible(true);
                    }
                }

                @Override // com.ximalaya.ting.android.host.view.other.f.a
                public void lO(int i) {
                    SearchFragmentNew.this.dfx.clearFocus();
                    SearchFragmentNew.this.dfx.setCursorVisible(false);
                }
            });
        }
    }

    private void a(View view, int i, int i2, int i3, int i4, boolean z) {
        int i5;
        String str;
        String strB = r.b(this.dfx);
        if (!TextUtils.isEmpty(strB)) {
            String strTrim = strB.trim();
            this.dfD = strTrim;
            i5 = i;
            str = strTrim;
        } else if (TextUtils.isEmpty(this.dfC)) {
            i5 = i;
            str = null;
        } else {
            String strTrim2 = this.dfC.trim();
            this.dfD = strTrim2;
            r.c(this.dfx, this.dfC);
            str = strTrim2;
            i5 = 4;
        }
        if (TextUtils.isEmpty(str)) {
            auK();
            com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.c.a.e.search_please_input_search_keyword);
        } else {
            a(view, i5, i2, i3, i4, str);
        }
    }

    private void a(View view, int i, int i2, int i3, int i4, String str) {
        if (TextUtils.isEmpty(str)) {
            auK();
            com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.c.a.e.search_please_input_search_keyword);
            return;
        }
        if (auL()) {
            o.aBo().nS(str);
            o.aBo().fY(eY());
        }
        aut();
        a(str, view, i, i2, i3, i4);
        r.a(4, this.TK);
        this.dfP = str;
        auK();
    }

    private void auK() {
        this.dfF = false;
        this.dfG = false;
    }

    private boolean auL() {
        return (this.scope.equals("album_uid") || this.scope.equals("track_uid") || this.deq != -1) ? false : true;
    }

    public void aut() {
        if (this.dfx == null || this.mActivity == null) {
            return;
        }
        this.dfx.clearFocus();
        this.dfx.setCursorVisible(false);
        InputMethodManager inputMethodManager = (InputMethodManager) this.mActivity.getSystemService("input_method");
        if (inputMethodManager == null || !inputMethodManager.isActive()) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.dfx.getWindowToken(), 0);
    }

    private void bx(final long j) {
        if (this.dfx == null || j < 0) {
            return;
        }
        a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.fragment.main.SearchFragmentNew.6
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() {
                SearchFragmentNew.this.f(new Runnable() { // from class: com.ximalaya.ting.lite.fragment.main.SearchFragmentNew.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SearchFragmentNew.this.auM();
                    }
                }, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void auM() {
        if (this.dfx == null || !IX() || this.mActivity == null) {
            return;
        }
        this.dfx.requestFocus();
        this.dfx.setCursorVisible(true);
        InputMethodManager inputMethodManager = (InputMethodManager) this.mActivity.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(this.dfx, 0);
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.c.a.d.search_fra_search;
    }

    private void auN() {
        if (auL() && IX()) {
            android.support.v4.app.o oVarFK = fa().fK();
            Fragment fragmentZ = fa().Z("search_word");
            if (fragmentZ != null) {
                oVarFK.c(fragmentZ);
            } else {
                oVarFK.a(com.ximalaya.ting.android.c.a.c.search_fragment_container, auO(), "search_word");
            }
            this.dfM = false;
            oVarFK.commitAllowingStateLoss();
        }
    }

    private SearchHistoryHotFragment auO() {
        new com.ximalaya.ting.android.host.xdcs.a.b("", "searchDefault").statIting("lite-event", com.umeng.analytics.pro.b.au);
        SearchHistoryHotFragment searchHistoryHotFragmentD = SearchHistoryHotFragment.d(this.categoryId, this.isNewUser, this.dfK);
        searchHistoryHotFragmentD.a((i) this);
        searchHistoryHotFragmentD.fT(this.dfM);
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_choose_type", this.dfI);
        bundle.putInt("choose_type", this.deq);
        bundle.putInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID, this.categoryId);
        bundle.putBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_NEW_USER, this.isNewUser);
        searchHistoryHotFragmentD.setArguments(bundle);
        return searchHistoryHotFragmentD;
    }

    static final void a(SearchFragmentNew searchFragmentNew, View view, org.a.a.a aVar) {
        if (q.KC().cV(view)) {
            int id = view.getId();
            if (id == com.ximalaya.ting.android.c.a.c.search_btn_back) {
                searchFragmentNew.ID();
                return;
            }
            boolean z = false;
            if (id == com.ximalaya.ting.android.c.a.c.search_search_et) {
                EditText editText = searchFragmentNew.dfx;
                if (editText != null && !editText.isFocused() && searchFragmentNew.dfx.getText() != null) {
                    z = true;
                }
                if (z) {
                    EditText editText2 = searchFragmentNew.dfx;
                    editText2.setSelection(editText2.getText().length());
                    return;
                }
                EditText editText3 = searchFragmentNew.dfx;
                if (editText3 == null || !editText3.isFocused()) {
                    return;
                }
                searchFragmentNew.dfx.setCursorVisible(true);
                searchFragmentNew.auP();
                return;
            }
            if (id == com.ximalaya.ting.android.c.a.c.search_clear_search_text) {
                EditText editText4 = searchFragmentNew.dfx;
                if (editText4 != null) {
                    editText4.setText("");
                    return;
                }
                return;
            }
            if (id == com.ximalaya.ting.android.c.a.c.search_search_button) {
                String strC = r.c(searchFragmentNew.dfx);
                if (TextUtils.isEmpty(searchFragmentNew.dfE) || !TextUtils.isEmpty(strC)) {
                    if (TextUtils.isEmpty(strC) && TextUtils.isEmpty(searchFragmentNew.dfC)) {
                        return;
                    }
                    int i = 5;
                    if (TextUtils.isEmpty(strC)) {
                        if (searchFragmentNew.scope.equals("track_uid")) {
                            searchFragmentNew.dfx.setText(searchFragmentNew.dfC);
                        }
                        i = 4;
                    }
                    if (searchFragmentNew.dfG) {
                        i = 6;
                    }
                    if (((TextUtils.isEmpty(searchFragmentNew.dfQ) && TextUtils.equals(searchFragmentNew.dfP, strC)) || (!TextUtils.isEmpty(searchFragmentNew.dfQ) && TextUtils.equals(searchFragmentNew.dfQ, strC))) && searchFragmentNew.dfY) {
                        z = true;
                    }
                    if (z) {
                        return;
                    }
                    com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmContent("default", "search", strC);
                    if (searchFragmentNew.scope.equals("track_uid") && i == 4) {
                        return;
                    }
                    searchFragmentNew.P(view, i);
                    return;
                }
                com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmContent("default", "search", searchFragmentNew.dfC);
                searchFragmentNew.dfx.setText(searchFragmentNew.dfE);
                searchFragmentNew.P(view, 4);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public boolean jE() {
        if (!this.dfU && auL() && IX()) {
            Fragment fragmentZ = fa().Z("search_data");
            if ((fragmentZ != null && fragmentZ.isAdded() && fragmentZ.isVisible()) || r.eB(this.TK)) {
                EditText editText = this.dfx;
                if (editText != null) {
                    editText.setText("");
                }
                return true;
            }
        }
        aut();
        return super.jE();
    }

    private void auP() {
        if (IX()) {
            Fragment fragmentZ = fa().Z("search_data");
            android.support.v4.app.o oVarFK = fa().fK();
            if (oVarFK != null) {
                if (auL()) {
                    SearchHistoryHotFragment searchHistoryHotFragment = (SearchHistoryHotFragment) fa().Z("search_word");
                    if (searchHistoryHotFragment != null) {
                        oVarFK.c(searchHistoryHotFragment);
                    } else {
                        oVarFK.a(com.ximalaya.ting.android.c.a.c.search_fragment_container, auO(), "search_word");
                    }
                }
                if (fragmentZ != null) {
                    oVarFK.a(fragmentZ);
                }
                this.dfY = false;
                oVarFK.commitAllowingStateLoss();
            }
        }
    }

    private void auQ() {
        if (IX()) {
            Fragment fragmentZ = fa().Z("search_data");
            Fragment fragmentZ2 = fa().Z("search_word");
            android.support.v4.app.o oVarFK = fa().fK();
            if (oVarFK != null) {
                if (fragmentZ != null) {
                    oVarFK.a(fragmentZ);
                }
                if (fragmentZ2 != null) {
                    oVarFK.b(fragmentZ2);
                }
                this.dfY = false;
                oVarFK.commitAllowingStateLoss();
            }
        }
    }

    private void a(String str, View view, int i, int i2, int i3, int i4) {
        BaseFragment2 searchDataFragmentNew;
        if (IX()) {
            android.support.v4.app.o oVarFK = fa().fK();
            boolean z = this.deq == 2 || (!TextUtils.isEmpty(this.scope) && this.scope.equals("album_uid"));
            boolean z2 = this.deq == 1 || (!TextUtils.isEmpty(this.scope) && this.scope.equals("track_uid"));
            boolean z3 = this.deq == 3;
            if (z) {
                searchDataFragmentNew = new SearchAlbumFragment();
            } else if (z2) {
                searchDataFragmentNew = new SearchTrackFragment();
            } else if (z3) {
                searchDataFragmentNew = new SearchAnchorFragment();
            } else {
                searchDataFragmentNew = new SearchDataFragmentNew();
                ((SearchDataFragmentNew) searchDataFragmentNew).a((i) this);
            }
            if (this.dfI) {
                searchDataFragmentNew.a(this.bGu);
            }
            Bundle bundle = new Bundle();
            if (i == 2) {
                bundle.putInt("position", i3);
            } else if (i == 1) {
                bundle.putInt("pageId", i2);
                bundle.putInt("position", i3);
                bundle.putInt(com.ximalaya.ting.android.host.xdcs.a.b.DISPLAY_TYPE, i4);
            }
            if (!TextUtils.isEmpty(this.dfQ)) {
                bundle.putString(com.ximalaya.ting.android.host.xdcs.a.b.INPUT, str);
            } else if (!TextUtils.isEmpty(this.dfO)) {
                bundle.putString(com.ximalaya.ting.android.host.xdcs.a.b.INPUT, this.dfO);
            }
            bundle.putString("kw", str);
            bundle.putInt("type", i);
            bundle.putString(XiaomiOAuthConstants.EXTRA_SCOPE_2, this.scope);
            bundle.putLong(Oauth2AccessToken.KEY_UID, this.den);
            bundle.putInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID, this.categoryId);
            bundle.putBoolean("key_spell_check", this.dfL);
            bundle.putInt("choose_type", this.deq);
            bundle.putBoolean("is_choose_type", this.dfI);
            bundle.putBoolean("search_voice", this.dfG);
            searchDataFragmentNew.setArguments(bundle);
            Fragment fragmentZ = fa().Z("search_data");
            Fragment fragmentZ2 = fa().Z("search_word");
            if (fragmentZ != null) {
                oVarFK.b(com.ximalaya.ting.android.c.a.c.search_fragment_container, searchDataFragmentNew, "search_data");
            } else {
                oVarFK.a(com.ximalaya.ting.android.c.a.c.search_fragment_container, searchDataFragmentNew, "search_data");
            }
            if (fragmentZ2 != null) {
                oVarFK.b(fragmentZ2);
            }
            this.dfY = true;
            oVarFK.commitAllowingStateLoss();
            this.dfL = true;
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        com.ximalaya.ting.android.xmutil.d.d(IQ(), "onDestroyView");
        getWindow().setSoftInputMode(this.dfJ);
        auD();
        EditText editText = this.dfx;
        if (editText != null) {
            editText.clearFocus();
            this.dfx.setOnClickListener(null);
            this.dfx.setCursorVisible(false);
            AutoTraceHelper.d(this.dfx, "");
            this.dfx.setOnEditorActionListener(null);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nq() {
        jQ(com.ximalaya.ting.android.c.a.b.host_no_search_result);
        gf(getString(com.ximalaya.ting.android.c.a.e.search_no_find_search_result));
        return true;
    }

    @Override // com.ximalaya.ting.lite.fragment.base.i
    public void a(View view, SearchHotWord searchHotWord, int i, int i2, int i3) {
        if (searchHotWord == null || this.dfX) {
            return;
        }
        this.dfX = true;
        aut();
        boolean zA = false;
        if (i == 2) {
            o.aBo().nS(searchHotWord.getSearchWord());
            o.aBo().fY(eY());
        } else {
            zA = s.a(this, view, searchHotWord);
        }
        if (!zA) {
            this.dfR = true;
            String searchWord = searchHotWord.getSearchWord();
            String displayWord = !TextUtils.isEmpty(searchHotWord.getDisplayWord()) ? searchHotWord.getDisplayWord() : searchWord;
            r.a(this.dfx, displayWord);
            this.dfQ = displayWord;
            a(view, i, i2, i3, searchHotWord.getDisplayType(), searchWord);
        }
        n(new Runnable() { // from class: com.ximalaya.ting.lite.fragment.main.SearchFragmentNew.7
            @Override // java.lang.Runnable
            public void run() {
                SearchFragmentNew.this.dfX = false;
            }
        });
    }

    @Override // com.ximalaya.ting.lite.fragment.base.i
    public void fR(boolean z) {
        if (z) {
            bx(0L);
        } else {
            aut();
        }
    }

    @Override // com.ximalaya.ting.lite.fragment.base.i
    public void setSlide(boolean z) {
        if (IY() != null) {
            IY().setSlide(z);
        }
    }

    @Override // com.ximalaya.ting.lite.fragment.base.i
    public void b(String str, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str) || !IX()) {
            return;
        }
        this.dfR = true;
        EditText editText = this.dfx;
        if (editText != null) {
            editText.setText(str);
        }
        this.dfG = z2;
        this.dfF = true;
        this.dfL = z;
        this.dfD = str;
        auH();
    }

    @Override // com.ximalaya.ting.lite.fragment.base.i
    public void ne(String str) {
        this.dfC = str;
        this.dfE = null;
        nj(str);
    }

    @Override // com.ximalaya.ting.lite.fragment.base.i
    public SearchHotWord auy() {
        return this.dfN;
    }

    public void b(SearchHotWord searchHotWord) {
        this.dfN = searchHotWord;
        if (searchHotWord == null || TextUtils.isEmpty(searchHotWord.getSearchWord())) {
            return;
        }
        this.dfE = searchHotWord.getSearchWord();
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if ((this.dfx == null || textView == null || i != 3) ? false : true) {
            CharSequence text = textView.getText();
            if (TextUtils.isEmpty(text)) {
                String str = this.dfE;
                if (str != null) {
                    this.dfx.setText(str);
                }
            } else {
                com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmContent("default", "search", text.toString());
            }
            String strC = r.c(this.dfx);
            if (((TextUtils.isEmpty(this.dfQ) && TextUtils.equals(this.dfP, strC)) || (!TextUtils.isEmpty(this.dfQ) && TextUtils.equals(this.dfQ, strC))) && this.dfY) {
                return true;
            }
            P(textView, 0);
        }
        return true;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.dfP = null;
        this.dfQ = null;
        this.dfO = editable.toString();
        if (editable.length() == 0) {
            r.a(8, this.dfz);
            auP();
            this.dfA.clear();
            r.a(4, this.TK);
            if (!this.dfS) {
                bx(0L);
            }
        } else {
            r.a(0, this.dfz);
            r.a(this.dfz, com.ximalaya.ting.android.c.a.b.search_ic_search_et_clear);
            r.c(this.dfz, com.ximalaya.ting.android.c.a.c.search_item_info_tag, Boolean.TRUE);
            auQ();
            if (auL() && !this.dfR) {
                nk(editable.toString());
            }
        }
        this.dfR = false;
        this.dfS = false;
    }

    static final void a(SearchFragmentNew searchFragmentNew, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
        Object item;
        int headerViewsCount = i - searchFragmentNew.TK.getHeaderViewsCount();
        if (headerViewsCount < 0 || headerViewsCount >= searchFragmentNew.dfA.getCount() || (item = searchFragmentNew.dfA.getItem(headerViewsCount)) == null) {
            return;
        }
        searchFragmentNew.aut();
        if (item instanceof com.ximalaya.ting.android.host.model.search.a) {
            com.ximalaya.ting.android.host.model.search.a aVar2 = (com.ximalaya.ting.android.host.model.search.a) item;
            com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmContent("suggest", "search", aVar2.getKeyword());
            com.ximalaya.ting.android.host.xdcs.a.b bVar = new com.ximalaya.ting.android.host.xdcs.a.b("searchResult", "album");
            bVar.setSrcPageId(searchFragmentNew.dfO);
            bVar.setSrcModule("suggest");
            bVar.setItemId(aVar2.getAlbumId());
            bVar.setSearchId(searchFragmentNew.dfB);
            bVar.statIting("lite-event", com.umeng.analytics.pro.b.au);
            com.ximalaya.ting.android.host.manager.z.a.a(aVar2.getAlbumId(), 8, 9, (String) null, (String) null, -1, searchFragmentNew.eY());
            o.aBo().nS(aVar2.getKeyword());
            return;
        }
        if (item instanceof com.ximalaya.ting.android.host.model.search.f) {
            com.ximalaya.ting.android.host.model.search.f fVar = (com.ximalaya.ting.android.host.model.search.f) item;
            if (!TextUtils.isEmpty(fVar.getKeyword())) {
                searchFragmentNew.dfx.setText(fVar.getKeyword());
            }
            if (headerViewsCount == 0) {
                new com.ximalaya.ting.android.host.xdcs.a.b("searchHint", "page").setSrcPageId(searchFragmentNew.dfO).setSrcModule("直接搜索项").setSearchId(searchFragmentNew.dfB).setItemId("searchResult").statIting("lite-event", "searchPageClick");
            }
            com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmContent("suggest", "search", fVar.getKeyword());
            searchFragmentNew.a(view, 3, 0, 0, 0, headerViewsCount > 0);
            return;
        }
        if (item instanceof com.ximalaya.ting.android.host.model.search.b) {
            com.ximalaya.ting.android.host.util.a.g.a(item, new com.ximalaya.ting.android.host.util.a.g.a() { // from class: com.ximalaya.ting.lite.fragment.main.SearchFragmentNew.8
                @Override // com.ximalaya.ting.android.host.util.a.g.a
                public void hs(String str) {
                    com.ximalaya.ting.android.opensdk.util.m.fr(SearchFragmentNew.this.mContext).av("CategoryResultSearch", str);
                }
            });
            try {
                searchFragmentNew.F(com.ximalaya.ting.lite.b.q.R(((com.ximalaya.ting.android.host.model.search.b) item).getCategoryId(), ((com.ximalaya.ting.android.host.model.search.b) item).getCategoryName()));
                StringBuilder sb = new StringBuilder();
                if (((com.ximalaya.ting.android.host.model.search.b) item).getMetadataList() != null) {
                    for (com.ximalaya.ting.android.host.model.search.i iVar : ((com.ximalaya.ting.android.host.model.search.b) item).getMetadataList()) {
                        sb.append(iVar.getMetadataId());
                        sb.append(Constants.COLON_SEPARATOR);
                        sb.append(iVar.getMetadataValueId());
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                if (!TextUtils.isEmpty(searchFragmentNew.dfO)) {
                    com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmContent("suggest", "search", searchFragmentNew.dfO);
                    new com.ximalaya.ting.android.host.xdcs.a.b().setEventGroup("search").setSrcPage("searchResult").setSrcPageId(searchFragmentNew.dfO).setSrcModule("suggest").setItem("类目搜索").setSearchId(searchFragmentNew.dfB).setCategory(((com.ximalaya.ting.android.host.model.search.b) item).getCategoryId() + "").setMetaData(sb.toString()).statIting("lite-event", com.umeng.analytics.pro.b.au);
                }
                o.aBo().nS(TextUtils.isEmpty(((com.ximalaya.ting.android.host.model.search.b) item).getSubCategoryName()) ? ((com.ximalaya.ting.android.host.model.search.b) item).getCategoryName() : ((com.ximalaya.ting.android.host.model.search.b) item).getSubCategoryName());
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (item instanceof com.ximalaya.ting.android.host.model.search.c) {
            com.ximalaya.ting.android.host.model.search.c cVar = (com.ximalaya.ting.android.host.model.search.c) item;
            com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmContent("suggest", "search", cVar.getTitle());
            NativeHybridFragment.a((MainActivity) searchFragmentNew.eY(), cVar.getUrl(), true);
            new com.ximalaya.ting.android.host.xdcs.a.b("searchHint", cVar.getType()).setSrcPageId(searchFragmentNew.dfO).setSrcModule("应用模块").setSearchId(searchFragmentNew.dfB).setSrcTitle(cVar.getTitle()).statIting("lite-event", "searchPageClick");
            return;
        }
        if (item instanceof com.ximalaya.ting.android.host.model.search.d) {
            com.ximalaya.ting.android.host.model.search.d dVar = (com.ximalaya.ting.android.host.model.search.d) item;
            com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmContent("suggest", "search", dVar.getBookName());
            BaseFragment baseFragmentF = NativeHybridFragment.f(dVar.getItingDetail(), false);
            if (baseFragmentF != null) {
                dVar.getId();
                try {
                    searchFragmentNew.F(baseFragmentF);
                } catch (Exception unused) {
                    com.ximalaya.ting.android.framework.g.g.fy("小说详情打开失败");
                }
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        com.ximalaya.a.f.Hn().c(new c(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        com.ximalaya.ting.android.xmutil.d.e(IQ(), "left:" + i + ",top:" + i2 + ",right:" + i3 + ",bottom:" + i4);
        com.ximalaya.ting.android.xmutil.d.e(IQ(), "oldLeft:" + i5 + ",oldTop:" + i6 + ",oldRight:" + i7 + ",oldBottom");
        if (this.dfV != -1 || i4 <= 0) {
            return;
        }
        this.dfV = i4;
    }
}
