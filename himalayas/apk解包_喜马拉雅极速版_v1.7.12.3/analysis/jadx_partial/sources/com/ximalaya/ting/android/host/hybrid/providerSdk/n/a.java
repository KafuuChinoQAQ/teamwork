package com.ximalaya.ting.android.host.hybrid.providerSdk.n;

import android.net.Uri;
import com.ximalaya.ting.android.hybridview.component.Component;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    public String a(Component component, String str) {
        if (str.startsWith("http://") || str.startsWith("https://")) {
            return Uri.parse(str).getHost();
        }
        return component == null ? "" : component.getID();
    }

    public JSONObject aj(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(com.ximalaya.ting.android.hybridview.e.a.KEY, str);
        jSONObject.put("value", str2);
        return jSONObject;
    }
}
