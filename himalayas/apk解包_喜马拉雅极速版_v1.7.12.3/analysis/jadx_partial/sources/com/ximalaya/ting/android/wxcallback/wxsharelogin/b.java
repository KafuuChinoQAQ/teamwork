package com.ximalaya.ting.android.wxcallback.wxsharelogin;

import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;

/* JADX INFO: loaded from: classes2.dex */
public interface b {
    void a(boolean z, String str, int i);

    String getKey();

    void onReq(BaseReq baseReq);

    void onResp(BaseResp baseResp);
}
