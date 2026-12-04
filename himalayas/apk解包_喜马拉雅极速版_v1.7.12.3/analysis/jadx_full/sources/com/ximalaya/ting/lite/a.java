package com.ximalaya.ting.lite;

import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.model.search.SearchHotWord;
import com.ximalaya.ting.lite.b.p;
import com.ximalaya.ting.lite.fragment.SearchDownloadTrackFragment;
import com.ximalaya.ting.lite.fragment.main.SearchFragmentNew;

/* JADX INFO: loaded from: classes2.dex */
public class a implements com.ximalaya.ting.android.host.manager.bundleframework.route.action.j.a {
    @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.j.a
    public BaseFragment a(int i, int i2, SearchHotWord searchHotWord) {
        SearchFragmentNew searchFragmentNewG = SearchFragmentNew.g(i, i2, p.dFw);
        searchFragmentNewG.b(searchHotWord);
        return searchFragmentNewG;
    }

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.j.a
    public BaseFragment aH(long j) {
        return SearchDownloadTrackFragment.bv(j);
    }

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.j.a
    public BaseFragment Uo() {
        return SearchFragmentNew.fS(p.dFw);
    }
}
