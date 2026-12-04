package com.bytedance.sdk.openadsdk.f.a;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a extends d<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f2057a = new JSONObject();

    public a a(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            try {
                this.f2057a.put(str, obj);
            } catch (Throwable unused) {
            }
        }
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.f.a.d, com.bytedance.sdk.openadsdk.f.a.b
    public JSONObject a() {
        JSONObject jSONObject;
        JSONObject jSONObjectA = super.a();
        try {
            String strOptString = jSONObjectA.optString("event_extra", null);
            if (TextUtils.isEmpty(strOptString)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(strOptString);
            }
            jSONObject.put("dns_info", this.f2057a);
            jSONObjectA.put("event_extra", jSONObject.toString());
        } catch (Exception unused) {
        }
        return jSONObjectA;
    }
}
