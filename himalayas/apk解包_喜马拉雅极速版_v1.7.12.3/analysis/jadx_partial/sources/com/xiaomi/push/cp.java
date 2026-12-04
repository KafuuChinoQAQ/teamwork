package com.xiaomi.push;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class cp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4560a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f215a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f4561b;
    private long c;

    public cp() {
        this(0, 0L, 0L, null);
    }

    public cp(int i, long j, long j2, Exception exc) {
        this.f4560a = i;
        this.f215a = j;
        this.c = j2;
        this.f4561b = System.currentTimeMillis();
        if (exc != null) {
            this.f216a = exc.getClass().getSimpleName();
        }
    }

    public int a() {
        return this.f4560a;
    }

    public cp a(JSONObject jSONObject) {
        this.f215a = jSONObject.getLong("cost");
        this.c = jSONObject.getLong("size");
        this.f4561b = jSONObject.getLong("ts");
        this.f4560a = jSONObject.getInt("wt");
        this.f216a = jSONObject.optString("expt");
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public JSONObject m167a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cost", this.f215a);
        jSONObject.put("size", this.c);
        jSONObject.put("ts", this.f4561b);
        jSONObject.put("wt", this.f4560a);
        jSONObject.put("expt", this.f216a);
        return jSONObject;
    }
}
