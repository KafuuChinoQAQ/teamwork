package com.ximalaya.ting.android.host.hybrid.providerSdk.h;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f extends b {
    @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.h.b, com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        long jOptInt = jSONObject.optInt(com.umeng.commonsdk.proguard.e.aB);
        if (jOptInt < 100) {
            jOptInt = 100;
        }
        if (jOptInt > 1000) {
            jOptInt = 1000;
        }
        c.Qy().a(jOptInt, pVar, aVar);
    }
}
