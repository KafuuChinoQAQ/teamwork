package com.ximalaya.ting.android.host.hybrid.providerSdk.p.b;

import com.ximalaya.ting.android.host.view.f;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.l;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.q;
import com.ximalaya.ting.android.hybridview.z;
import java.util.ArrayList;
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
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("urls");
        String strOptString = jSONObject.optString("currentUrl");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            aVar.b(z.g(-1L, "params error urls is empty"));
        }
        ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
        int i = 0;
        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
            String strOptString2 = jSONArrayOptJSONArray.optString(i2);
            arrayList.add(strOptString2);
            if (strOptString2 != null && strOptString2.equals(strOptString)) {
                i = i2;
            }
        }
        final f fVar = new f(pVar.getActivityContext());
        fVar.setData(arrayList);
        pVar.a(new q.a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.b.d.1
            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void b(l lVar) {
                f fVar2 = fVar;
                if (fVar2 != null && fVar2.isShowing()) {
                    fVar.dismiss();
                }
                super.b(lVar);
            }

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void a(l lVar) {
                f fVar2 = fVar;
                if (fVar2 != null && fVar2.isShowing()) {
                    fVar.dismiss();
                }
                super.a(lVar);
            }
        });
        fVar.f(i, pVar.getWebView());
        aVar.b(z.ajq());
    }
}
