package com.ximalaya.ting.android.host.hybrid.providerSdk.notify;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("actions");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            aVar.b(z.g(-1L, "action不能为空"));
            return;
        }
        boolean z = true;
        String str2 = "";
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            String strOptString = jSONArrayOptJSONArray.optString(i);
            if (com.ximalaya.ting.android.host.hybrid.provider.page.broadcast.a.c(pVar, strOptString) != null) {
                com.ximalaya.ting.android.host.hybrid.provider.page.broadcast.a.d(pVar, strOptString);
            } else {
                str2 = strOptString;
                z = false;
            }
        }
        if (z) {
            aVar.b(z.ajq());
            return;
        }
        aVar.b(z.g(-1L, "has no action " + str2));
    }
}
