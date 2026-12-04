package com.ximalaya.ting.android.host.hybrid.providerSdk.f;

import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.util.a.h;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.e.d;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("apps");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            aVar.b(z.g(-1L, "params error apps is empty"));
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                String string = jSONArrayOptJSONArray.getString(i);
                if (h.ar(MainApplication.getMyApplicationContext(), string)) {
                    jSONArray.put(string);
                }
            } catch (JSONException e) {
                e.printStackTrace();
                aVar.b(z.g(-1L, e.getMessage()));
            }
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installedApps", jSONArray);
            aVar.b(z.bp(jSONObject2));
        } catch (JSONException e2) {
            e2.printStackTrace();
            aVar.b(z.g(-1L, e2.getMessage()));
        }
    }
}
