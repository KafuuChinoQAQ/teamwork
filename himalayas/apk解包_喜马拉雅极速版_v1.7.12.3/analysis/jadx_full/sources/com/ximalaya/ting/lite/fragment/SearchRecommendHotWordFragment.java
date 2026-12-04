package com.ximalaya.ting.lite.fragment;

import android.database.DataSetObserver;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.google.gson.Gson;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.manager.a.c;
import com.ximalaya.ting.android.host.model.search.SearchHotWord;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.adapter.SearchHotAdapter;
import com.ximalaya.ting.lite.b.j;
import com.ximalaya.ting.lite.b.p;
import com.ximalaya.ting.lite.b.s;
import com.ximalaya.ting.lite.fragment.base.BaseSearchHotWordFragment;
import com.ximalaya.ting.lite.model.SearchRecommendHotWordResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import org.a.b.b.b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class SearchRecommendHotWordFragment extends BaseSearchHotWordFragment<SearchRecommendHotWordResult> implements AdapterView.OnItemClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private DataSetObserver alb = new DataSetObserver() { // from class: com.ximalaya.ting.lite.fragment.SearchRecommendHotWordFragment.1
        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            if (SearchRecommendHotWordFragment.this.ddR != null) {
                if (SearchRecommendHotWordFragment.this.ddN == null || SearchRecommendHotWordFragment.this.ddN.isEmpty()) {
                    SearchRecommendHotWordFragment.this.ddR.setVisibility(8);
                    return;
                }
                SearchRecommendHotWordFragment.this.ddR.setVisibility(0);
                if (SearchRecommendHotWordFragment.this.ddQ != null) {
                    SearchRecommendHotWordFragment.this.ddQ.onReady();
                }
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            super.onInvalidated();
        }
    };
    private boolean bHZ;
    private int ddM;
    private SearchHotAdapter ddN;
    private GridView ddO;
    private List<SearchHotWord> ddP;
    private com.ximalaya.ting.android.framework.a.a ddQ;
    private TextView ddR;
    private boolean isNewUser;
    private int type;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        b bVar = new b("SearchRecommendHotWordFragment.java", SearchRecommendHotWordFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.fragment.SearchRecommendHotWordFragment", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 423);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected View IR() {
        return null;
    }

    public static SearchRecommendHotWordFragment N(Bundle bundle) {
        SearchRecommendHotWordFragment searchRecommendHotWordFragment = new SearchRecommendHotWordFragment();
        searchRecommendHotWordFragment.setArguments(bundle);
        return searchRecommendHotWordFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchHotWordFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        super.B(bundle);
        if (atW()) {
            return;
        }
        atU();
        atR();
        atV();
        if (this.data != 0) {
            bA((SearchRecommendHotWordResult) this.data);
        }
    }

    private void atU() {
        if (l.c(p.dFx)) {
            return;
        }
        int size = p.dFx.size();
        if (size > 10) {
            size = 10;
        }
        this.ddP = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            this.ddP.add(SearchHotWord.copy(p.dFx.get(i)));
        }
    }

    private void atV() {
        this.ddO.setOnItemClickListener(new j(this));
    }

    private void atR() {
        this.ddR = (TextView) findViewById(com.ximalaya.ting.android.c.a.c.search_label_hot_search);
        this.ddO = (GridView) findViewById(com.ximalaya.ting.android.c.a.c.search_id_stickynavlayout_innerscrollview);
        this.ddN = new SearchHotAdapter(getContext(), null);
        this.ddO.setAdapter((ListAdapter) this.ddN);
        this.ddN.registerDataSetObserver(this.alb);
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        DataSetObserver dataSetObserver;
        super.onDestroyView();
        SearchHotAdapter searchHotAdapter = this.ddN;
        if (searchHotAdapter != null && (dataSetObserver = this.alb) != null) {
            searchHotAdapter.unregisterDataSetObserver(dataSetObserver);
            this.alb = null;
        }
        this.ddQ = null;
    }

    private boolean atW() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return true;
        }
        this.ddM = arguments.getInt(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY_ID);
        this.isNewUser = arguments.getBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_NEW_USER);
        this.type = arguments.getInt("type", 1);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        if (this.data == 0) {
            if (!this.bHZ) {
                this.bHZ = true;
            }
            atX();
        }
    }

    protected void atX() {
        HashMap map = new HashMap();
        map.put("rows", "10");
        map.put("page", "1");
        map.put("device", "android");
        q(com.ximalaya.ting.lite.a.b.afr(), map);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchFragment
    /* JADX INFO: renamed from: nd, reason: merged with bridge method [inline-methods] */
    public SearchRecommendHotWordResult nf(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            SearchRecommendHotWordResult searchRecommendHotWordResult = new SearchRecommendHotWordResult();
            List<SearchHotWord> listA = s.a(jSONObject.optString("liveWordList"), new s.a<SearchHotWord>() { // from class: com.ximalaya.ting.lite.fragment.SearchRecommendHotWordFragment.2
                @Override // com.ximalaya.ting.lite.b.s.a
                /* JADX INFO: renamed from: ng, reason: merged with bridge method [inline-methods] */
                public SearchHotWord nf(String str2) {
                    return (SearchHotWord) new Gson().fromJson(str2, SearchHotWord.class);
                }
            });
            searchRecommendHotWordResult.setLiveWordList(listA);
            List<SearchHotWord> listA2 = s.a(jSONObject.optString("hotWordList"), new s.a<SearchHotWord>() { // from class: com.ximalaya.ting.lite.fragment.SearchRecommendHotWordFragment.3
                @Override // com.ximalaya.ting.lite.b.s.a
                /* JADX INFO: renamed from: ng, reason: merged with bridge method [inline-methods] */
                public SearchHotWord nf(String str2) {
                    return (SearchHotWord) new Gson().fromJson(str2, SearchHotWord.class);
                }
            });
            searchRecommendHotWordResult.setHotWordList(listA2);
            searchRecommendHotWordResult.setNewUser(jSONObject.optBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_NEW_USER));
            ArrayList arrayList = new ArrayList();
            if (!l.c(listA2)) {
                arrayList.addAll(listA2);
            }
            if (!l.c(listA)) {
                arrayList.addAll(listA);
            }
            searchRecommendHotWordResult.setTotalWordList(arrayList);
            return searchRecommendHotWordResult;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchFragment
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BaseFragment.a bA(SearchRecommendHotWordResult searchRecommendHotWordResult) {
        if (!IX() || this.ddN == null) {
            return atL();
        }
        List<SearchHotWord> totalWordList = null;
        if (searchRecommendHotWordResult != null && !l.c(searchRecommendHotWordResult.getTotalWordList())) {
            this.isNewUser = searchRecommendHotWordResult.isNewUser();
            totalWordList = searchRecommendHotWordResult.getTotalWordList();
        } else if (this.ddN.getCount() == 0 && !l.c(this.ddP)) {
            totalWordList = this.ddP;
        }
        this.ddN.H(totalWordList);
        a(this.deF, this.isNewUser, this.ddN.getListData());
        this.ddN.notifyDataSetChanged();
        this.deF = false;
        this.bHZ = false;
        return BaseFragment.a.OK;
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchFragment
    protected BaseFragment.a atL() {
        TextView textView = this.ddR;
        if (textView != null) {
            textView.setVisibility(8);
        }
        return super.atL();
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchFragment
    protected BaseFragment.a M(int i, String str) {
        if (!IX()) {
            return null;
        }
        this.deF = false;
        SearchHotAdapter searchHotAdapter = this.ddN;
        if (searchHotAdapter == null || this.ddO == null) {
            return BaseFragment.a.NETWOEKERROR;
        }
        if (searchHotAdapter.getCount() == 0) {
            if (!l.c(this.ddP)) {
                this.ddN.H(this.ddP);
                a(this.deF, this.isNewUser, this.ddN.getListData());
                this.ddN.notifyDataSetChanged();
                return BaseFragment.a.OK;
            }
            TextView textView = this.ddR;
            if (textView != null) {
                textView.setVisibility(8);
            }
            return super.M(i, str);
        }
        return BaseFragment.a.OK;
    }

    private void ne(String str) {
        if (this.deI != null) {
            this.deI.ne(str);
        }
    }

    private void e(List<SearchHotWord> list, boolean z) {
        a(list, this.deI != null ? this.deI.auy() : null, z, c.SI());
    }

    private void a(boolean z, boolean z2, List<SearchHotWord> list) {
        if (z) {
            b(z2, c.SI(), list);
        } else {
            e(list, z2);
        }
    }

    private void a(List<SearchHotWord> list, SearchHotWord searchHotWord, boolean z, boolean z2) {
        if (l.c(list) || searchHotWord == null || a(list, searchHotWord)) {
            return;
        }
        if (z || !z2) {
            searchHotWord.setDisplayType(0);
            list.set(0, searchHotWord);
        } else {
            int iF = f(list, a(searchHotWord));
            if (iF > -1) {
                list.set(iF, searchHotWord);
            }
        }
    }

    private boolean a(SearchHotWord searchHotWord) {
        return searchHotWord != null && (searchHotWord.getDisplayType() == 1 || searchHotWord.getDisplayType() == 2);
    }

    private int f(List<SearchHotWord> list, boolean z) {
        if (l.c(list)) {
            return -1;
        }
        for (int i = 0; i < list.size(); i++) {
            if (a(list.get(i)) == z) {
                return i;
            }
        }
        return -1;
    }

    private SearchHotWord g(List<SearchHotWord> list, boolean z) {
        if (l.c(list)) {
            return null;
        }
        for (int i = 0; i < list.size(); i++) {
            SearchHotWord searchHotWord = list.get(i);
            if (a(searchHotWord) == z) {
                return searchHotWord;
            }
        }
        return null;
    }

    private boolean a(List<SearchHotWord> list, SearchHotWord searchHotWord) {
        if (!l.c(list) && searchHotWord != null) {
            for (int i = 0; i < list.size(); i++) {
                SearchHotWord searchHotWord2 = list.get(i);
                if (searchHotWord2 != null && TextUtils.equals(searchHotWord2.getSearchWord(), searchHotWord.getSearchWord())) {
                    return true;
                }
            }
        }
        return false;
    }

    private void b(boolean z, boolean z2, List<SearchHotWord> list) {
        SearchHotWord searchHotWord;
        if (l.c(list) || (searchHotWord = list.get(0)) == null) {
            return;
        }
        if (z || !z2) {
            ne(searchHotWord.getSearchWord());
            return;
        }
        SearchHotWord searchHotWordG = g(list, true);
        SearchHotWord searchHotWordG2 = g(list, false);
        if (searchHotWordG != null && searchHotWordG2 != null) {
            ne(new SearchHotWord[]{searchHotWordG, searchHotWordG2}[new Random().nextInt(2)].getSearchWord());
        } else if (searchHotWordG != null) {
            ne(searchHotWordG.getSearchWord());
        } else if (searchHotWordG2 != null) {
            ne(searchHotWordG2.getSearchWord());
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.c.a.d.search_fra_hot_word_recommend;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void onRefresh() {
        this.deF = !this.bHZ;
        atX();
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchHotWordFragment
    public void O(Bundle bundle) {
        super.O(bundle);
        if (bundle == null || this.data == 0) {
            return;
        }
        bundle.putParcelable(IQ(), (Parcelable) this.data);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, android.os.Parcelable] */
    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchHotWordFragment
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public SearchRecommendHotWordResult Q(Bundle bundle) {
        if (bundle != null) {
            this.data = bundle.getParcelable(IQ());
        }
        return (SearchRecommendHotWordResult) super.Q(bundle);
    }

    static final void a(SearchRecommendHotWordFragment searchRecommendHotWordFragment, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
        SearchHotAdapter searchHotAdapter;
        Object item;
        if (i < 0 || (searchHotAdapter = searchRecommendHotWordFragment.ddN) == null || i > searchHotAdapter.getCount() || (item = searchRecommendHotWordFragment.ddN.getItem(i)) == null || !(item instanceof SearchHotWord) || searchRecommendHotWordFragment.deI == null) {
            return;
        }
        searchRecommendHotWordFragment.deI.a(null, (SearchHotWord) item, searchRecommendHotWordFragment.type, 1, i);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        f.Hn().c(new a(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }
}
