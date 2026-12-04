package com.alipay.sdk.e.a;

import com.alipay.sdk.e.e;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b extends e {
    @Override // com.alipay.sdk.e.e
    protected String b() {
        return "5.0.0";
    }

    @Override // com.alipay.sdk.e.e
    protected JSONObject a() throws JSONException {
        return e.a("sdkConfig", "obtain");
    }
}
