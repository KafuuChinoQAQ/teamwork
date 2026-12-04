package com.ss.android.downloadlib.a.c;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private Long aNZ;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3171b;

    public c() {
        this.aNZ = 0L;
        this.f3171b = "";
    }

    public c(Long l, String str) {
        this.aNZ = l;
        this.f3171b = str;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mAdId", this.aNZ);
            jSONObject.put("mPackageName", this.f3171b);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public void a(JSONObject jSONObject) {
        try {
            this.aNZ = Long.valueOf(jSONObject.optLong("mAdId"));
            this.f3171b = jSONObject.optString("mPackageName");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(String str) {
        this.f3171b = str;
    }

    public String b() {
        return this.f3171b;
    }

    public Long Ad() {
        return this.aNZ;
    }
}
