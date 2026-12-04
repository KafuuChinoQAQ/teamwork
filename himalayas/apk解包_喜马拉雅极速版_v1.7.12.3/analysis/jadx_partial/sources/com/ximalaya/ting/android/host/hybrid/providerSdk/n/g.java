package com.ximalaya.ting.android.host.hybrid.providerSdk.n;

import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g extends a {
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
            com.ximalaya.ting.android.hybridview.h.g.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.n.g.1
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    byte[] bArrAl = e.QB().al(strA, strOptString);
                    if (bArrAl != null) {
                        try {
                            aVar.b(z.bp(g.this.aj(strOptString, new String(bArrAl, "UTF-8"))));
                            return;
                        } catch (UnsupportedEncodingException e) {
                            e.printStackTrace();
                            aVar.b(z.g(-1L, "remove item encoding error"));
                            return;
                        } catch (JSONException e2) {
                            e2.printStackTrace();
                            aVar.b(z.g(-1L, "remove item JSONException"));
                            return;
                        }
                    }
                    aVar.b(z.g(-1L, "remove item value is null"));
                }
            });
        }
    }
}
