package com.ximalaya.ting.android.host.hybrid.providerSdk.l;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.host.hybrid.provider.j.b {
    @Override // com.ximalaya.ting.android.host.hybrid.provider.j.b, com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        if (jSONObject != null) {
            try {
                jSONObject.put("type", "alipay");
            } catch (JSONException e) {
                e.printStackTrace();
                aVar.b(z.g(-1L, "json exception"));
                return;
            }
        }
        super.a(pVar, jSONObject, aVar, component, str);
    }
}
