package com.ximalaya.ting.android.host.hybridviewmodule;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class a implements com.ximalaya.ting.android.host.manager.bundleframework.route.action.d.a {
    @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.d.a
    public void am(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        com.ximalaya.ting.android.hybridview.b.aB(str, str2);
    }
}
