package com.bytedance.sdk.a.b;

import com.bytedance.sdk.a.d.m;
import com.bytedance.sdk.a.d.p;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f extends g<JSONObject> {
    public f(int i, String str, JSONObject jSONObject, p.a<JSONObject> aVar) {
        this(i, str, jSONObject == null ? null : jSONObject.toString(), aVar);
    }

    public f(int i, String str, String str2, p.a<JSONObject> aVar) {
        super(i, str, str2, aVar);
    }

    @Override // com.bytedance.sdk.a.b.g, com.bytedance.sdk.a.d.c
    protected p<JSONObject> a(m mVar) {
        try {
            return p.a(new JSONObject(new String(mVar.f1291b, com.bytedance.sdk.a.e.c.c(mVar.c, "utf-8"))), com.bytedance.sdk.a.e.c.c(mVar));
        } catch (UnsupportedEncodingException e) {
            return p.c(new com.bytedance.sdk.a.f.f(e));
        } catch (JSONException e2) {
            return p.c(new com.bytedance.sdk.a.f.f(e2));
        }
    }
}
