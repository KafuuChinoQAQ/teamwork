package com.ximalaya.ting.android.host.hybrid.provider.d;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("model", a.PF());
            jSONObject2.put("deviceId", a.PN());
            jSONObject2.put("pixelRatio", a.PO());
            jSONObject2.put("windowWidth", a.PL());
            jSONObject2.put("windowHeight", a.PM());
            jSONObject2.put(com.ximalaya.ting.android.hybridview.e.a.cHK, a.PI());
            jSONObject2.put("platform", "android");
            jSONObject2.put("platformVersion", a.PG());
            aVar.b(z.bp(jSONObject2));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
