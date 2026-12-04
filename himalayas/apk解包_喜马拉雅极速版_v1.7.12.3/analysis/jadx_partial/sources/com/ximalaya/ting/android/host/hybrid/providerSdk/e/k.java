package com.ximalaya.ting.android.host.hybrid.providerSdk.e;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class k {
    private com.ximalaya.ting.android.hybridview.e.d.a bQI;
    private Set<String> bQJ;

    public k(com.ximalaya.ting.android.hybridview.e.d.a aVar, Set<String> set) {
        this.bQI = aVar;
        this.bQJ = set;
    }

    public com.ximalaya.ting.android.hybridview.e.d.a Qw() {
        return this.bQI;
    }

    public boolean gX(String str) {
        Set<String> set = this.bQJ;
        if (set == null || str == null) {
            return false;
        }
        return set.contains(str);
    }
}
