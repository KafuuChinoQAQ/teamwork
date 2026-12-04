package com.bytedance.sdk.openadsdk.f.a;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.f.a.d;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.w;
import com.bytedance.sdk.openadsdk.utils.x;
import com.umeng.commonsdk.proguard.e;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d<T extends d> implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2061b;
    private String c;
    private String e;
    private String h;
    private String j;
    private String k;
    private String l;
    private String m;
    private String d = "2.8.0.2";
    private long f = System.currentTimeMillis() / 1000;
    private int g = 0;
    private int i = 0;

    private T q() {
        return this;
    }

    public static d<d> b() {
        return new d<>();
    }

    @Override // com.bytedance.sdk.openadsdk.f.a.b
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(c())) {
                jSONObject.put("type", c());
            }
            if (!TextUtils.isEmpty(e())) {
                jSONObject.put("rit", e());
            }
            if (!TextUtils.isEmpty(f())) {
                jSONObject.put("creative_id", f());
            }
            if (!TextUtils.isEmpty(g())) {
                jSONObject.put("ad_sdk_version", g());
            }
            if (!TextUtils.isEmpty(h())) {
                jSONObject.put("app_version", h());
            } else {
                jSONObject.put("app_version", ah.f());
            }
            if (i() > 0) {
                jSONObject.put(com.ximalaya.ting.android.hybridview.e.a.a.cIf, i());
            }
            if (j() > 0) {
                jSONObject.put("adtype", j());
            }
            if (!TextUtils.isEmpty(k())) {
                jSONObject.put("req_id", k());
            }
            jSONObject.put("error_code", l());
            if (!TextUtils.isEmpty(m())) {
                jSONObject.put("error_msg", m());
            }
            if (!TextUtils.isEmpty(n())) {
                jSONObject.put("extra", n());
            }
            if (!TextUtils.isEmpty(o())) {
                jSONObject.put("image_url", o());
            }
            if (!TextUtils.isEmpty(d())) {
                jSONObject.put("event_extra", d());
            }
            jSONObject.put("conn_type", w.b(n.a()));
            jSONObject.put("device_info", p());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject p() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(e.w, 1);
            jSONObject.put("imei", i.d(n.a()));
            jSONObject.put("oaid", x.a());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String c() {
        return this.f2060a;
    }

    public T a(String str) {
        this.f2060a = str;
        return (T) q();
    }

    public String d() {
        return this.m;
    }

    public T b(String str) {
        this.m = str;
        return (T) q();
    }

    public String e() {
        return this.f2061b;
    }

    public T c(String str) {
        this.f2061b = str;
        return (T) q();
    }

    public String f() {
        return this.c;
    }

    public T d(String str) {
        this.c = str;
        return (T) q();
    }

    public String g() {
        return this.d;
    }

    public T e(String str) {
        this.d = str;
        return (T) q();
    }

    public String h() {
        return this.e;
    }

    public long i() {
        return this.f;
    }

    public T c(long j) {
        this.f = j;
        return (T) q();
    }

    public int j() {
        return this.g;
    }

    public T a(int i) {
        this.g = i;
        return (T) q();
    }

    public String k() {
        return this.h;
    }

    public T f(String str) {
        this.h = str;
        return (T) q();
    }

    public int l() {
        return this.i;
    }

    public T b(int i) {
        this.i = i;
        return (T) q();
    }

    public String m() {
        return this.j;
    }

    public T g(String str) {
        this.j = str;
        return (T) q();
    }

    public String n() {
        return this.k;
    }

    public T h(String str) {
        this.k = str;
        return (T) q();
    }

    public String o() {
        return this.l;
    }

    public T i(String str) {
        this.l = str;
        return (T) q();
    }
}
