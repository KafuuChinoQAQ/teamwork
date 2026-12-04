package com.ximalaya.ting.android.host.hybrid.providerSdk.p.a;

import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.e.d;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, final d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        String strOptString = jSONObject.optString("type");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (TextUtils.isEmpty(strOptString) || jSONObjectOptJSONObject == null) {
            aVar.b(z.g(-1L, "params error"));
            return;
        }
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        if (itKeys == null || !itKeys.hasNext()) {
            aVar.b(z.g(-1L, "no encrypt data"));
            return;
        }
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObjectOptJSONObject.optString(next));
        }
        b.InterfaceC0223b interfaceC0223bHg = b.hg(strOptString);
        if (interfaceC0223bHg != null) {
            interfaceC0223bHg.a(map, new com.ximalaya.ting.android.opensdk.b.c<Map<String, String>>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.a.a.1
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
                public void onSuccess(Map<String, String> map2) {
                    if (map2 != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        for (Map.Entry<String, String> entry : map2.entrySet()) {
                            try {
                                jSONObject2.put(entry.getKey(), entry.getValue());
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                        aVar.b(z.bp(jSONObject2));
                        return;
                    }
                    aVar.b(z.ajr());
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str2) {
                    aVar.b(z.g(i, str2));
                }
            });
        } else {
            aVar.b(z.g(-1L, "only support type: md5, sha1,rsa"));
        }
    }
}
