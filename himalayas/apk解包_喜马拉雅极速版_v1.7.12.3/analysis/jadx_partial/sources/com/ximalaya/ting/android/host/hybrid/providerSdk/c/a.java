package com.ximalaya.ting.android.host.hybrid.providerSdk.c;

import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("statusBarHeight", (com.ximalaya.ting.android.framework.g.b.cq(pVar.getActivityContext()) / MainApplication.getMyApplicationContext().getResources().getDisplayMetrics().density) + "");
            jSONObject2.put("screenWidth", com.ximalaya.ting.android.host.hybrid.provider.d.a.PL());
            jSONObject2.put("screenHeight", com.ximalaya.ting.android.host.hybrid.provider.d.a.PM());
            jSONObject2.put("pixelRatio", com.ximalaya.ting.android.host.hybrid.provider.d.a.PO());
            jSONObject2.put("brand", com.ximalaya.ting.android.host.hybrid.provider.d.a.PJ());
            jSONObject2.put("model", com.ximalaya.ting.android.host.hybrid.provider.d.a.PF());
            jSONObject2.put("osVersion", com.ximalaya.ting.android.host.hybrid.provider.d.a.PH());
            jSONObject2.put("appVersion", com.ximalaya.ting.android.host.hybrid.provider.d.a.PI());
            jSONObject2.put("uuid", com.ximalaya.ting.android.host.hybrid.provider.d.a.PN());
            jSONObject2.put("idfa", com.ximalaya.ting.android.host.hybrid.provider.d.a.PN());
            jSONObject2.put(com.ximalaya.ting.android.host.xdcs.a.b.CAR_LINK_DEVICE_TYPE, "android");
            aVar.b(z.bp(jSONObject2));
        } catch (JSONException e) {
            aVar.b(z.g(-1L, e.getMessage()));
            e.printStackTrace();
        }
    }
}
