package com.ximalaya.ting.android.host.manager.bundleframework.route.action.j;

import com.ximalaya.ting.android.host.b.k;
import com.ximalaya.ting.android.host.model.search.SearchHotList;
import com.ximalaya.ting.android.host.model.search.SearchHotWord;
import com.ximalaya.ting.android.opensdk.b.c;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface b extends com.ximalaya.ting.android.host.manager.bundleframework.route.action.a.a {
    void Up();

    void a(int i, k<Boolean, List<SearchHotWord>> kVar);

    void f(c<SearchHotList> cVar);
}
