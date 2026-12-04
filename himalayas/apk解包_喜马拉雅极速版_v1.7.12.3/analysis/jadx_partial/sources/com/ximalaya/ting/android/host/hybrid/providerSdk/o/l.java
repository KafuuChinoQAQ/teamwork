package com.ximalaya.ting.android.host.hybrid.providerSdk.o;

import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class l extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    protected boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c, com.ximalaya.ting.android.hybridview.e.d
    public void a(com.ximalaya.ting.android.hybridview.l lVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, String str) {
        super.a(lVar, jSONObject, aVar, str);
        String strOptString = jSONObject.optString("orientation");
        if ("landscape".equalsIgnoreCase(strOptString)) {
            lVar.getActivityContext().setRequestedOrientation(0);
            aVar.b(z.ajq());
        } else if ("portrait".equalsIgnoreCase(strOptString)) {
            lVar.getActivityContext().setRequestedOrientation(1);
            aVar.b(z.ajq());
        } else {
            aVar.b(z.g(-1L, "参数错误"));
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(com.ximalaya.ting.android.hybridview.p pVar) {
        pVar.getActivityContext().setRequestedOrientation(1);
        super.a(pVar);
    }
}
