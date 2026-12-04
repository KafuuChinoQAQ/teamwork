package com.ximalaya.ting.lite.fragment;

import android.view.View;
import android.widget.AdapterView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.lite.adapter.SearchAnchorAdapter;
import com.ximalaya.ting.lite.b.q;
import com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment;

/* JADX INFO: loaded from: classes2.dex */
public class SearchAnchorFragment extends BaseFilterDataSubTabFragment {
    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment
    protected String atF() {
        return "user1";
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment
    protected Class<?> atG() {
        return com.ximalaya.ting.android.host.model.d.a.class;
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment
    protected HolderAdapter<?> atH() {
        SearchAnchorAdapter searchAnchorAdapter = new SearchAnchorAdapter(eY(), null);
        searchAnchorAdapter.f(this);
        return searchAnchorAdapter;
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment
    protected com.ximalaya.ting.lite.model.a[] atQ() {
        return new com.ximalaya.ting.lite.model.a[]{new com.ximalaya.ting.lite.model.a("relation", "综合排序"), new com.ximalaya.ting.lite.model.a("fans", "粉丝最多"), new com.ximalaya.ting.lite.model.a("voice", "声音最多")};
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment
    protected void a(AdapterView<?> adapterView, View view, int i, Object obj) {
        super.a(adapterView, view, i, obj);
        com.ximalaya.ting.android.host.model.d.a aVar = (com.ximalaya.ting.android.host.model.d.a) obj;
        aVar.setSearchModuleItemClicked(true);
        a(q.f(aVar.getUid(), 9), view);
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment
    public boolean atP() {
        return !aul() && super.atP();
    }
}
