package com.bytedance.sdk.openadsdk.f.a;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c extends d<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f2058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f2059b;

    public c a(long j) {
        this.f2058a = j;
        return this;
    }

    public c b(long j) {
        this.f2059b = j;
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.f.a.d, com.bytedance.sdk.openadsdk.f.a.b
    public JSONObject a() {
        JSONObject jSONObjectA = super.a();
        try {
            jSONObjectA.put("c_process_time", this.f2058a);
            jSONObjectA.put("s_process_time", this.f2059b);
        } catch (Exception unused) {
        }
        return jSONObjectA;
    }
}
