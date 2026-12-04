package com.ximalaya.ting.android.host.hybrid.provider.g;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e extends com.ximalaya.ting.android.host.hybrid.provider.g.a.a {
    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        switch (jSONObject.optString("type", "GET")) {
            case "POST":
                b(pVar, jSONObject, aVar, component, str);
                break;
            case "GET":
                d(pVar, jSONObject, aVar, component, str);
                break;
            case "PUT":
                c(pVar, jSONObject, aVar, component, str);
                break;
        }
    }
}
