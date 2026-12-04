package com.ximalaya.ting.lite.b;

import com.ximalaya.ting.android.host.model.search.SearchHotWord;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class n implements com.ximalaya.ting.android.host.b.k<Boolean, List<SearchHotWord>> {
    WeakReference<com.ximalaya.ting.android.host.b.k<Boolean, List<SearchHotWord>>> dFr;

    public n(com.ximalaya.ting.android.host.b.k<Boolean, List<SearchHotWord>> kVar) {
        this.dFr = new WeakReference<>(kVar);
    }

    public com.ximalaya.ting.android.host.b.k<Boolean, List<SearchHotWord>> aBn() {
        WeakReference<com.ximalaya.ting.android.host.b.k<Boolean, List<SearchHotWord>>> weakReference = this.dFr;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.host.b.k
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void l(Boolean bool, List<SearchHotWord> list) {
        com.ximalaya.ting.android.host.b.k<Boolean, List<SearchHotWord>> kVarABn = aBn();
        if (kVarABn != null) {
            kVarABn.l(bool, list);
        }
    }

    @Override // com.ximalaya.ting.android.host.b.k
    public void t(int i, String str) {
        com.ximalaya.ting.android.host.b.k<Boolean, List<SearchHotWord>> kVarABn = aBn();
        if (kVarABn != null) {
            kVarABn.t(i, str);
        }
    }
}
