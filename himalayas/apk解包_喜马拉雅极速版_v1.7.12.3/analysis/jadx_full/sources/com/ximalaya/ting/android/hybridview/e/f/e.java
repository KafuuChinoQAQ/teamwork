package com.ximalaya.ting.android.hybridview.e.f;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        if (pVar == null || !pVar.aiU()) {
            return;
        }
        super.a(pVar, jSONObject, aVar, component, str);
        pVar.eA(jSONObject.optString("data", ""));
        if (aVar != null) {
            aVar.b(z.ajq());
        }
    }
}
