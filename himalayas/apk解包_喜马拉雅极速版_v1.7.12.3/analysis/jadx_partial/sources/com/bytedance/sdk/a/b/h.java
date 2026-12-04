package com.bytedance.sdk.a.b;

import com.bytedance.sdk.a.d.m;
import com.bytedance.sdk.a.d.p;
import java.io.UnsupportedEncodingException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h extends g<String> {
    public h(int i, String str, JSONObject jSONObject, p.a<String> aVar) {
        super(i, str, jSONObject == null ? null : jSONObject.toString(), aVar);
    }

    @Override // com.bytedance.sdk.a.b.g, com.bytedance.sdk.a.d.c
    protected p<String> a(m mVar) {
        try {
            return p.a(new String(mVar.f1291b, com.bytedance.sdk.a.e.c.c(mVar.c, "utf-8")), com.bytedance.sdk.a.e.c.c(mVar));
        } catch (UnsupportedEncodingException e) {
            return p.c(new com.bytedance.sdk.a.f.f(e));
        }
    }
}
