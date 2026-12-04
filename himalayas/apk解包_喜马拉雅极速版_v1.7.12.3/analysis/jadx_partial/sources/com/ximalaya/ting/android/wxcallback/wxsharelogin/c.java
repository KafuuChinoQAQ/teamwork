package com.ximalaya.ting.android.wxcallback.wxsharelogin;

import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private android.support.v4.f.a<String, b> cYv;

    private c() {
        this.cYv = new android.support.v4.f.a<>();
    }

    private static class a {
        private static c cYw = new c();
    }

    public static c arR() {
        return a.cYw;
    }

    public void a(b bVar) throws NullPointerException {
        if (bVar == null) {
            throw new NullPointerException("注册监听器不能为空！");
        }
        this.cYv.put(bVar.getKey(), bVar);
    }

    public void mB(String str) {
        this.cYv.remove(str);
    }

    public void a(String str, boolean z, String str2, int i) {
        b bVarRemove = this.cYv.remove(str);
        if (bVarRemove != null) {
            bVarRemove.a(z, str2, i);
        }
    }

    public void a(BaseReq baseReq) {
        b bVarRemove = this.cYv.remove(baseReq.transaction);
        if (bVarRemove != null) {
            bVarRemove.onReq(baseReq);
        }
    }

    public void a(BaseResp baseResp) {
        b bVarRemove = this.cYv.remove(baseResp.transaction);
        if (bVarRemove != null) {
            bVarRemove.onResp(baseResp);
        }
    }
}
