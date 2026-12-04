package com.ximalaya.ting.android.host.hybrid.provider.f;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f extends a {
    @Override // com.ximalaya.ting.android.host.hybrid.provider.f.a, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.hybrid.provider.f.a, com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            aVar.b(z.ajr());
            return;
        }
        com.ximalaya.ting.android.host.model.v.a aVarFromJsonObj = com.ximalaya.ting.android.host.model.v.a.fromJsonObj(jSONObjectOptJSONObject.toString());
        if (aVarFromJsonObj != null) {
            com.ximalaya.ting.android.host.util.a.h.g(pVar.getActivityContext(), aVarFromJsonObj.getPackageName());
            aVar.b(z.bp(jSONObjectOptJSONObject));
        }
    }
}
