package com.bytedance.sdk.openadsdk.core.i;

import com.bytedance.sdk.openadsdk.utils.ah;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f1742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f1743b;
    JSONArray c;
    List<String> d = new ArrayList();
    long e;
    volatile boolean f;

    private d() {
    }

    public static d a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            d dVar = new d();
            dVar.a(jSONObject.optString("host"));
            dVar.a(jSONObject.optInt("ttl", 60));
            dVar.a(jSONObject.optJSONArray("ips"));
            dVar.a(jSONObject.optBoolean(" statsdnstime", false));
            long jOptLong = jSONObject.optLong("starttime", 0L);
            if (jOptLong > 0) {
                dVar.a(jOptLong);
            } else {
                dVar.a(System.currentTimeMillis());
            }
            return dVar;
        } catch (Exception unused) {
            return null;
        }
    }

    public String a() {
        return this.f1742a;
    }

    public void a(String str) {
        this.f1742a = str;
    }

    public int b() {
        return this.f1743b;
    }

    public void a(int i) {
        this.f1743b = i;
    }

    public JSONArray c() {
        return this.c;
    }

    public void a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        this.c = jSONArray;
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                String string = jSONArray.get(i).toString();
                if (ah.l(string)) {
                    this.d.add(string);
                }
            } catch (Exception unused) {
            }
        }
    }

    public boolean d() {
        return System.currentTimeMillis() - f() > ((long) (b() * 1000));
    }

    public String e() {
        List<String> list = this.d;
        if (list == null || list.size() == 0) {
            return null;
        }
        int size = this.d.size();
        double dRandom = Math.random();
        double d = size;
        Double.isNaN(d);
        int i = ((int) ((dRandom * d) + 0.5d)) - 1;
        if (i < 0) {
            i = 0;
        }
        return this.d.get(i);
    }

    public long f() {
        return this.e;
    }

    public void a(long j) {
        this.e = j;
    }

    public boolean g() {
        return this.f;
    }

    public void a(boolean z) {
        this.f = z;
    }

    public JSONObject h() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("host", a());
            jSONObject.put("ttl", b());
            jSONObject.put("ips", c());
            jSONObject.put("starttime", f());
            jSONObject.put("statsdnstime", g());
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
