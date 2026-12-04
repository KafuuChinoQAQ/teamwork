package com.ximalaya.ting.android.host.hybrid.providerSdk.o;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class n extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(com.ximalaya.ting.android.hybridview.p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        boolean zOptBoolean = jSONObject.optBoolean("showIcon", false);
        String strOptString = jSONObject.optString("text");
        if (com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.h.QF().isShowing()) {
            com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.h.QF().QG();
        }
        com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.h.QF().b(pVar.getActivityContext(), strOptString, zOptBoolean);
        aVar.b(z.ajq());
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(com.ximalaya.ting.android.hybridview.p pVar) {
        super.b(pVar);
        QD();
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(com.ximalaya.ting.android.hybridview.p pVar) {
        QD();
        super.a(pVar);
    }

    private void QD() {
        com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.h.QF().QG();
    }
}
