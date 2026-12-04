package com.alipay.sdk.e.a;

import android.content.Context;
import com.alipay.sdk.e.e;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c extends e {
    @Override // com.alipay.sdk.e.e
    protected JSONObject a() throws JSONException {
        return null;
    }

    @Override // com.alipay.sdk.e.e
    protected String d(String str, JSONObject jSONObject) {
        return str;
    }

    @Override // com.alipay.sdk.e.e
    protected Map<String, String> b(boolean z, String str) {
        HashMap map = new HashMap();
        map.put("msp-gzip", String.valueOf(z));
        map.put("content-type", "application/octet-stream");
        map.put("des-mode", "CBC");
        return map;
    }

    @Override // com.alipay.sdk.e.e
    protected String c() throws JSONException {
        HashMap<String, String> map = new HashMap<>();
        map.put("api_name", "/sdk/log");
        map.put("api_version", "1.0.0");
        HashMap<String, String> map2 = new HashMap<>();
        map2.put("log_v", "1.0");
        return a(map, map2);
    }

    @Override // com.alipay.sdk.e.e
    public com.alipay.sdk.e.b w(Context context, String str) throws Throwable {
        return b(context, str, "https://mcgw.alipay.com/sdklog.do", true);
    }
}
