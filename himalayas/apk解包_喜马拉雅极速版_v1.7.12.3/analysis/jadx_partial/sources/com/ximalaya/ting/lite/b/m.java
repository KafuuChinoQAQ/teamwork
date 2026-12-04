package com.ximalaya.ting.lite.b;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class m implements com.ximalaya.ting.android.framework.view.refreshload.a {
    private WeakReference<com.ximalaya.ting.android.framework.view.refreshload.a> dFq;

    public m(com.ximalaya.ting.android.framework.view.refreshload.a aVar) {
        this.dFq = new WeakReference<>(aVar);
    }

    @Override // com.ximalaya.ting.android.framework.view.refreshload.a
    public void onRefresh() {
        if (aBm() != null) {
            aBm().onRefresh();
        }
    }

    @Override // com.ximalaya.ting.android.framework.view.refreshload.a
    public void onMore() {
        if (aBm() != null) {
            aBm().onMore();
        }
    }

    public com.ximalaya.ting.android.framework.view.refreshload.a aBm() {
        WeakReference<com.ximalaya.ting.android.framework.view.refreshload.a> weakReference = this.dFq;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }
}
