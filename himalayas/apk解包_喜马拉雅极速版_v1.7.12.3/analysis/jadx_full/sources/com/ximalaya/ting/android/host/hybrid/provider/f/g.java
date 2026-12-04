package com.ximalaya.ting.android.host.hybrid.provider.f;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.opensdk.util.m;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g extends a {
    @Override // com.ximalaya.ting.android.host.hybrid.provider.f.a, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.hybrid.provider.f.a, com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        Context applicationContext = pVar.getActivityContext().getApplicationContext();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            aVar.b(z.ajr());
            return;
        }
        if (bNC == null || bNC.size() == 0) {
            aVar.b(z.g(-1L, "请先调用getApkStatus"));
            return;
        }
        com.ximalaya.ting.android.host.model.v.a aVarFromJsonObj = com.ximalaya.ting.android.host.model.v.a.fromJsonObj(jSONObjectOptJSONObject.toString());
        if (aVarFromJsonObj == null || TextUtils.isEmpty(aVarFromJsonObj.getDownloadUrl())) {
            aVar.b(z.ajr());
            return;
        }
        com.ximalaya.ting.android.host.manager.k.a.VM().fs(aVarFromJsonObj.getDownloadUrl());
        for (com.ximalaya.ting.android.host.model.v.a aVar2 : bNC) {
            if (aVar2 != null && !TextUtils.isEmpty(aVar2.getDownloadUrl()) && aVar2.getDownloadUrl().trim().equals(aVarFromJsonObj.getDownloadUrl().trim())) {
                aVar2.setStatus(5);
            }
        }
        aVarFromJsonObj.setStatus(5);
        m.fr(applicationContext).j(aVarFromJsonObj.getTitle() + aVarFromJsonObj.getId(), true);
        aVar.b(z.bp(new Gson().toJson(aVarFromJsonObj)));
    }
}
