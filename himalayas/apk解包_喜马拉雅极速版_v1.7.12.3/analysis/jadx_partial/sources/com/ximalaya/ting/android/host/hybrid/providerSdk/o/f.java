package com.ximalaya.ting.android.host.hybrid.providerSdk.o;

import android.net.Uri;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(com.ximalaya.ting.android.hybridview.p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        if ("component.xm".equals(Uri.parse(pVar.getWebViewLastLoadUrl()).getHost())) {
            pVar.getTipView().dJ(200);
        }
        com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.h.QF().QG();
        aVar.b(z.ajq());
    }
}
