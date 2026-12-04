package com.ximalaya.ting.android.wxcallback.wxsharelogin;

import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d implements b {
    private String transaction;

    @Override // com.ximalaya.ting.android.wxcallback.wxsharelogin.b
    public void onReq(BaseReq baseReq) {
    }

    @Override // com.ximalaya.ting.android.wxcallback.wxsharelogin.b
    public void onResp(BaseResp baseResp) {
    }

    public d(String str) {
        this.transaction = str;
    }

    @Override // com.ximalaya.ting.android.wxcallback.wxsharelogin.b
    public String getKey() {
        return this.transaction;
    }
}
