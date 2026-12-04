package com.ximalaya.ting.android.host.hybrid.provider.f;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.host.util.u;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d extends a {
    @Override // com.ximalaya.ting.android.host.hybrid.provider.f.a, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.hybrid.provider.f.a, com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        Context applicationContext = pVar.getActivityContext().getApplicationContext();
        com.ximalaya.ting.android.host.manager.k.a.VM().init(applicationContext);
        if (bNC == null) {
            bNC = new ArrayList();
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            aVar.b(z.ajr());
        } else {
            for (com.ximalaya.ting.android.host.model.v.a aVar2 : com.ximalaya.ting.android.host.model.v.a.fromJsonArray(jSONArrayOptJSONArray.toString())) {
                if (aVar2.getStatus() == 0 && !TextUtils.isEmpty(aVar2.getDownloadUrl())) {
                    bNC.add(aVar2);
                    arrayList.add(aVar2.getPackageName());
                }
            }
            P(bNC);
        }
        ArrayList arrayList2 = new ArrayList();
        Map<String, Integer> map = new HashMap<>();
        try {
            map = com.ximalaya.ting.android.host.manager.k.a.VM().getMap();
        } catch (Exception unused) {
            bNC = b(bNC, applicationContext);
        }
        for (com.ximalaya.ting.android.host.model.v.a aVar3 : bNC) {
            boolean zAr = com.ximalaya.ting.android.host.util.a.h.ar(applicationContext, aVar3.getPackageName());
            boolean zJE = u.jE(aVar3.getTitle() + ".apk");
            int iFu = com.ximalaya.ting.android.host.manager.k.a.VM().fu(aVar3.getDownloadUrl());
            if (iFu == 8 || iFu == 0 || iFu == 2) {
                aVar3.setStatus(5);
            }
            if (zAr) {
                aVar3.setStatus(4);
            } else if (zJE) {
                aVar3.setStatus(3);
            }
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                if (aVar3.getDownloadUrl().trim().equals(entry.getKey().trim())) {
                    if (zJE) {
                        if (entry.getValue() != null) {
                            aVar3.setDownloadPrecent(entry.getValue().intValue());
                        }
                        aVar3.setStatus(3);
                    } else {
                        if (entry.getValue() != null) {
                            aVar3.setDownloadPrecent(entry.getValue().intValue());
                        }
                        aVar3.setStatus(2);
                    }
                }
            }
            if (arrayList.size() > 0 && arrayList.contains(aVar3.getPackageName())) {
                if (aVar3.getStatus() != 0) {
                    arrayList2.add(aVar3);
                } else {
                    aVar3.setStatus(1);
                    arrayList2.add(aVar3);
                }
            }
        }
        aVar.b(z.bp(new Gson().toJson(arrayList2)));
        try {
            com.ximalaya.ting.android.host.manager.k.a.VM().b(new com.ximalaya.ting.android.framework.c.e() { // from class: com.ximalaya.ting.android.host.hybrid.provider.f.d.1
                @Override // com.ximalaya.ting.android.framework.c.e
                public void eT(String str2) {
                    for (com.ximalaya.ting.android.host.model.v.a aVar4 : a.bNC) {
                        if (aVar4.getDownloadUrl().trim().equals(str2)) {
                            aVar4.setStatus(1);
                        }
                    }
                }
            });
        } catch (Exception e) {
            com.ximalaya.ting.android.xmutil.d.e(d.class.getSimpleName(), "error: " + e.getMessage());
        }
    }
}
