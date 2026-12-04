package com.ximalaya.ting.android.hybridview.e.f;

import android.net.Uri;
import android.util.Log;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import java.net.URLDecoder;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        String encodedQuery;
        if (pVar == null || !pVar.aiU()) {
            return;
        }
        String string = null;
        try {
            Uri uri = Uri.parse(pVar.getWebViewLoadedUrl());
            if (uri != null && (encodedQuery = uri.getEncodedQuery()) != null) {
                String[] strArrSplit = encodedQuery.split("&");
                if (strArrSplit.length > 0) {
                    JSONObject jSONObject2 = new JSONObject();
                    for (String str2 : strArrSplit) {
                        String[] strArrSplit2 = str2.split("=");
                        if (strArrSplit2.length == 2) {
                            jSONObject2.put(strArrSplit2[0], URLDecoder.decode(strArrSplit2[1], "UTF-8"));
                        }
                    }
                    string = jSONObject2.toString();
                }
            }
            aVar.b(z.bp(string));
        } catch (Exception e) {
            Log.e("GetDataAction", e.getMessage());
        }
        super.a(pVar, jSONObject, aVar, component, str);
    }
}
