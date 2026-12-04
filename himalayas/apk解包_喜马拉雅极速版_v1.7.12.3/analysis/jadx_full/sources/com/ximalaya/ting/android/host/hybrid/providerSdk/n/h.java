package com.ximalaya.ting.android.host.hybrid.providerSdk.n;

import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class h extends a {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) throws UnsupportedEncodingException {
        final byte[] bytes;
        super.a(pVar, jSONObject, aVar, component, str);
        final String strOptString = jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.KEY);
        final String strOptString2 = jSONObject.optString("value");
        if (TextUtils.isEmpty(strOptString)) {
            aVar.b(z.g(-1L, "args is illegal:key is empty"));
            return;
        }
        if (TextUtils.isEmpty(strOptString2)) {
            aVar.b(z.g(-1L, "args is illegal:value is empty"));
            return;
        }
        final String strA = a(component, str);
        try {
            bytes = strOptString2.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            bytes = null;
        }
        if (bytes == null) {
            aVar.b(z.g(-1L, "value encoding fail"));
        } else {
            com.ximalaya.ting.android.hybridview.h.g.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.n.h.1
                @Override // java.lang.Runnable
                public void run() {
                    int iB = e.QB().b(strA, strOptString, bytes);
                    if (iB == 0) {
                        try {
                            aVar.b(z.bp(h.this.aj(strOptString, strOptString2)));
                            return;
                        } catch (JSONException e2) {
                            e2.printStackTrace();
                            aVar.b(z.g(-1L, "value JSONException"));
                            return;
                        }
                    }
                    if (iB == -2) {
                        aVar.b(z.g(-1L, "value max size is 1M"));
                    } else if (iB == -3) {
                        aVar.b(z.g(-1L, "domain max size is 50M"));
                    } else {
                        aVar.b(z.g(-1L, "storage save fail"));
                    }
                }
            });
        }
    }
}
