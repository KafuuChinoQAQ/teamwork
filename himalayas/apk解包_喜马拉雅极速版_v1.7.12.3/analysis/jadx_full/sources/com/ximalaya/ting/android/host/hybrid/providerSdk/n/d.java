package com.ximalaya.ting.android.host.hybrid.providerSdk.n;

import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d extends a {
    @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.n.a, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        final String strOptString = jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.KEY);
        if (TextUtils.isEmpty(strOptString)) {
            aVar.b(z.g(-1L, "args is illegal:key is empty"));
        } else {
            final String strA = a(component, str);
            com.ximalaya.ting.android.hybridview.h.g.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.n.d.1
                @Override // java.lang.Runnable
                public void run() {
                    byte[] bArrAk = e.QB().ak(strA, strOptString);
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(com.ximalaya.ting.android.hybridview.e.a.KEY, strOptString);
                        if (bArrAk != null) {
                            jSONObject2.put("value", new String(bArrAk, "UTF-8"));
                        } else {
                            jSONObject2.put("value", "");
                        }
                        aVar.b(z.bp(jSONObject2));
                    } catch (UnsupportedEncodingException e) {
                        e.printStackTrace();
                        aVar.b(z.g(-1L, "get item encoding error"));
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                        aVar.b(z.g(-1L, "get item JSONException"));
                    }
                }
            });
        }
    }
}
