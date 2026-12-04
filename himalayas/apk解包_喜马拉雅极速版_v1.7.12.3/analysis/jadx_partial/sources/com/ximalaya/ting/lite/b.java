package com.ximalaya.ting.lite;

import com.ximalaya.ting.android.host.b.k;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.j;
import com.ximalaya.ting.android.host.model.search.SearchHotList;
import com.ximalaya.ting.android.host.model.search.SearchHotWord;
import com.ximalaya.ting.android.opensdk.b.c;
import com.ximalaya.ting.lite.b.p;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b implements com.ximalaya.ting.android.host.manager.bundleframework.route.action.j.b {
    @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.j.b
    public void f(c<SearchHotList> cVar) {
    }

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.j.b
    public void a(int i, k<Boolean, List<SearchHotWord>> kVar) {
        p.a(i, kVar);
    }

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.j.b
    public void Up() {
        j.UX().UZ().a(-1, null);
        j.UX().UZ().f(null);
    }
}
