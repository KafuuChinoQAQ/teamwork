package com.ximalaya.ting.android.host.manager.c.a;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
class d extends a {
    d() {
    }

    @Override // com.ximalaya.ting.android.host.manager.c.a.a
    public boolean dk(Context context) {
        return "yz-huawei-lite".equals(com.ximalaya.ting.android.host.util.a.c.eg(context));
    }

    @Override // com.ximalaya.ting.android.host.manager.c.a.a, com.ximalaya.ting.android.host.manager.c.a.e
    public String s(String str, int i) {
        if (i == 10014) {
            if ("loading".equals(str)) {
                return "829027714";
            }
            if (com.ximalaya.ting.android.host.util.b.a.cnr.equals(str)) {
                return "929027555";
            }
        }
        return super.s(str, i);
    }
}
